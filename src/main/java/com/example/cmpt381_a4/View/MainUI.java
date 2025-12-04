/*
Name: Tanakan Sojisirikul
NSID: tas199
Student#: 11175553
Course: CMPT381-01 T05
*/

package com.example.cmpt381_a4.View;

import com.example.cmpt381_a4.Controller.*;
import com.example.cmpt381_a4.Model.*;

import javafx.scene.layout.Pane;

public class MainUI extends Pane
{
    public MainUI()
    {
        StarController controller = new StarController();
        StarView view = new StarView();
        StarModel model = new StarModel();
        InteractionModel iModel = new InteractionModel();

        view.setupEvents(controller);
        view.setModel(model);
        view.setIModel(iModel);
        controller.setModel(model);
        controller.setIModel(iModel);
        controller.setView(view);

        model.addSubscriber(view);
        iModel.addSubscriber(view);

        this.getChildren().add(view);

        this.sceneProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                newValue.setOnKeyPressed(controller::handleKeyPressed);
            }
        });

    }

}
