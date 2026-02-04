import javax.swing.*;
import java.awt.*;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class MainWindow extends JPanel{
    private final int WINDOW_WIDTH = 1920;
    private final int WINDOW_HEIGHT = 1080;
    private final int NUM_PARTICLES = 100;

    //Particle p;
    ArrayList<Particle> particles;
    public MainWindow(){
        setPreferredSize(new Dimension(WINDOW_WIDTH,WINDOW_HEIGHT));

        particles = new ArrayList<>();
        for(int i=0; i< NUM_PARTICLES;i++){
            int x= randInt(0, WINDOW_WIDTH);
            int y = randInt(0,WINDOW_HEIGHT);
            int radius = randInt(5, 15);
            int red = randInt(0, 255);
            int blue = randInt(0, 255);
            int green = randInt(0, 255);
            particles.add(new Particle(x,y,radius,new Color(red,green,blue),WINDOW_WIDTH,WINDOW_HEIGHT));


        }
        Timer timer = new Timer(16, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                update();
                repaint();
            }
        });
        timer.start();
    }
    public int randInt(int min, int max){
        return (int)( min + Math.random() * (max - min));
    }


    public void main(String[] args){
        JFrame frame = new JFrame("Title Here");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        MainWindow mainWindow = new MainWindow();
        frame.setContentPane(mainWindow);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }


    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        for (Particle pTemp: particles) {
            pTemp.draw(g2);
        }
    }
    public void update(){

        for(Particle pTemp: particles){
            pTemp.updateParticle();
        }
    }
}

