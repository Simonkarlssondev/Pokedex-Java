package org.example.demo_demo_demo.model;

public class Pokemon {
    private int id;
    private String name;
    private String type;



   public Pokemon (int id, String name, String type){
       this.id = id;
       this.name = name;
       this.type = type;
   }

    public int getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public String getName() {
        return name;
    }
}

