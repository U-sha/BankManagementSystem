import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;


public class signupthree extends JFrame implements ActionListener{
    JLabel head,accountType,cardno,PIN,ServiceRequird,cardText,pinText,cardlabel,pinlabel;
    JRadioButton SavingA,FixeDA,CurrentA,RecurringA;
    JCheckBox Atm,internetB,MobileBank,EmailM,chequeB,Estatement;
    ButtonGroup group;
    JButton submit,cancel;
    String formno;
    signupthree(String formno){
        this.formno=formno;
       setLayout(null);
        setSize(700,700);
        setLocation(350,10);
        setVisible(true);
        getContentPane().setBackground(Color.white);

        setTitle("Account Details Page 3");
       
        head = new JLabel("Account Details");
        head.setBounds(200,50,300,30);
        head.setFont(new Font("Raleway", Font.PLAIN, 30));
        add(head);
        
        accountType = new JLabel("Account Type:");
        accountType.setBounds(100,100,200,30);
        accountType.setFont(new Font("Raleway", Font.PLAIN, 18));
        add(accountType);

        SavingA=new JRadioButton("Saving Account");
        add(SavingA);
        SavingA.setBounds(100,140,200,25);
        SavingA.setFont(new Font("Raleway",Font.PLAIN,15));

        FixeDA=new JRadioButton("Fixed Deposit Account");
        add(FixeDA);
        FixeDA.setBounds(300,140,200,25);
        FixeDA.setFont(new Font("Raleway",Font.PLAIN,15));

        CurrentA=new JRadioButton("Current Account");
        add(CurrentA);
        CurrentA.setBounds(100,180,200,25);
        CurrentA.setFont(new Font("Raleway",Font.PLAIN,15));

        RecurringA=new JRadioButton("Recurring Account");
        add(RecurringA);
        RecurringA.setBounds(300,180,200,25);
        RecurringA.setFont(new Font("Raleway",Font.PLAIN,15));
        
        group = new ButtonGroup();
        group.add(SavingA);
        group.add(FixeDA);
        group.add(CurrentA);
        group.add(RecurringA);
        
        cardno = new JLabel("Card No: ");
        add(cardno);
        cardno.setBounds(100,250,200,30);
        cardno.setFont(new Font("Raleway", Font.PLAIN, 16));
        cardText= new JLabel("Your 16 Digit Card No.");
        add(cardText);
        cardText.setBounds(100,280,200,15);
        cardText.setFont(new Font("Raleway", Font.PLAIN, 8));
        cardlabel= new JLabel("XXXX-XXXX-XXXX-1234");
        add(cardlabel);
        cardlabel.setBounds(250,250,200,30);
        cardlabel.setFont(new Font("Raleway", Font.PLAIN, 16));


        PIN = new JLabel("PIN No:");
        add(PIN);
        PIN.setBounds(100,330,200,30);
        PIN.setFont(new Font("Raleway", Font.PLAIN, 16));
        pinText= new JLabel("Your 4 Digit Password");
        add(pinText);
        pinText.setBounds(100,360,200,20);
        pinText.setFont(new Font("Raleway", Font.PLAIN, 8));
        pinlabel= new JLabel("XXXX");;
        add(pinlabel);
        pinlabel.setBounds(250,330,200,30);
        pinlabel.setFont(new Font("Raleway", Font.PLAIN, 16));

        ServiceRequird= new JLabel("Service Requird:");
        add(ServiceRequird);
        ServiceRequird.setBounds(100,400,300,30);
        ServiceRequird.setFont(new Font("Raleway", Font.PLAIN, 18));
        Atm=new JCheckBox("ATM Card");
        add(Atm);
        Atm.setBounds(100,440,200,25);
        Atm.setFont(new Font("Raleway",Font.PLAIN,15));
        internetB=new JCheckBox("Internet Banking");
        add(internetB);
        internetB.setBounds(300,440,200,25);
        internetB.setFont(new Font("Raleway",Font.PLAIN,15));
        MobileBank=new JCheckBox("Mobile Banking");
        add(MobileBank);
        MobileBank.setBounds(100,480,200,25);
        MobileBank.setFont(new Font("Raleway",Font.PLAIN,15));
        EmailM=new JCheckBox("Email & SMS Alerts");;
        add(EmailM);
        EmailM.setBounds(300,480,200,25);
        EmailM.setFont(new Font("Raleway",Font.PLAIN,15));
        chequeB=new JCheckBox("Cheque Book");;
        add(chequeB);
        chequeB.setBounds(100,520,200,25);
        chequeB.setFont(new Font("Raleway",Font.PLAIN,15));
        Estatement=new JCheckBox("E-Statement");;
        add(Estatement);
        Estatement.setBounds(300,520,200,25);
        Estatement.setFont(new Font("Raleway",Font.PLAIN,15));

        submit=new JButton("Submit");
        add(submit);
        submit.setBounds(150,580,100,40);
        submit.setFont(new Font("raleway",Font.PLAIN,20));
        submit.addActionListener(this);
        
        cancel=new JButton("Cancel");
        add(cancel);
        cancel.setBounds(300,580,100,40);
        cancel.setFont(new Font("raleway",Font.PLAIN,20));
        cancel.addActionListener(this);
    }

        public void actionPerformed(ActionEvent Ae){
           if(Ae.getSource()==submit) 
           {
            String accountType= null;
            if(SavingA.isSelected()){
                accountType="Saving Account";
            }else if(FixeDA.isSelected()){
                accountType="Fixed Account";
            }
            else if(CurrentA.isSelected()){
                accountType="Current Account";
            }else if(RecurringA.isSelected()){
                accountType="recurring Account";
          }
          Random random=new Random();
          Long cardNumber=(Math.abs(random.nextLong()) % 90000000L)+1824126000000000L;
          String cardno = String.valueOf(cardNumber);
          String pinno = String.format("%04d", random.nextInt(10000));
         //String pinno=" "+Math.abs(random.nextLong()% 9000L)+1000L;
          String service="";
          if(Atm.isSelected()){
            service=service+" ATM Card ";
          }
          else if(internetB.isSelected()){
            service=service+" Internet Banking ";
          }
          else if(MobileBank.isSelected()){
            service=service+" Mobile Banking ";
          }
          else if(EmailM.isSelected()){
            service=service+" Email & SMS Alerts ";
          }
          else if(chequeB.isSelected()){
            service=service+" Cheque Book ";
          }
          else if(Estatement.isSelected()){
            service=service+" E-Statement ";
          }
          try{
            conn c=new conn();
            String query1="insert into signupthree values('"+formno+"','"+accountType+"','"+cardno+"','"+pinno+"','"+service+"')";
            String query2="insert into login values('"+formno+"','"+cardno+"','"+pinno+"')";
            c.s.executeUpdate(query1);
            c.s.executeUpdate(query2);
            JOptionPane.showMessageDialog(null ," Card number: " + cardno + " \n PIN:" + pinno);

            JOptionPane.showMessageDialog(null, "Details saved successfully!");
             
          }catch(Exception e){
            e.printStackTrace();
          }
        
       }else if(Ae.getSource()==cancel){
        setVisible(false);
        new Login();
       }

    }
    public static void main(String[]args){
        new signupthree("");
    }
    
}
