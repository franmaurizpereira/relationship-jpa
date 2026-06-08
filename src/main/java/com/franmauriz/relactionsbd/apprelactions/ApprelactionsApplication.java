package com.franmauriz.relactionsbd.apprelactions;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.Transactional;

import com.franmauriz.relactionsbd.apprelactions.entities.Client;
import com.franmauriz.relactionsbd.apprelactions.entities.Invoice;
import com.franmauriz.relactionsbd.apprelactions.repositories.ClientRepository;
import com.franmauriz.relactionsbd.apprelactions.repositories.InvoiceRepository;

@SpringBootApplication
public class ApprelactionsApplication implements CommandLineRunner{
	
	@Autowired
	private ClientRepository clientRepo;
	
	@Autowired
	private InvoiceRepository invoiceRepo;
	public static void main(String[] args) {
		SpringApplication.run(ApprelactionsApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		manytoone();
		
	}

	@Transactional
	public void manytoone(){
		Client client = new Client("Cratos","Calvo");
		clientRepo.save(client);

		Invoice invoice = new Invoice("Compras de hachas gordas",200L);
		invoice.setClient(client);

		Invoice invoicebd = invoiceRepo.save(invoice);
		System.out.println(invoicebd);
	}

}
