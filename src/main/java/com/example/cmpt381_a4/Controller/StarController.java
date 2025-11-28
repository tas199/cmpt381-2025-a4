package com.example.cmpt381_a4.Controller;

import com.example.cmpt381_a4.Model.*;
import javafx.scene.input.MouseEvent;

public class StarController
{
    private StarModel model;
    private InteractionModel iModel;

    private double prevX, prevY;
    private double dX, dY;

    private enum InteractionState
    {
        READY, CREATED, DRAGGING, RESIZING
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
        switch (this.state)
        {
            case READY ->
            {
                if (this.iModel.isOnResize(e.getX(), e.getY()))
                {
                    this.state = InteractionState.RESIZING;
                }
                else
                {
                    Star s = this.model.whichStar(e.getX(), e.getY());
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
            }
            case DRAGGING ->
            {
                this.model.move(iModel.getSelected(), this.dX, this.dY);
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
