package org.braun.cookbook.web.im;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.HttpConstraint;
import jakarta.servlet.annotation.HttpMethodConstraint;
import jakarta.servlet.annotation.ServletSecurity;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/forcelogin")
@ServletSecurity(
  value = @HttpConstraint(rolesAllowed = {"user"}),
  httpMethodConstraints = {
    @HttpMethodConstraint(
      value = "GET", 
      rolesAllowed = {"user"}),
    @HttpMethodConstraint(     
      value = "POST", 
      rolesAllowed = {"user"})
  })
public class ForceLoginServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String result = """
                        <html>
                            <head>
                                <meta charset="UTF-8"/>
                            </head>
                            <body>
                                <script type="text/javascript">
                                    window.location.replace("%s/page/recipe/search.xhtml");
                                </script>
                        </body>
                        </html>""".formatted(req.getContextPath());
        resp.setContentType("text/html");
        resp.getOutputStream().write(result.getBytes());
    }
}