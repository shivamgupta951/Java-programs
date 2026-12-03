public class prog78 {
    public static void main(String args[])
    {
        String input = "1234$5/6";
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<input.length(); i++)
        {
            char c = input.charAt(i);
            if(c>= 'a' && c<='z' || c>='A' && c<='Z' || c>='0' && c<='9')
            {
                continue;
            }
            sb.append(c);
        }

        for(int i=0; i<input.length(); i++)
        {
            char c = input.charAt(i);
            if(c>= 'a' && c<='z' || c>='A' && c<='Z' || c>='0' && c<='9')
            {
                sb.append(c);
            }
        }

        System.out.println(sb.toString());
    }
}
