package org.example.smartHome;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// 定义家电类
@Data
@AllArgsConstructor
@NoArgsConstructor
public class JD implements SmartHomeControlInter {

    private String name; // 定义设备名称
    private boolean status; // 定义开/关状态

    // 重写press方法
    @Override
    public void press(){
    status = !status;
        System.out.println(name + "设备状态为：" + (status ? "开":"关"));
}
    // 枚举法定义设备开/关状态
    public enum Status{
        ON,OFF
    }
    // 定义方法，根据枚举值设置设备状态
    public void setStatus(Status status){
        switch (status){
            case ON:
                this.status = true;
                break;
            case OFF:
                this.status = false;
                break;
        }
    }

}
