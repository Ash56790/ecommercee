package com.example.demo.service;

import com.example.demo.entity.Cart;
import com.example.demo.entity.Product;
import com.example.demo.repository.CartRepository;
import com.example.demo.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {

    private final ProductRepository productRepository;
    private final CartRepository cartRepository;

    public CartService(ProductRepository productRepository, CartRepository cartRepository) {
        this.productRepository = productRepository;
        this.cartRepository = cartRepository;


    }
    public Cart addToCart(Long productId , int quantity)
    {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        Cart cartItem = new Cart(product,quantity);
        return cartRepository.save(cartItem);
    }
    // In CartService.java - add the 's'
    public List<Cart> getAllCarts() {
        return cartRepository.findAll();
    }
    public void removeCartByProductId(Long productId)
    {
        List<Cart> cartItems = cartRepository.findByProductId(productId);
        if(cartItems.isEmpty())
        {
            throw new RuntimeException("No Cart Items found for Product ID " + productId);
        }
        cartRepository.deleteAll(cartItems);
    }

}
