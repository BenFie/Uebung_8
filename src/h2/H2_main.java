package h2;

public class H2_main {

	private static void printManually(SimpleList list) {

        Node actual = list.head.next;

        while (actual != null) {
            System.out.print(actual.value);

            if (actual.next != null) {
                System.out.print(", ");
            }

            actual = actual.next;
        }
        System.out.println();
    }
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		SimpleList myList = new SimpleList();

	        myList.append(12);
	        myList.append(45);
	        myList.append(66);
	        myList.append(12);
	        myList.append(45);
	        myList.append(60);

	        System.out.print("Nach append:      ");
	        printManually(myList);

	        myList.insertAfter(45, 4);
	        System.out.print("Nach insertAfter: ");
	        printManually(myList);

	        Node found = myList.findFirst(45);
	        if (found != null) {
	            System.out.println("findFirst(45) -> " + found.value);
	        } else {
	            System.out.println("findFirst(45) -> null");
	        }

	        myList.delete(45);
	        System.out.print("Nach delete(45):  ");
	        printManually(myList);
	}
	
}
