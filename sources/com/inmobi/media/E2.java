package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
/* loaded from: classes4.dex */
public final class E2 extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f21424a;

    /* renamed from: b  reason: collision with root package name */
    public final LinkedHashMap f21425b;

    /* renamed from: c  reason: collision with root package name */
    public Map f21426c;

    /* renamed from: d  reason: collision with root package name */
    public ThreadPoolExecutor f21427d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E2(Looper looper) {
        super(looper);
        kotlin.jvm.internal.r.g(looper, "looper");
        this.f21424a = new ArrayList();
        this.f21425b = new LinkedHashMap();
        this.f21426c = new LinkedHashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:209:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x033c A[Catch: OutOfMemoryError -> 0x0341, TRY_LEAVE, TryCatch #1 {OutOfMemoryError -> 0x0341, blocks: (B:91:0x032b, B:93:0x032f, B:95:0x0335, B:98:0x033c, B:96:0x0338), top: B:190:0x032b }] */
    @Override // android.os.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleMessage(android.os.Message r26) {
        /*
            Method dump skipped, instructions count: 1526
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.E2.handleMessage(android.os.Message):void");
    }
}
