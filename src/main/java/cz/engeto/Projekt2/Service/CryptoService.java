package cz.engeto.Projekt2.Service;

import cz.engeto.Projekt2.Controller.CryptoController;
import cz.engeto.Projekt2.Exception.CryptoException;
import cz.engeto.Projekt2.Model.Crypto;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CryptoService {
    private CryptoController cryptoController = new CryptoController();

    @PostMapping("cryptos")
    public String addCrypto(@Valid @RequestBody Crypto crypto)
    {
        try{
            cryptoController.addCrypto(crypto);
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
            cryptoController.addCrypto(crypto);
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
        return cryptoController.getCryptoArray();
    }

    @GetMapping("cryptos")
    public void sortCryptos(@RequestParam String search)
    {
        switch(search){
            case "price":
                cryptoController.sortByPrice();
                break;
            case "name":
                cryptoController.sortByName();
                break;
            case "quantity":
                cryptoController.sortByQuantity();
                break;
        }
        getAllCryptos();
    }

    @GetMapping("cryptos/{id}")
    public Crypto getCrypto(@PathVariable int id)
    {
        Crypto crypto = cryptoController.getCryptoArray().stream().filter(x->x.getId().equals(id)).findFirst().orElse(null);
        return crypto;
    }


}
