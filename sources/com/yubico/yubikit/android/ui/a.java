package com.yubico.yubikit.android.ui;

import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import android.view.InputDevice;
import android.view.KeyEvent;
import ri.e;
/* compiled from: OtpKeyListener.java */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final SparseArray<StringBuilder> f41208a = new SparseArray<>();

    /* renamed from: b  reason: collision with root package name */
    private final Handler f41209b = new Handler(Looper.getMainLooper());

    /* renamed from: c  reason: collision with root package name */
    private final InterfaceC0497a f41210c;

    /* compiled from: OtpKeyListener.java */
    /* renamed from: com.yubico.yubikit.android.ui.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public interface InterfaceC0497a {
        void a();

        void b(String str);
    }

    public a(InterfaceC0497a interfaceC0497a) {
        this.f41210c = interfaceC0497a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(int i10) {
        StringBuilder sb2 = this.f41208a.get(i10, new StringBuilder());
        if (sb2.length() > 0) {
            this.f41210c.b(sb2.toString());
            this.f41208a.delete(i10);
        }
    }

    public boolean c(KeyEvent keyEvent) {
        InputDevice device = keyEvent.getDevice();
        if (device != null && device.getVendorId() == 4176) {
            if (keyEvent.getAction() == 1) {
                int deviceId = keyEvent.getDeviceId();
                StringBuilder sb2 = this.f41208a.get(deviceId, new StringBuilder());
                if (keyEvent.getKeyCode() != 66 && keyEvent.getKeyCode() != 160) {
                    if (sb2.length() == 0) {
                        this.f41209b.postDelayed(new e(this, deviceId), 1000L);
                        this.f41210c.a();
                    }
                    sb2.append((char) keyEvent.getUnicodeChar());
                    this.f41208a.put(deviceId, sb2);
                } else {
                    this.f41210c.b(sb2.toString());
                    this.f41208a.delete(deviceId);
                }
            }
            return true;
        }
        return false;
    }
}
