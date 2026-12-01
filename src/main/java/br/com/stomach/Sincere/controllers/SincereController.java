package br.com.stomach.Sincere.controllers;

import java.util.ArrayList;
import java.util.List;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import br.com.stomach.Sincere.models.Artless;
import br.com.stomach.Sincere.services.ArtlessService;
import br.com.stomach.Sincere.services.interfaces.IArtlessService;

@Path("")
public class SincereController {

	@GET
	@Produces(MediaType.TEXT_PLAIN)
    public String helloWorld() {
		try {
//---
			return "Hello, World Development With Jersey And Sincere.";
//---
		} catch (Exception ex) {
			System.out.println(ex.getMessage());
		}
		return null;
	}

	@GET
	@Path("/all")
	@Produces(MediaType.APPLICATION_JSON)
    public List<Artless> all() {
		try {
//---
			String connection = "development";
			IArtlessService artlessService = new ArtlessService(connection);
			List<Artless> artlesss =  new ArrayList<>();; 
			artlesss = artlessService.GetAll();
//---
			return artlesss;
//---
		} catch (Exception ex) {
			System.out.println(ex.getMessage());
		}
		return null;
    }
	
	@POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Artless insertArtless(Artless artless) {
		try {
//---
			String development = "development";
			IArtlessService artlessService = new ArtlessService(development);
			String production = "production";
			IArtlessService artlessService2 = new ArtlessService(production);
			String test = "test";
			IArtlessService artlessService3 = new ArtlessService(test);
			artlessService.Create(artless);
			artlessService2.Create(artless);
			artlessService3.Create(artless);
//---
			return artless;
//---
		} catch (Exception ex) {
			System.out.println(ex.getMessage());
		}
		return null;
	}

	
}
