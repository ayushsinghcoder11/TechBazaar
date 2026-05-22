package com.app.TechBazaar.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.TechBazaar.DTO.SavedAddressDTO;
import com.app.TechBazaar.Model.SavedAddress;
import com.app.TechBazaar.Model.Users;
import com.app.TechBazaar.Repository.SavedAddressRepository;

@Service
public class SavedAddressService {
	
	@Autowired
	private SavedAddressRepository addressRepo;
	
	public void saveNewAddress(SavedAddressDTO dto, Users user)
	{
		SavedAddress newAddress = new SavedAddress();
		newAddress.setName(dto.getName());
		newAddress.setContactNo(dto.getContactNo());
		newAddress.setPincode(dto.getPincode());
		newAddress.setLocality(dto.getLocality());
		newAddress.setAddress(dto.getAddress());
		newAddress.setCityDistrict(dto.getCityDistrict());
		newAddress.setState(dto.getState());
		newAddress.setLandmark(dto.getLandmark());
		newAddress.setAltContactNo(dto.getAltContactNo());
		newAddress.setAddressType(dto.getAddressType());
		newAddress.setUser(user);
		newAddress.setAddedDate(LocalDateTime.now());
		
		addressRepo.save(newAddress);
		
		changeAddress(user,newAddress.getId());
		
	}
	
	public void changeAddress(Users user, long id)
	{
		List<SavedAddress> addresses= addressRepo.findAllByUser(user);
		for(SavedAddress add : addresses)
		{
			if(add.getId()==id)
			{
				add.setActive(true);
			}
			else
			{
				add.setActive(false);
			}
			addressRepo.save(add);
		}
	}
	
	public void savedAddress(SavedAddress address)
	{
		SavedAddress existing = addressRepo.findById(address.getId()).orElseThrow(()-> new RuntimeException("Address not found"));
		
		//update fields
		existing.setName(address.getName());
		existing.setContactNo(address.getContactNo());
		existing.setPincode(address.getPincode());
		existing.setLocality(address.getLocality());
		existing.setAddress(address.getAddress());
		//existing.s
		existing.setState(address.getState());
		existing.setLandmark(address.getLandmark());
		existing.setAltContactNo(address.getAltContactNo());
		existing.setAddressType(address.getAddressType());
		
		addressRepo.save(existing);
		
	}

	public SavedAddress getById(Long id)
	{
	    return addressRepo.findById(id)
	            .orElseThrow(() -> new RuntimeException("Address not found"));
	}
	
	public void deleteAddress(long id)
	{
		addressRepo.deleteById(id);
	}

}
