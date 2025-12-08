/*
Name: Tanakan Sojisirikul
NSID: tas199
Student#: 11175553
Course: CMPT381-01 T05
*/

package com.example.cmpt381_a4.Model;

import javafx.geometry.Point2D;

import java.util.ArrayList;

// Ref: CMPT381: Lab_10_grouping
public interface Groupable
{
    /* differentiate Star and StarGroup  */
    boolean hasChildren();

    /* List of Star container*/
    ArrayList<Groupable> getChildren();

    /* move the object (star or group of stars)*/
    void move(double dX, double dY);

    /* resize the object */
    void resize(double w, double h);

    /* helping tool indicate for rotated object*/
    Point2D unrotated(double x, double y);

    /* getter and setter object component*/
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

    /* if the mouse is on the object*/
    boolean contains(double x, double y);




}


