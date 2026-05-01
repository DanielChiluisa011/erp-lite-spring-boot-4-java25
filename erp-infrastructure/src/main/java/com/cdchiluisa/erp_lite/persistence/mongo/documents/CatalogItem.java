package com.cdchiluisa.erp_lite.persistence.mongo.documents;
import org.springframework.data.mongodb.core.mapping.Field;
import java.util.Map;

public record CatalogItem(

        String id,
        String code,
        String value,
        String description,
        Integer displayOrder,
        Map<String, Object> metadata

) {}