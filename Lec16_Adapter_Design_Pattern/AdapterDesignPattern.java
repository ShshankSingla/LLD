
public class AdapterDesignPattern {
    public static void main(String[] args) {

        // 1. Create the adaptee
        XMLDataProvider xmlProv = new XMLDataProvider();

        // 2. Create the adapter
        IReport adapter = new XMLDataProviderAdapter(xmlProv);

        // 3. Raw data
        String rawData = "Alice:42";

        // 4. Client works with the target interface
        Client client = new Client();

        client.getReport(adapter, rawData);
    }
}

// Client
class Client {
    public void getReport(IReport report, String rawData) {
        System.out.println("Processed JSON: "
                + report.getJsonData(rawData));
    }
}

// Target interface
interface IReport {
    String getJsonData(String data);
}

// Adapter
class XMLDataProviderAdapter implements IReport {

    private XMLDataProvider provider;

    public XMLDataProviderAdapter(XMLDataProvider p) {
        this.provider = p;
    }

    @Override
    public String getJsonData(String data) {

        // Get XML from the adaptee
        String xml = provider.getXMLData(data);

        // Extract name
        int startName = xml.indexOf("<name>") + 6;
        int endName = xml.indexOf("</name>");
        String name = xml.substring(startName, endName);

        // Extract ID
        int startId = xml.indexOf("<id>") + 4;
        int endId = xml.indexOf("</id>");
        String id = xml.substring(startId, endId);

        // Convert XML data into JSON
        return "{\"name\":\"" + name + "\", \"id\":" + id + "}";
    }
}

// Adaptee
class XMLDataProvider {

    public String getXMLData(String data) {

        int sep = data.indexOf(':');

        String name = data.substring(0, sep);
        String id = data.substring(sep + 1);

        return "<user>"
                + "<name>" + name + "</name>"
                + "<id>" + id + "</id>"
                + "</user>";
    }
}
