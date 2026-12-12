package com.parking.parkinglot.ejb;

import com.parking.parkinglot.common.CarDto;
import com.parking.parkinglot.common.UserDto;
import com.parking.parkinglot.entities.Car;
import com.parking.parkinglot.entities.User;
import com.parking.parkinglot.entities.UserGroup;
import jakarta.ejb.EJBException;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.logging.Logger;

@Stateless
public class UsersBean {
    private static final Logger LOG = Logger.getLogger(UsersBean.class.getName());

    @PersistenceContext
    EntityManager entityManager;

    @Inject
    PasswordBean passwordBean;

    public List<UserDto> findAllUsers () {
        LOG.info("findAllUsers");
        try {
            TypedQuery<User> typedQuery = entityManager.createQuery("SELECT u FROM User u", User.class);
            List<User> users = typedQuery.getResultList();
            return copyUsersToDto(users);
        }
        catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    private List<UserDto> copyUsersToDto(List<User> users) {
        List<UserDto> userDtos = new ArrayList<>();
        for (User currentUser : users) {
            Long currentId = currentUser.getId();
            String currentPassword = currentUser.getPassword();
            String currentEmail = currentUser.getEmail();
            String currentUsername = currentUser.getUsername();
            userDtos.add(new UserDto(currentId, currentPassword, currentEmail, currentUsername));
        }
        return userDtos;
    }

    public void createUser(String username, String email, String password, Collection<String> groups) {
        LOG.info("createUser");
        User newUser = new User();
        newUser.setUsername(username);
        newUser.setEmail(email);
        newUser.setPassword(passwordBean.convertToSha256(password));
        entityManager.persist(newUser);
        assignGroupsToUser(username, groups);
    }
    private void assignGroupsToUser(String username, Collection<String> groups) {
        LOG.info("assignGroupsToUser");
        for (String group : groups) {
            UserGroup userGroup = new UserGroup();
            userGroup.setUsername(username);
            userGroup.setUserGroup(group);
            entityManager.persist(userGroup);
        }
    }
    public Collection<String> findUsernamesByUserIds(Collection<Long> userIds) {
        List<String> usernames = entityManager
                        .createQuery("SELECT u.username FROM User u WHERE u.id IN :userIds", String.class)
                        .setParameter("userIds", userIds)
                        .getResultList();
        return usernames;
    }


    public void updateUser(Long userId, String username, String email, String password, Collection<String> groups) {
        LOG.info("updateUser");
        User user = entityManager.find(User.class, userId);
        String oldUsername = user.getUsername();
        user.setUsername(username);
        user.setEmail(email);

        if(password != null && !password.trim().isEmpty()) {
            user.setPassword(passwordBean.convertToSha256(password));
        }

        entityManager.createQuery("DELETE FROM UserGroup ug WHERE ug.username = :username")
                .setParameter("username", oldUsername)
                .executeUpdate();
        assignGroupsToUser(username, groups);
    }

    public UserDto findUserById(Long userId) {
        LOG.info("findUserById");
        User user = entityManager.find(User.class, userId);
        return new UserDto(user.getId(), user.getPassword(), user.getEmail(), user.getUsername());
    }

    public List<String> findUserGroupsByUsername(String username) {
        LOG.info("findUserGroupsByUsername");
        return entityManager
                .createQuery("SELECT ug.userGroup FROM UserGroup ug WHERE ug.username = :username", String.class)
                .setParameter("username", username)
                .getResultList();
    }
}
