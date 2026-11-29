class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        
        HashMap<String, List<String>> groups = new HashMap<>();

        for (String str : strs) {

            // 1. Convert word into a character array
            char[] chars = str.toCharArray();

            // 2. Sort the character array
            Arrays.sort(chars);

            // 3. Convert the sorted array back into a String
            //    This will become your key
            String sortedStr = new String(chars);

            // 4. If the key doesn't exist in the map,
            //    create a new ArrayList for that key
            groups.computeIfAbsent(sortedStr, k -> new ArrayList<>()).add(str);

            // 5. Add the original word to the corresponding list
        }

        // 6. Return all the values of the map
        return new ArrayList(groups.values());
    }
}
