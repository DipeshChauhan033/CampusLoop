package tech.campusLoop.services;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import jakarta.transaction.Transactional;
import tech.campusLoop.dto.PostResourceDTO;
import tech.campusLoop.entity.ResourceListingEntity;
import tech.campusLoop.repositories.ResourceListingRepository;

@Service
public class ResourceListingServiceImpl implements ResourceListingService{
	
	@Autowired
	private ResourceListingRepository resourceListingRepository;
	
	@Autowired
	private ModelMapper modelMapper;

	@Override
	@Transactional(rollbackOn = Exception.class)
	public ResourceListingEntity saveResource(String uploadPath, MultipartFile multipartFile,
			PostResourceDTO postResourceDTO) throws Exception {
		// TODO Auto-generated method stub
		ResourceListingEntity resourceListingEntity = modelMapper.map(postResourceDTO, ResourceListingEntity.class);
		
		String filename = UUID.randomUUID().toString()+LocalDateTime.now().toString().replace(":", "-") + postResourceDTO.getResourceimg().getOriginalFilename();
		resourceListingEntity.setFilename(filename);
		
		resourceListingEntity.setDatetime(LocalDateTime.now().toString());
		
		ResourceListingEntity saveEntity = resourceListingRepository.save(resourceListingEntity);
		
		
		File file = new File(uploadPath,filename);
		
		multipartFile.transferTo(file);
		
		return saveEntity;
	}

	@Override
	public List<ResourceListingEntity> readAllResources() {
		return resourceListingRepository.findAll();
	}

	@Override
	public Optional<ResourceListingEntity> readResource(int id) {
		// TODO Auto-generated method stub
		return resourceListingRepository.findById(id);
	}

	@Override
	@Transactional(rollbackOn = Exception.class)
	public ResourceListingEntity updatePostedResourceDetails(String uploadPath, MultipartFile multipartFile,
			PostResourceDTO postResourceDTO, int id, String oldFileName) throws Exception{
		// TODO Auto-generated method stub
		if(multipartFile!=null && !multipartFile.isEmpty()) {
			//New File
			ResourceListingEntity resourceListingEntity = modelMapper.map(postResourceDTO, ResourceListingEntity.class);
			resourceListingEntity.setResourceid(id);
			
			String filename = UUID.randomUUID().toString()+LocalDateTime.now().toString().replace(":", "-") + postResourceDTO.getResourceimg().getOriginalFilename();
			
			resourceListingEntity.setFilename(filename);
			resourceListingEntity.setDatetime(LocalDateTime.now().toString());
			
			ResourceListingEntity saveEntity = resourceListingRepository.save(resourceListingEntity);
			
			//Delete OLD File
			File deleteFile = new File(uploadPath+File.separator+oldFileName);
			deleteFile.delete();
			
			//New File Upload
			File file = new File(uploadPath,filename);
			multipartFile.transferTo(file);
			
			return saveEntity;
		}
		else {
			ResourceListingEntity resourceListingEntity = modelMapper.map(postResourceDTO, ResourceListingEntity.class);
			resourceListingEntity.setResourceid(id);
			resourceListingEntity.setFilename(oldFileName);
			resourceListingEntity.setDatetime(LocalDateTime.now().toString());
			ResourceListingEntity saveEntity = resourceListingRepository.save(resourceListingEntity);
			return saveEntity;
		}
		
	}

	@Override
	@Transactional(rollbackOn = Exception.class)
	public void deleteResource(int resourceId, String filename, String uploadPath) {
		// TODO Auto-generated method stub
		resourceListingRepository.deleteById(resourceId);
		
		File deletefile = new File(uploadPath+File.separator+filename);
		deletefile.delete();
	}

}
