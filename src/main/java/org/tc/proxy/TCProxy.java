package org.tc.proxy;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class TCProxy {

    private String fecha;
    private Double sunat;
    private Double compra;
    private Double venta;
}