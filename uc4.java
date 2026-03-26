public class uc4 {
    public static void main(String[] args) {
        if(args.length >= 1){
            for(int n = 0; n < args.length; n++){
                String name = args[n];
                System.out.println("Hello " + name);
            }
        } else{
            System.out.println("Hello World");
        } 

        
    }
}
