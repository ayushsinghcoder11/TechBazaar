package com.app.TechBazaar.Service;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.app.TechBazaar.DTO.FeedbackDTO;
import com.app.TechBazaar.Model.Feedback;
import com.app.TechBazaar.Model.Orders;
import com.app.TechBazaar.Model.Products;
import com.app.TechBazaar.Model.Users;
import com.app.TechBazaar.Repository.FeedbackRepository;
import com.app.TechBazaar.Repository.OrderRepository;
import com.app.TechBazaar.Repository.ProductRepository;

@Service
public class FeedbackService {
	
	@Autowired
	private FeedbackRepository feedbackRepo;
	
	@Autowired
	private ProductRepository productRepo;
	
	@Autowired
	private UserService userService;
	
	@Autowired
	private OrderRepository orderRepo;
	
	
	
	private final String uploadDir = "public/feedbackimage/";
	
	public void savedFeedback(Users user , long orderId, FeedbackDTO dto) throws IOException {
		Feedback feedback = new Feedback();
		
		Orders order = orderRepo.findById(orderId).orElseThrow(()->new RuntimeException());
		Products product = order.getProduct();
		
		//File Uploading
		String storageFileName = null;

	    if (dto.getImage() != null && 
	        !dto.getImage().isEmpty()) {

	        String originalName = dto.getImage().getOriginalFilename();
	        storageFileName = UUID.randomUUID() + "_" + originalName;

	        Path uploadPath = Paths.get(uploadDir);

	        if (!Files.exists(uploadPath)) {
	            Files.createDirectories(uploadPath);
	        }

	        try (InputStream inputStream = dto.getImage().getInputStream()) {
	            Files.copy(inputStream,
	                       uploadPath.resolve(storageFileName),
	                       StandardCopyOption.REPLACE_EXISTING);
	        }
	    }
		
		feedback.setRating(dto.getRating());
		feedback.setMessage(dto.getMessage());
		feedback.setImage(storageFileName);
		feedback.setSubmitAt(LocalDateTime.now());
		feedback.setActive(true);
		feedback.setUser(user);
		feedback.setProduct(product);
		feedback.setSeller(product.getSeller());
		feedback.setOrder(order);
	    
	    
		feedbackRepo.save(feedback);
		
		
	}
	public void deleteFeedback(Long id)
	{
		feedbackRepo.deleteById(id);
		
	}
}