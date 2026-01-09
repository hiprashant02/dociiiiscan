package w2;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.SimpleTimeZone;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
/* compiled from: BoxDateFormat.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static final ThreadLocal<DateFormat> f54041a = new C0734a();

    /* renamed from: b  reason: collision with root package name */
    private static final d f54042b = d.g("yyyy-MM-dd'T'HH:mm:ssZ");

    /* renamed from: c  reason: collision with root package name */
    private static ConcurrentHashMap<String, TimeZone> f54043c = new ConcurrentHashMap<>(10);

    /* compiled from: BoxDateFormat.java */
    /* renamed from: w2.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class C0734a extends ThreadLocal<DateFormat> {
        C0734a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public DateFormat initialValue() {
            return new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz");
        }
    }

    public static String a(Date date) {
        String b10 = f54042b.b(date);
        return b10.substring(0, 22) + ":" + b10.substring(22);
    }

    private static TimeZone b(String str) {
        int intValue;
        TimeZone timeZone = f54043c.get(str);
        if (timeZone != null) {
            return timeZone;
        }
        if (str.equals("Z")) {
            TimeZone timeZone2 = TimeZone.getTimeZone("UTC");
            f54043c.put(str, timeZone2);
            return timeZone2;
        }
        int i10 = 0;
        if (str.charAt(0) == '+') {
            i10 = 1;
        }
        Integer valueOf = Integer.valueOf(Integer.parseInt(str.substring(i10, 3)));
        Integer valueOf2 = Integer.valueOf(Integer.parseInt(str.substring(4)));
        int intValue2 = valueOf.intValue() * 3600000;
        if (valueOf.intValue() < 0) {
            intValue = intValue2 - (valueOf2.intValue() * 60000);
        } else {
            intValue = intValue2 + (valueOf2.intValue() * 60000);
        }
        SimpleTimeZone simpleTimeZone = new SimpleTimeZone(intValue, str);
        f54043c.put(str, simpleTimeZone);
        return simpleTimeZone;
    }

    public static Date c(String str) {
        Integer valueOf = Integer.valueOf(Integer.parseInt(str.substring(0, 4)));
        Integer valueOf2 = Integer.valueOf(Integer.parseInt(str.substring(5, 7)) - 1);
        Integer valueOf3 = Integer.valueOf(Integer.parseInt(str.substring(8, 10)));
        Integer valueOf4 = Integer.valueOf(Integer.parseInt(str.substring(11, 13)));
        Integer valueOf5 = Integer.valueOf(Integer.parseInt(str.substring(14, 16)));
        Integer valueOf6 = Integer.valueOf(Integer.parseInt(str.substring(17, 19)));
        Calendar calendar = Calendar.getInstance(b(str.substring(19)));
        calendar.set(14, 0);
        calendar.set(valueOf.intValue(), valueOf2.intValue(), valueOf3.intValue(), valueOf4.intValue(), valueOf5.intValue(), valueOf6.intValue());
        return calendar.getTime();
    }

    public static Date d(String str) {
        return f54041a.get().parse(str);
    }
}
