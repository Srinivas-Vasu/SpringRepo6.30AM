package com.nareshit.ticket.entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/*
 * @Entity => At run time this will create database table with class name as table name
 * @Table ==> This is optional and only used to customize the table name
 */

@Entity
@Table(name="tbl_ticket")  //Table will be created with table name as tbl_ticket 
public class Ticket {
	
	
	/*
	 * 
	 * AUTO ==> JPA will create a database sequence and this value will be incremented every time during insert and
	 * considered as generated value 
	 */
	@Id //This will be creating primary Key
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name="ticket_id")
	private Integer ticketId;

	
	//By default every property will be table column ==> Property Name will be Column Name
	
	@Column(name="passenger_name")  //@Column customizes column name ==> passenger_name will be created
	private String passengerName;  //In database it will passengerName varchar()
	
	@Column(name="source_station")
	private String sourceStation;
	
	@Column(name="dest_station")
	private String destinationStation;
	
	@Column(name="travel_date")
	private Date travelDate;
	
	@Column(name="passenger_email")
	private String email;

	public Integer getTicketId() {
		return ticketId;
	}

	public void setTicketId(Integer ticketId) {
		this.ticketId = ticketId;
	}

	public String getPassengerName() {
		return passengerName;
	}

	public void setPassengerName(String passengerName) {
		this.passengerName = passengerName;
	}

	public String getSourceStation() {
		return sourceStation;
	}

	public void setSourceStation(String sourceStation) {
		this.sourceStation = sourceStation;
	}

	public String getDestinationStation() {
		return destinationStation;
	}

	public void setDestinationStation(String destinationStation) {
		this.destinationStation = destinationStation;
	}

	public Date getTravelDate() {
		return travelDate;
	}

	public void setTravelDate(Date travelDate) {
		this.travelDate = travelDate;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Ticket(String passengerName, String sourceStation, String destinationStation, String email) {
		super();
		this.passengerName = passengerName;
		this.sourceStation = sourceStation;
		this.destinationStation = destinationStation;
		this.email = email;
		this.travelDate=new Date();
	}
	
	
	public Ticket() {}

	@Override
	public String toString() {
		return "Ticket [ticketId=" + ticketId + ", passengerName=" + passengerName + ", sourceStation=" + sourceStation
				+ ", destinationStation=" + destinationStation + ", travelDate=" + travelDate + ", email=" + email
				+ "]";
	}
	
	
	
	
	
	
	
	
	
	
	
}
