/*
Name: Tanakan Sojisirikul
NSID: tas199
Student#: 11175553
Course: CMPT381-01 T05
*/

package com.example.cmpt381_a4.Model;

import java.util.ArrayList;
import java.util.List;

public class UngroupCommand implements Command
{
    private StarModel model;
    private InteractionModel iModel;
    private List<Groupable> children;


    public UngroupCommand(StarModel model, InteractionModel im, List<Groupable> gL)
    {
        this.model = model;
        this.iModel = im;
        this.children = new ArrayList<>(gL);
    }
    @Override
    public void doit()
    {
        Groupable g = this.children.getFirst();
        List<Groupable> gL = this.model.unGroup(g);
        this.iModel.setSelection(gL);
    }

    @Override
    public void undo()
    {
        if (!this.iModel.isSelectionEmpty())
        {
            Groupable g = this.model.doGroup(this.children);
            this.iModel.setSelection(g);
        }
    }

}
