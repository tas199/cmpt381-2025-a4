/*
Name: Tanakan Sojisirikul
NSID: tas199
Student#: 11175553
Course: CMPT381-01 T05
*/

package com.example.cmpt381_a4.Model;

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

    private double distance(double x1, double x2, double y1, double y2)
    {
        double dist;
        dist = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
        return dist;
    }

    public boolean isOnResize(double x, double y)
    {
        if (this.selected != null)
        {
            double dist = distance(this.selected.getX(), x, this.selected.getY(), y);
            return dist <= 5;
        }
        else
        {
            return false;
        }


    }

}
