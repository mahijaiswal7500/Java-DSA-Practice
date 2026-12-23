import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
  public static void print(int[] nums)
  {
    for (int iyk = 0; iyk < nums.length ; iyk++)
    {
      System.out.print(nums[iyk] + " ");
    }
    System.out.println();
  }
  public static void rotate(int[] nums, int i, int j)
  {
    int temp = nums[i];
    nums[i] = nums[j];
    nums[j] = temp;
  }
  public static void main(String[] args) throws java.lang.Exception
  {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int[] nums = new int[n];
    for (int iyk = 0; iyk < nums.length ; iyk++)
    {
      nums[iyk] = sc.nextInt();
    }
    print(nums);
    int k = sc.nextInt();
    k = k % n;
    int i = 0;
    int j = n - k - 1;
    while (i < j)
    {
      rotate(nums, i, j);
      i++;
      j--;
    }
    i = n - k;
    j = n - 1;
    while (i < j)
    {
      rotate(nums, i, j);
      i++;
      j--;
    }
    i = 0;
    j = n - 1;
    while (i < j)
    {
      rotate(nums, i, j);
      i++;
      j--;
    }
    print(nums);
  }
}
