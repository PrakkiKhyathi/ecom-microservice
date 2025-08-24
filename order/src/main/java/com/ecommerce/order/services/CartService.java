package com.ecommerce.order.services;

//import com.ecom.app.model.Product;
//import com.ecom.app.model.User;
//import com.ecom.app.repository.ProductRepository;
//import com.ecom.app.repository.UserRepository;
import com.ecommerce.order.dtos.CartItemRequest;
import com.ecommerce.order.models.CartItem;
import com.ecommerce.order.repository.CartItemRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class CartService {
//    private final UserRepository userRepository;
    private final CartItemRepository cartItemRepository;
//    private final ProductRepository productRepository;

    public boolean addToCart(String userId, CartItemRequest request) {
//        Optional<Product> productOpt=productRepository.findById(request.getProductId());
//        if(productOpt.isEmpty())
//            return false;
//        Product product=productOpt.get();
//        if(product.getStockQuantity()<request.getQuantity())
//            return false;
//        Optional<User> userOpt=userRepository.findById(Long.valueOf(userId));
//        if(userOpt.isEmpty())
//            return false;
//        User user=userOpt.get();
        CartItem existingCartItem=cartItemRepository.findByUserIdAndProductId(userId, request.getProductId());
        if(existingCartItem!=null)
        {
            existingCartItem.setQuantity(existingCartItem.getQuantity()+1);
            existingCartItem.setPrice(BigDecimal.valueOf(1000.00));
            cartItemRepository.save(existingCartItem);
        }
        else{
            CartItem cartItem=new CartItem();
            cartItem.setUserId(userId);
            cartItem.setProductId(request.getProductId());
            cartItem.setQuantity(request.getQuantity());
            cartItem.setPrice(BigDecimal.valueOf(1000.00));
            cartItemRepository.save(cartItem);
        }
        return true;
    }

    public boolean deleteItemFromCart(String userId,String productId) {
        CartItem cartItem=cartItemRepository.findByUserIdAndProductId(userId,productId);
        if(cartItem!=null)
        {
            cartItemRepository.delete(cartItem);
            return true;
        }
        return false;
    }

    public List<CartItem> fetchCartItems(String userId) {
        return cartItemRepository.findByUserId(userId);

    }

    public void clearCart(String userId) {
        cartItemRepository.deleteByUserId(userId);
    }
}
