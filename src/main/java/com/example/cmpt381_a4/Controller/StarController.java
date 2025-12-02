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

    private double prevX, prevY;
    private double dX, dY;

    private double initAngle;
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

        switch (this.state)
        {

            case READY ->
            {
                if (e.getButton() == MouseButton.PRIMARY)
                {
                    if (this.iModel.isOnResizeButton(e.getX(), e.getY()))
                    {
                        this.state = InteractionState.RESIZING;
                    }
                    else if (this.iModel.isOnRotateButton(e.getX(), e.getY()))
                    {
                        this.state = InteractionState.ROTATING;
                        Star s = this.iModel.getSelected();
                        double cX = s.getCenterX();
                        double cY = s.getCenterY();
                        this.initAngle = s.getAngle();
                        this.prevAngle = Math.toDegrees(Math.atan2(e.getY()-cY, e.getX()-cX));
                        this.iModel.notifySubscribers();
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
                // right mouse click to unselected
                else if (e.getButton() == MouseButton.SECONDARY)
                {
                    this.iModel.clearSelected();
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
                this.state = InteractionState.RESIZING_FOR_CREATE;
            }
            case RESIZING_FOR_CREATE ->
            {
                this.model.resizeForCreate(this.iModel.getSelected(), e.getX(), e.getY());
            }
            case RESIZING ->
            {

                Point2D p = this.iModel.starLocal(this.iModel.getSelected(), e.getX(), e.getY());
                Star s = this.iModel.getSelected();
                // use canvas coordinate for resize, canvasPoint+starLocalPoint
                this.model.resize(s,s.getLeft()+p.getX(), s.getTop() + p.getY());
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
                    double cX  = s.getCenterX();
                    double cY = s.getCenterY();
                    double currAngle = Math.toDegrees(Math.atan2(e.getY()-cY, e.getX()-cX));
                    double deltaAngle = currAngle - this.prevAngle;

                    s.setAngle(this.initAngle + deltaAngle);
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
            case RESIZING_FOR_CREATE ->
            {
                if (!iModel.getSelected().isDragRightBottom())
                {
                    this.model.removeStar(iModel.getSelected());
                    this.iModel.clearSelected();
                }
            }
        }
        this.state = InteractionState.READY;

    }

    public void handleKeyPressed(KeyEvent e)
    {
        if (e.getCode() == KeyCode.DELETE ||  e.getCode() == KeyCode.BACK_SPACE)
        {
            if (this.iModel.getSelected() != null)
            {
                this.model.removeStar(this.iModel.getSelected());
                this.iModel.clearSelected();
            }
        }
    }

}
