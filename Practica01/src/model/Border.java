package model;

public class Border {

    private int grosor;
    private String color;

    public Border(int grosor, String color) {
        this.grosor = grosor;
        this.color = color;
    }

    public int getGrosor() {
        return grosor;
    }

    public void setGrosor(int grosor) {
        this.grosor = grosor;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}
