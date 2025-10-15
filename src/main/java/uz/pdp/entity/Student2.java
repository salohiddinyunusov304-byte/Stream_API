package uz.pdp.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Student2 {
    private String fullName;
    private Integer age;
    private Double gpa;
}
