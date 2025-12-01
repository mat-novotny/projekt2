package cz.engeto.Projekt2.Controller;

import cz.engeto.Projekt2.Service.CryptoService;
import cz.engeto.Projekt2.Exception.CryptoException;
import cz.engeto.Projekt2.Model.Crypto;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CryptoController {
    private final CryptoService cryptoService = new CryptoService();

    @PostMapping("cryptos")
    public String addCrypto(@Valid @RequestBody Crypto crypto)
    {
        try{
            cryptoService.addCrypto(crypto);
            return "Kryptoměna úspěšně vložena";
        }
            catch(CryptoException e)
            {
                return "Chyba při vkládání kryptoměny: " + e.getMessage();
            }
    }

    @PutMapping("cryptos/{id}")
    public String updateCrypto(@Valid @RequestBody Crypto crypto, @PathVariable int id)
    {
        try{
            cryptoService.updateCrypto(crypto,id);
            return "Kryptoměna úspěšně aktualizována";
        }
        catch(CryptoException e)
        {
            return "Chyba při aktualizaci kryptoměny: " + e.getMessage();
        }
    }

    @GetMapping("cryptos")
    public List<Crypto> getAllCryptos(@RequestParam(required = false) String sort)
    {
        if(sort!=null)
        {
            cryptoService.sortCrypto(sort);
        }
        return cryptoService.getCryptoArray();
    }

    @GetMapping("cryptos/{id}")
    public Crypto getCrypto(@PathVariable int id)
    {
        Crypto crypto = cryptoService.getCryptoFromID(id);
        return crypto;
    }
    @GetMapping("portfolio-value")
    public double getValue()
    {
        return cryptoService.getValue();
    }


}
