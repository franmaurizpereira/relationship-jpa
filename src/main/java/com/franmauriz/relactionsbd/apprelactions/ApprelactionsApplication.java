package com.franmauriz.relactionsbd.apprelactions;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.Transactional;

import com.franmauriz.relactionsbd.apprelactions.entities.Address;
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
		onetomany();
		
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

	@Transactional
	public void onetomany(){
		Client client = new Client("Tails","The fox");

		Address address1 = new Address("Street False",123);
		Address address2 = new Address("Street Real",67);
		client.getAddresses().add(address1);
		client.getAddresses().add(address2);
		Client clientLog = clientRepo.save(client);
		System.out.println(clientLog);
	}
}
