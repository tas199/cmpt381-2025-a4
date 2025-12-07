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
    /* group of star*/
    ArrayList<Groupable> children;
    private double top, bottom, left, right;
    private double angle;

    public StarGroup()
    {
        this.children = new ArrayList<>();
    }

    /* star adder*/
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

        // minimum group size 70*70
        min = 70;
        newW = Math.max(w, min);
        newH = Math.max(h, min);

        // ratio of increase/increase size
        ratioW = newW / this.getWidth();
        ratioH = newH / this.getHeight();

        // Group center
        cxG = getCenterX();
        cyG = getCenterY();

        for (Groupable star : this.children)
        {
            cX = star.getCenterX();
            cY = star.getCenterY();
            sW = star.getWidth();
            sH = star.getHeight();

            // new stars center position indicated by ration
            newCX = cxG + (cX-cxG)*ratioW;
            newCY = cyG + (cY-cyG)*ratioH;

            // size changed by ratio
            star.resize(sW*ratioW, sH*ratioH);
            // star position also move
            star.move(newCX-cX, newCY-cY);
        }
        // undate direction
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
            // move by following group rotate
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
        return Math.abs(this.right - this.left);
    }

    @Override
    public double getHeight() {
        return Math.abs(this.bottom - this.top);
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

        // this can handle when the group box is rotated
        u = unrotated(x, y);
        uX = u.getX();
        uY = u.getY();

        hW = getWidth()/2;
        hH = getHeight()/2;

        // if mouse inside the boundary
        if (uX >= -hW && uX <= hW && uY >= -hH && uY <= hH)
        {
            return true;
        }
        return false;
    }

    /* uopdate the size of group*/
    public void setGroupSize()
    {
        // initialize to first start size
        Groupable gFirst = this.children.getFirst();
        this.top = gFirst.getTop();
        this.bottom = gFirst.getBottom();
        this.left = gFirst.getLeft();
        this.right = gFirst.getRight();

        // change component size by comparing other star
        for (Groupable star : this.children)
        {
            this.top = Math.min(this.top, star.getTop());
            this.bottom = Math.max(this.bottom, star.getBottom());
            this.left = Math.min(this.left, star.getLeft());
            this.right = Math.max(this.right, star.getRight());
        }
    }


}
