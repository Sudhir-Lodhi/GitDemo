// package BinarySearch;

public class squareroot {
    public static void main(String[] args) {
        int x =9;
        int ans=0;
        long low=0,high=(long)x;
       while(low<=high){
            long mid=low+ (high-low)/2;
            if(mid*mid==x) ans=  (int)mid;
            else if(mid*mid>x) high = mid-1;
            else low = mid +1;

       }
        // something is changed.
        System.out.println("the square root of " +  x + " is"+ ans");
    }
}
