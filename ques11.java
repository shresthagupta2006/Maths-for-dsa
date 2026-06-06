// priniting all prime number from 1 to N

static  boolean isprime(int num)
{
    
    for(int i=2;i*i<=num;i++)
    {
        if(num%i==0)
        {
            return false;
        }
    }
    return  true;
    

}


static void allprime(int n)
{
    //print all prime number from 1 to N
    // 1 IS NOT A PRIME NUMBER
    for(int num=2;num<=n;num++)
    {
        boolean shres=isprime(num);
        {
            if(shres==true)
            {
                System.out.println(num);
            }
        }
    }


}

static void main() 
{
    allprime(10);
}