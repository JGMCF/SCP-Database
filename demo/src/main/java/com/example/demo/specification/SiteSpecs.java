package com.example.demo.specification;

import java.math.BigDecimal;

import com.example.demo.model.entities.Site;
import org.springframework.data.jpa.domain.Specification;

public class SiteSpecs {

    public static Specification<Site> hasCodenameContaining(String siteCodename) {
        return (root, query, cb) -> (siteCodename == null || siteCodename.isBlank())
                ? null
                : cb.like(cb.lower(root.get("siteCodename")), "%" + siteCodename.toLowerCase() + "%");
    }

    public static Specification<Site> hasLatitude(BigDecimal latitude) {
        return (root, query, cb) -> latitude == null
                ? null
                : cb.equal(root.get("latitude"), latitude);
    }

    public static Specification<Site> hasLongitude(BigDecimal longitude) {
        return (root, query, cb) -> longitude == null
                ? null
                : cb.equal(root.get("longitude"), longitude);
    }
}