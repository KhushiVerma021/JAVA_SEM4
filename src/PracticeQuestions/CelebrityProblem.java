package PracticeQuestions;

public class CelebrityProblem {
    public static int findCelebrity(int[][] m, int n){
        int i=0, j=n-1;
        while(i<j){
            if(m[i][j]==1){
                i++;  // i knows j means i is not celebrity
            }
            else{
                j--;  // i dont know j means j is not celebrity
            }
        }
        int candidate=i;
        for(int k=0; k<n; k++){
            if(k!=candidate){
                //candidate should not know anyone and everyone should know candidate
                if(m[k][candidate]==0 && m[candidate][k]==1){
                    return -1;
                }
            }
        }
        return candidate;

    }
    public static void main(String[] args) {
        int[][] M = {
                {0, 1, 1},
                {0, 0, 1},
                {0, 0, 0}
        };

        int result = findCelebrity(M, 3);

        if (result == -1) {
            System.out.println("No Celebrity");
        } else {
            System.out.println("Celebrity is person: " + result);
        }
    }

}
