package org.example.registroE.modelo;

import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.GenericGenerator;
import org.openxava.annotations.DateTime;
import org.openxava.annotations.Hidden;
import org.openxava.annotations.Required;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

@Entity
@Getter
@Setter
public class Carrera {


    @Id
    @Hidden
    @GeneratedValue(generator = "system-uuid")
    @GenericGenerator(name="system-uuid", strategy = "uuid")
    private String oid;

    @Column(name= "nombres_carreera", length = 50, nullable = false)
    @Required(message = "El campo nombre es obligatiorio")
    private String nombres;

@Override
public String toString() {
    return nombres;
}
}