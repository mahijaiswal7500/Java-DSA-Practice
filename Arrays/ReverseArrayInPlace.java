import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
  public static void print(int[] arr)
  {
    for(int i = 0;i<arr.length;i++)
    {
      System.out.print(arr[i]+" ");
    }
    System.out.println();
  }
  public static void reverse(int[] arr)
  { 
    int n = arr.length;
    int i = 0;
    int j = n-1;
    while(i<j)
    {
    int temp = arr[i];
      arr[i] = arr[j];
      arr[j] = temp;
      i++;
      j--;
    }
  }
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
    int[] arr = {10,20,30};
    print(arr);
    reverse(arr);
    print(arr);
	}
}
