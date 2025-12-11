package module_6;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class file_handling {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		String path = "src/module_6/file1.txt";
		
		//write in file from console
		File file = new File(path);
		FileWriter fw = new FileWriter(file,true);
		BufferedWriter bw = new BufferedWriter(fw);
		System.out.println("Enter s1: ");
		Scanner sc = new Scanner(System.in);
		String s1 = sc.nextLine();
		
		bw.write(s1);
		System.out.println("Done.");
		
		bw.close();
		fw.close();
		
		//read from file to console
		FileReader fr = new FileReader(file);
		BufferedReader br = new BufferedReader(fr);
		int c = br.read();
		while((c=br.read())!=-1) {
			System.out.println((char)c);
		}
		System.out.println("\nDone");
		
		br.close();
		fr.close();
		
		sc.close();
	}
}

//FileInputStream
//FileOutputStream
