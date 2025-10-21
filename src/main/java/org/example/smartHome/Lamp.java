package org.example.smartHome;

import lombok.AllArgsConstructor;
import lombok.Data;

// 定义吊灯类
@Data
@AllArgsConstructor

public class Lamp extends JD{

    public Lamp(String name, boolean status){
        super(name,status); // 调用父类构造器
    }

}
