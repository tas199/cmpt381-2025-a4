/*
Name: Tanakan Sojisirikul
NSID: tas199
Student#: 11175553
Course: CMPT381-01 T05
*/

package com.example.cmpt381_a4.Model;

import java.util.ArrayList;

public class StarModel
{
    /* Star container*/
    private ArrayList<Star> stars;

    /* subscriber*/
    private PSManager subs;
    /* class's constructor*/

    /* class's constructor*/
    public StarModel()
    {
        this.stars = new ArrayList<>();
        this.subs = new PSManager();

    }

    /* getter, setter, etc.*/
    public Star createStar(double x, double y)
    {
        Star s = new Star(x, y);
        return s;
    }

    public void addStar(Star s)
    {
        this.stars.add(s);
        this.subs.notifySubscribers();
    }

    public void removeStar(Star s)
    {
        this.stars.remove(s);
        this.subs.notifySubscribers();
    }

    public ArrayList<Star> getStars()
    {
        return this.stars;
    }

    public void addSubscriber(Subscriber s)
    {
        this.subs.addSubscriber(s);
    }


    public void resize(Star s, double x, double y)
    {
        s.resize(x, y);
        this.subs.notifySubscribers();
    }

    public void resizeForCreate(Star s, double x, double y)
    {
        s.resizeForCreate(x, y);
        this.subs.notifySubscribers();
    }

    public void move(Star s, double x, double y)
    {
        s.move(x, y);
        this.subs.notifySubscribers();
    }

    public void setAngle(Star s, double a)
    {
        s.setAngle(a);
        this.subs.notifySubscribers();

    }

    public boolean contains(double x, double y)
    {
        for (Star s : this.stars)
        {
            if (s.contains(x, y))
            {
                return true;
            }
        }
        return false;
    }
    public Star whichStar(double x, double y)
    {
        for (Star s : this.stars)
        {
            if (s.contains(x, y))
            {
                return s;
            }
        }
        return null;
    }


}
