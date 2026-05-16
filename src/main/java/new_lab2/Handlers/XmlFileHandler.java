/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package new_lab2.Handlers;

import MissionBuilder.DefaultMissionBuilder;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import new_lab2.MissionObjects.Mission;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/**
 *
 * @author Ирина
 */
public class XmlFileHandler extends BaseFileHandler{
    @Override
    public Mission handleFile(String filePath) throws Exception {
        if (filePath.endsWith(".xml")) {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(new File(filePath));
            doc.getDocumentElement().normalize();

            Element root = doc.getDocumentElement();
            
            Map<String, Object> rawMap = xmlToMap(root);         

            Mission mission = DefaultMissionBuilder.buildFromMap(rawMap);

            return mission;
        } else if (nextHandler != null) {
            return nextHandler.handleFile(filePath);
        } else {
            throw new UnsupportedOperationException("Unsupported file format");
        }
    }
    
    private Map<String, Object> xmlToMap(Element root) {
        Object value = xmlToValue(root);
        if (value instanceof Map) {
            return (Map<String, Object>) value;
        } else {
            Map<String, Object> map = new LinkedHashMap<>();
            map.put("value", value);
            return map;
        }
    }
    
    private Object xmlToValue(Element element) {
        NodeList children = element.getChildNodes();
        boolean hasElementChildren = false;
        String commonTag = null;
        boolean allSameTag = true;

        for (int i = 0; i < children.getLength(); i++) {
            if (children.item(i).getNodeType() == Node.ELEMENT_NODE) {
                hasElementChildren = true;
                String tag = ((Element) children.item(i)).getTagName();
                if (commonTag == null) {
                    commonTag = tag;
                } else if (!commonTag.equals(tag)) {
                    allSameTag = false;
                }
            }
        }

        if (!hasElementChildren) {
            return element.getTextContent().trim();
        }

        if (allSameTag) {
            List<Object> list = new ArrayList<>();
            for (int i = 0; i < children.getLength(); i++) {
                Node node = children.item(i);
                if (node.getNodeType() == Node.ELEMENT_NODE) {
                    Element child = (Element) node;
                    list.add(xmlToValue(child));
                }
            }
            return list;
        }

        Map<String, Object> map = new LinkedHashMap<>();
        for (int i = 0; i < children.getLength(); i++) {
            Node node = children.item(i);
            if (node.getNodeType() == Node.ELEMENT_NODE) {
                Element child = (Element) node;
                String tag = child.getTagName();
                Object childValue = xmlToValue(child);

                if (map.containsKey(tag)) {
                    Object existing = map.get(tag);
                    if (existing instanceof List) {
                        ((List<Object>) existing).add(childValue);
                    } else {
                        List<Object> list = new ArrayList<>();
                        list.add(existing);
                        list.add(childValue);
                        map.put(tag, list);
                    }
                } else {
                    map.put(tag, childValue);
                }
            }
        }
        return map;
    }
}
