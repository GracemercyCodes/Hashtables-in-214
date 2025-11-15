/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.HashMap;
import java.util.Map;
import java.util.Arrays;

/**
 *
 * @author gmrgk
 */
public class Lab6Hash {

    public static void main(String[] args) {
        int[] testCase1 = {2, 7, 11, 15}; //target will be 9
        System.out.println(Arrays.toString(targetIndices(testCase1, 9)));
        int[] testCase2 = {3, 2, 4}; //target will be 6
        System.out.println(Arrays.toString(targetIndices(testCase2, 6)));
        int[] testCase3 = {3, 3}; //target is also 6
        System.out.println(Arrays.toString(targetIndices(testCase3, 6)));
        
        int[] testCaseNull = {1,1,1,1};
        System.out.println(Arrays.toString(targetIndices(testCaseNull, 67)));
    }

    public static int[] targetIndices(int[] A, int target) {
        /*alright here is the strategy we used to tackle this
        This method returns the array  [-1,-1] if none otht he elements add up to target
        after this we declare a HashMap <Integer K, Integer V> much like an array list
        We declare but do not initialize variable c
        c stands for complement,it exists to confirm if the value of two indices add up to target
        if the hashmap has c, it reasigns values to results
        else: value of c gets added to hashmap
        
        c = target- A[i] i is iteration variable
        Eg: testCase1 = {2, 7, 11, 15}; //target = 9
        i = 0
        c = 9 -2 
        c = 7 (hashMap is empty, add c)
        hashMap.put(2, 7)==> A[0], 0
        
        i = 1
        c = 9 -7
        c = 2
        hashMap.containsKey(c) // remember we added c as a key! hashMap.put(2, 7)==> A[0], 0
        result[0] = hashMap.get(c) 
        => returns the index related to key c (K: 2,V:7),  2 is in index 0 of testCase1
        
        result[1] = i;
        => returns index of i
        
        if its the worst case and it goes through all this without even an 
        update to the values it just returns [-1,-1]
        
        */
        int[] result = {-1, -1};//placeholder so netbeans doesn't yell at me
        HashMap<Integer, Integer> hashMap = new HashMap<>(); // <Key_DataType, Value_DataType>

        int c;// complement, this the value we use to confirm if two indices values add up to target

        for (int i = 0; i < A.length; i++) { //i from 0 to A.length − 1
            c = target - A[i];
            if (hashMap.containsKey(c)) {
                result[0] = hashMap.get(c);
                result[1] = i;
                return result;
            } else {
                hashMap.put(A[i], i); //stores A[i] as key, and i (iteration) as value
            }

        }

        return result;
    }

}
/*
Given an integer array nums and an integer target, find indices of two distinct 
elements such that their values sum to target. Exactly one valid pair exists;
return the indices in any order. You may not use the same element twice.

Array 1: nums = [2,7,11,15], target = 9
Output: [0,1]

Array 2: nums = [3,2,4], target = 6
Output: [1,2]

Array 3: nums = [3,3], target = 6
Output: [0,1]
 

*/
