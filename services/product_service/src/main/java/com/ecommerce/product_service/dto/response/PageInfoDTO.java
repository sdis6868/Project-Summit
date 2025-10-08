package com.ecommerce.product_service.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PageInfoDTO {
    private int currentPage;
    private int totalPages;
    private int pageSize;
    private long totalItems;
    private boolean hasNextPage;
    private boolean hasPreviousPage;
}
