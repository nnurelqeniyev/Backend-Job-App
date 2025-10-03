package az.edu.itbrains.job.controllers;

import az.edu.itbrains.job.dtos.category.CategoryDto;
import az.edu.itbrains.job.dtos.jobType.JobTypeDto;
import az.edu.itbrains.job.dtos.location.LocationDto;
import az.edu.itbrains.job.dtos.vacancy.VacancyCreateDto;
import az.edu.itbrains.job.dtos.vacancy.VacancyDetailDto;
import az.edu.itbrains.job.dtos.vacancy.VacancyListDto;
import az.edu.itbrains.job.payloads.PaginationPayload;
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

import java.util.List;

@Controller
@RequiredArgsConstructor
public class JobsController {

    private final VacancyService vacancyService;
    private final CategoryService categoryService;
    private final JobTypeService jobTypeService;
    private final LocationService locationService;

    @GetMapping("/jobs") // localhost:8080/jobs
    public String jobs(Model model, Integer currentPage){
        PaginationPayload<VacancyListDto> vacancyListDtoList = vacancyService.getAll(currentPage);
        model.addAttribute("currentPage", currentPage== null ? 1 : currentPage);
        model.addAttribute("vacancies", vacancyListDtoList);
        return "job/jobs.html";
    }


    @GetMapping("/job/detail/{id}") // localhost:8080/job/detail/?
    public String detail(@PathVariable Long id, Model model){
        VacancyDetailDto vacancyDetail = vacancyService.getDetailById(id);
        model.addAttribute("vacancy", vacancyDetail);
        return "job/detail.html";
    }

    @GetMapping("/job/create")
    @PreAuthorize("isAuthenticated()")
    public String create(Model model){
        List<JobTypeDto> jobTypeDtoList = jobTypeService.getJobTypes();
        List<LocationDto> locationDtoList = locationService.getAllLocation();
        List<CategoryDto> categoryDtoList = categoryService.getAllCategories();

        model.addAttribute("jobTypes", jobTypeDtoList);
        model.addAttribute("locations", locationDtoList);
        model.addAttribute("categories", categoryDtoList);

        return "job/create.html";
    }

    @PostMapping("/job/create")
    public String create(Model model, VacancyCreateDto vacancyCreateDto){
        String test = "";
        return "redirect:/";
    }
}