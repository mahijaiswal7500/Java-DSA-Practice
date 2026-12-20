import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of array");
		int n = sc.nextInt();
    int[] arr = new int[n];
    //input
    System.out.println("Enter the elements");
    for(int i = 0;i<n;i++)
    {
      arr[i] = sc.nextInt();
    }
    System.out.println("Enter the element you need to find!");
    int x = sc.nextInt();
    boolean flag = false;
    int index = 0;
    for(int i = 0;i<n;i++)
    {
      if(x==arr[i])
      {
        flag = true;
        index = i;
        break;
      }
    }
    if(flag != false)
    System.out.println("Element found at index "+index);
    else
      System.out.println("Element not found");
    
	}
}
