/*
Name: Tanakan Sojisirikul
NSID: tas199
Student#: 11175553
Course: CMPT381-01 T05
*/

package com.example.cmpt381_a4.Model;

public class InteractionModel
{
    /**/
    private Star selected;
    private PSManager subs;

    public InteractionModel()
    {
        this.selected = null;
        this.subs = new PSManager();
    }

    /* getter, setter, etc.*/

    public Star getSelected()
    {
        return this.selected;
    }

    public void setSelected(Star selected)
    {
        this.selected = selected;
        this.subs.notifySubscribers();
    }

    public void clearSelected()
    {
        this.selected = null;
        this.subs.notifySubscribers();
    }

    // calculation ref. [1][2]
    public double rotateX(double x, double y)
    {
        double angleRad, sinA, cosA;
        double dX, dY;
        angleRad = Math.toRadians(-this.selected.getAngle());
        sinA = Math.sin(angleRad);
        cosA = Math.cos(angleRad);
        dX = x - this.selected.getCenterX();
        dY = y - this.selected.getCenterY();

        return dX*cosA - dY*sinA + this.selected.getCenterX();
    }

    public double rotateY(double x, double y)
    {
        double angleRad, sinA, cosA;
        double dX, dY;
        angleRad = Math.toRadians(-this.selected.getAngle());
        sinA = Math.sin(angleRad);
        cosA = Math.cos(angleRad);
        dX = x - this.selected.getCenterX();
        dY = y - this.selected.getCenterY();

        return dX*sinA + dY*cosA + this.selected.getCenterY();
    }


    public boolean isOnResizeButton(double x, double y)
    {
        if (this.selected == null)
        {
            return false;
        }

        double buttonSize;
        double inT, inB, inL, inR;
        double rX, rY;

        buttonSize = 12;
        inT = this.selected.getBottom() - buttonSize / 2;
        inB = this.selected.getBottom() + buttonSize / 2;
        inL = this.selected.getRight() - buttonSize / 2;
        inR = this.selected.getRight() + buttonSize / 2;

        rX = rotateX(x, y);
        rY = rotateY(x, y);

        return (rX >= inL && rX <= inR &&
                rY >= inT && rY <= inB);

    }

    public boolean isOnRotateButton(double x, double y)
    {

        if (this.selected == null)
        {
            return false;
        }

        double buttonSize;
        double atX, atY;
        double inT, inB, inL, inR;
        double rX, rY;

        buttonSize = 12;
        atX = this.selected.getLeft() + (this.selected.getWidth()/2);
        atY = this.selected.getTop()-30;

        inT = atY - buttonSize / 2;
        inB = atY + buttonSize / 2;
        inL = atX - buttonSize / 2;
        inR = atX + buttonSize / 2;

        rX = rotateX(x, y);
        rY = rotateY(x, y);

        return (rX >= inL && rX <= inR &&
                rY >= inT && rY <= inB);


    }



    /*
    public boolean isOnResizeButton(double mouseX, double mouseY) {
        if (this.selected == null) return false;

        // star center
        double centerX = selected.getLeft() + selected.getWidth()/2;
        double centerY = selected.getTop() + selected.getHeight()/2;

        // rotate mouse coords back by -angle
        double angleRad = Math.toRadians(-selected.getAngle());
        double rotatedX = Math.cos(angleRad) * (mouseX - centerX) - Math.sin(angleRad) * (mouseY - centerY) + centerX;
        double rotatedY = Math.sin(angleRad) * (mouseX - centerX) + Math.cos(angleRad) * (mouseY - centerY) + centerY;

        double buttonSize = 10;
        double inT = selected.getBottom() - buttonSize / 2;
        double inB = selected.getBottom() + buttonSize / 2;
        double inL = selected.getRight() - buttonSize / 2;
        double inR = selected.getRight() + buttonSize / 2;

        return rotatedX >= inL && rotatedX <= inR && rotatedY >= inT && rotatedY <= inB;
    }

    public boolean isOnRotateButton(double mouseX, double mouseY) {
        if (this.selected == null) return false;

        double centerX = selected.getLeft() + selected.getWidth()/2;
        double centerY = selected.getTop() + selected.getHeight()/2;

        // rotate mouse coords back by -angle
        double angleRad = Math.toRadians(-selected.getAngle());
        double rotatedX = Math.cos(angleRad) * (mouseX - centerX) - Math.sin(angleRad) * (mouseY - centerY) + centerX;
        double rotatedY = Math.sin(angleRad) * (mouseX - centerX) + Math.cos(angleRad) * (mouseY - centerY) + centerY;

        double buttonSize = 10;
        double atX = selected.getLeft() + selected.getWidth()/2;
        double atY = selected.getTop() - 30;

        double inT = atY - buttonSize / 2;
        double inB = atY + buttonSize / 2;
        double inL = atX - buttonSize / 2;
        double inR = atX + buttonSize / 2;

        return rotatedX >= inL && rotatedX <= inR && rotatedY >= inT && rotatedY <= inB;
    }
    */

    public void notifySubscribers()
    {
        this.subs.notifySubscribers();
    }



}

//reference
// [1] https://stackoverflow.com/questions/2259476/rotating-a-point-about-another-point-2d
// [2] https://stackoverflow.com/questions/27664171/calculate-new-x-y-position-based-on-angle-center-x-y-is-facing-for-a-radar
