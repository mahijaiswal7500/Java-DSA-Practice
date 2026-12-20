import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
  public static void main(String[] args) throws java.lang.Exception
  {
    // your code goes here
    
    int[] marks = {
      76,
      49,
      30,
      86,
      20,
      10
    };
    int n = marks.length;
    for (int i = 0; i < n; i++)
    {
      if (marks[i] >= 35)
      {
        System.out.println("Roll no "+(i+1) + " is Pass");
      }
      else
      {
        System.out.println("Roll no "+(i+1)+" is Fail");
      }
    }

  }
}
