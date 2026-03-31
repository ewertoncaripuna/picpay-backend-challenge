package dev.picpay.app.domain.repository;

import dev.picpay.app.domain.entity.Transfer;

public interface TransferRepository {

    Transfer save( Transfer transfer);

}
