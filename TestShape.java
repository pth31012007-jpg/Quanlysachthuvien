public class TestShape {
    public static void main(String[] args) {
        // Shape s = new Shape("red");  // LOI: khong tao duoc doi tuong lop truu tuong
        Shape s1 = new Rectangle("Red", 4, 5);
        Shape s2 = new Triangle("Blue", 6, 3);

        System.out.println(s1);
        System.out.println(s2);
        System.out.println("Dien tich hinh chu nhat: " + s1.getArea());
        System.out.println("Dien tich tam giac: " + s2.getArea());
    }
}
