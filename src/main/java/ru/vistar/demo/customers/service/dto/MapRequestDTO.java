package ru.vistar.demo.customers.service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class MapRequestDTO {

    @NotBlank(message = "Title must not be blank")
    private String title;

    @NotNull
    private Boolean isPublic;

    @NotNull
    private Long userId;

    public MapRequestDTO() {}

    public MapRequestDTO(String title, Boolean isPublic, Long userId) {
        this.title = title;
        this.isPublic = isPublic;
        this.userId = userId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Boolean getIsPublic() {
        return isPublic;
    }

    public void setIsPublic(Boolean isPublic) {
        this.isPublic = isPublic;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}
