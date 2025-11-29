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

    public boolean isOnResizeButton(double x, double y)
    {
        double buttonSize;
        double inT, inB, inL, inR;
        if (this.selected == null)
        {
            return false;
        }

        buttonSize = 10;
        inT = this.selected.getBottom() - buttonSize / 2;
        inB = this.selected.getBottom() + buttonSize / 2;
        inL = this.selected.getRight() - buttonSize / 2;
        inR = this.selected.getRight() + buttonSize / 2;

        return (x >= inL && x <= inR &&
                y >= inT && y <= inB);


    }

    public boolean isOnRotateButton(double x, double y)
    {
        double buttonSize;
        double atX, atY;
        double inT, inB, inL, inR;
        if (this.selected == null)
        {
            return false;
        }

        buttonSize = 10;
        atX = this.selected.getLeft() + (this.selected.getWidth()/2);
        atY = this.selected.getTop()-30;

        inT = atY - buttonSize / 2;
        inB = atY + buttonSize / 2;
        inL = atX - buttonSize / 2;
        inR = atX + buttonSize / 2;

        return (x >= inL && x <= inR &&
                y >= inT && y <= inB);


    }

    public void notifySubscribers()
    {
        this.subs.notifySubscribers();
    }



}
