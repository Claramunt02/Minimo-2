package edu.upc.dsa.services;

import edu.upc.dsa.dto.ForumMessageTO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.GenericEntity;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.ArrayList;
import java.util.List;

@Api(value = "/elgolpe/forum", description = "Foro de la banda")
@Path("/elgolpe/forum")
public class ForumService {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @ApiOperation(value = "Mensajes del foro (datos de ejemplo, sin base de datos)")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Lista de mensajes", response = ForumMessageTO.class, responseContainer = "List")
    })
    public Response getMensajes() {
        List<ForumMessageTO> mensajes = new ArrayList<>();
        mensajes.add(new ForumMessageTO("Alguien conectado?", "Marti", "2026-12-10 18:42"));
        mensajes.add(new ForumMessageTO("No lo Vi", "Xavi", "2026-12-11 09:15"));
        mensajes.add(new ForumMessageTO("Yo tampoco", "Lola", "2026-12-12 22:03"));
        mensajes.add(new ForumMessageTO("Hay que hacer nuevas implementaciones", "Lucas", "2026-12-14 16:30"));
        mensajes.add(new ForumMessageTO("Perfecto?", "Xavi", "2026-12-16 20:11"));
        GenericEntity<List<ForumMessageTO>> entity = new GenericEntity<List<ForumMessageTO>>(mensajes) {};
        return Response.status(200).entity(entity).build();
    }
}
