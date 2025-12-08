/*
Name: Tanakan Sojisirikul
NSID: tas199
Student#: 11175553
Course: CMPT381-01 T05
*/

package com.example.cmpt381_a4.Model;

import java.util.ArrayList;
import java.util.List;

public class GroupCommand implements Command
{
    private StarModel model;
    private InteractionModel iModel;
    private List<Groupable> starGroups;

    public GroupCommand(StarModel model, InteractionModel im, List<Groupable> gL)
    {
        this.model = model;
        this.iModel = im;
        this.starGroups = new ArrayList<>(gL);
    }

    @Override
    public void doit()
    {
        Groupable g = this.model.doGroup(this.starGroups);
        this.iModel.setSelection(g);
    }

    @Override
    public void undo()
    {
        if (this.iModel.getSelection().size() == 1)
        {
            Groupable g = this.iModel.getSelection().getFirst();
            this.model.unGroup(g);
        }
    }
}
