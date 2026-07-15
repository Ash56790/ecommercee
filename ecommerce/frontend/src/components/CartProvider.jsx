import React, { useState, useEffect, useContext, createContext } from 'react';
import { sendtocart, cartProducts, deleteFromCart } from '../api';

const CartContext = createContext();

const mergeProducts = (data) => {
  const merged = {};
  data.forEach((item) => {
    const productId = item.product.id;
    if (merged[productId]) {
      merged[productId].quantity += item.quantity;
    } else {
      merged[productId] = { ...item };
    }
  });
  return Object.values(merged);
};

export function CartProvider({ children }) {
    const [cart, setCart] = useState([]);

  useEffect(() => {
    cartProducts()
      .then((res) => setCart(mergeProducts(res.data)))
      .catch((err) => console.error("Cart fetch error:", err));
  }, []);

  const addtocart = (product) => {
    const cartItems = {
      productId: product.id,
      quantity: 1
    };
    sendtocart(cartItems)
      .then(() => {
        cartProducts()
          .then((res) => setCart(mergeProducts(res.data)))
          .catch((err) => console.error("error:", err));
      })
      .catch((err) => console.error("error:", err));
  };

  const deleteCartItems = (productId) => {
    deleteFromCart(productId)
      .then(() => {
        cartProducts()
          .then((res) => setCart(mergeProducts(res.data)))
          .catch((err) => console.error("error:", err));
      })
      .catch((err) => console.error("error:", err));
  };

  return (
    <CartContext.Provider value={{ cart, setCart, addtocart, deleteCartItems }}>
      {children}
    </CartContext.Provider>
  );
  // all your state and functions here
}


export function useCart() {
  return useContext(CartContext);
} 