package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
/* loaded from: classes4.dex */
public final class N4 implements S3 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ P4 f21753a;

    public N4(P4 p42) {
        this.f21753a = p42;
    }

    public final void a(String expandInput, R3 inputType, float f10, boolean z10, long j10, C1086t6 c1086t6) {
        String impressionId;
        String creativeId;
        String creativeId2;
        String impressionId2;
        Q3 q32;
        kotlin.jvm.internal.r.g(expandInput, "expandInput");
        kotlin.jvm.internal.r.g(inputType, "inputType");
        P4 p42 = this.f21753a;
        Activity activity = (Activity) p42.f21814a.get();
        if (activity != null) {
            if (p42.f21818e == null) {
                Q3 q33 = new Q3(activity);
                InterfaceC0879f5 interfaceC0879f5 = p42.f21821h;
                if (interfaceC0879f5 != null) {
                    q33.setLogger(interfaceC0879f5);
                }
                q33.setId(65518);
                q33.setEmbeddedBrowserUpdateListener(p42.f21822i);
                p42.f21818e = q33;
            }
            InterfaceC1135x interfaceC1135x = p42.f21815b;
            if ((interfaceC1135x instanceof Ya) && (q32 = p42.f21818e) != null) {
                q32.setUserLeftApplicationListener(((Ya) interfaceC1135x).getListener());
            }
            Q3 q34 = p42.f21818e;
            if (q34 != null) {
                InterfaceC1135x interfaceC1135x2 = p42.f21815b;
                String placementType = (interfaceC1135x2 == null || (r7 = interfaceC1135x2.getAdType()) == null) ? "banner" : "banner";
                InterfaceC1135x interfaceC1135x3 = p42.f21815b;
                if (interfaceC1135x3 == null || (impressionId2 = interfaceC1135x3.getImpressionId()) == null) {
                    impressionId = "";
                } else {
                    impressionId = impressionId2;
                }
                InterfaceC1135x interfaceC1135x4 = p42.f21815b;
                if (interfaceC1135x4 == null || (creativeId2 = interfaceC1135x4.getCreativeId()) == null) {
                    creativeId = "";
                } else {
                    creativeId = creativeId2;
                }
                kotlin.jvm.internal.r.g(expandInput, "expandInput");
                kotlin.jvm.internal.r.g(inputType, "inputType");
                kotlin.jvm.internal.r.g(placementType, "placementType");
                kotlin.jvm.internal.r.g(impressionId, "impressionId");
                kotlin.jvm.internal.r.g(creativeId, "creativeId");
                if (q34.f21899c == null) {
                    Context context = q34.getContext();
                    kotlin.jvm.internal.r.f(context, "getContext(...)");
                    Y3 y32 = new Y3(context, j10, placementType, impressionId, creativeId, q34.f21902f);
                    q34.f21899c = y32;
                    y32.setId(65517);
                }
                Y3 y33 = q34.f21899c;
                if (y33 != null) {
                    y33.setLandingPageTelemetryControlInfo(c1086t6);
                }
                if (q34.f21898b != expandInput.hashCode()) {
                    if (inputType == R3.f21922a) {
                        Y3 y34 = q34.f21899c;
                        if (y34 != null) {
                            y34.loadUrl(expandInput);
                        }
                    } else {
                        Y3 y35 = q34.f21899c;
                        if (y35 != null) {
                            y35.loadData(expandInput, "text/html", "UTF-8");
                        }
                    }
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                    layoutParams.addRule(10);
                    layoutParams.addRule(2, 65533);
                    Y3 y36 = q34.f21899c;
                    if (y36 != null) {
                        y36.setLayoutParams(layoutParams);
                    }
                    if (q34.findViewById(65517) == null) {
                        q34.addView(q34.f21899c, layoutParams);
                    }
                }
                q34.f21898b = expandInput.hashCode();
                if (z10) {
                    if (q34.findViewById(65533) == null) {
                        float f11 = N3.d().f21783c;
                        LinearLayout linearLayout = new LinearLayout(q34.getContext());
                        linearLayout.setOrientation(0);
                        linearLayout.setId(65533);
                        linearLayout.setWeightSum(100.0f);
                        linearLayout.setBackgroundResource(17301658);
                        linearLayout.setBackgroundColor(-7829368);
                        q34.setBackgroundColor(-7829368);
                        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, (int) (48 * f11));
                        layoutParams2.addRule(12);
                        q34.addView(linearLayout, layoutParams2);
                        if (AbstractC1152y2.a(q34.f21897a)) {
                            Pd pd2 = q34.f21903g;
                            if (pd2 != null) {
                                pd2.a();
                            }
                            q34.f21903g = new Pd(q34.f21897a, new P3(layoutParams2), q34.f21902f);
                        }
                        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -1);
                        layoutParams3.weight = 25.0f;
                        q34.b(linearLayout, layoutParams3);
                        q34.d(linearLayout, layoutParams3);
                        q34.a(linearLayout, layoutParams3);
                        q34.c(linearLayout, layoutParams3);
                    }
                } else {
                    View findViewById = q34.findViewById(65533);
                    if (findViewById != null) {
                        q34.removeView(findViewById);
                    }
                }
            }
            float f12 = 1 - f10;
            p42.f21820g = f12;
            P p10 = p42.f21816c;
            if (p10 != null) {
                p10.f21799c = f12;
                p10.e();
            }
            p42.c();
        }
    }
}
