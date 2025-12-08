/*
Name: Tanakan Sojisirikul
NSID: tas199
Student#: 11175553
Course: CMPT381-01 T05
*/

package com.example.cmpt381_a4.Model;

import java.util.ArrayList;
import java.util.List;

public class ResizeCommand implements Command
{
    private StarModel model;
    private List<Groupable> children;

    /* delta value*/
    private double dW, dH;

    public ResizeCommand(StarModel m, List<Groupable> gL, double dW, double dH)
    {
        this.model = m;
        this.children = new ArrayList<>(gL);
        this.dW = dW;
        this.dH = dH;
    }

    @Override
    public void doit()
    {
        for (Groupable g : this.children)
        {
            this.model.resize(g, g.getWidth()+this.dW, g.getHeight()+this.dH);
        }
    }

    @Override
    public void undo()
    {
        for (Groupable g : this.children)
        {
            this.model.resize(g, g.getWidth()-this.dW, g.getHeight()-this.dH);
        }
    }
}
