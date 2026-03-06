public class Main {
    public static void main(String[] args) {
        // 1. สร้างออบเจ็กต์ Xpay และเซ็ตค่าต่างๆ
        Xpay xpay = new XpayImpl();
        xpay.setCreditCardNo("4789565874102365");
        xpay.setCustomerName("ลุงข้างบ้าน");
        xpay.setCardExpMonth("09");
        xpay.setCardExpYear("99");
        xpay.setCardCVVNo((short) 235);
        xpay.setAmount(2565.23);

        // 2. ส่ง Xpay เข้าไปใน Adapter เพื่อให้ทำงานแบบ PayD ได้
        PayD payD = new XpayToPayDAdapter(xpay);

        // 3. ปริ้นท์ค่าออกมาทดสอบผ่านเมธอดของ PayD
        System.out.println("Credit Card Number: " + payD.getCreditCardNo());
        System.out.println("Card Owner Name: " + payD.getCardOwnerName());
        System.out.println("Card Expiry Date: " + payD.getCardExpMonthYear());
        System.out.println("CVV: " + payD.getCVVNo());
        System.out.println("Total Amount: " + payD.getTotalAmount());
    }
}