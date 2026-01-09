package com.inmobi.media;

import android.content.Context;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.inmobi.media.AbstractC0860e1;
/* renamed from: com.inmobi.media.e1  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0860e1 {

    /* renamed from: a  reason: collision with root package name */
    public static AppSetIdInfo f22425a;

    static {
        b();
    }

    public static final void a(jk.l tmp0, Object obj) {
        kotlin.jvm.internal.r.g(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static void b() {
        Context d10 = Kb.d();
        if (d10 == null || !a()) {
            return;
        }
        AppSetIdClient client = AppSet.getClient(d10);
        kotlin.jvm.internal.r.f(client, "getClient(...)");
        Task<AppSetIdInfo> appSetIdInfo = client.getAppSetIdInfo();
        kotlin.jvm.internal.r.f(appSetIdInfo, "getAppSetIdInfo(...)");
        final C0845d1 c0845d1 = C0845d1.f22361a;
        appSetIdInfo.addOnSuccessListener(new OnSuccessListener() { // from class: af.m5
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                AbstractC0860e1.a(jk.l.this, obj);
            }
        });
    }

    public static boolean a() {
        try {
            kotlin.jvm.internal.g0.b(AppSetIdInfo.class).e();
            kotlin.jvm.internal.g0.b(Task.class).e();
            return true;
        } catch (NoClassDefFoundError unused) {
            return false;
        }
    }
}
