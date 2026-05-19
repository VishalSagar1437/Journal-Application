package net.engineeringdigest.journalApp.entity;

import lombok.Data;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.Date;

@Document(collection = "journal_entries") //to map this to a collection which is present in DB
@Data
public class JournalEntry {

    @Id //to map as a primary key (not necessary)
    private ObjectId id;
    @NonNull
    private String title;

    private String content;

    private LocalDateTime date;


}
