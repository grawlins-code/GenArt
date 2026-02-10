import java.awt.*;
import java.awt.Graphics;

public class Particle {
    private int x,y,radius,xDirection, xSpeed,yDirection,ySpeed;
    private Color color;
    private int width, height;
    private double angle=0;
    private double angularSpeed=0.05;
    private int orbitRadius =20;
    private int centerX;
    private int centerY;
    private double timeSinceTouchedMilli;
    private double nextSpawnAllowedMilli;

    public Particle(int x, int y, int radius, Color color, int windowWidth, int windowHeight,double spawnTimer){
        this.x=x;
        this.y=y;
        this.radius=radius;
        this.color=color;
        xDirection =1;
        yDirection =1;
        width =windowWidth;
        height = windowHeight;
        xSpeed =(int)(1+Math.random()*(2-1));
        ySpeed =(int)(1+Math.random()*(2-1));;
        centerX=randInt(0,windowWidth);
        centerY=randInt(0,windowHeight);
        angularSpeed=randDouble(0.01,0.5);
        orbitRadius=randInt(10,40);
        timeSinceTouchedMilli=System.currentTimeMillis();
        nextSpawnAllowedMilli=System.currentTimeMillis()+spawnTimer;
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
    public void linearMotion(){
        if(Math.random()>= .99||x<=0||x+(radius*2)> width){
            xDirection *= -1;
            if(x<0){
                x=0;
            }else if(x+(radius*2)>width){
                x=width-(radius*2);
            }
        }
        if(Math.random()>= .99||y<=0||y+(radius*2)> height){
            yDirection *= -1;
            if(y<0){
                y=0;
            }else if(y+(radius*2)>height){
                y=height-(radius*2);
            }
        }
        //if(y<= 0||y+radius*2> height){
            //yDirection *= -1;
       //}
        //if(x<= 0||x+radius*2> width) {
            //xDirection *= -1;
        //}
        x += xSpeed * xDirection;
        y+= ySpeed * yDirection;

    }

    public int getRadius(){
        return radius;
    }
    public int getCenterX(){
        return radius +x;
    }
    public int getCenterY(){
        return radius +y;
    }
    public void touched(double nowMilli){
        timeSinceTouchedMilli=nowMilli;
    }
    public boolean canSpawn(double nowMilli){
        return nowMilli>=nextSpawnAllowedMilli;
    }
    public void setSpawnCooldown(double nowMilli,double cooldownMilli){
        nextSpawnAllowedMilli=nowMilli+cooldownMilli;
    }
    public boolean shouldDie (double nowMilli, double idleDeathMilli){
        return nowMilli - timeSinceTouchedMilli > idleDeathMilli;
    }
}
