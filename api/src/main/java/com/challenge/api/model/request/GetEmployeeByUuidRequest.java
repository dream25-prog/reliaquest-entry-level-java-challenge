package com.challenge.api.model.request;

import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NonNull;

@AllArgsConstructor
@Builder
@Data
@NonNull
public class GetEmployeeByUuidRequest {

    private UUID uuid;
}
