package az.edu.itbrains.job.services.impls;

import az.edu.itbrains.job.dtos.category.CategoryDashboardDto;
import az.edu.itbrains.job.dtos.category.CategoryDto;
import az.edu.itbrains.job.dtos.category.CategoryExploreDto;
import az.edu.itbrains.job.models.Category;
import az.edu.itbrains.job.repositories.CategoryRepository;
import az.edu.itbrains.job.services.CategoryService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final ModelMapper modelMapper;

    public CategoryServiceImpl(CategoryRepository categoryRepository, ModelMapper modelMapper) {
        this.categoryRepository = categoryRepository;
        this.modelMapper = modelMapper;
    }


    @Override
    public List<CategoryExploreDto> getExploreCategories() {
        List<Category> categories = categoryRepository.findAll();
        List<CategoryExploreDto> categoryExploreDtoList = categories.stream().map(category -> new CategoryExploreDto(category.getId(), category.getIcon(), category.getName(),category.getVacancies().size())).toList();
        return categoryExploreDtoList;
    }

    @Override
    public Category findCategory(Long categoryId) {
        return categoryRepository.findById(categoryId).orElseThrow();
    }

    @Override
    public List<CategoryDashboardDto> getDashboardCategories() {
        List<Category> categories = categoryRepository.findByOrderByIdDesc();
        List<CategoryDashboardDto> categoryDashboardDtoList = categories.stream().map(category -> modelMapper.map(category, CategoryDashboardDto.class)).toList();
        return categoryDashboardDtoList;
    }

    @Override
    public List<CategoryDto> getAllCategories() {
        List<Category> categories = categoryRepository.findAll();
        List<CategoryDto> categoryDtoList = categories.stream().map(category -> modelMapper.map(category, CategoryDto.class)).toList();
        return categoryDtoList;
    }
}