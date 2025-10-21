package org.example.smartHome;

import lombok.AllArgsConstructor;
import lombok.Data;

// 定义空调类
@Data
@AllArgsConstructor

public class AC extends JD{

    public AC(String name, boolean status){
        super(name,status); // 调用父类构造器
    }
}
