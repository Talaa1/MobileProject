package com.example.tripprpject;

import android.content.Context;
import android.content.SharedPreferences;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

public class XMLManager {

    private static final String PREF_NAME = "tasks_xml_storage";
    private static final String KEY_XML = "tasks_xml";

    private SharedPreferences prefs;

    public XMLManager(Context ctx) {
        prefs = ctx.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }


    public void saveTasks(List<Task> list) {
        try {
            DocumentBuilderFactory f = DocumentBuilderFactory.newInstance();
            DocumentBuilder b = f.newDocumentBuilder();
            Document doc = b.newDocument();

            Element root = doc.createElement("tasks");
            doc.appendChild(root);

            for (Task t : list) {

                if (t.getId() == 0) {
                    t.setId(System.currentTimeMillis());
                }

                Element item = doc.createElement("task");

                item.setAttribute("id", String.valueOf(t.getId()));
                item.setAttribute("from", t.getFrom());
                item.setAttribute("to", t.getTo());
                item.setAttribute("breakfast", String.valueOf(t.isBreakfast()));
                item.setAttribute("lunch", String.valueOf(t.isLunch()));
                item.setAttribute("dinner", String.valueOf(t.isDinner()));
                item.setAttribute("activityType", t.getActivityType());
                item.setAttribute("date", t.getDate());

                root.appendChild(item);
            }

            Transformer tf = TransformerFactory.newInstance().newTransformer();
            tf.setOutputProperty(OutputKeys.INDENT, "yes");

            StringWriter writer = new StringWriter();
            tf.transform(new DOMSource(doc), new StreamResult(writer));

            prefs.edit().putString(KEY_XML, writer.toString()).apply();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Task> loadTasks() {
        List<Task> list = new ArrayList<>();

        try {
            String xml = prefs.getString(KEY_XML, "");
            if (xml.isEmpty()) return list;

            DocumentBuilderFactory f = DocumentBuilderFactory.newInstance();
            DocumentBuilder b = f.newDocumentBuilder();
            Document doc = b.parse(new java.io.ByteArrayInputStream(xml.getBytes()));

            NodeList items = doc.getElementsByTagName("task");

            for (int i = 0; i < items.getLength(); i++) {
                Element item = (Element) items.item(i);

                long id = Long.parseLong(item.getAttribute("id"));

                Task t = new Task(
                        id,
                        item.getAttribute("from"),
                        item.getAttribute("to"),
                        Boolean.parseBoolean(item.getAttribute("breakfast")),
                        Boolean.parseBoolean(item.getAttribute("lunch")),
                        Boolean.parseBoolean(item.getAttribute("dinner")),
                        item.getAttribute("activityType"),
                        item.getAttribute("date")
                );

                list.add(t);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public void updateTask(Task updatedTask) {
        List<Task> list = loadTasks();

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId() == updatedTask.getId()) {
                list.set(i, updatedTask);
                break;
            }
        }

        saveTasks(list);
    }

    public void deleteTask(long id) {
        List<Task> list = loadTasks();

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId() == id) {
                list.remove(i);
                break;
            }
        }

        saveTasks(list);
    }
}
