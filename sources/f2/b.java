package f2;

import kotlin.jvm.internal.j;
/* compiled from: WorkConstraintsTracker.kt */
/* loaded from: classes.dex */
public abstract class b {

    /* compiled from: WorkConstraintsTracker.kt */
    /* loaded from: classes.dex */
    public static final class a extends b {

        /* renamed from: a  reason: collision with root package name */
        public static final a f42483a = new a();

        private a() {
            super(null);
        }
    }

    /* compiled from: WorkConstraintsTracker.kt */
    /* renamed from: f2.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0526b extends b {

        /* renamed from: a  reason: collision with root package name */
        private final int f42484a;

        public C0526b(int i10) {
            super(null);
            this.f42484a = i10;
        }

        public final int a() {
            return this.f42484a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof C0526b) && this.f42484a == ((C0526b) obj).f42484a) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return Integer.hashCode(this.f42484a);
        }

        public String toString() {
            return "ConstraintsNotMet(reason=" + this.f42484a + ')';
        }
    }

    private b() {
    }

    public /* synthetic */ b(j jVar) {
        this();
    }
}
