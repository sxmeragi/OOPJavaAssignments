import models.Point;
import models.Shape;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class myApp {
    public static void main(String[] args) throws FileNotFoundException {
        // File file = new File("");
        // Scanner sc = new Scanner(file);
        /*
         * Shape shape = new Shape();
         * while (sc.hasNext()) {
         * 
         * double x = sc.nextDouble();
         * double y = sc.nextDouble();
         * Point point = new Point(x, y);
         * shape.addPoint(point);
         * }
         * System.out.println(shape.calculatePerimeter());
         * System.out.println(shape.getAverageSide());
         * 
         * System.out.println(shape.getLongest());
         */
        Point point = new Point(0, 0);
        Point pointA = new Point(4, 0);
        Point pointB = new Point(4, 3);
        Point pointC = new Point(0, 3);
        Shape shape = new Shape();
        shape.addPoint(point);
        shape.addPoint(pointA);
        shape.addPoint(pointB);
        shape.addPoint(pointC);
        System.out.println(point);
        System.out.println(point.distance(new Point(5, 6)));
        System.out.println(shape.getAvg() + " <- avg side");
        System.out.println(shape.getLongestS() + " <= longest side");
        System.out.println(shape.calculateP());

    }
}
