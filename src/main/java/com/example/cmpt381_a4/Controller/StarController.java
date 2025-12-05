/*
Name: Tanakan Sojisirikul
NSID: tas199
Student#: 11175553
Course: CMPT381-01 T05
*/

package com.example.cmpt381_a4.Controller;

import com.example.cmpt381_a4.Model.*;
import com.example.cmpt381_a4.View.*;
import javafx.geometry.Point2D;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;

public class StarController
{
    private StarModel model;
    private InteractionModel iModel;

    private StarView view;

    private Star selectedRef;
    boolean isOnhandle;

    private double prevX, prevY;
    private double dX, dY;
    private double prevAngle;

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

    public void setView(StarView v)
    {
        this.view = v;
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
                // clear when right click
                    Star ws = this.view.whichStar(x, y);
                    this.isOnhandle = false;
                    if (!this.iModel.isSelectionEmpty())
                    {
                        if (ws != null && this.iModel.getSelection().contains(ws))
                        {
                            this.isOnhandle = true;
                            this.state = InteractionState.DRAGGING;
                        }
                        else
                        {
                            Star sResize = this.iModel.getResizeHandleStar(x, y);
                            Star sRotate = this.iModel.getRotateHandleStar(x, y);

                            if (sResize != null)
                            {
                                this.selectedRef = sResize;
                                this.isOnhandle = true;
                                this.state = InteractionState.RESIZING;
                            }
                            else if (sRotate != null)
                            {
                                this.selectedRef = sRotate;

                                double cX = sRotate.getCenterX();
                                double cY = sRotate.getCenterY();
                                this.prevAngle = Math.toDegrees(Math.atan2(y-cY, x-cX));

                                this.isOnhandle = true;
                                this.state = InteractionState.ROTATING;
                            }
                        }
                    }
                    if (!isOnhandle)
                    {
                        controlHandleHelper(e,ws);

                        if (this.iModel.isSelectionEmpty())
                        {
                            this.state = InteractionState.CREATED;
                        }
                        else
                        {
                            this.state = InteractionState.DRAGGING;
                        }
                    }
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
                Star s = this.model.createStar(x, y);
                this.model.addStar(s);
                this.iModel.setSelection(s);
                this.state = InteractionState.RESIZING_FOR_CREATE;
            }
            case RESIZING_FOR_CREATE ->
            {
                this.model.resizeForCreate(this.iModel.getSelected(), x, y);
            }
            case RESIZING ->
            {
                Point2D p = this.iModel.unrotatedStar(this.selectedRef, x, y);
                double w = p.getX()*2;
                double h = p.getY()*2;
                for (Star s : this.iModel.getSelection())
                {
                    this.model.resize(s, w, h);
                }
            }
            case DRAGGING ->
            {
                for (Star s : this.iModel.getSelection())
                {
                    this.model.move(s, this.dX, this.dY);
                }
            }
            case ROTATING ->
            {
                double cX  = this.selectedRef.getCenterX();
                double cY = this.selectedRef.getCenterY();

                double currAngle = Math.toDegrees(Math.atan2(y-cY, x-cX));
                double deltaAngle = currAngle - this.prevAngle;

                for (Star s : this.iModel.getSelection())
                {
                    this.model.setAngle(s, s.getAngle() + deltaAngle);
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
            case RESIZING_FOR_CREATE ->
            {
                Star s = this.iModel.getSelected();
                if (!s.isDragRightBottom())
                {
                    this.model.removeStar(s);
                    this.iModel.clearSelection();
                }
            }
        }
        this.selectedRef = null;
        this.isOnhandle = false;
        this.state = InteractionState.READY;

    }

    public void handleKeyPressed(KeyEvent e)
    {
        if (e.getCode() == KeyCode.DELETE ||  e.getCode() == KeyCode.BACK_SPACE)
        {
            for (Star s : this.iModel.getSelection())
            {
                this.model.removeStar(s);
            }
            this.iModel.clearSelection();
        }
    }

    public void handleMouseClicked(MouseEvent e)
    {
        if (e.getButton() == MouseButton.SECONDARY)
        {
            System.out.println("RIGHT CLICK");
            this.iModel.clearSelection();
            this.selectedRef = null;
            this.isOnhandle = false;
            this.state = InteractionState.READY;
        }

    }

    private void controlHandleHelper(MouseEvent e, Star ws)
    {
        if (ws != null)
        {
            if (e.isControlDown())
            {
                System.out.println("CONTROL");
                this.iModel.selectionControlButton(ws);
            }
            else
            {
                this.iModel.setSelection(ws);
            }
        }
        else
        {
            if (!e.isControlDown())
            {
                this.iModel.clearSelection();
            }
        }
    }
}
