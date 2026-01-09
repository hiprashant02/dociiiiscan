package t;

import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedOutputSizeQuirk;
import androidx.camera.core.n1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
/* compiled from: OutputSizesCorrector.java */
/* loaded from: classes.dex */
public class n {

    /* renamed from: a  reason: collision with root package name */
    private final String f52753a;

    /* renamed from: b  reason: collision with root package name */
    private final ExtraSupportedOutputSizeQuirk f52754b = (ExtraSupportedOutputSizeQuirk) androidx.camera.camera2.internal.compat.quirk.b.b(ExtraSupportedOutputSizeQuirk.class);

    /* renamed from: c  reason: collision with root package name */
    private final e f52755c;

    public n(String str) {
        this.f52753a = str;
        this.f52755c = new e(str);
    }

    private void a(List<Size> list, int i10) {
        ExtraSupportedOutputSizeQuirk extraSupportedOutputSizeQuirk = this.f52754b;
        if (extraSupportedOutputSizeQuirk == null) {
            return;
        }
        Size[] c10 = extraSupportedOutputSizeQuirk.c(i10);
        if (c10.length > 0) {
            list.addAll(Arrays.asList(c10));
        }
    }

    private void c(List<Size> list, int i10) {
        List<Size> a10 = this.f52755c.a(i10);
        if (a10.isEmpty()) {
            return;
        }
        list.removeAll(a10);
    }

    public Size[] b(Size[] sizeArr, int i10) {
        ArrayList arrayList = new ArrayList(Arrays.asList(sizeArr));
        a(arrayList, i10);
        c(arrayList, i10);
        if (arrayList.isEmpty()) {
            n1.l("OutputSizesCorrector", "Sizes array becomes empty after excluding problematic output sizes.");
        }
        return (Size[]) arrayList.toArray(new Size[0]);
    }
}
