public abstract class Shape {
    private String color;
    public Shape(String color) {
        this.color = color;
    }
    public String getColor() {
        return color;
    }
    public void setColor(String color) {
        this.color = color;
    }
    // Phuong thuc truu tuong: lop con phai cai dat
    public abstract double getArea();
    @Override
    public String toString(){
        return "Shape[color=" + color + "]";
    }
}
