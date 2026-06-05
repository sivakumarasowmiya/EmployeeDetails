package demo;

public class Methodprogram {
         static int num =10;
         static void add(int a,int b) {
        	 System.out.println("Addition:"+(a+b));
        	 System.out.println("Number:"+num);
         }
         int sub(int num1,int num2) {
        	     Methodprogram.num=20;
           	 System.out.println("Number:"+num);
           	 return num1-num2;
         }
	public static void main(String[] args) {
		Methodprogram.add(10,20);
		Methodprogram md = new Methodprogram();
		int result = md.sub(50, 10);
		System.out.println("Subtraction:"+result);
      	 System.out.println("Number:"+num);
	}

}