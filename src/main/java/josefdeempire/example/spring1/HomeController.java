package josefdeempire.example.spring1;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {
    @RequestMapping("/")
    public String home() {
        return "home.html";
    }
    @GetMapping("/index")
    public String index(){
        return "index.html";
    }
}
