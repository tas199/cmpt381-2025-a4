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
    /* star size component*/
    private double x, y;
    private double top, bottom, left, right;
    private double angle;

    /* offscreen bitmap tool*/
    private WritableImage buffer;
    private PixelReader reader;
    private double prevWidth,  prevHeight;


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

    public double getX()
    {
        return this.x;
    }

    public double getY()
    {
        return this.y;
    }

    @Override
    public double getTop()
    {
        return this.top;
    }

    @Override
    public double getBottom()
    {
        return this.bottom;
    }
    @Override
    public double getLeft() {
        return this.left;
    }
    @Override
    public double getRight()
    {
        return this.right;
    }
    @Override
    public double getWidth()
    {
        return Math.abs(this.right - this.left);
    }
    @Override
    public double getHeight()
    {
        return Math.abs(this.bottom - this.top);
    }
    @Override
    public double getCenterX()
    {
        return this.left + getWidth() / 2;
    }
    @Override
    public double getCenterY()
    {
        return this.top + getHeight() / 2;
    }
    @Override
    public double getAngle()
    {
        return angle;
    }
    @Override
    public void setAngle(double angle)
    {
        this.angle = angle;
    }
    @Override
    public void move(double dX, double dY)
    {
        this.x += dX;
        this.y += dY;
        this.top += dY;
        this.bottom += dY;
        this.left += dX;
        this.right += dX;
    }

    /* resize the object creating*/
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

    @Override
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

    /* creation condition tool*/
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

    public Point2D unrotated(double x, double y)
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

    /* object bitmap*/
    // Ref: CMPT381: BitmapDemo2025
    public void offScreenBitmap()
    {
        double w, h;

        // minimum size of star
        w = Math.max(getWidth(), 15);
        h = Math.max(getHeight(), 15);

        // stop keeping snapshot frequency snap, less bigO cost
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
        // centered at 0,0
        offscreenGC.translate(w/2, h/2);
        offscreenGC.fillPolygon(x_pt, y_pt, 8);

        offscreen.snapshot(null, this.buffer);
        this.reader = this.buffer.getPixelReader();
    }

    @Override
    public boolean contains(double x, double y)
    {
        int px, py;
        Point2D p;

        if (this.buffer != null && this.reader != null)
        {
            p = unrotated(x, y);
            // shift it to 00 for left-top
            px = (int) (p.getX() + getWidth()/2);
            py = (int) (p.getY() + getHeight()/2);

            // if x and y inside bitmap star (white color) boundary
            if (px >= 0 && px < this.buffer.getWidth() &&
                    py >= 0 && py < this.buffer.getHeight())
            {
                return (reader.getColor(px, py).equals(Color.WHITE));
            }
        }

        return false;
    }

}
