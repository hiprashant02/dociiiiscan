package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
/* compiled from: TintContextWrapper.java */
/* loaded from: classes.dex */
public class m1 extends ContextWrapper {

    /* renamed from: c  reason: collision with root package name */
    private static final Object f1692c = new Object();

    /* renamed from: d  reason: collision with root package name */
    private static ArrayList<WeakReference<m1>> f1693d;

    /* renamed from: a  reason: collision with root package name */
    private final Resources f1694a;

    /* renamed from: b  reason: collision with root package name */
    private final Resources.Theme f1695b;

    private m1(Context context) {
        super(context);
        if (a2.d()) {
            a2 a2Var = new a2(this, context.getResources());
            this.f1694a = a2Var;
            Resources.Theme newTheme = a2Var.newTheme();
            this.f1695b = newTheme;
            newTheme.setTo(context.getTheme());
            return;
        }
        this.f1694a = new o1(this, context.getResources());
        this.f1695b = null;
    }

    private static boolean a(Context context) {
        if ((context instanceof m1) || (context.getResources() instanceof o1) || (context.getResources() instanceof a2) || !a2.d()) {
            return false;
        }
        return true;
    }

    public static Context b(Context context) {
        m1 m1Var;
        if (a(context)) {
            synchronized (f1692c) {
                ArrayList<WeakReference<m1>> arrayList = f1693d;
                if (arrayList == null) {
                    f1693d = new ArrayList<>();
                } else {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        WeakReference<m1> weakReference = f1693d.get(size);
                        if (weakReference == null || weakReference.get() == null) {
                            f1693d.remove(size);
                        }
                    }
                    for (int size2 = f1693d.size() - 1; size2 >= 0; size2--) {
                        WeakReference<m1> weakReference2 = f1693d.get(size2);
                        if (weakReference2 != null) {
                            m1Var = weakReference2.get();
                        } else {
                            m1Var = null;
                        }
                        if (m1Var != null && m1Var.getBaseContext() == context) {
                            return m1Var;
                        }
                    }
                }
                m1 m1Var2 = new m1(context);
                f1693d.add(new WeakReference<>(m1Var2));
                return m1Var2;
            }
        }
        return context;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.f1694a.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.f1694a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f1695b;
        if (theme == null) {
            return super.getTheme();
        }
        return theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i10) {
        Resources.Theme theme = this.f1695b;
        if (theme == null) {
            super.setTheme(i10);
        } else {
            theme.applyStyle(i10, true);
        }
    }
}
