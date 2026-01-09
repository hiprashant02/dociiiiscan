package x5;

import com.bumptech.glide.load.data.d;
import java.io.File;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f54635a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ File f54636b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ d.a f54637c;

    public /* synthetic */ d(f fVar, File file, d.a aVar) {
        this.f54635a = fVar;
        this.f54636b = file;
        this.f54637c = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f.f(this.f54635a, this.f54636b, this.f54637c);
    }
}
