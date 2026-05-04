package dev.picpay.app.event;

import dev.picpay.app.entity.Transfer;

public class TransferCreatedEvent {

    private final Transfer transfer;

    public TransferCreatedEvent(Transfer transfer) {
        this.transfer = transfer;
    }

    public Transfer getTransfer() {
        return transfer;
    }
}
