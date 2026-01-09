package androidx.camera.extensions.internal.sessionprocessor;

import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.util.LongSparseArray;
import androidx.core.util.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* compiled from: CaptureResultImageMatcher.java */
/* loaded from: classes.dex */
class a {

    /* renamed from: a  reason: collision with root package name */
    private final Object f3428a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final LongSparseArray<List<TotalCaptureResult>> f3429b = new LongSparseArray<>();

    /* renamed from: c  reason: collision with root package name */
    Map<TotalCaptureResult, Integer> f3430c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private final LongSparseArray<List<b>> f3431d = new LongSparseArray<>();

    /* renamed from: e  reason: collision with root package name */
    InterfaceC0034a f3432e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CaptureResultImageMatcher.java */
    /* renamed from: androidx.camera.extensions.internal.sessionprocessor.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0034a {
        void a(b bVar, TotalCaptureResult totalCaptureResult, int i10);
    }

    private <T> void a(LongSparseArray<List<T>> longSparseArray, long j10, T t10) {
        List<T> list = longSparseArray.get(j10);
        if (list == null) {
            list = new ArrayList<>();
            longSparseArray.put(j10, list);
        }
        list.add(t10);
    }

    private long f(TotalCaptureResult totalCaptureResult) {
        Long l10 = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
        if (l10 != null) {
            return l10.longValue();
        }
        return -1L;
    }

    private void h() {
        TotalCaptureResult totalCaptureResult;
        b bVar;
        boolean z10;
        synchronized (this.f3428a) {
            int size = this.f3429b.size() - 1;
            while (true) {
                if (size >= 0) {
                    List<TotalCaptureResult> valueAt = this.f3429b.valueAt(size);
                    if (!valueAt.isEmpty()) {
                        totalCaptureResult = valueAt.get(0);
                        long f10 = f(totalCaptureResult);
                        if (f10 == this.f3429b.keyAt(size)) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        i.i(z10);
                        List<b> list = this.f3431d.get(f10);
                        if (list != null && !list.isEmpty()) {
                            bVar = list.get(0);
                            j(this.f3431d, f10, bVar);
                            valueAt.remove(totalCaptureResult);
                            if (valueAt.isEmpty()) {
                                this.f3429b.removeAt(size);
                            }
                        }
                    }
                    size--;
                } else {
                    totalCaptureResult = null;
                    bVar = null;
                    break;
                }
            }
            k();
        }
        if (bVar != null && totalCaptureResult != null) {
            i(bVar, totalCaptureResult);
        }
    }

    private void i(b bVar, TotalCaptureResult totalCaptureResult) {
        InterfaceC0034a interfaceC0034a;
        Integer num;
        synchronized (this.f3428a) {
            interfaceC0034a = this.f3432e;
            if (interfaceC0034a != null) {
                num = this.f3430c.get(totalCaptureResult);
            } else {
                bVar.b();
                interfaceC0034a = null;
                num = null;
            }
        }
        if (interfaceC0034a != null) {
            interfaceC0034a.a(bVar, totalCaptureResult, num.intValue());
        }
    }

    private <T> void j(LongSparseArray<List<T>> longSparseArray, long j10, T t10) {
        List<T> list = longSparseArray.get(j10);
        if (list != null) {
            list.remove(t10);
            if (list.isEmpty()) {
                longSparseArray.remove(j10);
            }
        }
    }

    private void k() {
        synchronized (this.f3428a) {
            if (this.f3431d.size() != 0 && this.f3429b.size() != 0) {
                boolean z10 = false;
                Long valueOf = Long.valueOf(this.f3431d.keyAt(0));
                Long valueOf2 = Long.valueOf(this.f3429b.keyAt(0));
                if (!valueOf2.equals(valueOf)) {
                    z10 = true;
                }
                i.a(z10);
                if (valueOf2.longValue() > valueOf.longValue()) {
                    for (int size = this.f3431d.size() - 1; size >= 0; size--) {
                        if (this.f3431d.keyAt(size) < valueOf2.longValue()) {
                            for (b bVar : this.f3431d.valueAt(size)) {
                                bVar.b();
                            }
                            this.f3431d.removeAt(size);
                        }
                    }
                } else {
                    for (int size2 = this.f3429b.size() - 1; size2 >= 0; size2--) {
                        if (this.f3429b.keyAt(size2) < valueOf.longValue()) {
                            this.f3429b.removeAt(size2);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(TotalCaptureResult totalCaptureResult) {
        c(totalCaptureResult, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(TotalCaptureResult totalCaptureResult, int i10) {
        synchronized (this.f3428a) {
            long f10 = f(totalCaptureResult);
            if (f10 == -1) {
                return;
            }
            a(this.f3429b, f10, totalCaptureResult);
            this.f3430c.put(totalCaptureResult, Integer.valueOf(i10));
            h();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d() {
        synchronized (this.f3428a) {
            this.f3429b.clear();
            for (int i10 = 0; i10 < this.f3431d.size(); i10++) {
                for (b bVar : this.f3431d.get(this.f3431d.keyAt(i10))) {
                    bVar.b();
                }
            }
            this.f3431d.clear();
            this.f3430c.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e() {
        synchronized (this.f3428a) {
            this.f3432e = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(b bVar) {
        synchronized (this.f3428a) {
            a(this.f3431d, bVar.get().getTimestamp(), bVar);
        }
        h();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l(InterfaceC0034a interfaceC0034a) {
        synchronized (this.f3428a) {
            this.f3432e = interfaceC0034a;
        }
    }
}
