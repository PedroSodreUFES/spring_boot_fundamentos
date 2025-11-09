package ioc_di;

import org.springframework.stereotype.Service;

@Service
public class MeuComponent {

    public String chamarMeuComponente(){
        return "Chamando meu componente com injeção de dependência do Spring com instanciação automática!";
    }
}
