package br.com.stomach.Sincere.services.interfaces;

import java.util.List;

import br.com.stomach.Sincere.models.Artless;

public interface IArtlessService {

    public List<Artless> GetAll();
    public void Create(Artless doc);

}
