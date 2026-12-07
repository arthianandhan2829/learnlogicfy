import java.util.Scanner;
public class star{
    public static void patternA(int n){
        for(int row=0;row<=n;row++){
            for(int col=0;col<=n;col++){
                System.out.print("*");
            }
            System.out.println(" ");
        }
    }
    public static void patternB(int n){
        for(int row=0;row<=n;row++){
            for(int col=0;col<=n;col++){
                System.out.print(row);
            }
            System.out.println(" ");
        }
    }
    public static void patternC(int n){
        for(int row=0;row<=n;row++){
        for(int col=0;col<=row;col++){
                System.out.print("*");
            }
            System.out.println(" ");
        }
    }
    public static void patternD(int n){
        for(int row=0;row<=n;row++){
            for(int col=0;col<=n;col++){
                System.out.print(col);
            }
            System.out.println(" ");
        }
    }
    public static void patternE(int n){
        for(int row=0;row<=n;row++){
            int val=row%2;
            for(int col=0;col<=row;col++){
                System.out.print( val);
                val=1-val;
            }
            System.out.println(" ");
        }
    }
    public static void patternF(int n){
        int val=1;
        for(int row=0;row<=n;row++){
            for(int col=0;col<=row;col++){
                System.out.print(val+" " );
                val++;
            }
            System.out.println(" ");
        }
    }
    public static void patternG(int n){
        for(int row=1;row<=n;row++){
            for(int col=0;col<=n-row+1;col++){
                System.out.print("*");
            }
            System.out.println(" ");
        }
    }
    public static void patternH(int n){
        for(int row=n;row>=1;row--){
            for(int col=1;col<=row;col++){
                System.out.print(row);
            }
            System.out.println(" ");
        }
    }
     public static void patternI(int n){
        for(int row=n;row>=1;row--){
            for(int col=1;col<=row;col++){
                System.out.print(col);
            }
            System.out.println(" ");
        }
    }

    public static void patternJ(int n){
        for(int row=1;row<=n*2-1;row++){
            int val;
            if(row>n){
                val=n-Math.abs(n-row);
            }
            else{
                val=row;
            }
            for(int col=1;col<=val;col++){
                System.out.print("*");
            }
            System.out.println(" ");
        }
    }
    public static void patternK(int n){
        for(int row=1;row<=n;row++){
            for(int sp=1;sp<=n-row;sp++){
                System.out.print(" ");
            }
            for(int str=1;str<=row;str++){
                System.out.print("*");
            }
            System.out.println("");
        }
    }
     public static void patternL(int n){
        for(int row=1;row<=n;row++){
            for(int sp=1;sp<=row-1;sp++){
                System.out.print(" ");
            }
            for(int str=1;str<=n-row+1;str++){
                System.out.print("*");
            }
            System.out.println("");
        }
    }
    
     public static void patternM(int n){
        for(int row=1;row<=n;row++){
            for(int sp=1;sp<=n-row;sp++){
                System.out.print(" ");
            }
            for(int str=1;str<=2*row-1;str++){
                System.out.print("*");
            }
            System.out.println("");
        }
    }
    public static void main(String args[]){
        int[]arr={3,5,6};
        for(int i=0;i<3;i++){
            System.out.println("Testcase: "+arr[i]);
            System.out.println("");
            patternM(arr[i]);
        }
    }

}