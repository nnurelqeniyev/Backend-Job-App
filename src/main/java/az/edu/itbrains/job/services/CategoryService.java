package az.edu.itbrains.job.services;

import az.edu.itbrains.job.dtos.category.CategoryDashboardDto;
import az.edu.itbrains.job.dtos.category.CategoryDto;
import az.edu.itbrains.job.dtos.category.CategoryExploreDto;
import az.edu.itbrains.job.models.Category;

import java.util.List;

public interface CategoryService {
    List<CategoryDto> getAllCategories();
    List<CategoryExploreDto> getExploreCategories();

    Category findCategory(Long categoryId);

    List<CategoryDashboardDto> getDashboardCategories();
}
