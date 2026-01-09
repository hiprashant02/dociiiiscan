package com.inmobi.media;

import com.box.androidsdk.content.models.BoxEvent;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
/* loaded from: classes4.dex */
public abstract class J6 {
    public static void a(Ca ca2) {
        CopyOnWriteArrayList copyOnWriteArrayList = K6.f21617a;
        Objects.toString(ca2);
        if (ca2 == null) {
            return;
        }
        try {
            Iterator it2 = K6.f21617a.iterator();
            while (it2.hasNext()) {
                WeakReference weakReference = (WeakReference) it2.next();
                if (weakReference.get() == null || kotlin.jvm.internal.r.b(weakReference.get(), ca2)) {
                    K6.f21617a.remove(weakReference);
                }
            }
        } catch (Exception e10) {
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
        }
    }
}
