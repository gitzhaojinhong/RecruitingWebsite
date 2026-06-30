package com.recruitingwebsite.domain.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;



@Data
public class ResumeCreateDTO {
    @NotBlank(message = "简历标题不能为空")
    private String title;

    @NotBlank(message = "简历内容不能为空")
    private String content;
}
