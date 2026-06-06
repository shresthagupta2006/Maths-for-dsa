
import java.util.Scanner;

// roatating a number
// suppose number is 17391
// 1 rotation -12739
// 2 rotation - 91273
// 3 roation -39127
//-1 sa rotate-73912

public class ques15
{
    public static void main(String[] args) 
    {
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        int k= sc.nextInt();

        int temp=n;
        int nod=0;
        while(temp!=0)
        {
            temp=temp/10;
            nod++;
        }

        k=k%nod;// write this code only when the nuber is too large it and it is an exception case
        if(k<0)// this is also exception case if you have to rotate a number like negative instead of positive so this willl help. t means -1=4
        {
            k=k+nod;
        }

        int div=1;
        int multi=1;
        for(int i=1;i<=nod; i++)
        {
            if(i<=k)
            {
                div=div*10;
            
            }
            else{
                multi=multi*10;
            }

        }
        int q=n/div;
        int r= n%div;
        


        int ans = r * multi + q;
        System.out.println(ans);

        
    }
}


