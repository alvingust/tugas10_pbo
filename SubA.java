public class SubA extends SuperClass {
    String khususA;

    public void setKhususA(String k) { khususA = k; }

    @Override
    public String info() {
        return "Data1: " + data1 + ", Data2: " + data2 + ", KhususA: " + khususA;
    }
}
