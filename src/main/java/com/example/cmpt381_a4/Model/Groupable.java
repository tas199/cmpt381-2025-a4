package com.example.cmpt381_a4.Model;

import javafx.geometry.Point2D;

import java.util.ArrayList;
import java.util.List;

public interface Groupable
{
    boolean hasChildren();
    ArrayList<Groupable> getChildren();
    void move(double dX, double dY);
    void resize(double w, double h);
    Point2D unrotatedStar(double x, double y);
    double getAngle();
    void setAngle(double angle);
    double getTop();
    double getBottom();
    double getLeft();
    double getRight();
    double getWidth();
    double getHeight();
    double getCenterX();
    double getCenterY();
    boolean contains(double x, double y);




}


