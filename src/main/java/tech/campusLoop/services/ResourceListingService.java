package tech.campusLoop.services;

import org.springframework.web.multipart.MultipartFile;

import tech.campusLoop.dto.PostResourceDTO;
import tech.campusLoop.entity.ResourceListingEntity;

public interface ResourceListingService {
	ResourceListingEntity saveResource(String realpath,MultipartFile multipartFile,PostResourceDTO postResourceDTO) throws Exception;
}
