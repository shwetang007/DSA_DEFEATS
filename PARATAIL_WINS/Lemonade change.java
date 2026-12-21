
// this a dp question

sol class Solution {
    public boolean lemonadeChange(int[] bills) {
        int wih = 0;
        int tot_five = 0;
        int tot_ten = 0;
        int tot_twenty = 0;

        for (int i = 0; i < bills.length; i++) {
            if (bills[i] == 5) {
                tot_five++;
                wih++;
            } else if (bills[i] == 10) {
                if (tot_five <= 0) {
                    return false;
                }
                tot_five--;
                tot_ten++;
                // wih stays same: +1 bill received, -1 bill given as change
            } else if (bills[i] == 20) {
                if (tot_ten > 0 && tot_five > 0) {
                    tot_ten--;
                    tot_five--;
                    tot_twenty++;
                    wih--; // +1 bill received, -2 bills given as change
                } else if (tot_five >= 3) {
                    tot_five -= 3;
                    tot_twenty++;
                    wih -= 2; // +1 bill received, -3 bills given as change
                } else {
                    return false;
                }
            }
        }

        return true;
    }
}


my soln that beat 41 test cases out of 62


  
