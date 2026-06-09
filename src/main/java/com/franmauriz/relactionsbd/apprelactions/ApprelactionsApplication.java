package com.franmauriz.relactionsbd.apprelactions;

import java.util.Arrays;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.Transactional;

import com.franmauriz.relactionsbd.apprelactions.entities.Address;
import com.franmauriz.relactionsbd.apprelactions.entities.Client;
import com.franmauriz.relactionsbd.apprelactions.entities.Invoice;
import com.franmauriz.relactionsbd.apprelactions.repositories.AddressRepository;
import com.franmauriz.relactionsbd.apprelactions.repositories.ClientRepository;
import com.franmauriz.relactionsbd.apprelactions.repositories.InvoiceRepository;

@SpringBootApplication
public class ApprelactionsApplication implements CommandLineRunner{
	
	@Autowired
	private ClientRepository clientRepo;
	
	@Autowired
	private InvoiceRepository invoiceRepo;

	@Autowired
	private AddressRepository addressRepo;
	public static void main(String[] args) {
		SpringApplication.run(ApprelactionsApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		finddeleteaddress();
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

	@Transactional
	public void findclientonetomany(){
		Optional<Client> client = clientRepo.findById(1L);

		client.ifPresent( c -> {
			Address address1 = new Address("Street Jhon Week",666);
			Address address2 = new Address("Street Spiderman",33);
			c.setAddresses(Arrays.asList(address1,address2));
			Client clientLog = clientRepo.save(c);
			System.out.println(clientLog);
		});
		
	}

	@Transactional
	public void deleteaddress(){
		Client client = new Client("Spiro","Dragons");
		
		Address address1 = new Address("Street madriguera",122);
		Address address2 = new Address("Street House donust",125);

		client.setAddresses(Arrays.asList(address1,address2));
		Client cbd = clientRepo.save(client);
		System.out.println("-".repeat(40));
		System.out.println(cbd);
		System.out.println("-".repeat(40));
		
		Optional<Client> clientdelete = clientRepo.findById(3L);
		clientdelete.ifPresent(cl -> {
			cl.getAddresses().remove(address1);
			Client cbd2 = clientRepo.save(cl);
			System.out.println("*".repeat(40));
			System.out.println(cbd2);
			System.out.println("*".repeat(40));
		});
		
	}

	@Transactional
	public void finddeleteaddress(){
		Optional<Client> client = clientRepo.findById(2L);
		client.ifPresent(clie -> {
			Address address1 = new Address("Street Happy Hourse",88);
			Address address2 = new Address("Street Fast Car",63);
			clie.setAddresses(Arrays.asList(address1,address2));
			clientRepo.save(clie);
			System.out.println(clie);

			Optional<Client> clientAddress = clientRepo.findOne(2L);
			clientAddress.ifPresent(clien -> {
				clien.getAddresses().removeFirst();
				Client cc = clientRepo.save(clien);
				System.out.println(cc);
			});
		});

		
	}
}
