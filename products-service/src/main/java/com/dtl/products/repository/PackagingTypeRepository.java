package com.dtl.products.repository;

import com.dtl.products.model.PackagingType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PackagingTypeRepository extends JpaRepository<PackagingType, Long> {

    Optional<PackagingType> findByNameIgnoreCase(String name);

}
