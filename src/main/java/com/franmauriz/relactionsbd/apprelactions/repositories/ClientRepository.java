package com.franmauriz.relactionsbd.apprelactions.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.franmauriz.relactionsbd.apprelactions.entities.Client;

public interface ClientRepository extends CrudRepository<Client,Long>{

    @Query("select c from Client c join fetch c.addresses")
    Optional<Client> findOne(Long id);
}
