// sum of a digit of a number

//count digit of a number 

static int sumdigit(int num)
{
    int sum=0;
    while(num!=0)
    {
        int digit =num%10;
       sum=sum+digit;
        
        // lastdigit remove karna ka liya
        num=num/10;
    }
    return sum;
   

}

static void main() 
{
    int num=456789;
    int ans=sumdigit(num);
    System.out.println(ans);
    
    
}