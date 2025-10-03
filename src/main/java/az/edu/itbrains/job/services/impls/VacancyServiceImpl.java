package az.edu.itbrains.job.services.impls;

import az.edu.itbrains.job.dtos.vacancy.VacancyDashboardDto;
import az.edu.itbrains.job.dtos.vacancy.VacancyDetailDto;
import az.edu.itbrains.job.dtos.vacancy.VacancyListDto;
import az.edu.itbrains.job.dtos.vacancy.VacancyUpdateDto;
import az.edu.itbrains.job.models.*;
import az.edu.itbrains.job.payloads.PaginationPayload;
import az.edu.itbrains.job.repositories.VacancyRepository;
import az.edu.itbrains.job.services.*;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


@Service
@RequiredArgsConstructor
public class VacancyServiceImpl implements VacancyService {

    private final VacancyRepository vacancyRepository;
    private final CategoryService categoryService;
    private final JobTypeService jobTypeService;
    private final LocationService locationService;
    private final UserService userService;
    private final ModelMapper modelMapper;

    @Override
    public PaginationPayload<VacancyListDto> getAll(Integer currentPage) {
        currentPage = currentPage == null ? 1 : currentPage;

        Pageable sortedByPriceDesc =
                PageRequest.of(currentPage-1, 5, Sort.by("id").descending());
        Page<Vacancy> pageable = vacancyRepository.findAll(sortedByPriceDesc);

        List<VacancyListDto> vacancyListDtoList = pageable.getContent().stream().map(vacancy -> modelMapper.map(vacancy, VacancyListDto.class )).toList();



        return new PaginationPayload<>(vacancyListDtoList,pageable.getTotalPages(), currentPage);
    }

    @Override
    public VacancyDetailDto getDetailById(Long id) {
        Vacancy vacancy = vacancyRepository.findById(id).orElseThrow();
        VacancyDetailDto vacancyDetailDto = modelMapper.map(vacancy, VacancyDetailDto.class);
        return vacancyDetailDto;
    }

    @Override
    public List<VacancyDashboardDto> getCompanyVacancies(String email) {
        User findUser = userService.findUserByEmail(email);
        Long companyId = findUser.getCompany().getId();
        List<Vacancy> vacancies = vacancyRepository.findByCompanyId(companyId);
        List<VacancyDashboardDto> vacancyDashboardDtoList = vacancies.stream().map(vacancy -> modelMapper.map(vacancy, VacancyDashboardDto.class)).toList();
        return vacancyDashboardDtoList;
    }

    @Override
    public VacancyUpdateDto getCompanyUpdateVacancy(String email, Long id) {
        User findUser = userService.findUserByEmail(email);
        Long companyId = findUser.getCompany().getId();
        Vacancy vacancy = vacancyRepository.findById(id).orElseThrow();
        if (vacancy.getCompany().getId().equals(companyId)){
            VacancyUpdateDto vacancyUpdateDto = modelMapper.map(vacancy, VacancyUpdateDto.class);
            return vacancyUpdateDto;
        }
        return null;
    }

    @Override
    public boolean companyUpdateVacancy(String email, VacancyUpdateDto vacancyUpdateDto, Long id) {
        User findUser = userService.findUserByEmail(email);
        Long companyId = findUser.getCompany().getId();
        Vacancy vacancy = vacancyRepository.findById(id).orElseThrow();
        if (vacancy.getCompany().getId().equals(companyId)){
            vacancy.setTitle(vacancyUpdateDto.getTitle());
            vacancy.setDescription(vacancyUpdateDto.getDescription());
            vacancy.setResponsibility(vacancyUpdateDto.getResponsibility());
            vacancy.setQualification(vacancyUpdateDto.getQualification());
            vacancy.setMinSalary(vacancyUpdateDto.getMinSalary());
            vacancy.setMaxSalary(vacancyUpdateDto.getMaxSalary());
            vacancy.setDateLine(new Date());
            Category category = categoryService.findCategory(vacancyUpdateDto.getCategoryId());
            Location location = locationService.findLocation(vacancyUpdateDto.getLocationId());
            JobType jobType = jobTypeService.findJobTypes(vacancyUpdateDto.getJobTypeId());
            vacancy.setCategory(category);
            vacancy.setLocation(location);
            vacancy.setJobType(jobType);
            vacancyRepository.save(vacancy);

            return true;
        }


        return false;
    }

    @Override
    public boolean deleteVacancy(String email, Long id) {
        User findUser = userService.findUserByEmail(email);
        Long companyId = findUser.getCompany().getId();
        Vacancy vacancy = vacancyRepository.findById(id).orElseThrow();
        if (vacancy.getCompany().getId().equals(companyId)){
            vacancyRepository.delete(vacancy);
            return true;
        }
        return false;
    }


}