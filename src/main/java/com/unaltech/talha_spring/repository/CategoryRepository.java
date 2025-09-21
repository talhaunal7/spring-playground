package com.unaltech.talha_spring.repository;

import com.unaltech.talha_spring.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category,Long> {
}
