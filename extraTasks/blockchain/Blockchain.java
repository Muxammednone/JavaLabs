package blockchain;

import java.util.*;

public class Blockchain {
    private final List<Block> blocks = new ArrayList<>();

    public boolean isValid(){
        int expectedPreviousHash = 0;
        for (Block block : blocks){
            if (block.getHash() != block.calculateHash())  return false;
            if (block.getPreviousHash() != expectedPreviousHash) return false;
            else{
                expectedPreviousHash = block.getHash();
            }
        }

        return true;
    }

    public void addBlock(List<Transaction> transactions){
        if (!isValid()) throw new IllegalStateException("blockchain is not valid");
        checkTransactions(transactions);
        int prevHash;
        if (blocks.isEmpty()) prevHash = 0;
        else prevHash = blocks.getLast().getHash();
        blocks.addLast(new Block(transactions, prevHash));
    }

    private void checkTransactions(List<Transaction> transactions){
        Map<String, Integer> balanceMap = new HashMap<>();
        transactions.forEach(transaction -> {
            balanceMap.computeIfAbsent(transaction.sender(), this::getBalance);
            balanceMap.computeIfAbsent(transaction.receiver(), this::getBalance);
        });

        for (Transaction transaction : transactions){
            if (!Objects.equals(transaction.sender(), "SYSTEM")
                    && balanceMap.get(transaction.sender()) < transaction.amount()) {
                throw new IllegalArgumentException("Недостаточно средств у отправителя: " + transaction.sender());
            }
            balanceMap.put(transaction.sender(), balanceMap.get(transaction.sender()) - transaction.amount());
            balanceMap.put(transaction.receiver(), balanceMap.get(transaction.receiver()) + transaction.amount());
        }
    }

    public int getBalance(String name) {
        int balance = 0;

        for (Block block : blocks) {
            for (Transaction transaction : block.getTransactions()) {
                if (Objects.equals(transaction.sender(), name)) {
                    balance -= transaction.amount();
                }
                if (Objects.equals(transaction.receiver(), name)) {
                    balance += transaction.amount();
                }
            }
        }

        return balance;
    }
}
