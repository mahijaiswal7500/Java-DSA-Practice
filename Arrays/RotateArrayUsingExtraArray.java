import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
  public static void print(int[] arr)
  {
    for (int i = 0; i < arr.length; i++)
    {
      System.out.print(arr[i] + " ");
    }
    System.out.println();
  }
  public static void main(String[] args) throws java.lang.Exception
  {
    // your code goes here
    int[] arr = {10,11,12,13,14,15,16,17};
    print(arr);
    int n = arr.length;
    int[] brr = new int[n];
    int k = 3;
    int j = 0;
    for (int i = n - k; i < n; i++)
    {
      brr[j] = arr[i];
      j++;
    }
    for (int i = 0; i < n - k; i++)
    {
      brr[j] = arr[i];
      j++;
    }
    print(brr);
  }
}
