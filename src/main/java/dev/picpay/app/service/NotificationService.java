package dev.picpay.app.service;

import dev.picpay.app.entity.Transfer;

public interface NotificationService {

    void notifyTransfer(Transfer transfer);

}