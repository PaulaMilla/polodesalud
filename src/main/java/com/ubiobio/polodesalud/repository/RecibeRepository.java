package com.ubiobio.polodesalud.repository;
import com.ubiobio.polodesalud.model.Recibe;
import com.ubiobio.polodesalud.model.ClienteNoticiaId;
import org.springframework.data.repository.CrudRepository;

public interface RecibeRepository extends CrudRepository<Recibe, ClienteNoticiaId> {
}


