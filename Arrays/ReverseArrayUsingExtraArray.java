import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
  public static void main(String[] args) throws java.lang.Exception
  {
    // your code goes here
    
    int[] arr = {
      11,
      10,
      16,
      20
    };
    int n = arr.length;
    int[] brr = new int[n];
    for (int i = 0; i < n; i++)
    {
      brr[i] = arr[n - 1- i];
    
    System.out.println(brr[i]);
    }
  }
}
