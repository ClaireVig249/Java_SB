package com.nextu.fileshare.Entities;

import com.nextu.fileshare.Enum.FileType;
import com.nextu.fileshare.Exceptions.InvalidFormatException;
import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Table(name="sharing")
@Data
public class Sharing {

    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "file_id")
    private File file;

    private Date dateOfSharing;

    public Sharing() {}

    public Sharing(User user, File file, Date dateOfSharing) {
        try{
            FileType format = file.getFormat();
        }catch (InvalidFormatException e){
            throw new InvalidFormatException("Le type de fichier est invalide. Les formats acceptés sont : PDF, XLXS, DOC, DOCX, XLS, MP3, MP4.");
        }
        this.user = user;
        this.dateOfSharing = dateOfSharing;
    }
}
