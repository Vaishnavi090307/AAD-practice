import java.util.*;
public class exp2_1{
    static int sumEven(int n){
        if(n==0){
            return 0;
        }
        int digit = n%10;
        if(digit%2 ==0){
            return digit+sumEven(n/10);
        }else{
            return sumEven(n/10);
        }
    }
}