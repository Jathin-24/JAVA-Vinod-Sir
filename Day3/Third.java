import java.util.Scanner;

class Third{
	public static void main (String[] args){
		Scanner sc = new Scanner(System.in);

		String name = sc.nextLine();
		int id = sc.nextInt();
		int busFee = sc.nextInt();
		String branch = sc.nextLine();
		String surname = sc.nextLine();
		long pin = sc.nextLong();

		System.out.print(surname);
		System.out.println(name);
		System.out.println(id);
		System.out.println(busFee);
		System.out.println(branch);

	}
}