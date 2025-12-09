package br.com.caio.freestyleapi.dtos.customer;

import br.com.caio.freestyleapi.dtos.user.UserSummaryDto;

public record CustomerResponse(
        Long id,
        String phone,
        String address,
        UserSummaryDto user
) {}
