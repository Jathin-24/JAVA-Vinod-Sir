import java.util.ArrayList;

class Prog1{
	public static void main(String[] args) {

		ArrayList<Integer> arr = new ArrayList<Integer>();

		for (int i = 1 ; i < 21; i++){
			arr.add(i);
		}

		for (int i = 0; i < arr.size(); i++){
			if(arr.get(i) % 2 == 0){
				System.out.println(arr.get(i));
			}
		}
	}
}