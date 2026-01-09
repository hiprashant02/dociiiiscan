package f0;

import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.ProcessingException;
import androidx.camera.core.h1;
import androidx.concurrent.futures.c;
import java.util.Objects;
import java.util.concurrent.Executor;
/* compiled from: InternalImageProcessor.java */
/* loaded from: classes.dex */
public class y {

    /* renamed from: a */
    private final Executor f42462a;

    /* renamed from: b */
    private final h1 f42463b;

    /* renamed from: c */
    private final androidx.core.util.a<Throwable> f42464c;

    public y(androidx.camera.core.o oVar) {
        boolean z10;
        if (oVar.g() == 4) {
            z10 = true;
        } else {
            z10 = false;
        }
        androidx.core.util.i.a(z10);
        this.f42462a = oVar.c();
        h1 d10 = oVar.d();
        Objects.requireNonNull(d10);
        this.f42463b = d10;
        this.f42464c = oVar.b();
    }

    public /* synthetic */ void c(h1.a aVar, c.a aVar2) {
        try {
            aVar2.c(this.f42463b.a(aVar));
        } catch (ProcessingException e10) {
            this.f42464c.accept(e10);
            aVar2.f(e10);
        }
    }

    public /* synthetic */ Object d(h1.a aVar, c.a aVar2) {
        this.f42462a.execute(new x(this, aVar, aVar2));
        return "InternalImageProcessor#process " + aVar.hashCode();
    }

    public h1.b e(h1.a aVar) {
        try {
            return (h1.b) androidx.concurrent.futures.c.a(new w(this, aVar)).get();
        } catch (Exception e10) {
            e = e10;
            if (e.getCause() != null) {
                e = e.getCause();
            }
            throw new ImageCaptureException(0, "Failed to invoke ImageProcessor.", e);
        }
    }
}
