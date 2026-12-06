package gob.regionancash.bpm.service;

import java.util.HashMap;
import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.NotFoundException;

import gob.regionancash.bpm.service.BpmProcessRunService;
import gob.regionancash.bpm.model.BpmActivity;
import gob.regionancash.bpm.model.BpmRelation;

@ApplicationScoped
public class BpmRelationFacade {

    @Inject
    EntityManager entityManager;

    @Inject
    BpmActivityFacade activityFacade;

    @Inject
    BpmProcessRunService service;

    public List<BpmRelation> load(int first, int pageSize) {
        return service.loadRelation(first, pageSize, new HashMap<>());
    }

    public long count() {
        return entityManager.createQuery(
                "SELECT COUNT(r) FROM BpmRelation r",
                Long.class).getSingleResult();
    }

    public List<BpmActivity> getActivityList() {
        return entityManager.createQuery(
                "SELECT a FROM BpmActivity a ORDER BY a.description, a.id",
                BpmActivity.class).getResultList();
    }

    public BpmRelation find(Integer id) {
        if (id == null) {
            throw new BadRequestException("Relation id is required.");
        }

        BpmRelation relation = entityManager.find(BpmRelation.class, id);
        if (relation == null) {
            throw new NotFoundException("Relation " + id + " was not found.");
        }
        return relation;
    }

    @Transactional
    public BpmRelation save(BpmRelation submitted, BpmActivity from, BpmActivity to) {
        if (submitted == null) {
            throw new BadRequestException("Relation is required.");
        }

        if (from != null) {
            submitted.setActivityFromId(activityFacade.save(from).getId());
        }
        if (to != null) {
            submitted.setActivityToId(activityFacade.save(to).getId());
        }
        if (submitted.getActivityFromId() != null && submitted.getActivityFromId() <= 0) {
            submitted.setActivityFromId(null);
        }
        if (submitted.getActivityToId() <= 0) {
            throw new BadRequestException("A destination activity is required.");
        }
        if (submitted.getCondition() != null && submitted.getCondition().length() > 40) {
            throw new BadRequestException("Relation condition cannot exceed 40 characters.");
        }

        verifyActivityExists(submitted.getActivityFromId());
        verifyActivityExists(submitted.getActivityToId());

        BpmRelation relation;
        if (submitted.getId() == null) {
            relation = submitted;
            entityManager.persist(relation);
        } else {
            relation = entityManager.find(BpmRelation.class, submitted.getId());
            if (relation == null) {
                throw new NotFoundException("Relation " + submitted.getId() + " was not found.");
            }
            relation.setActivityFromId(submitted.getActivityFromId());
            relation.setActivityToId(submitted.getActivityToId());
            relation.setCondition(submitted.getCondition());
        }
        return relation;
    }

    @Transactional
    public void delete(Integer id) {
        entityManager.remove(find(id));
    }

    private void verifyActivityExists(Integer activityId) {
        if (activityId != null && entityManager.find(BpmActivity.class, activityId) == null) {
            throw new NotFoundException("Activity " + activityId + " was not found.");
        }
    }

}
