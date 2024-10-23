package com.wearltnow.controller;

import com.wearltnow.dto.ApiResponse;
import com.wearltnow.dto.request.ProductInventoryCreationRequest;
import com.wearltnow.dto.request.ProductInventoryUpdationRequest;
import com.wearltnow.dto.response.ProductInventoryResponse;
import com.wearltnow.service.ProductInventoryService;
import com.wearltnow.util.MessageUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventories")
@RequiredArgsConstructor
public class ProductInventoryController {
    private final ProductInventoryService productInventoryService;
    private final MessageUtils messageUtils;

    // Thêm tồn kho mới cho sản phẩm
    @PostMapping
    public ApiResponse<ProductInventoryResponse> addInventory(@RequestBody ProductInventoryCreationRequest request) {
        ProductInventoryResponse response = productInventoryService.addInventory(request);
        return ApiResponse.<ProductInventoryResponse>builder()
                .result(response)
                .build();
    }

    // Cập nhật thông tin tồn kho
    @PutMapping("/{inventoryId}")
    public ApiResponse<ProductInventoryResponse> updateInventory(
            @PathVariable Long inventoryId,
            @RequestBody ProductInventoryUpdationRequest request) {
        ProductInventoryResponse response = productInventoryService.updateInventory(inventoryId, request);
        return ApiResponse.<ProductInventoryResponse>builder()
                .result(response)
                .build();
    }

    // Xóa tồn kho
    @DeleteMapping("/{inventoryId}")
    public ApiResponse<Void> deleteInventory(@PathVariable Long inventoryId) {
        productInventoryService.deleteInventory(inventoryId);
        return ApiResponse.<Void>builder()
                .message(messageUtils.getAttributeMessage("delete.success"))
                .build();
    }

    // Lấy danh sách tồn kho theo sản phẩm
    @GetMapping("/product/{productId}")
    public ApiResponse<List<ProductInventoryResponse>> getInventoriesByProduct(@PathVariable Long productId) {
        List<ProductInventoryResponse> responses = productInventoryService.getInventoriesByProduct(productId);
        return ApiResponse.<List<ProductInventoryResponse>>builder()
                .result(responses)
                .build();
    }

    // Lấy tồn kho theo ID
    @GetMapping("/{inventoryId}")
    public ApiResponse<ProductInventoryResponse> getInventoryById(@PathVariable Long inventoryId) {
        ProductInventoryResponse response = productInventoryService.getInventoryById(inventoryId);
        return ApiResponse.<ProductInventoryResponse>builder()
                .result(response)
                .build();
    }
}
