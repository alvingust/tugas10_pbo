public class SubB extends SuperClass {
    String khususB;

    public void setKhususB(String k) { khususB = k; }

    @Override
    public String info() {
        return "Data1: " + data1 + ", Data2: " + data2 + ", KhususB: " + khususB;
    }
}
