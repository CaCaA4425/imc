package br.com.senac.api.controllers;

import br.com.senac.api.dtos.ImcResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/imc")
@CrossOrigin
public class ImcController {

@GetMapping("/calcular")
    public ResponseEntity<ImcResponse> calcularImc(@RequestParam double peso, @RequestParam double altura){

        double imc = peso / (altura*altura);

        ImcResponse retorno = new ImcResponse();
        retorno.setImc(peso/(altura*altura));

        if(imc<18.5 ){
            retorno.setClassificacao("Abaixo do peso");
        } else if (retorno.getImc()>=18.5 && retorno.getImc()<=24.9) {
            retorno.setClassificacao("Peso normal");
        }else if (retorno.getImc()>=25 && retorno.getImc()<=29.9) {
            retorno.setClassificacao("Sobrepeso");
        }else if (retorno.getImc()>=30 && retorno.getImc()<=34.9) {
            retorno.setClassificacao("Obesidade grau 1");
        }else if (retorno.getImc()>=35 && retorno.getImc()<=39.9) {
            retorno.setClassificacao("Obesidade grau 2 (severa)");
        } else{
            retorno.setClassificacao("Obesidade grau 3 (morbida)");
        }
        return ResponseEntity.ok(retorno);
}

}
