/*
Name: Tanakan Sojisirikul
NSID: tas199
Student#: 11175553
Course: CMPT381-01 T05
*/

package com.example.cmpt381_a4.Model;

import java.util.ArrayList;
import java.util.List;

public class MoveCommand implements Command
{
    private StarModel model;
    private double dx, dy;

    private List<Groupable> children;

    public MoveCommand(StarModel model, List<Groupable> gL, double dx, double dy)
    {
        this.model = model;
        this.children = new ArrayList<>(gL);
        this.dx = dx;
        this.dy = dy;
    }

    @Override
    public void doit()
    {
        for (Groupable g : this.children)
        {
            this.model.move(g, this.dx, this.dy);
        }
    }

    @Override
    public void undo()
    {
        for (Groupable g : this.children)
        {
            this.model.move(g, -this.dx, -this.dy);
        }
    }
}