package tech.campusLoop.exceptions;

import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.multipart.MaxUploadSizeExceededException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpServletRequest;

@ControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(Exception.class)
	public String handleGeneralException(Exception e,RedirectAttributes redirectAttributes,HttpServletRequest httpServletRequest) {
		String header = httpServletRequest.getHeader("referer");
		redirectAttributes.addFlashAttribute("result", "Something went wrong..");
		
		return "redirect:"+header;
	}
	
	@ExceptionHandler(MaxUploadSizeExceededException.class)
	public String handleMaxFileException(Exception e,RedirectAttributes redirectAttributes,HttpServletRequest httpServletRequest) {
		String header = httpServletRequest.getHeader("Referer");
		System.out.println(header); 
		redirectAttributes.addFlashAttribute("fileError","File size must not axceed 5MB");
		return "redirect:"+header;
	}
}
