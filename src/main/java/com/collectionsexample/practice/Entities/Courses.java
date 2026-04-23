package com.collectionsexample.practice.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
public class Courses {

    @Id
    private String course_id;
    private String courses;
    private double fee;








}
