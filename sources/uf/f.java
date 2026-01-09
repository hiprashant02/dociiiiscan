package uf;

import com.lowagie.text.ExceptionConverter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
/* compiled from: XmpReader.java */
/* loaded from: classes4.dex */
public class f {

    /* renamed from: a */
    private Document f53731a;

    public f(byte[] bArr) {
        try {
            DocumentBuilderFactory newInstance = DocumentBuilderFactory.newInstance();
            newInstance.setNamespaceAware(true);
            DocumentBuilder newDocumentBuilder = newInstance.newDocumentBuilder();
            newDocumentBuilder.setEntityResolver(new e());
            this.f53731a = newDocumentBuilder.parse(new ByteArrayInputStream(bArr));
        } catch (ParserConfigurationException e10) {
            throw new ExceptionConverter(e10);
        }
    }

    public static /* synthetic */ InputSource c(String str, String str2) {
        return new InputSource(new StringReader(""));
    }

    public boolean b(String str, String str2, String str3, String str4) {
        NodeList elementsByTagName = this.f53731a.getElementsByTagName(str);
        if (elementsByTagName.getLength() == 0) {
            return false;
        }
        for (int i10 = 0; i10 < elementsByTagName.getLength(); i10++) {
            Node item = elementsByTagName.item(i10);
            NamedNodeMap attributes = item.getAttributes();
            for (int i11 = 0; i11 < attributes.getLength(); i11++) {
                if (str2.equals(attributes.item(i11).getNodeValue())) {
                    Element createElement = this.f53731a.createElement(str3);
                    createElement.appendChild(this.f53731a.createTextNode(str4));
                    item.appendChild(createElement);
                    return true;
                }
            }
        }
        return false;
    }

    public boolean d(String str, String str2, String str3) {
        NodeList elementsByTagNameNS = this.f53731a.getElementsByTagNameNS(str, str2);
        if (elementsByTagNameNS.getLength() == 0) {
            return false;
        }
        for (int i10 = 0; i10 < elementsByTagNameNS.getLength(); i10++) {
            f(this.f53731a, elementsByTagNameNS.item(i10), str3);
        }
        return true;
    }

    public byte[] e() {
        tf.a aVar = new tf.a();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        aVar.d(byteArrayOutputStream, null);
        byteArrayOutputStream.write("<?xpacket begin=\"\ufeff\" id=\"W5M0MpCehiHzreSzNTczkc9d\"?>\n".getBytes(StandardCharsets.UTF_8));
        byteArrayOutputStream.flush();
        aVar.f(this.f53731a.getElementsByTagName("x:xmpmeta").item(0));
        byteArrayOutputStream.flush();
        for (int i10 = 0; i10 < 20; i10++) {
            byteArrayOutputStream.write("                                                                                                   \n".getBytes());
        }
        byteArrayOutputStream.write("<?xpacket end=\"w\"?>".getBytes());
        byteArrayOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    public boolean f(Document document, Node node, String str) {
        if (node == null) {
            return false;
        }
        while (true) {
            Node firstChild = node.getFirstChild();
            if (firstChild != null) {
                node.removeChild(firstChild);
            } else {
                node.appendChild(document.createTextNode(str));
                return true;
            }
        }
    }
}
