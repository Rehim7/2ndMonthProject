package accesscontrolsystem;

import java.util.ArrayList;
import java.util.Scanner;


class Workers {
    private String name;
    private int Id;
    private String rank;

    public Workers(String name, int id, String rank) {
        this.name = name;
        this.Id = id;
        this.rank = rank;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRank() {
        return rank;
    }

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public void setRank(String rank) {
        this.rank = rank;
    }


    @Override
    public String toString() {
        return "Workers{" +
                "name='" + name + '\'' +
                ", Id=" + Id +
                ", rank='" + rank + '\'' +
                '}';
    }

}