package az.edu.itbrains.job.dtos.vacancy;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class VacancyUpdateDto {
    private String title;
    private String description;
    private String responsibility;
    private String qualification;
    private String locations;
    private int minSalary;
    private int maxSalary;
    private LocalDate dateLine;
    private Long categoryId;
    private Long locationId;
    private Long jobTypeId;
}
