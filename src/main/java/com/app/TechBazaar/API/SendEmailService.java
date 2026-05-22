package com.app.TechBazaar.API;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import com.app.TechBazaar.Model.Orders;
import com.app.TechBazaar.Model.Users;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class SendEmailService {
	@Autowired
	private JavaMailSender mailSender;
	public void sendRegistrationOtp(Users user,String otp) 
	{
		String subject = "Tech Bazar - Registration OTP Verification";

		String msg = "<!DOCTYPE html>"
		        + "<html>"
		        + "<head>"
		        + "<meta charset='UTF-8'>"
		        + "<meta name='viewport' content='width=device-width, initial-scale=1.0'>"
		        + "</head>"
		        + "<body style='margin:0;padding:0;background-color:#f4f6f9;font-family:Arial,Helvetica,sans-serif;'>"

		        + "<table width='100%' cellpadding='0' cellspacing='0'>"
		        + "<tr>"
		        + "<td align='center'>"

		        + "<table width='500' cellpadding='0' cellspacing='0' style='background:#ffffff;margin:40px auto;border-radius:12px;overflow:hidden;box-shadow:0 10px 25px rgba(0,0,0,0.1);'>"

		        // Header
		        + "<tr>"
		        + "<td style='background:linear-gradient(135deg,#0b8dc9,#000000);padding:25px;text-align:center;color:white;'>"
		        + "<h2 style='margin:0;'>Tech Bazar</h2>"
		        + "<p style='margin:5px 0 0;font-size:14px;'>Secure Registration Verification</p>"
		        + "</td>"
		        + "</tr>"

		        // Body
		        + "<tr>"
		        + "<td style='padding:30px;text-align:center;color:#333;'>"
		        + "<h3>Hello " + user.getName() + ",</h3>"
		        + "<p style='font-size:15px;'>Thank you for registering with <b>Tech Bazar</b>.<br>"
		        + "Please use the OTP below to verify your account:</p>"

		        // OTP Box
		        + "<div style='margin:25px auto;padding:15px 0;font-size:28px;"
		        + "letter-spacing:5px;font-weight:bold;background:#f0f8ff;"
		        + "border-radius:8px;color:#0b8dc9;width:220px;'>"
		        + otp
		        + "</div>"

		        + "<p style='font-size:14px;color:#555;'>This OTP is valid for <b>5 minutes</b> only.</p>"
		        + "<p style='font-size:13px;color:#999;margin-top:25px;'>"
		        + "If you did not request this OTP, please ignore this email."
		        + "</p>"
		        + "</td>"
		        + "</tr>"

		        // Footer
		        + "<tr>"
		        + "<td style='background:#f4f6f9;padding:15px;text-align:center;font-size:12px;color:#888;'>"
		        + "© 2026 Tech Bazar | All Rights Reserved"
		        + "</td>"
		        + "</tr>"

		        + "</table>"
		        + "</td>"
		        + "</tr>"
		        + "</table>"

		        + "</body>"
		        + "</html>";
		
		try {
			MimeMessage mimeMessage = mailSender.createMimeMessage();
			MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);
			helper.setTo(user.getEmail());
			helper.setSubject(subject);
			helper.setText(msg,true);
			
			mailSender.send(mimeMessage);
		} catch (Exception e) {
			throw new RuntimeException(e.getMessage());
			// TODO: handle exception
		}
		
	}
	
	public void sendRegistrationSuccessEmail(Users user, String password) {

	    String subject = "Welcome to Tech Bazar 🎉 Registration Successful";

	    String msg = "<!DOCTYPE html>"
	            + "<html>"
	            + "<head>"
	            + "<meta charset='UTF-8'>"
	            + "<meta name='viewport' content='width=device-width, initial-scale=1.0'>"
	            + "</head>"
	            + "<body style='margin:0;padding:0;background-color:#f4f6f9;font-family:Arial,Helvetica,sans-serif;'>"

	            + "<table width='100%' cellpadding='0' cellspacing='0'>"
	            + "<tr><td align='center'>"

	            + "<table width='500' cellpadding='0' cellspacing='0' "
	            + "style='background:#ffffff;margin:40px auto;border-radius:12px;"
	            + "overflow:hidden;box-shadow:0 10px 25px rgba(0,0,0,0.1);'>"

	            // Header
	            + "<tr>"
	            + "<td style='background:linear-gradient(135deg,#0b8dc9,#000000);"
	            + "padding:25px;text-align:center;color:white;'>"
	            + "<h2 style='margin:0;'>Tech Bazar</h2>"
	            + "<p style='margin:5px 0 0;font-size:14px;'>Your Trusted Technology Partner</p>"
	            + "</td>"
	            + "</tr>"

	            // Body
	            + "<tr>"
	            + "<td style='padding:30px;text-align:center;color:#333;'>"
	            + "<h3>Welcome " + user.getName() + " 🎉</h3>"
	            + "<p style='font-size:15px;'>"
	            + "Your registration has been completed successfully."
	            + "</p>"
	            +"<h3>Your Password is "+user.getPassword()+"</h3>"

	            + "<p style='font-size:15px;'>"
	            + "You can now explore our premium tech products, "
	            + "exclusive offers and fast delivery services."
	            + "</p>"

	            // Success Box
	            + "<div style='margin:25px auto;padding:15px;"
	            + "background:#eaf6ff;border-radius:8px;"
	            + "color:#0b8dc9;font-weight:bold;'>"
	            + "✔ Account Verified Successfully"
	            + "</div>"

	            // Button
	            + "<a href='http://localhost:8080/login' "
	            + "style='display:inline-block;margin-top:15px;"
	            + "padding:12px 25px;background:#0b8dc9;"
	            + "color:white;text-decoration:none;border-radius:25px;"
	            + "font-weight:600;'>Login Now</a>"

	            + "<p style='font-size:13px;color:#999;margin-top:25px;'>"
	            + "If you have any questions, feel free to contact our support team."
	            + "</p>"

	            + "</td>"
	            + "</tr>"

	            // Footer
	            + "<tr>"
	            + "<td style='background:#f4f6f9;padding:15px;"
	            + "text-align:center;font-size:12px;color:#888;'>"
	            + "© 2026 Tech Bazar | All Rights Reserved"
	            + "</td>"
	            + "</tr>"

	            + "</table>"
	            + "</td></tr></table>"

	            + "</body>"
	            + "</html>";

	    try {
	        MimeMessage mimeMessage = mailSender.createMimeMessage();
	        MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);
	        helper.setTo(user.getEmail());
	        helper.setSubject(subject);
	        helper.setText(msg, true);

	        mailSender.send(mimeMessage);

	    } catch (Exception e) {
	        throw new RuntimeException(e.getMessage());
	    }
	}
	
	public void sendResendOtp(Users user, String otp)
	{
		
		    String subject = "Tech Bazar - OTP Resent 🔐";

		    String msg = "<!DOCTYPE html>"
		            + "<html>"
		            + "<head>"
		            + "<meta charset='UTF-8'>"
		            + "<meta name='viewport' content='width=device-width, initial-scale=1.0'>"
		            + "</head>"
		            + "<body style='margin:0;padding:0;background-color:#f4f6f9;font-family:Arial,Helvetica,sans-serif;'>"

		            + "<table width='100%' cellpadding='0' cellspacing='0'>"
		            + "<tr><td align='center'>"

		            + "<table width='500' cellpadding='0' cellspacing='0' "
		            + "style='background:#ffffff;margin:40px auto;border-radius:12px;"
		            + "overflow:hidden;box-shadow:0 10px 25px rgba(0,0,0,0.1);'>"

		            // Header
		            + "<tr>"
		            + "<td style='background:linear-gradient(135deg,#0b8dc9,#000000);"
		            + "padding:25px;text-align:center;color:white;'>"
		            + "<h2 style='margin:0;'>Tech Bazar</h2>"
		            + "<p style='margin:5px 0 0;font-size:14px;'>OTP Verification</p>"
		            + "</td>"
		            + "</tr>"

		            // Body
		            + "<tr>"
		            + "<td style='padding:30px;text-align:center;color:#333;'>"
		            + "<h3>Hello " + user.getName() + ",</h3>"
		            + "<p style='font-size:15px;'>"
		            + "As requested, we have resent your OTP for account verification."
		            + "</p>"

		            // OTP Box
		            + "<div style='margin:25px auto;padding:15px 0;font-size:28px;"
		            + "letter-spacing:5px;font-weight:bold;background:#f0f8ff;"
		            + "border-radius:8px;color:#0b8dc9;width:220px;'>"
		            + otp
		            + "</div>"

		            + "<p style='font-size:14px;color:#555;'>"
		            + "This OTP is valid for <b>5 minutes</b> only."
		            + "</p>"

		            + "<p style='font-size:13px;color:#999;margin-top:25px;'>"
		            + "If you did not request this OTP, please ignore this email."
		            + "</p>"

		            + "</td>"
		            + "</tr>"

		            // Footer
		            + "<tr>"
		            + "<td style='background:#f4f6f9;padding:15px;"
		            + "text-align:center;font-size:12px;color:#888;'>"
		            + "© 2026 Tech Bazar | All Rights Reserved"
		            + "</td>"
		            + "</tr>"
		            + "</table>"
		            + "</td></tr></table>"
		            + "</body>"
		            + "</html>";

		    try {
		        MimeMessage mimeMessage = mailSender.createMimeMessage();
		        MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);
		        helper.setTo(user.getEmail());
		        helper.setSubject(subject);
		        helper.setText(msg, true);

		        mailSender.send(mimeMessage);

		    } catch (Exception e) {
		        throw new RuntimeException(e.getMessage());
		    }
		}
	
	    public void sendOrderConfirmEmail(Users user, Orders order)
	     {
	    String subject = "Tech Bazar - Order Confirmed ✅";

	    String msg = "<!DOCTYPE html>"
	            + "<html>"
	            + "<head>"
	            + "<meta charset='UTF-8'>"
	            + "<meta name='viewport' content='width=device-width, initial-scale=1.0'>"
	            + "</head>"
	            + "<body style='margin:0;padding:0;background-color:#f4f6f9;font-family:Arial,Helvetica,sans-serif;'>"

	            + "<table width='100%' cellpadding='0' cellspacing='0'>"
	            + "<tr><td align='center'>"

	            + "<table width='500' cellpadding='0' cellspacing='0'"
	            + " style='background:#ffffff;margin:40px auto;border-radius:12px;"
	            + "overflow:hidden;box-shadow:0 10px 25px rgba(0,0,0,0.1);'>"

	            // Header
	            + "<tr>"
	            + "<td style='background:linear-gradient(135deg,#0b8dc9,#000000);"
	            + "padding:25px;text-align:center;color:white;'>"
	            + "<h2 style='margin:0;'>Tech Bazar</h2>"
	            + "<p style='margin:5px 0 0;font-size:14px;'>Order Confirmation</p>"
	            + "</td>"
	            + "</tr>"

	            // Body
	            + "<tr>"
	            + "<td style='padding:30px;text-align:center;color:#333;'>"

	            + "<h3>Hello " + user.getName() + ",</h3>"

	            + "<p style='font-size:15px;'>"
	            + "Good news! Your order has been <b>confirmed by the seller</b>."
	            + "</p>"

	            // Order Box
	            + "<div style='margin:25px auto;padding:20px;background:#f0f8ff;"
	            + "border-radius:8px;width:300px;text-align:left;'>"

	            + "<p><b>Order ID:</b> " + order.getId() + "</p>"
	            + "<p><b>Product:</b> " + order.getProduct().getProductName() + "</p>"
	            + "<p><b>Quantity:</b> " + order.getQuantity() + "</p>"
	            + "<p><b>Total Price:</b> ₹" + order.getFinalAmount() + "</p>"
	            + "<p><b>Status:</b> Confirmed</p>"

	            + "</div>"

	            + "<p style='font-size:14px;color:#555;'>"
	            + "Your order will be shipped soon. Thank you for shopping with us."
	            + "</p>"

	            + "</td>"
	            + "</tr>"

	            // Footer
	            + "<tr>"
	            + "<td style='background:#f4f6f9;padding:15px;"
	            + "text-align:center;font-size:12px;color:#888;'>"
	            + "© 2026 Tech Bazar | All Rights Reserved"
	            + "</td>"
	            + "</tr>"

	            + "</table>"
	            + "</td></tr></table>"
	            + "</body>"
	            + "</html>";

	    try {
	        MimeMessage mimeMessage = mailSender.createMimeMessage();
	        MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);

	        helper.setTo(user.getEmail());
	        helper.setSubject(subject);
	        helper.setText(msg, true);

	        mailSender.send(mimeMessage);

	    } catch (Exception e) {
	        throw new RuntimeException(e.getMessage());
	    }
	}
	    
	    public void sendOrderDeliveredEmail(Users user, Orders order)
	    {
	        String subject = "Tech Bazar - Order Delivered 🎉";

	        String msg = "<!DOCTYPE html>"
	                + "<html>"
	                + "<head>"
	                + "<meta charset='UTF-8'>"
	                + "<meta name='viewport' content='width=device-width, initial-scale=1.0'>"
	                + "</head>"
	                + "<body style='margin:0;padding:0;background-color:#f4f6f9;font-family:Arial,Helvetica,sans-serif;'>"

	                + "<table width='100%' cellpadding='0' cellspacing='0'>"
	                + "<tr><td align='center'>"

	                + "<table width='500' cellpadding='0' cellspacing='0' "
	                + "style='background:#ffffff;margin:40px auto;border-radius:12px;"
	                + "overflow:hidden;box-shadow:0 10px 25px rgba(0,0,0,0.1);'>"

	                // Header
	                + "<tr>"
	                + "<td style='background:linear-gradient(135deg,#0b8dc9,#000000);"
	                + "padding:25px;text-align:center;color:white;'>"
	                + "<h2 style='margin:0;'>Tech Bazar</h2>"
	                + "<p style='margin:5px 0 0;font-size:14px;'>Order Delivered</p>"
	                + "</td>"
	                + "</tr>"

	                // Body
	                + "<tr>"
	                + "<td style='padding:30px;color:#333;'>"

	                + "<h3>Hello " + user.getName() + ",</h3>"

	                + "<p style='font-size:15px;'>"
	                + "Great news! Your order has been "
	                + "<b style='color:green;'>successfully delivered</b>."
	                + "</p>"

	                // Order Details Box
	                + "<div style='margin:25px 0;padding:20px;background:#f0f8ff;"
	                + "border-radius:8px;font-size:15px;'>"

	                + "<p><b>Order ID:</b> " + order.getId() + "</p>"
	                + "<p><b>Product:</b> " + order.getProduct().getProductName() + "</p>"
	                + "<p><b>Total Price:</b> ₹" + order.getFinalAmount() + "</p>"

	                + "</div>"

	                + "<p style='font-size:14px;'>"
	                + "We hope you enjoy your purchase. Thank you for shopping with us ❤️"
	                + "</p>"

	                + "<p style='font-size:13px;color:#999;margin-top:25px;'>"
	                + "If you have any issues with your order, please contact our support team."
	                + "</p>"

	                + "</td>"
	                + "</tr>"

	                // Footer
	                + "<tr>"
	                + "<td style='background:#f4f6f9;padding:15px;"
	                + "text-align:center;font-size:12px;color:#888;'>"
	                + "© 2026 Tech Bazar | All Rights Reserved"
	                + "</td>"
	                + "</tr>"

	                + "</table>"
	                + "</td></tr></table>"
	                + "</body>"
	                + "</html>";

	        try {
	            MimeMessage mimeMessage = mailSender.createMimeMessage();
	            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);

	            helper.setTo(user.getEmail());
	            helper.setSubject(subject);
	            helper.setText(msg, true);

	            mailSender.send(mimeMessage);

	        } catch (Exception e) {
	            throw new RuntimeException(e.getMessage());
	        }
	    }
	    public void sendOrderReturnEmail(Users user, Orders order)
	    {
	        String subject = "Tech Bazar - Return Request Approved 🔄";

	        String msg = "<html>"
	                + "<body style='font-family:Arial;background:#f4f6f9;padding:20px;'>"
	                + "<div style='max-width:500px;margin:auto;background:white;padding:30px;border-radius:10px;'>"

	                + "<h2 style='color:#0b8dc9;'>Tech Bazar</h2>"

	                + "<h3>Hello " + user.getName() + ",</h3>"

	                + "<p>Your <b>return request has been approved</b>.</p>"

	                + "<p><b>Order ID:</b> " + order.getId() + "</p>"
	                + "<p><b>Product:</b> " + order.getProduct().getProductName() + "</p>"
	                + "<p><b>Quantity:</b> " + order.getQuantity() + "</p>"
	                + "<p><b>Total Amount:</b> ₹" + order.getFinalAmount() + "</p>"
	                + "<p><b>Status:</b> Return Initiated</p>"

	                + "<p>Our team will arrange the pickup soon. "
	                + "After verification, your refund will be processed.</p>"

	                + "<hr>"
	                + "<p style='font-size:12px;color:gray;'>© 2026 Tech Bazar | All Rights Reserved</p>"

	                + "</div>"
	                + "</body>"
	                + "</html>";

	        try {
	            MimeMessage mimeMessage = mailSender.createMimeMessage();
	            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);

	            helper.setTo(user.getEmail());
	            helper.setSubject(subject);
	            helper.setText(msg, true);

	            mailSender.send(mimeMessage);

	        } catch (Exception e) {
	            throw new RuntimeException(e.getMessage());
	        }
	    }
}
