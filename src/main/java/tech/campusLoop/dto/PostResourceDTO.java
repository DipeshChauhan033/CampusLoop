package tech.campusLoop.dto;

import java.math.BigDecimal;

import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PostResourceDTO {
	private MultipartFile resourceimg;
	
	@NotBlank(message="Title cannot be empty")
	@Size(min=3, max=25, message="Invalid Titile Length")
	private String title;
	
	@NotBlank(message="Description cannot be empty")
	@Size(min=10, max=30, message="Invalid Description Length")
	private String description;
	
	@NotNull(message="Price cannot be empty")
	@Positive(message = "Price must be greater than 0")
	@Digits(integer = 8, fraction = 2, message = "Max 8 digits and 2 decimals")
	@DecimalMax(value = "99999999.99", message = "Price is too high")
	private BigDecimal price;
	
	@NotBlank(message="pickupLocation cannot be empty")
	@Size(min=10, max=40, message="Invalid pickupLocation Field Length")
	private String pickupLocation;
}
