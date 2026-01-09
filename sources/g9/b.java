package g9;

import android.content.Context;
import com.facebook.soloader.NoBaseApkException;
import com.facebook.soloader.l;
import com.facebook.soloader.z;
import java.io.File;
/* compiled from: CheckBaseApkExists.java */
/* loaded from: classes2.dex */
public class b implements f {

    /* renamed from: a  reason: collision with root package name */
    private final Context f43742a;

    /* renamed from: b  reason: collision with root package name */
    private final a f43743b;

    public b(Context context, a aVar) {
        this.f43742a = context;
        this.f43743b = aVar;
    }

    @Override // g9.f
    public boolean a(UnsatisfiedLinkError unsatisfiedLinkError, z[] zVarArr) {
        String str = this.f43742a.getApplicationInfo().sourceDir;
        if (new File(str).exists()) {
            l.g("soloader.recovery.CheckBaseApkExists", "Base apk exists: " + str);
            return false;
        }
        StringBuilder sb2 = new StringBuilder("Base apk does not exist: ");
        sb2.append(str);
        sb2.append(". ");
        this.f43743b.b(sb2);
        throw new NoBaseApkException(sb2.toString(), unsatisfiedLinkError);
    }
}
