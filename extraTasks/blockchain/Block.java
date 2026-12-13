package blockchain;

import java.util.List;

public class Block {
    private final List<Transaction> transactions;
    private final int hash;
    private final int previousHash;

    public Block(List<Transaction> transactions, int previousHash){
        this.transactions = List.copyOf(transactions);
        this.previousHash = previousHash;
        this.hash = calculateHash();
    }

    public int getHash() {
        return hash;
    }

    public int calculateHash() {
        return 31 * transactions.hashCode() + 17 * previousHash;
    }

    public int getPreviousHash(){
        return previousHash;
    }

    public List<Transaction> getTransactions(){
        return transactions;
    }

}
