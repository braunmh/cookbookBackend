package org.braun.cookbook.web.converter;

import java.util.Base64;
import org.braun.cookbook.backend.model.recipe.Description;
import org.braun.cookbook.backend.model.recipe.Paragraph;
import org.junit.jupiter.api.Test;

/**
 *
 * @author mbraun
 */
public class DescriptionConverterTest {
    
    @Test
    public void test() {
        try {
            DescriptionConverter descriptionConverter = new DescriptionConverter();
            Description description = new Description();
            Paragraph p = new Paragraph();
            p.setValue("Ausser Spesen nichts gewesen");
            description.add(p);
            p = new Paragraph();
            p.setValue("Aber der versuch war es wert.");
            description.add(p);
            System.out.println(descriptionConverter.getAsString(null, null, description));
        } catch (Exception e) {
            e.printStackTrace(System.out);
        } 
    }
    
    @Test
    public void schaff()  {
        String accessToken = "eyJhbGciOiJSUzI1NiIsInR5cCIgOiAiSldUIiwia2lkIiA6ICJMMGM5ZmUwdjgzQ3VYWTZ2bXYyaVJtQmM4VmxvdkZkbG8yR29IajN6YnZFIn0.eyJleHAiOjE3OTE4MTA3MjcsImlhdCI6MTc5MTgxMDEyNywiYXV0aF90aW1lIjoxNzkxODEwMTI3LCJqdGkiOiJhMmFjZDhhNC01NzNhLTRjZGUtYWFlMS02NmZmN2ZjMWM4MTEiLCJpc3MiOiJodHRwOi8vMTI3LjAuMC4xOjYwODAvcmVhbG1zL3F1YXJrdXMiLCJhdWQiOiJhY2NvdW50Iiwic3ViIjoiZDVkZDJlZjctNTA3OS00MTAxLWFkZWEtNTAyYTE4YzA3NjRjIiwidHlwIjoiQmVhcmVyIiwiYXpwIjoidXBjLWJrYS1pYmVhIiwic2lkIjoiMDBmYTNjYjMtNjA5Ny00YjhmLTkyMTAtZDlmMDQ5NGVlMjc5IiwiYWNyIjoiMSIsImFsbG93ZWQtb3JpZ2lucyI6WyIvKiJdLCJyZWFsbV9hY2Nlc3MiOnsicm9sZXMiOlsib2ZmbGluZV9hY2Nlc3MiLCJkZWZhdWx0LXJvbGVzLXF1YXJrdXMiLCJ1bWFfYXV0aG9yaXphdGlvbiJdfSwicmVzb3VyY2VfYWNjZXNzIjp7ImFjY291bnQiOnsicm9sZXMiOlsibWFuYWdlLWFjY291bnQiLCJtYW5hZ2UtYWNjb3VudC1saW5rcyIsInZpZXctcHJvZmlsZSJdfX0sInNjb3BlIjoib3BlbmlkIHByb2ZpbGUgZW1haWwiLCJhZGRyZXNzIjp7fSwiZW1haWxfdmVyaWZpZWQiOmZhbHNlLCJuYW1lIjoiTWljaGFlbCBCcmF1biIsImdyb3VwcyI6WyJvZmZsaW5lX2FjY2VzcyIsImRlZmF1bHQtcm9sZXMtcXVhcmt1cyIsInVtYV9hdXRob3JpemF0aW9uIl0sInByZWZlcnJlZF91c2VybmFtZSI6Im1icmF1biIsImdpdmVuX25hbWUiOiJNaWNoYWVsIiwiZmFtaWx5X25hbWUiOiJCcmF1biIsImVtYWlsIjoiYnJhdW4uaC5taWNoYWVsQGdtYWlsLmNvbSJ9.TEvkKMDeC1JpN21Zhza8mEo_9m7Hg7jTxoVcnCZDR77jCdEr9SAnPD8ESlw8jGK4-9e93VCuZHW6pJtDr5uDCYwvkW94CYhZ5dVqkbXT57NxtdDTFTXYGWJfFmnqtQTZJqnlZ8mOqwjf0m5neYGOQo27BUOr_Yp-SjGmBJLeWKSKnZNKGM0EE1be9v-eCQgn0lyBEgewnfuQJ7kva0PXWlPqBUFpQiEuLJHZ9-HC83y8JXsGNh7sCZKsGhCwKzH4Bniz_OC57MlmaW3ao23NXYoZ9uh55nB4Z_bkFqu_WXbPu6RapNkdeTZ89irP5URmRRpnK1BCRcdTW46hXZOIgQ";
        String[] parts = accessToken.split("\\.");
        for (int i=0; i < 2 && i < parts.length; i++) {
            String temp = new String(Base64.getDecoder().decode(parts[i]));
            System.out.println(temp);
        }
    }
}
