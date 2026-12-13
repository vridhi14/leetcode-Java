class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {

        Set<String> set = new HashSet<>(wordList);

        // End word must exist in dictionary
        if(!set.contains(endWord)){
            return 0;
        }

        Queue<String> queue = new LinkedList<>();
        queue.offer(beginWord);
        int steps = 1;

        while(!queue.isEmpty()){

            int size = queue.size();

            // Process current BFS level
            for(int j = 0; j < size; j++){

                String word = queue.poll();

                if(word.equals(endWord)){
                    return steps;
                }

                char[] chars = word.toCharArray();

                for(int i = 0; i < chars.length; i++){

                    char original = chars[i];

                    for(char ch = 'a'; ch <= 'z'; ch++){

                        chars[i] = ch;

                        String newWord = new String(chars);

                        if(set.contains(newWord)){

                            queue.offer(newWord);

                            set.remove(newWord);
                        }
                    }

                    // Restore original character
                    chars[i] = original;
                }
            }

            steps++;
        }

        return 0;
    }
}
