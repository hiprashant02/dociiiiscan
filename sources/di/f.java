package di;

import com.ironsource.b9;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.util.Hashtable;
import java.util.StringTokenizer;
/* compiled from: MimeTypeFile.java */
/* loaded from: classes3.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    private String f41516a;

    /* renamed from: b  reason: collision with root package name */
    private Hashtable f41517b;

    public f(String str) {
        this.f41516a = null;
        this.f41517b = new Hashtable();
        this.f41516a = str;
        FileReader fileReader = new FileReader(new File(this.f41516a));
        try {
            d(new BufferedReader(fileReader));
        } finally {
            try {
                fileReader.close();
            } catch (IOException unused) {
            }
        }
    }

    private void d(BufferedReader bufferedReader) {
        String str;
        String readLine;
        loop0: while (true) {
            str = null;
            while (true) {
                readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break loop0;
                }
                if (str != null) {
                    readLine = str + readLine;
                }
                int length = readLine.length();
                if (readLine.length() > 0) {
                    int i10 = length - 1;
                    if (readLine.charAt(i10) == '\\') {
                        str = readLine.substring(0, i10);
                    }
                }
            }
            e(readLine);
        }
        if (str != null) {
            e(str);
        }
    }

    private void e(String str) {
        e eVar;
        String str2;
        e eVar2;
        String trim = str.trim();
        if (trim.length() == 0 || trim.charAt(0) == '#') {
            return;
        }
        if (trim.indexOf(61) > 0) {
            a aVar = new a(trim);
            String str3 = null;
            while (aVar.a()) {
                String b10 = aVar.b();
                if (aVar.a() && aVar.b().equals(b9.i.f23662b) && aVar.a()) {
                    str2 = aVar.b();
                } else {
                    str2 = null;
                }
                if (str2 == null) {
                    if (b.a()) {
                        b.b("Bad .mime.types entry: " + trim);
                        return;
                    }
                    return;
                } else if (b10.equals("type")) {
                    str3 = str2;
                } else if (b10.equals("exts")) {
                    StringTokenizer stringTokenizer = new StringTokenizer(str2, SchemaConstants.SEPARATOR_COMMA);
                    while (stringTokenizer.hasMoreTokens()) {
                        String nextToken = stringTokenizer.nextToken();
                        this.f41517b.put(nextToken, new e(str3, nextToken));
                        if (b.a()) {
                            b.b("Added: " + eVar2.toString());
                        }
                    }
                }
            }
            return;
        }
        StringTokenizer stringTokenizer2 = new StringTokenizer(trim);
        if (stringTokenizer2.countTokens() == 0) {
            return;
        }
        String nextToken2 = stringTokenizer2.nextToken();
        while (stringTokenizer2.hasMoreTokens()) {
            String nextToken3 = stringTokenizer2.nextToken();
            this.f41517b.put(nextToken3, new e(nextToken2, nextToken3));
            if (b.a()) {
                b.b("Added: " + eVar.toString());
            }
        }
    }

    public void a(String str) {
        try {
            d(new BufferedReader(new StringReader(str)));
        } catch (IOException unused) {
        }
    }

    public String b(String str) {
        e c10 = c(str);
        if (c10 != null) {
            return c10.a();
        }
        return null;
    }

    public e c(String str) {
        return (e) this.f41517b.get(str);
    }

    public f(InputStream inputStream) {
        this.f41516a = null;
        this.f41517b = new Hashtable();
        d(new BufferedReader(new InputStreamReader(inputStream, "iso-8859-1")));
    }

    public f() {
        this.f41516a = null;
        this.f41517b = new Hashtable();
    }
}
