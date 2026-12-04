package com.example;

public abstract class NamedObject {

    private String title;

    protected NamedObject(String title){
        this.title = title;
    }

    public String getName(){
        return title;
    }


    
}
