package com.app.TechBazaar.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.app.TechBazaar.DTO.SavedAddressDTO;
import com.app.TechBazaar.DTO.UserDTO;
import com.app.TechBazaar.Model.SavedAddress;
import com.app.TechBazaar.Model.Users;
import com.app.TechBazaar.Repository.SavedAddressRepository;
import com.app.TechBazaar.Service.SavedAddressService;
import com.app.TechBazaar.Service.UserService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/User")
public class UserController {

	@Autowired
	private HttpSession session;

	@Autowired
	private UserService userService;

	@Autowired
	private SavedAddressService addressService;

	@Autowired
	private SavedAddressRepository addressRepo;
	
	

	@GetMapping("/")
	public String showDashboard() {
		if (session.getAttribute("loggedInUser") == null) {
			return "redirect:/Login";
		}
		return "index";
	}

	@GetMapping("/logout")
	public String Logout() {
		session.invalidate();
		return "redirect:/Login";
	}

	

	@GetMapping("/ManageAddress")
	public String showManageAddress(Model model, HttpSession session) {

		if (session.getAttribute("loggedInUser") == null) {
			return "redirect:/Login";
		}
		Users user = (Users) session.getAttribute("loggedInUser");
		model.addAttribute("dto", new SavedAddressDTO());
		List<SavedAddress> address = addressRepo.findByUser(user);
		model.addAttribute("address", address);
		return "User/ManageAddress";
	}

	@PostMapping("/ManageAddress")
	public String ManageAddress(@ModelAttribute("dto") SavedAddressDTO dto, HttpSession session,
			RedirectAttributes attributes) {

		Users user = (Users) session.getAttribute("loggedInUser");
		addressService.saveNewAddress(dto, user);
		attributes.addFlashAttribute("msg", "Adress successfully  saved");
		return "redirect:/User/ManageAddress";
	}

	@GetMapping("/ChangePassword")
	public String showChangePassword() {
		if (session.getAttribute("loggedInUser") == null) {
			return "redirect:/Login";
		}
		return "User/ChangePassword";
	}

	@PostMapping("/ChangePassword")
	public String ChangePassword(HttpServletRequest request, RedirectAttributes attributes) {
		try {
			String newPassword = request.getParameter("newPass");
			String oldPassword = request.getParameter("oldPass");
			String confirmPassword = request.getParameter("confirmPass");
			Users buyer = (Users) session.getAttribute("loggedInUser");
			userService.changePassword(buyer, oldPassword, newPassword, confirmPassword);
			attributes.addFlashAttribute("msg", "Password successfully changed");
			return "redirect:/Login";
		} catch (Exception e) {
			attributes.addFlashAttribute("msg", e.getMessage());
			return "redirect:/User/ChangePassword";
			// TODO: handle exception
		}
	}

	@GetMapping("/Profile")
	public String showEditProfile(Model model) {
		if (session.getAttribute("loggedInUser") == null) {
			return "redirect:/Login";
		}
		Users user = (Users) session.getAttribute("loggedInUser");
		model.addAttribute("dto", user);
		return "User/Profile";
	}

	@PostMapping("/Profile")
	public String EditProfile(@ModelAttribute("dto") Users user, RedirectAttributes attributes) {
		try {
			userService.editProfile(user);
			attributes.addFlashAttribute("msg", "Edit successfully");

		} catch (Exception e) {
			attributes.addFlashAttribute("msg", e.getMessage());
			// TODO: handle exception
		}
		return "redirect:/Login";
	}
	
	@GetMapping("/EditAddress/{id}")
	public String ShowEditAddress(@PathVariable long id , Model model)
	{
		if(session.getAttribute("loggedInUser")==null)
		{
			return "redirect:/Login";
		}
		SavedAddress address= addressService.getById(id);
		model.addAttribute("dto", address);
		return "User/EditAddress";
	}
	
	@PostMapping("/EditAddress")
	public String editAddress(@ModelAttribute("dto") SavedAddress address, RedirectAttributes attributes)
	{
		try {
			addressService.savedAddress(address);
			attributes.addFlashAttribute("msg", "Edit Successfully");
		} catch (Exception e) {
			attributes.addFlashAttribute("msg",e.getMessage());
			// TODO: handle exception
		}
		return "redirect:/User/";
	}
	
	
	@GetMapping("deleteAddress/{id}")
	public String deleteAddress(@PathVariable long id, HttpServletRequest request, RedirectAttributes attributes)
	{
		try {
			addressService.deleteAddress(id);
			attributes.addFlashAttribute("msg", "Deleted Succesfully");
		} catch (Exception e) {
			attributes.addFlashAttribute("msg", e.getMessage());
			// TODO: handle exception
		}
		String referer=request.getHeader("Referer");
		return "redirect:"+referer;	
	}
	

	

}
