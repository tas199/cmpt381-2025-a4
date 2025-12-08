package com.example.cmpt381_a4.Model;

import java.util.ArrayList;
import java.util.List;

public class RotateCommand implements Command
{
    private StarModel model;
    private List<Groupable> children;

    private double initAngle;


    public RotateCommand(StarModel model, List<Groupable> gL, double initA)
    {
        this.model = model;
        this.children = new ArrayList<>(gL);
        this.initAngle = initA;
    }

    @Override
    public void doit()
    {
        for (Groupable g : this.children)
        {
            this.model.setAngle(g, g.getAngle() + this.initAngle);
        }

    }

    @Override
    public void undo()
    {
        for (Groupable g : this.children)
        {
            this.model.setAngle(g, g.getAngle() - this.initAngle);
        }
    }
}