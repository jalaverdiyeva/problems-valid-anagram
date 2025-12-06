class Solution {
    public boolean isAnagram(String s, String t) {
        //əgər s və t uzunluqları fərqlidirsə, anagram ola bilməz
        if(s.length()!=t.length()) {return false;}

        //26 elementli massiv yaradırıq - hər element ingilis əlifbasının hərfini saymaq üçün
        int[] count=new int[26];

        //indi s və t stringlərini eyni anda gəzərək
        //s-dəki hərf üçün sayğacı artırırıq, t-dəki hərf üçün azaldırıq
        for (int i=0; i<s.length();i++) {
            count[s.charAt(i)-'a']++; // s stringindəki i-ci hərf üçün sayğacı artır
            count[t.charAt(i)-'a']--; // t stringindəki i-ci hərf üçün sayğacı azaldır
        }

        //indi sayğaclardakı bütün elementlər 0 olmalıdır
        //chünki hər s-də olan hərf t-də də məhz eyni sayda olmalıdır
        for (int c : count){
            if(c!=0) {
                return false;//hər hansı ədədi sıfırdan fərqlidirsə, anagram deyil
            }
        }

        //eks halda, bütün sayğaclar bərabər olduğu üçün anagramdır
        return true;
    }
}