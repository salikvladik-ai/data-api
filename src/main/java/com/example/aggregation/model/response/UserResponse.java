package com.example.aggregation.model.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserResponse {

  @Schema(example = "example-user-id-2")
  private String userId;
  @Schema(example = "user-2")
  private String username;
  @Schema(example = "Testuser")
  private String name;
  @Schema(example = "Testov")
  private String surname;
}
