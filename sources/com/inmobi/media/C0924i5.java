package com.inmobi.media;

import com.box.androidsdk.content.models.BoxEvent;
import java.lang.ref.WeakReference;
import java.util.Iterator;
/* renamed from: com.inmobi.media.i5  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0924i5 {
    public static void a() {
        try {
            Iterator it2 = AbstractC0939j5.f22608a.iterator();
            while (it2.hasNext()) {
                G6 g62 = (G6) ((WeakReference) it2.next()).get();
                if (g62 != null) {
                    g62.a();
                }
            }
        } catch (Exception e10) {
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
        }
    }
}
