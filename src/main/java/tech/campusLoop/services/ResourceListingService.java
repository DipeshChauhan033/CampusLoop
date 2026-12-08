package tech.campusLoop.services;

import java.util.List;
import java.util.Optional;

import org.springframework.web.multipart.MultipartFile;

import tech.campusLoop.dto.PostResourceDTO;
import tech.campusLoop.entity.ResourceListingEntity;

public interface ResourceListingService {
	ResourceListingEntity saveResource(String realpath,MultipartFile multipartFile,PostResourceDTO postResourceDTO) throws Exception;
	
	List<ResourceListingEntity> readAllResources();
	
	Optional<ResourceListingEntity> readResource(int id);
	
	ResourceListingEntity updatePostedResourceDetails(String uploadPath,MultipartFile multipartFile, PostResourceDTO postResourceDTO ,int id,String oldFileName) throws Exception;
	
	void deleteResource(int resourceId,String filename,String uploadPath);
}
