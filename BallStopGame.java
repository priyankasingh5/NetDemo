
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class BallStopGame extends JPanel implements ActionListener {

    int y3, x4, y4, z1, z2, r1, r2, r3;//Ball positions//r=rgb components
    int x1 = 700, x2 = 800, y1 = 500, y2 = 400, x3, w;//control thread activity
    Color c1, c2;
    JPanel p1, p2;// p1=stat,stop button hold,p2 hold colors buttons
    JButton b1, b2, b3, b4, b5, b6, b7, b8, b9, b10;

    public void init() {
        c1 = new Color(r1, r2, r3);
        setLayout(null);

        p1 = new JPanel();
        p2 = new JPanel();
        b1 = new JButton("START");
        b2 = new JButton("STOP");
        b3 = new JButton("RED");
        b4 = new JButton("GREEN");
        b5 = new JButton("BLUE");
        b6 = new JButton("PINK");
        b7 = new JButton("ORANGE");
        b8 = new JButton("YELLOW");
        b9 = new JButton("MAGENTA");
        b10 = new JButton("BLACK");

        p1.setBounds(570, 600, 440, 60);
        p2.setBounds(440, 660, 670, 80);

        p1.add(b1);
        p1.add(b2);
        p2.add(b3);
        p2.add(b4);
        p2.add(b5);
        p2.add(b6);
        p2.add(b7);
        p2.add(b8);
        p2.add(b9);
        p2.add(b10);

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);
        b6.addActionListener(this);
        b7.addActionListener(this);
        b8.addActionListener(this);
        b9.addActionListener(this);
        b10.addActionListener(this);

        add(p1);//game ke main panel me p1,p2 register
        add(p2);

        setVisible(true);
    }

    // protected=Access all classes with in the same package
    //super = parent class ki current value ko access karla hai
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(c1);
        g.fillOval(x1, y1, 50, 50);//fillOval=declare size of balls
        g.fillOval(x2, y2, 50, 50);

        g.setFont(new Font("Arial", Font.BOLD, 25));
        g.drawString("Created By : Priyanka & Vaishnavi", 550, 30);

        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.drawString("Under the Guidance : Manish Bhatia Sir", 500, 60);

        z1 = c1.getRGB();
        if (z1 == z2) {
            g.setFont(new Font("Arial", Font.BOLD, 50));
            g.drawString("WIN", 700, 120);//agar ball ka color (c1) matches the chosen color (c2), display “WIN”.
        }
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b3) {
            c2 = Color.RED;
            z2 = c2.getRGB();
        }
        if (e.getSource() == b4) {
            c2 = Color.GREEN;
            z2 = c2.getRGB();
        }
        if (e.getSource() == b5) {
            c2 = Color.BLUE;
            z2 = c2.getRGB();
        }
        if (e.getSource() == b6) {
            c2 = Color.PINK;
            z2 = c2.getRGB();
        }
        if (e.getSource() == b7) {
            c2 = Color.orange;
            z2 = c2.getRGB();
        }
        if (e.getSource() == b8) {
            c2 = Color.yellow;
            z2 = c2.getRGB();
        }
        if (e.getSource() == b9) {
            c2 = Color.magenta;
            z2 = c2.getRGB();
        }
        if (e.getSource() == b10) {
            c2 = Color.BLACK;
            z2 = c2.getRGB();
        }
        if (e.getSource() == b1) {
            w = 1;//start

            new Thread1(this);
            new Thread2(this);
            new Thread3(this);
            new Thread4(this);
            new Thread5(this);
            new Thread6(this);
            new Thread7(this);
            new Thread8(this);
            new Thread9(this);

        }
        if (e.getSource() == b2) {
            w = 0;//stop, threads is not working (stop threads)
        }
    }

    public static void main(String[] args) {
        JFrame jf = new JFrame();
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jf.setBounds(0, 0, 1600, 1600);
        BallStopGame ps = new BallStopGame();
        ps.init();
        jf.getContentPane().add(ps);//special area of the frame ,called the content pane.
        jf.setVisible(true);
    }
}

class Thread1 extends Thread {

    BallStopGame ball;//Instance variable

    Thread1(BallStopGame ball) {//Constructor
        this.ball = ball;
        start();
    }

    public void run() {
        System.out.println("THREAD1");
        while (ball.w == 1) {
            if (ball.x1 >= 1100) {
                ball.x1 = 500;
            }
            if (ball.x2 >= 1100) {
                ball.x2 = 600;
            }
            if (ball.y1 >= 500) {
                ball.y1 = 150;
            }
            if (ball.y2 >= 500) {
                ball.y2 = 300;
            } else {
                ball.x1 = ball.x1 + 10;
                ball.x2 = ball.x2 + 4;
                ball.y1 = ball.y1 + 4;
                ball.y2 = ball.y2 + 3;
            }

            ball.repaint();
        }
        try {
            Thread.sleep(5000);
        } catch (Exception e1) {
            e1.printStackTrace();
        }
    }
}

class Thread2 extends Thread {

    BallStopGame ball;

    Thread2(BallStopGame ball) {
        this.ball = ball;
        start();
    }

    public void run() {
        System.out.println("THREAD2");
        while (ball.w == 1) {
            ball.c1 = Color.red;
            ball.repaint();
        }
        try {
            Thread.sleep(5000);
        } catch (Exception e1) {
            e1.printStackTrace();
        }
    }
}

class Thread3 extends Thread {

    BallStopGame ball;

    Thread3(BallStopGame ball) {
        this.ball = ball;
        start();
    }

    public void run() {
        System.out.println("THREAD3");
        while (ball.w == 1) {//started but not stopped.
            ball.c1 = Color.GREEN;//set ball color
            ball.repaint();//requests the panel to repaint, which calls paintComponent() to update the screen.
        }

        try {
            Thread.sleep(5000);
        } catch (Exception e1) {
            e1.printStackTrace();
        }
    }
}

class Thread4 extends Thread {

    BallStopGame ball;

    Thread4(BallStopGame ball) {
        this.ball = ball;
        start();
    }

    public void run() {
        System.out.println("THREAD4");
        while (ball.w == 1) {
            ball.c1 = Color.BLUE;
            ball.repaint();
        }

        try {
            Thread.sleep(5000);
        } catch (Exception e1) {
            e1.printStackTrace();
        }
    }
}

class Thread5 extends Thread {

    BallStopGame ball;

    Thread5(BallStopGame ball) {
        this.ball = ball;
        start();
    }

    public void run() {
        System.out.println("THREAD5");
        while (ball.w == 1) {
            ball.c1 = Color.PINK;
            ball.repaint();
        }

        try {
            Thread.sleep(5000);
        } catch (Exception e1) {
            e1.printStackTrace();
        }
    }
}

class Thread6 extends Thread {

    BallStopGame ball;

    Thread6(BallStopGame ball) {
        this.ball = ball;
        start();
    }

    public void run() {
        System.out.println("THREAD6");
        while (ball.w == 1) {
            ball.c1 = Color.orange;
            ball.repaint();
        }

        try {
            Thread.sleep(5000);
        } catch (Exception e1) {
            e1.printStackTrace();
        }
    }
}

class Thread7 extends Thread {

    BallStopGame ball;

    Thread7(BallStopGame ball) {
        this.ball = ball;
        start();
    }

    public void run() {
        System.out.println("THREAD7");
        while (ball.w == 1) {
            ball.c1 = Color.YELLOW;
            ball.repaint();
        }

        try {
            Thread.sleep(5000);
        } catch (Exception e1) {
            e1.printStackTrace();
        }
    }
}

class Thread8 extends Thread {

    BallStopGame ball;

    Thread8(BallStopGame ball) {
        this.ball = ball;
        start();
    }

    public void run() {
        System.out.println("THREAD8");
        while (ball.w == 1) {
            ball.c1 = Color.MAGENTA;
            ball.repaint();
        }

        try {
            Thread.sleep(5000);
        } catch (Exception e1) {
            e1.printStackTrace();
        }
    }
}

class Thread9 extends Thread {

    BallStopGame ball;

    Thread9(BallStopGame ball) {
        this.ball = ball;
        start();
    }

    public void run() {
        System.out.println("THREAD9");
        while (ball.w == 1) {
            ball.c1 = Color.BLACK;
            ball.repaint();
        }

        try {
            Thread.sleep(5000);
        } catch (Exception e1) {
            e1.printStackTrace();
        }
    }
}
