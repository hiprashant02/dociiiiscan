package com.lowagie.text.pdf;

import com.ironsource.b9;
import com.lowagie.text.pdf.a;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EmptyStackException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.xml.sax.InputSource;
/* compiled from: XfaForm.java */
/* loaded from: classes4.dex */
public class e4 {

    /* renamed from: a */
    private f f29487a;

    /* renamed from: b */
    private Node f29488b;

    /* renamed from: c */
    private e f29489c;

    /* renamed from: d */
    private Node f29490d;

    /* renamed from: e */
    private a f29491e;

    /* renamed from: f */
    private w2 f29492f;

    /* renamed from: g */
    private boolean f29493g;

    /* renamed from: h */
    private Document f29494h;

    /* renamed from: i */
    private boolean f29495i;

    /* compiled from: XfaForm.java */
    /* loaded from: classes4.dex */
    public static class a extends d {

        /* renamed from: f */
        private Map<String, String> f29496f;

        public a(Collection<String> collection) {
            this.f29501c = new HashMap();
            this.f29496f = new HashMap();
            for (String str : collection) {
                String d10 = d.d(str);
                this.f29496f.put(d10, str);
                d.a(this.f29501c, d.h(d10), str);
            }
        }

        public Map<String, String> i() {
            return this.f29496f;
        }
    }

    /* compiled from: XfaForm.java */
    /* loaded from: classes4.dex */
    public static class b {

        /* renamed from: a */
        protected List<String> f29497a = new ArrayList();

        /* renamed from: b */
        protected List<Object> f29498b = new ArrayList();

        public String a() {
            b bVar = this;
            while (true) {
                Object obj = bVar.f29498b.get(0);
                if (obj instanceof String) {
                    return (String) obj;
                }
                bVar = (b) obj;
            }
        }

        public boolean b(String str) {
            String substring = str.substring(0, str.indexOf(91) + 1);
            for (String str2 : this.f29497a) {
                if (str2.startsWith(substring)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* compiled from: XfaForm.java */
    /* loaded from: classes4.dex */
    public static class c extends ArrayList<String> {
        public boolean a() {
            if (size() == 0) {
                return true;
            }
            return false;
        }

        public String b() {
            if (size() != 0) {
                return get(size() - 1);
            }
            throw new EmptyStackException();
        }

        public String c() {
            if (size() != 0) {
                String str = get(size() - 1);
                remove(size() - 1);
                return str;
            }
            throw new EmptyStackException();
        }

        public String d(String str) {
            add(str);
            return str;
        }
    }

    /* compiled from: XfaForm.java */
    /* loaded from: classes4.dex */
    public static class d {

        /* renamed from: a */
        protected List<String> f29499a;

        /* renamed from: b */
        protected Map<String, Node> f29500b;

        /* renamed from: c */
        protected Map<String, b> f29501c;

        /* renamed from: d */
        protected c f29502d;

        /* renamed from: e */
        protected int f29503e;

        public static void a(Map<String, b> map, c cVar, String str) {
            b bVar;
            String b10 = cVar.b();
            b bVar2 = map.get(b10);
            if (bVar2 == null) {
                bVar2 = new b();
                map.put(b10, bVar2);
            }
            for (int size = cVar.size() - 2; size >= 0; size--) {
                String str2 = cVar.get(size);
                int indexOf = bVar2.f29497a.indexOf(str2);
                if (indexOf < 0) {
                    bVar2.f29497a.add(str2);
                    bVar = new b();
                    bVar2.f29498b.add(bVar);
                } else {
                    bVar = (b) bVar2.f29498b.get(indexOf);
                }
                bVar2 = bVar;
            }
            bVar2.f29497a.add("");
            bVar2.f29498b.add(str);
        }

        public static String b(String str) {
            if (str == null) {
                return "";
            }
            int indexOf = str.indexOf(46);
            if (indexOf < 0) {
                return str;
            }
            StringBuilder sb2 = new StringBuilder();
            int i10 = 0;
            while (indexOf >= 0) {
                sb2.append((CharSequence) str, i10, indexOf);
                sb2.append('\\');
                i10 = indexOf;
                indexOf = str.indexOf(46, indexOf + 1);
            }
            sb2.append(str.substring(i10));
            return sb2.toString();
        }

        public static String d(String str) {
            int indexOf = str.indexOf(".#subform[");
            if (indexOf < 0) {
                return str;
            }
            StringBuilder sb2 = new StringBuilder();
            int i10 = 0;
            while (indexOf >= 0) {
                sb2.append((CharSequence) str, i10, indexOf);
                int indexOf2 = str.indexOf(b9.i.f23668e, indexOf + 10);
                if (indexOf2 < 0) {
                    return sb2.toString();
                }
                i10 = indexOf2 + 1;
                indexOf = str.indexOf(".#subform[", i10);
            }
            sb2.append(str.substring(i10));
            return sb2.toString();
        }

        public static c h(String str) {
            int indexOf;
            while (str.startsWith(".")) {
                str = str.substring(1);
            }
            c cVar = new c();
            int i10 = 0;
            while (true) {
                int i11 = i10;
                while (true) {
                    indexOf = str.indexOf(46, i11);
                    if (indexOf >= 0 && str.charAt(indexOf - 1) == '\\') {
                        i11 = indexOf + 1;
                    }
                }
                if (indexOf < 0) {
                    break;
                }
                String substring = str.substring(i10, indexOf);
                if (!substring.endsWith(b9.i.f23668e)) {
                    substring = substring + "[0]";
                }
                cVar.add(substring);
                i10 = indexOf + 1;
            }
            String substring2 = str.substring(i10);
            if (!substring2.endsWith(b9.i.f23668e)) {
                substring2 = substring2 + "[0]";
            }
            cVar.add(substring2);
            return cVar;
        }

        public Map<String, Node> c() {
            return this.f29500b;
        }

        public String e(List<String> list) {
            b bVar;
            if (list.isEmpty() || (bVar = this.f29501c.get(list.get(list.size() - 1))) == null) {
                return null;
            }
            for (int size = list.size() - 2; size >= 0; size--) {
                String str = list.get(size);
                int indexOf = bVar.f29497a.indexOf(str);
                if (indexOf < 0) {
                    if (bVar.b(str)) {
                        return null;
                    }
                    return bVar.a();
                }
                bVar = (b) bVar.f29498b.get(indexOf);
            }
            return bVar.a();
        }

        public void f(String str) {
            a(this.f29501c, this.f29502d, str);
        }

        protected String g() {
            if (this.f29502d.a()) {
                return "";
            }
            StringBuilder sb2 = new StringBuilder();
            Iterator<String> it2 = this.f29502d.iterator();
            while (it2.hasNext()) {
                sb2.append('.');
                sb2.append(it2.next());
            }
            return sb2.substring(1);
        }
    }

    /* compiled from: XfaForm.java */
    /* loaded from: classes4.dex */
    public static class e extends d {
        public e(Node node) {
            this.f29499a = new ArrayList();
            this.f29500b = new HashMap();
            this.f29502d = new c();
            this.f29503e = 0;
            this.f29501c = new HashMap();
            j(node);
        }

        private static boolean i(Node node) {
            Node namedItemNS = node.getAttributes().getNamedItemNS("http://www.xfa.org/schema/xfa-data/1.0/", "dataNode");
            if (namedItemNS != null) {
                String nodeValue = namedItemNS.getNodeValue();
                if ("dataGroup".equals(nodeValue)) {
                    return true;
                }
                if ("dataValue".equals(nodeValue)) {
                    return false;
                }
            }
            if (!node.hasChildNodes()) {
                return false;
            }
            for (Node firstChild = node.getFirstChild(); firstChild != null; firstChild = firstChild.getNextSibling()) {
                if (firstChild.getNodeType() == 1) {
                    return true;
                }
            }
            return false;
        }

        private void j(Node node) {
            Integer valueOf;
            HashMap hashMap = new HashMap();
            for (Node firstChild = node.getFirstChild(); firstChild != null; firstChild = firstChild.getNextSibling()) {
                if (firstChild.getNodeType() == 1) {
                    String b10 = d.b(firstChild.getLocalName());
                    Integer num = (Integer) hashMap.get(b10);
                    if (num == null) {
                        valueOf = 0;
                    } else {
                        valueOf = Integer.valueOf(num.intValue() + 1);
                    }
                    hashMap.put(b10, valueOf);
                    if (i(firstChild)) {
                        c cVar = this.f29502d;
                        cVar.d(b10 + b9.i.f23666d + valueOf.toString() + b9.i.f23668e);
                        j(firstChild);
                        this.f29502d.c();
                    } else {
                        c cVar2 = this.f29502d;
                        cVar2.d(b10 + b9.i.f23666d + valueOf.toString() + b9.i.f23668e);
                        String g10 = g();
                        this.f29499a.add(g10);
                        f(g10);
                        this.f29500b.put(g10, firstChild);
                        this.f29502d.c();
                    }
                }
            }
        }
    }

    /* compiled from: XfaForm.java */
    /* loaded from: classes4.dex */
    public static class f extends d {

        /* renamed from: f */
        private boolean f29504f;

        /* renamed from: g */
        private int f29505g;

        public f(Node node) {
            this.f29499a = new ArrayList();
            this.f29500b = new HashMap();
            this.f29502d = new c();
            this.f29503e = 0;
            this.f29505g = 0;
            this.f29501c = new HashMap();
            i(node, null);
        }

        /* JADX WARN: Removed duplicated region for block: B:136:0x0115 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:152:0x00eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:154:0x0105 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private void i(org.w3c.dom.Node r10, java.util.Map<java.lang.String, java.lang.Integer> r11) {
            /*
                Method dump skipped, instructions count: 384
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.lowagie.text.pdf.e4.f.i(org.w3c.dom.Node, java.util.Map):void");
        }
    }

    public e4(w2 w2Var) {
        this.f29492f = w2Var;
        h2 d10 = d(w2Var);
        if (d10 == null) {
            this.f29493g = false;
            return;
        }
        this.f29493g = true;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (d10.f()) {
            p0 p0Var = (p0) d10;
            for (int i10 = 1; i10 < p0Var.I(); i10 += 2) {
                h2 C = p0Var.C(i10);
                if (C instanceof h0) {
                    byteArrayOutputStream.write(w2.B1((h0) C));
                }
            }
        } else if (d10 instanceof h0) {
            byteArrayOutputStream.write(w2.B1((h0) d10));
        }
        byteArrayOutputStream.close();
        DocumentBuilderFactory newInstance = DocumentBuilderFactory.newInstance();
        newInstance.setNamespaceAware(true);
        DocumentBuilder newDocumentBuilder = newInstance.newDocumentBuilder();
        newDocumentBuilder.setEntityResolver(new d4());
        this.f29494h = newDocumentBuilder.parse(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()));
        b();
    }

    private void b() {
        Node firstChild = this.f29494h.getFirstChild();
        while (firstChild.getChildNodes().getLength() == 0) {
            firstChild = firstChild.getNextSibling();
        }
        for (Node firstChild2 = firstChild.getFirstChild(); firstChild2 != null; firstChild2 = firstChild2.getNextSibling()) {
            if (firstChild2.getNodeType() == 1) {
                String localName = firstChild2.getLocalName();
                if (localName.equals("template")) {
                    this.f29488b = firstChild2;
                    this.f29487a = new f(firstChild2);
                } else if (localName.equals("datasets")) {
                    this.f29490d = firstChild2;
                    this.f29489c = new e(firstChild2.getFirstChild());
                }
            }
        }
    }

    public static h2 d(w2 w2Var) {
        d1 d1Var = (d1) w2.x1(w2Var.o0().s(a2.f29109j));
        if (d1Var == null) {
            return null;
        }
        return w2.v1(d1Var.s(a2.Vc));
    }

    public static /* synthetic */ InputSource g(String str, String str2) {
        return new InputSource(new StringReader(""));
    }

    public static byte[] h(Node node) {
        tf.a aVar = new tf.a();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        aVar.d(byteArrayOutputStream, null);
        aVar.c(false);
        aVar.f(node);
        byteArrayOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    public static void j(e4 e4Var, w2 w2Var, q3 q3Var) {
        d1 d1Var = (d1) w2.v1(w2Var.o0().s(a2.f29109j));
        if (d1Var == null) {
            return;
        }
        h2 d10 = d(w2Var);
        if (d10.f()) {
            p0 p0Var = (p0) d10;
            int i10 = -1;
            int i11 = -1;
            for (int i12 = 0; i12 < p0Var.I(); i12 += 2) {
                i3 B = p0Var.B(i12);
                if ("template".equals(B.toString())) {
                    i10 = i12 + 1;
                }
                if ("datasets".equals(B.toString())) {
                    i11 = i12 + 1;
                }
            }
            if (i10 > -1 && i11 > -1) {
                w2Var.P1(p0Var.y(i10));
                w2Var.P1(p0Var.y(i11));
                h3 h3Var = new h3(h(e4Var.f29488b));
                h3Var.I(q3Var.L());
                p0Var.H(i10, q3Var.B(h3Var).a());
                h3 h3Var2 = new h3(h(e4Var.f29490d));
                h3Var2.I(q3Var.L());
                p0Var.H(i11, q3Var.B(h3Var2).a());
                d1Var.D(a2.Vc, new p0(p0Var));
                return;
            }
        }
        a2 a2Var = a2.Vc;
        w2Var.P1(d1Var.s(a2Var));
        h3 h3Var3 = new h3(h(e4Var.f29494h));
        h3Var3.I(q3Var.L());
        d1Var.D(a2Var, q3Var.B(h3Var3).a());
    }

    public String c(String str, com.lowagie.text.pdf.a aVar) {
        Map<String, a.C0428a> b10 = aVar.b();
        if (b10.containsKey(str)) {
            return str;
        }
        if (this.f29491e == null) {
            if (b10.isEmpty() && this.f29493g) {
                this.f29491e = new a(this.f29489c.c().keySet());
            } else {
                this.f29491e = new a(b10.keySet());
            }
        }
        if (this.f29491e.i().containsKey(str)) {
            return this.f29491e.i().get(str);
        }
        return this.f29491e.e(d.h(str));
    }

    public boolean e() {
        return this.f29495i;
    }

    public boolean f() {
        return this.f29493g;
    }

    public void i(q3 q3Var) {
        j(this, this.f29492f, q3Var);
    }
}
