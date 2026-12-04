package com.CheckedException;

import java.io.FileWriter;
import java.io.IOException;

public class Cheked1 {


		
		public static void main(String[] args) throws IOException {
			 System.out.println("Main method started");

		        FileWriter fw = new FileWriter("C:\\Users\\Banoth Divya\\OneDrive\\Desktop\\java pratice\\Exception\\hello123.txt");

		        fw.write("Divya");
		        

		        fw.close();

		        System.out.println("Data written successfully");

		        System.out.println("Main method ended");

	}

}
