package uz.azam.sheeppen.web;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uz.azam.sheeppen.domain.Shop;
import uz.azam.sheeppen.repo.CategoryRepository;
import uz.azam.sheeppen.service.CatalogService;
import uz.azam.sheeppen.service.CustomerService;
import uz.azam.sheeppen.service.OrderService;
import uz.azam.sheeppen.service.ShopContext;
import uz.azam.sheeppen.web.dto.CatalogPageDto;
import uz.azam.sheeppen.web.dto.OrderCreateDto;
import uz.azam.sheeppen.web.dto.ProductDetailDto;
import uz.azam.sheeppen.web.dto.ShopInfoDto;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ApiController {

    private final CatalogService catalogService;
    private final OrderService orderService;
    private final ShopContext shopContext;
    private final CategoryRepository categoryRepository;
    private final CustomerService customerService;

    @GetMapping("/shop")
    public ShopInfoDto shop() {
        Shop shop = shopContext.shop();
        List<ShopInfoDto.CategoryDto> categories = categoryRepository
                .findByShopIdOrderBySortOrderAsc(shop.getId())
                .stream()
                .map(c -> new ShopInfoDto.CategoryDto(c.getId(), c.getName(), c.getSlug()))
                .toList();

        return new ShopInfoDto(shop.getTitle(), shop.getWelcomeText(),
                shop.getCurrency(), shop.getPhone(), shop.getAddress(),
                shop.getLatitude(), shop.getLongitude(), categories);
    }

    @GetMapping("/products")
    public CatalogPageDto products(
            @RequestParam(required = false) Long categoryId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return catalogService.catalog(categoryId, page, Math.min(size, 50));
    }

    @GetMapping("/products/{id}")
    public ProductDetailDto product(@PathVariable Long id) {
        return catalogService.detail(id);
    }

    @PostMapping("/orders")
    public ResponseEntity<Map<String, Object>> createOrder(
            @RequestBody OrderCreateDto dto,
            @RequestHeader(value="X-Telegram-User-Id", required = false) Long tgUserId
    ) {
        var order = orderService.create(dto, tgUserId);
        return ResponseEntity.ok(Map.of("id", order.getId(), "status", "ok"));
    }

    @GetMapping("/me")
    public Map<String, String> me(@RequestParam Long tgUserId) {
        return customerService.find(tgUserId)
                .map(c -> Map.of(
                        "phone", c.getPhone() != null ? c.getPhone() : "",
                        "fullName", c.getFullName() != null ? c.getFullName() : ""))
                .orElse(Map.of("phone", "", "fullName", ""));
    }
}
