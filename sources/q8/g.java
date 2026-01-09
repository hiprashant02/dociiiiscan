package q8;

import com.fasterxml.jackson.core.JsonFactory;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Util.java */
/* loaded from: classes2.dex */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    public static final JsonFactory f50984a = new JsonFactory();

    /* renamed from: b  reason: collision with root package name */
    private static final TimeZone f50985b = TimeZone.getTimeZone("UTC");

    /* renamed from: c  reason: collision with root package name */
    private static final int f50986c = "yyyy-MM-dd'T'HH:mm:ss'Z'".replace("'", "").length();

    /* renamed from: d  reason: collision with root package name */
    private static final int f50987d = "yyyy-MM-dd".replace("'", "").length();

    public static String a(Date date) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.ENGLISH);
        simpleDateFormat.setCalendar(new GregorianCalendar(f50985b));
        return simpleDateFormat.format(date);
    }

    public static Date b(String str) {
        SimpleDateFormat simpleDateFormat;
        int length = str.length();
        if (length == f50986c) {
            simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.ENGLISH);
        } else if (length == f50987d) {
            simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH);
        } else {
            throw new ParseException("timestamp has unexpected format: '" + str + "'", 0);
        }
        simpleDateFormat.setCalendar(new GregorianCalendar(f50985b));
        return simpleDateFormat.parse(str);
    }
}
