/*
Name: Tanakan Sojisirikul
NSID: tas199
Student#: 11175553
Course: CMPT381-01 T05
*/

package com.example.cmpt381_a4;

import com.example.cmpt381_a4.View.*;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class StarEditor extends Application {

    public void start(Stage stage)
    {
        MainUI root = new MainUI();
        Scene s = new Scene(root);
        stage.setScene(s);
        stage.setTitle("Star Editor");
        stage.setResizable(false);
        stage.show();
    }
}
