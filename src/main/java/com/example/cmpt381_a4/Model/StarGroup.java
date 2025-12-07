/*
Name: Tanakan Sojisirikul
NSID: tas199
Student#: 11175553
Course: CMPT381-01 T05
*/

package com.example.cmpt381_a4.Model;


import javafx.geometry.Point2D;
import javafx.scene.transform.Rotate;

import java.util.ArrayList;

public class StarGroup implements Groupable
{
    ArrayList<Groupable> children;
    private double top, bottom, left, right;

    private double angle;

    public StarGroup()
    {
        this.children = new ArrayList<>();
    }

    public void addChildren(Groupable g)
    {
        this.children.add(g);
        setGroupSize();
    }

    @Override
    public boolean hasChildren()
    {
        return true;
    }

    @Override
    public ArrayList<Groupable> getChildren()
    {
        return this.children;
    }

    @Override
    public void move(double dX, double dY)
    {
        for (Groupable star : this.children)
        {
            star.move(dX, dY);
        }

        this.top += dY;
        this.bottom += dY;
        this.left += dX;
        this.right += dX;
    }

    
    @Override
    public void resize(double w, double h)
    {
        double min;
        double newW, newH;
        double sW, sH;
        double ratioW, ratioH;
        double cxG, cyG, cX, cY;
        double newCX, newCY;
        min = 70;

        newW = Math.max(w, min);
        newH = Math.max(h, min);
        ratioW = newW / this.getWidth();
        ratioH = newH / this.getHeight();
        cxG = getCenterX();
        cyG = getCenterY();

        for (Groupable star : this.children)
        {
            cX = star.getCenterX();
            cY = star.getCenterY();
            sW = star.getWidth();
            sH = star.getHeight();

            // change position
            newCX = cxG + (cX-cxG)*ratioW;
            newCY = cyG + (cY-cyG)*ratioH;

            star.resize(sW*ratioW, sH*ratioH);
            star.move(newCX-cX, newCY-cY);
        }
        setGroupSize();
    }

    @Override
    public Point2D unrotated(double x, double y)
    {
        Rotate r;
        Point2D p, u;
        // unrotated x y
        double uX, uY;

        // get unrotated point
        r = new Rotate(-this.angle, getCenterX(), getCenterY());
        p = r.transform(x, y);

        // world to local coordinate transform
        // easier for position applying
        uX = p.getX() - getCenterX();
        uY = p.getY() - getCenterY();
        u = new Point2D(uX, uY);

        return u;
    }

    @Override
    public double getAngle() {
        return this.angle;
    }


    @Override
    public void setAngle(double a)
    {
        double deltaAngle;
        double cxG, cyG, cX, cY;
        Rotate r;
        double newCX, newCY;

        deltaAngle = a - this.angle;
        this.angle = a;

        cxG = getCenterX();
        cyG = getCenterY();
        r = new Rotate(deltaAngle, cxG, cyG);

        for (Groupable star : this.children)
        {
            cX = star.getCenterX();
            cY = star.getCenterY();

            Point2D p = r.transform(cX, cY);
            newCX = p.getX();
            newCY = p.getY();

            star.setAngle(star.getAngle() + deltaAngle);
            star.move(newCX-cX, newCY-cY);

        }
    }

    @Override
    public double getTop() {
        return this.top;
    }

    @Override
    public double getBottom() {
        return this.bottom;
    }

    @Override
    public double getLeft() {
        return this.left;
    }

    @Override
    public double getRight() {
        return this.right;
    }

    @Override
    public double getWidth() {
        return this.right - this.left;
    }

    @Override
    public double getHeight() {
        return this.bottom - this.top;
    }

    @Override
    public double getCenterX() {
        return this.left + getWidth() / 2;
    }

    @Override
    public double getCenterY() {
        return this.top + getHeight() / 2;
    }

    @Override
    public boolean contains(double x, double y)
    {
        double handleSize;
        double hW, hH;
        double uX, uY;
        Point2D u;

        u = unrotated(x, y);
        uX = u.getX();
        uY = u.getY();

        hW = getWidth()/2;
        hH = getHeight()/2;

        if (uX >= -hW && uX <= hW && uY >= -hH && uY <= hH)
        {
            return true;
        }
        return false;
    }

    public void setGroupSize()
    {
        // initialize to first start
        Groupable gFirst = this.children.getFirst();
        this.top = gFirst.getTop();
        this.bottom = gFirst.getBottom();
        this.left = gFirst.getLeft();
        this.right = gFirst.getRight();

        // compare to the rest
        for (int i = 0; i < this.children.size(); i++)
        {
            Groupable g = this.children.get(i);

            this.top = Math.min(this.top, g.getTop());
            this.bottom = Math.max(this.bottom, g.getBottom());
            this.left = Math.min(this.left, g.getLeft());
            this.right = Math.max(this.right, g.getRight());
        }
    }


}
