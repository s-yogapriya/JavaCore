
package com.warranty.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import javax.xml.XMLConstants;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;

import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.net.URL;

@WebServlet(urlPatterns = {"/signin", "/signup"})
public class AuthPageServlet extends HttpServlet {

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {

        String path = request.getServletPath();

        String stylesheet;

        if ("/signin".equals(path)) {
            stylesheet = "/WEB-INF/xslt/signin.xsl";
        } else if ("/signup".equals(path)) {
            stylesheet = "/WEB-INF/xslt/signup.xsl";
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        response.setContentType("text/html;charset=UTF-8");

        try {
            URL stylesheetUrl =
                    getServletContext().getResource(stylesheet);

            if (stylesheetUrl == null) {
                throw new ServletException(
                        "XSLT resource not found: " + stylesheet
                );
            }

            TransformerFactory factory =
                    TransformerFactory.newInstance();

            factory.setFeature(
                    XMLConstants.FEATURE_SECURE_PROCESSING,
                    true
            );

            factory.setAttribute(
                    XMLConstants.ACCESS_EXTERNAL_DTD,
                    ""
            );

            factory.setAttribute(
                    XMLConstants.ACCESS_EXTERNAL_STYLESHEET,
                    ""
            );

            try (InputStream xslStream =
                         stylesheetUrl.openStream()) {

                StreamSource xslSource =
                        new StreamSource(xslStream);

                xslSource.setSystemId(
                        stylesheetUrl.toExternalForm()
                );

                Transformer transformer =
                        factory.newTransformer(xslSource);

                StreamSource xmlSource =
                        new StreamSource(
                                new StringReader("<page/>")
                        );

                transformer.transform(
                        xmlSource,
                        new StreamResult(response.getWriter())
                );
            }

        } catch (Exception exception) {

            log("Failed to render authentication page: " + stylesheet,
                    exception);

            throw new ServletException(
                    "Unable to render authentication page: " + stylesheet,
                    exception
            );
        }
    }
}
