package br.com.fiap.techchallenge.sistema_oficina.config;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;

import br.com.fiap.techchallenge.sistema_oficina.config.SecurityConfig.KeycloakRoleConverter;

public class KeycloakRoleConverterTest {

    private KeycloakRoleConverter converter;

    @BeforeEach
    void setUp() {
        converter = new KeycloakRoleConverter();
    }

    @Test
    @DisplayName("KeycloakRoleConverter deve converter roles do Keycloak para GrantedAuthority com prefixo ROLE_")
    void converterRolesParaGrantedAuthority() {
        Map<String, Object> realmAccess = new HashMap<>();
        realmAccess.put("roles", Arrays.asList("admin", "cliente"));

        Map<String, Object> claims = new HashMap<>();
        claims.put("realm_access", realmAccess);

        Jwt jwt = Jwt.withTokenValue("token")
            .header("alg", "none")
            .claims(c -> c.putAll(claims))
            .build();

        Collection<GrantedAuthority> authorities = converter.convert(jwt);

        assertNotNull(authorities);
        assertEquals(2, authorities.size());
        assertTrue(authorities.contains(new SimpleGrantedAuthority("ROLE_admin")));
        assertTrue(authorities.contains(new SimpleGrantedAuthority("ROLE_cliente")));
    }

    @Test
    @DisplayName("KeycloakRoleConverter deve retornar lista vazia quando realm_access for null")
    void retornarListaVaziaQuandoRealmAccessNull() {
        Map<String, Object> claims = new HashMap<>();
        claims.put("sub", "user123");

        Jwt jwt = Jwt.withTokenValue("token")
            .header("alg", "none")
            .claims(c -> c.putAll(claims))
            .build();

        Collection<GrantedAuthority> authorities = converter.convert(jwt);

        assertNotNull(authorities);
        assertTrue(authorities.isEmpty());
    }

    @Test
    @DisplayName("KeycloakRoleConverter deve retornar lista vazia quando realm_access estiver vazio")
    void retornarListaVaziaQuandoRealmAccessVazio() {
        Map<String, Object> realmAccess = new HashMap<>();
        Map<String, Object> claims = new HashMap<>();
        claims.put("realm_access", realmAccess);

        Jwt jwt = Jwt.withTokenValue("token")
            .header("alg", "none")
            .claims(c -> c.putAll(claims))
            .build();

        Collection<GrantedAuthority> authorities = converter.convert(jwt);

        assertNotNull(authorities);
        assertTrue(authorities.isEmpty());
    }

    @Test
    @DisplayName("KeycloakRoleConverter deve retornar lista vazia quando roles não for uma List")
    void retornarListaVaziaQuandoRolesNaoForList() {
        Map<String, Object> realmAccess = new HashMap<>();
        realmAccess.put("roles", "not-a-list");

        Map<String, Object> claims = new HashMap<>();
        claims.put("realm_access", realmAccess);

        Jwt jwt = Jwt.withTokenValue("token")
            .header("alg", "none")
            .claims(c -> c.putAll(claims))
            .build();

        Collection<GrantedAuthority> authorities = converter.convert(jwt);

        assertNotNull(authorities);
        assertTrue(authorities.isEmpty());
    }

    @Test
    @DisplayName("KeycloakRoleConverter deve retornar lista vazia quando roles for null")
    void retornarListaVaziaQuandoRolesNull() {
        Map<String, Object> realmAccess = new HashMap<>();
        realmAccess.put("roles", null);

        Map<String, Object> claims = new HashMap<>();
        claims.put("realm_access", realmAccess);

        Jwt jwt = Jwt.withTokenValue("token")
            .header("alg", "none")
            .claims(c -> c.putAll(claims))
            .build();

        Collection<GrantedAuthority> authorities = converter.convert(jwt);

        assertNotNull(authorities);
        assertTrue(authorities.isEmpty());
    }

    @Test
    @DisplayName("KeycloakRoleConverter deve converter corretamente uma única role")
    void converterUmaRole() {
        Map<String, Object> realmAccess = new HashMap<>();
        realmAccess.put("roles", Collections.singletonList("admin"));

        Map<String, Object> claims = new HashMap<>();
        claims.put("realm_access", realmAccess);

        Jwt jwt = Jwt.withTokenValue("token")
            .header("alg", "none")
            .claims(c -> c.putAll(claims))
            .build();

        Collection<GrantedAuthority> authorities = converter.convert(jwt);

        assertNotNull(authorities);
        assertEquals(1, authorities.size());
        assertTrue(authorities.contains(new SimpleGrantedAuthority("ROLE_admin")));
    }

    @Test
    @DisplayName("KeycloakRoleConverter deve converter corretamente múltiplas roles")
    void converterMultiplasRoles() {
        Map<String, Object> realmAccess = new HashMap<>();
        realmAccess.put("roles", Arrays.asList("admin", "cliente", "manager", "viewer"));

        Map<String, Object> claims = new HashMap<>();
        claims.put("realm_access", realmAccess);

        Jwt jwt = Jwt.withTokenValue("token")
            .header("alg", "none")
            .claims(c -> c.putAll(claims))
            .build();

        Collection<GrantedAuthority> authorities = converter.convert(jwt);

        assertNotNull(authorities);
        assertEquals(4, authorities.size());
        assertTrue(authorities.contains(new SimpleGrantedAuthority("ROLE_admin")));
        assertTrue(authorities.contains(new SimpleGrantedAuthority("ROLE_cliente")));
        assertTrue(authorities.contains(new SimpleGrantedAuthority("ROLE_manager")));
        assertTrue(authorities.contains(new SimpleGrantedAuthority("ROLE_viewer")));
    }

    @Test
    @DisplayName("KeycloakRoleConverter deve retornar lista vazia quando lista de roles estiver vazia")
    void retornarListaVaziaQuandoRolesVazia() {
        Map<String, Object> realmAccess = new HashMap<>();
        realmAccess.put("roles", Collections.emptyList());

        Map<String, Object> claims = new HashMap<>();
        claims.put("realm_access", realmAccess);

        Jwt jwt = Jwt.withTokenValue("token")
            .header("alg", "none")
            .claims(c -> c.putAll(claims))
            .build();

        Collection<GrantedAuthority> authorities = converter.convert(jwt);

        assertNotNull(authorities);
        assertTrue(authorities.isEmpty());
    }

    @Test
    @DisplayName("KeycloakRoleConverter deve manter o formato correto do prefixo ROLE_")
    void manterPrefixoCorreto() {
        Map<String, Object> realmAccess = new HashMap<>();
        realmAccess.put("roles", List.of("custom-role"));

        Map<String, Object> claims = new HashMap<>();
        claims.put("realm_access", realmAccess);

        Jwt jwt = Jwt.withTokenValue("token")
            .header("alg", "none")
            .claims(c -> c.putAll(claims))
            .build();

        Collection<GrantedAuthority> authorities = converter.convert(jwt);

        assertNotNull(authorities);
        assertEquals(1, authorities.size());

        GrantedAuthority authority = authorities.iterator().next();
        assertEquals("ROLE_custom-role", authority.getAuthority());
        assertTrue(authority.getAuthority().startsWith("ROLE_"));
    }
}
