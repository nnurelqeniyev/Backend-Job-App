package az.edu.itbrains.job.controllers.dashboard;

import az.edu.itbrains.job.dtos.category.CategoryDto;
import az.edu.itbrains.job.dtos.jobType.JobTypeDto;
import az.edu.itbrains.job.dtos.location.LocationDto;
import az.edu.itbrains.job.dtos.vacancy.VacancyDashboardDto;
import az.edu.itbrains.job.dtos.vacancy.VacancyUpdateDto;
import az.edu.itbrains.job.services.CategoryService;
import az.edu.itbrains.job.services.JobTypeService;
import az.edu.itbrains.job.services.LocationService;
import az.edu.itbrains.job.services.VacancyService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.security.Principal;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class VacancyController {

    private final VacancyService vacancyService;
    private final CategoryService categoryService;
    private final JobTypeService jobTypeService;
    private final LocationService locationService;

    @GetMapping("/dashboard/vacancies")
    @PreAuthorize("isAuthenticated()")
    public String index(Model model, Principal principal) {
        String email = principal.getName();
        List<VacancyDashboardDto> vacancyDashboardDtoList = vacancyService.getCompanyVacancies(email);
        model.addAttribute("vacancies", vacancyDashboardDtoList);
        return "dashboard/vacancy/index.html";
    }

    @GetMapping("/dashboard/vacancy/update/{id}")
    @PreAuthorize("isAuthenticated()")
    public String update(Model model, Principal principal, @PathVariable Long id) {
        String email = principal.getName();
        VacancyUpdateDto vacancyUpdateDto = vacancyService.getCompanyUpdateVacancy(email,id);
        List<JobTypeDto> jobTypeDtoList = jobTypeService.getJobTypes();
        List<LocationDto> locationDtoList = locationService.getAllLocation();
        List<CategoryDto> categoryDtoList = categoryService.getAllCategories();

        model.addAttribute("jobTypes", jobTypeDtoList);
        model.addAttribute("locations", locationDtoList);
        model.addAttribute("categories", categoryDtoList);
        model.addAttribute("vacancy", vacancyUpdateDto);
        return "dashboard/vacancy/update.html";
    }

    @PostMapping("/dashboard/vacancy/update/{id}")
    @PreAuthorize("isAuthenticated()")
    public String update(Principal principal, VacancyUpdateDto vacancyUpdateDto, @PathVariable Long id) {
        String email = principal.getName();
        boolean result = vacancyService.companyUpdateVacancy(email,vacancyUpdateDto,id);

        return "redirect:/dashboard/vacancies";
    }

    @GetMapping("/dashboard/vacancy/delete/{id}")
    @PreAuthorize("isAuthenticated()")
    public String delete(Model model,Principal principal, @PathVariable Long id) {
        String email = principal.getName();
        VacancyUpdateDto vacancyUpdateDto = vacancyService.getCompanyUpdateVacancy(email,id);
        model.addAttribute("vacancy", vacancyUpdateDto);
        return "/dashboard/vacancy/delete.html";
    }


    @PostMapping("/dashboard/vacancy/delete/{id}")
    @PreAuthorize("isAuthenticated()")
    public String delete(Principal principal, @PathVariable Long id) {
        String email = principal.getName();
        boolean vacancyUpdateDto = vacancyService.deleteVacancy(email,id);
        return "redirect:/dashboard/vacancies";
    }
}
