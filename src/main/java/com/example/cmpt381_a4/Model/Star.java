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

    private double angle;

    /* class's constructor*/
    public Star(double x, double y)
    {
        this.x = x;
        this.y = y;
        this.top = y;
        this.bottom = y;
        this.left = x;
        this.right = x;
        this.angle = 0;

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

    public double getTop()
    {
        return this.top;
    }

    public double getBottom()
    {
        return this.bottom;
    }

    public double getLeft() {
        return this.left;
    }

    public double getRight()
    {
        return this.right;
    }

    public double getAngle()
    {
        return angle;
    }

    public void setAngle(double angle)
    {
        this.angle = angle;
    }

    public void move(double dX, double dY)
    {
        this.x += dX;
        this.y += dY;
        this.top += dY;
        this.bottom += dY;
        this.left += dX;
        this.right += dX;
    }

    public void resize(double x2, double y2)
    {
        if (x2 <= this.x)
        {
            x2 = this.x;
        }
        if (y2 <= this.y)
        {
            y2 = this.y;
        }
        this.top = this.y;
        this.bottom = y2;
        this.left = this.x;
        this.right = x2;
    }

    public double getWidth()
    {
        return this.right - this.left;
    }

    public double getHeight()
    {
        return this.bottom - this.top;
    }

    public double getCenterX()
    {
        return this.left + getWidth() / 2;
    }

    public double getCenterY()
    {
        return this.top + getHeight() / 2;
    }

    public boolean contains(double x, double y)
    {
        double centerX, centerY;
        double dx, dy;
        double radiusX, radiusY;
        double ellipse;

        centerX = (this.right + this.left)/2;
        centerY = (this.bottom + this.top)/2;

        dx = x - centerX;
        dy = y - centerY;

        radiusX = (this.right - this.left)/2;
        radiusY = (this.bottom - this.top)/2;


        ellipse = (dx*dx)/(radiusX*radiusX) + (dy*dy)/(radiusY*radiusY);

        return ellipse <= 1.0;

    }

    public boolean isDragRightBottom()
    {
        return (this.right > this.left+5) && (this.bottom > this.top+5);
    }





}
