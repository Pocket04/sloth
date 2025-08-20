public class Solution {


    public static void main (String[] args){

        Solution solution = new Solution();

        System.out.println(solution.sameUpsideDown("6090609"));
        System.out.println(solution.sameUpsideDown("9669"));
        System.out.println(solution.sameUpsideDown("9"));
        System.out.println(solution.sameUpsideDown("0"));
        System.out.println(solution.sameUpsideDown("6090609"));
        System.out.println(solution.sameUpsideDown("60906096090609"));
        System.out.println(solution.sameUpsideDown("966909669"));
        System.out.println(solution.sameUpsideDown("96666660999999"));


    }
    public boolean sameUpsideDown(String s){
        int start = 0;
        int end = s.length() - 1;
        if (start == end){
            if (!s.equals("0")){
                return false;
            }
        }

        while (start < end){
            char c = s.charAt(start);
            char endChar = s.charAt(end);
            switch (c){
                case '6':
                    if (endChar != '9') return false;
                    break;
                case '9':
                    if (endChar != '6') return false;
                    break;
                case '0':
                    if (endChar != '0') return false;
                    break;
            }

            start++;
            end--;
        }

        return true;
    }
}


