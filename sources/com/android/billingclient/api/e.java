package com.android.billingclient.api;
/* compiled from: com.android.billingclient:billing@@7.0.0 */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f8527a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f8528b;

    /* compiled from: com.android.billingclient:billing@@7.0.0 */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private boolean f8529a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f8530b;

        private a() {
        }

        public e a() {
            if (this.f8529a) {
                return new e(true, this.f8530b);
            }
            throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
        }

        public a b() {
            this.f8529a = true;
            return this;
        }
    }

    private e(boolean z10, boolean z11) {
        this.f8527a = z10;
        this.f8528b = z11;
    }

    public static a c() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a() {
        return this.f8527a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b() {
        return this.f8528b;
    }
}
