package com.example.software_manager;

import com.example.software_manager.io.FileAccess;
import com.example.software_manager.pojos.Creative_Software;
import com.example.software_manager.pojos.Programming_Software;
import com.example.software_manager.pojos.Software;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.ArrayList;
import java.util.List;

public class DataController {
    private List<Software> softwares;
    private ObservableList<Software> shownsoftware;
    private String lastFilter;

    public static final String FILTER_ALL = "ALL";
    public static final String FILTER_Creative = "Creative";
    public static final String FILTER_Programming = "Programming";


    public DataController() {
        this.softwares = new ArrayList<>();
        this.shownsoftware = FXCollections.observableArrayList();
        this.lastFilter = FILTER_ALL;
        filterSoftware(lastFilter);
    }

    public void update() {

        this.shownsoftware.clear();
        this.softwares = FileAccess.loadAllSoftware();
        this.shownsoftware.addAll(this.softwares);
    }

    public void saveToCsv(){
        FileAccess.writeSoftware(shownsoftware);
    }

    public void addSoftware(Software software) {
        this.softwares.add(software);
        this.shownsoftware.add(software);
        this.filterSoftware(lastFilter);
    }

    public boolean softwareExist(Software software) {
        return this.softwares.contains(software);
    }

    public void filterSoftware(String option) {
        this.lastFilter = option;
        this.shownsoftware.clear();

        if (option.equals(FILTER_ALL)) {
            this.shownsoftware.addAll(this.softwares);
        } else if (option.equals(FILTER_Creative)) {
            for (Software software : this.softwares) {
                if (software instanceof Creative_Software) {
                    this.shownsoftware.add(software);
                }
            }
        } else if (option.equalsIgnoreCase(FILTER_Programming)) {
            for (Software software : this.softwares) {
                if (software instanceof Programming_Software) {
                    this.shownsoftware.add(software);
                }

            }

        }


    }


    public ObservableList<Software> getShownsoftware() {
        return shownsoftware;
    }
}
