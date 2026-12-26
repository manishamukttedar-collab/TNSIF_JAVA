package org.tnsif.cg.c2tc.exceptionhandling;


import java.io.BufferedReader;
import java.io.FileReader;

public class IoException {

	public static void main(String[] args) throws java.io.IOException
	{
		try
		{
			BufferedReader br=new BufferedReader(new FileReader ("C:\\Users\\manis\\OneDrive\\Desktop\\textformat.txt"));
			String data=" ";
			while((data=br.readLine())!=null)
			{
				System.out.println(data);
			}
			br.close();
		}catch(Exception e)
		{
			System.out.println(e);
		}
		// TODO Auto-generated method stub

	}

}
