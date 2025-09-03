package com.example.software_manager.pojos;

public class Creative_Software extends Software implements SwitchEditing{
    private boolean editing_software;

    public Creative_Software(String name, String path, int rating, boolean editing_software) {
        super(name, path, rating);
        this.editing_software = editing_software;
    }

    public Creative_Software(String csv) {
        // Type;Name;Path;Rating;ProgrammingLanguage;editing_software
        super(csv);
        String words[] = csv.split(";");
        this.editing_software = Boolean.parseBoolean(words[5]);
    }

    public boolean getisEditing_software() {
        return this.editing_software;
    }


    @Override
    public void switchEditing() {
        if(this.editing_software){
            editing_software = false;
        }   else {
            editing_software = true;
        }
    }

    @Override
    public String toString() {
        return String.format("%s , it is %s often in editing scenarious", super.toString(), this.editing_software ? "used" : "not used");
    }
    @Override
    public String toFileString() {
        return String.format("%s;%s",super.toFileString(),this.editing_software);
    }

}
