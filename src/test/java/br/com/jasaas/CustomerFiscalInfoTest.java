package br.com.jasaas;

import br.com.jasaas.entity.CustomerFiscalInfo;
import br.com.jasaas.enumeration.SimpleNationalIbsCbsTaxRegime;
import br.com.jasaas.enumeration.SimpleNationalType;
import br.com.jasaas.util.JsonUtil;
import org.junit.Assert;
import org.junit.Test;

public class CustomerFiscalInfoTest {

    @Test
    public void serializeSimpleNationalWithoutDeprecatedField() {
        CustomerFiscalInfo info = new CustomerFiscalInfo();
        info.setEmail("fiscal@empresa.com.br");
        info.setSimpleNationalType(SimpleNationalType.ME_EPP);
        info.setSimpleNationalIbsCbsTaxRegime(SimpleNationalIbsCbsTaxRegime.IBS_CBS_SIMPLE_NATIONAL);

        String json = JsonUtil.toJSON(info);

        Assert.assertTrue(json.contains("\"simpleNationalType\":\"ME_EPP\""));
        Assert.assertTrue(json.contains("\"simpleNationalIbsCbsTaxRegime\":\"IBS_CBS_SIMPLE_NATIONAL\""));
        Assert.assertFalse(json.contains("simplesNacional"));
    }

    @Test
    public void deserializeSimpleNational() {
        CustomerFiscalInfo info = (CustomerFiscalInfo) JsonUtil.parse("{\"simplesNacional\":true,"
                + "\"simpleNationalType\":\"PENDING\",\"simpleNationalIbsCbsTaxRegime\":\"IBS_CBS_REGULAR\"}",
                CustomerFiscalInfo.class);

        Assert.assertEquals(SimpleNationalType.PENDING, info.getSimpleNationalType());
        Assert.assertEquals(SimpleNationalIbsCbsTaxRegime.IBS_CBS_REGULAR, info.getSimpleNationalIbsCbsTaxRegime());
    }
}
