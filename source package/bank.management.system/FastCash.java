import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.*;
import java.sql.ResultSet;
import javax.swing.*;
import java.util.*;

public class FastCash extends JFrame implements ActionListener{
    JButton RS100,RS500,RS1000,RS2000,RS5000,RS10000,back;
    JLabel image,text;
    String pinnum;
    FastCash(String pinnum){
        this.pinnum=pinnum;
        setSize(900,900);
        setLayout(null);
        setLocation(300,0);
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/ATM.jpg"));
        Image i2=i1.getImage().getScaledInstance(900,900,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
         image=new JLabel(i3);
         add(image);
         image.setBounds(0,0,900,900);
         
         text=new JLabel("Select Withdrawl Amount");
         image.add(text);
         text.setBounds(225,350,400,40);
         text.setFont(new Font("raleway",Font.PLAIN,18));
         text.setForeground(Color.white);

         RS100=new JButton("Rs 100");
         image.add(RS100);
         RS100.setBounds(170,445,150,40);

         RS500=new JButton("Rs 500");
         image.add(RS500);
         RS500.setBounds(350,445,150,39);

         RS1000=new JButton("Rs 1000");
         image.add(RS1000);
         RS1000.setBounds(170,485,150,40);

         RS2000=new JButton("Rs 2000");
         image.add(RS2000);
         RS2000.setBounds(350,485,150,39);

         RS5000=new JButton("Rs 5000");
         image.add(RS5000);
         RS5000.setBounds(170,525,150,40);

         RS10000=new JButton("Rs 10000");
         image.add(RS10000);
         RS10000.setBounds(350,524,150,39);

         back=new JButton("Back");
         image.add(back);
         back.setBounds(350,560,150,39);
         back.addActionListener(this);
         
        setVisible(true);
        }
        public void actionPerformed(ActionEvent Ae){
             if(Ae.getSource()==back){
                setVisible(false);
                new Transaction(pinnum).setVisible(true);
             }else {
                String Amount=((JButton)Ae.getSource()).getText().substring(3);
                 conn c= new conn();
                 try{
                     ResultSet rs=c.s.executeQuery("Select * from bank where pin='"+pinnum+"'");
                     int balance=0;
                     while (rs.next()) {
                        if(rs.getString("type").equals("Deposit")){

                            balance +=Integer.parseInt(rs.getString(Amount));
                        }else{
                            balance -=Integer.parseInt(rs.getString(Amount));
                        }
                     }
                     if (Ae.getSource()!=back && balance<Integer.parseInt(Amount)){
                         JOptionPane.showMessageDialog(null, "Insefficient balance");
                         return;
                     }
                     Date date=new Date();
                     String query="insert into bank values('"+pinnum+"','"+date+"','withdraw','"+Amount+"')";
                     c.s.executeUpdate(query);
                         JOptionPane.showMessageDialog(null,"Rs " + Amount +" Debited Successfully ");
                     setVisible(false);
                     new Transaction(pinnum).setVisible(true);

                 }catch(Exception e){
                    System.out.println(e);
                 }
             }
        }
public static void main(String[]args){
        new FastCash("");
    }
    
}
