//package com.wearltnow.service;
//
//import com.wearltnow.dto.request.CartItemRequest;
//import com.wearltnow.dto.response.CartItemResponse;
//import com.wearltnow.exception.AppException;
//import com.wearltnow.exception.ErrorCode;
//import com.wearltnow.mapper.CartItemMapper;
//import com.wearltnow.model.CartItem;
//import com.wearltnow.model.Product;
//import com.wearltnow.model.User;
//import com.wearltnow.repository.CartItemRepository;
//import com.wearltnow.repository.ProductRepository;
//import com.wearltnow.repository.UserRepository;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//
//import java.math.BigDecimal;
//import java.util.List;
//import java.util.stream.Collectors;
//
//@Service
//@RequiredArgsConstructor
//public class CartService {
//
//    private final CartItemRepository cartItemRepository;
//    private final UserRepository userRepository;
//    private final ProductRepository productRepository;
//    private final CartItemMapper cartItemMapper;
//
//    public List<CartItemResponse> getCartItems(Long userId) {
//        User user = userRepository.findById(userId)
//                .orElseThrow(() -> new RuntimeException("User not found"));
//
//        List<CartItem> cartItems = cartItemRepository.findByUser(user);
//        return cartItems.stream()
//                .map(this::convertToCartItemResponse)
//                .collect(Collectors.toList());
//    }
//
//    // Thêm mục vào giỏ hàng
//    public CartItemResponse addToCart(CartItemRequest request) {
//        User user = userRepository.findById(request.getUserId())
//                .orElseThrow(() -> new AppException(ErrorCode.USER_NOTFOUND));
//
//        Product product = productRepository.findById(request.getProductId())
//                .orElseThrow(() -> new AppException(ErrorCode.PRODUCT_NOTFOUND));
//
//        // Kiểm tra nếu mục đã tồn tại trong giỏ hàng
//        CartItem cartItem = cartItemRepository.findByUserAndProduct(user, product);
//        if (cartItem != null) {
//            // Nếu đã tồn tại, cập nhật số lượng
//            cartItem.setQuantity(cartItem.getQuantity() + request.getQuantity());
//        } else {
//            // Nếu chưa tồn tại, tạo mục mới
//            cartItem = cartItemMapper.toEntity(request);
//        }
//        cartItemRepository.save(cartItem);
//        return cartItemMapper.toResponse(cartItem);
//    }
//
//
//    // Xóa mục khỏi giỏ hàng
//    public void removeFromCart(Long userId, Product productId) {
//        User user = userRepository.findById(userId)
//                .orElseThrow(() -> new RuntimeException("User not found"));
//
//        CartItem cartItem = cartItemRepository.findByUserAndProduct(user, productId);
//        if (cartItem != null) {
//            cartItemRepository.delete(cartItem);
//        } else {
//            throw new RuntimeException("Item not found in cart");
//        }
//    }
//
//    public void clearCart(Long userId) {
//        // Lấy danh sách các mục trong giỏ hàng của người dùng
//        List<CartItem> cartItems = cartItemRepository.findByUserId(userId);
//
//        // Xóa tất cả các mục trong giỏ hàng
//        cartItemRepository.deleteAll(cartItems);
//    }
//
//
//    // Chuyển đổi CartItem sang CartItemResponse
//    private CartItemResponse convertToCartItemResponse(CartItem cartItem) {
//        // Kiểm tra xem sản phẩm có tồn tại không
//        if (cartItem.getProduct() == null) {
//            throw new AppException(ErrorCode.PRODUCT_NOTFOUND); // Hoặc xử lý lỗi phù hợp
//        }
//
//        return new CartItemResponse(
//                cartItem.getUser().getUserId(), // Lấy ID người dùng
//                cartItem.getProductId(), // Lấy ID sản phẩm
//                cartItem.getQuantity(), // Lấy số lượng
//                cartItem.getProduct().getName(), // Lấy tên sản phẩm
//                BigDecimal.valueOf(cartItem.getProduct().getPrice()) // Lấy giá sản phẩm
//        );
//    }
//}
