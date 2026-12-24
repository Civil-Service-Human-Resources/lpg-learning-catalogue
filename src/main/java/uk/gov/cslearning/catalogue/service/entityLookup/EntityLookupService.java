package uk.gov.cslearning.catalogue.service.entityLookup;

import org.springframework.stereotype.Service;
import uk.gov.cslearning.catalogue.domain.CourseLevelEntity;
import uk.gov.cslearning.catalogue.domain.CourseStatusEntity;

@Service
public class EntityLookupService {

    private final EntityLookupMap<CourseStatusEntity> courseEntityMap;
    private final EntityLookupMap<CourseLevelEntity> courseLevelMap;

    public EntityLookupService(EntityLookupMap<CourseStatusEntity> courseEntityMap,
                               EntityLookupMap<CourseLevelEntity> courseLevelMap) {
        this.courseEntityMap = courseEntityMap;
        this.courseLevelMap = courseLevelMap;
    }

    public CourseStatusEntity getCourseStatus(String courseStatus) {
        return courseEntityMap.getEntity(courseStatus);
    }

    public CourseLevelEntity getCourseLevel(String courseLevel) {
        return courseLevelMap.getEntity(courseLevel);
    }
}
