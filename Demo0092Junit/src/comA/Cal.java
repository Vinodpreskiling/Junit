package comA;

public class Cal {
       public int add(int a , int b) {
    	   return a+b;
       }
       public int sub(int a  , int b) {
    	   return a-b;
       }
	public static void main(String[] args) {
		Cal c=new Cal();
		System.out.println(c.add(300, 400));
	}

}
