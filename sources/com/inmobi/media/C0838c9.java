package com.inmobi.media;

import android.content.Context;
import android.view.View;
import com.box.androidsdk.content.models.BoxEvent;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.HashMap;
/* renamed from: com.inmobi.media.c9  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0838c9 extends R8 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ C0853d9 f22336e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0838c9(C0853d9 c0853d9) {
        super(c0853d9);
        this.f22336e = c0853d9;
    }

    @Override // com.inmobi.media.R8
    public final View a(Context context) {
        kotlin.jvm.internal.r.g(context, "context");
        try {
            Context applicationContext = context.getApplicationContext();
            kotlin.jvm.internal.r.f(applicationContext, "getApplicationContext(...)");
            return new Ya(applicationContext, (byte) 0, null, null, false, null, 0L, null, null, 252);
        } catch (Exception e10) {
            HashMap hashMap = C0853d9.f22403c;
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
            return null;
        }
    }

    @Override // com.inmobi.media.R8
    public final void a(View view, D7 asset, AdConfig adConfig) {
        kotlin.jvm.internal.r.g(view, "view");
        kotlin.jvm.internal.r.g(asset, "asset");
        kotlin.jvm.internal.r.g(adConfig, "adConfig");
        super.a(view, asset, adConfig);
        if (view instanceof Ya) {
            Ya ya2 = (Ya) view;
            this.f22336e.getClass();
            try {
                C0883f9 c0883f9 = asset instanceof C0883f9 ? (C0883f9) asset : null;
                ya2.a(Ya.O0, adConfig);
                InterfaceC0879f5 interfaceC0879f5 = ya2.f22137i;
                if (interfaceC0879f5 != null) {
                    String TAG = Ya.P0;
                    kotlin.jvm.internal.r.f(TAG, "TAG");
                    ((C0894g5) interfaceC0879f5).a(TAG, "disableUrlsToOpenInExternalApp " + ya2);
                }
                ya2.f22157s = true;
                Object obj = asset.f21389e;
                String str = obj instanceof String ? (String) obj : null;
                String str2 = c0883f9 != null ? c0883f9.f22456y : null;
                if (str2 != null) {
                    int hashCode = str2.hashCode();
                    if (hashCode == -1081286672) {
                        if (!str2.equals("REF_IFRAME")) {
                        }
                        ya2.d(str);
                        return;
                    } else if (hashCode == 84303) {
                        if (!str2.equals("URL")) {
                        }
                        ya2.d(str);
                        return;
                    } else if (hashCode == 2228139) {
                        if (!str2.equals("HTML")) {
                        }
                        ya2.c(str);
                        return;
                    } else if (hashCode == 83774455) {
                        if (!str2.equals("REF_HTML")) {
                        }
                        ya2.c(str);
                        return;
                    }
                }
                ya2.d(str);
            } catch (Exception e10) {
                kotlin.jvm.internal.r.f("d9", "TAG");
                C1127w5 c1127w5 = C1127w5.f23075a;
                C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
            }
        }
    }

    @Override // com.inmobi.media.R8
    public final void a(View view) {
        kotlin.jvm.internal.r.g(view, "view");
        if (!(view instanceof Ya) || ((Ya) view).T) {
            return;
        }
        super.a(view);
    }
}
