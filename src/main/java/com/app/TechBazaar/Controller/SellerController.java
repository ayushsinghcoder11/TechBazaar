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

import com.app.TechBazaar.DTO.ProductDTO;
import com.app.TechBazaar.Model.Feedback;
import com.app.TechBazaar.Model.Orders;
import com.app.TechBazaar.Model.Orders.OrderStatus;
import com.app.TechBazaar.Model.ProductCategory;
import com.app.TechBazaar.Model.Products;
import com.app.TechBazaar.Model.Users;
import com.app.TechBazaar.Repository.FeedbackRepository;
import com.app.TechBazaar.Repository.OrderRepository;
import com.app.TechBazaar.Repository.ProductCategoryRepository;
import com.app.TechBazaar.Repository.ProductRepository;
import com.app.TechBazaar.Repository.UserRepository;
import com.app.TechBazaar.Service.OrderService;
import com.app.TechBazaar.Service.ProductService;
import com.app.TechBazaar.Service.UserService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/Seller")
public class SellerController {
	
	@Autowired
	private UserRepository userRepo;
	
	@Autowired
	private UserService userService;
	
	@Autowired
	private HttpSession session;
	
	@Autowired
	private ProductService productService;
	
	@Autowired
	private ProductCategoryRepository productCategoryRepo;
	
	@Autowired
	private ProductRepository productRepo;
	
	@Autowired
	private OrderRepository orderRepo;
	
	@Autowired
	private OrderService orderService;
	
	@Autowired
	private FeedbackRepository feedbackRepo;
	
	@GetMapping("/Dashboard")
	public String showDashboard(Model model)
	{
		Users seller = (Users) session.getAttribute("loggedInSeller");
		if(seller==null)
		{
			return "redirect:/Login";
		}
		model.addAttribute("totalProducts", productRepo.countBySeller(seller));
		model.addAttribute("totalOrders", orderRepo.countBySeller(seller));
		model.addAttribute("completedOrders", orderRepo.countBySellerAndOrderStatus(seller,OrderStatus.DELIVERED));
		model.addAttribute("cancelledOrders", orderRepo.countBySellerAndOrderStatus(seller,OrderStatus.CANCELLED));
		
		List<Orders> recentOrders = orderRepo.findTop5BySellerOrderByOrderedAtDesc(seller);
		model.addAttribute("recentOrders", recentOrders);
		
		model.addAttribute("topProduct", orderRepo.getTopSellingProductBySeller(seller));
		model.addAttribute("monthlyRevenue", orderRepo.getCurrentMonthRevenueBySeller(seller));
		model.addAttribute("totalRevenue", orderRepo.getTotalRevenueBySeller(seller));
		model.addAttribute("inStockRevenue", productRepo.getTotalInStockRevenueBySeller(seller));
		
		return "Seller/Dashboard";
	}
	
	@GetMapping("/ChangePassword")
	public String showChangePassword()
	{
		if(session.getAttribute("loggedInSeller")==null)
		{
			return "redirect:/Login";
		}
		return "Seller/ChangePassword";
	}
	
	@GetMapping("/AddProduct")
	public String showStringAddProduct(Model model)
	{
		if(session.getAttribute("loggedInSeller")==null)
		{
			return "redirect:/Login";
		}
		List<ProductCategory> categories = productCategoryRepo.findAll();
		model.addAttribute("categories", categories);
		model.addAttribute("productDto", new ProductDTO());
		return "Seller/AddProduct";
	}
	
	@PostMapping("/AddProduct")
	public String AddProduct(@ModelAttribute("productDto") ProductDTO dto, @RequestParam("productMultiImages") MultipartFile[] productImages, RedirectAttributes attributes)
	{
		try {
			
			Users seller =(Users) session.getAttribute("loggedInSeller");
			productService.saveProduct(dto, productImages, seller);
			attributes.addFlashAttribute("msg", "Product successfully added");
			
		} catch (Exception e) {
			attributes.addFlashAttribute("msg", e.getMessage());
			// TODO: handle exception
		}
		return "redirect:/Seller/AddProduct";
	}
	
	@GetMapping("/ManageProduct")
	public String showManageProduct(Model model)
	{
		if(session.getAttribute("loggedInSeller")==null)
		{
			return "redirect:/Login";
		}
		Users seller= (Users) session.getAttribute("loggedInSeller");
		List<Products> products = productRepo.findAllBySeller(seller);
		model.addAttribute("products", products);
		return "Seller/ManageProduct";
	}
	
	
	
	@GetMapping("ProductVisibility/{id}")
	public String ProductVisibility(@PathVariable long id)
	{
		productService.ProductVisibility(id);
		return "redirect:/Seller/ManageProduct";
	}
	
	@GetMapping("/ManageOrders")
	public String showManageOrder(@RequestParam(value = "selectedStatus", required = false) OrderStatus orderStatus, Model model)
	{
		
		Users user = (Users) session.getAttribute("loggedInSeller");
		if(user==null)
		{
			return "redirect:/Login";
		}
	if(orderStatus!=null)
	{
		List<Orders> orders = orderRepo.findAllBySellerAndOrderStatus(user,orderStatus);
		model.addAttribute("orders", orders);
	}
	else
	{
		List<Orders> orders = orderRepo.findAllBySeller(user);
		model.addAttribute("orders", orders);
	}
		model.addAttribute("orderStatus", Orders.OrderStatus.values());
		
		return "Seller/ManageOrders";
	}
	
	@GetMapping("/UpdateOrderStatus/{id}")
	public String UpdateOrderStatus(@PathVariable("id") long id,RedirectAttributes attributes )
	{
		try {
			attributes.addFlashAttribute("msg","Order Successfully"+ orderService.updateOrderStatus(id));
			
		} catch (Exception e) {
			System.err.println(e.getMessage());
			// TODO: handle exception
		}
		return "redirect:/Seller/ManageOrders";
	}
	
	@GetMapping("/CancelOrder/{id}")
	public String CancelOrder(@PathVariable("id") long id, RedirectAttributes attributes)
	{
		try {
			orderService.cancelOrder(id);
			attributes.addFlashAttribute("msg", "Order cancelled Successfully");
			return "redirect:/Seller/ManageOrders";
		} catch (Exception e) {
			e.printStackTrace();
			attributes.addFlashAttribute("msg", e.getMessage());
			return "redirect:/Seller/ManageOrders";
			// TODO: handle exception
		}
		
		
	}
	
	
	
	
	@PostMapping("/ChangePassword")
	public String ChangePassword(HttpServletRequest request, RedirectAttributes attributes)
	{
		try {
			String newPassword=request.getParameter("newPass");
			String oldPassword=request.getParameter("oldPass");
			String confirmPass=request.getParameter("confirmPass");
			
			Users seller =(Users) session.getAttribute("loggedInSeller");
			userService.changePassword(seller, oldPassword, newPassword, confirmPass);
			attributes.addFlashAttribute("msg", "Password Successfully changed");
			return "redirect:/Login";
			
		} catch (Exception e) {
			attributes.addFlashAttribute("msg", e.getMessage());
			return "redirect:/Seller/ChangePassword";
			// TODO: handle exception
		}
		
	}
	
	@GetMapping("/UpdateProfilePic")
	public String showUpdateProfilePic()
	{
		if(session.getAttribute("loggedInSeller")==null)
		{
			return "redirect:/Login";
		}
		return "Seller/UpdateProfilePic";
	}
	
	@PostMapping("/UpdateProfilePic")
	public String UpdateProfilePic(@RequestParam("profilePic") MultipartFile profilePic, RedirectAttributes attributes)
	{
		try {
			Users seller = (Users) session.getAttribute("loggedInSeller");
			userService.updateProfilePic(seller, profilePic);
			attributes.addFlashAttribute("msg", "Proile pic updated Successfully");
		} catch (Exception e) {
			attributes.addFlashAttribute("msg", e.getMessage());
			// TODO: handle exception
		}
		return "redirect:/Seller/UpdateProfilePic";
	}
	
	@GetMapping("/EditProfile")
	public String showEditProfile(Model model)
	{
	   if(session.getAttribute("loggedInSeller")==null)
	   {
		   return "redirect:/Login";
	   }
	   Users seller =(Users) session.getAttribute("loggedInSeller");
	   model.addAttribute("dto",seller);
		return "Seller/EditProfile";
	}
	
	@PostMapping("/EditProfile")
	public String EditProfile(@ModelAttribute("dto") Users user, RedirectAttributes attributes)
	{
		try {
			userService.editProfile(user);
			attributes.addFlashAttribute("msg", "Edit successfully");
			
		} catch (Exception e) {
			attributes.addFlashAttribute("msg" ,e.getMessage());
			// TODO: handle exception
		}
		return "redirect:/Seller/Dashboard";
	}
	
	
	//logout
		@GetMapping("/Logout")
		public String Logout()
		{
			session.removeAttribute("loggedInSeller");
			return "redirect:/Login";
		}
		
		@GetMapping("/UserProfile")
		public String showFeedbacks(Model model)
		{
			if(session.getAttribute("loggedInSeller")==null)
			{
				return "redirect:/Login";
			}
			Users seller = (Users)session.getAttribute("loggedInSeller");
			List<Feedback> feedback = feedbackRepo.findAllBySeller(seller);
			model.addAttribute("feedback", feedback);
			return "Seller/UserProfile";
		}
}
