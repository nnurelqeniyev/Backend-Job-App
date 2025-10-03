package az.edu.itbrains.job.controllers.dashboard;

import az.edu.itbrains.job.dtos.category.CategoryCreateDto;
import az.edu.itbrains.job.dtos.category.CategoryDashboardDto;
import az.edu.itbrains.job.models.Category;
import az.edu.itbrains.job.services.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping("/dashboard/category")
    public String index(Model model) {


        List<CategoryDashboardDto> categoryDashboardDtoList = categoryService.getDashboardCategories();
        model.addAttribute("categories", categoryDashboardDtoList);

        return "dashboard/category/index.html";

    }

    @GetMapping("/dashboard/category/create")
    public String create() {
        return "dashboard/category/create.html";
    }


    @PostMapping("/dashboard/category/create")
    public String create(CategoryCreateDto categoryCreateDto) {
        return "dashboard/category/create.html";
    }
}
