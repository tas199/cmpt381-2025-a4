/*
Name: Tanakan Sojisirikul
NSID: tas199
Student#: 11175553
Course: CMPT381-01 T05
*/

package com.example.cmpt381_a4.Model;

import javafx.geometry.Point2D;
import javafx.scene.transform.Rotate;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class InteractionModel
{
    /* selected object*/
    private List<Groupable> selection;

    /* publish-subscribe*/
    private PSManager subs;

    /* stack data of undo and redo*/
    Stack<Command> undoStack;
    Stack<Command> redoStack;
    String lastCommand;

    public InteractionModel()
    {
        this.subs = new PSManager();
        selection = new ArrayList<>();
        undoStack = new Stack<>();
        redoStack = new Stack<>();
        this.lastCommand = "";
    }

    /* getter and setter for object selection*/
    public void setSelection(Groupable g)
    {
        this.selection.clear();
        selectionControlButton(g);
        this.subs.notifySubscribers();
    }
    public void setSelection(List<Groupable> gL)
    {
        this.selection = gL;
        this.subs.notifySubscribers();
    }

    public List<Groupable> getSelection()
    {
        return this.selection;
    }
    public Groupable getSelected()
    {
        if (this.selection.isEmpty())
        {
            return null;
        }
        return this.selection.getFirst();
    }

    /* is the object selected?*/
    public boolean isSelected(Groupable s)
    {
        return this.selection.contains(s);
    }

    /* multi-selection, when control button is down*/
    public void selectionControlButton(Groupable g)
    {
        // selected an unselected object and vice versa
        if (selection.contains(g))
        {
            this.selection.remove(g);
        }
        else
        {
            this.selection.add(g);
        }
        this.subs.notifySubscribers();
    }

    /* unselected whole selected object*/
    public void clearSelection()
    {
        this.selection.clear();
        this.subs.notifySubscribers();
    }

    /* is selected object empty?*/
    public boolean isSelectionEmpty()
    {
        return this.selection.isEmpty();
    }

    /* helping tool indicate for rotated object*/
    public Point2D unrotated(Groupable g, double x, double y)
    {
        Rotate r;
        Point2D p, u;
        double uX, uY;

        // get unrotated point from rotated object
        r = new Rotate(-g.getAngle(), g.getCenterX(), g.getCenterY());
        p = r.transform(x, y);

        // change local coordinate, center at 0,0
        uX = p.getX() - g.getCenterX();
        uY = p.getY() - g.getCenterY();
        u = new Point2D(uX, uY);

        return u;
    }

    /* is the mouse on the resize handle*/
    public Groupable getResizeHandle(double x, double y)
    {
        double handleSize;
        double inT, inB, inL, inR;
        double w, h;
        double uX, uY;
        Point2D u;

        handleSize = 12;
        for (Groupable g: this.selection)
        {
            u = unrotated(g, x, y);
            uX = u.getX();
            uY = u.getY();

            w = g.getWidth();
            h = g.getHeight();

            inT = h/2 - handleSize/2;
            inB = h/2 + handleSize/2;
            inL = w/2 - handleSize/2;
            inR = w/2 + handleSize/2;

            if (uX >= inL && uX <= inR &&
                    uY >= inT && uY <= inB)
            {
                return g;
            }
        }
        return null;
    }

    /* is the mouse on the rotate handle*/
    public Groupable getRotateHandle(double x, double y)
    {
        double handleSize;
        double atX, atY;
        double h;
        double inT, inB, inL, inR;
        double uX, uY;
        Point2D u;

        handleSize = 12;
        for (Groupable g: this.selection) {
            u = unrotated(g, x, y);
            uX = u.getX();
            uY = u.getY();

            h = g.getHeight();
            atX = 0;
            atY = -h/2 -30;

            inT = atY - handleSize/2;
            inB = atY + handleSize/2;
            inL = atX - handleSize/2;
            inR = atX + handleSize/2;

            if (uX >= inL && uX <= inR &&
                    uY >= inT && uY <= inB) {
                return g;
            }
        }
        return null;
    }

    /* subscriber tool*/
    public void notifySubscribers()
    {
        this.subs.notifySubscribers();
    }
    public void addSubscriber(Subscriber s)
    {
        this.subs.addSubscriber(s);
    }

    /* undo/redo tools*/
    // Ref: CMPT381: UndoRedoLab2025
    public void undo()
    {
        if(!undoStack.isEmpty())
        {
            Command cmd = undoStack.pop();
            cmd.undo();
            redoStack.push(cmd);
            this.subs.notifySubscribers();
        }
        else
        {
            System.out.println("Nothing to undo.");
        }
    }
    public void redo()
    {
        if(!redoStack.isEmpty())
        {
            Command cmd = redoStack.pop();
            cmd.doit();
            undoStack.push(cmd);
            this.subs.notifySubscribers();
        }
        else
        {
            System.out.println("Nothing to redo.");
        }
    }

    /* push behavior in stack of undo*/
    public void pushUndoStack(Command c)
    {
        this.undoStack.push(c);
        this.redoStack.clear();
        this.subs.notifySubscribers();
    }

    public int undoStackSize()
    {
        return undoStack.size();
    }
    public int redoStackSize()
    {
        return redoStack.size();
    }

    /* behaviour command*/
    public void setLastCommand(String s)
    {
        this.lastCommand = s;
        this.subs.notifySubscribers();
    }
    public String getLastCommand()
    {
        return this.lastCommand;
    }


}
