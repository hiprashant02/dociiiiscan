package com.inmobi.media;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.box.androidsdk.content.models.BoxUser;
import com.inmobi.commons.core.configs.SignalsConfig;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Random;
/* renamed from: com.inmobi.media.t9  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1089t9 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f22982a;

    /* renamed from: b  reason: collision with root package name */
    public final InterfaceC0879f5 f22983b;

    /* renamed from: c  reason: collision with root package name */
    public final String f22984c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f22985d;

    /* renamed from: e  reason: collision with root package name */
    public final SignalsConfig.NovatiqConfig f22986e;

    public C1089t9(Context context, InterfaceC0879f5 interfaceC0879f5) {
        TelephonyManager telephonyManager;
        boolean O;
        String F;
        kotlin.jvm.internal.r.g(context, "context");
        this.f22982a = context;
        this.f22983b = interfaceC0879f5;
        this.f22984c = "";
        LinkedHashMap linkedHashMap = K2.f21604a;
        SignalsConfig.NovatiqConfig novatiqConfig = ((SignalsConfig) V4.a("signals", "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig", null)).getNovatiqConfig();
        this.f22986e = novatiqConfig;
        kotlin.jvm.internal.r.g(context, "context");
        if (novatiqConfig.isNovatiqEnabled()) {
            Object systemService = context.getSystemService(BoxUser.FIELD_PHONE);
            if (systemService instanceof TelephonyManager) {
                telephonyManager = (TelephonyManager) systemService;
            } else {
                telephonyManager = null;
            }
            String networkOperatorName = telephonyManager != null ? telephonyManager.getNetworkOperatorName() : null;
            String str = networkOperatorName != null ? networkOperatorName : "";
            List<String> carrierNames = novatiqConfig.getCarrierNames();
            if (!(carrierNames instanceof Collection) || !carrierNames.isEmpty()) {
                for (String str2 : carrierNames) {
                    O = kotlin.text.x.O(str, str2, true);
                    if (O) {
                        try {
                            Context context2 = this.f22982a;
                            kotlin.jvm.internal.r.g(context2, "context");
                            String obj = context2.getPackageManager().getApplicationLabel(context2.getApplicationInfo()).toString();
                            StringBuilder sb2 = new StringBuilder();
                            F = kotlin.text.u.F(obj, ' ', '_', false, 4, null);
                            sb2.append(F);
                            sb2.append("_app");
                            String sb3 = sb2.toString();
                            this.f22985d = true;
                            StringBuilder sb4 = new StringBuilder();
                            Random random = new Random();
                            for (int i10 = 0; i10 < 40; i10++) {
                                char charAt = "xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxxxxxx".charAt(i10);
                                if (charAt == 'x') {
                                    sb4.append(Character.forDigit(random.nextInt(16), 16));
                                } else {
                                    sb4.append(charAt);
                                }
                            }
                            String sb5 = sb4.toString();
                            kotlin.jvm.internal.r.f(sb5, "toString(...)");
                            this.f22984c = sb5;
                            new C1117v9(new C1103u9(sb5, sb3, this.f22986e), this.f22983b).a(new C1075s9(this));
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                }
            }
        }
        InterfaceC0879f5 interfaceC0879f52 = this.f22983b;
        if (interfaceC0879f52 != null) {
            ((C0894g5) interfaceC0879f52).a("NovatiqDataHandler", "Novatiq disabled.. skipping");
        }
    }
}
