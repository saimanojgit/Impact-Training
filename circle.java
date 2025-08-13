
/* wap to create a class called circle with a private instance variable radius provide public getter and setter methods to access and modify the radius vriable however provide 2 methods called claculateArea() and calculateperimeter() that return the calculated area and perimeter bases on the current radius value */
public class circle {
    private double radius;

    public circle(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        if (radius > 0) {
            this.radius = radius;
        } else {
            System.out.println("Radius must be positive.");
        }
    }

    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    public double calculatePerimeter() {
        return 2 * Math.PI * radius;
    }

    public static void main(String[] args) {
        Circle c = new Circle(5.0);
        System.out.println("Radius: " + c.getRadius());
        System.out.println("Area: " + c.calculateArea());
        System.out.println("Perimeter: " + c.calculatePerimeter());

        c.setRadius(7.0);
        System.out.println("Updated Radius: " + c.getRadius());
        System.out.println("Updated Area: " + c.calculateArea());
        System.out.println("Updated Perimeter: " + c.calculatePerimeter());
    }
}