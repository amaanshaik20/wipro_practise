package com.wipro.day5;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Alpha1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try(FileReader reader=new FileReader("data1.txt")){
			int x=reader.read();
			while(x != -1) {
				System.out.println((char)x);
				x=reader.read();
			}			
		}catch(FileNotFoundException e) {
			System.out.println("FILE NOT FOUND");
			
		}
		catch (IOException e) {
			System.out.println(e.getMessage());
		}
	}

}
