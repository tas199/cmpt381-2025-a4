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
import java.util.List;

public class InteractionModel
{
    /**/
    private List<Groupable> selection;
    private PSManager subs;

    public InteractionModel()
    {
        this.subs = new PSManager();
        selection = new ArrayList<>();
    }

    public void setSelection(Groupable g)
    {
        this.selection.clear();
        selectionControlButton(g);
        this.subs.notifySubscribers();
    }

    public void setSelection(List<Groupable> gL)
    {
        this.selection = gL;
        this.subs.notifySubscribers();
    }

    public List<Groupable> getSelection()
    {
        return this.selection;
    }

    public Groupable getSelected()
    {
        if (this.selection.isEmpty())
        {
            return null;
        }
        return this.selection.getFirst();
    }

    public boolean isSelected(Groupable s)
    {
        return this.selection.contains(s);
    }

    public void selectionControlButton(Groupable g)
    {
        if (selection.contains(g))
        {
            this.selection.remove(g);
        }
        else
        {
            this.selection.add(g);
        }
        this.subs.notifySubscribers();
    }

    public void clearSelection()
    {
        this.selection.clear();
        this.subs.notifySubscribers();
    }


    public boolean isSelectionEmpty()
    {
        return this.selection.isEmpty();
    }


    public Point2D unrotatedStar(Groupable g, double x, double y)
    {
        Rotate r;
        Point2D p, u;
        // unrotated x y
        double uX, uY;

        // get unrotated point
        r = new Rotate(-g.getAngle(), g.getCenterX(), g.getCenterY());
        p = r.transform(x, y);

        // world to local coordinate transform
        // easier for position applying
        uX = p.getX() - g.getCenterX();
        uY = p.getY() - g.getCenterY();
        u = new Point2D(uX, uY);

        return u;
    }

    public Groupable getResizeHandleStar(double x, double y)
    {
        double handleSize;
        double inT, inB, inL, inR;
        double w, h;
        double uX, uY;
        Point2D u;

        handleSize = 12;
        for (Groupable g: this.selection)
        {
            u = unrotatedStar(g, x, y);
            uX = u.getX();
            uY = u.getY();

            w = g.getWidth();
            h = g.getHeight();

            inT = h/2 - handleSize/2;
            inB = h/2 + handleSize/2;
            inL = w/2 - handleSize/2;
            inR = w/2 + handleSize/2;

            if (uX >= inL && uX <= inR &&
                    uY >= inT && uY <= inB)
            {
                return g;
            }

        }
        return null;
    }

    public Groupable getRotateHandleStar(double x, double y)
    {
        double handleSize;
        double atX, atY;
        double h;
        double inT, inB, inL, inR;
        double uX, uY;
        Point2D u;

        handleSize = 12;
        for (Groupable g: this.selection) {
            u = unrotatedStar(g, x, y);
            uX = u.getX();
            uY = u.getY();

            h = g.getHeight();
            atX = 0;
            atY = -h/2 -30;

            inT = atY - handleSize/2;
            inB = atY + handleSize/2;
            inL = atX - handleSize/2;
            inR = atX + handleSize/2;

            if (uX >= inL && uX <= inR &&
                    uY >= inT && uY <= inB) {
                return g;
            }
        }
        return null;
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
