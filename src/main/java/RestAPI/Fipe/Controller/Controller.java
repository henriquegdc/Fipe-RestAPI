package RestAPI.Fipe.Controller;


import RestAPI.Fipe.Service.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    Service service = new Service();

    @GetMapping("/marcas")
    public String consultarMarcas() {
        return service.consultarMarcas();
    }

    @GetMapping("/modelos/{marca}")
    public String consultarModelos(@PathVariable("marca") int marca) {
        return service.consultarModelo(marca);
    }

    @GetMapping("/anos/{marca}/{modelo}")
    public String consultarAnos(@PathVariable("marca") int marca, @PathVariable("modelo") int modelo) {
        return service.consultarAno(marca, modelo);
    }

    @GetMapping("/valor/{marca}/{modelo}/{ano}")
    public String consultarValor(@PathVariable ("marca") int marca, @PathVariable("modelo") int modelo, @PathVariable("ano") String ano) {
        return service.consultarValor(marca,modelo, ano);
    }


}
