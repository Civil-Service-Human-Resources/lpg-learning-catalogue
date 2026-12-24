package uk.gov.cslearning.catalogue.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import uk.gov.cslearning.catalogue.domain.CourseLevelEntity;
import uk.gov.cslearning.catalogue.domain.CourseStatusEntity;
import uk.gov.cslearning.catalogue.repository.sql.ICourseLevelEntityRepository;
import uk.gov.cslearning.catalogue.repository.sql.ICourseStatusRepository;
import uk.gov.cslearning.catalogue.service.entityLookup.EntityLookupMap;

@Configuration
public class LookupMapConfig {

    private final ICourseStatusRepository csRepository;
    private final ICourseLevelEntityRepository clRepository;

    public LookupMapConfig(ICourseStatusRepository csRepository, ICourseLevelEntityRepository clRepository) {
        this.csRepository = csRepository;
        this.clRepository = clRepository;
    }

    @Bean
    EntityLookupMap<CourseStatusEntity> getCourseEntityMap() {
        return EntityLookupMap.getInstance(csRepository.findAll());
    }

    @Bean
    EntityLookupMap<CourseLevelEntity> getCourseLevelMap() {
        return EntityLookupMap.getInstance(clRepository.findAll());
    }

}
