package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import androidx.appcompat.resources.R$drawable;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
/* compiled from: ResourceManagerInternal.java */
/* loaded from: classes.dex */
public final class e1 {

    /* renamed from: i  reason: collision with root package name */
    private static e1 f1569i;

    /* renamed from: a  reason: collision with root package name */
    private WeakHashMap<Context, androidx.collection.i<ColorStateList>> f1571a;

    /* renamed from: b  reason: collision with root package name */
    private androidx.collection.h<String, b> f1572b;

    /* renamed from: c  reason: collision with root package name */
    private androidx.collection.i<String> f1573c;

    /* renamed from: d  reason: collision with root package name */
    private final WeakHashMap<Context, androidx.collection.e<WeakReference<Drawable.ConstantState>>> f1574d = new WeakHashMap<>(0);

    /* renamed from: e  reason: collision with root package name */
    private TypedValue f1575e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f1576f;

    /* renamed from: g  reason: collision with root package name */
    private c f1577g;

    /* renamed from: h  reason: collision with root package name */
    private static final PorterDuff.Mode f1568h = PorterDuff.Mode.SRC_IN;

    /* renamed from: j  reason: collision with root package name */
    private static final a f1570j = new a(6);

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ResourceManagerInternal.java */
    /* loaded from: classes.dex */
    public static class a extends androidx.collection.f<Integer, PorterDuffColorFilter> {
        public a(int i10) {
            super(i10);
        }

        private static int a(int i10, PorterDuff.Mode mode) {
            return ((i10 + 31) * 31) + mode.hashCode();
        }

        PorterDuffColorFilter b(int i10, PorterDuff.Mode mode) {
            return get(Integer.valueOf(a(i10, mode)));
        }

        PorterDuffColorFilter c(int i10, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return put(Integer.valueOf(a(i10, mode)), porterDuffColorFilter);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ResourceManagerInternal.java */
    /* loaded from: classes.dex */
    public interface b {
        Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    /* compiled from: ResourceManagerInternal.java */
    /* loaded from: classes.dex */
    public interface c {
        Drawable a(e1 e1Var, Context context, int i10);

        ColorStateList b(Context context, int i10);

        boolean c(Context context, int i10, Drawable drawable);

        PorterDuff.Mode d(int i10);

        boolean e(Context context, int i10, Drawable drawable);
    }

    private synchronized boolean a(Context context, long j10, Drawable drawable) {
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState != null) {
            androidx.collection.e<WeakReference<Drawable.ConstantState>> eVar = this.f1574d.get(context);
            if (eVar == null) {
                eVar = new androidx.collection.e<>();
                this.f1574d.put(context, eVar);
            }
            eVar.k(j10, new WeakReference<>(constantState));
            return true;
        }
        return false;
    }

    private void b(Context context, int i10, ColorStateList colorStateList) {
        if (this.f1571a == null) {
            this.f1571a = new WeakHashMap<>();
        }
        androidx.collection.i<ColorStateList> iVar = this.f1571a.get(context);
        if (iVar == null) {
            iVar = new androidx.collection.i<>();
            this.f1571a.put(context, iVar);
        }
        iVar.a(i10, colorStateList);
    }

    private void c(Context context) {
        if (this.f1576f) {
            return;
        }
        this.f1576f = true;
        Drawable i10 = i(context, R$drawable.abc_vector_test);
        if (i10 != null && p(i10)) {
            return;
        }
        this.f1576f = false;
        throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
    }

    private static long d(TypedValue typedValue) {
        return (typedValue.assetCookie << 32) | typedValue.data;
    }

    private Drawable e(Context context, int i10) {
        Drawable a10;
        if (this.f1575e == null) {
            this.f1575e = new TypedValue();
        }
        TypedValue typedValue = this.f1575e;
        context.getResources().getValue(i10, typedValue, true);
        long d10 = d(typedValue);
        Drawable h10 = h(context, d10);
        if (h10 != null) {
            return h10;
        }
        c cVar = this.f1577g;
        if (cVar == null) {
            a10 = null;
        } else {
            a10 = cVar.a(this, context, i10);
        }
        if (a10 != null) {
            a10.setChangingConfigurations(typedValue.changingConfigurations);
            a(context, d10, a10);
        }
        return a10;
    }

    private static PorterDuffColorFilter f(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList != null && mode != null) {
            return k(colorStateList.getColorForState(iArr, 0), mode);
        }
        return null;
    }

    public static synchronized e1 g() {
        e1 e1Var;
        synchronized (e1.class) {
            if (f1569i == null) {
                e1 e1Var2 = new e1();
                f1569i = e1Var2;
                o(e1Var2);
            }
            e1Var = f1569i;
        }
        return e1Var;
    }

    private synchronized Drawable h(Context context, long j10) {
        androidx.collection.e<WeakReference<Drawable.ConstantState>> eVar = this.f1574d.get(context);
        if (eVar == null) {
            return null;
        }
        WeakReference<Drawable.ConstantState> e10 = eVar.e(j10);
        if (e10 != null) {
            Drawable.ConstantState constantState = e10.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            eVar.l(j10);
        }
        return null;
    }

    public static synchronized PorterDuffColorFilter k(int i10, PorterDuff.Mode mode) {
        PorterDuffColorFilter b10;
        synchronized (e1.class) {
            a aVar = f1570j;
            b10 = aVar.b(i10, mode);
            if (b10 == null) {
                b10 = new PorterDuffColorFilter(i10, mode);
                aVar.c(i10, mode, b10);
            }
        }
        return b10;
    }

    private ColorStateList m(Context context, int i10) {
        androidx.collection.i<ColorStateList> iVar;
        WeakHashMap<Context, androidx.collection.i<ColorStateList>> weakHashMap = this.f1571a;
        if (weakHashMap == null || (iVar = weakHashMap.get(context)) == null) {
            return null;
        }
        return iVar.e(i10);
    }

    private static boolean p(Drawable drawable) {
        if (!(drawable instanceof androidx.vectordrawable.graphics.drawable.f) && !"android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName())) {
            return false;
        }
        return true;
    }

    private Drawable q(Context context, int i10) {
        int next;
        androidx.collection.h<String, b> hVar = this.f1572b;
        if (hVar == null || hVar.isEmpty()) {
            return null;
        }
        androidx.collection.i<String> iVar = this.f1573c;
        if (iVar != null) {
            String e10 = iVar.e(i10);
            if ("appcompat_skip_skip".equals(e10) || (e10 != null && this.f1572b.get(e10) == null)) {
                return null;
            }
        } else {
            this.f1573c = new androidx.collection.i<>();
        }
        if (this.f1575e == null) {
            this.f1575e = new TypedValue();
        }
        TypedValue typedValue = this.f1575e;
        Resources resources = context.getResources();
        resources.getValue(i10, typedValue, true);
        long d10 = d(typedValue);
        Drawable h10 = h(context, d10);
        if (h10 != null) {
            return h10;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i10);
                AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
                while (true) {
                    next = xml.next();
                    if (next == 2 || next == 1) {
                        break;
                    }
                }
                if (next == 2) {
                    String name = xml.getName();
                    this.f1573c.a(i10, name);
                    b bVar = this.f1572b.get(name);
                    if (bVar != null) {
                        h10 = bVar.a(context, xml, asAttributeSet, context.getTheme());
                    }
                    if (h10 != null) {
                        h10.setChangingConfigurations(typedValue.changingConfigurations);
                        a(context, d10, h10);
                    }
                } else {
                    throw new XmlPullParserException("No start tag found");
                }
            } catch (Exception e11) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e11);
            }
        }
        if (h10 == null) {
            this.f1573c.a(i10, "appcompat_skip_skip");
        }
        return h10;
    }

    private Drawable u(Context context, int i10, boolean z10, Drawable drawable) {
        ColorStateList l10 = l(context, i10);
        if (l10 != null) {
            if (q0.a(drawable)) {
                drawable = drawable.mutate();
            }
            Drawable r10 = androidx.core.graphics.drawable.a.r(drawable);
            androidx.core.graphics.drawable.a.o(r10, l10);
            PorterDuff.Mode n10 = n(i10);
            if (n10 != null) {
                androidx.core.graphics.drawable.a.p(r10, n10);
                return r10;
            }
            return r10;
        }
        c cVar = this.f1577g;
        if ((cVar == null || !cVar.e(context, i10, drawable)) && !w(context, i10, drawable) && z10) {
            return null;
        }
        return drawable;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void v(Drawable drawable, n1 n1Var, int[] iArr) {
        ColorStateList colorStateList;
        PorterDuff.Mode mode;
        boolean z10;
        int[] state = drawable.getState();
        if (q0.a(drawable)) {
            if (drawable.mutate() == drawable) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
                return;
            }
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z11 = n1Var.f1699d;
        if (!z11 && !n1Var.f1698c) {
            drawable.clearColorFilter();
            return;
        }
        if (z11) {
            colorStateList = n1Var.f1696a;
        } else {
            colorStateList = null;
        }
        if (n1Var.f1698c) {
            mode = n1Var.f1697b;
        } else {
            mode = f1568h;
        }
        drawable.setColorFilter(f(colorStateList, mode, iArr));
    }

    public synchronized Drawable i(Context context, int i10) {
        return j(context, i10, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized Drawable j(Context context, int i10, boolean z10) {
        Drawable q10;
        c(context);
        q10 = q(context, i10);
        if (q10 == null) {
            q10 = e(context, i10);
        }
        if (q10 == null) {
            q10 = androidx.core.content.b.getDrawable(context, i10);
        }
        if (q10 != null) {
            q10 = u(context, i10, z10, q10);
        }
        if (q10 != null) {
            q0.b(q10);
        }
        return q10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized ColorStateList l(Context context, int i10) {
        ColorStateList m10;
        m10 = m(context, i10);
        if (m10 == null) {
            c cVar = this.f1577g;
            if (cVar == null) {
                m10 = null;
            } else {
                m10 = cVar.b(context, i10);
            }
            if (m10 != null) {
                b(context, i10, m10);
            }
        }
        return m10;
    }

    PorterDuff.Mode n(int i10) {
        c cVar = this.f1577g;
        if (cVar == null) {
            return null;
        }
        return cVar.d(i10);
    }

    public synchronized void r(Context context) {
        androidx.collection.e<WeakReference<Drawable.ConstantState>> eVar = this.f1574d.get(context);
        if (eVar != null) {
            eVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized Drawable s(Context context, a2 a2Var, int i10) {
        Drawable q10 = q(context, i10);
        if (q10 == null) {
            q10 = a2Var.a(i10);
        }
        if (q10 != null) {
            return u(context, i10, false, q10);
        }
        return null;
    }

    public synchronized void t(c cVar) {
        this.f1577g = cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean w(Context context, int i10, Drawable drawable) {
        c cVar = this.f1577g;
        if (cVar != null && cVar.c(context, i10, drawable)) {
            return true;
        }
        return false;
    }

    private static void o(e1 e1Var) {
    }
}
