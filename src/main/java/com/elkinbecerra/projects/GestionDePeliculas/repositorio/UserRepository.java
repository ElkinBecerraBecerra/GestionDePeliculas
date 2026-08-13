package com.elkinbecerra.projects.GestionDePeliculas.repositorio;

import com.elkinbecerra.projects.GestionDePeliculas.entidad.User;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long>{
    
    List<User> findByNameContaining(String name);
    
    Optional<User> findByUserName(String userName);
    
    int deleteByUserName(String userName);
}
