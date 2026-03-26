package com.example.bookpartner.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDto {
    private String empId;
    private String firstName;
    private String middleInitial;
    private String lastName;
    private Integer jobId;
    private Integer jobLevel;
    private String pubId;
    private Job job;
    private String publisherId;
}
