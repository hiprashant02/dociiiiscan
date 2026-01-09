package s3;

import android.content.Context;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import t3.l;
/* compiled from: AndroidResourceSignature.java */
/* loaded from: classes.dex */
public final class a implements b3.b {

    /* renamed from: b  reason: collision with root package name */
    private final int f52197b;

    /* renamed from: c  reason: collision with root package name */
    private final b3.b f52198c;

    private a(int i10, b3.b bVar) {
        this.f52197b = i10;
        this.f52198c = bVar;
    }

    public static b3.b c(Context context) {
        return new a(context.getResources().getConfiguration().uiMode & 48, b.c(context));
    }

    @Override // b3.b
    public void b(MessageDigest messageDigest) {
        this.f52198c.b(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f52197b).array());
    }

    @Override // b3.b
    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f52197b != aVar.f52197b || !this.f52198c.equals(aVar.f52198c)) {
            return false;
        }
        return true;
    }

    @Override // b3.b
    public int hashCode() {
        return l.p(this.f52198c, this.f52197b);
    }
}
