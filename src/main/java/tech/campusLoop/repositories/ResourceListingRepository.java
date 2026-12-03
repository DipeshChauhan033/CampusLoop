package tech.campusLoop.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import tech.campusLoop.entity.ResourceListingEntity;

@Repository
public interface ResourceListingRepository extends JpaRepository<ResourceListingEntity, Integer>{
	
}
