import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import java.io.File;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        File soubor = new File("filmy.xml");
        if (!soubor.exists()) {
            System.out.println("Chyba: Soubor 'filmy.xml' nebyl nalezen.");
            return;
        }

        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(soubor);
            doc.getDocumentElement().normalize();
            NodeList filmy = doc.getElementsByTagName("film");

            System.out.println("=== Všechny filmy ===");
            for (int i = 0; i < filmy.getLength(); i++) {
                Element film = (Element) filmy.item(i);
                String nazev = film.getElementsByTagName("nazev").item(0).getTextContent();
                String reziser = film.getElementsByTagName("reziser").item(0).getTextContent();
                String rok = film.getElementsByTagName("rok").item(0).getTextContent();
                String hodnoceni = film.getElementsByTagName("hodnoceni").item(0).getTextContent();
                System.out.println("Název: " + nazev + " | Režisér: " + reziser + " | Rok: " + rok + " | Hodnocení: " + hodnoceni);
            }

            System.out.println("\n=== Hodnocení > 8.5 ===");
            for (int i = 0; i < filmy.getLength(); i++) {
                Element film = (Element) filmy.item(i);
                String nazev = film.getElementsByTagName("nazev").item(0).getTextContent();
                String reziser = film.getElementsByTagName("reziser").item(0).getTextContent();
                String rok = film.getElementsByTagName("rok").item(0).getTextContent();
                String hodnoceni = film.getElementsByTagName("hodnoceni").item(0).getTextContent();
                if (Double.parseDouble(hodnoceni) > 8.5) {
                    System.out.println("Název: " + nazev + " | Režisér: " + reziser + " | Rok: " + rok + " | Hodnocení: " + hodnoceni);
                }
            }

            System.out.println("\n=== Nejstarší film ===");
            Element nejstarsi = (Element) filmy.item(0);
            int minRok = Integer.parseInt(nejstarsi.getElementsByTagName("rok").item(0).getTextContent());
            for (int i = 1; i < filmy.getLength(); i++) {
                Element film = (Element) filmy.item(i);
                int rok = Integer.parseInt(film.getElementsByTagName("rok").item(0).getTextContent());
                if (rok < minRok) {
                    minRok = rok;
                    nejstarsi = film;
                }
            }
            System.out.println("Název: " + nejstarsi.getElementsByTagName("nazev").item(0).getTextContent() + " | Rok: " + minRok);

        } catch (SAXException | ParserConfigurationException | IOException e) {
            System.out.println("Chyba: " + e.getMessage());
        }
    }
}