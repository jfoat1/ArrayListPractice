package driver;

public class Main {

	public static void main(String[] args) 
	{
		ArrayList<Integer> list = new ArrayList<Integer>(2);
		list.append(12);
		list.append(907);
		list.append(435);
		list.append(787);
		list.append(111);
		System.out.println("After appending 12, 907, 435, 787, and 111: ");
		System.out.println(list);
		list.prepend(675);
		System.out.println("After prepending 675: ");
		System.out.println(list);
		list.insertAt(4, 777);
		System.out.println("After insertAt(5, 777): ");
		System.out.println(list);
		list.removeAt(2);
		System.out.println("After removeAt(2): ");
		System.out.println(list);
		int indexCheck = list.search(12);
		System.out.println("After search(435): ");
		System.out.println(indexCheck);
		list.sort();
		System.out.println("After sort(): ");
		System.out.println(list);
	}

}
