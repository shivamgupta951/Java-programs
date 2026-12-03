public class prog76 {    
    public static void reverseString(String value , int l)
    {
        if(l==-1)
        {
            return;
        }
        else 
        {
            System.out.println(value.charAt(l));
            reverseString(value, l-1);
        }
    }
    public static void main (String[] args)
    {
        String value = "abcde";
        int len = value.length()-1;
        reverseString(value, len); 
    }
}
