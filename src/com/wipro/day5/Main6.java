package com.wipro.day5;

import java.io.FileReader;
import java.io.IOException;

public class Main6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try(FileReader reader=new FileReader("data.txt")){
			int x=reader.read();
			while(x != -1) {
				System.out.println((char)x);
				x=reader.read();
			}			
		} catch (IOException e) {
			System.out.println(e.getMessage());
		}
	}

}
