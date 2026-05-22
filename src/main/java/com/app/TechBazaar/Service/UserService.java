package com.app.TechBazaar.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.app.TechBazaar.API.SendEmailService;
import com.app.TechBazaar.DTO.UserDTO;
import com.app.TechBazaar.Model.Products;
import com.app.TechBazaar.Model.Users;
import com.app.TechBazaar.Model.Users.LoginStatus;
import com.app.TechBazaar.Model.Users.UserRole;
import com.app.TechBazaar.Model.Users.UserStatus;
import com.app.TechBazaar.Repository.ProductRepository;
import com.app.TechBazaar.Repository.UserRepository;

@Service
public class UserService {
	
	@Autowired
	private UserRepository userRepo;
	
	@Autowired
	private SendEmailService emailService;
	
	@Autowired
	private ProductService productService;
	
	
	
	public String generateOTP()
	{
		return String.valueOf(100000 + new Random().nextInt(900000));
	}
	
	public void saveUserBuyer(UserDTO dto)
	{
		try
		{
			Users buyer = new Users();
			//data from dto
			buyer.setName(dto.getName());
			buyer.setContactNo(dto.getContactNo());
			buyer.setEmail(dto.getEmail());
			buyer.setPassword(dto.getPassword());
			buyer.setGender(dto.getGender());
			
			//manual data
			buyer.setLoginStatus(LoginStatus.INACTIVE);
			buyer.setUserRole(UserRole.BUYER);
			buyer.setUserStatus(UserStatus.UNBLOCKED);
			buyer.setRegDate(LocalDateTime.now());
			
			//otp verification & authentication
			String otp = generateOTP();	
			buyer.setOtp(otp);
			buyer.setExpiryTime(LocalDateTime.now().plusMinutes(5));
			buyer.setVerified(false);
			
			emailService.sendRegistrationOtp(buyer, otp);
			userRepo.save(buyer);
			
			System.err.println(otp+"OTP for email"+buyer.getEmail());
		}
		catch(Exception e)
		{
			System.err.println("error from service : "+e.getMessage());
			throw new RuntimeException("Somthing went wrong, please try again later");
		}
	}
	
	public void saveUserSeller(UserDTO dto)
	{
		try {
			Users seller =new Users();
			//data from dto
			seller.setName(dto.getName());
			seller.setContactNo(dto.getContactNo());
			seller.setEmail(dto.getEmail());
			seller.setPassword(dto.getPassword());
			seller.setGender(dto.getGender());
			seller.setPanCard(dto.getPanCard());
			seller.setAadharNo(dto.getAadharNo());
			seller.setGstNo(dto.getGstNo());
			seller.setAddress(dto.getAddress());
			
			//manual data
			seller.setLoginStatus(LoginStatus.INACTIVE);
			seller.setUserRole(UserRole.SELLER);
			seller.setUserStatus(UserStatus.UNBLOCKED);
			seller.setRegDate(LocalDateTime.now());
			
			//otp verification & authentication
			String otp=generateOTP();
			seller.setOtp(otp);
			seller.setExpiryTime(LocalDateTime.now().plusMinutes(5));
			seller.setVerified(false);
			
			emailService.sendRegistrationOtp(seller, otp);
			userRepo.save(seller);
			System.err.println(otp+"OTP for email"+seller.getEmail());
	
		} catch (Exception e) {
			System.err.println("error from service : "+e.getMessage());
			throw new RuntimeException("Somthing went wrong, please try again later");
			// TODO: handle exception
		}
	}
	
	
	public boolean verifyOTP(String email, String otp) throws Exception
	{
		Users user = userRepo.findByEmail(email);
		if(user.getOtp().equals(otp)&& LocalDateTime.now().isBefore(user.getExpiryTime()))
		{
			user.setVerified(true);
			emailService.sendRegistrationSuccessEmail(user, user.getPassword());
			userRepo.save(user);
			return true;
		}
		return false;
	}
	
	public void ResendOTP(String email)
	{
		try {
			String otp = generateOTP();
			Users user = userRepo.findByEmail(email);
			user.setExpiryTime(LocalDateTime.now().plusMinutes(5));
			user.setOtp(otp);
			System.err.println("Resend OTP:"+otp);
			emailService.sendRegistrationOtp(user, otp);
			userRepo.save(user);
		} catch (Exception e) {
			throw new RuntimeException(e.getMessage());
			// TODO: handle exception
		}
	}
	
	public void changePassword(Users user, String oldPass, String newPass, String confirmPass )
	{
		try {
			if(!newPass.equals(confirmPass))
			{
				throw new RuntimeException("New Password and confrim password are not same");
			}
			if(newPass.equals(user.getPassword()))
			{
				throw new RuntimeException("new Password can't be same as old password ");
			}
			if(!oldPass.equals(user.getPassword()))
			{
				throw new RuntimeException("Ïnvalid Old Password");
			}
			user.setPassword(confirmPass);
			userRepo.save(user);
			
		} catch (Exception e) {
			throw new RuntimeException(e.getMessage());
			// TODO: handle exception
		}
	}
	
	
	public void updateUserStatus(long id)
	{
		Users user = userRepo.findById(id).orElseThrow(()->new RuntimeException("User Not found"));
		if(user.getUserStatus().equals(UserStatus.BLOCKED))
		{
			user.setUserStatus(UserStatus.UNBLOCKED);
			//update product
			if(user.getUserRole().equals(UserRole.SELLER))
			{
				productService.setProductVisibility(user, true);
			}
		}
		else if(user.getUserStatus().equals(UserStatus.UNBLOCKED))
		{
			user.setUserStatus(UserStatus.BLOCKED);
			//update produst
			if(user.getUserRole().equals(UserRole.SELLER))
			{
				productService.setProductVisibility(user, false);
			}
		}
		userRepo.save(user);
	}
	
	public void deleteUser(long id)
	{
		Users user = userRepo.findById(id).orElseThrow(()->new RuntimeException("User Not found"));
		if(user.getUserRole().equals(UserRole.SELLER))
		{
			user.setUserStatus(UserStatus.DELETED);
			//Deactivate product also
			productService.setProductVisibility(user, false);
		}
		else
		{
			user.setUserStatus(UserStatus.DELETED);
		}
		userRepo.save(user);
	}
	
	
	public void updateProfilePic(Users user , MultipartFile profilePic) throws IOException
	{
		String storagefilenameString= UUID.randomUUID()+"_"+profilePic.getOriginalFilename();
		String uploadDir = "public/ProfilePic/";
		Path uploadPath = Paths.get(uploadDir);
		if(!Files.exists(uploadPath))
		{
			Files.createDirectories(uploadPath);
		}
		
		if(Paths.get(uploadDir+user.getProfilePic())!=null)
		{
			Files.deleteIfExists(Paths.get(uploadDir+user.getProfilePic()));
		}
		Files.copy(profilePic.getInputStream(), Paths.get(uploadDir+storagefilenameString), StandardCopyOption.REPLACE_EXISTING);
		user.setProfilePic(storagefilenameString);
		userRepo.save(user);
	}
	
	public void editProfile(Users seller)
	{
		Users existingProfile=userRepo.findById(seller.getId()).orElseThrow(null);
		
		existingProfile.setName(seller.getName());
		existingProfile.setContactNo(seller.getContactNo());
		existingProfile.setPanCard(seller.getPanCard());
		existingProfile.setAadharNo(seller.getAadharNo());
		existingProfile.setGstNo(seller.getGstNo());
		existingProfile.setAddress(seller.getAddress());
		existingProfile.setGender(seller.getGender());
		
		userRepo.save(existingProfile);
	}
	
	
	
	


}
