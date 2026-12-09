public class StringCompress {
    public static String compressString(String str) {
        StringBuilder result = new StringBuilder("");
        for(int i=0;i<str.length();i++) {
            Integer count = 1;
            while(i < str.length()-1 && str.charAt(i) == str.charAt(i+1)) {
                count++;
                i++;
            }
            result.append(str.charAt(i));
            if(count > 1) {
                result.append(count.toString());
            }
        }
        return result.toString();
    }
    public static void main(String[] args) {
        String str = "aaabbbcceess";
        String compressString = compressString(str);
        System.out.println("Compressed String: " + compressString);
    }
}
