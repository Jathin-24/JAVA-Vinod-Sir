import java.io.*;
import java.util.*;

class First{

	void m1() throws IOException{

		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		float c = sc.nextFloat();
		float d = sc.nextFloat();
		float e = sc.nextFloat();
		


	}

	void m2() throws IOException{
		DataInputStream ds = new DataInputStream(System.in);

		float a = Float.parseFloat(ds.readLine());
		float b = Float.parseFloat(ds.readLine());
		float c = Float.parseFloat(ds.readLine());

		double e = Double.parseDouble(ds.readLine());
		double f = Double.parseDouble(ds.readLine());
	}

	void m3() throws IOException{
		InputStreamReader ir = new InputStreamReader(System.in);
		BufferedStream br = new BufferedStream(ir);

		int a = Integer.parseInt(br.readLine());
		int b = Integer.parseInt(br.readLine());
		int c = Integer.parseInt(br.readLine());
		
		float d = Float.parseFloat(br.readLine());
		float e = Float.parseFloat(br.readLine());
		
		boolean f = Boolean.parseBoolean(br.readLine());
		boolean f = Boolean.parseBoolean(br.readLine());


	}
	public static void main(String []args) throws IOException{
		First f = new First();

		f.m1();
		f.m2();
		f.m3();

	}
}