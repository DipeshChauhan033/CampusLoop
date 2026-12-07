package tech.campusLoop.entity;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "posted_resource")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResourceListingEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int resourceid;
	
	@Column(length= 300)
	private String filename;
	
	@Column(length = 30)
	private String title;
	
	@Column(length = 35)
	private String description;
	
	private String resourceConditionStore;
	
	@Column(precision = 10, scale = 2)
	private BigDecimal price;
	
	@Column(length = 50)
	private String pickupLocation;
	
	
	private String datetime;
}
