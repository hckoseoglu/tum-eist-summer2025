package de.tum.in.ase.eist.view;

import de.tum.in.ase.eist.ClientApplication;
import de.tum.in.ase.eist.controller.OrderController;
import de.tum.in.ase.eist.controller.CustomerController;
import de.tum.in.ase.eist.model.Order;
import de.tum.in.ase.eist.util.CustomerSortingOptions;
import de.tum.in.ase.eist.util.CustomerSortingOptions.SortField;
import de.tum.in.ase.eist.util.CustomerSortingOptions.SortingOrder;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Popup;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;


public class OrderScene extends Scene {
    private final OrderController orderController;
    private final ClientApplication application;
    private final ObservableList<Order> orderList;
    private final TableView<Order> table;

    public OrderScene(OrderController orderController, ClientApplication application) {
        super(new VBox(), 640, 500);
        this.orderController = orderController;
        this.application = application;
        this.orderList = FXCollections.observableArrayList();
    
        table = new TableView<>(orderList);
        table.setOnMousePressed(event -> {
            if (event.isPrimaryButtonDown()) {
                showPopup(table.getSelectionModel().getSelectedItem());
            }
        });
    
        var idColumn = new TableColumn<Order, String>("ID");
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        idColumn.setSortable(false);
        idColumn.setPrefWidth(620 / 4D);
        var customerIdColumn = new TableColumn<Order, String>("Customer ID");
        customerIdColumn.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        customerIdColumn.setSortable(false);
        customerIdColumn.setPrefWidth(620 / 4D);
        var itemColumn = new TableColumn<Order, String>("Menu Item");
        itemColumn.setCellValueFactory(new PropertyValueFactory<>("item"));
        itemColumn.setSortable(false);
        itemColumn.setPrefWidth(620 / 4D);
        var orderedOnColumn = new TableColumn<Order, String>("Ordered On");
        orderedOnColumn.setCellValueFactory(new PropertyValueFactory<>("orderedOn"));
        orderedOnColumn.setSortable(false);
        orderedOnColumn.setPrefWidth(620 / 4D);
        //noinspection unchecked
        table.getColumns().addAll(idColumn, customerIdColumn, itemColumn, orderedOnColumn);
    
        var vBox = new VBox(10, table, createButtonBox());
        vBox.setAlignment(Pos.CENTER);
        setRoot(vBox);
    
        orderController.getAllOrders(null, null, this::setOrders);
    }

    public HBox createButtonBox() {
        var backButton = new Button("Back");
        backButton.setOnAction(event -> application.showHomeScene());
        
        var addButton = new Button("Add Order");
        addButton.setOnAction(event -> showPopup(null));

        var refreshButton = new Button("Refresh");
        refreshButton.setOnAction(event -> orderController.getAllOrders(null, null, this::setOrders));

        var buttonBox = new HBox(10, backButton, addButton, refreshButton);
        buttonBox.setAlignment(Pos.CENTER);
        return buttonBox;
    }

    private void showPopup(Order order) {
        var popup = new Popup();
        var customerIdField = new TextField();
        customerIdField.setPromptText("Customer ID");
        customerIdField.setText(order == null ? "" : order.getCustomerId().toString());

        var itemField = new TextField();
        itemField.setPromptText("Menu Item");
        itemField.setText(order == null ? "" : order.getItem().name());

        var addButton = new Button("Save");
        addButton.setOnAction(event -> {
            var orderRequest = new Order.OrderRequest();
            orderRequest.setCustomerId(UUID.fromString(customerIdField.getText()));
            orderRequest.setItem(itemField.getText());
            if (order != null) {
                orderController.updateOrder(order.getId(), orderRequest, this::setOrders);
            } else {
                orderController.addOrder(orderRequest, this::setOrders);
            }
            popup.hide();
        });

        var cancelButton = new Button("Cancel");
        cancelButton.setOnAction(event -> popup.hide());

        var deleteButton = new Button("Delete");
        deleteButton.setTextFill(Color.RED);
        deleteButton.setOnAction(event -> {
            orderController.deleteOrder(order.getId(), this::setOrders);
            popup.hide();
        });

        var hBox = new HBox(10, addButton, cancelButton);
        hBox.setAlignment(Pos.CENTER);
        if (order != null) {
            hBox.getChildren().add(deleteButton);
        }

        var vBox = new VBox(10, customerIdField, itemField, hBox);
        vBox.setAlignment(Pos.TOP_CENTER);
        vBox.setBackground(new Background(new BackgroundFill(Color.WHITE, null, null)));
        vBox.setBorder(new Border(new BorderStroke(Color.BLACK, BorderStrokeStyle.SOLID, null, new BorderWidths(1))));
        vBox.setPrefWidth(200);
        vBox.setPrefHeight(150);
        vBox.setPadding(new Insets(5));
        popup.getContent().add(vBox);
        popup.show(application.getStage());
        popup.centerOnScreen();
    }

    private void setOrders(List<Order> orders) {
        Platform.runLater(() -> orderList.setAll(orders));
    }
}
