package gob.regionancash.bpm;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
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
import gob.regionancash.bpm.model.BpmRelation;
import gob.regionancash.bpm.service.BpmRelationFacade;

@Path("relation")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class BpmRelationFacadeREST {

    @Inject
    BpmRelationFacade service;

    @POST
    public BpmRelation create(@Valid RelationRequest request) {
        if (request == null) {
            throw new BadRequestException("Relation body is required.");
        }
        BpmRelation relation = request.toRelation();
        relation.setId(null);
        return service.save(relation, request.from, request.to);
    }

    @PUT
    @Path("{id}")
    public BpmRelation edit(@PathParam("id") Integer id, @Valid RelationRequest request) {
        if (id == null || request == null) {
            throw new BadRequestException("Relation id and body are required.");
        }
        BpmRelation relation = request.toRelation();
        relation.setId(id);
        return service.save(relation, request.from, request.to);
    }

    @DELETE
    @Path("{id}")
    public Map<String, Integer> delete(@PathParam("id") Integer id) {
        service.delete(id);
        return Map.of("id", id);
    }

    @GET
    @Path("{id}")
    public BpmRelation find(@PathParam("id") Integer id) {
        return service.find(id);
    }

    @GET
    @Path("{from}/{to}")
    public Object getRelation(@PathParam("from") Integer from, @PathParam("to") Integer to){
        Map<String, Object> m = new HashMap<>();
        m.put("data", service.loadRelation(from, to, m));
        return m;
    }

    @GET
    @Path("count")
    @Produces(MediaType.TEXT_PLAIN)
    public String count() {
        return Long.toString(service.count());
    }

    public static class RelationRequest {
        @Valid
        public BpmRelation relation;

        @Valid
        public BpmActivity from;

        @Valid
        public BpmActivity to;

        public Integer id;
        public Integer activityFromId;
        public int activityToId;
        public String condition;

        public BpmRelation toRelation() {
            if (relation != null) {
                return relation;
            }

            BpmRelation result = new BpmRelation();
            result.setId(id);
            result.setActivityFromId(activityFromId);
            result.setActivityToId(activityToId);
            result.setCondition(condition);
            return result;
        }
    }
}
