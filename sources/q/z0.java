package q;

import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Size;
import androidx.camera.core.n1;
import java.util.HashMap;
import java.util.Map;
/* compiled from: StreamConfigurationMapCompat.java */
/* loaded from: classes.dex */
public class z0 {

    /* renamed from: a  reason: collision with root package name */
    private final a f50712a;

    /* renamed from: b  reason: collision with root package name */
    private final t.n f50713b;

    /* renamed from: c  reason: collision with root package name */
    private final Map<Integer, Size[]> f50714c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private final Map<Integer, Size[]> f50715d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    private final Map<Class<?>, Size[]> f50716e = new HashMap();

    /* compiled from: StreamConfigurationMapCompat.java */
    /* loaded from: classes.dex */
    interface a {
        StreamConfigurationMap a();

        Size[] b(int i10);

        int[] c();

        Size[] d(int i10);
    }

    private z0(StreamConfigurationMap streamConfigurationMap, t.n nVar) {
        this.f50712a = new a1(streamConfigurationMap);
        this.f50713b = nVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static z0 e(StreamConfigurationMap streamConfigurationMap, t.n nVar) {
        return new z0(streamConfigurationMap, nVar);
    }

    public Size[] a(int i10) {
        if (this.f50715d.containsKey(Integer.valueOf(i10))) {
            if (this.f50715d.get(Integer.valueOf(i10)) == null) {
                return null;
            }
            return (Size[]) this.f50715d.get(Integer.valueOf(i10)).clone();
        }
        Size[] d10 = this.f50712a.d(i10);
        if (d10 != null && d10.length > 0) {
            d10 = this.f50713b.b(d10, i10);
        }
        this.f50715d.put(Integer.valueOf(i10), d10);
        if (d10 == null) {
            return null;
        }
        return (Size[]) d10.clone();
    }

    public int[] b() {
        int[] c10 = this.f50712a.c();
        if (c10 == null) {
            return null;
        }
        return (int[]) c10.clone();
    }

    public Size[] c(int i10) {
        if (this.f50714c.containsKey(Integer.valueOf(i10))) {
            if (this.f50714c.get(Integer.valueOf(i10)) == null) {
                return null;
            }
            return (Size[]) this.f50714c.get(Integer.valueOf(i10)).clone();
        }
        Size[] b10 = this.f50712a.b(i10);
        if (b10 != null && b10.length != 0) {
            Size[] b11 = this.f50713b.b(b10, i10);
            this.f50714c.put(Integer.valueOf(i10), b11);
            return (Size[]) b11.clone();
        }
        n1.l("StreamConfigurationMapCompat", "Retrieved output sizes array is null or empty for format " + i10);
        return b10;
    }

    public StreamConfigurationMap d() {
        return this.f50712a.a();
    }
}
