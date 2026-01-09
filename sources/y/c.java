package y;

import android.util.Size;
import java.util.Comparator;
/* compiled from: CompareSizesByArea.java */
/* loaded from: classes.dex */
public final class c implements Comparator<Size> {

    /* renamed from: a  reason: collision with root package name */
    private boolean f54964a;

    public c() {
        this(false);
    }

    @Override // java.util.Comparator
    /* renamed from: a */
    public int compare(Size size, Size size2) {
        int signum = Long.signum((size.getWidth() * size.getHeight()) - (size2.getWidth() * size2.getHeight()));
        if (this.f54964a) {
            return signum * (-1);
        }
        return signum;
    }

    public c(boolean z10) {
        this.f54964a = z10;
    }
}
