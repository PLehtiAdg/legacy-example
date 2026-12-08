package de.lindenapotheke.bestandsauskunft.security;

import de.lindenapotheke.bestandsauskunft.model.Benutzer;
import de.lindenapotheke.bestandsauskunft.repository.BenutzerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class BenutzerDetailsService implements UserDetailsService {

    @Autowired
    private BenutzerRepository benutzerRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Benutzer benutzer = benutzerRepository.findByBenutzername(username);
        if (benutzer == null) {
            throw new UsernameNotFoundException("Benutzer nicht gefunden: " + username);
        }
        return new User(benutzer.getBenutzername(), benutzer.getPasswort(),
                Boolean.TRUE.equals(benutzer.getAktiv()), true, true, true,
                Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + benutzer.getRolle())));
    }
}
