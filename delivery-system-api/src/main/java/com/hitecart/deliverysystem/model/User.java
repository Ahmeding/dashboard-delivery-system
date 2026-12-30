package com.hitecart.deliverysystem.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.security.Principal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Entity
@Table(name = "users")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
@Inheritance(strategy = InheritanceType.JOINED)
@Access(AccessType.FIELD)
public class User extends AbstractEntity implements UserDetails, Principal {
    
    @Column(name = "lastname")
    private String lastname;
    @Column(name = "firstname")
    private String firstname;
    @Column(name = "phone_nbr")
    private String phoneNbr;
    @Column(name = "email")
    private String email;
    @Column(name = "password")
    @JsonIgnore
    @Setter(AccessLevel.NONE)
    private String password;
    @Column(name = "address")
    private Address address;
    @Column(name="birthDate")
    private LocalDate birthDate;
    private boolean accountLocked;
    private boolean enabled;

    /**
     * Indicates whether the user is awaiting
     * initial account activation.
     */
    @Column(name = "activation_pending", nullable = false)
    private boolean activationPending;



    @ManyToMany(fetch = FetchType.EAGER)
    private List<Role> roles= new ArrayList<>();
    @JsonIgnore
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Notification> notifications = new ArrayList<>();

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        //return List.of(new SimpleGrantedAuthority(role.name()));
        if (roles == null) {
            return Collections.emptyList(); // Return empty list if roles is null
        }
        return this.roles
                .stream()
                .map(r-> new SimpleGrantedAuthority(r.getName().name()))
                .collect(Collectors.toList());
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return !accountLocked;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return this.enabled;
    }

    @Override
    public String getName() {
        return email;
    }
    public String fullName(){
        return this.firstname + " " + this.lastname;
    }
    /**
     * Determines whether the user is eligible
     * for initial account activation.
     *
     * @return true if the account can be activated
     */
    public boolean canActivateAccount() {
        return activationPending
                && !enabled
                && !accountLocked
                && password == null;
    }
    /**
     * Determines whether the user is eligible
     * for password reset.
     *
     * @return true if the password can be reset
     */
    public boolean canResetPassword() {
        return enabled
                && !accountLocked
                && !activationPending
                && password != null;
    }
    /**
     * Initializes a new account pending activation.
     *
     * @throws IllegalStateException if the account
     * already has credentials
     */
    public void initializePendingAccount() {

        if (getId() != null || password != null) {
            throw new IllegalStateException(
                    "Only a new account can be initialized"
            );
        }

        this.enabled = false;
        this.accountLocked = false;
        this.activationPending = true;
    }

    /**
     * Activates the account using an encoded password.
     *
     * @param encodedPassword the encoded initial password
     * @throws IllegalStateException if activation is forbidden
     */
    public void activateAccount(String encodedPassword) {

        if (!canActivateAccount()) {
            throw new IllegalStateException(
                    "Account activation is not allowed"
            );
        }

        if (encodedPassword == null || encodedPassword.isBlank()) {
            throw new IllegalArgumentException(
                    "Encoded password is required"
            );
        }

        this.password = encodedPassword;
        this.enabled = true;
        this.activationPending = false;
    }
    /**
     * Replaces the current account password.
     *
     * @param encodedPassword the new encoded password
     * @throws IllegalStateException if password reset is forbidden
     */
    public void resetPassword(String encodedPassword) {

        if (!canResetPassword()) {
            throw new IllegalStateException(
                    "Password reset is not allowed"
            );
        }

        if (encodedPassword == null || encodedPassword.isBlank()) {
            throw new IllegalArgumentException(
                    "Encoded password is required"
            );
        }

        this.password = encodedPassword;
    }

    /**
     * Disables account access and cancels
     * any pending activation.
     */
    public void suspendAccount() {
        this.enabled = false;
        this.activationPending = false;
    }
}

