package mk;

import java.util.Random;
import kotlin.jvm.internal.r;
/* compiled from: PlatformRandom.kt */
/* loaded from: classes5.dex */
public final class b extends mk.a {

    /* renamed from: c  reason: collision with root package name */
    private final a f48944c = new a();

    /* compiled from: PlatformRandom.kt */
    /* loaded from: classes5.dex */
    public static final class a extends ThreadLocal<Random> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: a */
        public Random initialValue() {
            return new Random();
        }
    }

    @Override // mk.a
    public Random c() {
        Random random = this.f48944c.get();
        r.f(random, "get(...)");
        return random;
    }
}
