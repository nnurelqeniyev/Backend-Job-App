package az.edu.itbrains.job.services.impls;

import az.edu.itbrains.job.dtos.category.CategoryDto;
import az.edu.itbrains.job.dtos.jobType.JobTypeDto;
import az.edu.itbrains.job.models.Category;
import az.edu.itbrains.job.models.JobType;
import az.edu.itbrains.job.repositories.JobTypeRepository;
import az.edu.itbrains.job.services.JobTypeService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobTypeServiceImpl implements JobTypeService {

    private final JobTypeRepository jobTypeRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<JobTypeDto> getJobTypes() {
        List<JobType> jobTypes = jobTypeRepository.findAll();
        List<JobTypeDto> jobTypeDtoList = jobTypes.stream().map(category -> modelMapper.map(category, JobTypeDto.class)).toList();
        return jobTypeDtoList;
    }

    @Override
    public JobType findJobTypes(Long jobTypeId) {
        return jobTypeRepository.findById(jobTypeId).orElseThrow();
    }
}