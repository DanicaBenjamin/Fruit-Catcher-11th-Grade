import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;
class FruitCatcher implements KeyListener 
{
    JFrame frame=new JFrame();
    JPanel panel=new JPanel();
    JLabel basket=new JLabel();
    JLabel fruit=new JLabel();
    JLabel score;
    JLabel gover=new JLabel();
    Random r=new Random();
    Timer t;
    Timer fall;
    int delay=100;
    boolean falling;
    int sc;
    public FruitCatcher()
    {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(200,200);
        score=new JLabel("Score is: 0");
        score.setForeground(Color.WHITE);
        score.setBounds(10, 10, 100, 20);
        frame.add(score);
        fruit.setBackground(Color.GREEN);
        fruit.setSize(new Dimension(20,20));
        fruit.setOpaque(true);
        panel.setBackground(Color.BLACK);
        panel.setBorder(BorderFactory.createEmptyBorder(200,600,200,200));
        frame.setTitle("Fruit Catcher Game");
        basket.setBackground(Color.RED);
        basket.setOpaque(true);      
        basket.setBounds(300,400,100,15);
        frame.add(basket);
        frame.add(fruit);  
        gover.setBounds(300,20,500,500);
        gover.setOpaque(true);
        gover.getPreferredSize();
        gover.setBackground(Color.BLACK);
        gover.setForeground(Color.WHITE);
        gover.setFont(new Font("SansSerif", Font.BOLD, 24));
        gover.setVisible(false);
        frame.add(gover);
        frame.add(panel,BorderLayout.CENTER);
        frame.addKeyListener(this);
        frame.pack();
        frame.setVisible(true);
        t=new Timer(delay,new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                if(!falling)
                fruit();
            }
        });
        t.setRepeats(true);
        t.start();
    }
    void fruit()
    {
        int temp=panel.getWidth();
        int x=r.nextInt(temp);
        fruit.setLocation(x,0);
        falling=true;
        fall=new Timer(75,new ActionListener()
        {
            int Pheight=panel.getHeight();
            int y=fruit.getY();
            int Fheight=fruit.getHeight();
            @Override
            public void actionPerformed(ActionEvent e)
            {
                if(y<Pheight-Fheight)
                {
                    fruit.setLocation(x,y+10);
                    y+=10;
                }
                else
                {
                    falling=false;
                    ((Timer)e.getSource()).stop();
                    check();
                }
            }
        });
        fall.start();
    }
    void check()
    {
        Rectangle fBound=fruit.getBounds();
        Rectangle bBound=basket.getBounds();
        int fruitY=fruit.getY();
        int height=panel.getHeight();
        if(fBound.intersects(bBound))
        {
            ++sc;
            score.setText("Score: "+sc);
        }
        else if(fruitY+10<=height)
        {
            t.stop();
            fall.stop();
            gover.setVisible(true);
            score.setVisible(false);
            fruit.setVisible(false);
            basket.setVisible(false);
            gover.setText("GAME OVER! Score: "+sc);
        }
    }
    @Override
    public void keyTyped(KeyEvent e)
    {
    }
    @Override 
    public void keyPressed(KeyEvent e)
    {
        int labelX=basket.getX();
        int Pwidth=panel.getWidth();
        int Lwidth=basket.getWidth();
        switch(e.getKeyCode())
        {
          case 37:
          if(labelX>0)
          basket.setLocation(basket.getX()-6,basket.getY());
          break;
          case 39:
          if(labelX+Lwidth+5<=Pwidth)
          basket.setLocation(basket.getX()+6,basket.getY());         
        }
    }
    @Override
    public void keyReleased(KeyEvent e)
    {        
    }    
    public static void main(String args[])
    {
        new FruitCatcher();
    }
}
