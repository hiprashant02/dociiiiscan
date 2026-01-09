package com.inmobi.media;

import android.content.Context;
import java.io.File;
import java.util.Calendar;
import java.util.concurrent.ScheduledExecutorService;
/* loaded from: classes4.dex */
public final class Ba extends kotlin.jvm.internal.s implements jk.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Ca f21333a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f21334b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ba(Ca ca2, boolean z10) {
        super(0);
        this.f21333a = ca2;
        this.f21334b = z10;
    }

    @Override // jk.a
    public final Object invoke() {
        Ca ca2 = this.f21333a;
        if (!ca2.f21366g.isEmpty() && !ca2.f21367h.isEmpty()) {
            String c10 = ca2.c();
            kotlin.jvm.internal.r.g(c10, "<this>");
            if (!kotlin.jvm.internal.r.b(c10, "{}")) {
                long timeInMillis = Calendar.getInstance().getTimeInMillis();
                if (this.f21333a.f21369j.length() == 0) {
                    Ca ca3 = this.f21333a;
                    ScheduledExecutorService scheduledExecutorService = M6.f21708a;
                    Context context = ca3.f21360a;
                    kotlin.jvm.internal.r.g(context, "context");
                    File file = new File(context.getFilesDir() + "/logging");
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    ca3.f21369j = context.getFilesDir() + "/logging/" + timeInMillis + ".txt";
                }
                Ca ca4 = this.f21333a;
                if (N6.a("RemoteLogger", ca4.c(), ca4.f21369j)) {
                    Ca ca5 = this.f21333a;
                    boolean z10 = this.f21334b;
                    String str = ca5.f21369j;
                    C1170z6 data = new C1170z6(str, timeInMillis, 0, 0L, z10, ca5.f21370k.get(), 12);
                    A6 d10 = Db.d();
                    d10.getClass();
                    kotlin.jvm.internal.r.g(data, "data");
                    if (!R1.a(d10, "filename=\"" + str + '\"', null, null, null, null, null, 62).isEmpty()) {
                        d10.b(data);
                    } else {
                        int i10 = this.f21333a.f21362c;
                        d10.a((Object) data);
                        if (d10.f21304b != null) {
                            C0924i5.a();
                        }
                        ScheduledExecutorService scheduledExecutorService2 = M6.f21708a;
                        Ca ca6 = this.f21333a;
                        L6.a(d10, timeInMillis - ca6.f21361b, ca6.f21362c);
                    }
                }
            }
        }
        return xj.e0.f54843a;
    }
}
