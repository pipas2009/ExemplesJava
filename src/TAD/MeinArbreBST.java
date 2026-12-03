package TAD;

import processing.core.PApplet;

public class MeinArbreBST extends PApplet {

    ArbreBST arbreBST;
    int valorMax, valorMin;

    public static void main(String[] args) {
        PApplet.main("TAD.MeinArbreBST");
    }

    public void settings(){size(1400,800);}
    public void setup(){
        arbreBST= new ArbreBST();
        creaArbreBST();
    }

    public void creaArbreBST(){
        arbreBST= new ArbreBST();
        for(int i=0; i<10; i++){
            int nr= (int)random(0,100);
            arbreBST.addElement(nr);
        }

        arbreBST.addElement(88);
        arbreBST.inordre();
        arbreBST.preordre();
        arbreBST.postordre();
        arbreBST.revers();

        arbreBST.bfs(arbreBST.arrel, -1);

        valorMax= arbreBST.getMaxim();
        valorMin= arbreBST.getMinim();
    }

    public void draw(){
        background(255);
        arbreBST.display(this, arbreBST.arrel, width/2, 100, 50,0);

        fill(0); textSize(8); textAlign(LEFT);
        text("MINIM"+valorMin,100,100);
        text("MAXIM"+valorMax,100,140);
    }

    public void mousePressed(){
        creaArbreBST();
    }


}
