package com.vungle.ads.internal.omsdk;

import android.util.Base64;
import android.view.View;
import cl.k;
import com.iab.omid.library.vungle.Omid;
import com.iab.omid.library.vungle.adsession.AdEvents;
import com.iab.omid.library.vungle.adsession.AdSession;
import com.iab.omid.library.vungle.adsession.AdSessionConfiguration;
import com.iab.omid.library.vungle.adsession.AdSessionContext;
import com.iab.omid.library.vungle.adsession.CreativeType;
import com.iab.omid.library.vungle.adsession.ImpressionType;
import com.iab.omid.library.vungle.adsession.Owner;
import com.iab.omid.library.vungle.adsession.Partner;
import com.iab.omid.library.vungle.adsession.VerificationScriptResource;
import com.vungle.ads.internal.model.h;
import java.net.URL;
import java.util.List;
import jk.l;
import kotlin.jvm.internal.g0;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
import kotlinx.serialization.json.o;
import xj.e0;
import yj.q;
/* compiled from: NativeOMTracker.kt */
/* loaded from: classes5.dex */
public final class a {
    private AdEvents adEvents;
    private AdSession adSession;
    private final kotlinx.serialization.json.a json;

    /* compiled from: NativeOMTracker.kt */
    /* renamed from: com.vungle.ads.internal.omsdk.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    static final class C0486a extends s implements l<kotlinx.serialization.json.d, e0> {
        public static final C0486a INSTANCE = new C0486a();

        C0486a() {
            super(1);
        }

        @Override // jk.l
        public /* bridge */ /* synthetic */ e0 invoke(kotlinx.serialization.json.d dVar) {
            invoke2(dVar);
            return e0.f54843a;
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final void invoke2(kotlinx.serialization.json.d Json) {
            r.g(Json, "$this$Json");
            Json.f(true);
            Json.d(true);
            Json.e(false);
        }
    }

    public a(String omSdkData, String omSdkJS) {
        h hVar;
        String str;
        String str2;
        String str3;
        List d10;
        r.g(omSdkData, "omSdkData");
        r.g(omSdkJS, "omSdkJS");
        kotlinx.serialization.json.a b10 = o.b(null, C0486a.INSTANCE, 1, null);
        this.json = b10;
        try {
            AdSessionConfiguration createAdSessionConfiguration = AdSessionConfiguration.createAdSessionConfiguration(CreativeType.NATIVE_DISPLAY, ImpressionType.BEGIN_TO_RENDER, Owner.NATIVE, Owner.NONE, false);
            Partner createPartner = Partner.createPartner("Vungle", "7.5.0");
            byte[] decode = Base64.decode(omSdkData, 0);
            if (decode != null) {
                String str4 = new String(decode, kotlin.text.e.f48076b);
                cl.c<Object> b11 = k.b(b10.a(), g0.j(h.class));
                r.e(b11, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                hVar = (h) b10.b(b11, str4);
            } else {
                hVar = null;
            }
            if (hVar != null) {
                str = hVar.getVendorKey();
            } else {
                str = null;
            }
            if (hVar != null) {
                str2 = hVar.getVendorURL();
            } else {
                str2 = null;
            }
            URL url = new URL(str2);
            if (hVar != null) {
                str3 = hVar.getParams();
            } else {
                str3 = null;
            }
            VerificationScriptResource verificationScriptResource = VerificationScriptResource.createVerificationScriptResourceWithParameters(str, url, str3);
            r.f(verificationScriptResource, "verificationScriptResource");
            d10 = q.d(verificationScriptResource);
            this.adSession = AdSession.createAdSession(createAdSessionConfiguration, AdSessionContext.createNativeAdSessionContext(createPartner, omSdkJS, d10, null, null));
        } catch (Exception e10) {
            com.vungle.ads.internal.util.o.Companion.e("NativeOMTracker", "error occured when create omsdk adSession:", e10);
        }
    }

    public final void impressionOccurred() {
        AdEvents adEvents = this.adEvents;
        if (adEvents != null) {
            adEvents.impressionOccurred();
        }
    }

    public final void start(View view) {
        AdSession adSession;
        r.g(view, "view");
        if (Omid.isActive() && (adSession = this.adSession) != null) {
            adSession.registerAdView(view);
            adSession.start();
            AdEvents createAdEvents = AdEvents.createAdEvents(adSession);
            this.adEvents = createAdEvents;
            if (createAdEvents != null) {
                createAdEvents.loaded();
            }
        }
    }

    public final void stop() {
        AdSession adSession = this.adSession;
        if (adSession != null) {
            adSession.finish();
        }
        this.adSession = null;
    }
}
