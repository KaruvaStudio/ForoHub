package com.aluracursos.forohub.domain.perfil;

import com.aluracursos.forohub.domain.usuario.Usuario;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import lombok.*;

@Entity(name = "perfiles")
@Table(name = "perfiles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Perfil {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String telefono;
    private Boolean activo = true;

    @OneToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    public Perfil(@Valid DatosRegistroPerfil datos, Usuario usuario) {
        this.id=null;
        this.nombre = datos.nombre();
        this.telefono = datos.telefono();
        this.activo = true;
        this.usuario = usuario;
    }

    public void actualizarInformacion (@Valid DatosActualizacionPerfil datos) {
        if (datos.nombre() != null){
            this.nombre= datos.nombre();
        }
        if (datos.telefono()!= null){
            this.telefono = datos.telefono();
        }
    }

    public void desactivar() { this.activo = false; }
}