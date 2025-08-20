public class Exemplo {

    public static void main(String[] args) {
        try
        {
           int a = Integer.parseInt("123s4");
        }catch (NumberFormatException e){
            System.out.println(e.getMessage());
        }catch(Exception e){
            System.out.println( e.getMessage());
        }

    }
}
