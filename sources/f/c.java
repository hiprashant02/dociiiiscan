package f;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import f.a;
import java.util.List;
import kotlin.jvm.internal.r;
/* compiled from: ActivityResultContracts.kt */
/* loaded from: classes.dex */
public class c extends a<String[], List<Uri>> {
    @Override // f.a
    /* renamed from: d */
    public Intent a(Context context, String[] input) {
        r.g(context, "context");
        r.g(input, "input");
        Intent type = new Intent("android.intent.action.OPEN_DOCUMENT").putExtra("android.intent.extra.MIME_TYPES", input).putExtra("android.intent.extra.ALLOW_MULTIPLE", true).setType("*/*");
        r.f(type, "Intent(Intent.ACTION_OPE…          .setType(\"*/*\")");
        return type;
    }

    @Override // f.a
    /* renamed from: e */
    public final a.C0525a<List<Uri>> b(Context context, String[] input) {
        r.g(context, "context");
        r.g(input, "input");
        return null;
    }

    @Override // f.a
    /* renamed from: f */
    public final List<Uri> c(int i10, Intent intent) {
        boolean z10;
        List<Uri> j10;
        List<Uri> a10;
        if (i10 == -1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            intent = null;
        }
        if (intent == null || (a10 = b.f42323a.a(intent)) == null) {
            j10 = yj.r.j();
            return j10;
        }
        return a10;
    }
}
