/*
Name: Tanakan Sojisirikul
NSID: tas199
Student#: 11175553
Course: CMPT381-01 T05
*/

package com.example.cmpt381_a4.View;

import com.example.cmpt381_a4.Controller.*;
import com.example.cmpt381_a4.Model.*;

import javafx.geometry.Pos;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

public class StarView extends StackPane implements Subscriber
{
    private Canvas myCanvas;
    private GraphicsContext gc;

    private StarModel model;
    private InteractionModel iModel;

    /* undo/redo label*/
    private Label LastCmdLabel;
    private Label undoLabel;
    private Label redoLabel;
    private String prevCommand;
    private int prevUndoStack;
    private int prevRedoStack;


    public StarView()
    {
        this.myCanvas = new Canvas(1500, 900);
        this.gc = myCanvas.getGraphicsContext2D();

        this.prevCommand = "Application Start";
        this.prevUndoStack = 0;
        this.prevRedoStack = 0;

        LastCmdLabel = new Label ("Last Command: "+this.prevCommand);
        undoLabel = new Label("Undo stack size: "+this.prevUndoStack);
        redoLabel = new Label("Redo stack size: "+this.prevRedoStack);
        VBox vbox = new VBox();
        vbox.getChildren().addAll(LastCmdLabel, undoLabel, redoLabel);

        this.getChildren().addAll(this.myCanvas,  vbox);
        StackPane.setAlignment(vbox, Pos.TOP_LEFT);

        // fixed size
        this.setMinSize(1500, 900);
        this.setPrefSize(1500, 900);
        this.setMaxSize(1500, 900);
    }

    /* mouse event handle*/
    public void setupEvents(StarController controller)
    {
        setOnMousePressed(controller::handleMousePressed);
        setOnMouseDragged(controller::handleMouseDragged);
        setOnMouseReleased(controller::handleMouseReleased);
        setOnMouseClicked(controller::handleMouseClicked);
    }

    private void draw()
    {
        this.gc.clearRect(0, 0, this.myCanvas.getWidth(), this.myCanvas.getHeight());

        for (Groupable g : this.model.getStars())
        {
            drawStarOrGroup(this.gc, g);
        }
        undateLabel();
    }

    /* combination of star object drawer*/
    private void draw_helper(GraphicsContext gc, Groupable g)
    {
        double w, h;
        double cX, cY;

        w = g.getWidth();
        h = g.getHeight();

        cX = g.getCenterX();
        cY = g.getCenterY();

        // center rotation
        gc.save();
        gc.translate(cX, cY);
        gc.rotate(g.getAngle());
        gc.translate(-cX, -cY);

        drawStar(gc, g);
        drawOuterOval(gc, g);
        if (this.iModel.getSelection().contains(g))
        {
            drawOuterOvalSelected(this.gc, g);
        }

        gc.restore();
    }

    /* green star*/
    private void drawStar(GraphicsContext gc, Groupable g)
    {
        double w, h;
        double cX, cY;
        double[] x_pt, y_pt ;

        w = g.getWidth();
        h = g.getHeight();

        // center
        cX = g.getCenterX();
        cY = g.getCenterY();

        // 4 points star shape
        gc.setFill(Color.LIMEGREEN);
        gc.setStroke(Color.BLACK);
        gc.setLineWidth(1);
        gc.setLineDashes();
        x_pt = new double[8];
        y_pt = new double[8];
        // left point
        x_pt[0] = cX - w/2;
        y_pt[0] = cY + 0;
        // joint b/w left&top
        x_pt[1] = cX - w/8;
        y_pt[1] = cY - h/8;
        // top point
        x_pt[2] = cX + 0;
        y_pt[2] = cY - h/2;
        // joint b/w top&right
        x_pt[3] = cX + w/8;
        y_pt[3] = cY - h/8;
        // right point
        x_pt[4] = cX + w/2;
        y_pt[4] = cY - 0;
        // joint point b/w right&bottom
        x_pt[5] = cX + w/8;
        y_pt[5] = cY + h/8;
        // bottom
        x_pt[6] = cX + 0;
        y_pt[6] = cY + h/2;
        // joint point b/w bottom
        x_pt[7] = cX - w/8;
        y_pt[7] = cY + h/8;

        gc.fillPolygon(x_pt, y_pt, 8);
        gc.strokePolygon(x_pt, y_pt, 8);
    }

    /* outsize oval*/
    private void drawOuterOval(GraphicsContext gc, Groupable g)
    {
        double top, left;
        double w, h;

        w = g.getWidth();
        h = g.getHeight();

        top = g.getTop();
        left = g.getLeft();

        // center
        gc.setLineDashes(5);
        gc.setLineWidth(1);
        gc.setStroke(Color.GRAY);
        gc.strokeOval(left, top, w, h);

    }

    /* outsize oval + handles when selected*/
    private void drawOuterOvalSelected(GraphicsContext gc, Groupable s)
    {
        double top, bottom, left, right;
        double w, h;
        double cX, cY;

        w = s.getWidth();
        h = s.getHeight();

        top = s.getTop();
        bottom = s.getBottom();
        left = s.getLeft();
        right = s.getRight();

        // center
        cX = s.getCenterX();
        cY = s.getCenterY();

        gc.setLineDashes(5);
        gc.setLineWidth(1);
        gc.setStroke(Color.RED);
        gc.strokeOval(left, top, w, h);
        // to resize point
        gc.strokeLine(cX, bottom, right, bottom);
        gc.strokeLine(right, cY, right, bottom);
        // to rotate point
        gc.strokeLine(cX, top, cX, top-35);

        //resize point
        gc.setFill(Color.RED);
        gc.setStroke(Color.BLACK);
        gc.setLineDashes();
        gc.fillOval(right-5, bottom-5, 10, 10);
        gc.strokeOval(right-5, bottom-5, 10, 10);
        // to rotate point
        gc.fillOval(cX-5, top-35, 10, 10);
        gc.strokeOval(cX-5, top-35, 10, 10);
    }

    /* combination of group object drawer*/
    private void drawGroup(GraphicsContext gc, Groupable g)
    {
        for (Groupable child : g.getChildren())
        {
            drawStarOrGroup(gc, child);
        }

        double top, bottom, left, right;
        double w, h;
        double cX, cY;

        w = g.getWidth();
        h = g.getHeight();

        top = g.getTop();
        bottom = g.getBottom();
        left = g.getLeft();
        right = g.getRight();

        // center
        cX = g.getCenterX();
        cY = g.getCenterY();

        gc.save();
        gc.translate(cX, cY);
        gc.rotate(g.getAngle());
        gc.translate(-cX, -cY);

        if (this.iModel.isSelected(g))
        {
            drawGroupSelected(gc, g);
        }
        else
        {
            drawGroupUnSelected(gc, g);
        }

        gc.restore();

    }

    /* unselected group*/
    private void drawGroupUnSelected(GraphicsContext gc, Groupable g)
    {
        double top, bottom, left, right;
        double w, h;
        double cX, cY;

        w = g.getWidth();
        h = g.getHeight();

        top = g.getTop();
        bottom = g.getBottom();
        left = g.getLeft();
        right = g.getRight();

        cX = g.getCenterX();
        cY = g.getCenterY();

        gc.setLineDashes(5);
        gc.setLineWidth(1);
        gc.setStroke(Color.GRAY);
        gc.strokeRect(left, top, w, h);

    }

    /* selected group + handles*/
    private void drawGroupSelected(GraphicsContext gc, Groupable g)
    {
        double top, bottom, left, right;
        double w, h;
        double cX, cY;

        w = g.getWidth();
        h = g.getHeight();

        top = g.getTop();
        bottom = g.getBottom();
        left = g.getLeft();
        right = g.getRight();

        cX = g.getCenterX();
        cY = g.getCenterY();

        gc.setLineDashes(5);
        gc.setLineWidth(1);
        gc.setStroke(Color.RED);
        gc.strokeRect(left, top, w, h);
        gc.strokeLine(cX, top, cX, top-35);
        gc.setLineDashes();

        //resize point
        gc.setFill(Color.RED);
        gc.setStroke(Color.GRAY);
        gc.setLineDashes();
        gc.fillOval(right-5, bottom-5, 10, 10);
        gc.strokeOval(right-5, bottom-5, 10, 10);
        // to rotate point
        gc.fillOval(cX-5, top-35, 10, 10);
        gc.strokeOval(cX-5, top-35, 10, 10);

    }

    /* draw star or stars' group*/
    private void drawStarOrGroup(GraphicsContext gc, Groupable g)
    {
        if (!g.hasChildren())
        {
            draw_helper(gc, g);
            ((Star) g).offScreenBitmap();
        }
        else
        {
            drawGroup(gc, g);
        }
    }

    public void update()
    {
        draw();
    }

    public void setModel(StarModel model)
    {
        this.model = model;
    }

    public void setIModel(InteractionModel iModel)
    {
        this.iModel = iModel;
    }

    private void undateLabel()
    {
        if (iModel != null)
        {
            // make it less cost bigO
            if (!this.prevCommand.equals(this.iModel.getLastCommand()))
            {
                this.LastCmdLabel.setText("Last Command: " + this.iModel.getLastCommand());
            }
            if (this.prevUndoStack != this.iModel.undoStackSize())
            {
                this.undoLabel.setText("Undo stack size: " + this.iModel.undoStackSize());
            }
            if (this.prevRedoStack != this.iModel.redoStackSize())
            {
                this.redoLabel.setText("Redo stack size: " + this.iModel.redoStackSize());
            }

            this.prevCommand = this.iModel.getLastCommand();
            this.prevUndoStack = this.iModel.undoStackSize();
            this.prevRedoStack = this.iModel.redoStackSize();
        }
    }

}
