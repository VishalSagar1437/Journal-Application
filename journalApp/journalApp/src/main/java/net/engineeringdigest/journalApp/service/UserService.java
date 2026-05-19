package net.engineeringdigest.journalApp.service;

import net.engineeringdigest.journalApp.entity.JournalEntry;
import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.repository.JournalEntryRepository;
import net.engineeringdigest.journalApp.repository.UserRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class UserService {

    @Autowired
    private UserRepository userRepository;          //dependency injection --> inejcting this repo into this class
    //
    public void saveEntry(User user){

        userRepository.save(user); //this save func is coming from mongoRepo
    }
     public List<User> getAll(){
        return userRepository.findAll();
     }
     public Optional<User> findById(ObjectId id){
        return userRepository.findById(id);
     }
     public void deleteById(ObjectId id){
         userRepository.deleteById(id);
     }
}







//we write business login in service Class
//      controller --> service --> repository