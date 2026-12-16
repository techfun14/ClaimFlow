package com.ClaimFlow.ClaimCore.controller;

import com.ClaimFlow.ClaimCore.entity.Organisation;
import com.ClaimFlow.ClaimCore.service.OrganisationService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController // This annotation indicates that this class is a REST controller, which means it will handle HTTP requests and return responses in a RESTful manner.
@RequestMapping("/api/organisations") // This annotation specifies the base URL path for all endpoints
public class OrganisationController {

    private final OrganisationService organisationService;

     // Constructor injection for the OrganisationService dependency
      public OrganisationController(OrganisationService organisationService) {
        this.organisationService = organisationService;
    }
     /* Our controller depends on OrganisationService.
        Instead of creating a service object manually, Spring provides the service object automatically. */

        @PostMapping  //Handles HTTP POST requests.
        //POST method is used to create a new resource 
        //Get method is used to retrieve a resource
        //PUT method is used to update a resource
        //DELETE method is used to delete a resource
        public ResponseEntity<Organisation> createOrganisation(@RequestBody Organisation organisation){
            Organisation savedOrganisation = organisationService.createOrganisation(organisation);//This line calls the createOrganisation method of the OrganisationService class, passing the received organisation object as an argument. The result is stored in the savedOrganisation variable.
            //ResponseEntity is a generic class that represents an HTTP response, including the status code, headers, and body.
            return new ResponseEntity<>(savedOrganisation, HttpStatus.CREATED);
        }
}
