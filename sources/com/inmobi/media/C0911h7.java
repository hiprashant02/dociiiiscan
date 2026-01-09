package com.inmobi.media;

import com.box.androidsdk.content.models.BoxEvent;
import com.inmobi.media.C0816b2;
import com.inmobi.media.C0911h7;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
/* renamed from: com.inmobi.media.h7  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0911h7 {

    /* renamed from: a  reason: collision with root package name */
    public final ConcurrentHashMap f22533a = new ConcurrentHashMap();

    /* renamed from: b  reason: collision with root package name */
    public final ExecutorService f22534b = Executors.newSingleThreadExecutor(new ThreadFactoryC1029p5("MultiEventBus"));

    public static final void a(C0816b2 event, C0911h7 this$0) {
        kotlin.jvm.internal.r.g(event, "$event");
        kotlin.jvm.internal.r.g(this$0, "this$0");
        int i10 = event.f22260a;
        this$0.a(event);
    }

    public final void b(final C0816b2 event) {
        kotlin.jvm.internal.r.g(event, "event");
        try {
            this.f22534b.execute(new Runnable() { // from class: af.v5
                @Override // java.lang.Runnable
                public final void run() {
                    C0911h7.a(C0816b2.this, this);
                }
            });
        } catch (InternalError unused) {
            a(event);
        }
    }

    public final void a(int[] eventIds, jk.l subscriber) {
        kotlin.jvm.internal.r.g(eventIds, "eventIds");
        kotlin.jvm.internal.r.g(subscriber, "subscriber");
        this.f22533a.put(new C0896g7(eventIds), new WeakReference(subscriber));
    }

    public final void a(jk.l subscriber) {
        kotlin.jvm.internal.r.g(subscriber, "subscriber");
        Iterator it2 = this.f22533a.entrySet().iterator();
        while (it2.hasNext()) {
            if (kotlin.jvm.internal.r.b(((WeakReference) ((Map.Entry) it2.next()).getValue()).get(), subscriber)) {
                it2.remove();
            }
        }
    }

    public final void a(C0816b2 c0816b2) {
        jk.l lVar;
        Set<Map.Entry> entrySet = this.f22533a.entrySet();
        kotlin.jvm.internal.r.f(entrySet, "<get-entries>(...)");
        for (Map.Entry entry : entrySet) {
            if (((WeakReference) entry.getValue()).get() == null) {
                this.f22533a.remove(entry.getKey());
            }
        }
        Set<Map.Entry> entrySet2 = this.f22533a.entrySet();
        kotlin.jvm.internal.r.f(entrySet2, "<get-entries>(...)");
        for (Map.Entry entry2 : entrySet2) {
            kotlin.jvm.internal.r.d(entry2);
            jk.l lVar2 = (jk.l) entry2.getKey();
            WeakReference weakReference = (WeakReference) entry2.getValue();
            try {
                if (((Boolean) lVar2.invoke(c0816b2)).booleanValue() && (lVar = (jk.l) weakReference.get()) != null) {
                    lVar.invoke(c0816b2);
                }
            } catch (Exception e10) {
                C1127w5 c1127w5 = C1127w5.f23075a;
                C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
            }
        }
    }
}
