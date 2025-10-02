package com.nextu.fileshare.Entities;

import com.nextu.fileshare.Enum.FileType;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name ="file")
@Data
public class File {

    @Id
    @GeneratedValue
    private Long id;
    private String name;
    private FileType format;

    @ManyToOne
    @JoinColumn(name = "sharing_id")
    private Sharing sharing;

    public File(){}

    public File(String name, String format, User user) {
        try{
            this.format = FileType.valueOf(format);
        }catch (IllegalArgumentException e){
            throw new IllegalArgumentException("Le type de fichier est invalide. Les formats acceptés sont : PDF, XLXS, DOC, DOCX, XLS, MP3, MP4.");
        }
        this.name = name;
        if (user != null) {
            this.sharing = new Sharing(user, this, new java.util.Date());
        }
    }

    public void setFormat(String format) {
        try {
            this.format = FileType.valueOf(format);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Le type de fichier est invalide. Les formats acceptés sont : PDF, XLXS, DOC, DOCX, XLS, MP3, MP4.");
        }
    }
}
