package org.example.smartHome;

import lombok.AllArgsConstructor;
import lombok.Data;

// 定义电视类
@Data
@AllArgsConstructor

// 继承家电类功能
public class TV extends JD{
    public TV(String name, boolean status){
        super(name,status); // 调用父类构造器
    }


}
