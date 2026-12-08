package com.politecnicomalaga.juegodelavida;

public class Bacteria {
    //atributos

    private boolean estado;
    private int vecinas;
    private int posX;
    private int posY;



    //constructor
    public Bacteria(boolean estado, int vecinas, int posX, int posY ){
        this.estado=estado;
        this.vecinas=vecinas;
        this.posX=posX;
        this.posY=posY;
    }


    //getter
    public int getPosY() {
        return posY;
    }

    public int getPosX() {
        return posX;
    }

    public boolean isEstado() {
        return estado;
    }

    public int getVecinas() {
        return vecinas;
    }

    //setter
    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public void setVecinas(int vecinas) {
        this.vecinas = vecinas;
    }

    public void setPosX(int posX) {
        this.posX = posX;
    }

    public void setPosY(int posY) {
        this.posY = posY;
    }
}

