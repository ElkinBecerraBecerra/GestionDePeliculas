package com.elkinbecerra.projects.GestionDePeliculas.entidad;

import com.elkinbecerra.projects.GestionDePeliculas.util.MovieGenre;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table(name = "movies")
@Entity
@Setter 
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Movie {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "El titulo es obligatorio")
    @Column(nullable = false, length = 150)
    private String title;
    
    @NotBlank(message = "El director es obligatorio")
    @Column(nullable = false)
    private String director;
    
    @Enumerated(EnumType.STRING)
    private MovieGenre genre;
    
    @Column(name = "release_year")
    private int releaseYear;
    
    @OneToMany(fetch = FetchType.EAGER, mappedBy = "movie")
    private List<Rating> ratings;
}
    
