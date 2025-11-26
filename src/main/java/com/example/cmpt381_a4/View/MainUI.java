package com.example.cmpt381_a4.View;

import com.example.cmpt381_a4.Controller.*;
import com.example.cmpt381_a4.Model.*;

import javafx.scene.layout.Pane;
import javafx.scene.layout.Region;

public class MainUI extends Region
{
    public MainUI()
    {
        StarController controller = new StarController();
        StarView view = new StarView();
        StarModel model = new StarModel();

        view.setupEvents(controller);
        view.setModel(model);
        controller.setModel(model);
        model.addSubscriber(view);


        this.getChildren().add(view);
    }

}
