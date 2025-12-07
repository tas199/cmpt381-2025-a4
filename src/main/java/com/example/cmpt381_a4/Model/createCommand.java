
/*
Name: Tanakan Sojisirikul
NSID: tas199
Student#: 11175553
Course: CMPT381-01 T05
*/

package com.example.cmpt381_a4.Model;

public class createCommand implements Command
{
    private StarModel model;
    private Groupable groupable;

    public createCommand(StarModel model, Groupable g)
    {
        this.model = model;
        this.groupable = g;
    }

    @Override
    public void doit()
    {
        this.model.addStar(this.groupable);
    }

    @Override
    public void undo()
    {
        this.model.removeStar(this.groupable);
    }
}
