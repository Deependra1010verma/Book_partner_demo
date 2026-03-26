package com.example.bookpartner.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "employee")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Employee {
    @Id
    @Column(name = "emp_id", length = 10)
    private String empId;

    @Column(name = "fname", nullable = false, length = 20)
    private String firstName;

    @Column(name = "minit", length = 1)
    private String middleInitial;

    @Column(name = "lname", nullable = false, length = 30)
    private String lastName;

    @Column(name = "job_id", nullable = false)
    private Integer jobId;

    @Column(name = "job_lvl")
    private Integer jobLevel;

    @Column(name = "pub_id", length = 4, nullable = false)
    private String pubId;

    @Column(name = "hire_date", nullable = false)
    private java.time.LocalDateTime hireDate;

    @ManyToOne
    @JoinColumn(name = "job_id", insertable = false, updatable = false)
    private Job job;

    @ManyToOne
    @JoinColumn(name = "pub_id", insertable = false, updatable = false)
    private Publisher publisher;
}
