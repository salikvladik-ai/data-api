package com.example.aggregation.controller.api;


import static com.example.aggregation.model.Constants.SwaggerSchema.OK;
import static com.example.aggregation.model.Constants.SwaggerSchema.RESPONSE_CODE_200;

import com.example.aggregation.model.response.UserResponse;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import io.swagger.v3.oas.annotations.Operation;


@RequestMapping(value = "/api/data-aggregation/v1/users")
public interface UsersControllerApi {

  @GetMapping
  @Operation(summary = "Get users from all existing databases")
  @ApiResponse(
      description = OK,
      responseCode = RESPONSE_CODE_200,
      content = @Content(schema = @Schema(implementation = UserResponse.class))
  )
  List<UserResponse> getUsers();
}
