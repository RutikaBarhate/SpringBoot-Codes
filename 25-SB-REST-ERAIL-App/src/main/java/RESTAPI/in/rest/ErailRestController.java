package RESTAPI.in.rest;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import RESTAPI.in.request.Passenger;
import RESTAPI.in.responce.Ticket;

@RestController
public class ErailRestController 
{
	private Map<Integer, Ticket> tickets = new HashMap<>();
	private int ticketId = 100;
	 
	@PostMapping(
			value = "/ticket",
			consumes = {"application/xml" , "application/json"},
			produces = {"application/xml" , "application/json"}
			)
	public Ticket bookTicket(@RequestBody Passenger passenger)
	{
		Ticket t = new Ticket();
		t.setTicketId(101);
		t.setFrom(passenger.getFrom());
		t.setTo(passenger.getTo());
		t.setTicketstatus("CONFIRMED");
		t.setTrainNum(passenger.getTrainNum());
		t.setTicketcost("1500.00 INR");
		
		tickets.put(ticketId, t);
		
		ticketId ++;
		
		return t;
	}
	
	@GetMapping(
			value="/ticket/{ticketId}",
			produces = {"application/xml", "application/json"}
	)
	public Ticket geTicket(@PathVariable Integer ticketId)
	{
		System.out.println(tickets);
		if (tickets.containsKey(ticketId)) {
			return tickets.get(ticketId);
		}
		
		return null;
	}
}
