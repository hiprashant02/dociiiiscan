package d3;

import android.graphics.Bitmap;
import android.os.Build;
import com.ironsource.b9;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
/* compiled from: SizeConfigStrategy.java */
/* loaded from: classes.dex */
public class o implements l {

    /* renamed from: d  reason: collision with root package name */
    private static final Bitmap.Config[] f41305d;

    /* renamed from: e  reason: collision with root package name */
    private static final Bitmap.Config[] f41306e;

    /* renamed from: f  reason: collision with root package name */
    private static final Bitmap.Config[] f41307f;

    /* renamed from: g  reason: collision with root package name */
    private static final Bitmap.Config[] f41308g;

    /* renamed from: h  reason: collision with root package name */
    private static final Bitmap.Config[] f41309h;

    /* renamed from: a  reason: collision with root package name */
    private final c f41310a = new c();

    /* renamed from: b  reason: collision with root package name */
    private final g<b, Bitmap> f41311b = new g<>();

    /* renamed from: c  reason: collision with root package name */
    private final Map<Bitmap.Config, NavigableMap<Integer, Integer>> f41312c = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SizeConfigStrategy.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f41313a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f41313a = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f41313a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f41313a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f41313a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SizeConfigStrategy.java */
    /* loaded from: classes.dex */
    public static final class b implements m {

        /* renamed from: a  reason: collision with root package name */
        private final c f41314a;

        /* renamed from: b  reason: collision with root package name */
        int f41315b;

        /* renamed from: c  reason: collision with root package name */
        private Bitmap.Config f41316c;

        public b(c cVar) {
            this.f41314a = cVar;
        }

        @Override // d3.m
        public void a() {
            this.f41314a.c(this);
        }

        public void b(int i10, Bitmap.Config config) {
            this.f41315b = i10;
            this.f41316c = config;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f41315b != bVar.f41315b || !t3.l.e(this.f41316c, bVar.f41316c)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            int i10;
            int i11 = this.f41315b * 31;
            Bitmap.Config config = this.f41316c;
            if (config != null) {
                i10 = config.hashCode();
            } else {
                i10 = 0;
            }
            return i11 + i10;
        }

        public String toString() {
            return o.h(this.f41315b, this.f41316c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SizeConfigStrategy.java */
    /* loaded from: classes.dex */
    public static class c extends d3.c<b> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // d3.c
        /* renamed from: d */
        public b a() {
            return new b(this);
        }

        public b e(int i10, Bitmap.Config config) {
            b b10 = b();
            b10.b(i10, config);
            return b10;
        }
    }

    static {
        Bitmap.Config config;
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, 3);
            config = Bitmap.Config.RGBA_F16;
            configArr[configArr.length - 1] = config;
        }
        f41305d = configArr;
        f41306e = configArr;
        f41307f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f41308g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f41309h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    private void f(Integer num, Bitmap bitmap) {
        NavigableMap<Integer, Integer> j10 = j(bitmap.getConfig());
        Integer num2 = j10.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                j10.remove(num);
                return;
            } else {
                j10.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + a(bitmap) + ", this: " + this);
    }

    private b g(int i10, Bitmap.Config config) {
        Bitmap.Config[] i11;
        b e10 = this.f41310a.e(i10, config);
        for (Bitmap.Config config2 : i(config)) {
            Integer ceilingKey = j(config2).ceilingKey(Integer.valueOf(i10));
            if (ceilingKey != null && ceilingKey.intValue() <= i10 * 8) {
                if (ceilingKey.intValue() == i10) {
                    if (config2 == null) {
                        if (config == null) {
                            return e10;
                        }
                    } else if (config2.equals(config)) {
                        return e10;
                    }
                }
                this.f41310a.c(e10);
                return this.f41310a.e(ceilingKey.intValue(), config2);
            }
        }
        return e10;
    }

    static String h(int i10, Bitmap.Config config) {
        return b9.i.f23666d + i10 + "](" + config + ")";
    }

    private static Bitmap.Config[] i(Bitmap.Config config) {
        Bitmap.Config config2;
        if (Build.VERSION.SDK_INT >= 26) {
            config2 = Bitmap.Config.RGBA_F16;
            if (config2.equals(config)) {
                return f41306e;
            }
        }
        int i10 = a.f41313a[config.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    return i10 != 4 ? new Bitmap.Config[]{config} : f41309h;
                }
                return f41308g;
            }
            return f41307f;
        }
        return f41305d;
    }

    private NavigableMap<Integer, Integer> j(Bitmap.Config config) {
        NavigableMap<Integer, Integer> navigableMap = this.f41312c.get(config);
        if (navigableMap == null) {
            TreeMap treeMap = new TreeMap();
            this.f41312c.put(config, treeMap);
            return treeMap;
        }
        return navigableMap;
    }

    @Override // d3.l
    public String a(Bitmap bitmap) {
        return h(t3.l.i(bitmap), bitmap.getConfig());
    }

    @Override // d3.l
    public String b(int i10, int i11, Bitmap.Config config) {
        return h(t3.l.h(i10, i11, config), config);
    }

    @Override // d3.l
    public void c(Bitmap bitmap) {
        b e10 = this.f41310a.e(t3.l.i(bitmap), bitmap.getConfig());
        this.f41311b.d(e10, bitmap);
        NavigableMap<Integer, Integer> j10 = j(bitmap.getConfig());
        Integer num = j10.get(Integer.valueOf(e10.f41315b));
        Integer valueOf = Integer.valueOf(e10.f41315b);
        int i10 = 1;
        if (num != null) {
            i10 = 1 + num.intValue();
        }
        j10.put(valueOf, Integer.valueOf(i10));
    }

    @Override // d3.l
    public Bitmap d(int i10, int i11, Bitmap.Config config) {
        b g10 = g(t3.l.h(i10, i11, config), config);
        Bitmap a10 = this.f41311b.a(g10);
        if (a10 != null) {
            f(Integer.valueOf(g10.f41315b), a10);
            a10.reconfigure(i10, i11, config);
        }
        return a10;
    }

    @Override // d3.l
    public int e(Bitmap bitmap) {
        return t3.l.i(bitmap);
    }

    @Override // d3.l
    public Bitmap removeLast() {
        Bitmap f10 = this.f41311b.f();
        if (f10 != null) {
            f(Integer.valueOf(t3.l.i(f10)), f10);
        }
        return f10;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SizeConfigStrategy{groupedMap=");
        sb2.append(this.f41311b);
        sb2.append(", sortedSizes=(");
        for (Map.Entry<Bitmap.Config, NavigableMap<Integer, Integer>> entry : this.f41312c.entrySet()) {
            sb2.append(entry.getKey());
            sb2.append('[');
            sb2.append(entry.getValue());
            sb2.append("], ");
        }
        if (!this.f41312c.isEmpty()) {
            sb2.replace(sb2.length() - 2, sb2.length(), "");
        }
        sb2.append(")}");
        return sb2.toString();
    }
}
