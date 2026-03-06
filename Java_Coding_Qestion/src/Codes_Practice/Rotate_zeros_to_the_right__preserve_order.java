package Codes_Practice;

import java.util.Arrays;

public class Rotate_zeros_to_the_right__preserve_order {

	public static void main(String[] args) {
		
		int array[]= {0,1,0,2,5,0};

		//Start with postion
		int InsertPosition=0;
		
		for(int i=0;i<array.length;i++)
		{
			//fill all non zero number
			if(array[i]!= 0)
			{
				array[InsertPosition++]=array[i];
				
			}
		}
		while(InsertPosition<array.length)
		{
			array[InsertPosition++]=0;
		}
		System.out.println(Arrays.toString(array));	
		
	}

}
