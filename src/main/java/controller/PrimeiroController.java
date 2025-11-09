package controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/primeiro")
public class PrimeiroController {

    // Path Params
    @GetMapping("/get/{id}")
    public String metodoSemQuery(@PathVariable String id){
        return "Resposta do método sem query é: " + id;
    }

    // Query param: ter um query param específico
    @GetMapping("/get2")
    public String metodoComQueryParams(@RequestParam String nome){ // tem que fornecer um ?nome=algo na rota para funcionar
        return "O query nome é: " + nome;
    }

    // pegar todos os query params
    @GetMapping("/get3")
    public String metodoComMuitosQueryParams(@RequestParam Map<String, String> allParams){
        return "Todos os query params são: " + allParams.entrySet();
    }

    // pegar o tudo do body
    @PostMapping("/post1")
    public String metodoComBodyParams(@RequestBody String body){
        return "O body do método post é: " + body;
    }

    // Pegando um elemento do body -> esse body tem o atributo username
    @PostMapping("/post2")
    public String metodoComBodyParams2(@RequestBody Usuario body){
        return "O username do método post é: " + body.username();
    }

    // Header Param
    @PostMapping("/post3")                          // key           value
    public String metodoComHeaderParam(@RequestHeader("name") String value){
        return "Header param name é: " + value;
    }

    // Lista de header params
    @PostMapping("/post4")                          // key           value
    public String metodoComHeaderParams(@RequestHeader Map<String, String> allHeaders){
        return "Meus headers são: " + allHeaders.entrySet();
    }

    // Response Entity -> resposta para Java. Achei que lembra o express...
    @GetMapping("/responseEntity/{id}")
    public ResponseEntity<Object> metodoResponseEntity(@PathVariable Long id) {
        var usuario = new Usuario("Pedro Sodré");

        if (id > 5) {
            return ResponseEntity.status(HttpStatus.OK).body(usuario);
        }
        return ResponseEntity.badRequest().body("Número menor ou igual a 5.");
    }

    // Criando uma classe com username sem get e set
    record Usuario(String username) {}
}
