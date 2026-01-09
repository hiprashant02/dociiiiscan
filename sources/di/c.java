package di;

import com.sun.activation.registries.MailcapParseException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
/* compiled from: MailcapFile.java */
/* loaded from: classes3.dex */
public class c {

    /* renamed from: d  reason: collision with root package name */
    private static boolean f41503d = false;

    /* renamed from: a  reason: collision with root package name */
    private Map f41504a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private Map f41505b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private Map f41506c = new HashMap();

    static {
        try {
            f41503d = Boolean.getBoolean("javax.activation.addreverse");
        } catch (Throwable unused) {
        }
    }

    public c(String str) {
        if (b.a()) {
            b.b("new MailcapFile: file " + str);
        }
        FileReader fileReader = null;
        try {
            FileReader fileReader2 = new FileReader(str);
            try {
                g(new BufferedReader(fileReader2));
                try {
                    fileReader2.close();
                } catch (IOException unused) {
                }
            } catch (Throwable th2) {
                th = th2;
                fileReader = fileReader2;
                if (fileReader != null) {
                    try {
                        fileReader.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private Map f(Map map, Map map2) {
        HashMap hashMap = new HashMap(map);
        for (String str : map2.keySet()) {
            List list = (List) hashMap.get(str);
            if (list == null) {
                hashMap.put(str, map2.get(str));
            } else {
                ArrayList arrayList = new ArrayList(list);
                arrayList.addAll((List) map2.get(str));
                hashMap.put(str, arrayList);
            }
        }
        return hashMap;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x005c, code lost:
        h(r1 + r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void g(java.io.Reader r7) {
        /*
            r6 = this;
            java.io.BufferedReader r0 = new java.io.BufferedReader
            r0.<init>(r7)
            r7 = 0
        L6:
            r1 = r7
        L7:
            java.lang.String r2 = r0.readLine()
            if (r2 != 0) goto Le
            return
        Le:
            java.lang.String r2 = r2.trim()
            r3 = 0
            char r4 = r2.charAt(r3)     // Catch: java.lang.Throwable -> L7
            r5 = 35
            if (r4 != r5) goto L1c
            goto L7
        L1c:
            int r4 = r2.length()     // Catch: java.lang.Throwable -> L7
            int r4 = r4 + (-1)
            char r4 = r2.charAt(r4)     // Catch: java.lang.Throwable -> L7
            r5 = 92
            if (r4 != r5) goto L4e
            if (r1 == 0) goto L43
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L7
            int r5 = r2.length()     // Catch: java.lang.Throwable -> L7
            int r5 = r5 + (-1)
            java.lang.String r2 = r2.substring(r3, r5)     // Catch: java.lang.Throwable -> L7
            r4.append(r2)     // Catch: java.lang.Throwable -> L7
            java.lang.String r1 = r4.toString()     // Catch: java.lang.Throwable -> L7
            goto L7
        L43:
            int r4 = r2.length()     // Catch: java.lang.Throwable -> L7
            int r4 = r4 + (-1)
            java.lang.String r1 = r2.substring(r3, r4)     // Catch: java.lang.Throwable -> L7
            goto L7
        L4e:
            if (r1 == 0) goto L60
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L7
            r3.append(r2)     // Catch: java.lang.Throwable -> L7
            java.lang.String r1 = r3.toString()     // Catch: java.lang.Throwable -> L7
            r6.h(r1)     // Catch: com.sun.activation.registries.MailcapParseException -> L6 java.lang.Throwable -> L7
            goto L6
        L60:
            r6.h(r2)     // Catch: java.lang.Throwable -> L7
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: di.c.g(java.io.Reader):void");
    }

    protected static void i(int i10, int i11, int i12, int i13, String str) {
        if (b.a()) {
            b.b("PARSE ERROR: Encountered a " + d.g(i13) + " token (" + str + ") while expecting a " + d.g(i10) + ", a " + d.g(i11) + ", or a " + d.g(i12) + " token.");
        }
        throw new MailcapParseException("Encountered a " + d.g(i13) + " token (" + str + ") while expecting a " + d.g(i10) + ", a " + d.g(i11) + ", or a " + d.g(i12) + " token.");
    }

    protected static void j(int i10, int i11, int i12, String str) {
        throw new MailcapParseException("Encountered a " + d.g(i12) + " token (" + str + ") while expecting a " + d.g(i10) + " or a " + d.g(i11) + " token.");
    }

    protected static void k(int i10, int i11, String str) {
        throw new MailcapParseException("Encountered a " + d.g(i11) + " token (" + str + ") while expecting a " + d.g(i10) + " token.");
    }

    public void a(String str) {
        if (b.a()) {
            b.b("appendToMailcap: " + str);
        }
        try {
            g(new StringReader(str));
        } catch (IOException unused) {
        }
    }

    public Map b(String str) {
        Map map = (Map) this.f41505b.get(str);
        int indexOf = str.indexOf(47) + 1;
        if (!str.substring(indexOf).equals("*")) {
            Map map2 = (Map) this.f41505b.get(String.valueOf(str.substring(0, indexOf)) + "*");
            if (map2 != null) {
                if (map != null) {
                    return f(map, map2);
                }
                return map2;
            }
            return map;
        }
        return map;
    }

    public Map c(String str) {
        Map map = (Map) this.f41504a.get(str);
        int indexOf = str.indexOf(47) + 1;
        if (!str.substring(indexOf).equals("*")) {
            Map map2 = (Map) this.f41504a.get(String.valueOf(str.substring(0, indexOf)) + "*");
            if (map2 != null) {
                if (map != null) {
                    return f(map, map2);
                }
                return map2;
            }
            return map;
        }
        return map;
    }

    public String[] d() {
        HashSet hashSet = new HashSet(this.f41504a.keySet());
        hashSet.addAll(this.f41505b.keySet());
        hashSet.addAll(this.f41506c.keySet());
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    public String[] e(String str) {
        List list = (List) this.f41506c.get(str.toLowerCase(Locale.ENGLISH));
        if (list != null) {
            return (String[]) list.toArray(new String[list.size()]);
        }
        return null;
    }

    protected void h(String str) {
        String str2;
        int h10;
        Map map;
        d dVar = new d(str);
        dVar.k(false);
        if (b.a()) {
            b.b("parse: " + str);
        }
        int h11 = dVar.h();
        if (h11 != 2) {
            k(2, h11, dVar.b());
        }
        String b10 = dVar.b();
        Locale locale = Locale.ENGLISH;
        String lowerCase = b10.toLowerCase(locale);
        int h12 = dVar.h();
        if (h12 != 47 && h12 != 59) {
            j(47, 59, h12, dVar.b());
        }
        if (h12 == 47) {
            int h13 = dVar.h();
            if (h13 != 2) {
                k(2, h13, dVar.b());
            }
            str2 = dVar.b().toLowerCase(locale);
            h12 = dVar.h();
        } else {
            str2 = "*";
        }
        String str3 = String.valueOf(lowerCase) + "/" + str2;
        if (b.a()) {
            b.b("  Type: " + str3);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (h12 != 59) {
            k(59, h12, dVar.b());
        }
        dVar.k(true);
        int h14 = dVar.h();
        dVar.k(false);
        if (h14 != 2 && h14 != 59) {
            j(2, 59, h14, dVar.b());
        }
        if (h14 == 2) {
            List list = (List) this.f41506c.get(str3);
            if (list == null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(str);
                this.f41506c.put(str3, arrayList);
            } else {
                list.add(str);
            }
        }
        if (h14 != 59) {
            h14 = dVar.h();
        }
        if (h14 == 59) {
            boolean z10 = false;
            do {
                int h15 = dVar.h();
                if (h15 != 2) {
                    k(2, h15, dVar.b());
                }
                String lowerCase2 = dVar.b().toLowerCase(Locale.ENGLISH);
                h10 = dVar.h();
                if (h10 != 61 && h10 != 59 && h10 != 5) {
                    i(61, 59, 5, h10, dVar.b());
                }
                if (h10 == 61) {
                    dVar.k(true);
                    int h16 = dVar.h();
                    dVar.k(false);
                    if (h16 != 2) {
                        k(2, h16, dVar.b());
                    }
                    String b11 = dVar.b();
                    if (lowerCase2.startsWith("x-java-")) {
                        String substring = lowerCase2.substring(7);
                        if (substring.equals("fallback-entry") && b11.equalsIgnoreCase("true")) {
                            z10 = true;
                        } else {
                            if (b.a()) {
                                b.b("    Command: " + substring + ", Class: " + b11);
                            }
                            List list2 = (List) linkedHashMap.get(substring);
                            if (list2 == null) {
                                list2 = new ArrayList();
                                linkedHashMap.put(substring, list2);
                            }
                            if (f41503d) {
                                list2.add(0, b11);
                            } else {
                                list2.add(b11);
                            }
                        }
                    }
                    h10 = dVar.h();
                    continue;
                }
            } while (h10 == 59);
            if (z10) {
                map = this.f41505b;
            } else {
                map = this.f41504a;
            }
            Map map2 = (Map) map.get(str3);
            if (map2 == null) {
                map.put(str3, linkedHashMap);
                return;
            }
            if (b.a()) {
                b.b("Merging commands for type " + str3);
            }
            for (String str4 : map2.keySet()) {
                List list3 = (List) map2.get(str4);
                List<String> list4 = (List) linkedHashMap.get(str4);
                if (list4 != null) {
                    for (String str5 : list4) {
                        if (!list3.contains(str5)) {
                            if (f41503d) {
                                list3.add(0, str5);
                            } else {
                                list3.add(str5);
                            }
                        }
                    }
                }
            }
            for (String str6 : linkedHashMap.keySet()) {
                if (!map2.containsKey(str6)) {
                    map2.put(str6, (List) linkedHashMap.get(str6));
                }
            }
        } else if (h14 != 5) {
            j(5, 59, h14, dVar.b());
        }
    }

    public c(InputStream inputStream) {
        if (b.a()) {
            b.b("new MailcapFile: InputStream");
        }
        g(new BufferedReader(new InputStreamReader(inputStream, "iso-8859-1")));
    }

    public c() {
        if (b.a()) {
            b.b("new MailcapFile: default");
        }
    }
}
