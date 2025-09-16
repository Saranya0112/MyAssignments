package week2.day2;

import java.util.Arrays;

public class FindMissingElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//declare and Initializing array value
		int[] a = {1,4,3,2,8,6,7};
		
//sorting array values and printed 
		Arrays.sort(a);
		System.out.println("The sorted numbers are:");
		for(int i=0;i<a.length-1;i++)
		{
			System.out.print(a[i]);
		}
		System.out.println("\nThe missing numbers are:");
		
		for(int j=0;j<a.length-1;j++)
		{
			int givenValue = a[j];
			int nextValue = a[j+1];

			if(nextValue-givenValue>1)
			{
				for(int missingValue = givenValue+1;missingValue<nextValue;missingValue++)
				{
				System.out.println(missingValue);
			}
		}
		
	}
	}
}
