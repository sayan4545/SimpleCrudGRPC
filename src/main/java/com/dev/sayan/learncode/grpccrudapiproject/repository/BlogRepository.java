package com.dev.sayan.learncode.grpccrudapiproject.repository;

import com.dev.sayan.learncode.grpccrudapiproject.entity.BlogEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BlogRepository extends JpaRepository<BlogEntity,Long> {
    List<BlogEntity> findByBlogOwner(String blogOwnerName);
}
