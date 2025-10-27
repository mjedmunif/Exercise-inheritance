public class Circle extends Shape {

    private double radius;

    public Circle(){

    }

    public Circle(String color , boolean filled , double radius){
        super(color , filled);
        this.radius = radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }
//    area = 3.14 * radius * radius
//    permiteer = 2 * 3.14 * radius


    public double getArea(){
       double area = 3.14 * radius * radius;
       return area;
    }



    public double getPerimeter(){
        double perimeter = 2 * 3.14 * radius;
        return perimeter;
    }

    public double getRadius(){
        return radius;
    }


    public String toString(){
        return "a circle with color " + getColor() + " and a filled is " + isFilled() + " the Area = " + getArea() +" and a perimeter = " + getPerimeter();
    }
}
