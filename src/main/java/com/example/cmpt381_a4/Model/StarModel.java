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
    /* List of star or group of star*/
    private ArrayList<Groupable> starGroups;

    /* publish-subscribe*/
    private PSManager subs;

    public StarModel()
    {
        this.starGroups = new ArrayList<>();
        this.subs = new PSManager();
    }

    /* create container*/
    public Groupable createStar(double x, double y)
    {
        Groupable g = new Star(x, y);
        return g;
    }

    /* adder, remover*/
    public void addStar(Groupable g)
    {
        this.starGroups.add(g);
        this.subs.notifySubscribers();
    }
    public void addStar(List<Groupable> gL)
    {
        for (Groupable g : gL)
        {
            this.starGroups.add(g);
        }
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


    public void resize(Groupable g, double x, double y)
    {
        if (!g.hasChildren())
        {
            ((Star) g).resize(x, y);
        }
        else
        {
            ((StarGroup) g).resize(x, y);
        }
        this.subs.notifySubscribers();
    }

    public void resizeForCreate(Groupable g, double x, double y)
    {
        ((Star) g).resizeForCreate(x, y);
        this.subs.notifySubscribers();
    }

    /* move object*/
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

    /* angle setter*/
    public void setAngle(Groupable g, double a)
    {
        g.setAngle(a);
        this.subs.notifySubscribers();
    }

    /* if the mouse on object*/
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

    /* which groupable*/
    public Groupable whichGroupable(double x, double y)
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

    /* grouping tool tool*/
    public Groupable doGroup(List<Groupable> gL)
    {
        StarGroup sg;

        // create container for a new group
        sg = new StarGroup();
        for (Groupable g : gL)
        {
            sg.addChildren(g);
            this.starGroups.remove(g);
        }
        // add as new group object after remove each individual object
        this.starGroups.add(sg);

        this.subs.notifySubscribers();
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
                // become individual object in list
                this.starGroups.add(child);
                gL.add(child);
            }
            // remove pre-group
            this.starGroups.remove(g);
        }
        this.subs.notifySubscribers();
        return gL;
    }

    public void addSubscriber(Subscriber s)
    {
        this.subs.addSubscriber(s);
    }



}
