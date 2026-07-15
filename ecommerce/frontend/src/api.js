import axios from "axios";

const url = "http://localhost:8080/api/products";

export const getproduct = () => axios.get(url);

export const cartProducts = () => axios.get("http://localhost:8080/api/cart");

export const sendtocart = (cartItems) => {
    return axios.post('http://localhost:8080/api/cart', cartItems, {
        headers: {
            "Content-Type": "application/json"
        }
    });
}

export const deleteFromCart = (productid) => {
    return axios.delete(`http://localhost:8080/api/cart/product/${productid}`);
}