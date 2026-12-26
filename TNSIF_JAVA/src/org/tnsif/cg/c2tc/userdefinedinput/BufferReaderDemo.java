package org.tnsif.cg.c2tc.userdefinedinput;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
public class BufferReaderDemo {

	public static void main(String[] args) throws IOException 
	{
		BufferedReader br=new BufferedReader(new FileReader ("C:\\Users\\manis\\OneDrive\\Desktop\\textformat.txt"));
		String data=" ";
		while((data=br.readLine())!=null)
		{
			System.out.println(data);
		}
		br.close();

	}

}