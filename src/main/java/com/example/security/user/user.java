package com.example.security.user;

import java.util.Collection;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data //generea gette setter toString equals hashcode
@Builder //costruige l'oggetto user
@NoArgsConstructor    // genera costruttore vuoto ma non lo vedi
@AllArgsConstructor   //genera costruttore con tutti i campi ma non lo vedi
@Entity
@Table(name = "USERS") // nome della tabella
public class User implements UserDetails {// rappresenta una tabella del db 1 istanza java=1 riga tabella

    @Id
    @GeneratedValue(
        strategy = GenerationType.SEQUENCE,
        generator = "user_seq"
    )
    @SequenceGenerator(
        name = "user_seq",
        sequenceName = "USER_SEQ",
        allocationSize = 1
    )
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(name = "last_name")
    private String lastName;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // TODO Auto-generated method stub
        return List.of(new SimpleGrantedAuthority(role.name()));
    }

    @Override
    public String getUsername() {
        // TODO Auto-generated method stub
       return email;
    }

    @Override
    public @Nullable String getPassword() {
        // TODO Auto-generated method stub
       return password;
    }
}
