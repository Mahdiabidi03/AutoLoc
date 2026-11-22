package tn.esprit.AutoLoc.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.AutoLoc.domain.Vehicule;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {
    List<Vehicule> findByMaintenancesIdMaintenance(Long idMaintenance);
}
