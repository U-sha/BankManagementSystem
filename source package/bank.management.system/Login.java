// package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class Login extends JFrame implements ActionListener{
  JTextField t1;
  JPasswordField t2;
  JLabel l1,l2;
  JButton clear,signup,signin;
    Login(){//2..constructor
        setTitle("AUTOMATED TELLER MACHINE");
        setLayout(null);
          ImageIcon I1= new ImageIcon(ClassLoader.getSystemResource("icons/bank.jpg")); //I..image icon class
          Image I2 = I1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT); //I1..image class
          ImageIcon I3= new ImageIcon(I2);
           l1 = new JLabel(I3);   //II..JLabel class 
          l1.setBounds(70,10,100,100);
          add(l1);  //III..add image to frame
          getContentPane().setBackground(Color.white);
          setSize(800, 600);  //size of frame
          setVisible(true);  //frame visible;
          setLocation(350,200);   //location of frame cus by default origin is top left
           l2= new JLabel("WELCOME TO ATM");
          l2.setFont(new Font("osward",Font.BOLD,30));
          l2.setBounds(200,40,400,40);
          add(l2);
          JLabel cardno = new JLabel("Card no.");
          cardno.setFont(new Font("Serif", Font.PLAIN, 18));
          cardno.setBounds(200,200,300,30);
          add(cardno);
          t1=new JTextField();
          add(t1);
          t1.setFont(new Font("Arial",Font.BOLD,14));
          t1.setBounds(300,200 ,300,40);
          JLabel PIN= new JLabel("PIN no.");
          PIN.setFont(new Font("Serif", Font.PLAIN, 18));
          add(PIN);
          PIN.setBounds(200,300,300,30);
          
          t2=new JPasswordField();
           add(t2);
            t2.setFont(new Font("Arial",Font.BOLD,14));
           t2.setBounds(300,300 ,300,40);
           //new buttons
           signin=new  JButton("SIGN IN");
           add(signin);
           signin.setBounds(300,400,150,50);
           signin.setBackground(Color.BLACK);
           signin.setForeground(Color.black );
           signin.addActionListener(this);//event handling.....action listener
           clear=new  JButton("CLEAR");
           add(clear);
           clear.setBounds(450,400,150,50);
           clear.setForeground(Color.black);
           clear.setBackground(Color.white);
           clear.addActionListener(this);
           signup=new  JButton("SIGN Up");
           add(signup);
           signup.setBounds(300,475,300,50);
           signup.setBackground(Color.red);
           signup.addActionListener(this);
          //  signup.setForeground(Color.white);
           }
           public void actionPerformed(ActionEvent ae){
             if(ae.getSource()==clear){
              t1.setText( " ");
              t2.setText( "");
             }
             else if (ae.getSource()==signin){
              String cardnum=t1.getText();
              String pinnum=t2.getText();
              conn c=new conn();
              String query="Select * From Login where cardno = '"+cardnum+"' and pinno = '"+pinnum+"'";
              try{
                 ResultSet rs= c.s.executeQuery(query);
                 if(rs.next()){
                  setVisible(false);
                  new Transaction(pinnum).setVisible(true);
                 }else{
                  JOptionPane.showMessageDialog(null, "Please Enter Correct details.");
                 }
              }catch(Exception e){
                 System.out.println(e);
              }


             }
             else if(ae.getSource()==signup){
                 setVisible(false);
                 new signupOne().setVisible(true);
             }
           }
    public static void main(String[]args){
    //1...object of JFrame class to jese class ko run kare frame sammne aae
    new Login();
    }
}

