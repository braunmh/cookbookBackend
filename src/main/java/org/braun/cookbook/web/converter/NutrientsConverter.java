package org.braun.cookbook.web.converter;

import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.ConverterException;
import jakarta.faces.convert.FacesConverter;
import org.apache.commons.lang3.StringUtils;
import org.braun.cookbook.backend.model.recipe.Nutrients;

/**
 *
 * @author mbraun
 */
@FacesConverter(value = "nutrientsConverter")
public class NutrientsConverter implements Converter<Nutrients> {

    @Override
    public Nutrients getAsObject(FacesContext fc, UIComponent uic, String value) {
        if (StringUtils.isAllBlank(value)) {
            return null;
        }
        
        Nutrients result = new Nutrients(value);
        if (result.isEmpty()) {
            throw new ConverterException("Die Nährwertangaben entsprechen nicht dem geforderten Format.");
        }
        return result;
    }

    @Override
    public String getAsString(FacesContext fc, UIComponent uic, Nutrients value) {
        if (value == null) {
            return null;
        }
        return value.toText();
    }
    
}
