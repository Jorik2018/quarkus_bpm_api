package gob.regionancash.bpm.services;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.NotFoundException;

import gob.regionancash.bpm.model.BpmActivity;
import gob.regionancash.bpm.model.BpmField;

@ApplicationScoped
public class BpmActivityFacade {

    @Inject
    EntityManager entityManager;

    public List<BpmActivity> load(int first, int pageSize) {
        TypedQuery<BpmActivity> query = entityManager.createQuery(
                "SELECT a FROM BpmActivity a ORDER BY a.description, a.id",
                BpmActivity.class);
        if (first > 0) {
            query.setFirstResult(first);
        }
        if (pageSize > 0) {
            query.setMaxResults(pageSize);
        }
        return query.getResultList();
    }

    public long count() {
        return entityManager.createQuery(
                "SELECT COUNT(a) FROM BpmActivity a",
                Long.class).getSingleResult();
    }

    public BpmActivity find(Integer id) {
        if (id == null) {
            throw new BadRequestException("Activity id is required.");
        }

        BpmActivity activity = entityManager.find(BpmActivity.class, id);
        if (activity == null) {
            throw new NotFoundException("Activity " + id + " was not found.");
        }

        activity.setFields(loadFields(id));
        return activity;
    }

    @Transactional
    public BpmActivity save(BpmActivity submitted) {
        if (submitted == null) {
            throw new BadRequestException("Activity is required.");
        }

        BpmActivity activity;
        if (submitted.getId() == null) {
            activity = submitted;
            entityManager.persist(activity);
        } else {
            activity = entityManager.find(BpmActivity.class, submitted.getId());
            if (activity == null) {
                throw new NotFoundException("Activity " + submitted.getId() + " was not found.");
            }
            activity.setDescription(submitted.getDescription());
            activity.setDependencyId(submitted.getDependencyId());
            activity.setLimit(submitted.getLimit());
            activity.setPositionId(submitted.getPositionId());
            activity.setProcessId(submitted.getProcessId());
        }

        if (submitted.getFields() != null) {
            synchronizeFields(activity, submitted.getFields());
        }

        return find(activity.getId());
    }

    @Transactional
    public void delete(Integer id) {
        BpmActivity activity = entityManager.find(BpmActivity.class, id);
        if (activity == null) {
            throw new NotFoundException("Activity " + id + " was not found.");
        }

        entityManager.createQuery("DELETE FROM BpmField f WHERE f.activityId = :activityId")
                .setParameter("activityId", id)
                .executeUpdate();
        entityManager.remove(activity);
    }

    private List<BpmField> loadFields(Integer activityId) {
        return entityManager.createQuery(
                "SELECT f FROM BpmField f WHERE f.activityId = :activityId ORDER BY f.weight, f.id",
                BpmField.class)
                .setParameter("activityId", activityId)
                .getResultList();
    }

    private void synchronizeFields(BpmActivity activity, List<BpmField> submittedFields) {
        Map<Integer, BpmField> remainingFields = new HashMap<>();
        for (BpmField field : loadFields(activity.getId())) {
            remainingFields.put(field.getId(), field);
        }

        List<BpmField> savedFields = new ArrayList<>(submittedFields.size());
        for (BpmField submitted : submittedFields) {
            if (submitted == null) {
                throw new BadRequestException("Activity fields cannot contain null entries.");
            }

            if (submitted.getId() == null) {
                submitted.setActivityId(activity.getId());
                if (submitted.getDescription() == null) {
                    submitted.setDescription("");
                }
                entityManager.persist(submitted);
                savedFields.add(submitted);
                continue;
            }

            BpmField field = remainingFields.remove(submitted.getId());
            if (field == null) {
                throw new BadRequestException(
                        "Field " + submitted.getId() + " does not belong to activity " + activity.getId() + ".");
            }

            field.setName(submitted.getName());
            field.setLabel(submitted.getLabel());
            field.setDescription(submitted.getDescription() == null ? "" : submitted.getDescription());
            field.setType(submitted.getType());
            field.setWeight(submitted.getWeight());
            field.setRequired(submitted.isRequired());
            savedFields.add(field);
        }

        remainingFields.values().forEach(entityManager::remove);
        activity.setFields(savedFields);
    }
}
