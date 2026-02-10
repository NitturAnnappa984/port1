package firstclass;

public class array {
	public class ArrayExample {
	    public static void main(String[] args) {
	       
	        int[] numbers = {10, 20, 30, 40, 50};

	        
	        System.out.println("First element: " + numbers[0]);
	        System.out.println("Last element: " + numbers[numbers.length - 1]);

	        
	        System.out.println("Array elements:");
	        for (int i = 0; i < numbers.length; i++) {
	            System.out.println(numbers[i]);
	        }

	       
	        System.out.println("Using enhanced for loop:");
	        for (int num : numbers) {
	            System.out.println(num);
	        }
	    }
	}

}
