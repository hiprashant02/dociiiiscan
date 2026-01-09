package e1;

import android.text.Editable;
import androidx.emoji2.text.n;
/* compiled from: EmojiEditableFactory.java */
/* loaded from: classes.dex */
final class b extends Editable.Factory {

    /* renamed from: a  reason: collision with root package name */
    private static final Object f41756a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private static volatile Editable.Factory f41757b;

    /* renamed from: c  reason: collision with root package name */
    private static Class<?> f41758c;

    private b() {
        try {
            f41758c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, b.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (f41757b == null) {
            synchronized (f41756a) {
                if (f41757b == null) {
                    f41757b = new b();
                }
            }
        }
        return f41757b;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(CharSequence charSequence) {
        Class<?> cls = f41758c;
        if (cls != null) {
            return n.c(cls, charSequence);
        }
        return super.newEditable(charSequence);
    }
}
