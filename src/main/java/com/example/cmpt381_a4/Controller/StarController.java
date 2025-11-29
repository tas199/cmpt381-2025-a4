/*
Name: Tanakan Sojisirikul
NSID: tas199
Student#: 11175553
Course: CMPT381-01 T05
*/

package com.example.cmpt381_a4.Controller;

import com.example.cmpt381_a4.Model.*;
import com.example.cmpt381_a4.View.StarView;
import javafx.scene.input.MouseEvent;

public class StarController
{
    private StarModel model;
    private InteractionModel iModel;

    private StarView view;

    private double prevX, prevY;
    private double dX, dY;

    private enum InteractionState
    {
        READY, CREATED, DRAGGING, RESIZING, ROTATING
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

        switch (this.state)
        {
            case READY ->
            {
                if (this.iModel.isOnResizeButton(e.getX(), e.getY()))
                {
                    this.state = InteractionState.RESIZING;
                }
                else if (this.iModel.isOnRotateButton(e.getX(), e.getY()))
                {
                    this.state = InteractionState.ROTATING;
                }
                else
                {
                    Star s = this.view.whichStar(e.getX(), e.getY());
                    if (s == null)
                    {
                        this.state = InteractionState.CREATED;
                    }
                    else
                    {
                        this.iModel.setSelected(s);
                        this.state = InteractionState.DRAGGING;
                    }

                }
            }
        }
    }

    public void handleMouseDragged(MouseEvent e)
    {
        this.dX = e.getX() - this.prevX;
        this.dY = e.getY() - this.prevY;
        this.prevX = e.getX();
        this.prevY = e.getY();

        switch (this.state)
        {
            case CREATED ->
            {
                Star s = this.model.createStar(e.getX(), e.getY());
                this.model.addStar(s);
                this.iModel.setSelected(s);
                this.state = InteractionState.RESIZING;
            }
            case RESIZING ->
            {
                this.model.resize(this.iModel.getSelected(), e.getX(), e.getY());
                // todo resize minimum 5
            }
            case DRAGGING ->
            {
                this.model.move(iModel.getSelected(), this.dX, this.dY);
            }
            case ROTATING ->
            {
                Star s = this.iModel.getSelected();
                if (s != null)
                {
                    double centerX = s.getLeft() + (s.getWidth() / 2);
                    double centerY = s.getHeight() + (s.getHeight()/ 2);
                    double angle = Math.toDegrees(Math.atan2(this.prevY-centerY, this.prevX-centerX));
                    s.setAngle(angle);
                }

            }
        }

    }

    public void handleMouseReleased(MouseEvent e)
    {
        switch (this.state)
        {
            case CREATED ->
            {
                this.iModel.clearSelected();
            }
            case RESIZING ->
            {
                if (!iModel.getSelected().isDragRightBottom())
                {
                    this.model.removeStar(iModel.getSelected());
                }
            }
        }
        this.state = InteractionState.READY;

    }



}
