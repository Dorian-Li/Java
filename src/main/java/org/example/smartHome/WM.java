package org.example.smartHome;

import lombok.AllArgsConstructor;
import lombok.Data;

// 定义洗衣机类
@Data
@AllArgsConstructor

public class WM extends JD{

    public WM(String name, boolean status){
        super(name,status); // 调用父类构造器
    }

}
