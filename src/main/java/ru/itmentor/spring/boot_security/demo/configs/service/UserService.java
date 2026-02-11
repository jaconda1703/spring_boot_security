package ru.itmentor.spring.boot_security.demo.configs.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;
import ru.itmentor.spring.boot_security.demo.configs.repository.RoleRepository;
import ru.itmentor.spring.boot_security.demo.configs.dao.Dao;
import org.springframework.stereotype.Service;
import ru.itmentor.spring.boot_security.demo.configs.model.Role;
import ru.itmentor.spring.boot_security.demo.configs.model.User;


import java.util.HashSet;
import java.util.List;
import java.util.Set;


@Transactional
@Service
public class UserService {

    private final Dao dao;
    private final RoleRepository roleRepo;
    private final PasswordEncoder passwordEncoder;

    public UserService(Dao userDao,RoleRepository roleRepo, PasswordEncoder passwordEncoder ){
        this.dao = userDao;
        this.roleRepo = roleRepo;
        this.passwordEncoder = passwordEncoder;
    }

    public void delete(Long id){
        dao.delete(id);
    }

    @Transactional(readOnly = true)
    public User findById(Long id){
        return dao.findById(id);
    }

    @Transactional(readOnly = true)
    public List<User> findAll(){
        return dao.findAll();
    }

    public void saveWithRoles(User user, List<Long> roleIds){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        Set<Role> roles;

        if(roleIds == null || roleIds.isEmpty()){
            Role userRole = roleRepo.findByName("ROLE_USER")
                    .orElseThrow();
            roles = Set.of(userRole);
        } else {
            roles = new HashSet<>(roleRepo.findAllById(roleIds));
        }

        user.setRoles(roles);
        dao.save(user);
    }

    public void updateWithRoles( User user, List<Long> roleIds){
        User existing = dao.findById(user.getId());

        existing.setName(user.getName());
        existing.setLastname(user.getLastname());
        existing.setAge(user.getAge());
        existing.setUsername(user.getUsername());

        if (user.getPassword() != null && !user.getPassword().isBlank()) {
            existing.setPassword(passwordEncoder.encode(user.getPassword()));
        }

        Set<Role> roles = new HashSet<>(roleRepo.findAllById(roleIds == null ? List.of() : roleIds));
        existing.setRoles(roles);

        dao.update(existing);
    }

    @Transactional(readOnly = true)
    public List<Role> findAllRoles() {
        return roleRepo.findAll();
    }

    @Transactional(readOnly = true)
    public User findByUsername(String username) {
        return dao.findByUsername(username);
    }


}