package tf;

import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import org.w3c.dom.Attr;
import org.w3c.dom.Document;
import org.w3c.dom.DocumentType;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
/* compiled from: XmlDomWriter.java */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    protected PrintWriter f53060a;

    /* renamed from: b  reason: collision with root package name */
    protected boolean f53061b;

    /* renamed from: c  reason: collision with root package name */
    protected boolean f53062c;

    protected void a(char c10, boolean z10) {
        if (c10 != '\n') {
            if (c10 != '\r') {
                if (c10 != '\"') {
                    if (c10 != '&') {
                        if (c10 != '<') {
                            if (c10 == '>') {
                                this.f53060a.print("&gt;");
                                return;
                            }
                        } else {
                            this.f53060a.print("&lt;");
                            return;
                        }
                    } else {
                        this.f53060a.print("&amp;");
                        return;
                    }
                } else if (z10) {
                    this.f53060a.print("&quot;");
                    return;
                } else {
                    this.f53060a.print("\"");
                    return;
                }
            } else {
                this.f53060a.print("&#xD;");
                return;
            }
        } else if (this.f53061b) {
            this.f53060a.print("&#xA;");
            return;
        }
        if ((this.f53062c && ((c10 >= 1 && c10 <= 31 && c10 != '\t' && c10 != '\n') || ((c10 >= 127 && c10 <= 159) || c10 == 8232))) || (z10 && (c10 == '\t' || c10 == '\n'))) {
            this.f53060a.print("&#x");
            this.f53060a.print(Integer.toHexString(c10).toUpperCase());
            this.f53060a.print(AuthenticationConstants.Broker.CHALLENGE_REQUEST_CERT_AUTH_DELIMETER);
            return;
        }
        this.f53060a.print(c10);
    }

    protected void b(String str, boolean z10) {
        int i10;
        if (str != null) {
            i10 = str.length();
        } else {
            i10 = 0;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            a(str.charAt(i11), z10);
        }
    }

    public void c(boolean z10) {
        this.f53061b = z10;
    }

    public void d(OutputStream outputStream, String str) {
        if (str == null) {
            str = "UTF8";
        }
        this.f53060a = new PrintWriter(new OutputStreamWriter(outputStream, str));
    }

    protected Attr[] e(NamedNodeMap namedNodeMap) {
        int i10;
        int i11 = 0;
        if (namedNodeMap != null) {
            i10 = namedNodeMap.getLength();
        } else {
            i10 = 0;
        }
        Attr[] attrArr = new Attr[i10];
        for (int i12 = 0; i12 < i10; i12++) {
            attrArr[i12] = (Attr) namedNodeMap.item(i12);
        }
        while (i11 < i10 - 1) {
            String nodeName = attrArr[i11].getNodeName();
            int i13 = i11 + 1;
            int i14 = i11;
            for (int i15 = i13; i15 < i10; i15++) {
                String nodeName2 = attrArr[i15].getNodeName();
                if (nodeName2.compareTo(nodeName) < 0) {
                    i14 = i15;
                    nodeName = nodeName2;
                }
            }
            if (i14 != i11) {
                Attr attr = attrArr[i11];
                attrArr[i11] = attrArr[i14];
                attrArr[i14] = attr;
            }
            i11 = i13;
        }
        return attrArr;
    }

    public void f(Node node) {
        Attr[] e10;
        if (node == null) {
            return;
        }
        short nodeType = node.getNodeType();
        switch (nodeType) {
            case 1:
                this.f53060a.print('<');
                this.f53060a.print(node.getNodeName());
                for (Attr attr : e(node.getAttributes())) {
                    this.f53060a.print(' ');
                    this.f53060a.print(attr.getNodeName());
                    this.f53060a.print("=\"");
                    b(attr.getNodeValue(), true);
                    this.f53060a.print('\"');
                }
                this.f53060a.print('>');
                this.f53060a.flush();
                for (Node firstChild = node.getFirstChild(); firstChild != null; firstChild = firstChild.getNextSibling()) {
                    f(firstChild);
                }
                break;
            case 3:
                b(node.getNodeValue(), false);
                this.f53060a.flush();
                break;
            case 4:
                if (this.f53061b) {
                    b(node.getNodeValue(), false);
                } else {
                    this.f53060a.print("<![CDATA[");
                    this.f53060a.print(node.getNodeValue());
                    this.f53060a.print("]]>");
                }
                this.f53060a.flush();
                break;
            case 5:
                if (this.f53061b) {
                    for (Node firstChild2 = node.getFirstChild(); firstChild2 != null; firstChild2 = firstChild2.getNextSibling()) {
                        f(firstChild2);
                    }
                    break;
                } else {
                    this.f53060a.print('&');
                    this.f53060a.print(node.getNodeName());
                    this.f53060a.print(';');
                    this.f53060a.flush();
                    break;
                }
            case 7:
                this.f53060a.print("<?");
                this.f53060a.print(node.getNodeName());
                String nodeValue = node.getNodeValue();
                if (nodeValue != null && nodeValue.length() > 0) {
                    this.f53060a.print(' ');
                    this.f53060a.print(nodeValue);
                }
                this.f53060a.print("?>");
                this.f53060a.flush();
                break;
            case 8:
                if (!this.f53061b) {
                    this.f53060a.print("<!--");
                    String nodeValue2 = node.getNodeValue();
                    if (nodeValue2 != null && nodeValue2.length() > 0) {
                        this.f53060a.print(nodeValue2);
                    }
                    this.f53060a.print("-->");
                    this.f53060a.flush();
                    break;
                }
                break;
            case 9:
                Document document = (Document) node;
                this.f53062c = false;
                if (!this.f53061b) {
                    this.f53060a.println("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
                    this.f53060a.flush();
                    f(document.getDoctype());
                }
                f(document.getDocumentElement());
                break;
            case 10:
                DocumentType documentType = (DocumentType) node;
                this.f53060a.print("<!DOCTYPE ");
                this.f53060a.print(documentType.getName());
                String publicId = documentType.getPublicId();
                String systemId = documentType.getSystemId();
                if (publicId != null) {
                    this.f53060a.print(" PUBLIC '");
                    this.f53060a.print(publicId);
                    this.f53060a.print("' '");
                    this.f53060a.print(systemId);
                    this.f53060a.print('\'');
                } else if (systemId != null) {
                    this.f53060a.print(" SYSTEM '");
                    this.f53060a.print(systemId);
                    this.f53060a.print('\'');
                }
                String internalSubset = documentType.getInternalSubset();
                if (internalSubset != null) {
                    this.f53060a.println(" [");
                    this.f53060a.print(internalSubset);
                    this.f53060a.print(']');
                }
                this.f53060a.println('>');
                break;
        }
        if (nodeType == 1) {
            this.f53060a.print("</");
            this.f53060a.print(node.getNodeName());
            this.f53060a.print('>');
            this.f53060a.flush();
        }
    }
}
