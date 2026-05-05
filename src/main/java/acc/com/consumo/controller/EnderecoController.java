package acc.com.consumo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import acc.com.consumo.interfaces.CepService;
import acc.com.consumo.model.Endereco;
import acc.com.consumo.repository.EnderecoRepository;

@RestController
public class EnderecoController {

    @Autowired
    private CepService cepService;

    @Autowired
    private EnderecoRepository repository;

    @GetMapping("/consulta/{cep}")
    public Endereco consultarESalvar(@PathVariable String cep) {

        Endereco endereco = cepService.buscaEnderecoPorCep(cep);

        // ESTA LINHA É A QUE ESCREVE NO BANCO:
        return repository.save(endereco);
    }
}