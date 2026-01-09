package oi;

import android.nfc.FormatException;
import android.nfc.NdefMessage;
import android.nfc.Tag;
import android.nfc.tech.IsoDep;
import android.nfc.tech.Ndef;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: NfcYubiKeyDevice.java */
/* loaded from: classes5.dex */
public class h implements si.d {

    /* renamed from: a */
    private final AtomicBoolean f49559a = new AtomicBoolean();

    /* renamed from: b */
    private final ExecutorService f49560b;

    /* renamed from: c */
    private final Tag f49561c;

    /* renamed from: d */
    private final int f49562d;

    public h(Tag tag, int i10, ExecutorService executorService) {
        this.f49560b = executorService;
        this.f49561c = tag;
        this.f49562d = i10;
    }

    public /* synthetic */ void d(Runnable runnable) {
        try {
            IsoDep isoDep = IsoDep.get(this.f49561c);
            isoDep.connect();
            while (isoDep.isConnected()) {
                Thread.sleep(250L);
            }
        } catch (IOException | InterruptedException | SecurityException unused) {
        }
        runnable.run();
    }

    public /* synthetic */ void e(Class cls, wi.a aVar) {
        try {
            si.c f10 = f(cls);
            aVar.invoke(wi.d.d(f10));
            if (f10 != null) {
                f10.close();
            }
        } catch (IOException e10) {
            aVar.invoke(wi.d.a(e10));
        } catch (Exception e11) {
            aVar.invoke(wi.d.a(new IOException("openConnection(" + cls.getSimpleName() + ") exception: " + e11.getMessage())));
        }
    }

    private <T extends si.c> T f(Class<T> cls) {
        if (cls.isAssignableFrom(e.class)) {
            T cast = cls.cast(g());
            Objects.requireNonNull(cast);
            return cast;
        }
        throw new IllegalStateException("The connection type is not supported by this session");
    }

    private e g() {
        IsoDep isoDep = IsoDep.get(this.f49561c);
        if (isoDep != null) {
            isoDep.setTimeout(this.f49562d);
            isoDep.connect();
            return new e(isoDep);
        }
        throw new IOException("the tag does not support ISO-DEP");
    }

    public Tag c() {
        return this.f49561c;
    }

    public byte[] h() {
        try {
            Ndef ndef = Ndef.get(this.f49561c);
            if (ndef != null) {
                ndef.connect();
                NdefMessage ndefMessage = ndef.getNdefMessage();
                if (ndefMessage != null) {
                    byte[] byteArray = ndefMessage.toByteArray();
                    ndef.close();
                    return byteArray;
                }
            }
            if (ndef != null) {
                ndef.close();
            }
            throw new IOException("NDEF data missing or invalid");
        } catch (FormatException e10) {
            throw new IOException(e10);
        }
    }

    public void i(Runnable runnable) {
        this.f49559a.set(true);
        this.f49560b.submit(new f(this, runnable));
    }

    public <T extends si.c> void j(Class<T> cls, wi.a<wi.d<T, IOException>> aVar) {
        if (this.f49559a.get()) {
            aVar.invoke(wi.d.a(new IOException("Can't requestConnection after calling remove()")));
        } else {
            this.f49560b.submit(new g(this, cls, aVar));
        }
    }
}
