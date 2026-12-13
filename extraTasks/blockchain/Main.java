package blockchain;

import java.util.List;

public class Main {
    public static void main(){
        Blockchain blockchain = new Blockchain();

        blockchain.addBlock(List.of(
                new Transaction("SYSTEM", "Саня", 150),
                new Transaction("SYSTEM", "Таня", 100)
        ));

        blockchain.addBlock(List.of(new Transaction("Саня", "Маша", 100)));
        blockchain.addBlock(List.of(new Transaction("Таня", "Гуля", 100)));

        blockchain.addBlock(List.of(
                new Transaction("Маша", "Саня", 30),
                new Transaction("Саня", "Саня", 50)
        ));
        System.out.println(blockchain.isValid());
        System.out.println(blockchain.getBalance("Саня")); // 80
        System.out.println(blockchain.getBalance("Маша")); // 70
        System.out.println(blockchain.getBalance("Никто")); // 0


        System.out.println(blockchain.getBalance("Гуля"));

    }
}
