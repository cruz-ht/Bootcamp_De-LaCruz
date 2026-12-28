package org.yearup.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.Profile;
import org.yearup.service.ProfileService;
import org.yearup.service.UserService;

import java.security.Principal;

@RestController
@RequestMapping("profile")
@CrossOrigin
public class ProfileController {

    private ProfileService profileService;
    private UserService userService;

    public ProfileController(ProfileService profileService, UserService userService) {
        this.profileService = profileService;
        this.userService = userService;
    }

    @GetMapping
    @PreAuthorize("isAuthenticated()")
    public Profile getProfile(Principal principal){

        var userName = principal.getName();
        var userDb = userService.getByUserName(userName);
        var userId = userDb.getId();

        var usersProfile = profileService.getByUserId(userId);
        if(usersProfile == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        return usersProfile;
    }

    @PutMapping
    @PreAuthorize("isAuthenticated()")
    public Profile updateProfile(Principal principal, @RequestBody Profile profile){

        var userName = principal.getName();
        var userDb = userService.getByUserName(userName);
        var userId = userDb.getId();

        var updatedProfile = profileService.update(userId, profile);

        if(updatedProfile == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        return updatedProfile;
    }
}
