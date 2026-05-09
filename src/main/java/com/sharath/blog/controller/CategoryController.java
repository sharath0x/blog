package com.sharath.blog.controller;


import com.sharath.blog.domain.dto.CategoryDto;
import com.sharath.blog.domain.entities.Category;
import com.sharath.blog.mapper.CategoryMapper;
import com.sharath.blog.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;
    private final CategoryMapper categoryMapper;


    @RequestMapping
    private ResponseEntity<List<CategoryDto>> listCategories() {

        List<CategoryDto> categories = categoryService
                .listCategories()
                .stream()
                .map(categoryMapper::toDto)
                .toList();

        return ResponseEntity.ok(categories);
    }

}
