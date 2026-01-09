package okio;

import com.facebook.spectrum.image.ImageSize;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: SegmentPool.kt */
/* loaded from: classes5.dex */
public final class z {

    /* renamed from: a  reason: collision with root package name */
    public static final z f49663a = new z();

    /* renamed from: b  reason: collision with root package name */
    private static final int f49664b = ImageSize.MAX_IMAGE_SIDE_DIMENSION;

    /* renamed from: c  reason: collision with root package name */
    private static final y f49665c = new y(new byte[0], 0, 0, false, false);

    /* renamed from: d  reason: collision with root package name */
    private static final int f49666d;

    /* renamed from: e  reason: collision with root package name */
    private static final AtomicReference<y>[] f49667e;

    static {
        int highestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f49666d = highestOneBit;
        AtomicReference<y>[] atomicReferenceArr = new AtomicReference[highestOneBit];
        for (int i10 = 0; i10 < highestOneBit; i10++) {
            atomicReferenceArr[i10] = new AtomicReference<>();
        }
        f49667e = atomicReferenceArr;
    }

    private z() {
    }

    private final AtomicReference<y> a() {
        return f49667e[(int) (Thread.currentThread().getId() & (f49666d - 1))];
    }

    public static final void b(y segment) {
        boolean z10;
        AtomicReference<y> a10;
        y yVar;
        y andSet;
        int i10;
        kotlin.jvm.internal.r.g(segment, "segment");
        if (segment.f49661f == null && segment.f49662g == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (segment.f49659d || (andSet = (a10 = f49663a.a()).getAndSet((yVar = f49665c))) == yVar) {
                return;
            }
            if (andSet != null) {
                i10 = andSet.f49658c;
            } else {
                i10 = 0;
            }
            if (i10 >= f49664b) {
                a10.set(andSet);
                return;
            }
            segment.f49661f = andSet;
            segment.f49657b = 0;
            segment.f49658c = i10 + UserMetadata.MAX_INTERNAL_KEY_SIZE;
            a10.set(segment);
            return;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    public static final y c() {
        AtomicReference<y> a10 = f49663a.a();
        y yVar = f49665c;
        y andSet = a10.getAndSet(yVar);
        if (andSet == yVar) {
            return new y();
        }
        if (andSet == null) {
            a10.set(null);
            return new y();
        }
        a10.set(andSet.f49661f);
        andSet.f49661f = null;
        andSet.f49658c = 0;
        return andSet;
    }
}
