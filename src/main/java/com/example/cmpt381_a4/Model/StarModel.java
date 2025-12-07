/*
Name: Tanakan Sojisirikul
NSID: tas199
Student#: 11175553
Course: CMPT381-01 T05
*/

package com.example.cmpt381_a4.Model;

import java.util.ArrayList;
import java.util.List;

public class StarModel
{
    private ArrayList<Groupable> starGroups;

    private PSManager subs;

    /* class's constructor*/
    public StarModel()
    {
        this.starGroups = new ArrayList<>();
        this.subs = new PSManager();

    }

    /* getter, setter, etc.*/
    public Groupable createStar(double x, double y)
    {
        Groupable g = new Star(x, y);
        return g;
    }

    public void addStar(List<Groupable> gL)
    {
        for (Groupable g : gL)
        {
            this.starGroups.add(g);
        }
        this.subs.notifySubscribers();
    }

    public void addStar(Groupable g)
    {
        this.starGroups.add(g);
        this.subs.notifySubscribers();
    }

    public void removeStar(Groupable g)
    {
        this.starGroups.remove(g);
        this.subs.notifySubscribers();
    }

    public void removeStar(List<Groupable> gL)
    {
        for (Groupable g : gL)
        {
            this.starGroups.remove(g);
        }
        this.subs.notifySubscribers();
    }

    public ArrayList<Groupable> getStars()
    {
        return this.starGroups;
    }

    public void addSubscriber(Subscriber s)
    {
        this.subs.addSubscriber(s);
    }


    public void resize(Groupable g, double x, double y)
    {
        g.resize(x, y);
        this.subs.notifySubscribers();
    }

    public void resizeForCreate(Groupable g, double x, double y)
    {
        ((Star) g).resizeForCreate(x, y);
        this.subs.notifySubscribers();
    }

    public void move(Groupable g, double x, double y)
    {
        g.move(x, y);
        this.subs.notifySubscribers();
    }

    public void move(List<Groupable> gL, double x, double y)
    {
        for (Groupable g : gL)
        {
            this.move(g, x, y);
        }
        this.subs.notifySubscribers();
    }

    public void setAngle(Groupable g, double a)
    {
        g.setAngle(a);
        this.subs.notifySubscribers();

    }

    public boolean contains(double x, double y)
    {
        for (Groupable g : this.starGroups)
        {
            if (g.contains(x, y))
            {
                return true;
            }
        }
        return false;
    }
    public Groupable whichStar(double x, double y)
    {
        for (Groupable g : this.starGroups)
        {
            if (g.contains(x, y))
            {
                return g;
            }
        }
        return null;
    }

    public Groupable doGroup(List<Groupable> gL)
    {
        StarGroup sg;

        sg = new StarGroup();
        for (Groupable g : gL)
        {
            sg.addChildren(g);
            this.starGroups.remove(g);
        }
        this.starGroups.add(sg);

        return sg;
    }

    public List<Groupable> unGroup(Groupable g)
    {
        List<Groupable> gL;

        gL = new ArrayList<>();
        if(g.hasChildren())
        {
            for (Groupable child : g.getChildren())
            {
                this.starGroups.add(child);
                gL.add(child);
            }
            this.starGroups.remove(g);
        }
        return gL;
    }


}
