public class Rectangle extends Shape {

    private double width;
    private double length;

    public Rectangle (){
    }

    public Rectangle(double length , double width){
        this.length = length;
        this.width = width;
    }

    public Rectangle(String color , boolean filled , double width , double length ){
        super(color , filled);
        this.length = length;
        this.width = width;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getLength(){
        return length;
    }

    public double getWidth(){
        return width;
    }
    public void setWidth(double width){
        this.width = width;
    }

    public double getArea(double area){
     return width * length;
    }

    public double getPerimeter(double perimeter){
        return (width + length ) * 2;
    }

    @Override
    public String toString() {
        return "A Rectangle with width = " + width + " and length = " + length + ", which is a subclass of " + super.toString();
    }
}



