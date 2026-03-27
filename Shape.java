package kha1;

public class Shape {
    protected String name;

    public Shape(String name){
        this.name = name;
    }
    public abstract double getArea();
    public abstract double getPerimeter();

    public void displayInfor(){
        System.out.println("tên hình: " + name);
        System.out.println("diện tích : %.2f\n", getArea());
        System.out.println("chi vi: %.2f\n", getPerimeter());
    }
    public String getName(){
        return name;
    }
}
