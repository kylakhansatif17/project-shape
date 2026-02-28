public class testShape {
    public static void main(String[] args) {

        shape s = new shape();
        System.out.println(s);

        circle c = new circle(5.0, "blue", true);
        System.out.println(c);
        System.out.println("Area : " + c.getArea());
        System.out.println("Perimeter : " + c.getPerimeter());

        rectangle r = new rectangle(4.0, 6.0, "yellow", false);
        System.out.println(r);
        System.out.println("Area : " + r.getArea());
        System.out.println("Perimeter : " + r.getPerimeter());

        square sq = new square(4.0, "red", true);
        System.out.println(sq);
        System.out.println("Area : " + sq.getArea());
        System.out.println("Perimeter : " + sq.getPerimeter());
    }
}
