package RESTAPI.in.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import RESTAPI.in.request.passenger;
import RESTAPI.in.responce.Ticket;
import RESTAPI.in.service.MakeMyTripService;

@Controller
public class MakeMyTrip 
{
	@Autowired
	private MakeMyTripService service;
	
	@GetMapping("/")
	public String index()
	{
		return "index";
	}
	
	@GetMapping("/search")
	public String searchPage() {
		return "search";
	}
	
	@GetMapping("/searchTicket")
	public String searchTicket(@RequestParam("ticketId") String ticketId, Model model) {
		Ticket ticketInfo = service.getTicketInfo(ticketId);
		model.addAttribute("ticket", ticketInfo);
		return "search";
	}
	
	@PostMapping("/bookTicket")
	public String bookTicket(passenger request, Model model)
	{ 
			Ticket ticketInfo = service.processTicketBooking(request);
			model.addAttribute("ticket", ticketInfo);
			return "success";
	}
}
