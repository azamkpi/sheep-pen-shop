package uz.azam.sheeppen.web.dto;

import java.util.List;

public record OrderCreateDto(
        Long variantId,
        String fullName,
        String phone,
        String deliveryAddress,
        Double deliveryLatitude,
        Double deliveryLongitude,
        String note,
        List<Line> items
) {
    public record Line(Long variantId, Integer qty){}
}
