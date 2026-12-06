package gob.regionancash.bpm;

import java.util.LinkedHashMap;
import java.util.Map;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import gob.regionancash.bpm.model.BpmActivity;
import gob.regionancash.bpm.services.BpmActivityFacade;

@Path("activity")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class BpmActivityFacadeREST {

    @Inject
    BpmActivityFacade activityFacade;

    @POST
    public BpmActivity create(@Valid BpmActivity activity) {
        if (activity == null) {
            throw new BadRequestException("Activity body is required.");
        }
        activity.setId(null);
        return activityFacade.save(activity);
    }

    @PUT
    @Path("{id}")
    public BpmActivity edit(@PathParam("id") Integer id, @Valid BpmActivity activity) {
        if (id == null || activity == null) {
            throw new BadRequestException("Activity id and body are required.");
        }
        activity.setId(id);
        return activityFacade.save(activity);
    }

    @DELETE
    @Path("{id}")
    public Map<String, Integer> delete(@PathParam("id") Integer id) {
        activityFacade.delete(id);
        return Map.of("id", id);
    }

    @GET
    @Path("{id}")
    public BpmActivity find(@PathParam("id") Integer id) {
        return activityFacade.find(id);
    }

    @GET
    public Map<String, Object> list() {
        return page(0, 0);
    }

    @GET
    @Path("{first}/{pageSize}")
    public Map<String, Object> list(
            @PathParam("first") Integer first,
            @PathParam("pageSize") Integer pageSize) {
        if (first == null || pageSize == null || first < 0 || pageSize < 0) {
            throw new BadRequestException("Pagination values must not be negative.");
        }
        return page(first, pageSize);
    }

    @GET
    @Path("count")
    @Produces(MediaType.TEXT_PLAIN)
    public String count() {
        return Long.toString(activityFacade.count());
    }

    private Map<String, Object> page(int first, int pageSize) {
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("data", activityFacade.load(first, pageSize));
        response.put("size", activityFacade.count());
        return response;
    }
}
