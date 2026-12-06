/** 
 * Forward declaration of guess API.
 * @param  num   your guess
 * @return 	     -1 if num is higher than the picked number
 *			      1 if num is lower than the picked number
 *               otherwise return 0
 * int guess(int num);
 */

public class Solution extends GuessGame {

    public int guessNumber(int n) {
        int l =1 , r= n;

        while(l<=r){
            int  mid = l+(r-l)/2 , guess = guess(mid) ;
            if( 0 == guess){
                return mid;
            }
            else if(1 == guess){
                l=mid+1;
            }
            else if(-1 == guess){
                r=mid-1;
            }
        }

        return -1;



    }
}