package Search;

//import static sun.tools.jconsole.Messages.VALUE;

public class acnsum {
    public static void main(String[] args){

        int[][] arr={{1,4,2,5,53},{2,5,7,3},{12,35,46,2}

        };
        int ans2=maxiWeath(arr);
        System.out.println(ans2);
    }
    static int maxiWeath(int[][] accounts){
        int ans=Integer.MIN_VALUE;
        for (int person = 0; person < accounts.length; person++) {
            int sum=0;
            for (int account = 0; account <accounts[person].length; account++) {
                sum+=accounts[person][account];
            }
            if(sum>ans){
                ans=sum;
            }
        }
        return ans;
    }
}
