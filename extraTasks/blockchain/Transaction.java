package blockchain;

public record Transaction(String sender, String receiver, int amount) {
    public Transaction {
        if (sender == null || sender.isBlank()) {
            throw new IllegalArgumentException("Отправитель не указан");
        }

        if (receiver == null || receiver.isBlank()) {
            throw new IllegalArgumentException("Получатель не указан");
        }

        if (sender.equals(receiver)) {
            throw new IllegalArgumentException("Нельзя переводить самому себе");
        }

        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма должна быть больше нуля");
        }


    }
}
