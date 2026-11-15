
package com.hathingan.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class TestDataCleaner {

    //xóa tài khoản khách hàng kiểm thử theo email
    public void deleteCustomerByEmail(String email) {

        String sql = "DELETE FROM users WHERE email = ? AND role = 'customer'";

        try {
            Class.forName(ConfigReader.get("db.driver"));

            try (Connection connection = DriverManager.getConnection(
                    ConfigReader.get("db.url"),
                    ConfigReader.get("db.username"),
                    ConfigReader.get("db.password"));

                 PreparedStatement statement = connection.prepareStatement(sql)) {

                statement.setString(1, email);

                int rowsDeleted = statement.executeUpdate();

                if (rowsDeleted > 0) {
                    System.out.println(
                            "Đã xóa tài khoản kiểm thử: " + email);
                } else {
                    System.out.println(
                            "Không tìm thấy tài khoản kiểm thử: " + email);
                }
            }

        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(
                    "Không thể xóa tài khoản kiểm thử: " + email, e);
        }
    }

    //xóa tài khoản nhân viên kiểm thử theo email
    public void deleteStaffByEmail(String email) {

        String sql = "DELETE FROM users WHERE email = ? AND role = 'staff'";

        try {
            Class.forName(ConfigReader.get("db.driver"));

            try (Connection connection = DriverManager.getConnection(
                    ConfigReader.get("db.url"),
                    ConfigReader.get("db.username"),
                    ConfigReader.get("db.password"));

                 PreparedStatement statement = connection.prepareStatement(sql)) {

                statement.setString(1, email);

                int rowsDeleted = statement.executeUpdate();

                if (rowsDeleted > 0) {
                    System.out.println(
                            "Đã xóa tài khoản nhân viên kiểm thử: " + email);
                } else {
                    System.out.println("Không tìm thấy tài khoản nhân viên kiểm thử: " + email);
                }
            }

        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException("Không thể xóa tài khoản nhân viên kiểm thử: " + email, e);
        }
    }

    // khôi phục trạng thái đơn hàng kiểm thử về chờ xử lý
    public void restoreOrderStatus(String orderCode) {

        if (orderCode == null || orderCode.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Mã đơn hàng không được để trống");
        }
        String checkOrderSql = "SELECT status FROM orders WHERE order_code = ?";

        String updateOrderSql = "UPDATE orders SET status = 'pending' WHERE order_code = ?";

        try {
            Class.forName(ConfigReader.get("db.driver"));

            try (Connection connection = DriverManager.getConnection(
                    ConfigReader.get("db.url"),
                    ConfigReader.get("db.username"),
                    ConfigReader.get("db.password"))) {

                // kiểm tra đơn hàng có tồn tại không
                String currentStatus;

                try (PreparedStatement statement = connection.prepareStatement(checkOrderSql)) {

                    statement.setString(1, orderCode);

                    try (java.sql.ResultSet rs = statement.executeQuery()) {

                        if (!rs.next()) {
                            throw new SQLException(
                                    "Không tìm thấy đơn hàng kiểm thử: "
                                            + orderCode
                            );
                        }

                        currentStatus = rs.getString("status");
                    }
                }

                //nếu đã ở trạng thái pending thì không cần cập nhật
                if ("pending".equalsIgnoreCase(currentStatus)) {

                    System.out.println("Đơn hàng đã ở trạng thái chờ xử lý: " + orderCode);

                    return;
                }

                //khôi phục trạng thái đơn hàng
                try (PreparedStatement statement = connection.prepareStatement(updateOrderSql)) {

                    statement.setString(1, orderCode);

                    int rowsUpdated = statement.executeUpdate();

                    if (rowsUpdated == 1) {

                        System.out.println("Đã khôi phục đơn hàng về chờ xử lý: " + orderCode);

                    } else {
                        throw new SQLException("Không thể khôi phục trạng thái đơn hàng: "
                                        + orderCode);
                    }
                }
            }

        } catch (ClassNotFoundException | SQLException e) {

            throw new RuntimeException("Không thể khôi phục trạng thái đơn hàng: "
                            + orderCode, e);
        }
    }


    //xóa thương hiệu kiểm thử theo slug
    public void deleteBrandBySlug(String slug) {

        String sql = "DELETE FROM brands WHERE slug = ?";

        try {
            Class.forName(ConfigReader.get("db.driver"));

            try (Connection connection = DriverManager.getConnection(
                    ConfigReader.get("db.url"),
                    ConfigReader.get("db.username"),
                    ConfigReader.get("db.password"));

                 PreparedStatement statement = connection.prepareStatement(sql)) {

                statement.setString(1, slug);

                int rowsDeleted = statement.executeUpdate();

                if (rowsDeleted > 0) {
                    System.out.println("Đã xóa thương hiệu kiểm thử: " + slug);

                } else {
                    System.out.println("Không tìm thấy thương hiệu: " + slug);
                }

            }

        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(
                    "Không thể xóa thương hiệu kiểm thử: " + slug, e);
        }
    }


    public void deleteCategoryBySlug(String slug) {

        String sql = "DELETE FROM categories WHERE slug = ?";

        try {
            Class.forName(ConfigReader.get("db.driver"));

            try (Connection connection = DriverManager.getConnection(
                    ConfigReader.get("db.url"),
                    ConfigReader.get("db.username"),
                    ConfigReader.get("db.password"));

                 PreparedStatement statement = connection.prepareStatement(sql)) {

                statement.setString(1, slug);

                int rowsDeleted = statement.executeUpdate();
                if (rowsDeleted > 0) {
                    System.out.println("Đã xóa danh mục kiểm thử có slug: " + slug);
                }

            }

        } catch (Exception e) {
            throw new RuntimeException(
                    "Không thể xóa danh mục kiểm thử có slug: " + slug, e);
        }
    }



    public void deleteProductByName(String productName) {

        if (productName == null || productName.trim().isEmpty()) {
            return;
        }

        //kiểm tra sản phẩm có tồn tại hay không
        String checkProductSql = "SELECT id FROM products WHERE name = ?";

        // xóa lịch sử giao dịch kho liên quan đến biến thể sản phẩm
        String deleteInventoryTransactionsSql =
                "DELETE it " +
                        "FROM inventory_transactions it " +
                        "JOIN product_variants pv ON it.variant_id = pv.id " +
                        "JOIN products p ON pv.product_id = p.id " +
                        "WHERE p.name = ?";

        //xóa chi tiết nhập hàng liên quan đến biến thể sản phẩm
        String deleteImportItemsSql =
                "DELETE ii " +
                        "FROM import_items ii " +
                        "JOIN product_variants pv ON ii.variant_id = pv.id " +
                        "JOIN products p ON pv.product_id = p.id " +
                        "WHERE p.name = ?";

        //xóa sản phẩm, các biến thể được xóa nhờ ON DELETE CASCADE
        String deleteProductSql = "DELETE FROM products WHERE name = ?";

        try {
            Class.forName(ConfigReader.get("db.driver"));

            try (Connection conn = DriverManager.getConnection(
                    ConfigReader.get("db.url"),
                    ConfigReader.get("db.username"),
                    ConfigReader.get("db.password"))) {

                conn.setAutoCommit(false);

                try {
                    //kiểm tra sản phẩm có tồn tại không
                    boolean productExists;

                    try (PreparedStatement ps = conn.prepareStatement(checkProductSql)) {

                        ps.setString(1, productName);

                        try (java.sql.ResultSet rs = ps.executeQuery()) {
                            productExists = rs.next();
                        }
                    }

                    //nếu sản phẩm đã được xóa trước đó
                    if (!productExists) {

                        conn.commit();

                        System.out.println("Không tìm thấy sản phẩm cần xóa, "
                                        + "có thể đã được dọn dẹp trước đó: "
                                        + productName);

                        return;
                    }

                    //xóa lịch sử giao dịch kho
                    try (PreparedStatement ps = conn.prepareStatement(deleteInventoryTransactionsSql)) {

                        ps.setString(1, productName);

                        int deletedInventoryTransactions = ps.executeUpdate();

                        System.out.println("Số giao dịch kho đã xóa: "
                                        + deletedInventoryTransactions);
                    }

                    //xóa chi tiết nhập hàng
                    try (PreparedStatement ps = conn.prepareStatement(deleteImportItemsSql)) {

                        ps.setString(1, productName);

                        int deletedImportItems = ps.executeUpdate();

                        System.out.println("Số chi tiết nhập hàng đã xóa: "
                                        + deletedImportItems);
                    }

                    //xóa sản phẩm
                    try (PreparedStatement ps = conn.prepareStatement(deleteProductSql)) {

                        ps.setString(1, productName);

                        int deletedProducts = ps.executeUpdate();

                        if (deletedProducts == 0) {
                            throw new SQLException("Không thể xóa sản phẩm kiểm thử: " + productName);
                        }
                    }

                    //xác nhận transaction
                    conn.commit();

                    System.out.println(
                            "Đã xóa sản phẩm kiểm thử: " + productName);

                } catch (SQLException e) {

                    //hoàn tác nếu có lỗi
                    try {
                        conn.rollback();
                    } catch (SQLException rollbackException) {
                        e.addSuppressed(rollbackException);
                    }

                    throw e;
                }
            }

        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(
                    "Lỗi khi xóa sản phẩm kiểm thử: " + productName, e);
        }
    }


    // xóa đơn hàng kiểm thử và thông tin thanh toán liên quan
    public void deleteOrderById(String orderId) {

        if (orderId == null || orderId.trim().isEmpty()) {
            return;
        }

        int id;

        try {
            id = Integer.parseInt(orderId.trim());

            if (id <= 0) {
                throw new IllegalArgumentException(
                        "ID đơn hàng không hợp lệ: " + orderId
                );
            }

        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "ID đơn hàng phải là số nguyên: " + orderId, e
            );
        }

        String checkOrderSql = "SELECT id FROM orders WHERE id = ?";

        String deletePaymentSql = "DELETE FROM payments WHERE order_id = ?";

        String deleteOrderSql = "DELETE FROM orders WHERE id = ?";

        try {
            Class.forName(ConfigReader.get("db.driver"));

            try (Connection connection = DriverManager.getConnection(
                    ConfigReader.get("db.url"),
                    ConfigReader.get("db.username"),
                    ConfigReader.get("db.password"))) {

                connection.setAutoCommit(false);

                try {

                    // kiểm tra đơn hàng có tồn tại không
                    boolean orderExists;

                    try (PreparedStatement statement = connection.prepareStatement(checkOrderSql)) {

                        statement.setInt(1, id);

                        try (java.sql.ResultSet rs = statement.executeQuery()) {
                            orderExists = rs.next();
                        }
                    }

                    // đơn hàng đã được dọn dẹp thì không cần xóa lại
                    if (!orderExists) {

                        connection.commit();

                        System.out.println("Không tìm thấy đơn hàng cần xóa: " + id);

                        return;
                    }

                    // xóa thông tin thanh toán trước
                    try (PreparedStatement statement = connection.prepareStatement(deletePaymentSql)) {

                        statement.setInt(1, id);

                        int deletedPayments = statement.executeUpdate();

                        System.out.println("Số bản ghi thanh toán đã xóa: " + deletedPayments);
                    }

                    // xóa đơn hàng sau khi đã xóa thanh toán
                    try (PreparedStatement statement = connection.prepareStatement(deleteOrderSql)) {

                        statement.setInt(1, id);

                        int deletedOrders = statement.executeUpdate();

                        if (deletedOrders == 0) {
                            throw new SQLException(
                                    "Không thể xóa đơn hàng có ID: " + id);
                        }
                    }

                    connection.commit();

                    System.out.println(
                            "Đã xóa đơn hàng kiểm thử có ID: " + id);

                } catch (SQLException e) {

                    // hoàn tác nếu một trong các thao tác xóa thất bại
                    try {
                        connection.rollback();
                    } catch (SQLException rollbackException) {
                        e.addSuppressed(rollbackException);
                    }

                    throw e;
                }
            }

        } catch (ClassNotFoundException | SQLException e) {

            throw new RuntimeException(
                    "Không thể xóa đơn hàng kiểm thử có ID: " + id, e);
        }
    }


}
