package com.mycompany.geometry;

public class Main {
    public static void main(String[] args) {
        // Создаем объекты фигур
        Circle circle = new Circle(5.0);
        Rectangle rectangle = new Rectangle(4.0, 6.0);
        Triangle triangle = new Triangle(3.0, 4.0);

        // Выводим информацию о них
        System.out.println("=== Geometry App ===");
        System.out.printf("Circle with radius %.2f:\n", circle.getRadius());
        System.out.printf("  Area: %.2f\n", circle.calculateArea());
        System.out.printf("  Perimeter: %.2f\n\n", circle.calculatePerimeter());

        System.out.printf("Rectangle %.2f x %.2f:\n", rectangle.getWidth(), rectangle.getHeight());
        System.out.printf("  Area: %.2f\n", rectangle.calculateArea());
        System.out.printf("  Perimeter: %.2f\n\n", rectangle.calculatePerimeter());

        System.out.printf("Triangle with sides %.2f, %.2f, %.2f:\n",
                triangle.getSideA(), triangle.getSideB(), triangle.getSideC());
        System.out.printf("  Area: %.2f\n", triangle.calculateArea());
        System.out.printf("  Perimeter: %.2f\n", triangle.calculatePerimeter());
    }
}