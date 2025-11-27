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

    public void updateCrypto(Crypto crypto)
    {
        Crypto toUpdate = cryptoArray.stream().filter(r->r.getId().equals(crypto.getId())).findFirst().orElse(null);
        if(toUpdate.equals(null))
        {
            throw new CryptoException("Kryptoměna se zadaným ID není na seznamu. ID: " + crypto.getId());
        }
        else
        {
            toUpdate = crypto;
        }
    }
    public List<Crypto> sortCrypto(String sort)
    {        switch(sort){
        case "price":
            cryptoArray.sort(Comparator.comparing(Crypto::getPrice));
            break;
        case "name":
            cryptoArray.sort(Comparator.comparing(Crypto::getPrice));
            break;
        case "quantity":
            cryptoArray.sort(Comparator.comparing(Crypto::getQuantity));
            break;
    }
    return cryptoArray;

    }
    public void sortByPrice()
    {
        cryptoArray.sort(Comparator.comparing(Crypto::getPrice));
    }
    public void sortByName()
    {
        cryptoArray.sort(Comparator.comparing(Crypto::getName));
    }
    public void sortByQuantity()
    {
        cryptoArray.sort(Comparator.comparing(Crypto::getQuantity));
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


}


