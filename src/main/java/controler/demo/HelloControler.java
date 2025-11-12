package controler.demo;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class HelloControler {
	@RequestMapping("/hello")
   String Hello() {
       return "Hello World!!!";
   }
   
}
