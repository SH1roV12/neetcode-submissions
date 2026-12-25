class Solution {
    public String removeStars(String s) {
        Deque<Character> characters = new ArrayDeque<>();
        for (char c: s.toCharArray()){
            if (c != '*'){
                characters.add(c);
            }else{
                characters.removeLast();
            }
        }
        char[] charArr = new char[characters.size()];
        for (int i = characters.size() - 1; i >= 0; i--){
            charArr[i] = characters.pollLast();
        }
        return new String(charArr);
    }
}
