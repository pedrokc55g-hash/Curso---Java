package springfirst.springfirst.main.ioc_di;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/component")
public class MyComponentController {

    @Autowired
    MyComponent myComponent;

    @GetMapping("/")
    public String executeComponent() {
        return myComponent.executeComponent();
    }
}
