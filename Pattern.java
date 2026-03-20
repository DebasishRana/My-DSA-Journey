import java.util.Scanner;

class Pattern{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
     
        while(true){
            System.out.println("Choose the pattern type: \n1. square \n2. Triangle \n3. Numtri \n4. Numtri2 \n5. Revtri \n6. Revnum \n7. Pyramid \n8. Revpyramid");
            System.out.print("0. Exit\nEnter: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 0:  
                    System.out.println("Exiting....");
                    return;
                case 1: 
                    Square();
                    break;
                case 2: 
                    Triangle();
                    break;
                case 3: 
                    Numtri();
                    break;
                case 4: 
                    Numtri2();
                    break;
                case 5:
                    Revtri();
                    break;
                case 6:
                    Revnum();
                    break;
                case 7:
                    Pyramid();
                    break;
                case 8:
                    Revpyramid();
                    break;
                
            }
        }
    }

    static void Square(){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter n value: ");
        int n = sc.nextInt();
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void Triangle(){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter n value: ");
        int n = sc.nextInt();
        for(int i=0;i<n;i++){
            for(int j=0;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void Numtri(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n value: ");
        int n = sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }

    static void Numtri2(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n value: ");
        int n = sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(i+" ");
            }
            System.out.println();
        }
    }

    static void Revtri(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n value: ");
        int n = sc.nextInt();
        for(int i=n;i>0;i--){
            for(int j=i;j>0;j--){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void Revnum(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n value: ");
        int n = sc.nextInt();
        for(int i=n;i>0;i--){
            for(int j=1;j<=i;j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }

    static void Pyramid(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n value: ");
        int n = sc.nextInt();
        for(int i=0;i<n;i++){
            for(int j=0;j<n-i-1;j++){
                System.out.print(" ");
            }
            for(int j=0;j<2*i+1;j++){
                System.out.print("*");
            }
            for(int j=0;j<n-i-1;j++){
                System.out.print(" ");
            }
            System.out.println();
        }
    }

    static void Revpyramid(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n value: ");
        int n = sc.nextInt();
        for(int i=0;i<n;i++){
            for(int j=0;j<i;j++){
                System.out.print(" ");
            }
            for(int j=0;j<2*(n-i)-1;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }





}

