package zendesk.belvedere;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MediaSource.java */
/* loaded from: classes5.dex */
public class u {

    /* renamed from: a  reason: collision with root package name */
    private final y f56047a;

    /* renamed from: b  reason: collision with root package name */
    private final p f56048b;

    /* renamed from: c  reason: collision with root package name */
    private final Context f56049c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public u(Context context, y yVar, p pVar) {
        this.f56049c = context;
        this.f56047a = yVar;
        this.f56048b = pVar;
    }

    private boolean a(Context context) {
        return g(context);
    }

    private List<Uri> b(Intent intent) {
        ArrayList arrayList = new ArrayList();
        if (intent.getClipData() != null) {
            ClipData clipData = intent.getClipData();
            int itemCount = clipData.getItemCount();
            for (int i10 = 0; i10 < itemCount; i10++) {
                ClipData.Item itemAt = clipData.getItemAt(i10);
                if (itemAt.getUri() != null) {
                    arrayList.add(itemAt.getUri());
                }
            }
        } else if (intent.getData() != null) {
            arrayList.add(intent.getData());
        }
        return arrayList;
    }

    private Intent d(String str, boolean z10, List<String> list) {
        r.a("Belvedere", "Gallery Intent, using 'ACTION_OPEN_DOCUMENT'");
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.setType(str);
        intent.addCategory("android.intent.category.OPENABLE");
        intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", z10);
        if (list != null && !list.isEmpty()) {
            intent.putExtra("android.intent.extra.MIME_TYPES", (String[]) list.toArray(new String[0]));
        }
        return intent;
    }

    private boolean g(Context context) {
        boolean z10;
        Intent intent = new Intent();
        intent.setAction("android.media.action.IMAGE_CAPTURE");
        PackageManager packageManager = context.getPackageManager();
        if (!packageManager.hasSystemFeature("android.hardware.camera") && !packageManager.hasSystemFeature("android.hardware.camera.front")) {
            z10 = false;
        } else {
            z10 = true;
        }
        boolean i10 = i(intent, context);
        r.a("Belvedere", String.format(Locale.US, "Camera present: %b, Camera App present: %b", Boolean.valueOf(z10), Boolean.valueOf(i10)));
        if (!z10 || !i10) {
            return false;
        }
        return true;
    }

    private boolean h(Context context) {
        return i(d("*/*", false, new ArrayList()), context);
    }

    private boolean i(Intent intent, Context context) {
        if (context.getPackageManager().queryIntentActivities(intent, 0).size() <= 0) {
            return false;
        }
        return true;
    }

    private androidx.core.util.d<s, t> j(Context context, int i10) {
        boolean z10;
        String str;
        File e10 = this.f56047a.e(context);
        if (e10 == null) {
            r.e("Belvedere", "Camera Intent: Image path is null. There's something wrong with the storage.");
            return null;
        }
        Uri i11 = this.f56047a.i(context, e10);
        if (i11 == null) {
            r.e("Belvedere", "Camera Intent: Uri to file is null. There's something wrong with the storage or FileProvider configuration.");
            return null;
        }
        r.a("Belvedere", String.format(Locale.US, "Camera Intent: Request Id: %s - File: %s - Uri: %s", Integer.valueOf(i10), e10, i11));
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("output", i11);
        this.f56047a.l(context, intent, i11, 3);
        if (w.a(context, "android.permission.CAMERA") && !w.b(context, "android.permission.CAMERA")) {
            z10 = true;
        } else {
            z10 = false;
        }
        t j10 = y.j(context, i11);
        t tVar = new t(e10, i11, i11, e10.getName(), j10.h(), j10.l(), j10.n(), j10.g());
        if (z10) {
            str = "android.permission.CAMERA";
        } else {
            str = null;
        }
        return new androidx.core.util.d<>(new s(i10, intent, str, true, 2), tVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public androidx.core.util.d<s, t> c(int i10) {
        if (a(this.f56049c)) {
            return j(this.f56049c, i10);
        }
        return new androidx.core.util.d<>(s.h(), null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(Context context, int i10, int i11, Intent intent, d<List<t>> dVar, boolean z10) {
        boolean z11;
        boolean z12;
        ArrayList arrayList = new ArrayList();
        t b10 = this.f56048b.b(i10);
        if (b10 != null) {
            if (b10.f() != null && b10.m() != null) {
                Locale locale = Locale.US;
                Object[] objArr = new Object[1];
                if (i11 == -1) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objArr[0] = Boolean.valueOf(z12);
                r.a("Belvedere", String.format(locale, "Parsing activity result - Camera - Ok: %s", objArr));
                this.f56047a.m(context, b10.m(), 3);
                if (i11 == -1) {
                    t j10 = y.j(context, b10.m());
                    arrayList.add(new t(b10.f(), b10.m(), b10.j(), b10.i(), j10.h(), j10.l(), j10.n(), j10.g()));
                    r.a("Belvedere", String.format(locale, "Image from camera: %s", b10.f()));
                }
                this.f56048b.a(i10);
            } else {
                Locale locale2 = Locale.US;
                Object[] objArr2 = new Object[1];
                if (i11 == -1) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objArr2[0] = Boolean.valueOf(z11);
                r.a("Belvedere", String.format(locale2, "Parsing activity result - Gallery - Ok: %s", objArr2));
                if (i11 == -1) {
                    List<Uri> b11 = b(intent);
                    r.a("Belvedere", String.format(locale2, "Number of items received from gallery: %s", Integer.valueOf(b11.size())));
                    if (z10) {
                        r.a("Belvedere", "Resolving items");
                        x.c(context, this.f56047a, dVar, b11);
                        return;
                    }
                    r.a("Belvedere", "Resolving items turned off");
                    for (Uri uri : b11) {
                        arrayList.add(y.j(context, uri));
                    }
                }
            }
        }
        if (dVar != null) {
            dVar.internalSuccess(arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public s f(int i10, String str, boolean z10, List<String> list) {
        if (h(this.f56049c)) {
            return new s(i10, d(str, z10, list), null, true, 1);
        }
        return s.h();
    }
}
