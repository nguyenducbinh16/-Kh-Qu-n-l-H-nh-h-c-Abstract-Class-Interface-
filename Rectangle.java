package kha1;

public class Rectangle {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        super(name);
        this.width = width;
        this.height = height;
    }
    @Override
    public double getArea(){
        return width * height;
    }
    @Override
    public  double getPerimter(){
        return 2* (width + height);
    }
    @Override
    public void draw() {
        System.out.println("Vẽ hình chữ nhật: " + name + " (width=" + width + ", height=" + height + ")");
        // Vẽ đơn giản bằng ký tự (có thể thay bằng Graphics nếu muốn)
        for (int i = 0; i < 3; i++) {  // Vẽ 3 dòng minh họa
            for (int j = 0; j < 10; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println();
    }
}


