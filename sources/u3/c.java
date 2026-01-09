package u3;
/* compiled from: StateVerifier.java */
/* loaded from: classes.dex */
public abstract class c {

    /* compiled from: StateVerifier.java */
    /* loaded from: classes.dex */
    private static class b extends c {

        /* renamed from: a  reason: collision with root package name */
        private volatile boolean f53328a;

        b() {
            super();
        }

        @Override // u3.c
        public void b(boolean z10) {
            this.f53328a = z10;
        }

        @Override // u3.c
        public void c() {
            if (!this.f53328a) {
                return;
            }
            throw new IllegalStateException("Already released");
        }
    }

    private c() {
    }

    public static c a() {
        return new b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void b(boolean z10);

    public abstract void c();
}
