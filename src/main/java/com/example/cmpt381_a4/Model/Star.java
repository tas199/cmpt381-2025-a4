/*
Name: Tanakan Sojisirikul
NSID: tas199
Student#: 11175553
Course: CMPT381-01 T05
*/

package com.example.cmpt381_a4.Model;

import javafx.geometry.Point2D;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.PixelReader;
import javafx.scene.image.WritableImage;
import javafx.scene.paint.Color;
import javafx.scene.transform.Rotate;

import java.util.ArrayList;

public class Star implements Groupable
{
    /* star's size*/
    private double x, y;

    private double top, bottom, left, right;

    private double prevWidth,  prevHeight;

    private double angle;

    private WritableImage buffer;
    private PixelReader reader;

    /* class's constructor*/
    public Star(double x, double y)
    {
        this.x = x;
        this.y = y;
        this.top = y;
        this.bottom = y;
        this.left = x;
        this.right = x;
        this.angle = 0;

    }

    /* getter, setter, etc.*/

    public double getX()
    {
        return this.x;
    }

    public double getY()
    {
        return this.y;
    }

    public double getTop()
    {
        return this.top;
    }

    public double getBottom()
    {
        return this.bottom;
    }

    public double getLeft() {
        return this.left;
    }

    public double getRight()
    {
        return this.right;
    }

    public double getAngle()
    {
        return angle;
    }

    public void setAngle(double angle)
    {
        this.angle = angle;
    }

    public void move(double dX, double dY)
    {
        this.x += dX;
        this.y += dY;
        this.top += dY;
        this.bottom += dY;
        this.left += dX;
        this.right += dX;
    }

    public void resizeForCreate(double x2, double y2)
    {
        if (x2 <= this.x)
        {
            x2 = this.x;
        }
        if (y2 <= this.y)
        {
            y2 = this.y;
        }
        this.top = this.y;
        this.bottom = y2;
        this.left = this.x;
        this.right = x2;
    }

    public void resize(double w, double h)
    {
        // minimum size
        double min;
        double newW, newH;
        double cX, cY;

        min = 15;
        newW = Math.max(w, min);
        newH = Math.max(h, min);
        cX = getCenterX();
        cY = getCenterY();

        this.left = cX - newW/2;
        this.right = cX + newW/2;
        this.top = cY - newH/2;
        this.bottom = cY + newH/2;
    }

    public double getWidth()
    {
        return this.right - this.left;
    }

    public double getHeight()
    {
        return this.bottom - this.top;
    }

    public double getCenterX()
    {
        return this.left + getWidth() / 2;
    }

    public double getCenterY()
    {
        return this.top + getHeight() / 2;
    }

    public boolean isDragRightBottom()
    {
        return (this.right > this.left+5) && (this.bottom > this.top+5);
    }

    @Override
    public boolean hasChildren()
    {
        return false;
    }

    @Override
    public ArrayList<Groupable> getChildren()
    {
        return null;
    }

    public Point2D unrotatedStar(double x, double y)
    {
        Rotate r;
        Point2D p, u;
        // unrotated x y
        double uX, uY;

        // get unrotated point
        r = new Rotate(-this.angle, getCenterX(), getCenterY());
        p = r.transform(x, y);

        // world to local coordinate transform
        // easier for position applying
        uX = p.getX() - getCenterX();
        uY = p.getY() - getCenterY();
        u = new Point2D(uX, uY);

        return u;
    }

    public void offScreenBitmap()
    {
        double w, h;

        w = Math.max(getWidth(), 15);
        h = Math.max(getHeight(), 15);

        if (this.buffer == null || this.prevWidth != w || this.prevHeight != h )
        {
            offScreenBitmapHelper(w, h);
        }

        this.prevWidth = w;
        this.prevHeight = h;
    }

    private void offScreenBitmapHelper(double w, double h)
    {
        double cX, cY;
        double[] x_pt, y_pt ;

        // center
        cX = 0;
        cY = 0;

        Canvas offscreen = new Canvas(w, h);
        GraphicsContext offscreenGC = offscreen.getGraphicsContext2D();

        this.buffer = new WritableImage((int) w,  (int) h);
        offscreenGC.setFill(Color.BLACK);
        offscreenGC.fillRect(0, 0, w, h);

        // 4 points star shape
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
        offscreenGC.setFill(Color.WHITE);
        offscreenGC.translate(w/2, h/2);
        offscreenGC.fillPolygon(x_pt, y_pt, 8);

        offscreen.snapshot(null, this.buffer);
        this.reader = this.buffer.getPixelReader();
    }

    public boolean contains(double x, double y)
    {
        int px, py;
        Point2D p;

        if (this.buffer == null || this.reader == null)
        {
            offScreenBitmap();
        }

        if (this.buffer != null && this.reader != null)
        {
            p = unrotatedStar(x, y);
            // match with write able image
            px = (int) (p.getX() + getWidth()/2);
            py = (int) (p.getY() + getHeight()/2);

            // if x and y inside bitmap (rectangle) boundary
            if (px >= 0 && px < this.buffer.getWidth() &&
                    py >= 0 && py < this.buffer.getHeight())
            {
                return (reader.getColor(px, py).equals(Color.WHITE));
            }
        }

        return false;
    }







}
