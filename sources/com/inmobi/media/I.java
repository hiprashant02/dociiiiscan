package com.inmobi.media;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
/* loaded from: classes4.dex */
public final class I {

    /* renamed from: a  reason: collision with root package name */
    public final Ya f21548a;

    /* renamed from: b  reason: collision with root package name */
    public final long f21549b;

    /* renamed from: c  reason: collision with root package name */
    public final Qa f21550c;

    /* renamed from: d  reason: collision with root package name */
    public final InterfaceC0879f5 f21551d;

    /* renamed from: e  reason: collision with root package name */
    public final Context f21552e;

    /* renamed from: f  reason: collision with root package name */
    public B f21553f;

    /* renamed from: g  reason: collision with root package name */
    public C0998n4 f21554g;

    /* renamed from: h  reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f21555h;

    /* renamed from: i  reason: collision with root package name */
    public final AtomicBoolean f21556i;

    /* renamed from: j  reason: collision with root package name */
    public ScheduledFuture f21557j;

    /* renamed from: k  reason: collision with root package name */
    public Pd f21558k;

    /* renamed from: l  reason: collision with root package name */
    public final H f21559l;

    public I(Ya adView, long j10, Qa listener, InterfaceC0879f5 interfaceC0879f5) {
        kotlin.jvm.internal.r.g(adView, "adView");
        kotlin.jvm.internal.r.g(listener, "listener");
        this.f21548a = adView;
        this.f21549b = j10;
        this.f21550c = listener;
        this.f21551d = interfaceC0879f5;
        this.f21552e = adView.getContext();
        this.f21555h = (ScheduledThreadPoolExecutor) AbstractC0983m4.f22707c.getValue();
        this.f21556i = new AtomicBoolean(false);
        this.f21559l = new H(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02e2 A[Catch: all -> 0x0364, TryCatch #0 {, blocks: (B:99:0x01b1, B:102:0x01b9, B:104:0x01c1, B:107:0x01c9, B:109:0x01db, B:112:0x01e3, B:113:0x021d, B:115:0x0223, B:116:0x023e, B:123:0x0264, B:128:0x027e, B:130:0x0285, B:138:0x0359, B:133:0x02e2, B:134:0x02f1, B:136:0x02f7, B:137:0x034b, B:119:0x0248, B:120:0x024d, B:122:0x0253), top: B:146:0x01af }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(com.inmobi.media.I r15) {
        /*
            Method dump skipped, instructions count: 871
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.I.a(com.inmobi.media.I):void");
    }

    public final void a(C0998n4 metrics) {
        int t10;
        if (kotlin.jvm.internal.r.b(metrics, this.f21554g)) {
            return;
        }
        Qa qa2 = this.f21550c;
        qa2.getClass();
        kotlin.jvm.internal.r.g(metrics, "metrics");
        Ya ya2 = qa2.f21916a;
        StringBuilder sb2 = new StringBuilder("window.mraidview.broadcastEvent('exposureChange', ");
        sb2.append(metrics.f22762a);
        sb2.append(", ");
        C1013o4 c1013o4 = metrics.f22763b;
        Object obj = "null";
        sb2.append(c1013o4 != null ? AbstractC1028p4.a(c1013o4) : "null");
        sb2.append(", ");
        ArrayList<C1013o4> arrayList = metrics.f22764c;
        if (arrayList != null) {
            t10 = yj.s.t(arrayList, 10);
            ArrayList arrayList2 = new ArrayList(t10);
            for (C1013o4 c1013o42 : arrayList) {
                arrayList2.add(AbstractC1028p4.a(c1013o42));
            }
            obj = new JSONArray((Collection) arrayList2);
        }
        sb2.append(obj);
        sb2.append(");");
        ya2.b(sb2.toString());
        this.f21554g = metrics;
    }

    public static final void a(Rect rect, ArrayList arrayList, RectF rectF) {
        if (rectF.intersect(new RectF(rect))) {
            arrayList.add(new Rect(AbstractC1152y2.b(rectF.left), AbstractC1152y2.b(rectF.top), AbstractC1152y2.b(rectF.right), AbstractC1152y2.b(rectF.bottom)));
        }
    }
}
