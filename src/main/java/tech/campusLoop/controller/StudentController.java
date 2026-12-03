package tech.campusLoop.controller;

import java.io.File;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import tech.campusLoop.dto.PostResourceDTO;
import tech.campusLoop.services.ResourceListingService;

@Controller
@RequestMapping("/students")
public class StudentController {
	
	@Autowired
	private ResourceListingService resourceListingService;
	
	@GetMapping("/studentHome")
	public String openStudentHome() {
		return "students";
	}
	
	
	@GetMapping("/createListining")
	public String createListening(Model model,RedirectAttributes redirectAttributes){
	
		model.addAttribute("showForm",true);
		model.addAttribute("studentsData",new PostResourceDTO());
		return "students";
		
	}
	
	@PostMapping("/submitResourceData")
	public String submitResourceData(@ModelAttribute("studentsData") @Valid PostResourceDTO postResourceDTO, BindingResult bindingResult,Model model,RedirectAttributes redirectAttributes,HttpServletRequest httpServletRequest) throws Exception {
		
		
		if(postResourceDTO.getResourceimg()==null || postResourceDTO.getResourceimg().isEmpty()) {
			bindingResult.rejectValue("resourceimg","filere_quired","Please choose file");
			
		}
		MultipartFile multipartFile = postResourceDTO.getResourceimg();
		long size = multipartFile.getSize();
		
		if(size>(2*1024*1024)) {
			bindingResult.rejectValue("resourceimg","file_size","File size must not exceed 2MB");
		}
		
		String contentType = multipartFile.getContentType().toString().toLowerCase();
		System.out.println(contentType);
		if(!postResourceDTO.getResourceimg().isEmpty() && (!contentType.contains("png") && !contentType.contains("jpg") && !contentType.contains("jpeg"))) {
			bindingResult.rejectValue("resourceimg","file_Type","File should be in PNG/JPG/JPEG format");
		}
		
		
		if(bindingResult.hasErrors()) {
			model.addAttribute("showForm",true);
			 return "students";
		}
		
		
		//Best approach store file in diffrent folder --static folder for css,js and permanetly imagies bot for userUpload
		String uploadPath = System.getProperty("user.dir")+ "/uploads/resourceListedimg/";

		File directory = new File(uploadPath);

		if (!directory.exists()) {
		    directory.mkdirs();
		}
		
		
		resourceListingService.saveResource(uploadPath, multipartFile, postResourceDTO);
		System.out.println(postResourceDTO);
		redirectAttributes.addFlashAttribute("postDoneMSg","Your Resource Posted Successfuly");
		return "redirect:studentHome";
	}
	
}
