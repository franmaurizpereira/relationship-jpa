package com.franmauriz.relactionsbd.apprelactions.repositories;

import org.springframework.data.repository.CrudRepository;

import com.franmauriz.relactionsbd.apprelactions.entities.Invoice;

public interface InvoiceRepository extends CrudRepository<Invoice,Long>{

}
