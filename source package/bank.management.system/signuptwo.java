import java.awt.*;
import java.awt.event.*;


import javax.swing.*;

public class signuptwo extends JFrame implements ActionListener{
    JLabel additionalDetails,religion,Category,income,educationQualification,occupation,aadhar,pancard,seniorCitizen,ExistingAccount;
    JTextField adhr,pan,sen,exist;
    JComboBox rel,cat,inc,edu,occ;
    JRadioButton SeniorCit,NsenCit,Exist,NotExist;
    JButton next;
    String formno;
    signuptwo(String formno){
      this.formno=formno;
       setLayout(null);
       setLocation(400,10);
       setVisible(true);
       setSize(700,700);
       getContentPane().setBackground(Color.white);


       setTitle("New Account Application Form - Page 2");
       additionalDetails= new JLabel("Additional Details");
       add(additionalDetails);
       additionalDetails.setBounds(200,50,400,40);
       additionalDetails.setFont(new Font("raleway",Font.PLAIN,28));
       additionalDetails.setForeground(Color.black);
    
      religion=new JLabel("Religion:"); 
      add(religion);
      religion.setBounds(100,120,200,30);
      religion.setFont(new Font("raleway",Font.PLAIN,16));
      String relVal[]={"Hindu", "Muslim", "Christian", "Sikh", "Buddhist", "Jain", "Other"};
      rel=new JComboBox(relVal);
      add(rel);
      rel.setBounds(300,120,300,30);
      rel.setBackground(Color.white);
      


      Category=new JLabel("Category:"); 
      add(Category);
      Category.setBounds(100,160,200,30);
      Category.setFont(new Font("raleway",Font.PLAIN,16));
      String catVal[]={"General", "OBC", "SC", "ST", "Other"};
      cat=new JComboBox(catVal);
      add(cat);
      cat.setBounds(300,160,300,30);
      cat.setBackground(Color.white);

     
      
      income=new JLabel("Income:"); 
      add(income);
      income.setBounds(100,200,200,30);
      income.setFont(new Font("raleway",Font.PLAIN,16));
      String incVal[]={"null", "<1,50,000", "<2,50,000", "<5,00,000", "Upto 10,00,000"};
      inc=new JComboBox(incVal);
      add(inc);
      inc.setBounds(300,200,300,30);
      inc.setBackground(Color.white);
      



      educationQualification=new JLabel("<html>Education<br>Qualification:</html>"); 
      add(educationQualification);
      educationQualification.setBounds(100,240,200,40);
      educationQualification.setFont(new Font("raleway",Font.PLAIN,16));
      String eduVal[]={"Non-Graduate", "Graduate", "Post-Graduate", "Doctorate", "Other"};
      edu=new JComboBox(eduVal);
      add(edu);
      edu.setBounds(300,240,300,30);
      edu.setBackground(Color.white);
      

      occupation=new JLabel("Occupation:"); 
      add(occupation);
      occupation.setBounds(100,280,200,30);
      occupation.setFont(new Font("raleway",Font.PLAIN,16));
      String occVal[]={"Salaried", "Self-Employed", "Business", "Student", "Retired", "Other"};
      occ=new JComboBox(occVal);
      add(occ);
      occ.setBounds(300,280,300,30);
      occ.setBackground(Color.white);
      

      aadhar=new JLabel("Aadhar no:"); 
      add(aadhar);
      aadhar.setBounds(100,320,200,30);
      aadhar.setFont(new Font("raleway",Font.PLAIN,16));
      adhr=new JTextField();
      add(adhr);
      adhr.setBounds(300,320,300,30);
      //adhr.setFont(new Font("raleway",Font.PLAIN,16));


      pancard=new JLabel("PAN Card:"); 
      add(pancard);
      pancard.setBounds(100,360,200,30);
      pancard.setFont(new Font("raleway",Font.PLAIN,16));
      pan=new JTextField();
      add(pan);
      pan.setBounds(300,360,300,30);
      //pan.setFont(new Font("raleway",Font.PLAIN,16));



      seniorCitizen=new JLabel("Senior Citizen:"); 
      add(seniorCitizen);
      seniorCitizen.setBounds(100,400,200,30);
      seniorCitizen.setFont(new Font("raleway",Font.PLAIN,16));
      SeniorCit=new JRadioButton("Yes");
      add(SeniorCit);
      SeniorCit.setBounds(300,400,100,30);

      NsenCit=new JRadioButton("No");
      add(NsenCit);
      NsenCit.setBounds(400,400,100,30);
      ButtonGroup seButtonGroup=new ButtonGroup();
      seButtonGroup.add(SeniorCit);
      seButtonGroup.add(NsenCit);
      // sen.setFont(new Font("raleway",Font.PLAIN,16));



      ExistingAccount=new JLabel("Existing Account:"); 
      add(ExistingAccount);
      ExistingAccount.setBounds(100,440,200,30);
      ExistingAccount.setFont(new Font("raleway",Font.PLAIN,16));
      Exist=new JRadioButton("Yes");
      add(Exist);
      Exist.setBounds(300,440,100,30);
      NotExist=new JRadioButton("No");
      add(NotExist);
      NotExist.setBounds(400,440,100,30);
      ButtonGroup exButtonGroup=new ButtonGroup();
      exButtonGroup.add(Exist);
      exButtonGroup.add(NotExist);

      next=new JButton("Next");
      add(next);
      next.setBounds(400,520,100,40);
      next.setFont(new Font("Raleway",Font.BOLD,16));
      next.addActionListener(this);
    }
    public void actionPerformed(ActionEvent Ae){
      String sreligion=(String)rel.getSelectedItem();
      String scategory=(String)cat.getSelectedItem();
      String sincome=(String)inc.getSelectedItem();
      String seducation=(String)edu.getSelectedItem();
      String soccupation=(String)occ.getSelectedItem();
      String saadhar=adhr.getText();
      String spancard=pan.getText();
      String sseniorCitizen=null;
      if(SeniorCit.isSelected()){
            sseniorCitizen="Yes";
      }else if(NsenCit.isSelected()){
            sseniorCitizen="No";
      }
      String sexistingAccount=null;
      if(Exist.isSelected()){
            sexistingAccount="Yes";
      }else if(NotExist.isSelected()){
            sexistingAccount="No";
      }
      try{
         conn c = new conn();
            String query="insert into signuptwo values('"+formno+"','"+sreligion+"','"+scategory+"','"+sincome+"','"+seducation+"','"+soccupation+"','"+saadhar+"','"+spancard+"','"+sseniorCitizen+"','"+sexistingAccount+"')";
            c.s.executeUpdate(query);
            
            //JOptionPane.showMessageDialog(null, "Details saved successfully!");
            setVisible(false);
            new signupthree(formno).setVisible(true);
      
      }catch(Exception e){
        e.printStackTrace();

      }

    }
    public static void main(String[]args){
       new signuptwo(""); 
       
    }
    
}
