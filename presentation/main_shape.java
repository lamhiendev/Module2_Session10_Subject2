package presentation;

import model.Circle;
import model.Rectangle;
import model.Shape;

public class main_shape {
    static void main() {
        Shape s1 = new Rectangle(2,3);
        Shape s2 = new Circle(1);
        System.out.println("Area of s1: " + s1.area());
        System.out.println("Area of s2: " + s2.area());
    }
}
