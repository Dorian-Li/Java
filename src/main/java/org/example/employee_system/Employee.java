package org.example.employee_system;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// 定义一个员工类，包含姓名、年龄、性别、电话、职位属性
@NoArgsConstructor
@Data
@AllArgsConstructor
public class Employee {
    private String name;
    private int age;
    private String gender;
    private String phone;
    private String job;

}
