class pat4{
    public static void main(String args[]){
        int n=3;
        for (int i=1; i<=n; i++){
            for (int space = 1; space<=n; space++){
                System.out.print(" ");
            }
            for (int num=1; num<=i; num++){
                System.out.print(num);
            }
            System.out.println();
        }
    }
}