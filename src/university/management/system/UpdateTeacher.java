
package university.management.system;

import javax.swing.*;
import java.awt.*;

import java.awt.event.*;
import java.sql.*;

public class UpdateTeacher extends JFrame implements ActionListener{
    
    JTextField tfqualification,tffaddress,tffphone,tffemail,tfdepartment;
    JLabel labelEmpId;
    JButton submit,cancel;
    Choice cEmpId;
 
    
    UpdateTeacher(){
        getContentPane().setBackground(Color.white);
        setSize(900,650);
        setLocation(350,50);
        
        setLayout(null);
        //heading
        JLabel heading=new JLabel("Update Teacher Details");
        heading.setBounds(50,10,500,50);
        heading.setFont(new Font("Tahoma",Font.ITALIC,35));
        add(heading);
        
        JLabel lblrollnumber = new JLabel("Select Teacher Id ");
        lblrollnumber .setBounds(50, 100, 200, 20);
         heading.setFont(new Font("serif",Font.PLAIN,20));
        add(lblrollnumber );
        
       cEmpId= new Choice();
        cEmpId.setBounds(250, 100, 200, 20);
        add(cEmpId);
        
        
        
        try{
            Conn c = new Conn();
            ResultSet rs =c.s.executeQuery("select*from teacher");
            while(rs.next()){
                cEmpId.add(rs.getString("empId"));
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        //name
        JLabel lblname=new JLabel("Name");
        lblname.setBounds(50,150,100,30);
        lblname.setFont(new Font("serif",Font.BOLD,20));
        add(lblname);
        
        JLabel labelname=new JLabel();
        labelname.setBounds(200,150,150,30);
        labelname.setFont(new Font("Tahoma",Font.PLAIN,15));
        add(labelname);
        //fathers name
        JLabel lblfname=new JLabel("Father's Name");
        lblfname.setBounds(400,150,200,30);
        lblfname.setFont(new Font("serif",Font.BOLD,20));
        add(lblfname);
        
        JLabel labelfname=new JLabel();
        labelfname.setBounds(600,150,150,30);
         labelfname.setFont(new Font("Tahoma",Font.PLAIN,15));
        add(labelfname);
        
        //rollno
        JLabel lblrollno=new JLabel("Employee Id");
        lblrollno.setBounds(50,200,200,30);
        lblrollno.setFont(new Font("serif",Font.BOLD,20));
        add(lblrollno);
        
        labelEmpId=new JLabel();
        labelEmpId.setBounds(200,200,200,30);
        labelEmpId.setFont(new Font("Tahomo",Font.PLAIN,15));
        add(labelEmpId);
        //dob
        JLabel lbldob=new JLabel("Date of Birth");
        lbldob.setBounds(400,200,200,30);
        lbldob.setFont(new Font("serif",Font.BOLD,20));
        add(lbldob);
        
       JLabel labeldob=new JLabel();
       labeldob.setBounds(600,200,150,30);
       labeldob.setFont(new Font("Tahomo",Font.PLAIN,15));
       add(labeldob);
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
        
        JLabel labelx=new JLabel();
        labelx.setBounds(600,300,150,30);
         labelx.setFont(new Font("Tahoma",Font.PLAIN,15));
        add(labelx);
        //twelth
        JLabel lblxii=new JLabel("Class XII (%)");
        lblxii.setBounds(50,350,200,30);
        lblxii.setFont(new Font("serif",Font.BOLD,20));
        add(lblxii);
        
        JLabel labelxii=new JLabel();
        labelxii.setBounds(200,350,150,30);
         labelxii.setFont(new Font("Tahoma",Font.PLAIN,15));
        add(labelxii);
        //aadhar no
        JLabel lblaadhar=new JLabel("Aadhar Number");
        lblaadhar.setBounds(400,350,200,30);
        lblaadhar.setFont(new Font("serif",Font.BOLD,20));
        add(lblaadhar);
        
        JLabel labelaadhar=new JLabel();
        labelaadhar.setBounds(600,350,150,30);
        labelaadhar.setFont(new Font("Tahoma",Font.PLAIN,18));
        add( labelaadhar);
        //course
        JLabel lblcourse=new JLabel("Education");
        lblcourse.setBounds(50,400,200,30);
        lblcourse.setFont(new Font("serif",Font.BOLD,20));
        add(lblcourse);
        
        
        tfqualification=new JTextField();
       tfqualification.setBounds(200,400,150,30);
        add(tfqualification);
        
        //
        JLabel lblbranch=new JLabel("Department");
        lblbranch.setBounds(400,400,200,30);
        lblbranch.setFont(new Font("serif",Font.BOLD,20));
        add(lblbranch);
        
        
        tfdepartment=new JTextField();
       tfdepartment.setBounds(600,400,150,30);
        add(tfdepartment);
        
        try{
            Conn c=new Conn();
               String query="select*from teacher where empId='"+cEmpId.getSelectedItem()+"'";
                    ResultSet rs=c.s.executeQuery(query);
                    while(rs.next()){
                        labelname.setText(rs.getString("name"));
                        labelfname.setText(rs.getString("fname"));
                        labeldob.setText(rs.getString("dob"));
                        tffaddress.setText(rs.getString("address"));
                        tffphone.setText(rs.getString("phone"));
                        tffemail.setText(rs.getString("email"));
                        labelx.setText(rs.getString("class_x"));
                        labelxii.setText(rs.getString("class_xii"));
                        labelaadhar.setText(rs.getString("aadhar"));
                        labelEmpId.setText(rs.getString("empId"));
                       tfqualification.setText(rs.getString("qualification"));
                        tfdepartment.setText(rs.getString("department"));
                
                
                
                
            }
            
        }catch(Exception e){
            e.printStackTrace();
        }
        
        cEmpId.addItemListener(new ItemListener(){
            public void itemStateChanged(ItemEvent ie){
                 try{
                    Conn c=new Conn();
                    String query="select*from teacher where empId='"+cEmpId.getSelectedItem()+"'";
                    ResultSet rs=c.s.executeQuery(query);
                    while(rs.next()){
                        labelname.setText(rs.getString("name"));
                        labelfname.setText(rs.getString("fname"));
                        labeldob.setText(rs.getString("dob"));
                        tffaddress.setText(rs.getString("address"));
                        tffphone.setText(rs.getString("phone"));
                        tffemail.setText(rs.getString("email"));
                        labelx.setText(rs.getString("class_x"));
                        labelxii.setText(rs.getString("class_xii"));
                        labelaadhar.setText(rs.getString("aadhar"));
                        labelEmpId.setText(rs.getString("empId"));
                        tfqualification.setText(rs.getString("qualification"));
                        tfdepartment.setText(rs.getString("department"));
                     }
            
        }catch(Exception e){
            e.printStackTrace();
        }
            }
        });
                
                
        submit = new JButton("Update");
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
            //String name = tfname.getText();
            //String fname = tffname.getText();
            String empId = labelEmpId.getText();
           // String date =  ((JTextField) dcdob.getDateEditor().getUiComponent()).getText();
            String address = tffaddress.getText();
            String phone =  tffphone.getText();
            String mail =   tffemail.getText();
            //String classx =  tffx.getText();
            //String classxii = tffxii.getText();
           // String aadhar = tffaadhar.getText();
            String qualification = tfqualification.getText();
            String department =  tfdepartment.getText();
            
            try{
                String query ="update teacher set address='"+address+"',phone='"+phone+"',email='"+mail+"',qualification='"+qualification+"',department='"+department+"'where empId='"+empId+"'";
                
                Conn c = new Conn();
                c.s.executeUpdate(query);
                
                JOptionPane.showMessageDialog(null,"Student Details Updated Successfully" );
                setVisible(false);
            }catch(Exception e){
                e.printStackTrace();
            }
            
            
            
            
        }else{
            dispose();
        }
    }
    
 
    
    
    public static void main(String args[]){
        new UpdateTeacher();
        
    }
}
    
        
        
        
        
 



