package com.inmobi.media;

import android.content.Context;
import android.content.Intent;
import android.util.SparseArray;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
/* renamed from: com.inmobi.media.m7  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0986m7 extends E1 {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C1087t7 f22712d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ C1087t7 f22713e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0986m7(C1087t7 c1087t7, C1087t7 c1087t72) {
        super(c1087t7);
        this.f22712d = c1087t7;
        this.f22713e = c1087t72;
    }

    @Override // com.inmobi.media.E1
    public final void a() {
        JSONObject e10;
        boolean z10;
        C1087t7 c1087t7;
        C1087t7 c1087t72 = this.f22712d;
        if (c1087t72.C == null) {
            InterfaceC0879f5 interfaceC0879f5 = c1087t72.f22950j;
            if (interfaceC0879f5 != null) {
                String TAG = c1087t72.f22953m;
                kotlin.jvm.internal.r.f(TAG, "TAG");
                ((C0894g5) interfaceC0879f5).c(TAG, "prepareFullscreenContainer");
            }
            P7 p72 = c1087t72.f22942b;
            JSONArray jSONArray = p72.f21832f;
            if (jSONArray != null && !AbstractC1152y2.a(jSONArray) && (e10 = p72.e()) != null) {
                byte b10 = c1087t72.f22941a;
                if (b10 == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                P7 dataModel = new P7(b10, e10, p72, z10, c1087t72.f22959s, c1087t72.f22950j);
                dataModel.f21843q = p72.f21843q;
                Context context = (Context) c1087t72.f22964x.get();
                if (dataModel.f() && context != null) {
                    String adImpressionId = c1087t72.getImpressionId();
                    Set set = c1087t72.f22944d;
                    AdConfig adConfig = c1087t72.f22959s;
                    long j10 = c1087t72.f22945e;
                    boolean z11 = c1087t72.f22946f;
                    String creativeId = c1087t72.getCreativeId();
                    C1100u6 c1100u6 = c1087t72.f22949i;
                    InterfaceC0879f5 interfaceC0879f52 = c1087t72.f22950j;
                    kotlin.jvm.internal.r.g(context, "context");
                    kotlin.jvm.internal.r.g(dataModel, "dataModel");
                    kotlin.jvm.internal.r.g(adImpressionId, "adImpressionId");
                    kotlin.jvm.internal.r.g(adConfig, "adConfig");
                    kotlin.jvm.internal.r.g(creativeId, "creativeId");
                    if (dataModel.c().contains("VIDEO")) {
                        c1087t7 = new A8(context, (byte) 0, dataModel, adImpressionId, set, adConfig, j10, z11, creativeId, null, c1100u6, interfaceC0879f52);
                    } else {
                        c1087t7 = new C1087t7(context, (byte) 0, dataModel, adImpressionId, set, adConfig, j10, z11, creativeId, null, c1100u6, interfaceC0879f52);
                    }
                    c1087t72.C = c1087t7;
                    c1087t7.f22962v = c1087t72;
                    O0 o02 = c1087t72.f22963w;
                    if (o02 != null) {
                        c1087t7.f22963w = o02;
                    }
                }
            }
        }
        C1087t7 container = this.f22712d.C;
        if (container != null) {
            SparseArray sparseArray = InMobiAdActivity.f21270k;
            kotlin.jvm.internal.r.g(container, "container");
            int hashCode = container.hashCode();
            InMobiAdActivity.f21270k.put(hashCode, container);
            Intent intent = new Intent((Context) this.f22712d.f22964x.get(), InMobiAdActivity.class);
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_INDEX", hashCode);
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_TYPE", 102);
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_IS_FULL_SCREEN", true);
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_TYPE", 201);
            Context context2 = (Context) this.f22712d.f22964x.get();
            C1087t7 c1087t73 = this.f22712d;
            if (c1087t73.D) {
                c1087t73.G = intent;
            } else if (context2 != null) {
                Kb.f21625a.a(context2, intent);
            }
        }
    }

    @Override // com.inmobi.media.E1
    public final void c() {
        super.c();
        O0 o02 = this.f22713e.f22963w;
        if (o02 != null) {
            o02.c();
        }
    }
}
