package de.lindenapotheke.bestandsauskunft.security;

import org.junit.Before;
import org.junit.Test;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Collections;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class JwtTokenUtilTest {

    private JwtTokenUtil jwtTokenUtil;

    @Before
    public void setUp() {
        jwtTokenUtil = new JwtTokenUtil();
        ReflectionTestUtils.setField(jwtTokenUtil, "secret", "test");
        ReflectionTestUtils.setField(jwtTokenUtil, "expiration", 3600L);
    }

    @Test
    public void tokenEnthaeltBenutzername() {
        UserDetails user = new User("tweber", "x", Collections.emptyList());
        String token = jwtTokenUtil.generateToken(user);
        assertEquals("tweber", jwtTokenUtil.getUsernameFromToken(token));
    }

    @Test
    public void tokenIstGueltig() {
        UserDetails user = new User("tweber", "x", Collections.emptyList());
        String token = jwtTokenUtil.generateToken(user);
        assertTrue(jwtTokenUtil.validateToken(token, user));
    }

    @Test
    public void tokenFuerAnderenBenutzerUngueltig() {
        UserDetails user = new User("tweber", "x", Collections.emptyList());
        UserDetails other = new User("sschulz", "x", Collections.emptyList());
        String token = jwtTokenUtil.generateToken(user);
        assertFalse(jwtTokenUtil.validateToken(token, other));
    }
}
