package com.CheckedException;

import java.io.FileWriter;
import java.io.IOException;

public class Unchecked {



		public static void main(String[] args) throws IOException {
			 System.out.println("Main method started");

		        FileWriter fw = new FileWriter("C:\\Users\\Banoth Divya\\OneDrive\\Desktop\\java pratice\\Exception\\hello123.txt");

		        fw.write("Trisha");
		        

		        fw.close();

		        System.out.println("Data written successfully");

		        System.out.println("Main method ended");


	}

}
