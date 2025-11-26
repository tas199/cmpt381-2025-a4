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

    double shapeTop, shapeBottom, shapeLeft, shapeRight;

    public StarView()
    {
        myCanvas = new Canvas(500, 500);
        gc = myCanvas.getGraphicsContext2D();
        this.getChildren().add(myCanvas);
    }

    public void setupEvents(StarController controller)
    {
        setOnMousePressed(controller::handleMousePressed);
    }

    public void draw()
    {
        gc.clearRect(0, 0, myCanvas.getWidth(), myCanvas.getHeight());
        for (Star s : this.model.getStars())
        {
            drawStar_helper(this.gc, s);
        }
    }


    private void drawStar_helper(GraphicsContext gc, Star s)
    {
        double w, h;
        double[] x_pt, y_pt ;

        w = s.getWidth();
        h = s.getHeight();

        double xx = s.getX();
        double yy = s.getY();

        // circle
        gc.setLineDashes(10);
        gc.setLineWidth(1);
        gc.setStroke(Color.BLACK);
        gc.strokeOval(s.getX(), s.getY(), w, h);
        gc.setLineDashes(0);

        // 4 points star shape
        gc.setFill(Color.LIMEGREEN);
        gc.setStroke(Color.BLACK);
        gc.setLineWidth(1);
        x_pt = new double[8];
        y_pt = new double[8];
        // left point
        x_pt[0] = xx + -w/2;
        y_pt[0] = yy + 0;
        // joint b/w left&top
        x_pt[1] = xx + -w/8;
        y_pt[1] = yy + -h/8;
        // top point
        x_pt[2] = xx + 0;
        y_pt[2] = yy + -h/2;
        // joint b/w top&right
        x_pt[3] = xx + w/8;
        y_pt[3] = yy + -h/8;
        // right point
        x_pt[4] = xx + w/2;
        y_pt[4] = yy + 0;
        // joint point b/w right&bottom
        x_pt[5] = xx + w/8;
        y_pt[5] = yy + h/8;
        // bottom
        x_pt[6] = xx+ 0;
        y_pt[6] = yy + h/2;
        // joint point b/w bottom
        x_pt[7] = xx + -w/8;
        y_pt[7] = yy + h/8;

        gc.fillPolygon(x_pt, y_pt, 8);
        gc.strokePolygon(x_pt, y_pt, 8);


    }
    public void update()
    {
        draw();
    }

    public void setModel(StarModel model)
    {
        this.model = model;
    }

    public void setShape(Star s)
    {
        shapeTop = s.getX();
        shapeRight = s.getX();

    }
}
