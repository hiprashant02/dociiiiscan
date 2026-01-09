package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import com.iab.omid.library.ironsrc.Omid;
import com.iab.omid.library.ironsrc.adsession.AdEvents;
import com.iab.omid.library.ironsrc.adsession.AdSession;
import com.iab.omid.library.ironsrc.adsession.AdSessionConfiguration;
import com.iab.omid.library.ironsrc.adsession.AdSessionContext;
import com.iab.omid.library.ironsrc.adsession.CreativeType;
import com.iab.omid.library.ironsrc.adsession.ImpressionType;
import com.iab.omid.library.ironsrc.adsession.Owner;
import com.iab.omid.library.ironsrc.adsession.Partner;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class io {

    /* renamed from: d  reason: collision with root package name */
    public static final String f24810d = "Ironsrc";

    /* renamed from: e  reason: collision with root package name */
    public static final String f24811e = "7";

    /* renamed from: f  reason: collision with root package name */
    public static final String f24812f = Omid.getVersion();

    /* renamed from: g  reason: collision with root package name */
    public static final String f24813g = "omidVersion";

    /* renamed from: h  reason: collision with root package name */
    public static final String f24814h = "omidPartnerName";

    /* renamed from: i  reason: collision with root package name */
    public static final String f24815i = "omidPartnerVersion";

    /* renamed from: j  reason: collision with root package name */
    public static final String f24816j = "omidActiveAdSessions";

    /* renamed from: k  reason: collision with root package name */
    private static final String f24817k = "Invalid OMID impressionOwner";

    /* renamed from: l  reason: collision with root package name */
    private static final String f24818l = "Invalid OMID videoEventsOwner";

    /* renamed from: m  reason: collision with root package name */
    private static final String f24819m = "Missing OMID impressionOwner";

    /* renamed from: n  reason: collision with root package name */
    private static final String f24820n = "Missing OMID videoEventsOwner";

    /* renamed from: o  reason: collision with root package name */
    private static final String f24821o = "OMID has not been activated";

    /* renamed from: p  reason: collision with root package name */
    private static final String f24822p = "Missing OMID creativeType";

    /* renamed from: q  reason: collision with root package name */
    private static final String f24823q = "Missing adview id in OMID params";

    /* renamed from: r  reason: collision with root package name */
    private static final String f24824r = "No adview found with the provided adViewId";

    /* renamed from: s  reason: collision with root package name */
    private static final String f24825s = "OMID Session has already started";

    /* renamed from: t  reason: collision with root package name */
    private static final String f24826t = "OMID Session has not started";

    /* renamed from: a  reason: collision with root package name */
    private final Partner f24827a = Partner.createPartner(f24810d, f24811e);

    /* renamed from: c  reason: collision with root package name */
    private boolean f24829c = false;

    /* renamed from: b  reason: collision with root package name */
    private final HashMap<String, AdSession> f24828b = new HashMap<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: i  reason: collision with root package name */
        private static final String f24830i = "isolateVerificationScripts";

        /* renamed from: j  reason: collision with root package name */
        private static final String f24831j = "impressionOwner";

        /* renamed from: k  reason: collision with root package name */
        private static final String f24832k = "videoEventsOwner";

        /* renamed from: l  reason: collision with root package name */
        private static final String f24833l = "customReferenceData";

        /* renamed from: m  reason: collision with root package name */
        private static final String f24834m = "creativeType";

        /* renamed from: n  reason: collision with root package name */
        private static final String f24835n = "impressionType";

        /* renamed from: o  reason: collision with root package name */
        public static final String f24836o = "adViewId";

        /* renamed from: a  reason: collision with root package name */
        public boolean f24837a;

        /* renamed from: b  reason: collision with root package name */
        public Owner f24838b;

        /* renamed from: c  reason: collision with root package name */
        public Owner f24839c;

        /* renamed from: d  reason: collision with root package name */
        public String f24840d;

        /* renamed from: e  reason: collision with root package name */
        public ImpressionType f24841e;

        /* renamed from: f  reason: collision with root package name */
        public CreativeType f24842f;

        /* renamed from: g  reason: collision with root package name */
        public String f24843g;

        /* renamed from: h  reason: collision with root package name */
        public Owner f24844h;

        public static a a(JSONObject jSONObject) {
            a aVar = new a();
            aVar.f24837a = jSONObject.optBoolean(f24830i, false);
            String optString = jSONObject.optString(f24831j, "");
            if (!TextUtils.isEmpty(optString)) {
                try {
                    aVar.f24838b = Owner.valueOf(optString.toUpperCase(Locale.getDefault()));
                    String optString2 = jSONObject.optString(f24832k, "");
                    if (!TextUtils.isEmpty(optString)) {
                        try {
                            aVar.f24839c = Owner.valueOf(optString2.toUpperCase(Locale.getDefault()));
                            aVar.f24840d = jSONObject.optString(f24833l, "");
                            aVar.f24842f = b(jSONObject);
                            aVar.f24841e = c(jSONObject);
                            aVar.f24843g = e(jSONObject);
                            aVar.f24844h = d(jSONObject);
                            return aVar;
                        } catch (IllegalArgumentException e10) {
                            o9.d().a(e10);
                            throw new IllegalArgumentException("Invalid OMID videoEventsOwner " + optString2);
                        }
                    }
                    throw new IllegalArgumentException(io.f24820n);
                } catch (IllegalArgumentException e11) {
                    o9.d().a(e11);
                    throw new IllegalArgumentException("Invalid OMID impressionOwner " + optString);
                }
            }
            throw new IllegalArgumentException(io.f24819m);
        }

        private static CreativeType b(JSONObject jSONObject) {
            CreativeType[] values;
            String optString = jSONObject.optString(f24834m, "");
            if (!TextUtils.isEmpty(optString)) {
                for (CreativeType creativeType : CreativeType.values()) {
                    if (optString.equalsIgnoreCase(creativeType.toString())) {
                        return creativeType;
                    }
                }
                throw new IllegalArgumentException(io.f24822p + optString);
            }
            throw new IllegalArgumentException(io.f24822p + optString);
        }

        private static ImpressionType c(JSONObject jSONObject) {
            ImpressionType[] values;
            String optString = jSONObject.optString(f24835n, "");
            if (!TextUtils.isEmpty(optString)) {
                for (ImpressionType impressionType : ImpressionType.values()) {
                    if (optString.equalsIgnoreCase(impressionType.toString())) {
                        return impressionType;
                    }
                }
                throw new IllegalArgumentException(io.f24822p + optString);
            }
            throw new IllegalArgumentException(io.f24822p + optString);
        }

        private static Owner d(JSONObject jSONObject) {
            String optString = jSONObject.optString(f24832k, "");
            Owner owner = Owner.NONE;
            try {
                return Owner.valueOf(optString.toUpperCase(Locale.getDefault()));
            } catch (IllegalArgumentException e10) {
                o9.d().a(e10);
                return owner;
            }
        }

        private static String e(JSONObject jSONObject) {
            String optString = jSONObject.optString("adViewId", "");
            if (!TextUtils.isEmpty(optString)) {
                return optString;
            }
            throw new IllegalArgumentException(io.f24823q + optString);
        }
    }

    private AdSession a(a aVar, wh whVar) {
        AdSession createAdSession = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(aVar.f24842f, aVar.f24841e, aVar.f24838b, aVar.f24839c, aVar.f24837a), AdSessionContext.createHtmlAdSessionContext(this.f24827a, whVar.getPresentingView(), null, aVar.f24840d));
        createAdSession.registerAdView(whVar.getPresentingView());
        return createAdSession;
    }

    public void b(JSONObject jSONObject) {
        a(jSONObject);
        String optString = jSONObject.optString("adViewId");
        AdSession adSession = this.f24828b.get(optString);
        if (adSession != null) {
            adSession.finish();
            this.f24828b.remove(optString);
            return;
        }
        throw new IllegalStateException(f24826t);
    }

    public void c(JSONObject jSONObject) {
        a(jSONObject);
        AdSession adSession = this.f24828b.get(jSONObject.optString("adViewId"));
        if (adSession != null) {
            AdEvents createAdEvents = AdEvents.createAdEvents(adSession);
            if (jSONObject.optBoolean("signalLoaded")) {
                createAdEvents.loaded();
            }
            createAdEvents.impressionOccurred();
            return;
        }
        throw new IllegalStateException(f24826t);
    }

    public void d(JSONObject jSONObject) {
        a(a.a(jSONObject));
    }

    public gr a() {
        gr grVar = new gr();
        grVar.b(f24813g, SDKUtils.encodeString(f24812f));
        grVar.b(f24814h, SDKUtils.encodeString(f24810d));
        grVar.b(f24815i, SDKUtils.encodeString(f24811e));
        grVar.b(f24816j, SDKUtils.encodeString(Arrays.toString(this.f24828b.keySet().toArray())));
        return grVar;
    }

    public void a(Context context) {
        if (this.f24829c) {
            return;
        }
        Omid.activate(context);
        this.f24829c = true;
    }

    public void a(a aVar) {
        if (!this.f24829c) {
            throw new IllegalStateException(f24821o);
        }
        if (TextUtils.isEmpty(aVar.f24843g)) {
            throw new IllegalStateException(f24823q);
        }
        String str = aVar.f24843g;
        if (this.f24828b.containsKey(str)) {
            throw new IllegalStateException(f24825s);
        }
        wh a10 = ch.a().a(str);
        if (a10 == null) {
            throw new IllegalStateException(f24824r);
        }
        AdSession a11 = a(aVar, a10);
        a11.start();
        this.f24828b.put(str, a11);
    }

    private void a(JSONObject jSONObject) {
        if (!this.f24829c) {
            throw new IllegalStateException(f24821o);
        }
        if (jSONObject == null) {
            throw new IllegalStateException(f24826t);
        }
    }
}
