package com.CheckedException;
import java.io.File;
import java.io.IOException;

public class IOexception {

	public static void main(String[] args) {
		System.out.println("Main method Started");
		
		File f = new File("C:\\Users\\Banoth Divya\\OneDrive\\Desktop\\java pratice\\Exception\\hello123.txt");
		
		try {
		f.createNewFile();  // here we get error because it should not throws the ioEception so this keep in try block
		}catch(IOException e) {
			e.printStackTrace();
			System.out.println(e.getMessage());
			
		}
		System.out.println("Main method ended");
	}

}
