package com.naveens.finora.category.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CreateCategoryRequestDto {
    @NotBlank(message = "Category name is required.")
    @Size(max = 100, message= "Category name cannot exceed 100 characters.")
    private String name;

    @Size(max = 255, message = "Category description is not more than 255 characters.")
    private String description;

}
