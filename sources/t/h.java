package t;

import androidx.camera.camera2.internal.compat.quirk.CaptureSessionOnClosedNotCalledQuirk;
import androidx.camera.camera2.internal.q4;
import androidx.camera.core.impl.v1;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
/* compiled from: ForceCloseCaptureSession.java */
/* loaded from: classes.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    private final CaptureSessionOnClosedNotCalledQuirk f52747a;

    /* compiled from: ForceCloseCaptureSession.java */
    @FunctionalInterface
    /* loaded from: classes.dex */
    public interface a {
        void a(q4 q4Var);
    }

    public h(v1 v1Var) {
        this.f52747a = (CaptureSessionOnClosedNotCalledQuirk) v1Var.b(CaptureSessionOnClosedNotCalledQuirk.class);
    }

    private void a(Set<q4> set) {
        for (q4 q4Var : set) {
            q4Var.d().q(q4Var);
        }
    }

    private void b(Set<q4> set) {
        for (q4 q4Var : set) {
            q4Var.d().r(q4Var);
        }
    }

    public void c(q4 q4Var, List<q4> list, List<q4> list2, a aVar) {
        q4 next;
        q4 next2;
        if (d()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<q4> it2 = list.iterator();
            while (it2.hasNext() && (next2 = it2.next()) != q4Var) {
                linkedHashSet.add(next2);
            }
            b(linkedHashSet);
        }
        aVar.a(q4Var);
        if (d()) {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            Iterator<q4> it3 = list2.iterator();
            while (it3.hasNext() && (next = it3.next()) != q4Var) {
                linkedHashSet2.add(next);
            }
            a(linkedHashSet2);
        }
    }

    public boolean d() {
        if (this.f52747a != null) {
            return true;
        }
        return false;
    }
}
