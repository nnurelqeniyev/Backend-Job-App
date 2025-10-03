package az.edu.itbrains.job.dtos.vacancy;

import lombok.*;
import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class VacancyCreateDto {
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

