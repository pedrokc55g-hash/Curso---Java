package springfirst.springfirst.main.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Objects;


@RestController
@RequestMapping("/first-route")
public class FirstController {
    @GetMapping("/first-method/{id}")
    public String firstMethod(@PathVariable String id) {
        return  "the param is: " + id;
    }

    @GetMapping("/query-params-method")
    public String queryParamsMethod(@RequestParam String id) {
        return  "the query param is: " + id;
    }

    @PostMapping("/query-body-method")
    public String bodyParamsMethod(@RequestBody User user) {
        return  "the body param is: " + user.userName();
    }

    @PostMapping("/query-header-method")
    public String methodWithHeaders(@RequestHeader("name") String name) {
        return  "the header is: " + name;
    }

    @PostMapping("/query-header-list-method")
    public String methodWithHeaders(@RequestHeader Map<String, String> headers) {
        return  "the header list is: " + headers.entrySet();
    }

    @GetMapping("/response-entity/{id}")
    public ResponseEntity<Object> methodWithResponseEntity(@PathVariable String id) {

        if(!Objects.equals(id, "5")) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erro");
        }

        return ResponseEntity.status(HttpStatus.OK).body("Id correto");
    }

    record User(String userName) {}

}
