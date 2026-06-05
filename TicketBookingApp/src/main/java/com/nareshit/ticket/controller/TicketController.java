package com.nareshit.ticket.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nareshit.ticket.entity.Ticket;
import com.nareshit.ticket.service.TicketService;

@RestController
@RequestMapping(value="/tickets")
//http://localhost:8080/tickets ==> TicketController obj=ioc.getTicketController();
public class TicketController {
	
	//Need to invoke Service APIS
	
	@Autowired
	private TicketService ticketService;
	
	/*
	 * 
	 * 
	 * JAX RS Framework==> Java API for RestServices
	 * JAX WS          ==> For SOAP Services
	 * JAX RS Communication will happen through JSON Object
	 *         JSON object =={
	 *         						"key":"value"
	 *                       }
	 *                       
	 * Spring Boot Implementation for JAX RS
	 *    1) JACKSON Library for Marshalling and UnMarshalling 
	 *                    Marshalling ==> Java to JSON
	 *                    UnMarshalling ==> JSON to Java
	 *    2) REST API ==> @Get     ==> Get Call   ==> @Get+@RequestMapping      ==>    @GetMapping
	 *                ==> @Post    ==> Create Call ==> @Post+@RequestMapping    ==>    @PostMapping
	 *                ==> @Put     ==> Update Call ==> @Put+ @RequestMapping    ==>    @PutMapping
	 *                ==> @Delete  ==> Delete Call ==> @Delete+@RequestMapping  ==>    @DeleteMapping
	 *   3) Default Response Object created by Framework ==> 200 ==> OK
	 *                                                   ==> 500 ==> Internal Server Error
	 *                                                   ==> 400 ==> Not Found
	 *                                                   ==> 403 ==> Security Problem (Authentication/Authorization)
	 */
	@RequestMapping(value="/create")
	//http://localhost:8080/tickets/create
	public Ticket createTicket(Ticket inputObj) {
		return ticketService.createTicket(inputObj);
	}
	
	@RequestMapping(value="/all")
	//http://localhost:8080/tickets/all
	public Iterable<Ticket> getAllTickets(){
		return ticketService.getAllTickets();
	}

}
