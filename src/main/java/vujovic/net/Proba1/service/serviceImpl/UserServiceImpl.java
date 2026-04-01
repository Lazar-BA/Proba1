package vujovic.net.Proba1.service.serviceImpl;

import org.springframework.stereotype.Service;
import vujovic.net.Proba1.entity.User;
import vujovic.net.Proba1.exception.UserException;
import vujovic.net.Proba1.repository.UserRepo;
import vujovic.net.Proba1.service.UserService;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private UserRepo userRepo;

    public UserServiceImpl(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public User insertUser(User user) {
        return userRepo.save(user);
    }

    @Override
    public User updateUserById(User user, Long id) {

        User excistingUser=userRepo.findById(id).orElseThrow(()-> new UserException("User","id",id));

        excistingUser.setFirstName(user.getFirstName());
        excistingUser.setLastName(user.getLastName());
        excistingUser.setBirthYear(user.getBirthYear());
        excistingUser.setBirthMonth(user.getBirthMonth());
        excistingUser.setBirthDay(user.getBirthDay());
        excistingUser.setStatus(user.getStatus());
        excistingUser.setPhoneNum(user.getPhoneNum());
        excistingUser.setAddress(user.getAddress());

        return userRepo.save(excistingUser);

    }

    @Override
    public void deleteUserById(Long id) {

        userRepo.findById(id).orElseThrow(()-> new UserException("user","id",id));
        userRepo.deleteById(id);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    @Override
    public User getUserById(Long id) {
        return userRepo.findById(id).orElseThrow(()-> new UserException("User","id",id));
    }

}