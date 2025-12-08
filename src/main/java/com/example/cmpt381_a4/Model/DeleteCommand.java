/*
Name: Tanakan Sojisirikul
NSID: tas199
Student#: 11175553
Course: CMPT381-01 T05
*/

package com.example.cmpt381_a4.Model;

import java.util.ArrayList;
import java.util.List;

public class DeleteCommand implements Command
{
    private StarModel model;
    // same format as selection in iModel
    private List<Groupable> children;

    public DeleteCommand(StarModel model, List<Groupable> gL)
    {
        this.model = model;
        this.children = new ArrayList<>(gL);
    }

    @Override
    public void doit()
    {
        this.model.removeStar(this.children);
    }

    @Override
    public void undo()
    {
        this.model.addStar(this.children);
    }
}
