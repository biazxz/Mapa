import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Map<Integer,String> mapa = new HashMap<>();
        mapa.put(4, "Beatriz");
        mapa.put(2,"Leonardo");
        mapa.put(50,"Leonardo");
        mapa.put(1, "Debora");
        System.out.println(mapa);
        System.out.println(mapa.get(50).equals("abc"));
        Map<Integer,Aluno> mapa2 = new HashMap<>();
        mapa2.put(28,new Aluno("Beatriz","1234"));
        for (Map.Entry<Integer,Aluno> iterador: mapa2.entrySet()){
            int chave = iterador.getKey();
            Aluno a = iterador.getValue();
            System.out.println(chave);
            System.out.println(a.getNome());
            System.out.println(a.getCpf());
        }
    }
}