package tech.campusLoop.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;
import tech.campusLoop.dto.StudentsDTO;

@Controller
@RequestMapping("/students")
public class StudentController {
	
	@GetMapping("/studentHome")
	public String openStudentHome() {
		return "students";
	}
	
	
	@GetMapping("/createListining")
	public String createListening(Model model,RedirectAttributes redirectAttributes){
	
		model.addAttribute("showForm",true);
		model.addAttribute("studentsData",new StudentsDTO());
		return "students";
		
	}
	
	@PostMapping("/submitResourceData")
	public String submitResourceData(@ModelAttribute("studentsData") @Valid StudentsDTO studentsDTO, BindingResult bindingResult,Model model,RedirectAttributes redirectAttributes) {
		
		
		if(studentsDTO.getResourceimg()==null || studentsDTO.getResourceimg().isEmpty()) {
			bindingResult.rejectValue("resourceimg","filere_quired","Please choose file");
			
		}
		MultipartFile multipartFile = studentsDTO.getResourceimg();
		long size = multipartFile.getSize();
		
		if(size>(2*1024*1024)) {
			bindingResult.rejectValue("resourceimg","file_size","File size must not exceed 2MB");
		}
		
		String contentType = multipartFile.getContentType().toString().toLowerCase();
		System.out.println(contentType);
		if(!studentsDTO.getResourceimg().isEmpty() && (!contentType.contains("png") && !contentType.contains("jpg") && !contentType.contains("jpeg"))) {
			bindingResult.rejectValue("resourceimg","file_Type","File should be in PNG/JPG/JPEG format");
		}
		
		
		if(bindingResult.hasErrors()) {
			model.addAttribute("showForm",true);
			 return "students";
		}
		
		System.out.println(studentsDTO);
		
		redirectAttributes.addFlashAttribute("postDoneMSg","Your Resource Posted Successfuly");
		return "redirect:studentHome";
	}
	
}
