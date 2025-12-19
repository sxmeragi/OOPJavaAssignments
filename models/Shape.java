package models;

import models.Point;
import java.util.ArrayList;

public class Shape {
    // container of Points (e.g. ArrayList<Point>)
    private ArrayList<Point> figure = new ArrayList<Point>();

    // addPoint(Point) - adds to the container

    public void addPoint(Point p) {
        figure.add(p);
    }
    // calculatePerimeter()

    public double calculateP() {

        double result = 0;
        for (int i = 0; i < figure.size(); i++) {
            Point p = figure.get(i);
            Point nextP = figure.get((i + 1) % figure.size());
            result += p.distance(nextP);
        }

        return result;
    }

    // getAverageSide()
    public double getAvg() {
        double avg = 0;
        avg = calculateP() / figure.size();
        return avg;

    }

    // getLongestSide()
    public double getLongestS() {
        double longest = 0;
        for (int i = 0; i < figure.size(); i++) {
            Point p = figure.get(i);
            Point nextP = figure.get((i + 1) % figure.size());
            if (p.distance(nextP) > longest) {
                longest = p.distance(nextP);
            }
        }
        return longest;
    }
};
