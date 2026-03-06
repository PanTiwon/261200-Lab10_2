public class XpayToPayDAdapter implements PayD {
    private final Xpay xpay;

    // Constructor รับ Xpay เข้ามาเพื่อทำการปรับแปลง (Adapt)
    public XpayToPayDAdapter(Xpay xpay) {
        this.xpay = xpay;
    }

    @Override
    public long getCreditCardNo() {
        return Long.parseLong(xpay.getCreditCardNo());
    }

    @Override
    public void setCreditCardNo(long creditCardNo) {
        xpay.setCreditCardNo(String.valueOf(creditCardNo));
    }

    @Override
    public String getCardOwnerName() {
        return xpay.getCustomerName();
    }

    @Override
    public void setCardOwnerName(String cardOwnerName) {
        xpay.setCustomerName(cardOwnerName);
    }

    @Override
    public String getCardExpMonthYear() {
        // รวม Month และ Year เข้าด้วยกันคั่นด้วย "/"
        return xpay.getCardExpMonth() + "/" + xpay.getCardExpYear();
    }

    @Override
    public void setCardExpMonthYear(String cardExpMonthYear) {
        // แยก String กลับไปเป็น Month และ Year
        if (cardExpMonthYear != null && cardExpMonthYear.contains("/")) {
            String[] parts = cardExpMonthYear.split("/");
            xpay.setCardExpMonth(parts[0]);
            xpay.setCardExpYear(parts[1]);
        }
    }

    @Override
    public Integer getCVVNo() {
        // แปลง Short เป็น Integer
        return xpay.getCardCVVNo() != null ? xpay.getCardCVVNo().intValue() : null;
    }

    @Override
    public void setCVVNo(Integer cVVNo) {
        // แปลง Integer กลับเป็น Short
        xpay.setCardCVVNo(cVVNo != null ? cVVNo.shortValue() : null);
    }

    @Override
    public Double getTotalAmount() {
        return xpay.getAmount();
    }

    @Override
    public void setTotalAmount(Double totalAmount) {
        xpay.setAmount(totalAmount);
    }
}