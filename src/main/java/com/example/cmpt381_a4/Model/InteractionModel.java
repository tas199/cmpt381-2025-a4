/*
Name: Tanakan Sojisirikul
NSID: tas199
Student#: 11175553
Course: CMPT381-01 T05
*/

package com.example.cmpt381_a4.Model;

import javafx.geometry.Point2D;
import javafx.scene.transform.Rotate;

public class InteractionModel
{
    /**/
    private Star selected;
    private PSManager subs;

    public InteractionModel()
    {
        this.selected = null;
        this.subs = new PSManager();
    }

    /* getter, setter, etc.*/

    public Star getSelected()
    {
        return this.selected;
    }

    public void setSelected(Star selected)
    {
        this.selected = selected;
        this.subs.notifySubscribers();
    }

    public void clearSelected()
    {
        this.selected = null;
        this.subs.notifySubscribers();
    }

    public Point2D starLocal(Star s, double x, double y)
    {
        Rotate r;
        Point2D p;
        // transform
        Double tX, tY;

        r = new Rotate(-s.getAngle(), s.getCenterX(), s.getCenterY());
        p = r.transform(x, y);

        tX = p.getX() - s.getCenterX();
        tY = p.getY() - s.getCenterY();

        return new Point2D(tX, tY);
    }

    public boolean isOnResizeButton(double x, double y)
    {

        if (this.selected == null)
        {
            return false;
        }

        double buttonSize;
        double inT, inB, inL, inR;
        double rX, rY;
        Point2D p;

        buttonSize = 12;
        inT = this.selected.getHeight()/2 - buttonSize / 2;
        inB = this.selected.getHeight()/2 + buttonSize / 2;
        inL = this.selected.getWidth()/2 - buttonSize / 2;
        inR = this.selected.getWidth()/2 + buttonSize / 2;

        p =  starLocal(this.selected, x, y);
        rX = p.getX();
        rY = p.getY();

        return (rX >= inL && rX <= inR &&
                rY >= inT && rY <= inB);
    }

    public boolean isOnRotateButton(double x, double y)
    {

        if (this.selected == null)
        {
            return false;
        }

        double buttonSize;
        double atX, atY;
        double inT, inB, inL, inR;
        double rX, rY;
        Point2D p;

        buttonSize = 12;
        atX = 0;
        atY = -this.selected.getHeight()/2 - 30;

        inT = atY - buttonSize / 2;
        inB = atY + buttonSize / 2;
        inL = atX - buttonSize / 2;
        inR = atX + buttonSize / 2;

        p =  starLocal(this.selected, x, y);
        rX = p.getX();
        rY = p.getY();

        return (rX >= inL && rX <= inR &&
                rY >= inT && rY <= inB);
    }

    public void notifySubscribers()
    {
        this.subs.notifySubscribers();
    }

    public void addSubscriber(Subscriber s)
    {
        this.subs.addSubscriber(s);
    }

}
