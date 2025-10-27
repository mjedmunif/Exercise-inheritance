public class Square extends Rectangle{

    public Square(double length , double width , double side) {
        super(side, side);
    }

    public Square(){
    }

    @Override
    public void setLength(double side){
    super.setLength(side);
    super.setWidth(side);

    }

    @Override
    public void setWidth(double side){
        super.setLength(side);
        super.setWidth(side);
    }


    public String toString(){
        return "a square with side = " + getLength() + ", which of sub Class " + super.toString();
    }
}
