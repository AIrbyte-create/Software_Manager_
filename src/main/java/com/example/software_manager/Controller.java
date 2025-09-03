package com.example.software_manager;

import com.example.software_manager.pojos.Creative_Software;
import com.example.software_manager.pojos.Programming_Software;
import com.example.software_manager.pojos.Software;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.text.Text;

public class Controller {
    @FXML
    private ListView<Software> lvSoftware;
    @FXML
    private Button btLoadCSV;
    @FXML
    private Button btSaveCSV;
    @FXML
    private TextField tfType;
    @FXML
    private TextField tfName;
    @FXML
    private TextField tfRating;
    @FXML
    private Text LanguageCreative;
    @FXML
    private TextField tfPath;
    @FXML
    private TextField tfLanguageCreative;
    @FXML
    private Button btSaveEdit;
    @FXML
    private Button btClearForm;
    @FXML
    private Button btDelete;

    private  DataController dataController;

    public void initialize(){
        dataController = new DataController();
        dataController.update();
        lvSoftware.setItems(dataController.getShownsoftware());

        ContextMenu contextMenu = new ContextMenu();
        Menu filterMenu = new Menu("Software-Typ-Filter");

        MenuItem itemFilterCreative = new MenuItem("Creative-Software");
        MenuItem itemFilterProgramming = new MenuItem("Programming-Software");
        MenuItem itemFilterAlle = new MenuItem("Alle-Softwaretypen");

        filterMenu.getItems().addAll(itemFilterCreative,itemFilterProgramming,itemFilterAlle);
        contextMenu.getItems().add(filterMenu);

        lvSoftware.setOnMouseReleased(mouseEvent -> {
            if (mouseEvent.isPopupTrigger()) {
                contextMenu.show(lvSoftware, mouseEvent.getScreenX(), mouseEvent.getScreenY());
            } else { // TODO Warum kommt kein ContextMenu? (Behoben)
                contextMenu.hide();
            }
        });

        itemFilterProgramming.setOnAction(actionEvent -> {
            dataController.filterSoftware("Programming");
            //Todo Fehler Dublizierende Elemente (Behoben)
        });

        itemFilterAlle.setOnAction(actionEvent -> {
            dataController.filterSoftware("ALL");
        });

        itemFilterCreative.setOnAction(actionEvent -> {
            dataController.filterSoftware("Creative");
        });

        btLoadCSV.setOnAction(actionEvent -> {
            loadCSV();
        });

        btSaveCSV.setOnAction(actionEvent -> {
            safeCSV();
        });

        btClearForm.setOnAction(actionEvent -> {
            clearAll();
        });

        btSaveEdit.setOnAction(actionEvent -> {
            onAdd();
        });


        btDelete.setOnAction(actionEvent -> {
            onDelete();
        });

        lvSoftware.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Software>() {
            @Override
            public void changed(ObservableValue<? extends Software> observableValue, Software software, Software t1) {
                if (software != null) {
                    tfName.setText(t1.getName());
                    tfPath.setText(t1.getPath());
                    tfRating.setText(String.valueOf(t1.getRating()));

                    String type;
                    if (t1 instanceof Creative_Software) {
                        type = "Creative";
                        LanguageCreative.setText("Creative?");
                    } else {
                        type = "Programming";
                        LanguageCreative.setText("Programming-Language:");
                    }
                    tfType.setText(type);

                }
            }
        });


    }

    private void onDelete() {
    }

    private void errorHandler(String errorTitle, String errormessage){
        Alert erroralert = new Alert(Alert.AlertType.ERROR);
        erroralert.setTitle(errorTitle);
        erroralert.setContentText(errormessage);
        erroralert.showAndWait();
    }

    private void onAdd() {
        try {
            String type = tfType.getText().trim();
            String name = tfName.getText().trim();
            String rating = tfRating.getText().trim();
            String path = tfPath.getText().trim();
            String languagecreative =tfLanguageCreative.getText().trim();
            if(type.isBlank() || name.isBlank() || rating.isBlank() || path.isBlank() || languagecreative.isBlank()){
                throw new RuntimeException("Please fill out all fields!");
            }

            if(type.startsWith("Creative")){
                Creative_Software creativeSoftware = new Creative_Software(name,path,Integer.parseInt(rating),Boolean.parseBoolean(languagecreative));
                if(dataController.softwareExist(creativeSoftware)){
                    throw  new RuntimeException("Please dont add a already added software");
                }
                dataController.addSoftware(creativeSoftware);
            }

            if(type.startsWith("Program")){
                Programming_Software programmingSoftware = new Programming_Software(name,path,Integer.parseInt(rating),languagecreative);
                if(dataController.softwareExist(programmingSoftware)){
                    throw  new RuntimeException("Please dont add a already added software");
                }
                dataController.addSoftware(programmingSoftware);
            }
        } catch (Exception e) {
            errorHandler("Please fill out all Fields correctly!",e.getMessage());
        }
    }

    private void clearAll() {
        tfName.setText("");
        tfLanguageCreative.setText("");
        tfType.setText("");
        tfPath.setText("");
        tfRating.setText("");

    }

    public void loadCSV(){
        this.dataController.update();
    }

    public void safeCSV(){
        this.dataController.saveToCsv();
    }



}