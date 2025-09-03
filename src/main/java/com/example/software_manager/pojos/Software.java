package com.example.software_manager.pojos;

import java.util.Objects;

public class Software implements Comparable<Software>{
    private String name;
    private String path;
    private int  rating;

    public Software(String name, String path, int rating) {
        this.name = name;
        this.path = path;
        this.rating = rating;
    }

    public Software(String csv) {
        // Type;Name;Path;Rating;ProgrammingLanguage;editing_software
        String words[] = csv.split(";");
        this.name = words[1];
        this.path = words[2];
        this.rating = Integer.parseInt(words[3]);
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public int compareTo(Software o) {
        return this.name.compareToIgnoreCase(o.name);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Software software = (Software) o;
        return rating == software.rating && Objects.equals(name, software.name) && Objects.equals(path, software.path);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, path, rating);
    }

    @Override
    public String toString() {
        return String.format("%s is a software with %s out of 10 Stars and the Path to the software is %s", this.name, this.rating, this.path);
    }

    public String toFileString() {
        return String.format("%s;%s;%s",name,path,rating);
    }
}
