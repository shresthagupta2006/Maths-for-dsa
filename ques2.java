//count digit of a number 

static int countdigit(int num)
{
    int count=0;
    while(num!=0)
    {
        int digit =num%10;
        count++;
        
        // lastdigit remove karna ka liya
        num=num/10;
    }
    return count;

}

static void main() 
{
    int num=456789;
    int ans = countdigit(num);
    System.out.println(ans);
    
}