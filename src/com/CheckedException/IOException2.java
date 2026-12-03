package com.CheckedException;

import java.io.File;
import java.io.IOException;

public class IOException2 {

	public static void main(String[] args) {
		System.out.println("Main method Started");
		
		File f = new File("C:\\Users\\Banoth Divya\\OneDrive\\Desktop\\java pratice\\Exception\\ioexception.txt");
		
		try {
		f.createNewFile();
		}catch(IOException e) {
			e.printStackTrace();
			System.out.println(e.getMessage());
			
		}
		System.out.println("Main method ended");

	}

}
