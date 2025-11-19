import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;

public class Withdraw extends JFrame implements ActionListener{
    JLabel image,Text;
    JTextField amt;
    JButton withdraw,back;
    String pinnum;
    Withdraw(String pinnum){
        this.pinnum=pinnum;
         setLocation(300,0);
         setSize(900,900);
         setLayout(null);
         
         ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/ATM.jpg"));
         Image i2=i1.getImage().getScaledInstance(900,900,Image.SCALE_DEFAULT);
         ImageIcon i3=new ImageIcon(i2);
         image=new JLabel(i3);
         image.setBounds(0,0,900,900);
         add(image);
         
         Text=new JLabel("Enter the Amount You Want To Withdraw");
         image.add(Text);
         Text.setBounds(170,320,400,40);
         Text.setFont(new Font("raleway",Font.PLAIN,16));
         Text.setForeground(Color.WHITE);

         amt=new JTextField();
         image.add(amt);
         amt.setBounds(170,370,340,37);
         amt.setFont(new Font("raleway",Font.PLAIN,16));
         
         withdraw=new JButton("Withdraw");
         image.add(withdraw);
         withdraw.setBounds(390,510,130,40);
         withdraw.setFont(new Font("raleway",Font.PLAIN,16));
         withdraw.addActionListener(this);

         back=new JButton("Back");
         image.add(back);
         back.setBounds(390,550,130,40);
         back.setFont(new Font("raleway",Font.PLAIN,16));
         back.addActionListener(this);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent Ae){
        if(Ae.getSource()==withdraw){
            String Amount=amt.getText();
            Date date = new Date();
            try{
                conn c=new conn();
                String query = "INSERT INTO bank(pin, date, type, Amount) VALUES ('" + pinnum + "', '" + date + "', 'withdraw', '" + Amount + "')";
                 c.s.executeUpdate(query);
                 JOptionPane.showMessageDialog(null,"Withdraw successfully");
                 setVisible(false);
                 new Transaction(pinnum).setVisible(true);

            }catch(Exception e){
                System.out.println(e);
            }
            
            
        }else if (Ae.getSource()==back){
           setVisible(false);
           new Transaction(pinnum).setVisible(true);
        }

    }
    public static void main(String[] args){
        new Withdraw("");
    }
}

