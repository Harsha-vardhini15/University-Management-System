
package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.util.*;
import com.toedter.calendar.JDateChooser;
import java.awt.event.*;
import java.sql.*;

public class AddStudent extends JFrame implements ActionListener{
    
    JTextField tfname,tffname,tffaddress,tffphone,tffemail,tffx,tffxii,tffaadhar;
    JLabel labelrollno;
    JDateChooser dcdob;
    JComboBox cbcourse,cbbranch;
    JButton submit,cancel;
    
    Random ran=new Random();
    long first4=Math.abs((ran.nextLong() % 9000L) +1000L);
    
    AddStudent(){
        getContentPane().setBackground(Color.white);
        setSize(900,700);
        setLocation(350,50);
        
        setLayout(null);
        //heading
        JLabel heading=new JLabel("New Student Details");
        heading.setBounds(310,30,500,50);
        heading.setFont(new Font("serif",Font.BOLD,30));
        add(heading);
        //name
        JLabel lblname=new JLabel("Name");
        lblname.setBounds(50,150,100,30);
        lblname.setFont(new Font("serif",Font.BOLD,20));
        add(lblname);
        
        tfname=new JTextField();
        tfname.setBounds(200,150,150,30);
        add(tfname);
        //fathers name
        JLabel lblfname=new JLabel("Father's Name");
        lblfname.setBounds(400,150,200,30);
        lblfname.setFont(new Font("serif",Font.BOLD,20));
        add(lblfname);
        
        tffname=new JTextField();
        tffname.setBounds(600,150,150,30);
        add(tffname);
        
        //rollno
        JLabel lblrollno=new JLabel("Roll Number");
        lblrollno.setBounds(50,200,200,30);
        lblrollno.setFont(new Font("serif",Font.BOLD,20));
        add(lblrollno);
        
        labelrollno=new JLabel("1533"+first4);
        labelrollno.setBounds(200,200,200,30);
        labelrollno.setFont(new Font("serif",Font.BOLD,20));
        add(labelrollno);
        //dob
        JLabel lbldob=new JLabel("Date of Birth");
        lbldob.setBounds(400,200,200,30);
        lbldob.setFont(new Font("serif",Font.BOLD,20));
        add(lbldob);
        
       dcdob=new JDateChooser();
       dcdob.setBounds(600,200,150,30);
       add(dcdob);
       //address
        JLabel lbladdress=new JLabel("Address");
        lbladdress.setBounds(50,250,200,30);
        lbladdress.setFont(new Font("serif",Font.BOLD,20));
        add(lbladdress);
        
        tffaddress=new JTextField();
        tffaddress.setBounds(200,250,150,30);
        add(tffaddress);
        
        //phoneno
        
        JLabel lblphone=new JLabel("phone");
        lblphone.setBounds(400,250,200,30);
        lblphone.setFont(new Font("serif",Font.BOLD,20));
        add(lblphone);
        
        tffphone=new JTextField();
        tffphone.setBounds(600,250,150,30);
        add(tffphone);
        //email
        
        JLabel lblemail=new JLabel("Email Id");
        lblemail.setBounds(50,300,200,30);
        lblemail.setFont(new Font("serif",Font.BOLD,20));
        add(lblemail);
        
        tffemail=new JTextField();
        tffemail.setBounds(200,300,150,30);
        add(tffemail);
        
        //tenth
        
        JLabel lblx=new JLabel("Class X (%)");
        lblx.setBounds(400,300,200,30);
        lblx.setFont(new Font("serif",Font.BOLD,20));
        add(lblx);
        
        tffx=new JTextField();
        tffx.setBounds(600,300,150,30);
        add(tffx);
        //twelth
        JLabel lblxii=new JLabel("Class XII (%)");
        lblxii.setBounds(50,350,200,30);
        lblxii.setFont(new Font("serif",Font.BOLD,20));
        add(lblxii);
        
        tffxii=new JTextField();
        tffxii.setBounds(200,350,150,30);
        add(tffxii);
        //aadhar no
        JLabel lblaadhar=new JLabel("Aadhar Number");
        lblaadhar.setBounds(400,350,200,30);
        lblaadhar.setFont(new Font("serif",Font.BOLD,20));
        add(lblaadhar);
        
        tffaadhar=new JTextField();
        tffaadhar.setBounds(600,350,150,30);
        add( tffaadhar);
        //course
        JLabel lblcourse=new JLabel("Course");
        lblcourse.setBounds(50,400,200,30);
        lblcourse.setFont(new Font("serif",Font.BOLD,20));
        add(lblcourse);
        
        String course[]={"B.Tech","LLB","BBA","BCA","Bsc","Msc","MBA","MCA","MCom","MA","BA"};
        cbcourse=new JComboBox(course);
        cbcourse.setBounds(200,400,150,30);
        cbcourse.setBackground(Color.WHITE);
        add(cbcourse);
        
        //
        JLabel lblbranch=new JLabel("Branch");
        lblbranch.setBounds(400,400,200,30);
        lblbranch.setFont(new Font("serif",Font.BOLD,20));
        add(lblbranch);
        
        String branch[]={"Computer Science","Electronics","Mechanical","Civil","IT","Arts","MBBS","Law"};
        cbbranch=new JComboBox(branch);
        cbbranch.setBounds(600,400,150,30);
        cbbranch.setBackground(Color.WHITE);
        add(cbbranch);
        
        submit = new JButton("Submit");
        submit.setBounds(200, 490, 150, 30);
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.white);
        submit.addActionListener(this);
        submit.setFont(new Font("Tahoma",Font.BOLD,16));
        add(submit);
        
        
        cancel = new JButton("Cancel");
        cancel.setBounds(400, 490, 150, 30);
        cancel.setBackground(Color.red);
        cancel.setForeground(Color.white);
        cancel.addActionListener(this);
        cancel.setFont(new Font("Tahoma",Font.BOLD,16));
        add(cancel);
        
        setVisible(true);
       // tfname,tffname,tfaddress,tfphone,tfemail,tfx,tfxii,tfaadhar
        
    }
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==submit){
            String name = tfname.getText();
            String fname = tffname.getText();
            String rollno = labelrollno.getText();
            String date =  ((JTextField) dcdob.getDateEditor().getUiComponent()).getText();
            String address = tffaddress.getText();
            String phone =  tffphone.getText();
            String mail =   tffemail.getText();
            String classx =  tffx.getText();
            String classxii = tffxii.getText();
            String aadhar = tffaadhar.getText();
            String course = (String)cbcourse.getSelectedItem();
            String branch = (String)cbbranch.getSelectedItem();
            
            try{
                String query ="insert into student values('"+name+"','"+fname+"','"+rollno+"','"+date+"','"+address+"','"+phone+"','"+mail+"','"+classx+"','"+classxii+"','"+aadhar+"','"+course+"','"+branch+"')";
                
                Conn c = new Conn();
                c.s.executeUpdate(query);
                
                JOptionPane.showMessageDialog(null,"Student Details inserted Successfully" );
                setVisible(false);
            }catch(Exception e){
                e.printStackTrace();
            }
            
            
            
            
        }else{
            dispose();
        }
    }
    
 
    
    
    public static void main(String args[]){
        new AddStudent();
        
    }
}
    
        
        
        
        
 

