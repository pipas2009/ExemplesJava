package TAD;

import processing.core.PApplet;

public class MeinPila extends PApplet {

    public static void main(String[] args) {
        PApplet.main("TAD.MeinPila");
    }

    Pila p;
    int lastPushed =-1, lastPopped=-1;
    public void settings(){
        size(1400,800);
    }

    public void setup(){
        p= new Pila();
    }

    public void draw(){
        background(105,70,70);
        p.display(this, 100, 50);

        textSize(54);
        text("PILA (STACK)", 400, 100);

        textSize(34);
        text("Núm. Elements: "+p.numElements(), 400, 200);
        text("Empty: "+p.isEmpty(), 400, 250);
        text("Full: "+p.isFull(), 400, 300);
        text("Last Popped: "+lastPopped, 400, 350);
        text("Last Pushed: "+lastPushed, 400, 400);
    }

    public void keyPressed(){
        if(key=='a' || key=='A'){
            if(!p.isFull()){
                lastPushed= (int)random(0,100);
                p.push(lastPushed);
                println("PUSH: "+ lastPushed);
            }else{
                println("No Push, stack is full");
            }
        }else if(key=='r' || key=='R'){
            if(!p.isEmpty()) {
                lastPopped = p.pop();
                println("POP: " + lastPopped);
            }
            else {
                println("No POP, stack is empty!!!!!");
            }
    }

    }
}
