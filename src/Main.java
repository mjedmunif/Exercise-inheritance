public class Main {
    public static void main(String[] args){




        Shape shape1 = new Shape("green" , true);
        System.out.println(shape1);

        System.out.println();
        Shape shape2 = new Shape();
        shape2.setColor("red");
        shape2.setFilled(false);
        System.out.println(shape2);

        System.out.println();
        Shape shape3 = new Shape();
        shape3.setColor("orange");
        shape3.setFilled(true);
        System.out.println(shape3);


        System.out.println("----------------------------------------------------");

//        String color , boolean filled , double radius

        Circle circle1 = new Circle("red", true , 3.1);
        System.out.println(circle1);

        System.out.println();
        Circle circle2 = new Circle();
        circle2.setColor("yellow");
        circle2.setFilled(false);
        circle2.setRadius(6.1);
        System.out.println(circle2);

        System.out.println();
        Circle circle3 = new Circle();
        circle3.setColor("gray");
        circle3.setFilled(true);
        circle3.setRadius(2.1);
        System.out.println(circle3);


        System.out.println("-----------------------------------");


        Rectangle re1 = new Rectangle();
        re1.setColor("blue");
        re1.setFilled(true);
        re1.setWidth(10.2);
        re1.setLength(11.5);
        System.out.println(re1);

        System.out.println();
        Rectangle re2 = new Rectangle("gray" , false , 3.1 , 5.1);
        System.out.println(re2);

        System.out.println();
        Rectangle re3 = new Rectangle(3.1 , 5.2);
        System.out.println(re3);



        System.out.println("------------------------------------");


        Square sq1 = new Square();
        sq1.setColor("orange");
        sq1.setWidth(2.3);
        System.out.println(sq1);

        System.out.println();
        Square sq2 = new Square();
        sq2.setColor("red");
        sq2.setFilled(true);
        sq2.setLength(6.1);
        System.out.println(sq2);

        System.out.println();
        Square sq3 = new Square();
        sq3.setColor("blue");
        sq3.setFilled(false);
        sq3.setLength(3.8);
        System.out.println(sq3);
    }
}