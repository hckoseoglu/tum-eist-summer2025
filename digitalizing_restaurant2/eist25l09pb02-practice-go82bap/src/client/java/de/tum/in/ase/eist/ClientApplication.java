package de.tum.in.ase.eist;

import de.tum.in.ase.eist.controller.CustomerController;
import de.tum.in.ase.eist.controller.OrderController;
import de.tum.in.ase.eist.view.HomeScene;
import de.tum.in.ase.eist.view.CustomerScene;
import de.tum.in.ase.eist.view.OrderScene;
import javafx.application.Application;
import javafx.stage.Stage;

public class ClientApplication extends Application {
    private final CustomerController customerController = new CustomerController();
    private final OrderController orderController = new OrderController();
    private Stage stage;

    @Override
    public void start(Stage primaryStage) {
        this.stage = primaryStage;

        primaryStage.setScene(new HomeScene(this));
        primaryStage.show();
    }

    public void showHomeScene() {
        stage.setScene(new HomeScene(this));
    }

    public void showPersonScene() {
        stage.setScene(new CustomerScene(customerController, this));
    }

    public void showOrderScene() {
        stage.setScene(new OrderScene(orderController, this));
    }

    public Stage getStage() {
        return stage;
    }
}
