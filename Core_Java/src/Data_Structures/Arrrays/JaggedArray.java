package Data_Structures.Arrrays;

public class JaggedArray {
    public static void main(String[] args)
    {
        int[][] arrj = new int[4][];
        for(int i = 0 ; i < arrj.length ; i++)
        {
            for(int j = 0 ; j <= i ; j++)
            {
                arrj[i] = new int[j];
            }
        }

        for(int i = 0 ; i < arrj.length ; i++)
        {
            for(int j = 0 ; j < arrj[i].length ; j++)
            {
                System.out.print(arrj[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println();
        System.out.println();

        int[][][] nums = new int[3][4][5];
        // this is an 3D array
        nums[0][0][2] = 88;
        for(int i = 0 ; i < nums.length ; i++)
        {
            for(int j = 0 ; j < nums[i].length ; j++)
            {
                for(int k = 0 ; k < nums[i][j].length ; k++)
                {
                    System.out.print(nums[i][j][k] + " ");
                }

            }
            System.out.println();
        }
    }
}
