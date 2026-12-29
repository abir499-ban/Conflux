package com.example.conflux.specifications;

import com.example.conflux.common.enums.OrderStatus;
import com.example.conflux.common.enums.OrderTypes;
import com.example.conflux.entity.Order;
import org.springframework.data.jpa.domain.Specification;

public class OrderSpecifications {
    private OrderSpecifications(){}
    public static Specification<Order> hasCode(String code){
        return (root,cq,cb)->
            cb.equal(root.get("asset").get("code"), code);

    }

    public static Specification<Order> hasStatus(OrderStatus status){
        return (root, cq,cb)->
                cb.equal(root.get("status"), status);
    }

    public static Specification<Order> hasSide(OrderTypes side){
        return (root, cq,cb)->
                cb.equal(root.get("side"), side);
    }
}
