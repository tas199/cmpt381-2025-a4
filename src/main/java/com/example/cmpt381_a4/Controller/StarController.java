/*
Name: Tanakan Sojisirikul
NSID: tas199
Student#: 11175553
Course: CMPT381-01 T05
*/

package com.example.cmpt381_a4.Controller;

import com.example.cmpt381_a4.Model.*;
import javafx.geometry.Point2D;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StarController
{
    private StarModel model;
    private InteractionModel iModel;

    /* reference object that will apply to other objects*/
    private Groupable selectedRef;

    /* saved value for use in another stage*/
    private double prevX, prevY;
    private double prevCX, prevCY;
    private double dX, dY;
    private double prevAngle;

    /* initial value saver, for undo/redo feature*/
    private Map<Groupable, double[]> initSizeSave = new HashMap<>();
    private Map<Groupable, Double> initAngleSave = new HashMap<>();
    private enum InteractionState
    {
        READY, CREATED, DRAGGING, RESIZING, RESIZING_FOR_CREATE, ROTATING
    }

    private InteractionState state = InteractionState.READY;

    public void setModel(StarModel m)
    {
        this.model = m;
    }
    public void setIModel(InteractionModel im)
    {
        this.iModel = im;
    }


    public void handleMousePressed(MouseEvent e)
    {
        this.prevX = e.getX();
        this.prevY = e.getY();
        double x = e.getX();
        double y = e.getY();

        switch (this.state)
        {
            case READY ->
            {
                // if the mouse click on handle
                Groupable sResize = this.iModel.getResizeHandle(x, y);
                if (sResize != null)
                {
                    this.selectedRef = sResize;

                    // assigned initial size of objects
                    this.initSizeSave.clear();
                    for (Groupable g : this.iModel.getSelection())
                    {
                        this.initSizeSave.put(g, new double[]{g.getWidth(), g.getHeight()});
                    }
                    this.iModel.setLastCommand("started resize");
                    this.state = InteractionState.RESIZING;
                    return;
                }

                Groupable sRotate = this.iModel.getRotateHandle(x, y);
                if (sRotate != null)
                {
                    this.selectedRef = sRotate;

                    // assigned object to get delta value in the next stage
                    double cX = sRotate.getCenterX();
                    double cY = sRotate.getCenterY();
                    this.prevAngle = Math.toDegrees(Math.atan2(y-cY, x-cX));

                    // assigned initial size of objects for undo/redo
                    this.initAngleSave.clear();
                    for (Groupable g : this.iModel.getSelection())
                    {
                        this.initAngleSave.put(g, g.getAngle());

                    }
                    this.iModel.setLastCommand("started rotate");
                    this.state = InteractionState.ROTATING;
                    return;
                }

                // the object that the mouse click
                Groupable ws = this.model.whichGroupable(x, y);
                if (ws != null)
                {
                    if (e.isControlDown())
                    {
                        System.out.println("CONTROL");
                        this.iModel.selectionControlButton(ws);
                    }
                    else
                    {
                        // regular selection
                        if (!this.iModel.isSelected(ws))
                        {
                            this.iModel.setSelection(ws);
                        }
                    }
                    // initial location assigned, utilize for undo/redo
                    this.selectedRef = ws;
                    this.prevCX = this.selectedRef.getCenterX();
                    this.prevCY = this.selectedRef.getCenterY();
                    this.iModel.setLastCommand("started move");
                    this.state = InteractionState.DRAGGING;
                    return;
                }

                // cancel all the selected and selected the one that mouse click, standard behavior
                if (!e.isControlDown())
                {
                    this.iModel.clearSelection();
                }
                this.iModel.setLastCommand("started crete");
                this.state = InteractionState.CREATED;

            }
        }
    }

    public void handleMouseDragged(MouseEvent e)
    {
        double x = e.getX();
        double y = e.getY();
        this.dX = x - this.prevX;
        this.dY = y - this.prevY;
        this.prevX = x;
        this.prevY = y;


        switch (this.state)
        {
            case CREATED ->
            {
                Groupable g = this.model.createStar(x, y);
                Command cmd = new CreateCommand(this.model, g);
                cmd.doit();
                this.iModel.pushUndoStack(cmd);
                this.iModel.setSelection(g);
                this.state = InteractionState.RESIZING_FOR_CREATE;
            }
            case RESIZING_FOR_CREATE ->
            {
                // can do with only for Star object
                this.model.resizeForCreate((Star) this.iModel.getSelected(), x, y);
            }
            case RESIZING ->
            {
                double w = selectedRef.getWidth();
                double h = selectedRef.getHeight();

                Point2D p = this.iModel.unrotated(this.selectedRef, x, y);

                // width = center*2
                double uW = p.getX()*2;
                double uH = p.getY()*2;

                // ratio will adjust size for the object
                double ratioW = uW/w;
                double ratioH = uH/h;

                for (Groupable g : this.iModel.getSelection())
                {
                    this.model.resize(g, g.getWidth()*ratioW, g.getHeight()*ratioH);
                }

            }
            case DRAGGING ->
            {
                for (Groupable g : this.iModel.getSelection())
                {
                    this.model.move(g, this.dX, this.dY);
                }
            }
            case ROTATING ->
            {
                double cX  = this.selectedRef.getCenterX();
                double cY = this.selectedRef.getCenterY();

                double currAngle = Math.toDegrees(Math.atan2(y-cY, x-cX));
                double deltaAngle = currAngle - this.prevAngle;

                for (Groupable g : this.iModel.getSelection())
                {
                    // angle increase/decrease by delta
                    this.model.setAngle(g, g.getAngle() + deltaAngle);
                }
                this.prevAngle = currAngle;
            }
        }

    }

    public void handleMouseReleased(MouseEvent e)
    {
        switch (this.state)
        {
            case CREATED ->
            {
                this.iModel.clearSelection();
            }
            // this will help for getting delta value as postX - preX = deltaX
            // convenient for undo/redo
            case RESIZING_FOR_CREATE ->
            {
                this.iModel.setLastCommand("finished crete");
                Groupable g = this.iModel.getSelected();
                if (! ((Star) g).isDragRightBottom())
                {
                    this.iModel.setLastCommand("finished not-create");
                    this.model.removeStar(g);
                    this.iModel.clearSelection();
                }
            }
            case RESIZING ->
            {
                for (Groupable g : this.iModel.getSelection())
                {
                    double[] initSizeG = this.initSizeSave.get(g);
                    double initW = initSizeG[0];
                    double initH = initSizeG[1];

                    Command cmd = new ResizeCommand(this.model, g,
                            initW, initH, g.getWidth(), g.getHeight());
                    this.iModel.pushUndoStack(cmd);
                }
                this.iModel.setLastCommand("finished resize");
            }

            case DRAGGING ->
            {
                List<Groupable> gL = this.iModel.getSelection();

                double currX = this.selectedRef.getCenterX();
                double currY = this.selectedRef.getCenterY();
                Command cmd = new MoveCommand(this.model, gL, currX-this.prevCX, currY-this.prevCY);
                this.iModel.pushUndoStack(cmd);

                this.iModel.setLastCommand("finished move");
            }

            case ROTATING ->
            {
                for (Groupable g : this.iModel.getSelection())
                {
                    double initAngleG = this.initAngleSave.get(g);

                    Command cmd = new RotateCommand(this.model, g, g.getAngle()-initAngleG);
                    this.iModel.pushUndoStack(cmd);
                }
                this.iModel.setLastCommand("finished rotate");
            }

        }
        this.initSizeSave.clear();
        this.initAngleSave.clear();
        this.selectedRef = null;
        this.state = InteractionState.READY;
    }

    public void handleKeyPressed(KeyEvent e)
    {
        switch (e.getCode())
        {
            case DELETE, BACK_SPACE ->
            {
                System.out.println("DELETE");

                // this will not push to stack when the selection is empty
                if (!this.iModel.isSelectionEmpty())
                {
                    Command cmd = new DeleteCommand(this.model, this.iModel.getSelection());
                    cmd.doit();
                    this.iModel.pushUndoStack(cmd);
                    this.iModel.clearSelection();
                }
            }
            case G ->
            {
                System.out.println("GROUP");
                if (!this.iModel.isSelectionEmpty())
                {
                    Command cmd = new GroupCommand(this.model, this.iModel, this.iModel.getSelection());
                    cmd.doit();
                    this.iModel.pushUndoStack(cmd);
                }
            }

            case U ->
            {
                System.out.println("UNGROUP");
                if (this.iModel.getSelection().size() == 1)
                {
                    Command cmd = new UngroupCommand(this.model, this.iModel, this.iModel.getSelection());
                    cmd.doit();
                    this.iModel.pushUndoStack(cmd);
                }
            }

            case Z ->
            {
                System.out.println("UNDO");
                this.iModel.undo();
            }

            case R  ->
            {
                System.out.println("REDO");
                this.iModel.redo();
            }
        }


    }

    /* right hand click cleared all the selection*/
    public void handleMouseClicked(MouseEvent e)
    {
        if (e.getButton() == MouseButton.SECONDARY)
        {
            System.out.println("RIGHT CLICK");
            this.iModel.clearSelection();
            this.selectedRef = null;
            this.state = InteractionState.READY;
        }

    }

}
