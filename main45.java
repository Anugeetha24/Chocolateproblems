import java.util.*;

public class main45 {
    static final long MOD = 1_000_000_007L;

    static long[][] mul(long[][] A, long[][] B) {
        int n = A.length;
        long[][] C = new long[n][n];
        for (int i = 0; i < n; i++)
            for (int k = 0; k < n; k++) if (A[i][k] != 0)
                for (int j = 0; j < n; j++)
                    C[i][j] = (C[i][j] + A[i][k] * B[k][j]) % MOD;
        return C;
    }

    
    static long[][] matpow(long[][] M, long p) {
        int n = M.length;
        long[][] R = new long[n][n];
        for (int i = 0; i < n; i++) R[i][i] = 1; 
        while (p > 0) {
            if ((p & 1) == 1) R = mul(R, M);
            M = mul(M, M);
            p >>= 1;
        }
        return R;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long N = sc.nextLong();

       
        long[][] T = {
            {1, 0, 0, 1},  
            {1, 0, 1, 0},  
            {1, 1, 0, 0},  
            {1, 1, 1, 0}   
        };

        long[][] R = matpow(T, N);

      
        System.out.println(R[0][0]);
    }
}