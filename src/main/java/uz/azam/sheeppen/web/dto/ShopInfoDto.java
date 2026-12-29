package uz.azam.sheeppen.web.dto;

import java.util.List;

public record ShopInfoDto(
        String title,
        String welcomeText,
        String currency,
        String phone,
        String address,
        Double latitude,
        Double longitude,
        List<CategoryDto> categories
) {
    public record CategoryDto(Long id, String name, String slug) {

    }
}
