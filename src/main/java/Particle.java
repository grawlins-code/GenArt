import java.awt.*;
import java.awt.Graphics;

public class Particle {
    private int x,y,radius,xDirection, xSpeed,yDirection,ySpeed;
    private Color color;
    private int width, height;
    private double angle=0;
    private double angularSpeed=0.05;
    private int orbitRadius =50;
    private int centerX;
    private int centerY;

    public Particle(int x, int y, int radius, Color color, int windowWidth, int windowHeight){
        this.x=x;
        this.y=y;
        this.radius=radius;
        this.color=color;
        xDirection =1;
        yDirection =1;
        width =windowWidth;
        height = windowHeight;
        xSpeed =(int)(2+Math.random()*(5-2));
        ySpeed =(int)(2+Math.random()*(5-2));;
        centerX=windowWidth/2;
        centerY=windowHeight/2;
    }
    public int randInt(int min,int max){
        return (int)(min+Math.random()*(max-min));
    }

    public double randDouble(double min, double max){
        return min +Math.random()*(max-min);
    }

    public void draw(Graphics2D g){
        g.setColor(color);
        g.fillOval(x,y,radius*2,radius*2);
    }

    public void updateParticle(){
        angle+=angularSpeed;
        x=(int)(centerX+orbitRadius*Math.cos(angle));
        y=(int)(centerX+orbitRadius*Math.sin(angle));
    }
//    public void updateParticle(){
//        if(Math.random()>= .90||x+radius*2> width){
//            xDirection *= -1;
//        }
//        if(y<= 0||y+radius*2> height){
//            yDirection *= -1;
//        }
//        x += xSpeed * xDirection;
//        y+= ySpeed * yDirection;
//
//    }
}
