package com.simulation.banking.commons.models.responses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PageResponse {

    private Integer page;

    private Integer size;

    private Integer totalPage;

    private Long totalData;
}
