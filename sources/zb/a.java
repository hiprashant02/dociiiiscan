package zb;

import android.text.TextUtils;
import bc.a;
import com.google.firebase.abt.AbtException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
/* compiled from: AbtExperimentInfo.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: g  reason: collision with root package name */
    private static final String[] f55834g = {"experimentId", "experimentStartTime", "timeToLiveMillis", "triggerTimeoutMillis", "variantId"};

    /* renamed from: h  reason: collision with root package name */
    static final DateFormat f55835h = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);

    /* renamed from: a  reason: collision with root package name */
    private final String f55836a;

    /* renamed from: b  reason: collision with root package name */
    private final String f55837b;

    /* renamed from: c  reason: collision with root package name */
    private final String f55838c;

    /* renamed from: d  reason: collision with root package name */
    private final Date f55839d;

    /* renamed from: e  reason: collision with root package name */
    private final long f55840e;

    /* renamed from: f  reason: collision with root package name */
    private final long f55841f;

    public a(String str, String str2, String str3, Date date, long j10, long j11) {
        this.f55836a = str;
        this.f55837b = str2;
        this.f55838c = str3;
        this.f55839d = date;
        this.f55840e = j10;
        this.f55841f = j11;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a a(a.c cVar) {
        String str = cVar.f7631d;
        if (str == null) {
            str = "";
        }
        return new a(cVar.f7629b, String.valueOf(cVar.f7630c), str, new Date(cVar.f7640m), cVar.f7632e, cVar.f7637j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a b(Map<String, String> map) {
        String str;
        g(map);
        try {
            Date parse = f55835h.parse(map.get("experimentStartTime"));
            long parseLong = Long.parseLong(map.get("triggerTimeoutMillis"));
            long parseLong2 = Long.parseLong(map.get("timeToLiveMillis"));
            String str2 = map.get("experimentId");
            String str3 = map.get("variantId");
            if (map.containsKey("triggerEvent")) {
                str = map.get("triggerEvent");
            } else {
                str = "";
            }
            return new a(str2, str3, str, parse, parseLong, parseLong2);
        } catch (NumberFormatException e10) {
            throw new AbtException("Could not process experiment: one of the durations could not be converted into a long.", e10);
        } catch (ParseException e11) {
            throw new AbtException("Could not process experiment: parsing experiment start time failed.", e11);
        }
    }

    private static void g(Map<String, String> map) {
        String[] strArr;
        ArrayList arrayList = new ArrayList();
        for (String str : f55834g) {
            if (!map.containsKey(str)) {
                arrayList.add(str);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        throw new AbtException(String.format("The following keys are missing from the experiment info map: %s", arrayList));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String c() {
        return this.f55836a;
    }

    long d() {
        return this.f55839d.getTime();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String e() {
        return this.f55837b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a.c f(String str) {
        String str2;
        a.c cVar = new a.c();
        cVar.f7628a = str;
        cVar.f7640m = d();
        cVar.f7629b = this.f55836a;
        cVar.f7630c = this.f55837b;
        if (TextUtils.isEmpty(this.f55838c)) {
            str2 = null;
        } else {
            str2 = this.f55838c;
        }
        cVar.f7631d = str2;
        cVar.f7632e = this.f55840e;
        cVar.f7637j = this.f55841f;
        return cVar;
    }
}
