package com.example.spring.restAPIs.dto.response;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class ListingResponse {
    @NotBlank
    public String name;
    @NotNull
    public Long cropLotId;
    @NotNull
    public Long reservePrice;
}
