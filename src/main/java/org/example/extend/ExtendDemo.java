package org.example.extend;

public class ExtendDemo {
    public static void main(String[] args) {

        // 继承后子类的访问特点：就近原则
    }


    public class Fu{
        String name = "Fu的name";
        public void run(){
            System.out.println("Fu的run");
        }
    }

    public class Zi extends Fu{
        String name = "Zi的name";
        public void show(){
            String name = "show的name";
            System.out.println(name); // show的name
            System.out.println(this.name); // Zi的name
            System.out.println(super.name); // Fu的name

            run(); // Zi的run
            super.run(); // Fu的run
        }
    }
}
