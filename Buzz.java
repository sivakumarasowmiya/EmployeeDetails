package demo;

public class Buzz {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int i =1;
		for(;i<=10;i++) {
		if(i%7 ==0 || i %10==0) {
	         System.out.println(+i+ "Is a Buzz Number");
	    	 
	    }
		else {
			System.out.println(+i+ "Is not a Buzz Number");
			
		}
		}

	}

}
