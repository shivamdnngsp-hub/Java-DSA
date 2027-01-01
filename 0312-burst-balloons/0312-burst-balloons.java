// wrong approach ->
// i will pass the whole array then select which one to burst and then again call function 
// eg let say i have [3,1,5,8] let say i want to burst 1 then in next call i somehow need to 
// pass 3,5,8. it can be donw by making the new array everytime and passing in function(space 
// complexcity will be very high);
// or what i can do it is solve like "mcm" menas divide it into [3] , [5,8]; but here is a catch 
// let say i bursted 1 so what i will do is 3*1*5 + ans from [3,1,5,8] + ans form [3,1,5,8]
//                                                            ^                        ^ ^
//                                                            i,j                      i j 
// now let say i burst 3 butt butt right side of 3 should be 5 [3,5,8] how i wil be able to get 
// 5? or  let say i burst ballon 5  uts left side shoud be 3 how i can get 3? its not present in 
// subarray; 

// conclusion if the left and right subarray are dependent to each other this approach will be wrong 

// correct appraoch insted of going top to bottom(first burst -> last burst) go form 
// (last burst -> right burst) here the subarrays will be independent of each other;

// how let say i have 
// [b1, b2 ,b3 ,b4,b5];
// and i decided to burst b3
// i will do b2*b3*b4  [b1,b2] and [b4,b5]
// now i need to select second last elemnt 
// lets talk about left side if 
// second last elemt be b2 
// it will be b1*b2 + ... + ...
//          it will never be b4 or b5 whyy 
//          as if i bursted b3 in last it should be prent when b2 has to be bursted 
//          similary if b4 need to be bursd its lest side will be b3;

// now take example from test case
// [3,1,5,8]
//  ^     ^ 
//  i     j 
//  let say last one to be bursted is 8 
// coins = 1 * 8 * 1 + [3,1,5,8] + [3,1,5,8]
//         ^       ^    i   j             j i
//   nums[i-1]   nums[j+1](in question it is given if out of bound or alredy busted take it 1)

// [3,1,5,8]
//          j ,i 
// it will return 0 as j crossed i there is no ballon 

// now lets talk about 
// [3,1,5,8]
//  i   j 
//  now let say i decide 3 to be bursted(second last ballon);
//   1*3*1 +... + ...
//   or
//   1 to be bursed 
//   3*1*8 + .. + ..
//   orr 
//   5 to be bursed 
//   1*5*8 + .. _ ..
// see in each case there is no dependcy of left subaaray on right one and so will be vice verse

class Solution {
    int helper(int i, int j, int[] nums, int[][] dp) {
        if (j < i) {
            return 0;
        }
        if (dp[i][j] != -1) {
            return dp[i][j];
        }
        int max = Integer.MIN_VALUE;
        for (int k = i; k <= j; k++) {
            int left = i - 1 >= 0 ? nums[i - 1] : 1;
            int right = j + 1 < nums.length ? nums[j + 1] : 1;
            int coins = left * nums[k] * right + helper(i, k - 1, nums, dp) + helper(k + 1, j, nums, dp);
            max = Math.max(max, coins);
        }
        return dp[i][j] = max;
    }

    public int maxCoins(int[] nums) {
        int[][] dp = new int[nums.length + 1][nums.length + 1];
        // for (int i = 0; i < nums.length; i++) {
        //     for (int j = 0; j < nums.length; j++) {
        //         if (j < i)
        //             dp[i][j] = 0;
        //     }
        // } no need as java alredy have zero 

        for (int i = nums.length - 1; i >= 0; i--) {
            for (int j = i; j < nums.length; j++) {
                int max = Integer.MIN_VALUE;
                for (int k = i; k <= j; k++) {
                    int left = i - 1 >= 0 ? nums[i - 1] : 1;
                    int right = j + 1 < nums.length ? nums[j + 1] : 1;
                    int leftDp = k - 1 >= i ? dp[i][k - 1] : 0;// when i == 0 k will become -1;
                    int rightDp = k + 1 <= j ? dp[k + 1][j] : 0;
                    int coins = left * nums[k] * right + leftDp + rightDp;
                    max = Math.max(max, coins);
                }
                dp[i][j] = max;
            }
        }
        return dp[0][nums.length - 1];
    }
}