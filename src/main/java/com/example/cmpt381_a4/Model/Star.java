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

    public void resizeForCreate(double x2, double y2)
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

    public void resize(double w, double h)
    {
        // minimum size
        double min;
        double newW, newH;
        double cX, cY;

        min = 15;
        newW = Math.max(w, min);
        newH = Math.max(h, min);
        cX = getCenterX();
        cY = getCenterY();

        this.left = cX - newW/2;
        this.right = cX + newW/2;
        this.top = cY - newH/2;
        this.bottom = cY + newH/2;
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

    public boolean isDragRightBottom()
    {
        return (this.right > this.left+5) && (this.bottom > this.top+5);
    }





}
