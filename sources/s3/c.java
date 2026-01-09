package s3;

import java.security.MessageDigest;
/* compiled from: EmptySignature.java */
/* loaded from: classes.dex */
public final class c implements b3.b {

    /* renamed from: b  reason: collision with root package name */
    private static final c f52200b = new c();

    private c() {
    }

    public static c c() {
        return f52200b;
    }

    public String toString() {
        return "EmptySignature";
    }

    @Override // b3.b
    public void b(MessageDigest messageDigest) {
    }
}
