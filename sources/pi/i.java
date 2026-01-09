package pi;

import android.hardware.usb.UsbDevice;
import pi.b;
import pi.h;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class i implements b.d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h.b f50325a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ f f50326b;

    public /* synthetic */ i(h.b bVar, f fVar) {
        this.f50325a = bVar;
        this.f50326b = fVar;
    }

    @Override // pi.b.d
    public final void a(UsbDevice usbDevice, boolean z10) {
        h.b.c(this.f50325a, this.f50326b, usbDevice, z10);
    }
}
