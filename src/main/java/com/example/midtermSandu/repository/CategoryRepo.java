package com.example.midtermSandu.repository;

import com.example.midtermSandu.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepo extends JpaRepository<Category, Long> {
    Category getCategoriesById(Long id);
}
