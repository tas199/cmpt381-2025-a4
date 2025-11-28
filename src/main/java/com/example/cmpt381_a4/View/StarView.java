package com.example.cmpt381_a4.View;

import com.example.cmpt381_a4.Controller.*;
import com.example.cmpt381_a4.Model.*;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;

public class StarView extends StackPane implements Subscriber
{
    private Canvas myCanvas;
    private GraphicsContext gc;

    private StarModel model;
    private InteractionModel iModel;

    public StarView()
    {
        myCanvas = new Canvas(1500, 900);
        gc = myCanvas.getGraphicsContext2D();
        this.getChildren().add(myCanvas);
    }

    public void setupEvents(StarController controller)
    {
        setOnMousePressed(controller::handleMousePressed);
        setOnMouseDragged(controller::handleMouseDragged);
        setOnMouseReleased(controller::handleMouseReleased);
    }

    public void draw()
    {
        gc.clearRect(0, 0, myCanvas.getWidth(), myCanvas.getHeight());
        for (Star s : this.model.getStars())
        {
            drawStar(this.gc, s);
            drawOuterOval(this.gc, s);
            if (s == iModel.getSelected())
            {
                drawOuterOvalSelected(this.gc, s);
            }

        }
    }

    private void drawStar(GraphicsContext gc, Star s)
    {
        double w, h;
        double cX, cY;
        double[] x_pt, y_pt ;

        w = s.getWidth();
        h = s.getHeight();

        // center
        cX = s.getLeft() + w/2;
        cY = s.getTop() + h/2;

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

    private void drawOuterOval(GraphicsContext gc, Star s)
    {
        double top, left;
        double w, h;

        w = s.getWidth();
        h = s.getHeight();

        top = s.getTop();
        left = s.getLeft();

        // center
        gc.setLineDashes(5);
        gc.setLineWidth(1);
        gc.setStroke(Color.BLACK);
        gc.strokeOval(left, top, w, h);

    }

    private void drawOuterOvalSelected(GraphicsContext gc, Star s)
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
        cX = left + w/2;
        cY = top + h/2;

        gc.setLineDashes(5);
        gc.setLineWidth(1);
        gc.setStroke(Color.RED);
        gc.strokeOval(left, top, w, h);
        // to resize point
        gc.strokeLine(cX, bottom, right, bottom);
        gc.strokeLine(right, cY, right, bottom);
        // to rotate point
        gc.strokeLine(cX, top, cX, top-40);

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
}
