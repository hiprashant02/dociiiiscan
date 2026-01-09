package zendesk.belvedere;

import android.util.Log;
/* compiled from: L.java */
/* loaded from: classes5.dex */
class r {

    /* renamed from: a  reason: collision with root package name */
    private static b f56023a = new a();

    /* compiled from: L.java */
    /* loaded from: classes5.dex */
    static class a implements b {

        /* renamed from: a  reason: collision with root package name */
        private boolean f56024a = false;

        @Override // zendesk.belvedere.r.b
        public void a(String str, String str2) {
            if (this.f56024a) {
                Log.e(str, str2);
            }
        }

        @Override // zendesk.belvedere.r.b
        public void b(boolean z10) {
            this.f56024a = z10;
        }

        @Override // zendesk.belvedere.r.b
        public void d(String str, String str2) {
            if (this.f56024a) {
                Log.d(str, str2);
            }
        }

        @Override // zendesk.belvedere.r.b
        public void e(String str, String str2, Throwable th2) {
            if (this.f56024a) {
                Log.e(str, str2, th2);
            }
        }

        @Override // zendesk.belvedere.r.b
        public void w(String str, String str2) {
            if (this.f56024a) {
                Log.w(str, str2);
            }
        }
    }

    /* compiled from: L.java */
    /* loaded from: classes5.dex */
    public interface b {
        void a(String str, String str2);

        void b(boolean z10);

        void d(String str, String str2);

        void e(String str, String str2, Throwable th2);

        void w(String str, String str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(String str, String str2) {
        f56023a.d(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(String str, String str2) {
        f56023a.a(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c(String str, String str2, Throwable th2) {
        f56023a.e(str, str2, th2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void d(b bVar) {
        f56023a = bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void e(String str, String str2) {
        f56023a.w(str, str2);
    }
}
