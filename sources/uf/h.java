package uf;

import com.lowagie.text.pdf.b1;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.util.Map;
/* compiled from: XmpWriter.java */
/* loaded from: classes4.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    protected int f53733a;

    /* renamed from: b  reason: collision with root package name */
    protected OutputStreamWriter f53734b;

    /* renamed from: c  reason: collision with root package name */
    protected String f53735c;

    /* renamed from: d  reason: collision with root package name */
    protected char f53736d;

    public h(OutputStream outputStream, String str, int i10) {
        this.f53736d = 'w';
        this.f53733a = i10;
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStream, str);
        this.f53734b = outputStreamWriter;
        outputStreamWriter.write("<?xpacket begin=\"\ufeff\" id=\"W5M0MpCehiHzreSzNTczkc9d\"?>\n");
        this.f53734b.write("<x:xmpmeta xmlns:x=\"adobe:ns:meta/\">\n");
        this.f53734b.write("<rdf:RDF xmlns:rdf=\"http://www.w3.org/1999/02/22-rdf-syntax-ns#\">\n");
        this.f53735c = "";
    }

    public void a(g gVar) {
        this.f53734b.write("<rdf:Description rdf:about=\"");
        this.f53734b.write(this.f53735c);
        this.f53734b.write("\" ");
        this.f53734b.write(gVar.b());
        this.f53734b.write(">");
        this.f53734b.write(gVar.toString());
        this.f53734b.write("</rdf:Description>\n");
    }

    public void b() {
        String str;
        this.f53734b.write("</rdf:RDF>");
        this.f53734b.write("</x:xmpmeta>\n");
        for (int i10 = 0; i10 < this.f53733a; i10++) {
            this.f53734b.write("                                                                                                   \n");
        }
        OutputStreamWriter outputStreamWriter = this.f53734b;
        if (this.f53736d == 'r') {
            str = "<?xpacket end=\"r\"?>";
        } else {
            str = "<?xpacket end=\"w\"?>";
        }
        outputStreamWriter.write(str);
        this.f53734b.flush();
        this.f53734b.close();
    }

    public h(OutputStream outputStream) {
        this(outputStream, "UTF-8", 20);
    }

    public h(OutputStream outputStream, Map map) {
        this(outputStream);
        if (map != null) {
            a aVar = new a();
            b bVar = new b();
            d dVar = new d();
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                if (str2 != null) {
                    if ("Title".equals(str)) {
                        aVar.j(str2);
                    }
                    if ("Author".equals(str)) {
                        aVar.g(str2);
                    }
                    if ("Subject".equals(str)) {
                        aVar.i(str2);
                        aVar.h(str2);
                    }
                    if ("Keywords".equals(str)) {
                        bVar.g(str2);
                    }
                    if ("Creator".equals(str)) {
                        dVar.h(str2);
                    }
                    if ("Producer".equals(str)) {
                        bVar.h(str2);
                    }
                    if ("CreationDate".equals(str)) {
                        dVar.g(b1.z(str2));
                    }
                    if ("ModDate".equals(str)) {
                        dVar.i(b1.z(str2));
                    }
                }
            }
            if (aVar.size() > 0) {
                a(aVar);
            }
            if (bVar.size() > 0) {
                a(bVar);
            }
            if (dVar.size() > 0) {
                a(dVar);
            }
        }
    }
}
