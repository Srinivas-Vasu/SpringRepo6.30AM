package com.nareshit.ticket.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nareshit.ticket.entity.Ticket;


/*
 * @Repository is the annotation which will be implemented the code which will connect to the database
 * where developer will write connection string,username,password 
 * @Repository ==> This will scan configuration file and reads the connection string , username,password and connects the database
 * connection object is prepared by the framework only
 * 
 */
@Repository 

public interface TicketDao extends JpaRepository<Ticket, Integer>{
	
	//In this class we will write APIS  which will insert,update,delete,retrieve the data from the table
	
	//insert api ==> CREAT OPERATION ==> save api
	
	//update api ==> UPDATE OPERATION ==> save api
	
	//delete api ==> DELETE OPERATION ==> deletebyId
	
	//retrieve api ==> select query ==> findAll, findById()
	
	//JPARepository has all the CRUD apis create(insert), read(select) , update (update), delete (delete)
	
	//First Paramter ==> Entity Class Name , Second Paramter ==> 

}
