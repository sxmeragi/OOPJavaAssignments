package models;

public class Point {
    private double x;
    private double y;

    // constructor having both parameters
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // distance(Point dest) - distance from current point to the dest point

    public double distance(Point dest) {
        double result;
        result = Math.sqrt(Math.pow(Math.abs(dest.y - this.y), 2) + Math.pow(Math.abs(dest.x - this.x), 2));
        return result;
    }

    public double getX() {
        return this.x;

    }

    public double getY() {
        return this.y;

    }

    // toString
    @Override
    public String toString() {
        return "x = " + this.x + " " + "y = " + this.y;
    }
}
