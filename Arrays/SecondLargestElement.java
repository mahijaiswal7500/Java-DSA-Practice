import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
  public static void main(String[] args) throws java.lang.Exception
  {
    // your code goes here
    int[] arr = {
      2,
      10,
      20,
      3,
      50
    };
    int max = arr[0];
    for (int i = 0; i < arr.length; i++)
    {
      if (arr[i] > max)
        max = arr[i];
    }
    int sMax = arr[0];
    for (int i = 0; i < arr.length; i++)
    {
      if (arr[i] > sMax)
      {
        if (arr[i] < max)
        {
          sMax = arr[i];
        }
      }
    }
    System.out.println(sMax);
  }
}
