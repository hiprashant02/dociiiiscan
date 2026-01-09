package com.pgl.ssdk;

import android.os.HandlerThread;
import com.pgl.ssdk.a1;
import java.lang.ref.WeakReference;
/* loaded from: classes3.dex */
public class x0 extends a1 implements y0 {

    /* renamed from: b  reason: collision with root package name */
    private final HandlerThread f40597b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public x0(HandlerThread handlerThread, a1.a aVar) {
        super(handlerThread.getLooper(), aVar);
        this.f40597b = handlerThread;
    }

    public void a(a1.a aVar) {
        this.f40453a = new WeakReference<>(aVar);
    }

    public void a(String str) {
        HandlerThread handlerThread = this.f40597b;
        if (handlerThread != null) {
            handlerThread.setName(str);
        }
    }
}
