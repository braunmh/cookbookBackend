package org.braun.cookbook.backend.crawler;

import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionManagement;
import jakarta.ejb.TransactionManagementType;
import jakarta.inject.Named;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import static org.braun.cookbook.backend.crawler.CrawlerBase.LOG;
import org.braun.cookbook.backend.model.BackgroundJobType;
import org.braun.cookbook.backend.model.JsonFilter;
import org.braun.cookbook.backend.model.Recipe;
import org.braun.cookbook.backend.model.RecipeLd;
import static org.braun.cookbook.backend.model.RecipeLd.getRecipeFromJson;
import org.braun.cookbook.backend.model.recipeLd.Text;
import org.braun.cookbook.common.EndOfProcessing;
import org.ccil.cowan.tagsoup.Parser;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.XMLFilterImpl;

/**
 *
 * @author mbraun
 */
@Named("umschauCrawler")
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class UmschauCrawler extends Crawler {

    @Override
    protected String getPathParent(Recipe recipe, UrlString url) {
        LocalDateTime ldt = (null != recipe.getPublished() && recipe.getPublished() > 0)
                ? LocalDateTime.ofEpochSecond(recipe.getPublished() / 1000, 0, ZoneOffset.UTC)
                : LocalDateTime.now();
        return "umschau/" + ldt.getYear();
    }

    @Override
    protected String getPathParent() {
        Calendar now = Calendar.getInstance();
        return "umschau/" + now.get(Calendar.YEAR);
    }

    @Override
    protected Recipe getRecipe(UrlString url) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url.getUrl()))
                .GET()
                .build();
        try (HttpClient client = HttpClient.newBuilder()
                .followRedirects(HttpClient.Redirect.NORMAL)
                .build();
            InputStream inputStream = client.send(request, HttpResponse.BodyHandlers.ofInputStream()).body();) {
            Parser parser = new Parser();
            parser.setFeature(Parser.namespacePrefixesFeature, false);
            InputSource inputSource = new InputSource(inputStream);

            JsonFilter jsonFilter = new JsonFilter();
            jsonFilter.setParent(parser);

            KeywordFilter keywordFilter = new KeywordFilter();
            keywordFilter.setParent(jsonFilter);
            
            keywordFilter.parse(inputSource);

            RecipeLd recipeLd = getRecipeFromJson(jsonFilter.getJson());
            if (recipeLd == null) {
                return null;
            }
            recipeLd.setRecipeCategory(new Text().addAll(keywordFilter.getKeywords()));
            String author = (recipeLd.getAuthor() != null && recipeLd.getAuthor().getName() != null)
                    ? " (" + recipeLd.getAuthor().getName() + ")"
                    : "";
            return toRecipe(recipeLd, "Apotheken-Umschau" + author);
        } catch (SAXException | IOException | InterruptedException e) {
            LOG.error("execute failed with", e);
        }
        return null;
    }

    @Override
    protected List<UrlString> getNewRecipes() {
        String prefix = "https://www.apotheken-umschau.de";
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(prefix + "/gesund-bleiben/ernaehrung/rezepte/"))
                .GET()
                .build();
        NewRecipesFilter newRecipesFilter = new NewRecipesFilter(prefix);
        try (HttpClient client = HttpClient.newBuilder()
                .followRedirects(HttpClient.Redirect.NORMAL)
                .connectTimeout(Duration.ofSeconds(20))
                .build();
            InputStream inputStream = client.send(request, HttpResponse.BodyHandlers.ofInputStream()).body();) {
            if (inputStream != null) {
                Parser reader = new Parser();
                reader.setFeature(Parser.namespacePrefixesFeature, false);
                InputSource inputSource = new InputSource(inputStream);
                newRecipesFilter.setParent(reader);
                
                newRecipesFilter.parse(inputSource);
            }
        } catch (EndOfProcessing e) {
            // ignore
        } catch (SAXException | IOException | InterruptedException e) {
            LOG.error("execute failed with", e);
        }
        return new ArrayList<>(newRecipesFilter.getUrls());
    }

    @Override
    public BackgroundJobType getTaskName() {
        return BackgroundJobType.UmschauCrawler;
    }
    
    class NewRecipesFilter extends XMLFilterImpl {

        enum Step {parse, href}
        
        private final Set<UrlString> urls;
        
        private int stack = 0;
        
        private Step step;
        private final String prefix;
        
        public NewRecipesFilter(String prefix) {
            this.prefix = prefix;
            urls = new HashSet<>();
            step = Step.parse;
        }
        
        @Override
        public void startElement(String uri, String localName, String qName, Attributes atts) throws SAXException {
            stack++;
            if (step == Step.parse) {
                if ("div".equals(qName) && "module module-small alphabetical".equals(atts.getValue("class"))) {
                    step = Step.href;
                    stack = 0;
                }
            } else {
                if ("a".equals(qName)) {
                    String url = atts.getValue("href");
                    if (!prefix.equals(url)) {
                        urls.add(new UrlString(prefix + atts.getValue("href")));
                    }
                }
            }
        }

        @Override
        public void endElement(String uri, String localName, String qName) throws SAXException {
            stack--;
            if (stack <= 0) {
                throw new EndOfProcessing();
            }
        }

        public Set<UrlString> getUrls() {
            return urls;
        }
        
    }
    
    class KeywordFilter extends XMLFilterImpl {
        private final List<String> keywords;
        
        public KeywordFilter() {
            keywords = new ArrayList<>();
        }

        @Override
        public void startElement(String uri, String localName, String qName, Attributes atts) throws SAXException {
            if ("meta".equals(qName) && "keywords".equals(atts.getValue("name"))) {
                String temp = atts.getValue("content");
                if (temp != null) {
                    for (String value : temp.split(",")) {
                        keywords.add(value.trim());
                    }
                }
            }
        }

        public List<String> getKeywords() {
            return keywords;
        }
        
    }
}
