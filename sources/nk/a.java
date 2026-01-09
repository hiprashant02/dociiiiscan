package nk;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import kotlin.jvm.internal.r;
/* compiled from: PlatformThreadLocalRandom.kt */
/* loaded from: classes5.dex */
public final class a extends mk.a {
    @Override // mk.a
    public Random c() {
        ThreadLocalRandom current = ThreadLocalRandom.current();
        r.f(current, "current(...)");
        return current;
    }
}
