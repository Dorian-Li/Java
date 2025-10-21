package org.example.smartHome;
// 定义智能控制类，单例类
public class SmartHomeControl{
    // 创建单例类
    // 1.构造器私有化
    private SmartHomeControl(){}
    // 2.定义静态变量存储对象
    private static final SmartHomeControl smartHomeControl = new SmartHomeControl();
    // 3.定义方法返回对象
    public static SmartHomeControl getInstance(){
        return smartHomeControl;
    }

    // 定义方法，控制设备开/关
    public void Control(JD jd){
        System.out.println("===================================================");
        System.out.println("当前设备名称为：" + jd.getName() + "，状态为：" + (jd.isStatus() ? "开" : "关")); // 打印操作前设备状态

        // 枚举方法控制设备状态
        if (jd.isStatus()){ // 如果设备状态为开
            jd.setStatus(JD.Status.OFF); // 按下开关
            System.out.println("当前设备名称为：" + jd.getName() + "，状态已更改为：" + (jd.isStatus()? "开" : "关")); // 打印操作后设备状态
            return;
        }else {
            jd.setStatus(JD.Status.ON); // 按下开关
            System.out.println("当前设备名称为：" + jd.getName() + "，状态已更改为：" + (jd.isStatus()? "开" : "关")); // 打印操作后设备状态
            return;
        }
//        jd.press(); // 按下开关
//        System.out.println("当前设备名称为：" + jd.getName() + "，状态已更改为：" + (jd.isStatus() ? "开" : "关")); // 打印操作后设备状态
//        System.out.println("===================================================");
    }

    // 定义方法，打印所有设备状态
    public void printAllStatus(JD[] jds) {
        for (int i = 0; i < jds.length; i++) {
            JD jd = jds[i];
            System.out.println("第" + (i + 1) + "个设备名称为：" + jd.getName() + "，状态为：" + (jd.isStatus() ? "开" : "关"));
        }
    }
}
