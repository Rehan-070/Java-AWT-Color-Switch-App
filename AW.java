import java.awt.*;
import java.awt.event.*;
class AW extends Frame implements ActionListener{
    Label l=new Label("RS2",Label.LEFT);
    Panel p=new Panel();
    FlowLayout f=new FlowLayout(FlowLayout.LEFT);
    Button b1=new Button("RED");
    Button b2=new Button("YELLOW");
    Button b3=new Button("BLUE");

    AW(){
        setSize(600,400);
        setVisible(true);

        add(p,"North");
        p.add(l);
        p.setBackground(Color.CYAN);
        l.setBackground(Color.CYAN);
        p.setLayout(f);

        p.add(b1);
        b1.addActionListener(this);
        p.add(b2);
        b2.addActionListener(this);
        p.add(b3);
        b3.addActionListener(this);

    }
    public void actionPerformed(ActionEvent e){
        b1.setBackground(Color.RED);
        b2.setBackground(Color.YELLOW);
        b3.setBackground(Color.BLUE);
        String str=e.getActionCommand();
        if(str=="RED"){
            setBackground(Color.RED);
        }
        else if(str=="YELLOW"){
            setBackground(Color.YELLOW);
        }
        else{
            setBackground(Color.BLUE);
        }
    }
    public static void main(String args []){
        new AW();
    }
}