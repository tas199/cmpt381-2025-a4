/*
Name: Tanakan Sojisirikul
NSID: tas199
Student#: 11175553
Course: CMPT381-01 T05
*/

package com.example.cmpt381_a4.View;

import com.example.cmpt381_a4.Controller.*;
import com.example.cmpt381_a4.Model.*;

import javafx.geometry.Point2D;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.PixelReader;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;

import java.util.HashMap;
import java.util.Map;

public class StarView extends StackPane implements Subscriber
{
    private Canvas myCanvas;
    private GraphicsContext gc;

    private StarModel model;
    private InteractionModel iModel;

    private Map<Star, WritableImage> buffers = new HashMap<>();
    private Map<Star, PixelReader> readers = new HashMap<>();
    public StarView()
    {
        this.myCanvas = new Canvas(1500, 900);
        this.gc = myCanvas.getGraphicsContext2D();
        this.getChildren().add(myCanvas);

        this.setMinSize(1500, 900);
        this.setPrefSize(1500, 900);
        this.setMaxSize(1500, 900);


    }

    public void setupEvents(StarController controller)
    {
        setOnMousePressed(e ->
        {
            requestFocus();
            controller.handleMousePressed(e);
            draw();

        });
        setOnMouseDragged(e ->
        {
            controller.handleMouseDragged(e);
            draw();

        });;
        setOnMouseReleased(e ->
        {
            controller.handleMouseReleased(e);
            draw();

        });;
        setOnKeyPressed(e ->
        {
            controller.handleKeyPressed(e);
        });

    }

    private void draw()
    {
        this.gc.clearRect(0, 0, this.myCanvas.getWidth(), this.myCanvas.getHeight());
        this.buffers.clear();
        this.readers.clear();

        for (Star s : this.model.getStars())
        {
            draw_helper(this.gc, s);
            offScreenBitmap(s);
        }
    }

    private void draw_helper(GraphicsContext gc, Star s)
    {
        double w, h;
        double cX, cY;

        w = s.getWidth();
        h = s.getHeight();

        // center
        cX = s.getLeft() + w/2;
        cY = s.getTop() + h/2;

        // center rotation
        gc.save();
        gc.translate(cX, cY);
        gc.rotate(s.getAngle());
        gc.translate(-cX, -cY);

        drawStar(gc, s);
        drawOuterOval(gc, s);
        if (s == iModel.getSelected())
        {
            drawOuterOvalSelected(this.gc, s);
        }


        gc.restore();
    }

    private void drawStar(GraphicsContext gc, Star s)
    {
        double w, h;
        double cX, cY;
        double[] x_pt, y_pt ;

        w = s.getWidth();
        h = s.getHeight();

        // center
        cX = s.getCenterX();
        cY = s.getCenterY();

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

    public void offScreenBitmap(Star s)
    {
        double w, h;
        double cX, cY;
        double[] x_pt, y_pt ;

        w = Math.max(s.getWidth(), 1);
        h = Math.max(s.getHeight(), 1);

        // center
        cX = 0 + w/2;
        cY = 0 + h/2;

        Canvas offscreen = new Canvas(w, h);
        GraphicsContext offscreenGC = offscreen.getGraphicsContext2D();
        WritableImage buffer = new WritableImage((int) w,  (int) h);

        offscreenGC.setFill(Color.BLACK);
        offscreenGC.fillRect(0, 0, w, h);

        // 4 points star shape
        offscreenGC.setFill(Color.WHITE);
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

        // center rotation, follow the green star
        offscreenGC.save();
        offscreenGC.translate(cX, cY);
        offscreenGC.rotate(s.getAngle());
        offscreenGC.translate(-cX, -cY);
        offscreenGC.fillPolygon(x_pt, y_pt, 8);
        offscreen.snapshot(null, buffer);
        this.buffers.put(s, buffer);
        this.readers.put(s, buffer.getPixelReader());
        offscreenGC.restore();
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

    public Star whichStar(double x, double y)
    {
        int px, py;
        px = 0;
        py = 0;
        Point2D p;

        for (Star s : this.model.getStars())
        {
            WritableImage buffer = this.buffers.get(s);
            PixelReader reader = this.readers.get(s);

            if (buffer != null && reader != null)
            {
                p = this.iModel.starLocal(s, x, y);
                px = (int) p.getX();
                py = (int) p.getY();
            }
               // if x and y inside bitmap (rectangle) boundary
               if (px >= 0 && px < buffer.getWidth() &&
                       py >= 0 && py < buffer.getHeight())
               {
                   // if mouse on the white color
                   if (reader.getColor(px, py).equals(Color.WHITE))
                   {
                       return s;
                   }
               }
           }
        // mouse not on a star
       return null;
    }
}
