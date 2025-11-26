/*
Name: Tanakan Sojisirikul
NSID: tas199
Student#: 11175553
Course: CMPT381-01 T05
*/

package com.example.cmpt381_a4.Model;

import java.util.ArrayList;

public class PSManager
{
    private ArrayList<Subscriber> subs;

    /* class's constructor*/
    public PSManager()
    {
        this.subs = new ArrayList<>();
    }

    public void notifySubscribers()
    {
        for (Subscriber s : this.subs)
        {
            s.update();
        }
    }

    public void addSubscriber(Subscriber s)
    {
        this.subs.add(s);
    }

    public ArrayList<Subscriber> getSubscribers()
    {
        return this.subs;
    }
}
