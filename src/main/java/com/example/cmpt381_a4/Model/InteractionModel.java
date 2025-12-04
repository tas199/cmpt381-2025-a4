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
    private List<Star> selection;
    private PSManager subs;

    public InteractionModel()
    {
        this.subs = new PSManager();
        selection = new ArrayList<>();
    }

    /* getter, setter, etc.*/
    public void setSelection(Star s)
    {
        this.selection.clear();
        this.selection.add(s);
        this.subs.notifySubscribers();
    }

    public void setSelection(List<Star> ls)
    {
        this.selection.clear();
        this.selection.addAll(ls);
        this.subs.notifySubscribers();
    }

    public List<Star> getSelection()
    {
        return this.selection;
    }

    public Star getSelected()
    {
        if (this.selection.isEmpty())
        {
            return null;
        }
        return this.selection.getFirst();
    }

    public boolean isSelected(Star s)
    {
        return this.selection.contains(s);
    }

    public void selectionControlButton(Star s)
    {
        if (selection.contains(s))
        {
            this.selection.remove(s);
        }
        else
        {
            this.selection.add(s);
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


    public Point2D unrotatedStar(Star s, double x, double y)
    {
        Rotate r;
        Point2D p, u;
        // unrotated x y
        double uX, uY;

        // get unrotated point
        r = new Rotate(-s.getAngle(), s.getCenterX(), s.getCenterY());
        p = r.transform(x, y);

        // world to local coordinate transform
        // easier for position applying
        uX = p.getX() - s.getCenterX();
        uY = p.getY() - s.getCenterY();
        u = new Point2D(uX, uY);

        return u;
    }

    public Star getResizeHandleStar(double x, double y)
    {
        double handleSize;
        double inT, inB, inL, inR;
        double w, h;
        double uX, uY;
        Point2D u;

        handleSize = 12;
        for (Star s: this.selection)
        {
            u = unrotatedStar(s, x, y);
            uX = u.getX();
            uY = u.getY();

            w = s.getWidth();
            h = s.getHeight();

            inT = h/2 - handleSize/2;
            inB = h/2 + handleSize/2;
            inL = w/2 - handleSize/2;
            inR = w/2 + handleSize/2;

            if (uX >= inL && uX <= inR &&
                    uY >= inT && uY <= inB)
            {
                return s;
            }

        }
        return null;
    }

    public Star getRotateHandleStar(double x, double y)
    {
        double handleSize;
        double atX, atY;
        double h;
        double inT, inB, inL, inR;
        double uX, uY;
        Point2D u;

        handleSize = 12;
        for (Star s: this.selection) {
            u = unrotatedStar(s, x, y);
            uX = u.getX();
            uY = u.getY();

            h = s.getHeight();
            atX = 0;
            atY = -h/2 -30;

            inT = atY - handleSize/2;
            inB = atY + handleSize/2;
            inL = atX - handleSize/2;
            inR = atX + handleSize/2;

            if (uX >= inL && uX <= inR &&
                    uY >= inT && uY <= inB) {
                return s;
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
