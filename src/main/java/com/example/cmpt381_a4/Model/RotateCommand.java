package com.example.cmpt381_a4.Model;

import java.util.ArrayList;
import java.util.List;

public class RotateCommand implements Command
{
    private StarModel model;
    private Groupable groupable;

    private double deltaAngle;


    public RotateCommand(StarModel model, Groupable g, double a)
    {
        this.model = model;
        this.groupable = g;
        this.deltaAngle = a;
    }

    @Override
    public void doit()
    {
        this.model.setAngle(this.groupable, this.groupable.getAngle()+this.deltaAngle);
    }

    @Override
    public void undo()
    {

        this.model.setAngle(this.groupable, this.groupable.getAngle()-this.deltaAngle);
    }
}