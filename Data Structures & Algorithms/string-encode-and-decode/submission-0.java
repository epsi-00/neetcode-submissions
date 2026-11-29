
class Solution {
    final char DELIMITER = '#';

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();

        for (String str : strs) {
            sb.append(str.length());
            sb.append(DELIMITER);
            sb.append(str);
        }

        return sb.toString();
    }

    public List<String> decode(String s) {
        List<String> res = new LinkedList<>();
        char[] arr = s.toCharArray();

        int i = 0;

        while (i < arr.length) {
            StringBuilder sb = new StringBuilder();

            // Read the length
            while (arr[i] != DELIMITER) {
                sb.append(arr[i++]);
            }

            i++; // Move past delimiter

            int numOfChars = Integer.valueOf(sb.toString());
            int end = i + numOfChars;

            sb = new StringBuilder();

            // Read the actual string
            while (i < end) {
                sb.append(arr[i++]);
            }

            res.add(sb.toString());
        }

        return res;
    }
}
