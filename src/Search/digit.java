package Search;

public class digit {
    public static void main(String[] args){


        int[] arr={ 123,45,34,355,3};
        System.out.println(findNumber(arr));

    }
    static int findNumber(int[] nums){
        int count=0;
        for(int num:nums){
            if(even(num)){
                count++;
            }

        }
        return count;
    }
    static boolean even(int num){
        int numberdigit= digit(num);
        if(numberdigit%2==0){
            return true;
        }



        return false;
    }
    static int  digit(int num){
        int count=0;
        while(num>0){
            count++;
            num=num/10;
        }


        return count;
    }
}
