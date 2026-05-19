package net.engineeringdigest.journalApp.entity;

import lombok.Data;
import lombok.NonNull;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "users") //to map this to a collection which is present in DB
@Data
public class User {

    @Id //to map as a primary key (not necessary)
    private ObjectId id;
    @Indexed(unique = true) // usename will be unique as well as indexed will help to search faster
    @NonNull
    private String userName;
    @NonNull
    private String password;

    @DBRef //will sores the ref of the journalentries present in the JournalENtry // acting as a foreingn key
    private List<JournalEntry> journalEntries = new ArrayList<>();

}
