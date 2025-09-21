package com.scu.csen160.Refresher00.HelloWorld;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class HelloWorldJFrame {
	public static void main(String[] args) {
		JFrame frame = new JFrame("My First Program");
		frame.setSize(1700,825);
		
		BufferedImage wPic;
		try {
            wPic = ImageIO.read(HelloWorldJFrame.class.getResourceAsStream("/HelloWorldImage.jpg"));
			JLabel wIcon = new JLabel(new ImageIcon(wPic));
			frame.add(wIcon);
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		frame.setVisible(true);	
	}
}