public class Stats {

    static double somme(double[] t){
        double s=0;
        for(double  v : t )
            s=s+v;
        return s;
    }

    static void multiplication(int n){
        for (int i =1; i<10; i++){
            System.out.println(n+" x "+i+" = "+i*n);
        }
    }


    public static void main(String[] args ) {
        double [] ventes= {12000,8500,15000};
        System.out.println("Total: "+ somme(ventes)+" F CFA");
        System.out.println(" Nombre de vente : "+ ventes.length);
        System.out.println("Multiplication");
        multiplication(7);
    }

}