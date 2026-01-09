package ih;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.util.Xml;
import android.view.Menu;
import android.view.MenuInflater;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;
/* compiled from: IconicsMenuInflaterUtil.java */
/* loaded from: classes2.dex */
public class b {
    public static void a(MenuInflater menuInflater, Context context, int i10, Menu menu) {
        b(menuInflater, context, i10, menu, false);
    }

    public static void b(MenuInflater menuInflater, Context context, int i10, Menu menu, boolean z10) {
        menuInflater.inflate(i10, menu);
        d(context, i10, menu, z10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003a, code lost:
        r8 = false;
        r9 = false;
        r10 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003f, code lost:
        if (r8 != false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
        if (r2 == 1) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0043, code lost:
        if (r2 == r3) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0046, code lost:
        if (r2 == 3) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0049, code lost:
        r2 = r19.getName();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004d, code lost:
        if (r9 == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0053, code lost:
        if (r2.equals(r10) == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0055, code lost:
        r9 = false;
        r10 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0061, code lost:
        if ("menu".equals(r2) == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0063, code lost:
        r8 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006a, code lost:
        if (r9 == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0072, code lost:
        r2 = r19.getName();
        r2.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007f, code lost:
        if (r2.equals("item") != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0085, code lost:
        if (r2.equals("menu") != false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0087, code lost:
        r10 = r2;
        r9 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008e, code lost:
        if (r21 == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0090, code lost:
        c(r17, r18, r19, r20, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0098, code lost:
        r2 = new java.util.HashMap();
        r13 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a6, code lost:
        if (r13 >= r19.getAttributeCount()) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a8, code lost:
        r2.put(r19.getAttributeName(r13), r19.getAttributeValue(r13));
        r13 = r13 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b6, code lost:
        r13 = fh.a.a(r17, r18);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ba, code lost:
        if (r13 == null) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00bc, code lost:
        r2 = ((java.lang.String) r2.get("id")).replace("@", "");
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00d2, code lost:
        if (r2.startsWith("+id/") == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d4, code lost:
        r2 = r2.replace("+id/", "");
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00d8, code lost:
        r20.findItem(r17.getResources().getIdentifier(r2, "id", r17.getPackageName())).setIcon(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00eb, code lost:
        r2 = r19.next();
        r3 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00f9, code lost:
        throw new java.lang.RuntimeException("Unexpected end of document");
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00fa, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void c(android.content.Context r17, android.util.AttributeSet r18, org.xmlpull.v1.XmlPullParser r19, android.view.Menu r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ih.b.c(android.content.Context, android.util.AttributeSet, org.xmlpull.v1.XmlPullParser, android.view.Menu, boolean):void");
    }

    public static void d(Context context, int i10, Menu menu, boolean z10) {
        try {
            XmlResourceParser xml = context.getResources().getXml(i10);
            c(context, Xml.asAttributeSet(xml), xml, menu, z10);
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }
}
