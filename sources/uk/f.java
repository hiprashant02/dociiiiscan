package uk;

import kotlinx.coroutines.channels.BufferOverflow;
import xj.e0;
/* compiled from: Channel.kt */
/* loaded from: classes5.dex */
public final class f {
    public static final <E> c<E> a(int i10, BufferOverflow bufferOverflow, jk.l<? super E, e0> lVar) {
        c<E> lVar2;
        if (i10 != -2) {
            boolean z10 = false;
            if (i10 != -1) {
                if (i10 != 0) {
                    if (i10 != Integer.MAX_VALUE) {
                        if (bufferOverflow == BufferOverflow.SUSPEND) {
                            return new a(i10, lVar);
                        }
                        return new l(i10, bufferOverflow, lVar);
                    }
                    return new a(Integer.MAX_VALUE, lVar);
                } else if (bufferOverflow == BufferOverflow.SUSPEND) {
                    lVar2 = new a<>(0, lVar);
                } else {
                    lVar2 = new l<>(1, bufferOverflow, lVar);
                }
            } else {
                if (bufferOverflow == BufferOverflow.SUSPEND) {
                    z10 = true;
                }
                if (z10) {
                    return new l(1, BufferOverflow.DROP_OLDEST, lVar);
                }
                throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
            }
        } else if (bufferOverflow == BufferOverflow.SUSPEND) {
            lVar2 = new a<>(c.I2.a(), lVar);
        } else {
            lVar2 = new l<>(1, bufferOverflow, lVar);
        }
        return lVar2;
    }

    public static /* synthetic */ c b(int i10, BufferOverflow bufferOverflow, jk.l lVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        if ((i11 & 2) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        if ((i11 & 4) != 0) {
            lVar = null;
        }
        return a(i10, bufferOverflow, lVar);
    }
}
