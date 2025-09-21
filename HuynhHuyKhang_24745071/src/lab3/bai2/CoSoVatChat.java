package lab3.bai2;

public abstract class CoSoVatChat {
	private String ma;
    private ChatLieu chatLieu;
    private KichCo kichCo;
    private int soChan;

    public CoSoVatChat(String ma, ChatLieu chatLieu, KichCo kichCo, int soChan) {
        setMa(ma);
        setChatLieu(chatLieu);
        setKichCo(kichCo);
        setSoChan(soChan);
    }

    public String getMa() { return ma; }
    public void setMa(String ma) {
        if (ma == null || ma.trim().isEmpty())
            throw new IllegalArgumentException("Mã không được rỗng");
        this.ma = ma;
    }

    public ChatLieu getChatLieu() { return chatLieu; }
    public void setChatLieu(ChatLieu chatLieu) {
        if (chatLieu == null)
            throw new IllegalArgumentException("Chất liệu không được null");
        this.chatLieu = chatLieu;
    }

    public KichCo getKichCo() { return kichCo; }
    public void setKichCo(KichCo kichCo) {
        if (kichCo == null)
            throw new IllegalArgumentException("Kích cỡ không được null");
        this.kichCo = kichCo;
    }

    public int getSoChan() { return soChan; }
    public void setSoChan(int soChan) {
        if (soChan <= 0)
            throw new IllegalArgumentException("Số chân phải > 0");
        this.soChan = soChan;
    }

    public abstract double canNang();

    @Override
    public String toString() {
        return "Ma=" + ma + ", ChatLieu=" + chatLieu + ", KichCo=" + kichCo + ", SoChan=" + soChan;
    }
}
