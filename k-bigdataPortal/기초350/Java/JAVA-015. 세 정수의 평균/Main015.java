public class Main015{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);

        int a = s.nextInt();
        int b = s.nextInt();
        int c = s.nextInt();

        Double avg = (a+b+c) / 3.0;
        System.out.printf("%.2f", avg);
        s.close();
    }
}