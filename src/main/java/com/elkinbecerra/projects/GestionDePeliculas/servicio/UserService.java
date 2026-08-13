package com.elkinbecerra.projects.GestionDePeliculas.servicio;

import com.elkinbecerra.projects.GestionDePeliculas.entidad.User;
import java.util.List;

public interface UserService {
    
    List<User> findAll();
    
    List<User> findAllByName(String name);
    
    User findOneByUserName(String userName);
    
    User saveOne(User user);
    
    User updateOneByUserName(String userName, User user);
    
    void deleteOneByUserName(String userName);
}
