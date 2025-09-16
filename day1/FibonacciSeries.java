package week2.day1;

public class FibonacciSeries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Fibonacci Series");
		int a=0;
		System.out.println(a);
		int b=1;
		System.out.println(b);
		for(int i=2;i<=7;i++)
		{
			int c= a+b;
			System.out.println(c);
			a=b;
			b=c;
			
		}
	}

}
