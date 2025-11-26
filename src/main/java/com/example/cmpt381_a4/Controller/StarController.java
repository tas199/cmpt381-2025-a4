package com.example.cmpt381_a4.Controller;

import com.example.cmpt381_a4.Model.*;
import javafx.scene.input.MouseEvent;

public class StarController
{
    private StarModel model;

    public void setModel(StarModel m)
    {
        this.model = m;
    }

    public void handleMousePressed(MouseEvent e)
    {
        Star s = model.createStar(e.getX(), e.getY());
        model.addStar(s);
    }


}
