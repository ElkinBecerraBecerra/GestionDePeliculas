package com.elkinbecerra.projects.GestionDePeliculas.servicio;

import com.elkinbecerra.projects.GestionDePeliculas.entidad.User;
import com.elkinbecerra.projects.GestionDePeliculas.exception.ObjectNotFoundException;
import com.elkinbecerra.projects.GestionDePeliculas.repositorio.UserRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public List<User> findAllByName(String name) {
        return userRepository.findByNameContaining(name);
    }

    @Override
    public User findOneByUserName(String userName) {
        return userRepository.findByUserName(userName)
                .orElseThrow(() -> new ObjectNotFoundException("[User: " + userName + "]"));
    }

    @Override
    public User saveOne(User user) {
        return userRepository.save(user);
    }

    @Override
    public User updateOneByUserName(String userName, User user) {
        User oldUser = this.findOneByUserName(userName);
        oldUser.setName(user.getName());
        oldUser.setPassword(user.getPassword());

        return userRepository.save(oldUser);
    }

    @Override
    @Transactional
    public void deleteOneByUserName(String userName) {
        if(userRepository.deleteByUserName(userName)!=1){
            throw new ObjectNotFoundException("[User: " + userName + "]");
        }
    }  
}
