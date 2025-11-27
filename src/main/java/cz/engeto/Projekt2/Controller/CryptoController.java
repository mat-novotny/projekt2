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
            cryptoService.addCrypto(crypto);
            return "Kryptoměna úspěšně aktualizována";
        }
        catch(CryptoException e)
        {
            return "Chyba při aktualizaci kryptoměny: " + e.getMessage();
        }
    }

    @GetMapping("cryptos")
    public List<Crypto> getAllCryptos()
    {
        return cryptoService.getCryptoArray();
    }

    @GetMapping("cryptos")
    public void sortCryptos(@RequestParam String sort)
    {
        cryptoService.sortCrypto(sort);
        getAllCryptos();
    }

    @GetMapping("cryptos/{id}")
    public Crypto getCrypto(@PathVariable int id)
    {
        Crypto crypto = cryptoService.getCryptoFromID(id);
        return crypto;
    }


}
