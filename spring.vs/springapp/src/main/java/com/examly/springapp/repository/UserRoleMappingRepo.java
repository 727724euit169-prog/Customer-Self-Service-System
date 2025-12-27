package com.examly.springapp.repository;

import java.util.List;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.examly.springapp.model.UserRoleMapping;

@Repository
public interface UserRoleMappingRepo extends JpaRepository<UserRoleMapping, Long> {

    @Query("SELECT u FROM UserRoleMapping u WHERE u.user.id = :userId")
    List<UserRoleMapping> findByUserId(@Param("userId") Long userId);

    @Query("SELECT u FROM UserRoleMapping u WHERE u.user.id = :userId AND u.role.id = :roleId")
    UserRoleMapping findByUserIdAndRoleId(
            @Param("userId") Long userId,
            @Param("roleId") Long roleId);
}
