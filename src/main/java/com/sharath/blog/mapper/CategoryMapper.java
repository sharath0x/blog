package com.sharath.blog.mapper;

import com.sharath.blog.domain.PostStatusEnum;
import com.sharath.blog.domain.dto.CategoryDto;
import com.sharath.blog.domain.dto.CreateCategoryRequest;
import com.sharath.blog.domain.entities.Category;
import com.sharath.blog.domain.entities.Post;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CategoryMapper {

    @Mapping(target = "postCount", source = "posts", qualifiedByName = "calculatePostCount")
    CategoryDto toDto(Category category);

    Category toEntity(CreateCategoryRequest createCategoryRequest);

    @Named("calculatePostCount")
    default long calculatePostCount(List<Post> posts) {
        if(posts == null){
            return 0;
        }
        return posts.stream().filter(post -> PostStatusEnum.PUBLISHED.equals(post.getStatus())).count();
    }

}
