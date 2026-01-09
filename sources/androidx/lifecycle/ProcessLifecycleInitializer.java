package androidx.lifecycle;

import android.content.Context;
import androidx.lifecycle.y;
import java.util.List;
/* compiled from: ProcessLifecycleInitializer.kt */
/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements x1.a<l> {
    @Override // x1.a
    public List<Class<? extends x1.a<?>>> a() {
        List<Class<? extends x1.a<?>>> j10;
        j10 = yj.r.j();
        return j10;
    }

    @Override // x1.a
    /* renamed from: c */
    public l b(Context context) {
        kotlin.jvm.internal.r.g(context, "context");
        androidx.startup.a e10 = androidx.startup.a.e(context);
        kotlin.jvm.internal.r.f(e10, "getInstance(context)");
        if (e10.g(ProcessLifecycleInitializer.class)) {
            h.a(context);
            y.b bVar = y.f5780i;
            bVar.b(context);
            return bVar.a();
        }
        throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml".toString());
    }
}
