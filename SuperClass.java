public abstract class SuperClass {
    protected String data1;
    protected String data2;

    public void setData1(String d) { data1 = d; }
    public void setData2(String d) { data2 = d; }
    public String getData1() { return data1; }
    public String getData2() { return data2; }

    public abstract String info();
}
