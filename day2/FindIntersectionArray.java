package week2.day2;

import java.lang.reflect.Array;
import java.util.Arrays;

public class FindIntersectionArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//declare and Initializing array value
		int a[]={3,2,11,4,6,7};
		int b[]={1,2,8,4,9,7};
		
//sorting array values		
		Arrays.sort(a);
		Arrays.sort(b);

//Print statement
		System.out.println("The Matching numbers from A and B is:");
		
//Conditional and control statement to check and print the matching numbers in array
		for(int i=0;i<a.length;i++)
		{
			for(int j=0;j<b.length;j++)
			{
				if(a[i]==b[j])
				{
					System.out.println(a[i]);
				}
		    }
		
		}
	}

}
