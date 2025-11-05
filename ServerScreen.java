import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.Dimension;


import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JTextField;


import java.io.*;
import java.net.*;

import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.Dimension;


import java.io.*;
import java.net.*;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;

import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.Dimension;


import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JTextField;


import java.io.*;
import java.net.*;


public class ServerScreen extends JPanel{
     Manager m;







	public ServerScreen(){
        m = new Manager();

		
        this.setLayout(null);
        this.setFocusable(true);
        
        // ta.setVisible(true);
        // scrollPane = new JScrollPane(ta);
        // scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        // scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        // this.getContentPane().add(scrollPane); 

        this.setLayout(null);

		this.setLayout(null);


		



		this.setFocusable(true);
	}




	public Dimension getPreferredSize() {


		return new Dimension(800,600);
	}


	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		try {
			g.drawString(InetAddress.getLocalHost().getHostAddress(),100,100);
		} catch (UnknownHostException ex) {
			System.out.println("Could not find IP address for this host");
		}
		g.drawString(m.clients_size() + " Users",100,300);
		repaint();


	} 



	 public void startServer() throws IOException {


        int portNumber = 1024;
        ServerSocket server = new ServerSocket(portNumber);


        //This loop will run and wait for one connection at a time.
        while(true) {
            System.out.println("Waiting for a connection");


            //Wait for a connection.
            Socket socket = server.accept();

            //Once a connection is made, run the socket in a ServerThread.
            ServerThread st = new ServerThread(socket, m,"Guest_"+m.clients_size());
            Thread thread = new Thread(st);
            thread.start();
            m.add(st);
            repaint();
           
        }
    }






}
