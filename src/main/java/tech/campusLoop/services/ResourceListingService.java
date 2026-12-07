package tech.campusLoop.services;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import tech.campusLoop.dto.PostResourceDTO;
import tech.campusLoop.entity.ResourceListingEntity;

public interface ResourceListingService {
	ResourceListingEntity saveResource(String realpath,MultipartFile multipartFile,PostResourceDTO postResourceDTO) throws Exception;
	
	List<ResourceListingEntity> readAllResources();
}
