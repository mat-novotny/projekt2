package cz.engeto.Projekt2.Service;

import cz.engeto.Projekt2.Exception.CryptoException;
import cz.engeto.Projekt2.Model.Crypto;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class CryptoService {
    private ArrayList<Crypto> cryptoArray = new ArrayList<>();
    public void addCrypto(Crypto crypto)
    {
        if(cryptoArray.stream().anyMatch(x->x.getId().equals(crypto.getId())))
        {
            throw new CryptoException("Zadané ID už patří jiné kryptoměně na seznamu. ID: " + crypto.getId());
        }
        else
        {
            cryptoArray.add(crypto);
        }
    }

    public void updateCrypto(Crypto crypto, int id)
    {
        Crypto toUpdate = cryptoArray.stream().filter(r->r.getId().equals(id)).findFirst().orElse(null);
        if(toUpdate.equals(null))
        {
            throw new CryptoException("Kryptoměna se zadaným ID není na seznamu. ID: " + crypto.getId());
        }
        else
        {
            toUpdate.setName(crypto.getName());
            toUpdate.setSymbol(crypto.getSymbol());
            toUpdate.setPrice(crypto.getPrice());
            toUpdate.setQuantity(crypto.getQuantity());
        }
    }
    public List<Crypto> sortCrypto(String sort)
    {        switch(sort){
        case "price":
            cryptoArray.sort(Comparator.comparing(Crypto::getPrice));
            break;
        case "name":
            cryptoArray.sort(Comparator.comparing(Crypto::getName));
            break;
        case "quantity":
            cryptoArray.sort(Comparator.comparing(Crypto::getQuantity));
            break;
    }
    return cryptoArray;

    }

    public ArrayList<Crypto> getCryptoArray()
    {
        return cryptoArray;
    }

    public Crypto getCryptoFromID(int id)
    {
        Crypto crypto = cryptoArray.stream().filter(x->x.getId().equals(id)).findFirst().orElse(null);
        return crypto;
    }

    public double getValue()
    {
        double value = 0;
        for(Crypto crypto: cryptoArray)
        {
            value += crypto.getQuantity()*crypto.getPrice();
        }
        return value;
    }
}


