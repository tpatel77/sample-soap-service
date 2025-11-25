package com.example.demo.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DrugCodedForPAandREM", propOrder = {
        "productCode"
})
public class DrugCoded {

    @XmlElement(name = "ProductCode", required = true)
    protected ProductCode productCode;

    public ProductCode getProductCode() {
        return productCode;
    }

    public void setProductCode(ProductCode value) {
        this.productCode = value;
    }

}
