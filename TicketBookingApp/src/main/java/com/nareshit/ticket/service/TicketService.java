package com.nareshit.ticket.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nareshit.ticket.dao.TicketDao;
import com.nareshit.ticket.entity.Ticket;

@Service

/*
 * 
 * Service mostly with business logic. Transaction Management,Logging,KAFKA/RABITMQ communcations
 */
public class TicketService {

	@Autowired
	private TicketDao ticketDao;
	
	
	/*
	 * TicketDao obj=new TicketDao();
	 * 
	 * TickServicclass implements TicketDao ==> And Override all the methods
	 * and you can create object for TickServicclass
	 */
	
	//Create Ticket
	public Ticket createTicket(Ticket inputObj) {
		return ticketDao.save(inputObj);
		
		//save ==> insert into tbl_ticket values (inputObj.getPasse, inputObj.getsource....);
		//save is used for both insert and update operation
		//if inputobj.ticketId == null ==> Insert Operation
		//if inputObj.ticketId !=null and exists in the data ==> Update Operation
		
	}
	
	
	
	
	//Get All Tickets
	
	public Iterable<Ticket> getAllTickets(){
		return ticketDao.findAll();
		//findAll ==> select * from tbl_ticket ==> Resultset will be converted into Iterable<Ticket>
	}
	
	
	//Get Individual Ticket
	
	public Ticket getTicket(Integer ticketId) {
		return ticketDao.findById(ticketId).
											orElse(new Ticket());
				
				//ticketId ==> select * from tbl_ticket where ticket_id=ticketId 
				//ResultSet will be converted into Ticket
	}
	
	
	//Update Ticket
	public Ticket updateTicket(Integer ticketId,String newEmail) {
		Ticket dbObj=getTicket(ticketId); //Retrive Individual Record
		if(dbObj.getEmail()!=null) {  //Check we have object?
			dbObj.setEmail(newEmail);   //Set New Value to the object
			return ticketDao.save(dbObj); //update tbl_ticket set email=newEmail where ticket_id=ticketId
		}
		return new Ticket();
	}
	
	//Delete Ticket
	public void deleteTicket(Integer ticketId) {
		ticketDao.deleteById(ticketId);
		//deleteById==> delete from tbl_ticket where ticket_id=ticketId
	}

}
