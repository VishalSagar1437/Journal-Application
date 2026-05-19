package net.engineeringdigest.journalApp.service;

import net.engineeringdigest.journalApp.entity.JournalEntry;
import net.engineeringdigest.journalApp.repository.JournalEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class JournalEntryService {

    @Autowired
    private  JournalEntryRepository journalEntryRepository;          //dependency injection --> inejcting this repo into this class
    //
    public void saveEntry(JournalEntry journalEntry){

        journalEntryRepository.save(journalEntry); //this save func is coming from mongoRepo
    }
     public List<JournalEntry> getAll(){
        return journalEntryRepository.findAll();
     }
     public Optional<JournalEntry> findById(ObjectId id){
        return journalEntryRepository.findById(id);
     }
     public void deleteById(ObjectId id){
         journalEntryRepository.deleteById(id);
     }
}







//we write business login in service Class
//      controller --> service --> repository