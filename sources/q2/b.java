package q2;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
/* compiled from: MaterialSimpleListItem.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private final C0674b f50894a;

    /* compiled from: MaterialSimpleListItem.java */
    /* renamed from: q2.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0674b {

        /* renamed from: a  reason: collision with root package name */
        private final Context f50895a;

        /* renamed from: b  reason: collision with root package name */
        protected Drawable f50896b;

        /* renamed from: c  reason: collision with root package name */
        protected CharSequence f50897c;

        /* renamed from: d  reason: collision with root package name */
        int f50898d;

        /* renamed from: e  reason: collision with root package name */
        int f50899e = Color.parseColor("#BCBCBC");

        public C0674b(Context context) {
            this.f50895a = context;
        }

        public C0674b a(int i10) {
            this.f50899e = i10;
            return this;
        }

        public b b() {
            return new b(this);
        }

        public C0674b c(int i10) {
            return d(this.f50895a.getString(i10));
        }

        public C0674b d(CharSequence charSequence) {
            this.f50897c = charSequence;
            return this;
        }

        public C0674b e(Drawable drawable) {
            this.f50896b = drawable;
            return this;
        }
    }

    public int a() {
        return this.f50894a.f50899e;
    }

    public CharSequence b() {
        return this.f50894a.f50897c;
    }

    public Drawable c() {
        return this.f50894a.f50896b;
    }

    public int d() {
        return this.f50894a.f50898d;
    }

    public String toString() {
        if (b() != null) {
            return b().toString();
        }
        return "(no content)";
    }

    private b(C0674b c0674b) {
        this.f50894a = c0674b;
    }
}
