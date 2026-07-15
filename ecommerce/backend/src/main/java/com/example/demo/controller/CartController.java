package com.example.demo.controller;

import com.example.demo.dto.CartItemRequest;
import com.example.demo.entity.Cart;
import com.example.demo.service.CartService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CartController {

    private final CartService service;

    public CartController(CartService service) {
        this.service = service;
    }

    // POST /api/cart
    @PostMapping("/cart")
    public ResponseEntity<Cart> addToCart(@RequestBody CartItemRequest cartItem) {
        Cart cart = service.addToCart(cartItem.getProductId(), cartItem.getQuantity());
        return new ResponseEntity<>(cart, HttpStatus.CREATED);
    }

    // GET /api/cart
    @GetMapping("/cart")
    public ResponseEntity<List<Cart>> getCartItems() {
        List<Cart> cartItems = service.getAllCarts();
        return new ResponseEntity<>(cartItems, HttpStatus.OK);
    }

    // DELETE /api/cart/product/{productId}
    @DeleteMapping("/cart/product/{productId}")
    public ResponseEntity<Void> removeFromCart(@PathVariable Long productId) {
        service.removeCartByProductId(productId);
        return ResponseEntity.noContent().build();
    }
}