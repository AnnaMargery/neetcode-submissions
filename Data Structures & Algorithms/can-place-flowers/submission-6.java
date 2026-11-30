class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        if (n <= 0)
            return true;

        //[1,0,0,0,1], n = 1
        // 0 - empty,  we can plant if current field is empty and field before is empty and field
        // next to is empty, we need to be carefuul for outofboundsexc so only to i = flowerbed.len
        // -1; 1- planted

        for (int i = 0; i < flowerbed.length; i++) {
            if (flowerbed[i] == 0) {
                boolean isLeftEmpty = (i == 0) || (flowerbed[i - 1] == 0);
                boolean isRightEmpty = (i == flowerbed.length - 1) || (flowerbed[i + 1] == 0);
                if (isLeftEmpty && isRightEmpty) {
                    flowerbed[i] = 1;
                    // we can plant flower on i index
                    n--;
                    if (n == 0)
                        return true;
                }
            }
        }
        return false;
    }
}