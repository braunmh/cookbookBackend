package org.braun.cookbook.backend.crawler;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.apache.zookeeper.ServerAdminClient;
import org.braun.cookbook.backend.model.BackgroundJobType;
import org.braun.cookbook.backend.model.JobResult;
import org.braun.cookbook.backend.model.JobStatus;
import org.braun.cookbook.backend.model.Keyword;
import org.braun.cookbook.backend.model.Recipe;
import org.braun.cookbook.backend.model.recipe.Category;
import org.braun.cookbook.backend.process.BaseTest;
import org.braun.cookbook.backend.process.KeywordFactory;
import org.junit.jupiter.api.Test;

/**
 *
 * @author mbraun
 */
public class CrawlerTest extends BaseTest {

    protected void initT() {
        init();
        KeywordFactory.getInstance().refresh(getKeywordFacade().findAll());
    }
    
    @Test
    public void brigitteRecipesTest() throws IOException {
        initT();
        BrigitteCrawler crawler = new BrigitteCrawler();
        Set<String> unkownKeywords = new HashSet<>();
        for (UrlString url : crawler.getNewRecipes()) {
            Recipe recipe = crawler.getRecipe(url);
            System.out.println((recipe == null) ? "false " : "true  " + url);
            if (recipe != null) {
                for (Category c : recipe.getCategories().getCategories()) {
                    var keyword = KeywordFactory.getInstance().getByName(c.getName());
                    if (keyword == null) {
                        unkownKeywords.add(c.getName());
                        System.out.println("unknown " + c.getName());
                    } else {
                        System.out.println("known   " + keyword.getName());
                    }
                }
                StringWriter sw = new StringWriter();
                recipe.marshall(sw);
                System.out.println(sw.toString());
                //break;
            }
        }
        List<String> l = unkownKeywords.stream().sorted().toList();
        for (var k : l) {
            System.out.println(k);
        }
    }
    
    @Test
    public void umschauGetRecipesTest() throws IOException {
        initT();
        UmschauCrawler crawler = new UmschauCrawler();
        List<UrlString> res = crawler.getNewRecipes();
//        for (UrlString url : res) {
//            System.out.println(url);
//        }
        Set<String> keywords = new HashSet<>();
        int i = 0;
        for (UrlString url : res) {
            Recipe recipe = crawler.getRecipe(url);
            if (recipe != null) {
                keywords.addAll(recipe.getCategories().getCategories().stream().map(c -> c.getName()).toList());
                StringWriter writer = new StringWriter();
                recipe.marshall(writer);
                System.out.println(writer.toString());
            }
        }
        System.out.println(keywords);
    }
    
    static final String keywords = "Lorbeerblatt, Gläser, Erbsenpüree, Crêpes, England, Cashewkerne, Kartoffel-Senf, Kokosmakronen, Frühstücksmüsli, Blaubeer-Eis, Kartoffelknödel Pilz Lauch, Heringssalat, Vanillemilch, vollkorn, Winterportulak, Gusseisentopf, Bowl, Blattsalat, Gans, Schnitten, Seelachsfilets, skandinavisch, Waldorf, Kerbe, Schokoladen-Creme, geschälte, Eis, Manakish, Birne, 1, Babyblattspinat, 5, Sprotten, Vollkornmehl, Eischnee, Grünkohlsalat, Steak-Pfanne, Obstkuchen, Keks, schlank, abtropfen, Gurkensalat, Papaya, Backpapier, Samtsuppe, Zitronenfisch, Koriandergrün, Orangensaft, Karottensalat, schwedisch, Tonak, Schalotten, Möhrenkuchen, Batate, Kochrezept, gesalzen, garen, Muskat, Sauerampfer, Kohlrabi-Kartoffel-Gratin, Primavera, Fisch, Hähnchenschenkel, Ravioli, Zwiebel-Suppe, Tannenbäumchen, Suppenfadennudeln, asiatisch, Limette, Nüsse, Schinken, Dinkelmehl, Suppen, Geschnetzeltes, Pilaw, Reh, Partnerschaft, Pulver, Makrele, Kochcreme, Hefebrötchen, Fond, Nudelpfanne, Hauptspreise, Brotaufstrich, Schaum, Holunder-Becher, Bohnenkerne, rote Beete, Sirup, Brottorte, Karamellsterne, Büro, Frischkäse-Walnuss, Streusel, Sommergebäck, Bratapfel, Reispfanne, gebackener Schafskäse, Rohkostsalat, Zwiebeln, Hirschmedaillon, Bratpaprika, Putenschnitzel, Hirsch-Medaillons, 600, Kompott, bestreuen, Joghurtsauce, Heißer Apfel mit Sahnehaube, Schweinelende, Dill, regional, gefüllt, Kräuterkruste, Muffins, Mohnstollen, Schweinemedaillon, Hähnchenbrustfilets, Semmel, Kürbiskernen, Kartoffelsalat, Crème fraîche, schwarz, ausspülen, alte Gemüsesorten, Sesam, Nudelgratin, kernig, Tomatensuppe, Abtropfgewicht, Folie, putzen, Garam, Maischolle, Kiwi, Gänseblümchen, Spaghetti-Nest, Spalten, Minutensteak, Wähe, Reissalat, haltbar, Knäckebrot, Gemüseschnecken, kandierte Früchte, Karottenauflauf, Sterne, Rinderfilet, gefettete, Kern, Zwiebeldip, Walnuss-Sterne, Soufflé, Tonka, Zimt, Grün, Rote-Bete, getrocknete Tomate, Overnight, Knödel, Hühnchen, geschrotet, lowcarb, Focaccia, Bundmöhren, Teller, Ostern, Biskuitboden, Glögg, Schoko-Kuvertüre, Mineralwasser, Steaks, Apfelkuchen, Kurkuma, Meerrettich, Avocado, waschen, Mandelcreme, Christmas Cake, Torte, Kapernsoße, pink, Mineralstoffe, Wurzeln, Kräutercouscous, Kalb, Vortag, Putenstreifen, gebackener Feta, Himbeerblättertee, rote, Rahmsoße, Italienischer, Gluten, Brasse, Pestoklecks, trocken, Zink, Risotte, Buiskitrolle, Risotto, angießen, Pflaumenkonfitüre, Filoteig, Hänchenbrust, Winterkabeljau, Nektarinen, warmen, bunt, hacken, Lauchcremesuppe, Kaki, satt, Salattellern, Bandnudeln, Schollenrouladen, Erdnüsse, rosa, Kohlrabi-Karotten-Pfanne, Hähnchenbrustfilet, Schokotropfen, getrocknete, Wachtel, Zucchini-Salat, Joghurt-Kuchen, Diabets, Weizenmehl, Vollkornbrot, Weizengrieß, Mokka, Taboulè. Couscous, Schmarrn, Suppenhuhn, Fladenbrote, Superfoods, Cookies, Buttermilchbrötchen, Roquefort, Thai, Bohnensalat, Stiele, reife, Schokokuchen, Gefüllte Kräuterforelle, Wirsing, Antipasti, 200, Brotteig, Chicorée-Salat, Sieb, Buttermilch, Sojasoße, Rot, Lauch, Kerne, Beize, Pappardelle mit Spinat und Kirschtomaten, braten, Zitronenschaum, chinesisch kochen, Backofenforelle, Omega, Sommergericht, Crepe, balsamico, Apfelstrudel, Estragon, Bratschlauch, Haferbrei, Petersilie, Plätzchen, Aceto, Fischfilet, Süßkartoffelsalat, Fruchtsalat, Haselnuss-Lebkuchen, Schale, Endivien, Ernährung Kalbsgeschnetzeltes, Linsensuppe, Rotkohl-Schmand-Suppe, Eiswaffel, Kürbiskuchen, Grilltomaten, Haselnüssen, Nelke, Crumble, Müslibrötchen, verteilen, Kranbeeren, Schmorgurke, Petersilienwurzel, Kakaonibs, Karottenstreifen, Salzmantel, untermischen, Langkorn, Damwild-Rücken, Lendensteaks, deftig, Wildkräuter, Stollengewürz, pikant, schnitzel, Topinambur, Merrettich, Verdauung, Dukaten, Ostergebäck, Tortillas, gefüllte Paprika, Spaghetti aglio olio, Genuss-Diät, Parmaschinken, Fastenzeit, Pakora, Wassermelone, Creme, Teigtaschen, Garnelen, Rotbarsch, Lammkoteletts, Sonnenblumenhack, Sellerieknolle, Sonnenblumenöl, überbacken, Bûche de Noël, Nikolaus, Saure Sahne, Beauty-Food, Blutzucker, Vanille, Kürbiskernöl, Kohlenhydrate, Erbse, falscher Hase, Apfelsine, 250, Mango-Eis, Harissa, Putenspieße, Fischkloeßchen, Kaffee, Hecht, Cocktailtomaten, Florentiner Sterne, Pastagericht, Räuchertofu, Stracciatella, Zölikaie, Möhren-Apfel-Salat, Kimchi, Heimat, Süßkartoffel, Rum, Kalbsschnitzel, Sommersuppe, Joghurtbutter, Scones, Schnittlauch, Apfelschmand, Rote Bete, Endiviencremesuppe, Zuckerschoten, Tomatencreme, Zwiebelkonfitüre, Früchtekuchen, Pecorino, knackig, ohne Nüsse, Cevapcici, Puten-Spieße, Steckrüben, Pfannkuchen mit Äpfeln, Kaninchen, Portobellopilze, Scheibe, Sesamöl, Kreuzkümmel, Reisnudeln, Wildenten-Brust, Tahini-Dip, Käsekuchen, Menue, warm, Aromapäckchen, gekörnte, geräuchert, Kumquat, Süßspeise, vermengen, Sauerrahm, Tabouleh, Lasagne, Blättchen, Grützwurst, Hefe, lecher, Schweizer Wurstsalat, Rinderhack, übrigen, Frikadelle, Brokkolistampf, Carpaccio, Sprudelwasser, raspeln, Peter Asch, Paprila-Apfel-Salat, Toast, Scampi, Linsentopf, gebraten, Couscous, Ofenblech, Austernpilz, Gemüsereste, Traube, Hauptgericht, glutenfrei, Zitronenschale, Grüne, Preiselbeer, britische Küche, Datteln, Erkältung, Frittata, Ofenkartoffel, Olivenöl, Kartoffellaibchen, Meeresfrüchte, Wasser, Blechkartoffeln mit Frühlingsdip, Praline, Käsespätzle, glasierte Zitronenplätzchen, Butternut, Lammbällchen, Grünkernrisotto, Müsliriegel, Quiche, Smørrebrød, Koriander, Hausmannskost, Schwarzwurzel, Eierstich, Tomaten-Basilikum-Salsa, grüne, Zupfbrot, Dessert, Walnussöl, Resteküche, Aprikose, Vitamin C, Hähnchensticks, Kumquats, Schokoladeneis, Buttermilch-Brötchen mit Apfel-Quark-Creme, Frikassee, Himbeere, Kartoffelquiche, Aioli, Johannisbeere, Buchweizen, Preiselbeere, Suppengrün, Austern, Knusperkonfekt, Seelachsfilet, Lachsschinken, Ofenschlupfer, Béchamel, Zuccini, Rapsöl, Polenta-Pizza mit Zucchini und Pilzen, Sizilianisch, Linzer Törtchen, frühlingshaft, Orangensalat, Nachspeisen, Zutaten, Porre, Brotgenuss, Sommerdrinks, Lecker, Gemüsestifte, Türkische, Caponata, grüne Bandnudeln, Kartoffeldressing, eifrei, Pilze, Puten, Makronenmasse, Basilikum-Dip, Tomatensugo, Brühe, Flocken, Frühjahr, Rosmarin, ballaststoffreich, Raita, Toastbrotsterne, Apfelsaft, Cole Slaw, Spagetti, MAndel, Seelachs auf Wurzelgemüse, Zwiebelsteak, Joghurt, Bauernsalat, Hack, Ernährung, Lauchsalat, Laktoseintoleranz, Kichererbsencurry, Mini-Fladenbrote, Tonkabohne, Kräuterquark, Kabeljaufilet, Vanilleschote, Zartbitter, Vitamindrink, Gazpacho, Pastinaken, Brotsalat, Basilikumblättchen, Pute, Thymian, rezept, Type, alkoholfrei, Kartoffelporridge, Bowlg, Puderzucker, Mittagessen, Bowle, Gurkensalat mit Ingwer, Makrelenfilet, dünne, Osterzopf, Diabetes, ausgefallen, Schneeflöckchen, Curry, Kassler, Sardellen, Frühlingssuppe, Apfelsalat, Schellfisch, Rindfleisch, Pilzgemüse, Asiabowl, Himbeer, Schinkenspeckwürfel, Senf, Salatcreme, Herbst, Frankreich, Fischstächen, Wurst, Johannisbeeren, Schweinelendensteak, Kalzium, Hackbällchen, Mandarinen, Saft, Gemüseragout, zubereiten, ERnährung, Roulade, kalorienarm, Margherita, Balsamicocreme, Tagliatelle, Punsch, Zwetschgen, Porree, Brombeeren, Pinienkernen, Chilis, Matcha, Teriyaki, Zaziki, Zuckerschoten-Suppe, Herdplatte, Masse, Brotaufstriche, gegrillte Papikra, Wild, Holunder, Grillrezept, Leinsamen, Stunden, Kroketten, kräftig, Nizza-Salat, Hagelzucker, Zwiebelsuppe, kochen, Oats, Grünkernbuletten, Fischtopf, Schinkencreme, Lammfilet, Chilli, Hähnchenfilet, verschenken, Kokos, Chermoula, Rohkost, Schwarwurzel-Salat, Lunchbox, Saiblingsfilets, Preiselbeersauce, Kinderpizza, Garnele, Beerenfrüchte, Germüsesauce, Spargelstangen, Senfsaat, Brombeere, Kresse, Sojageschnetzeltes, Knuspernudeln, Quarkauflauf, Nori, gluten, Florentiner, roter Paprika, Stangen, Kokosflocken, Herz, Putenschinken, Lassi, Körner-Knäckebrot, Sesamsamen, Kartoffenl, Cannellini, aufkochen, Gemüsepfanne, Fesper, Camembert, Gremolata, Schnittlauchröllchen, EIntopf, Krabben, getrocknet, Wildrezepte, Mandelkruste, Adventskalender, variabel, Pfannengemüse, Grießauflauf, Gemüserösti, Note, mildes, Weihnachtsbäckerei, Cupcakes, Tafelspitz, Chicorée-Gratin, Säfte, Grapefruits, Früchte-Torte, Ingwersuppe, Wrap, Gemüse-Bratlinge, Amaretto, Zitronenmelisse, Diabetes Typ 1, Gemüsesalat, schwarze Bohnen, Pastinake, Grütze, Gebäck, Borlottibohnen, Petersilienwurzeln, Eier, Kartoffeln, Steinpilze, karamellisiert, Gelee, höchster, Kartoffelscheiben, pflanzlich, Salz, Folsäure, Schoko, Radicchio, Fusilli, Spinatknödel, Pflanzenkost, Sonnenblumenkerne, Suppe, Makronen, Kardamomküsschen, Overnight-Oats, Gewürze, trockenes, Forellenfilet, Wildreis, Wok, Springform, Gicht, Säckchen, Wurzelgemüse, Holzfäller, Rouladen, Küche, Spinat. Auflauf, Reisgericht, schmoren, Förmchen, Pide, Warmer Lauchsalat mit Ananas und Stangensellerie, Mütchen, Kohlrabi-Wraps, Sanddornbeere, Birnenpuffer, Piment, Maracuja, Eingelegt, Bombay, Strudelteig, Johannisbeersoße, türkisch, Allgäu, Zwiebelmarmelade, Hähnchenkeulen, Pimentpulver, herbstlich, Taler, Cashew, Marinade, Zitronen-Punsch, Früchte, Pfifferlingen, Pilzsoße, Smoothie, zufügen, Zwiebelaufstrich, zöliakie, karibisch, Apfel Schinken, Diabetes Typ 2, schälen, Konfitüren, indisch, Pannacotta, Möhrencremesuppe, Beiage, Spargelgericht, Brötchendeckel, Pfirsiche, Zitroneneis, Törtchen. gesund, Paprikaschoten, Dinkelkipferl, Zucker, Ofen, Hähnchgen, Parfait, Koch, Schoko-Lebkuchen, Tomaten-Raita, Dattel, Vanillezucker, Curry-Zwiebel-Suppe, Necktarinen, Borschtsch, Blechkuchen, Hähnchenspieße, Sesambrötchen, Kapern, Lammgulasch, Frühlingspfanne, Crespelle, Bio, Brust, Ciabatta, würzen, kretisch, Picknick, Stücke, Früchtemüsli, Wolfsbarsch, Herbstrollen, gebacken, Arbeitsfläche, Zucchini, Karottengemüse, Birnenwähe, Zucchine, Cordon bleu, Folienkartoffel, Kritharaki, Brotgewürz, Spargelflan, Pfifferlinge, Ofengericht, Stampf, Piparkakut, Fruchtcreme, Pudding, Zuckermelone, Kidneybohnen, selbst gemacht, Spanferkel, Krautwickel, Tofuguss, Heidelbeer, Kaltschale, Seehecht, Frühstück, Schnittflächen, Senf-Eier, Tahin, Erdbeere, Olive, Kräuterpistou, Geflügelfond, Quarknocken, Rinderroulade, Apfel-Salat, Hackfleischpfanne, Preiselbeeren, Saltimbocca-Scholle, Putenfilet, Blaukraut, Quark-Auflauf, Fingerfood, Bagel, Spargelsalat, Pilz, Milchreis, bretonisch, getrocknetes Obst, Ofengemüse, Sahnemeerrettich, Toastbrotreste, Orangenreis, Käsesoße, Amarant, Erdbeerrolle, gebratene, Knoblauch. Pellkartoffeln, weiße Schokolade, Olivenbrot, Dresdner Stollen, Spinatsalat, Gewürzkuchen, Haut, verarbeiten, Chutney, Steinobst, Süden, Kapernäpfel, Geschnetzelte, Pilzpfanne, Butter, Romanasalat, Kalte Platte, Zitronenpesto, raffiniert, Ratatouille, Nudelsalat, 300, Speisequark, Bund, Roulladen, Koteletts, Pflaumenfüllung, Skyr-Nocken, ausrollen, Italien, Kohlrabiknollen, Mozzarellakugeln, Proteine, Grünkernsuppe, Scholle, Bayerischer Krautstrudel, Goudakäse, Limetten, Spinat-Strudel, Rüben, Mischung, schwarze, Spinatpfannkuchen, Rezepte, Mangold, Himbeer-Dressing, Krautsalat, Karotte, Päckchen, Rote, Muffin, Fleckerl, Kohl, Hirse, Pandoro, Balsamicolinsen, Kichererbsen-Caponata, Pekannuss, selbtgemacht, Bärlauch-Nusskruste, Pellkartoffel, Milchzuckerunverträglichkeit, Hirsetaler, Cremesuppe, Eierfärben, Wasabi-Creme, gefüllte Vanillesterne, Saté, Schnelle Küche, Fruchtig, Serviettenknödel, Frühlingstopf, Thymian Diabetes, Lamm, vegetarisch, Kümmel, Emmentaler, Zitronat, Grillspieß, Zürcher Geschnetzeltes, fleischfrei, Gorgonzola, Holzspießchen, Steak, Möhrenklößchen, Grünkern, Waffeleisen, pichelstein, Klöße, Osterhasen, Chicorée, Makrelenfilets, Finderfood, Rosenkohl-Pastetchen, Sellerieschnitzel, lecker, Ernährung Spargel Salat mit Tomaten Basilikum Frühling leichte Kost, Schinkenwürfel, Mettwurst, Minuten, fein, RInd, Casheweis, Ingwer-Gemüse, Lollo, Chinakohl, Paprikaschiffchen, Salami, Aufstrich, Schnelle, Filetspieß, Kasseler, Rote Grütze, Reiswein, würzog, Eiweißbrot, Oma, Sud, Knoblauchzehen, Holunderbeeren, Blaubeeren, Plätzchenrezept, Anis, Kürbisgemüse, Hühnersuppe, Egerlinge, Zubereitung, Winterrezept, Kakao-Sterne, Flusskrebse, Kaperndip, Bolognese, Avocadowürfel, Fruchtsaft, Puten-Cordon-bleu, Piri, Puffer, anbraten, Schlutzkrapfen, Erntedank, Fenchel-Salat, Pasta all’arrabiata, Pflaumen, englische Küche, Perlcouscous, Egerling, dänisch, Fischfond, Zitronen, Chillisauce, Ernährung. Linsen, Spragel, Ziegenfrischkäse, Zimtsterne, Nelken, Chips, gefüllte Süßkartoffel, Streifen, Büro-Snack, Apfelkompott, Gericht, Kartoffelreste, Früstück, Crunchy-Müsli, Königsberger Klopse, kalte Suppe, Senf-Soße, Spieße, Kastenform, schmackhaft, Apfelwürfel, Quarkteig, Walnuss-Crumble, Glutenunverträglichkeit, Marsala-Soße, Sonntag, Holunderblüten, Feigen, Pflaumen-Wrap, Crêpe, Kokosmilch, schneiden, Johannisbeer, Paprikastreifen, Grießklößchen, Lachs, eilig, Beeren, Involtini, Mittelmeer, süßsauer, Waffel, Linsenpfannkuchen, Kartoffeleintopf, Backpapierbogen, hunger, Waffen, Mandelbeugerl, Djuvec, Kürbiskerne, Rosenblüten, Lauchstange, Trockenfrüchte, Kirschkompott, vital, Zwiebel-Mango-Soße, Kartoffelwaffeln, Koriandersaat, Pflaume, Rhabarbar, Soße, Scharfes, Fleischsalat, Kartoffelpüree, Kichererbsenbowl, Beeren-Smoothie, Blumenkohl, Lachsforelle, Spitzkohlrouladen, Frühlingskräuter, bitter, selbstgemacht, Fleisch, Kalbsfilet, Milchprodukte, Sauerkraut, getrockneter, Currypulver, Hähnchenbruststreifen, Sojagurt, Schololade, Chili, Radieschenpesto, Kürbis, mediterran, nahrhaft, Phenole, Häschen, Fischklößchen, Karfiol, Rezept, Deckel, Süß, Sahnesteif, Omelette, winterlich, Austernpilze, Kirschen, Blumenkohlcurry, Muskatkürbis, wärmend, Gurkencremesuppe, Roggenmehl, Räucherspeck, Masala, Bulgur, sättigend, Melisse, Alufolie, Viertel, Tandoori-Spieße, Hirtenkäse, Rehfilet, Buffet, französisch, Gefrierbeutel, Currypfanne, Graupe, Kirsch-Holunder-Punsch, Armer Ritter, Cantaloupe, Currygemüse mit Orangen-Couscous, schlemmen, Croutons, Festtagsgericht, Hühnercurry, Gewürzkartoffeln, Trifle, Quarkknödel, Energie-Sandwich, Marokko, Nussreis, Safranreis, Brösel, Cocktailsoße, Champignon, fast food, Schupfnudeln, Hähnchenbrust, Teig, Energie, Dinkel, Stückchen, Bratlinge, Rosenkohlgratin, Hähnchen-Geschnetzeltes, Humus, Cayennepfeffer, Hühnertopf, Vitamine, Gemüsezwiebel, Tomatenmark, Roggen, Karottenspätzle, Falafel, Mitnehmen, Büro-Snacks, Urkarotten, Bouillabaisse, Tomaten, würzig, Käsenocken, Tipps, Rote-Bete-Roquefort-Törtchen, Topping, Schweineschnitzel, Rohrnudeln, Zimtstange, Filetsteak, Bürosnacks, Prise, Pizzateig, Stern, Zitrone, Orangenschale, Eierkuchen mit kandierten Orangen, fraîche, heller, Brötchen, Nudeln, Gulasch, Natron, Brezel, Paprikagemüse, Toastbrot, nussig, Asia-Nudeltopf, Cornflakes, Blätterteig, Joghurtsoße, Apfel-Chutney, Dinkelvollkornbrot, laktosearme Rezepte, Ofentomatensoße, Frühstückszopf, Gemüse-Plätzchen, Rinderbraten, Überbacken, Pfeffermakrele, Obst, Brokkoli Feta, Auflauf, arthritis, Sellerie, Grillen, Tomaten-Salat, Ingwer-Trauben-Tee, Auberginen, Bircher, Kürbisflammkuchen, Manchego, Konfitüre, Möhrensuppe, Fischpfanne, Basilikumpesto, Chef, rote Linsen, Mango, Minze-Dip, Paranuss, Zwiebelwürfel, Knollensellerie, Kokos-Schmarrn, Schwarzwurzelcreme, Pilz-Füllung, Terrine, Möhrencreme, Vollkorn, Knusper, Spaghetti, Kokoscurry, Glas, Beilage, erfrischend, Soda, Linsen, Wintersalat, Pfifferling, Rharbarer, Spargelcarpaccio, Lorbeer, Magdeburger Wintersalat, Glutenfrei, Erbsenstampf, Hauptgang, selber machen, Tee, Suppengemüse, Sour Cream, Apfel-Rotkohl, Pangasius, Kirschtomaten, Mandelstollen, Blumenkohlcouscous, Köfte, Silvester, Salatgurke, Hähnchen-Spieß, gesunde Fette, weiße Bohnen, Piroschki, Oblaten, Raddicchio, Karpfenfilet, Kohlsorten, Sprossen, Dose, schwarzer, Zopf, Sherry, Kichererbse, selbst machen, Pastete, Schokolade, Hokkaido, Riesenchampignon, Pancakes, Müsli, Abendessen, pochiert, Linzerplätzchen, Erdnusssoße, 800, Gemüsesaft, Joghurtcreme, vegane Rezepte, Ernährung. Kalbsschnitzel, Gesunde Fette, rezepte, Nudel, Maronen, Lammköfte, Mittagspause, Obstsalat, Gemüse, Unverträglichkeit, Herbstgemüse, Zucchinicreme, Bruschetta, Trauben, Knoblauchzehe, Balsamico, Mineralstaoffe, Zucchinischnitzel, Saftpresse, Senfkartoffeln, Glühweinbirnen, rühren, Wintergemüse, Fenchelfrüchte, Beernsorbet, Currysoße, Salatbowl, Supepe, Frühlingszwiebeln, Soft, Weißkohl, Wildpastete, Kokosghurt, Gnocchi, Quiche Lorraine, gewürzt, Spinatnocken, Geflügelcurry, Kochsahne, Pak, Chia, Taboule, Steckrüben-Schnitzel, Joghurt-Dip, Rezept Nizza-Salat, Julep, mariniert, Eierkuchen, Kartoffelauflauf, Bergkäse, süßer, Kartoffelspalten, Melonensalat, Zwiebelbrötchen, Türmchen, Getreide, Soja, Winter, Peperoni, Blattgemüse, togo, Tasse, Haferflocken, Mehl, Leinsamenquark, Mascarpone, Maroni, Festtagsmenü, Verdura, Heidelbeerkompott, Sojadrink, Trüffel, Macarons, Sorbet, Käse-Knödel, Minz, Kalbfleisch, Zwetschge, Danablu, Steckrübensuppe, Granatapfel, Birnensaft, Pck, Kartoffelsuppe, Erdbeer-Mango-Dessert, Tomatensalat, Orangencreme, Schalotte, Ei, Pfannenbrot, Mehrzweck, Basilikumcreme, Fettsäuren, Relish, Zanderfilet, Frischkäse-Soße, vagane Rezepte, Bestäuben, Orangenfilets, fettarm, Lammlachse, Karotten, Chicorée, Lavendel, Asiatisch, Sardinen, Halloumi, Ente, Festessen, Karottensuppe, Penne, Radicchio-Pizza, Chicoree, Whisky, Pizza, Pengasius, Zuckererbsen, Asia, Rosmarinkartoffeln, Quark-Dip, Röllchen, Petersilienschaum, Zuccininudeln, Kerbelsoße, Mandeln, kurz, Vollkornbrötchen, Biscuit, Brei, Schwarzkümmel, Bohneneintopf, mischen, Paprika, Kartoffelklöße, Bananen, Wirsingsuppe mit Puten-Lyoner, Nizza, Souvlaki, Blumenkohlschnitzel, Äpfel, Crunch, Grießnockerl, Rindergulasch, Hokkaidokürbis, Krokant, Hänchen, Pistanzien, Paprila, 400, Tatar, Spargelrisotto, Paprikapulver, Oliven gesund, Pfeffer, Person, Choi, Traubensaft, Kokoscreme, Gernelen, Baharat, Zwiebel, Spekulatius, festtagsbraten, Rhabarber, Vegan, Artischocken, Eierspeise, Fischfrikadellen, Fruchtaufstrich, Enden, Gewürzpunsch, Zartweizen, frisch, Weißkraut, Bohnenkraut, Rotkraut, Zitronensaft, Gurke, Basilikum, Süßkartoffeln, Lende, Chimichurri, lauwarm, Weißkohlwickel, Ananas-Spieß, Piirakka, Vorspeise, Ziegenkäse, Minzjoghurt, Oreganoblättchen, Spargesuppe, Pinaattiohukaiset mit Sauerrahm-Dip und Lachskaviar, Paprikareis, Beerenmüsli, Holunderbeere, Zuckerschoten Radieschen, Radicchion, Beeren-Salsa, Adventszeit, Sesamsaat, Brokkolini, Spargelröllchen, Tricolor, Tomate, Linsensalat, Seelachs, Brie, Spirelli, Haselnusskerne, sizilianisch, Omlette, Apfel-Matjes-Tatar mit Köttbullar, Kichererbsenschaum, Gorgonzolasoße, Fisch-Päckchen, Zigenkäse, glatte, Lauchzwiebeln, Ernährung. Hackfleisch, Mayonnaise, Gouda, Cäsarsalat, Finnland, Bleichsellerie, Kichererbsen-Salat, Osterrezept, Linsenmehl, Räucherforelle, Feige, Thymianblätter, Melonen, Weintrauben, Mozzarella, Paprika-Salat, al forno, roh, Kokosnussgipfel, Beerensoße, Müllerin Art, Mozzarelle, Backen, Dicke, Süßkartoffelsuppe, Pellkartoffeln, Lammfleisch, Vorrat, stückige, Mandarine, Steckrübe, Fleischbällchen, Bibimbap-Bowl, Kiwisoße, Walnüssen, Cranberrys, Medaillon, Mozarella, Kräuterfüllung, Suppen-Duo, Frühstücksbrot, Taboulé, Kokosnussöl, Szechuan-Fisch, Bärlauch, Mais, Brotreste, Zwiebel-Wähe, Geflügel-Spieß, Teigtasche, Heidelbeere, Belieben, Pertersilien-Füllung, Risoni, Putenbrust, Bete, Grillsaison, Biskuit, Ofentomaten, Walnusskruste, unterwegs, Strudel, Quarkpuffer, geflügel, Kichererbsensalat, Spaghetti mit Tomatensoße, Aivar, Tzatziki, Rotkohl, Menü, Marmelade, Shake, Fitness-Riegel, rote Bete, Eigelb, Pilzen, Chefkoch, Fettuccine, Gambas, Schälerbsen, Zwieblen, Sterntaler, Pfefferkuchen, Maronen-Suppe, Paket, Agavendicksaft, Vanillesoße, Malzeit, Pommes, Erdnüssen, Schokotrunk, Pekannusskerne, Zuchhini, Reste, Schweinefleisch, Grieß, Fenchelsalat, Kräuterseitlinge, Brot, Shortbread, Safran, Griechenland, Curryeintopf, Tropfen, Kohlrabi, Tofuwürfeln, Öl, Minestrone, Linseneintopf, Kohlrabi-Carpaccio, geeist, Heilbutt, Gemüse-Muffins, Schmortopf, Aubergine, Gemüsezwiebeln, Mandelkrokant, Rehrücken, Portulak, Joghurt-Sahne-Creme mit Preiselbeer-Schaum, Thymianschaum, Apfel-Pfannkuchen, Gemüsepfannkuchen, Gemüae, Saibling, weihnachtlich, trocknen, Kräuterschnitzel, Spitzkohl, Anleitung, Obazda, Basmatireis, Oregano, Sommersalat, kleine, Basilikumöl, Steinpilz, Sauerteig, leicht, Haselnüsse, Springerle, Nussmüsli, Flammkuchen, Sesam-Tofu, Orientalische, Nuss, Grill, ital, Kartoffelschnee, Tilapia, Mairübchen, Kokosnuss, Romanesco, Türkei, Wildentenbrust, Wasabipaste, Veggi, Hüttenkäse, Apfelmark, Schweden, Püree, Linguine, Bananenpfannkuchen, Christmas, Frühling, Selleriepuffer, Thymianblättchen, Pilz-Ragout, mehligkochend, Biskuitrolle, ernährung, Stew, Gemüsechips, Zitronen-Polenta, Mahlzeit, Fischsuppe, saure, Vegetarisch, Kabeljau, Wirsing-Päckchen, Kartoffelküchle, Kouvertüre, Croûtons, Pflanzerl, Oliven, Tiramisu, Erbsenhummus, Paste, Getränk, Zitronensauce, Fischcurry mit Blumenkohl, Kochschinken, Buttermilch-Eis, Klößchen, nudelfrei, Spiegelei, Pfirisch, Linsen-Bowl, Spitzen, Pasta, Milch, Apfelpunsch, Weißkohleintopf, Spargelcremesuppe, Selleriesuppe, portionieren, Zitronendip, Rothbarschfilet, Saatenbrötchen, Nocken, Sauerkirsche, Gurkenschiffchen, Eiscreme, Brot; Kräuterbrot, Couscous-Salat, Salbei, Genussdiät, Apfeltörtchen, Vollkornnudeln, Matchatee, Fischcurry, Ebly, Grießbrei, Speck, Apfel-Hähnchen-Sandwich, Schokoladenmousse, Pattie, Kokos-Creme, Kartoffelstampf, Remoulade, Bohne, geröstet, Mehle, Liebstöckel, Tomatensauce, finnisch, Majoran, Pfeffersteaks, Kaiserschmarrn, Geschenkidee, Meeresfrüchten, Lauchsuppe, Engelsaugen, Dressing, Hunger, Minute, Pralinen, Tomatensoße, Bunter Bulgur-Salat, Linzer Torte, Spieß, Himbeermuffins, Vitamin-Shake, Porridge, vegan, Grmüsereste, Ricotta, Schote, Pesto, Diabetiker, Avokadosalat, Pfifferlingsragout, Gesund, Schollenfilet, Entenbrustfilet, Frühlingsrezept, Mehrl, Stärke, Linsenbolognese, Hauptspeise, Schweinemedaillons, Grillkäse, Drink, Blätter, Kraut, Räucherlachs, Glasur, Walnusskerne, kernlose, Aroma, Petersilienpesto,  Shiitake-Pilzen, Tortellini, Erdbeer, Käruter, Gyros, Entenbrustfilets, Tortilla, Salatgurken, zugeben, Geflügel, Feta, Weißkohlgemüse, Auberginenröllchen, Engels-Augen, Zwiebelrostbraten, Zander, Holzstäbchen, Salatgarnitur, Skyr, Gemüse-Vollkorn-Sticks, Lachse, Frühlingssalat, Spargelterrine, Fett, Gratin, Gemüsespirale, Schupfnudel, Winterpizza, Marsala, Schmand, schnell, Spinatnest, Bananenstücke, Konfekt, geringer, Chiliflocken, Zesten, Zitronen-Cupcakes, grob, Orecchiette, Stollen, Salzmandeln, Kokosmus, Pistazie, currypulver, leichte Gerichte, Kohlrouladen, Gemüsepäckchen, Küchlein, Abnehmen, Minutenschnitzel, Paella, Spinat, griechisch, Ging Ging, abnehmen, Joghurtmousse, Sandwich, Lachs-Steak, Macadamia, Sommerrezept, Haselnuss, Vanille-Sterne, Marzipan, Walnusskrokant, Polente, Forellenfilet-Päckchen, Polenta, Hafer, Rehfleisch-Involtini, Kefir, Waldorfsalat, itlienisch, Sanddorn, Käsetoast, Pinienkerne, fond, Rehrückenfilet, Babyspinat, Kipferl, Eiweiß, Backofen, Zitronengras, dünsten, Asiasalat, Kebab, Exotischer Fruchtquark, cottta, mundgerechte, Buttermilchmuffins, Beerenkaltschale, Zimtplätzchen, Sommerplatte, Rösti, formen, Osterkuchen, Bratkartoffeln, Bärlauch-Gnocci, Couscousgericht, Grissini, Stremellachs, Zöliakie, Brokkoli, Scherennudeln, Löwenzahn, Kartoffel, Zwiebeln , Kohlroulade, Dorade, Mittagsessen, Osterbrunch, Erbsen-Avocado-Suppe, Pops, Apfelsinensmoothie, Rheuma, abbrausen, Abrieb, Spinatrolle, Spinatkranz, Rosenkohl, Kokosecken, Satay-Hähnchenspießchen, Fladen, Stachelbeeren, Möhren-Drink, Sultaninen, Dip, Würfel, Schonkost, Zitronentarte, Hering, übergießen, Spinatsoße, glasiert, Maisbrei, Filets, Blattspinat, Rezpt, Tarte, Portofino, Lachsfilet, reiben, Kräuter-Dip, Senioren, Mandel, saftig, Gelatine, Bärlauchpesto, italienisch, Muscheln, Brownie, Stück, Süßsaure, lauwarmem, Tofu, Feldsalat, Farfalle, Ras el-Hanout, braune, Brioche, schlanke Linie, Festtagsgerichte, Gratinierte Gurke mit Lachs, vitaminreich, Gewürz, Gemüse-Pasta, Magenfreundlich, Ofenkartoffeln, Ketchup, Füllung, Brotrezepte, Apfel Lebkuchen, Minze, Pfirsich, Vinaigrette, mitnehmen, Vitamin B6, vegetarische Rezepte, Brownies, Hotdog, Burgunderbraten, Rinderleber, Sojasprossen, Thunfisch, gestovt, Essen, Salat, unverträglichkeit, erhitzen, Lammfleich, chinesisch, Gewürzgurken, aus dem Glas, Wintergericht, Sicilia, rossa, Gemüsesuppe, Konserve, Walnüsse, Rührei, Welsfilet, Snack, Gewürzgurkensud, Weihnachtskuchen, Kakao, Bohnen, Frikadellen, falten, 500, Eichblattsalat, Radacchio, gratiniert, gesund, Orangen, Trockenfeigen, Kichererbsen, Ofenrezept, köstlich, getrocknete Tomaten, Champignons, Coleslaw, Pfefferbeeren, Lendensteak, Lasagne Bolognese, fruchtig, Bratöl, Frozen Joghurt, Senfgurken, Kaviar, Kochen, Melone, Wacholderbeeren, Grillfisch, Spinatsuppe, Kolrabi, Möhre, Kirsch, Kirsche, Quinoa, Putensteak, Ragout, Kuskus, grillen, Chinapfanna, Nudelteig, Vitamin-Cocktail, Rettich, essen, grün, Blech, Mai, Parmesan, Kabeljau-Eintopf mit Krabben, Nudelsuppe, Sommer, Sahnesauce, Christstollen, Quark, Couscoussalat, stärkend, Leberwurst, Linzer, Brothaube, Rote Beete, Romana-Salat, halbieren, Rucola, Rote-Bete-Relish, Pikant, Nachtisch, Essen und Trinken, Buttermild, Himbeerblätter, Brombeer, Potato Wedges, Kalbsmedaillons, knusprig, Spiralnudeln, Erbensuppe, Schinkenklößchen, kalt, Vanillekipferl, Rindersteak, Hagebutte, Aperitif, Schafskäse, Magen, Erbsensmoothie, Ananas-Mango-Chutney, Gurken, gemahlene, Pfefferkörner, orientalisch, Speckknödel, Blauschimmelkäse, Lachskaviar, Gemüsecurry, Avocadosuppe, Gemüsekraut, Pfannkuchen, Flammkuchenteig, Glasnudeln, Erdnussbutter, Orangensoße, Panna Cotta, Kürbissuppe, Spargelsuppe, Kürbis-Wedges, Spargeltörtchen, Stangenbohnen, Barbecue, Vollkornspaghetti, Schwarzwurzeln, Mandelmus, Banane, Gemüsefond, Gelenke, Bataviasalat, Rotbarben, Matjes, Kräutermarinade, Zucchininudeln, Kopfsalat, Kürbiscreme, Pekannüsse, Minzdip, Paniermehl, Petersilienkartoffeln, Wraps, Bratling, Lachs-Gurken-Pfanne mit Wacholder-Soße, gekocht, Gewürznelken, Walnuss, genießen, Festtag, Heidelbeeren, Fischgericht, Stollenbrötchen, Nachspeise, Asia-Nudeln, Graupen, Tartelette, Röstbrot, Erbsensuppe, Umrühren, Snacks, Exot, Möhren, Gemüsebrühe, Finger-Food, Osteressen, Hülsenfrüchte, Büromahlzeit, kalte Speise, Backpulver, Schwein, Kruste, 100, Lammfond, Paranusskerne, Schweinefilet, Topf, Hitze, Putenröllchen, Ajvar, Weintrauben-Trifle, rasch, Anis-Sterne, Kresseblättchen, paniert, bemehlten, Eisbergsalat, Surf & Turf, Sommerezept, Hackfleisch, gesnd, Kartoffel-Gemüse-Ecken, Shakshuka, belegt, Osterfest, Hefeteig, Ränder, Grünkohl, Appenzeller, Dinkelvollkorn, Baiser, Kalte Suppe, Stroganoff, Mandeleis, Rosso, Nussker, Mie, Frühlingszwiebel, Maisgrieß, Teezucker, Scheiben, Käse, Glühwein, Lachsstreifen, würfeln, Fenchel, Roastbeef, Espressopulver, Kräutersoße, Min, rheumatoide Arthritis, Salsa, Brunch, 125, Marillenknödel, Rindergeschnetzeltes, Vollkornreis, Eierkuchenrolle, Sushi, Matjes-Salat, Energiedichte, Fleischsaft, Gewürzkugeln, libanesisch, Riegel, Stollenrollen, Cheddar, Schwarzkohl, Leinsamenschrot, Sahne, Grad, Birnen, Caprese, Wildschwein-Medaillons, Saltimbocca, Selbermachen, Filet, Pistazien, Frischkäse, Erdnuss, Forelle, Panna, Spritzer, Bündel, Hähnchen, Vollkorn-Spaghetti mit Pesto, Gemüsespieße, Rind, Süßkartoffelpuffer, Mohn, Aprikosenaufstrich, Artischocke, Orangenkompott, feurig, Fischspieße, Spargel, Vanilletaler, Entenbrust, anrösten, Kürbismus, Frühlings-Salat, Dillsamen, Kokosreis, Crème, Dinkelreis, Stifte, Selleriestangen, Ahorn, Apfelsoße, Sternanis, Hänchengeschnetzeltes, Lamm-Ragout, Knusprige Apfel-Kokos-Creme, Sesam-Kartoffeln, Granatapfel-Chutney, Törtchen, 150, Genuss, Ochsenherzen, vegetarisches Weihnachtsmenü, Cotriade, Brokkolipüree, Kerbel, Fetakäse, Hagebutten, Apfelmus, Reis, Schnitzel, Wachteln, Weinblätter, sommerlich, Sylt, Quittengelee, Waffeln, magenfreundlich, Erdbeerkuchen, Omelett, Melonensalsa, Ingwer, Mairüben, Ingwer-Pilaw, Dampfnudeln, Blinis, Paprikastifte, Hirschsteak, Spitzbuben, Kuchen, Jakobsmuscheln, Erdnusskerne, Kalorien, Schönheit, herzhaft, Nelkenpulver, Weihnachten, Sugo, Huhn, Shrimps, Knoblauch, Sauce, scharf, Aprikosen, Himbeeren, Sesambrötchen mit ­Preiselbeer-Käse-Creme, Wirsingpäckchen, Sesammus, Lebkuchen, Eisen, Carpacchio, Rosinen, Lauchzwiebel, Fladenbrot, Fondue, gruen, Batavia, Reisessig, Frucht, Wirsingroulade, Panzanella, Wasabi, Mittag, proteinreich, Leinöldressing, Grillgemüse, Döner, 190, rundherum, Kürbisragout, Orange, Süßkartoffelpüree, backen, Blitzhacker, Haferbrot, Apfel, Korinthen, süß, Nasi Goreng, gemüse, Lebkuchenrezept, Kräutermedaillons, Berglinsen, Tomatenpüree, Spargelsaison, Radieschen, Aufbacken, Endiviensalat, Teelichter, grüner Spargel, Cranberry, Quarkküchlein, Erbsen, Fleischreste, Artischockenherzen, Kürbispüree, gemischt, geusnd, Karottenkuchen, Chorizo, Gemüsereis, aromatisch, Salzwasser, Granola, Desserts, Geschmack, geschmolzene, Diät, Kardamon, Kardamom, Petersilien-Fenchel-Gratin, Strudelpäckchen, Grießnockerlsuppe, Möhrensalat, Msp, Hummus, Selleriegrün, Ofenpäckchen, Erdbeeren, glasieren, Weißwein, Kohlgemüse, Berglinsensalat, Kalte Speisen, Pancake, Flusskrebs, Spätzle, Forellencreme-Füllung, Nockerl, Pichelsteiner, Quittenhütten, Linsengemüse, Mousse, Gemüselasagne, Auflaufform, Schwarzwurzelsalat, Linsenrisotto, anschwitzen, Basmati, Zucchinimantel, Braten, Körnerküche, Wildschwein, Schüssel, Pizza für Kinder, Granatapfelkerne, Matjesfilet, Tomatensaft, Palmkohl, Auberginen-Salat, Eintopf, Mehlmix, Mus, hinzufügen, Protein, Rucksacksnack, Honig, Rahm, Häppchen, Gurkensuppe, Ofenlachs, Orangenabrieb, Heidelbeer-Muffins, Weizen, Baguette, Heidelbeer-Törtchen, Fruchtpulver, Kirsch-Clafoutis, Kräuter-Crème-fraîche, Ananas, Staudensellerie, Hirschrücken, Karotten-Chips, Clafoutis, Wurzelgemüsetopf, Supe, Burger, Bunte Fischspieße mit Reis, Grapefruit, Möhrenrösti, putenbrust, Advent, Matte, Skrei, Hirsch, Erdbeertorte, Cili con carne, Quinoasalat, Orangen-Dip, Baumstammtorte, Bärlauch-Pesto, restlichen, Wurzel, Brotzeit, Pfanne, Kräuter, Vanillecreme, Chlodnik, pürieren, Magerquark, Schwarzwurzeltarte, Gemüsebrühenpulver, Orangen-Marinade";
    
    @Test
    public void keywordsTest() {
        initT();
        List<String> unknown = new ArrayList<>();
        
        keywordTransformed.add(new Meaning("FRÜHLING", "FRÜHLING"));
        keywordTransformed.add(new Meaning("FRÜHJAHR", "FRÜHLING"));
        keywordTransformed.add(new Meaning("SOMMER", "SOMMER"));
        keywordTransformed.add(new Meaning("HERBST", "HERBST"));
        keywordTransformed.add(new Meaning("WINTER", "WINTER"));
        keywordTransformed.add(new Meaning("KÜRBIS", "KÜRBIS"));
        keywordTransformed.add(new Meaning("HOKKAIDO", "KÜRBIS"));
        keywordTransformed.add(new Meaning("SPAGHETTI", "TEIGWAREN"));
        keywordTransformed.add(new Meaning("GEFLÜGEL", "GEFLÜGEL"));
        
        keywordTransformed.add(new Meaning("ERBSE", "HÜLSENFRÜCHTE"));
        keywordTransformed.add(new Meaning("BOHNE", "HÜLSENFRÜCHTE"));
        keywordTransformed.add(new Meaning("LINSEN", "HÜLSENFRÜCHTE"));
        keywordTransformed.add(new Meaning("MUSCHEL", "MEERESFRÜCHTE"));

        keywordTransformed.add(new Meaning("PUTEN", "GEFLÜGEL"));
        keywordTransformed.add(new Meaning("PUTEN", "FLEISCH"));
        keywordTransformed.add(new Meaning("PUTEN", "PUTE"));
        keywordTransformed.add(new Meaning("ENTEN", "GEFLÜGEL"));
        keywordTransformed.add(new Meaning("ENTEN", "FLEISCH"));
        keywordTransformed.add(new Meaning("ENTE", "ENTE"));
        
        
        
        keywordTransformed.add(new Meaning("LAMM", "LAMM"));
        keywordTransformed.add(new Meaning("LAMM", "FLEISCH"));

        keywordTransformed.add(new Meaning("SCHWEIN", "SCHWEIN"));
        keywordTransformed.add(new Meaning("SCHWEIN", "FLEISCH"));

        keywordTransformed.add(new Meaning("KALB", "KALB"));
        keywordTransformed.add(new Meaning("KALB", "FLEISCH"));
        keywordTransformed.add(new Meaning("RIND", "RIND"));
        keywordTransformed.add(new Meaning("RIND", "FLEISCH"));
        keywordTransformed.add(new Meaning("HIRSCH", "WILD"));
        keywordTransformed.add(new Meaning("HIRSCH", "FLEISCH"));
        
        keywordTransformed.add(new Meaning("ASIA", "ASIEN"));
        keywordTransformed.add(new Meaning("APFEL", "OBST"));
        keywordTransformed.add(new Meaning("ANANAS", "OBST"));
        keywordTransformed.add(new Meaning("BANANE", "OBST"));
        keywordTransformed.add(new Meaning("BEERE", "OBST"));
        keywordTransformed.add(new Meaning("ERDBEER", "OBST"));
        keywordTransformed.add(new Meaning("HIMBEER", "OBST"));
        keywordTransformed.add(new Meaning("MANGO", "OBST"));
        keywordTransformed.add(new Meaning("KIRSCH", "OBST"));
        keywordTransformed.add(new Meaning("KIWI", "OBST"));
        keywordTransformed.add(new Meaning("ORANGE", "OBST"));
        keywordTransformed.add(new Meaning("PFIRSICH", "OBST"));
        keywordTransformed.add(new Meaning("STEINOBST", "OBST"));
        keywordTransformed.add(new Meaning("HEIDELBEER", "OBST"));
        keywordTransformed.add(new Meaning("ZWETSCHGE", "OBST"));
        keywordTransformed.add(new Meaning("KUCHEN", "KUCHEN"));
        keywordTransformed.add(new Meaning("MUFFIN", "KUCHEN"));
        keywordTransformed.add(new Meaning("MUFFIN", "BACKEN"));
        keywordTransformed.add(new Meaning("SUPPE", "SUPPE"));
        keywordTransformed.add(new Meaning("HÄHNCHEN", "HUHN"));
        keywordTransformed.add(new Meaning("KOHL", "KOHL"));
        keywordTransformed.add(new Meaning("KRAUT", "KOHL"));
        keywordTransformed.add(new Meaning("BROKKOLI", "KOHL"));
        keywordTransformed.add(new Meaning("WIRSING", "KOHL"));
        keywordTransformed.add(new Meaning("KARTOFFEL", "KARTOFFELN"));
        keywordTransformed.add(new Meaning("FISCH", "FISCH"));
        keywordTransformed.add(new Meaning("LACHS", "FISCH"));
        keywordTransformed.add(new Meaning("MATJES", "FISCH"));
        keywordTransformed.add(new Meaning("FORELLE", "FISCH"));
        keywordTransformed.add(new Meaning("HECHT", "FISCH"));
        keywordTransformed.add(new Meaning("KARPFEN", "FISCH"));
        keywordTransformed.add(new Meaning("KABELJAU", "FISCH"));
        keywordTransformed.add(new Meaning("SCHOLLE", "FISCH"));
        keywordTransformed.add(new Meaning("HEILBUT", "FISCH"));
        keywordTransformed.add(new Meaning("MAKRELE", "FISCH"));
        keywordTransformed.add(new Meaning("WELS", "FISCH"));
        keywordTransformed.add(new Meaning("WOLFSBARSCH", "FISCH"));
        keywordTransformed.add(new Meaning("PILZ", "PILZE"));
        keywordTransformed.add(new Meaning("SALAT", "SALAT"));

        keywordTransformed.add(new Meaning("CASHEW", "NÜSSE"));
        keywordTransformed.add(new Meaning("WALNUSS", "NÜSSE"));
        keywordTransformed.add(new Meaning("ERDNUSS", "NÜSSE"));
        keywordTransformed.add(new Meaning("ERDNÜSSE", "NÜSSE"));
        keywordTransformed.add(new Meaning("WALNÜSSE", "NÜSSE"));
        keywordTransformed.add(new Meaning("HASELNUSS", "NÜSSE"));
        keywordTransformed.add(new Meaning("HASELNÜSSE", "NÜSSE"));

        keywordTransformed.add(new Meaning("GEMÜSE", "GEMÜSE"));
        keywordTransformed.add(new Meaning("KÄSE", "KÄSE"));
        
        int known = 0;
        int transformed = 0;
        int total = 0;
        
        for (String keyword : keywords.split(", ")) {
            total++;
            keyword = keyword.toUpperCase();
            Keyword k = KeywordFactory.getInstance().getByName(keyword);
            if (k == null) {
                if (transformKeyword(keyword).isEmpty()) {
                    unknown.add(keyword);
                } else {
                    transformed++;
                }
            } else {
                known++;
            }
        }
        Collections.sort(unknown);
        System.out.println(unknown);
        System.out.println(String.format("total = %s, unknown = %s, transformed = %s, known =  %s", total,  unknown.size(), transformed, known));
    }
    
    List<Meaning> keywordTransformed = new ArrayList<>();
    
    private List<String> transformKeyword(String keyword) {
        List<String> result = new ArrayList<>();
        for (Meaning m : keywordTransformed) {
            if (keyword.contains(m.getPart())) {
                result.add(m.getName());
            }
        }
        return result;
    }
    
    class Meaning {
        String part;
        String name;

        public Meaning() {}
        
        public Meaning(String part, String name) {
            this.part = part;
            this.name = name;
        }

        public String getPart() {
            return part;
        }

        public void setPart(String part) {
            this.part = part;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }
    
    @Test
    public void ardHrGetRecipesTest() {
        ArdHrCrawler crawler = new ArdHrCrawler();
        for (UrlString url : crawler.getNewRecipes()) {
            System.out.println(url);
        }
    }
    
    @Test
    public void ardHrGetRecipeTest() throws IOException {
        initT();
        List<UrlString> urls = List.of(
            new UrlString("https://www.hr-fernsehen.de/sendungen-a-z/hallo-hessen/rezepte/rezept-penne-mit-basilikum-petersilien-schmand-und-gebratenen-waldpilzen-v1,kochen-11264.html"),
        new UrlString("https://www.hr-fernsehen.de/sendungen-a-z/hallo-hessen/rezepte/rezept-hausgebeizter-lachs-mit-honig-senf-sauce-und-spargel-in-der-folie-v1,kochen-11232.html")
        );
        ArdHrCrawler crawler = new ArdHrCrawler();
        for (UrlString url : urls) {
            Recipe recipe = crawler.getRecipe(url);
            if (recipe != null) {
                StringWriter writer = new StringWriter();
                recipe.marshall(writer);
                System.out.println(writer.toString());
            }
        }
    }
    
    @Test
    public void ardHrDolceVitaGetRecipesTest() {
        ArdHrDolceVitaCrawler crawler = new ArdHrDolceVitaCrawler();
        for (UrlString url : crawler.getNewRecipes()) {
            System.out.println(url);
        }
    }

    @Test
    public void ardEffileeGetRecipesTest() {
        EffileeCrawler crawler = new EffileeCrawler();
        for (UrlString url : crawler.getNewRecipes()) {
            System.out.println(url);
        }
    }
    
    
    @Test
    public void ardBrGetRecipesTest() {
        ArdBrCrawler crawler = new ArdBrCrawler();
        for (UrlString url : crawler.getNewRecipes()) {
            System.out.println(url);
        }
    }
    
    @Test
    public void ardBrGetRecipeTest() throws IOException {
        initT();
        List<UrlString> urls = List.of(
            new UrlString("https://www.br.de/br-fernsehen/sendungen/wir-in-bayern/rezepte/frikadelle-kraeuter-polenta-pflanzerl-fenchel-erdbeer-tomaten-salsa-wolfgang-link-100.html"),
            new UrlString("https://www.br.de/br-fernsehen/sendungen/wir-in-bayern/rezepte/kuchen-erdbeerkuchen-zitronenmelisse-martina-harrecker-100.html")
        );
        ArdBrCrawler crawler = new ArdBrCrawler();
        for (UrlString url : urls) {
            Recipe recipe = crawler.getRecipe(url);
            if (recipe != null) {
                StringWriter writer = new StringWriter();
                recipe.marshall(writer);
                System.out.println(writer.toString());
            }
        }
    }
    
    @Test
    public void effileeGetRecipeTest() throws IOException {
        initT();
        List<UrlString> urls = List.of(
            new UrlString("https://www.spiegel.de/effilee/rezept/koenigsberger-spaghetti-a-0e939e85-0005-0011-0000-000010154642"),
new UrlString("https://www.spiegel.de/effilee/rezept/avocado-mit-ei-auf-kreolischem-reis-a-3dd50986-0005-0011-0000-000010132245"),
new UrlString("https://www.spiegel.de/effilee/rezept/galette-occitane-mit-eingelegten-weintrauben-mandeln-pinienkernen-a-c4ec9bbb-0005-0011-0000-000000005916")
        );
        EffileeCrawler crawler = new EffileeCrawler();
        for (UrlString url : urls) {
            Recipe recipe = crawler.getRecipe(url);
            if (recipe != null) {
                StringWriter writer = new StringWriter();
                recipe.marshall(writer);
                System.out.println(writer.toString());
            }
        }
    }
    
    @Test
    public void ardHrDolceVitaGetRecipeTest() throws IOException {
        initT();
        List<UrlString> urls = List.of(new UrlString("https://www.hr1.de/sendungen/dolce-vita/rezept-fuer-pomelosalat-mit-garnelen-und-erdnuessen-v1,pomelosalat-102.html")
        );
        ArdHrDolceVitaCrawler crawler = new ArdHrDolceVitaCrawler();
        for (UrlString url : urls) {
            Recipe recipe = crawler.getRecipe(url);
            if (recipe != null) {
                StringWriter writer = new StringWriter();
                recipe.marshall(writer);
                System.out.println(writer.toString());
            }
        }
    }
    
    @Test
    public void wdrEinfachKoestlichGetRecipesTest() {
        WdrEinfachKoestlichCrawler crawler = new WdrEinfachKoestlichCrawler();
        for (UrlString url : crawler.getNewRecipes()) {
            System.out.println(url);
        }
    }
    
    @Test
    public void wdrEinfachKoestlichGetRecipeTest() {
        UrlString [] urls = new UrlString[] {
            new UrlString("https://www.swr.de/leben/rezepte/dessert-und-suessspeise/rezept-lal18-1-schreibereis-schoko-granola-erdbeer-sosse-100.html"),
            new UrlString("https://www1.wdr.de/verbraucher/rezepte/euk-sueden-fenchel-orangen-salat-100.html"),
            new UrlString("https://www1.wdr.de/verbraucher/rezepte/euk-freitag-klipp-koenigsberger-klopse-106.html"),
        };
        WdrEinfachKoestlichCrawler crawler = new WdrEinfachKoestlichCrawler();
        for (UrlString url : urls) {
            try {
                Recipe recipe = crawler.getRecipe(url);
                if (recipe != null) {
                    StringWriter writer = new StringWriter();
                    recipe.marshall(writer);
                    System.out.println(writer.toString());
                }
            } catch (Exception e) {
                e.printStackTrace(System.out);
            }
        }
       
    }
    @Test
    public void image() {
        String url = "https://www1.wdr.de/fernsehen/hier-und-heute/artischocken-mit-currysauce-102~_v-square-m.png";
        WdrHierUndHeuteCrawler crawler = new WdrHierUndHeuteCrawler();
        try (FileOutputStream fos = new FileOutputStream("/opt/solr/data/cookbook/content/ARD/wdr/hierUndHeute/2026/179200.jpg")) {
            byte[] bytes = crawler.getImage(url);
            fos.write(bytes);
        } catch (Exception e) {
            e.printStackTrace(System.out);
        }
    }
    
    @Test
    public void wdrHierUndHeuteRecipeTest() {
        boolean ret = true;
        UrlAuthor [] urls = new UrlAuthor[] {
            new UrlAuthor("https://www.swr.de/leben/rezepte/dessert-und-suessspeise/rezept-lal18-1-schreibereis-schoko-granola-erdbeer-sosse-100.html"),
            new UrlAuthor("https://www1.wdr.de/verbraucher/rezepte/thailaendischer-salat-mit-garnelen-100.html"),
            new UrlAuthor("https://www1.wdr.de/verbraucher/rezepte/dokkum-eins-rinderruecken-frittiertes-sauerkraut-100.html")
        };
        WdrHierUndHeuteCrawler crawler = new WdrHierUndHeuteCrawler();
//        List<UrlAuthor> urla = crawler.getNewRecipes();
//        Collections.sort(urla);
//        System.out.print(urla);
//        if (ret) return;
        for (UrlAuthor url : urls) {
            try {
                Recipe recipe = crawler.getRecipe(url);
                if (recipe != null) {
                    StringWriter writer = new StringWriter();
                    recipe.marshall(writer);
                    System.out.println(writer.toString());
                }
            } catch (Exception e) {
                e.printStackTrace(System.out);
            }
        }
       
    }
    
    @Test
    public void ardNdrTest() {
        ArdNdrCrawler crawler = new ArdNdrCrawler();
        try {
            Recipe recipe = crawler.getRecipe(new UrlString("https://www.ndr.de/ratgeber/kochen/rezepte/wuerziges-blumenkohl-curry-mit-kokosmilch-und-duftreis,blumenkohlcurry-100.html"));
            StringWriter writer = new StringWriter();
            recipe.marshall(writer);
            System.out.println(writer.toString());
        } catch (Exception e) {
            e.printStackTrace(System.out);
        }
    }
    @Test
    public void ardSwrTest() {
        ArdSwrCrawler crawler = new ArdSwrCrawler();
        executeCrawler(crawler, BackgroundJobType.ArdSwrCrawler);
    }
    
    @Test
    public void ernaehrungsdocs() {
        ArdErnaehrungsdocsCrawler crawler = new ArdErnaehrungsdocsCrawler();
        executeCrawler(crawler, BackgroundJobType.ArdErnaehrungsdocsCrawler);
    }
    
    @Test
    public void essenUndTrinken() {
        EssenUndTrinkenCrawler crawler = new EssenUndTrinkenCrawler();
        executeCrawler(crawler, BackgroundJobType.EssenUndTrinkenCrawler);
    }
    
    
    private void executeCrawler(Crawler crawler, BackgroundJobType type) {
        initT();
        crawler.setEntityManager(getEntityManager());
        crawler.setJobFacade(getJobFacade());
        crawler.setRecipeFacade(getRecipeFacade());
        JobResult result;
        try {
            getJobFacade().begin(type);
            result = crawler.doExecute();
            System.out.println(result);
        } catch (Exception e) {
            result = new JobResult().type(type).status(JobStatus.error).message(e.getMessage());
            e.printStackTrace(System.out);
        }
        getJobFacade().end(result);
    }
}
