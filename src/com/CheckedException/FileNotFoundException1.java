package com.CheckedException;

import java.io.FileReader;
import java.io.IOException;

public class FileNotFoundException1 {

	public static void main(String[] args) throws IOException, InterruptedException {
		System.out.println("Main method started");
		 
		FileReader fr = new FileReader("C:\\Users\\Banoth Divya\\OneDrive\\Desktop\\java pratice\\Exception\\ioexception.txt");
		int i =	fr.read();
		while(i != -1) {
		     System.out.print((char)i);
		     i =	fr.read();
		     Thread.sleep(100);
		}
		System.out.println();
		System.out.println("Main method ended");

	} 

}
