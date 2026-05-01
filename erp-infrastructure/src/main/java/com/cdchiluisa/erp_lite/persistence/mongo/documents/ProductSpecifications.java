package com.cdchiluisa.erp_lite.persistence.mongo.documents;
import org.springframework.data.mongodb.core.mapping.Field;
public record ProductSpecifications(
        String processor,
        String ram,
        String storage,
        String display,
        String weight
) {}