package androidx.databinding;

import android.util.Log;
import android.view.View;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
/* loaded from: classes.dex */
public class MergedDataBinderMapper extends d {

    /* renamed from: a  reason: collision with root package name */
    private Set<Class<? extends d>> f5070a = new HashSet();

    /* renamed from: b  reason: collision with root package name */
    private List<d> f5071b = new CopyOnWriteArrayList();

    /* renamed from: c  reason: collision with root package name */
    private List<String> f5072c = new CopyOnWriteArrayList();

    private boolean e() {
        boolean z10 = false;
        for (String str : this.f5072c) {
            try {
                Class<?> cls = Class.forName(str);
                if (d.class.isAssignableFrom(cls)) {
                    d((d) cls.newInstance());
                    this.f5072c.remove(str);
                    z10 = true;
                }
            } catch (ClassNotFoundException unused) {
            } catch (IllegalAccessException e10) {
                Log.e("MergedDataBinderMapper", "unable to add feature mapper for " + str, e10);
            } catch (InstantiationException e11) {
                Log.e("MergedDataBinderMapper", "unable to add feature mapper for " + str, e11);
            }
        }
        return z10;
    }

    @Override // androidx.databinding.d
    public ViewDataBinding b(e eVar, View view, int i10) {
        for (d dVar : this.f5071b) {
            ViewDataBinding b10 = dVar.b(eVar, view, i10);
            if (b10 != null) {
                return b10;
            }
        }
        if (e()) {
            return b(eVar, view, i10);
        }
        return null;
    }

    @Override // androidx.databinding.d
    public int c(String str) {
        for (d dVar : this.f5071b) {
            int c10 = dVar.c(str);
            if (c10 != 0) {
                return c10;
            }
        }
        if (e()) {
            return c(str);
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void d(d dVar) {
        if (this.f5070a.add(dVar.getClass())) {
            this.f5071b.add(dVar);
            for (d dVar2 : dVar.a()) {
                d(dVar2);
            }
        }
    }
}
