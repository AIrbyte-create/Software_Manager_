package com.example.software_manager.pojos;

public class Programming_Software extends Software{
    private String programmingLanguage;


    public Programming_Software(String name, String path, int rating, String programmingLanguage) {
        super(name, path, rating);
        this.programmingLanguage = programmingLanguage;
    }

    public Programming_Software(String csv) {
        super(csv);
        // Type;Name;Path;Rating;ProgrammingLanguage;editing_software
        String words[] = csv.split(";");
        this.programmingLanguage = words[4];

    }

    public String getProgrammingLanguage() {
        return programmingLanguage;
    }

    @Override
    public String toString() {
        return String.format("%s , it is a good software to code %s", super.toString(),this.programmingLanguage);
    }

    @Override
    public String toFileString() {
        return String.format("%s;%s",super.toFileString(),programmingLanguage);
    }
}
