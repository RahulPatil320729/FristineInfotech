package com.FristineInfotechTest.Spec;

import java.time.LocalDate;
import org.springframework.data.jpa.domain.Specification;
import com.FristineInfotechTest.Entity.Employee;

public final class EmployeeSpecifications {
    private EmployeeSpecifications() {}

    public static Specification<Employee> byDepartmentId(Long departmentId) {
        return (root, query, cb) ->
            departmentId == null ? cb.conjunction()
                                 : cb.equal(root.get("department").get("id"), departmentId);
    }

    public static Specification<Employee> joinedOnOrAfter(LocalDate fromDate) {
        return (root, query, cb) ->
            fromDate == null ? cb.conjunction()
                             : cb.greaterThanOrEqualTo(root.get("joiningDate"), fromDate);
    }

    public static Specification<Employee> joinedOnOrBefore(LocalDate toDate) {
        return (root, query, cb) ->
            toDate == null ? cb.conjunction()
                           : cb.lessThanOrEqualTo(root.get("joiningDate"), toDate);
    }
}
