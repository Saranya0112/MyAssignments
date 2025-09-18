package week2.day2;

public class ChangeOddIndexToUppercase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
				   //01234567
		String test="changeme"; 
// converting string to char array
		char[] value = test.toCharArray();
//Finding odd Index and changing the character to UpperCase					
		
		for(int i=value.length;i>=0;i--)
		{
			if(i%2==1)
			{
				value[i] = Character.toUpperCase(value[i]);			
			}		
		}
//Printing the Output:cHaNgEmE
			System.out.print(value);
	}
	
}
