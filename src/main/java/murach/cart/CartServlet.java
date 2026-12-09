package murach.cart;

import java.io.IOException;
import java.util.ArrayList;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import murach.business.Cart;
import murach.business.LineItem;
import murach.business.Product;
import murach.data.ProductIO;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        ServletContext sc = getServletContext();
        HttpSession session = request.getSession();

        String action = request.getParameter("action");
        if (action == null) {
            action = "cart";
        }

        String path = sc.getRealPath("/WEB-INF/products.txt");

        String url;
        if (action.equals("cart")) {
            String productCode = request.getParameter("productCode");
            String quantityString = request.getParameter("quantity");

            Cart cart = (Cart) session.getAttribute("cart");
            if (cart == null) {
                cart = new Cart();
            }

            Product product = ProductIO.getProduct(productCode, path);
            if (product != null) {
                int quantity = 1;
                boolean isUpdateOrRemove = (quantityString != null);

                if (isUpdateOrRemove) {
                    try {
                        quantity = Integer.parseInt(quantityString.trim());
                        if (quantity < 0) {
                            quantity = 1;
                        }
                    } catch (NumberFormatException nfe) {
                        quantity = 1;
                    }
                } else {
                    for (LineItem item : cart.getItems()) {
                        if (item.getProduct() != null && item.getProduct().getCode().equals(productCode)) {
                            quantity = item.getQuantity() + 1;
                            break;
                        }
                    }
                }

                LineItem lineItem = new LineItem(product, quantity);
                if (quantity > 0) {
                    cart.addItem(lineItem);
                } else if (quantity == 0) {
                    cart.removeItem(lineItem);
                }
            }

            session.setAttribute("cart", cart);
            url = "/cart/cart.jsp";
        } else if (action.equals("checkout")) {
            url = "/cart/checkout.jsp";
        } else {
            if (session.getAttribute("products") == null) {
                ArrayList<Product> products = ProductIO.getProducts(path);
                session.setAttribute("products", products);
            }
            url = "/cart/index.jsp";
        }

        sc.getRequestDispatcher(url).forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}
