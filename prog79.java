public class prog79 {
    public static void main(String args[]) {
        String input = "a";
        StringBuilder sb = new StringBuilder();
        char prev = input.charAt(0);
        int count = 1;
        for (int i = 1; i < input.length(); i++) {
            char curr = input.charAt(i);
            if (curr != prev) {
                sb.append(prev);
                sb.append(Integer.toString(count));
                prev = curr;
                count = 1;
            } else {
                count++;
            }
        }
        sb.append(prev);
        sb.append(count);
        System.out.println(sb.toString());
    }
}
