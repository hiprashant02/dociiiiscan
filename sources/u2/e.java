package u2;

import com.android.volley.a;
import com.ironsource.b9;
import com.ironsource.cc;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.TreeSet;
/* compiled from: HttpHeaderParser.java */
/* loaded from: classes.dex */
public class e {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<t2.b> a(List<t2.b> list, a.C0146a c0146a) {
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        if (!list.isEmpty()) {
            for (t2.b bVar : list) {
                treeSet.add(bVar.a());
            }
        }
        ArrayList arrayList = new ArrayList(list);
        List<t2.b> list2 = c0146a.f8691h;
        if (list2 != null) {
            if (!list2.isEmpty()) {
                for (t2.b bVar2 : c0146a.f8691h) {
                    if (!treeSet.contains(bVar2.a())) {
                        arrayList.add(bVar2);
                    }
                }
            }
        } else if (!c0146a.f8690g.isEmpty()) {
            for (Map.Entry<String, String> entry : c0146a.f8690g.entrySet()) {
                if (!treeSet.contains(entry.getKey())) {
                    arrayList.add(new t2.b(entry.getKey(), entry.getValue()));
                }
            }
        }
        return arrayList;
    }

    static String b(long j10) {
        return d("EEE, dd MMM yyyy HH:mm:ss 'GMT'").format(new Date(j10));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Map<String, String> c(a.C0146a c0146a) {
        if (c0146a == null) {
            return Collections.emptyMap();
        }
        HashMap hashMap = new HashMap();
        String str = c0146a.f8685b;
        if (str != null) {
            hashMap.put("If-None-Match", str);
        }
        long j10 = c0146a.f8687d;
        if (j10 > 0) {
            hashMap.put("If-Modified-Since", b(j10));
        }
        return hashMap;
    }

    private static SimpleDateFormat d(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return simpleDateFormat;
    }

    public static a.C0146a e(t2.d dVar) {
        long j10;
        boolean z10;
        long j11;
        long j12;
        long j13;
        long j14;
        long j15;
        long j16;
        long j17;
        long currentTimeMillis = System.currentTimeMillis();
        Map<String, String> map = dVar.f52795c;
        if (map == null) {
            return null;
        }
        String str = map.get("Date");
        if (str != null) {
            j10 = h(str);
        } else {
            j10 = 0;
        }
        String str2 = map.get("Cache-Control");
        int i10 = 0;
        if (str2 != null) {
            String[] split = str2.split(SchemaConstants.SEPARATOR_COMMA, 0);
            z10 = false;
            j11 = 0;
            j12 = 0;
            while (i10 < split.length) {
                String trim = split[i10].trim();
                if (trim.equals("no-cache") || trim.equals("no-store")) {
                    return null;
                }
                if (trim.startsWith("max-age=")) {
                    try {
                        j11 = Long.parseLong(trim.substring(8));
                    } catch (Exception unused) {
                    }
                } else if (trim.startsWith("stale-while-revalidate=")) {
                    j12 = Long.parseLong(trim.substring(23));
                } else if (trim.equals("must-revalidate") || trim.equals("proxy-revalidate")) {
                    z10 = true;
                }
                i10++;
            }
            i10 = 1;
        } else {
            z10 = false;
            j11 = 0;
            j12 = 0;
        }
        String str3 = map.get("Expires");
        if (str3 != null) {
            j13 = h(str3);
        } else {
            j13 = 0;
        }
        String str4 = map.get("Last-Modified");
        if (str4 != null) {
            j14 = h(str4);
        } else {
            j14 = 0;
        }
        String str5 = map.get("ETag");
        if (i10 != 0) {
            j16 = currentTimeMillis + (j11 * 1000);
            if (z10) {
                j17 = j16;
            } else {
                j17 = (j12 * 1000) + j16;
            }
            j15 = j17;
        } else {
            j15 = 0;
            if (j10 > 0 && j13 >= j10) {
                j16 = currentTimeMillis + (j13 - j10);
                j15 = j16;
            } else {
                j16 = 0;
            }
        }
        a.C0146a c0146a = new a.C0146a();
        c0146a.f8684a = dVar.f52794b;
        c0146a.f8685b = str5;
        c0146a.f8689f = j16;
        c0146a.f8688e = j15;
        c0146a.f8686c = j10;
        c0146a.f8687d = j14;
        c0146a.f8690g = map;
        c0146a.f8691h = dVar.f52796d;
        return c0146a;
    }

    public static String f(Map<String, String> map) {
        return g(map, "ISO-8859-1");
    }

    public static String g(Map<String, String> map, String str) {
        if (map == null) {
            return str;
        }
        String str2 = map.get("Content-Type");
        if (str2 != null) {
            String[] split = str2.split(AuthenticationConstants.Broker.CHALLENGE_REQUEST_CERT_AUTH_DELIMETER, 0);
            for (int i10 = 1; i10 < split.length; i10++) {
                String[] split2 = split[i10].trim().split(b9.i.f23662b, 0);
                if (split2.length == 2 && split2[0].equals(cc.M)) {
                    return split2[1];
                }
            }
        }
        return str;
    }

    public static long h(String str) {
        try {
            return d("EEE, dd MMM yyyy HH:mm:ss zzz").parse(str).getTime();
        } catch (ParseException e10) {
            if (!"0".equals(str) && !"-1".equals(str)) {
                com.android.volley.g.d(e10, "Unable to parse dateStr: %s, falling back to 0", str);
                return 0L;
            }
            com.android.volley.g.e("Unable to parse dateStr: %s, falling back to 0", str);
            return 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<t2.b> i(Map<String, String> map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(new t2.b(entry.getKey(), entry.getValue()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Map<String, String> j(List<t2.b> list) {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        for (t2.b bVar : list) {
            treeMap.put(bVar.a(), bVar.b());
        }
        return treeMap;
    }
}
