//package bank.management.system;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Transaction extends JFrame implements ActionListener{
    JLabel scrText;
    JButton Deposit,CashWithdraw,FastCash,MiniStatement,PinChange,BalanceInquiry,Exit;
    String pinnum;
    Transaction(String pinnum){
      this.pinnum=pinnum;
       setLayout(null);
       setSize(900,900);
       setLocation(300,0);
       ImageIcon l1=new ImageIcon(ClassLoader.getSystemResource("icons/ATM.jpg"));
       Image l2=l1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
       ImageIcon l3=new ImageIcon(l2);
       JLabel image= new JLabel(l3);
       image.setBounds(0,0,900,900);
       add(image);
       
       scrText=new JLabel("Please select your Transaction");
       image.add(scrText);
        scrText.setBounds(190,390,300,25);
        scrText.setFont(new Font("raleway",Font.PLAIN,18));
        scrText.setForeground(Color.white);

        Deposit=new JButton("Deposit");
        Deposit.setBounds(170,445,150,40);
        image.add(Deposit);
        Deposit.addActionListener(this);

        CashWithdraw=new JButton(" Cash Withdraw");
        CashWithdraw.setBounds(350,445,150,39);
        image.add(CashWithdraw);
        CashWithdraw.addActionListener(this);

        FastCash=new JButton("Fast Cash");
        FastCash.setBounds(170,485,150,40);
        image.add(FastCash);
        FastCash.addActionListener(this);

        MiniStatement=new JButton("Mini Statement");
        MiniStatement.setBounds(350,485,150,39);
        image.add(MiniStatement);
        MiniStatement.addActionListener(this);

        PinChange=new JButton("Pin Change");
        PinChange.setBounds(170,525,150,40);
        image.add(PinChange);
        PinChange.addActionListener(this);

        BalanceInquiry=new JButton("Balance Inquiry");
        BalanceInquiry.setBounds(350,524,150,39);
        image.add(BalanceInquiry);
        BalanceInquiry.addActionListener(this);

        Exit=new JButton("Exit");
        Exit.setBounds(350,560,150,39);
        image.add(Exit);
        Exit.addActionListener(this);
       setUndecorated(true);
       setVisible(true);
    }
    
   public void actionPerformed(ActionEvent Ae){
      if(Ae.getSource()==Exit){
         System.exit(0);
      }else if (Ae.getSource()==Deposit){
         setVisible(false);
         new Deposit(pinnum).setVisible(true);
      }else if(Ae.getSource()==CashWithdraw){
          setVisible(false);
          new Withdraw(pinnum).setVisible(true);
      }else if(Ae.getSource()==FastCash){
          setVisible(false);
          new FastCash(pinnum).setVisible(true);
      }
      }
    public static void main(String[]args){
       new Transaction("");
    }
}
