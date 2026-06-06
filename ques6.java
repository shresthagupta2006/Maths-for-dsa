// CHECKING WHETHER IT IS PRINE OR NOT

static boolean isprime(int num)
{
    for(int i=2;i<=num-1;i++ )
    {
        if(num%i==0)
        {
            //not a prime
            return false;

        }
    }
    //YAHA TAB TABHI PAHUCH  PAOGA JAB LOOOP SA BAHAR NIKALOGA\
    // OR LOOP SA TABHI BAHAR NIKOLGA  JAB KABHI BHI REMAINDER ZERO NAA AYE   OR 
    return false;

    
}
static void main() 
{
    int num=17;
    System.out.println(isprime(num));
    
}