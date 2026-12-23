class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        if (n == 0){
            return true;
        }
        if (flowerbed.length == 1){
            if (flowerbed[0] == 1){
                return false;
            }else{
                return true;
            }
        }
        int i = 0;
        while (n > 0 && i < flowerbed.length){
            if (flowerbed[i] == 1){
                i+=2;
                continue;
            }
            if (i == 0){
                if (flowerbed[i+1] == 0){
                    n--;
                    flowerbed[i] = 1;
                }
            }else if (i == flowerbed.length-1){
                if (flowerbed[i-1] == 0){
                    n--;
                    flowerbed[i] = 1;
                }
            }else{
                if (flowerbed[i-1] == 0 && flowerbed[i+1] == 0){
                    n--;
                    flowerbed[i] = 1;
                }
            }
            i+=1;
        }
        if (n > 0){
            return false;
        }
        return true;
    }
}