package com.example.cmpt381_a4.Model;

import javafx.scene.input.MouseEvent;

import java.util.ArrayList;
import java.util.List;

public class ResizeCommand implements Command
{
    private StarModel model;
    private Groupable groupable;
    private double prevW, prevH;
    private double newW, newH;
    public ResizeCommand(StarModel m, Groupable g, double pW, double pH, double nW, double nH)
    {
        this.model = m;
        this.groupable = g;
        this.prevW = pW;
        this.prevH = pH;
        this.newW = nW;
        this.newH = nH;
    }

    @Override
    public void doit()
    {
        this.model.resize(this.groupable, this.newW, this.newH);
    }

    @Override
    public void undo()
    {
        this.model.resize(this.groupable, this.prevW, this.prevH);
    }
}
