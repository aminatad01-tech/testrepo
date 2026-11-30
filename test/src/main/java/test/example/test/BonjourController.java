package test.example.test;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class BonjourController {

	@GetMapping("/bonjour")
	public Map<String, String> bonjour() {
		return Map.of("message", "Bonjour !");
	}
}
