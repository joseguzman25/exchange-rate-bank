package org.tc.demo;

public class TipoCambioResponse {
    public Data data;

    public static class Data {
        public String fecha;
        public double compra;
        public double venta;
    }
}
