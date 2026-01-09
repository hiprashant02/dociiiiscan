package k5;

import android.app.Activity;
import com.cv.docscanner.R;
import com.cv.docscanner.views.e0;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.x1;
import java.io.File;
import java.util.concurrent.Callable;
import m2.d;
import m2.e;
import to.c;
/* compiled from: OCRFileDownloadHelper.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private String f47367a;

    /* renamed from: b  reason: collision with root package name */
    private String f47368b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f47369c = false;

    /* compiled from: OCRFileDownloadHelper.java */
    /* renamed from: k5.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class C0603a implements d<Object, Object> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e0.f f47370a;

        C0603a(e0.f fVar) {
            this.f47370a = fVar;
        }

        @Override // m2.d
        public Object a(e<Object> eVar) {
            c.d().p(new e0.g());
            if (!eVar.m()) {
                this.f47370a.a();
                if (a.this.f47369c) {
                    c.d().m(new e0.i(q3.e(R.string.cancel)));
                    return null;
                }
                c.d().p(new e0.i(q3.e(R.string.download_successful)));
                return null;
            }
            c.d().p(new e0.i(o6.a.h(eVar.i())));
            return null;
        }
    }

    /* compiled from: OCRFileDownloadHelper.java */
    /* loaded from: classes2.dex */
    class b implements Callable<Object> {
        b() {
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            try {
                c.d().m(new e0.h(R.string.please_wait, 0));
                a aVar = a.this;
                aVar.g(aVar.f47367a);
                return null;
            } catch (Throwable th2) {
                throw o6.a.l(th2);
            }
        }
    }

    private void d(String str) {
        if (str != null) {
            File file = new File(str);
            if (file.exists() && x1.e(file)) {
                file.delete();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0077 A[Catch: all -> 0x018d, TRY_LEAVE, TryCatch #11 {all -> 0x018d, blocks: (B:20:0x006f, B:22:0x0077, B:78:0x0166, B:79:0x018c, B:19:0x006c, B:14:0x0051, B:11:0x0048, B:15:0x0054), top: B:132:0x0038, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0166 A[Catch: all -> 0x018d, TRY_ENTER, TryCatch #11 {all -> 0x018d, blocks: (B:20:0x006f, B:22:0x0077, B:78:0x0166, B:79:0x018c, B:19:0x006c, B:14:0x0051, B:11:0x0048, B:15:0x0054), top: B:132:0x0038, inners: #0 }] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean g(java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 457
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k5.a.g(java.lang.String):boolean");
    }

    public void e(boolean z10) {
        this.f47369c = z10;
    }

    public void f(Activity activity, String str, String str2, e0.f fVar) {
        this.f47367a = str;
        this.f47368b = str2;
        if (str == null || str2 == null) {
            return;
        }
        e.d(new b()).g(new C0603a(fVar), e.f48664k);
    }
}
