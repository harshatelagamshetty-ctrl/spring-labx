package com.example.spring.restAPIs.dto.request;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@NoArgsConstructor
@AllArgsConstructor
@Data
public class ListingRequest {
    @NotBlank
    public String name;
    @NotNull
    public Long cropLotId;
    @NotNull
    public Long reservePrice;
}
