/*
Name: Tanakan Sojisirikul
NSID: tas199
Student#: 11175553
Course: CMPT381-01 T05
*/

package com.example.cmpt381_a4.Model;

public class Star
{
    /* star's size*/
    private double x, y;

    private double top, bottom, left, right;

    /* class's constructor*/
    public Star(double x, double y)
    {
        this.x = x;
        this.y = y;
        this.top = y;
        this.bottom = y+50;
        this.left = x;
        this.right = x+50;

    }

    /* getter, setter, etc.*/

    public double getX()
    {
        return this.x;
    }

    public double getY()
    {
        return this.y;
    }

    public void setStar(double x, double y)
    {
        this.x = x;
        this.y = y;
    }

    public void moveStar(double dX, double dY)
    {
        x += dX;
        y += dY;
    }

    public double getWidth()
    {
        return this.right - this.left;
    }

    public double getHeight()
    {
        return this.bottom - this.top;
    }


}
