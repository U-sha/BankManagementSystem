//package bank.management.system;

//import bank.management.system.*;


import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;


public class signupOne extends JFrame implements ActionListener{
    long random;
    JLabel formno,personalDetails,Name,FName,DOB,gender,email,marital,address,city,state,pincode;
    JTextField n1,f1,g1,e1,m1,a1,c1,s1,p1;
    JRadioButton male,female,other,married,unmarried,Other;
    JButton next;
    //JDateChooser d1;
    signupOne()//constructor
    {
        setLayout(null);
        setSize(700,700);
        setLocation(350,10);
        setVisible(true);
        getContentPane().setBackground(Color.white);
         
        Random ran=new Random();
       random= Math.abs(ran.nextLong()%9000L)+1000L;
       formno=new JLabel("Application Form No." + random);
       add(formno);
       formno.setFont(new Font("Arial",Font.BOLD,32));
       formno.setBounds(160,30,600,40);

       personalDetails=new JLabel("page 1:personal details  ");
       add(personalDetails);
       personalDetails.setFont(new Font("Arial",Font.BOLD,22));
       personalDetails.setBounds(280,80,500,30);

       Name=new JLabel("Name :");
       add(Name);
       Name.setFont(new Font("Arial narrow",Font.BOLD,18));
       Name.setBounds(150,130,300,30);
       n1=new JTextField();
       add(n1);
       n1.setFont(new Font("Raleway",Font.BOLD,14));
       n1.setBounds(250,130,300,30);

       FName=new JLabel("Father Name :");
       add(FName);
       FName.setFont(new Font("Arial narrow",Font.BOLD,18));
       FName.setBounds(150,170,300,30);
       f1=new JTextField();
       add(f1);
       f1.setFont(new Font("Raleway",Font.BOLD,14));
       f1.setBounds(250,170,300,30);

       DOB=new JLabel("Date Of Birth:");
       add(DOB);
       DOB.setFont(new Font("Arial narrow",Font.BOLD,18));
       DOB.setBounds(150,210,300,30);
    //    d1=new JDateChooser();
    //    d1.setBounds(250,210,300,30);
    //    add(d1);
      
       gender=new JLabel("Gender :");
       add(gender);
       gender.setFont(new Font("Arial narrow",Font.BOLD,18));
       gender.setBounds(150,250,300,30);
       male= new JRadioButton("male");
       add(male);
       male.setBounds(250,250,70,30);
       male.setFont(new Font("Arial narrow",Font.BOLD,18));
       female=new JRadioButton("female");
       add(female);
       female.setBounds(320,250,90,30);
       female.setFont(new Font("Arial narrow",Font.BOLD,18));
       other=new JRadioButton("other");
       add(other);
       other.setBounds(400,250,70,30);
       other.setFont(new Font("Arial narrow",Font.BOLD,18));
       ButtonGroup gendeGroup=new ButtonGroup(); //grouping the radio buttons so that only one can be selected at a time
       gendeGroup.add(male);  
       gendeGroup.add(female);
       gendeGroup.add(other);
       
       email=new JLabel("Email :");
       add(email);
       email.setFont(new Font("Arial narrow",Font.BOLD,18));
       email.setBounds(150,290,300,30);
       e1=new JTextField();
       add(e1);
       e1.setFont(new Font("Raleway",Font.BOLD,14));
       e1.setBounds(250,290,300,30);

       marital=new JLabel("Marital :");
       add(marital);
       marital.setFont(new Font("Arial narrow",Font.BOLD,18));
       marital.setBounds(150,330,300,30);
       married= new JRadioButton("married");
       add(married);
       married.setBounds(250,330,100,30);
       married.setFont(new Font("Arial narrow",Font.BOLD,18));
       unmarried= new JRadioButton("unmarried");
       add(unmarried);
       unmarried.setBounds(350,330,150,30);
       unmarried.setFont(new Font("Arial narrow",Font.BOLD,18));
       Other= new JRadioButton("Other");
       add(Other);
       Other.setBounds(500,330,100,30);
       Other.setFont(new Font("Arial narrow",Font.BOLD,18));

       ButtonGroup maritalGroup=new ButtonGroup();
       maritalGroup.add(married);
       maritalGroup.add(unmarried);
       maritalGroup.add(Other);

       address=new JLabel("Address :");
       add(address);
       address.setFont(new Font("Arial narrow",Font.BOLD,18));
       address.setBounds(150,370,300,30);
       a1=new JTextField();
       add(a1);
       a1.setFont(new Font("Raleway",Font.BOLD,14));
       a1.setBounds(250,370,300,30);

       city=new JLabel("City :");
       add(city);
       city.setFont(new Font("Arial narrow",Font.BOLD,18));
       city.setBounds(150,410,300,30);
       c1=new JTextField();
       add(c1);
       c1.setFont(new Font("Raleway",Font.BOLD,14));
       c1.setBounds(250,410,300,30);

       state=new JLabel("State :");
       add(state);
       state.setFont(new Font("Arial narrow",Font.BOLD,18));
       state.setBounds(150,450,300,30);
       s1=new JTextField();
       add(s1);
       s1.setFont(new Font("Raleway",Font.BOLD,14));
       s1.setBounds(250,450,300,30);

       pincode=new JLabel("PIN no:");
       add(pincode);
       pincode.setFont(new Font("Arial narrow",Font.BOLD,18));
       pincode.setBounds(150,490,300,30);
       p1=new JTextField();
       add(p1);
       p1.setFont(new Font("Raleway",Font.BOLD,14));
       p1.setBounds(250,490,300,30);

       next=new JButton("Next");
       add(next);
       next.setBounds(400,600,100,40);
       next.setFont(new Font("Raleway",Font.BOLD,14));
       next.addActionListener(this);
       
    
       
    }
    public void actionPerformed(ActionEvent Ae){
        String formno=""+random;  //converting long to string
        String name=n1.getText();
        String fname=f1.getText();
        String gender=null;
        if(male.isSelected()){
            gender="male";
        }else if(female.isSelected()){
            gender="female";
        }else if(other.isSelected()){
            gender="other";
        }
        String email=e1.getText();
        String marital=null;
        if(married.isSelected()){
            marital="married";
        }else if(unmarried.isSelected()){
            marital="unmarried";
        }else if(Other.isSelected()){
            marital="other";
        }
        String address=a1.getText();
        String city=c1.getText();
        String state=s1.getText();
        String pincode=p1.getText();
       
        try{
            if(name.equals("")){
                JOptionPane.showMessageDialog(null, "Name is required");
            }else{
            conn c = new conn();
            String query="insert into signupone values('"+formno+"','"+name+"','"+fname+"','"+gender+"','"+email+"','"+marital+"','"+address+"','"+city+"','"+state+"','"+pincode+"')";
            c.s.executeUpdate(query);
            setVisible(false);
            new signuptwo(formno).setVisible(true);
            }

        }catch(Exception e){ 
            e.printStackTrace();
       }
     }
     public static void main(String[]args){
        new signupOne();
    }
}
