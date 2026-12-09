package util;

public record ClearanceData(String offerEan, String productEan, String description, double price, double originalPrice, int stock, String endTime, String imageUrl) {
}
