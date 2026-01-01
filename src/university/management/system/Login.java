package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener {
    
    JButton login,cancel;
    JTextField tfusername,tfpassword;
    Login(){
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel lblusername=new JLabel("Username");
        lblusername.setFont(new Font("Tahoma",Font.BOLD,12));
        lblusername.setBounds(40,20,100,20);
        add(lblusername);
          
        tfusername=new JTextField();
        tfusername.setBounds(150,20,150,20);
        add(tfusername);
          
        JLabel lblpassword=new JLabel("password");
        lblpassword.setFont(new Font("Tahoma",Font.BOLD,12));
        lblpassword.setBounds(40,70,100,20);
        add(lblpassword);
          
        tfpassword=new JPasswordField();
        tfpassword.setBounds(150,70,150,20);
        add(tfpassword);
        
        login=new JButton("Login");
        login.setBounds(40,140,120,30);
        login.setBackground(Color.BLACK);
        login.setForeground(Color.WHITE);
        login.addActionListener(this);
        login.setFont(new Font("Tahoma",Font.BOLD,14));
        add(login);
        
         cancel=new JButton("cancel");
        cancel.setBounds(180,140,120,30);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        cancel.setFont(new Font("Tahoma",Font.BOLD,14));
        add(cancel);
        
        ImageIcon landing = new ImageIcon(ClassLoader.getSystemResource("icon/person.jpg"));
        Image l1 =landing.getImage().getScaledInstance(200, 200, Image.SCALE_DEFAULT);
        ImageIcon l2= new ImageIcon(l1);
        JLabel image = new JLabel(l2);
        image.setBounds(350,0,200,200);    
        add(image);
        
        setSize(600,300);
        setLocation(500,250);
        setVisible(true);
        
    }
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==login){
            String username=tfusername.getText();
            String password=tfpassword.getText();
            
            String query="select * from login where username='"+username+"' and password='"+password+"'";
            
            try{
                Conn c=new Conn();
                ResultSet rs=c.s.executeQuery(query);
                
                if(rs.next()){
                    setVisible(false);
                    new Project();
                }else{
                    JOptionPane.showMessageDialog(null,"Invalid username or password");
                    setVisible(false);
                }
                c.s.close();
            }catch (Exception e){
                e.printStackTrace();
            }
            
        }else if(ae.getSource()==cancel){
            dispose();
        }
    }
    public static void main(String []args){
        new Login();
    }
}

