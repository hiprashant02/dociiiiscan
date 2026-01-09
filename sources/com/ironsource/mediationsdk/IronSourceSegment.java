package com.ironsource.mediationsdk;

import android.text.TextUtils;
import android.util.Pair;
import com.ironsource.environment.StringUtils;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.o9;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class IronSourceSegment {
    public static final String AGE = "age";
    public static final String GENDER = "gen";
    public static final String IAPT = "iapt";
    public static final String LEVEL = "lvl";
    public static final String PAYING = "pay";
    public static final String USER_CREATION_DATE = "ucd";

    /* renamed from: m  reason: collision with root package name */
    private static final String f25361m = "segName";

    /* renamed from: a  reason: collision with root package name */
    private String f25362a;

    /* renamed from: g  reason: collision with root package name */
    private String f25368g;

    /* renamed from: b  reason: collision with root package name */
    private int f25363b = 999999;

    /* renamed from: c  reason: collision with root package name */
    private double f25364c = 999999.99d;

    /* renamed from: d  reason: collision with root package name */
    private final String f25365d = "custom";

    /* renamed from: e  reason: collision with root package name */
    private final int f25366e = 5;

    /* renamed from: f  reason: collision with root package name */
    private int f25367f = -1;

    /* renamed from: h  reason: collision with root package name */
    private int f25369h = -1;

    /* renamed from: i  reason: collision with root package name */
    private AtomicBoolean f25370i = null;

    /* renamed from: j  reason: collision with root package name */
    private double f25371j = -1.0d;

    /* renamed from: k  reason: collision with root package name */
    private long f25372k = 0;

    /* renamed from: l  reason: collision with root package name */
    private ArrayList<Pair<String, String>> f25373l = new ArrayList<>();

    private boolean a(String str) {
        if (str == null) {
            return false;
        }
        return str.matches("^[a-zA-Z0-9]*$");
    }

    @Deprecated
    public int getAge() {
        return this.f25367f;
    }

    @Deprecated
    public String getGender() {
        return this.f25368g;
    }

    public double getIapt() {
        return this.f25371j;
    }

    public AtomicBoolean getIsPaying() {
        return this.f25370i;
    }

    public int getLevel() {
        return this.f25369h;
    }

    public ArrayList<Pair<String, String>> getSegmentData() {
        ArrayList<Pair<String, String>> arrayList = new ArrayList<>();
        if (this.f25367f != -1) {
            arrayList.add(new Pair<>(AGE, this.f25367f + ""));
        }
        if (!TextUtils.isEmpty(this.f25368g)) {
            arrayList.add(new Pair<>(GENDER, this.f25368g));
        }
        if (this.f25369h != -1) {
            arrayList.add(new Pair<>(LEVEL, this.f25369h + ""));
        }
        if (this.f25370i != null) {
            arrayList.add(new Pair<>(PAYING, this.f25370i + ""));
        }
        if (this.f25371j != -1.0d) {
            arrayList.add(new Pair<>(IAPT, this.f25371j + ""));
        }
        if (this.f25372k != 0) {
            arrayList.add(new Pair<>(USER_CREATION_DATE, this.f25372k + ""));
        }
        if (!TextUtils.isEmpty(this.f25362a)) {
            arrayList.add(new Pair<>(f25361m, this.f25362a));
        }
        arrayList.addAll(this.f25373l);
        return arrayList;
    }

    public String getSegmentName() {
        return this.f25362a;
    }

    public long getUcd() {
        return this.f25372k;
    }

    @Deprecated
    public void setAge(int i10) {
        if (i10 > 0 && i10 <= 199) {
            this.f25367f = i10;
            return;
        }
        IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
        logger.log(ironSourceTag, "setAge( " + i10 + " ) age must be between 1-199", 2);
    }

    public void setCustom(String str, String str2) {
        try {
            if (a(str) && a(str2) && a(str, 1, 32) && a(str2, 1, 32)) {
                String str3 = "custom_" + str;
                if (this.f25373l.size() >= 5) {
                    this.f25373l.remove(0);
                }
                this.f25373l.add(new Pair<>(str3, str2));
                return;
            }
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "setCustom( " + str + " , " + str2 + " ) key and value must be alphanumeric and 1-32 in length", 2);
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    @Deprecated
    public void setGender(String str) {
        if (!TextUtils.isEmpty(str) && (StringUtils.toLowerCase(str).equals(IronSourceConstants.a.f26013b) || StringUtils.toLowerCase(str).equals(IronSourceConstants.a.f26014c))) {
            this.f25368g = str;
            return;
        }
        IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
        logger.log(ironSourceTag, "setGender( " + str + " ) is invalid", 2);
    }

    public void setIAPTotal(double d10) {
        if (d10 > 0.0d && d10 < this.f25364c) {
            this.f25371j = Math.floor(d10 * 100.0d) / 100.0d;
            return;
        }
        IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
        logger.log(ironSourceTag, "setIAPTotal( " + d10 + " ) iapt must be between 0-" + this.f25364c, 2);
    }

    public void setIsPaying(boolean z10) {
        if (this.f25370i == null) {
            this.f25370i = new AtomicBoolean();
        }
        this.f25370i.set(z10);
    }

    public void setLevel(int i10) {
        if (i10 > 0 && i10 < this.f25363b) {
            this.f25369h = i10;
            return;
        }
        IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
        logger.log(ironSourceTag, "setLevel( " + i10 + " ) level must be between 1-" + this.f25363b, 2);
    }

    public void setSegmentName(String str) {
        if (a(str) && a(str, 1, 32)) {
            this.f25362a = str;
            return;
        }
        IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
        logger.log(ironSourceTag, "setSegmentName( " + str + " ) segment name must be alphanumeric and 1-32 in length", 2);
    }

    public void setUserCreationDate(long j10) {
        if (j10 > 0) {
            this.f25372k = j10;
            return;
        }
        IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
        logger.log(ironSourceTag, "setUserCreationDate( " + j10 + " ) is an invalid timestamp", 2);
    }

    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        Iterator<Pair<String, String>> it2 = getSegmentData().iterator();
        while (it2.hasNext()) {
            Pair<String, String> next = it2.next();
            try {
                jSONObject.put((String) next.first, next.second);
            } catch (JSONException e10) {
                o9.d().a(e10);
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.error("exception " + e10.getMessage());
            }
        }
        return jSONObject;
    }

    private boolean a(String str, int i10, int i11) {
        return str != null && str.length() >= i10 && str.length() <= i11;
    }
}
