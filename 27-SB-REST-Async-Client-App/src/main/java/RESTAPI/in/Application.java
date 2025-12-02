package RESTAPI.in;

import RESTAPI.in.service.MakeMyTripService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Application {

    private final MakeMyTripService makeMyTripService;

    Application(MakeMyTripService makeMyTripService) {
        this.makeMyTripService = makeMyTripService;
    }

	public static void main(String[] args) 
	{
		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);

		MakeMyTripService bean = context.getBean(MakeMyTripService.class);

		//bean.getTicketInfoSync("161");
		bean.getTicketAsync("161");
	}

}
