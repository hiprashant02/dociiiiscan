package k8;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Toast;
import com.cv.docscanner.R;
import com.cv.docscanner.model.SuccessInfoModel;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.exceptions.DSException;
import com.cv.lufick.common.helper.ScaleTypeOptions;
import com.cv.lufick.common.helper.a1;
import com.cv.lufick.common.helper.b3;
import com.cv.lufick.common.helper.h0;
import com.cv.lufick.common.helper.l3;
import com.cv.lufick.common.helper.o4;
import com.cv.lufick.common.helper.p0;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x3;
import com.cv.lufick.common.misc.r0;
import com.cv.lufick.common.misc.u;
import com.cv.lufick.common.model.b0;
import com.cv.lufick.pdfeditor.WEditorActivity;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.ironsource.b9;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.uc;
import com.lowagie.text.DocumentException;
import com.lowagie.text.ExceptionConverter;
import com.lowagie.text.c0;
import com.lowagie.text.pdf.e1;
import com.lowagie.text.pdf.f3;
import com.lowagie.text.pdf.p1;
import com.lowagie.text.pdf.s;
import com.lowagie.text.pdf.w0;
import com.lowagie.text.pdf.w2;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import com.unity3d.mediation.LevelPlayAdError;
import g5.j8;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import jk.p;
import kotlin.jvm.internal.j0;
import kotlin.jvm.internal.r;
import kotlin.text.x;
import org.opencv.android.LoaderCallbackInterface;
import sk.d0;
import sk.g0;
import sk.u0;
import sk.z1;
import xj.e0;
import xj.o;
import xj.q;
/* compiled from: ModifyPdf.kt */
/* loaded from: classes2.dex */
public final class b {

    /* compiled from: ModifyPdf.kt */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a */
        private final double f47398a;

        /* renamed from: b */
        private final double f47399b;

        public a(double d10, double d11) {
            this.f47398a = d10;
            this.f47399b = d11;
        }

        public final double a() {
            return this.f47398a;
        }

        public final double b() {
            return this.f47399b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Double.compare(this.f47398a, aVar.f47398a) == 0 && Double.compare(this.f47399b, aVar.f47399b) == 0) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return (Double.hashCode(this.f47398a) * 31) + Double.hashCode(this.f47399b);
        }

        public String toString() {
            return "Point(x=" + this.f47398a + ", y=" + this.f47399b + ')';
        }
    }

    /* compiled from: ModifyPdf.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.cv.lufick.pdfeditor.ModifyPdf$copyFiles$1", f = "ModifyPdf.kt", l = {1515, 1519, 1533}, m = "invokeSuspend")
    /* renamed from: k8.b$b */
    /* loaded from: classes2.dex */
    public static final class C0605b extends kotlin.coroutines.jvm.internal.l implements p<g0, bk.e<? super e0>, Object> {

        /* renamed from: f */
        Object f47400f;

        /* renamed from: g */
        Object f47401g;

        /* renamed from: h */
        int f47402h;

        /* renamed from: i */
        int f47403i;

        /* renamed from: j */
        final /* synthetic */ ArrayList<File> f47404j;

        /* renamed from: k */
        final /* synthetic */ c1.a f47405k;

        /* renamed from: l */
        final /* synthetic */ Activity f47406l;

        /* compiled from: ModifyPdf.kt */
        @kotlin.coroutines.jvm.internal.f(c = "com.cv.lufick.pdfeditor.ModifyPdf$copyFiles$1$1", f = "ModifyPdf.kt", l = {}, m = "invokeSuspend")
        /* renamed from: k8.b$b$a */
        /* loaded from: classes2.dex */
        public static final class a extends kotlin.coroutines.jvm.internal.l implements p<g0, bk.e<? super e0>, Object> {

            /* renamed from: f */
            int f47407f;

            /* renamed from: g */
            final /* synthetic */ Activity f47408g;

            /* renamed from: h */
            final /* synthetic */ int f47409h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Activity activity, int i10, bk.e<? super a> eVar) {
                super(2, eVar);
                this.f47408g = activity;
                this.f47409h = i10;
            }

            @Override // jk.p
            /* renamed from: b */
            public final Object invoke(g0 g0Var, bk.e<? super e0> eVar) {
                return ((a) create(g0Var, eVar)).invokeSuspend(e0.f54843a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final bk.e<e0> create(Object obj, bk.e<?> eVar) {
                return new a(this.f47408g, this.f47409h, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                ck.c.f();
                if (this.f47407f == 0) {
                    q.b(obj);
                    n.f47504a.q(((WEditorActivity) this.f47408g).f0(), this.f47409h);
                    return e0.f54843a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* compiled from: ModifyPdf.kt */
        @kotlin.coroutines.jvm.internal.f(c = "com.cv.lufick.pdfeditor.ModifyPdf$copyFiles$1$2", f = "ModifyPdf.kt", l = {}, m = "invokeSuspend")
        /* renamed from: k8.b$b$b */
        /* loaded from: classes2.dex */
        public static final class C0606b extends kotlin.coroutines.jvm.internal.l implements p<g0, bk.e<? super e0>, Object> {

            /* renamed from: f */
            int f47410f;

            /* renamed from: g */
            final /* synthetic */ File f47411g;

            /* renamed from: h */
            final /* synthetic */ c1.a f47412h;

            /* renamed from: i */
            final /* synthetic */ Activity f47413i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0606b(File file, c1.a aVar, Activity activity, bk.e<? super C0606b> eVar) {
                super(2, eVar);
                this.f47411g = file;
                this.f47412h = aVar;
                this.f47413i = activity;
            }

            @Override // jk.p
            /* renamed from: b */
            public final Object invoke(g0 g0Var, bk.e<? super e0> eVar) {
                return ((C0606b) create(g0Var, eVar)).invokeSuspend(e0.f54843a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final bk.e<e0> create(Object obj, bk.e<?> eVar) {
                return new C0606b(this.f47411g, this.f47412h, this.f47413i, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                ck.c.f();
                if (this.f47410f == 0) {
                    q.b(obj);
                    j8.d(this.f47411g, "", this.f47412h, this.f47413i, true, "Documents Saved Successfully");
                    return e0.f54843a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* compiled from: ModifyPdf.kt */
        @kotlin.coroutines.jvm.internal.f(c = "com.cv.lufick.pdfeditor.ModifyPdf$copyFiles$1$3", f = "ModifyPdf.kt", l = {}, m = "invokeSuspend")
        /* renamed from: k8.b$b$c */
        /* loaded from: classes2.dex */
        public static final class c extends kotlin.coroutines.jvm.internal.l implements p<g0, bk.e<? super e0>, Object> {

            /* renamed from: f */
            int f47414f;

            /* renamed from: g */
            final /* synthetic */ Activity f47415g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(Activity activity, bk.e<? super c> eVar) {
                super(2, eVar);
                this.f47415g = activity;
            }

            @Override // jk.p
            /* renamed from: b */
            public final Object invoke(g0 g0Var, bk.e<? super e0> eVar) {
                return ((c) create(g0Var, eVar)).invokeSuspend(e0.f54843a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final bk.e<e0> create(Object obj, bk.e<?> eVar) {
                return new c(this.f47415g, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                ck.c.f();
                if (this.f47414f == 0) {
                    q.b(obj);
                    n nVar = n.f47504a;
                    nVar.m(((WEditorActivity) this.f47415g).f0(), true);
                    nVar.o(((WEditorActivity) this.f47415g).f0());
                    return e0.f54843a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0605b(ArrayList<File> arrayList, c1.a aVar, Activity activity, bk.e<? super C0605b> eVar) {
            super(2, eVar);
            this.f47404j = arrayList;
            this.f47405k = aVar;
            this.f47406l = activity;
        }

        @Override // jk.p
        /* renamed from: b */
        public final Object invoke(g0 g0Var, bk.e<? super e0> eVar) {
            return ((C0605b) create(g0Var, eVar)).invokeSuspend(e0.f54843a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final bk.e<e0> create(Object obj, bk.e<?> eVar) {
            return new C0605b(this.f47404j, this.f47405k, this.f47406l, eVar);
        }

        /* JADX WARN: Removed duplicated region for block: B:48:0x004e  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x0096  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x00b0  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x00b9  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x00b7 -> B:46:0x0048). Please submit an issue!!! */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instructions count: 212
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: k8.b.C0605b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: ModifyPdf.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.cv.lufick.pdfeditor.ModifyPdf$modifyAndSavePdf$1", f = "ModifyPdf.kt", l = {111}, m = "invokeSuspend")
    /* loaded from: classes2.dex */
    public static final class c extends kotlin.coroutines.jvm.internal.l implements p<g0, bk.e<? super e0>, Object> {

        /* renamed from: f */
        int f47416f;

        /* renamed from: h */
        final /* synthetic */ w2 f47418h;

        /* renamed from: i */
        final /* synthetic */ f3 f47419i;

        /* renamed from: j */
        final /* synthetic */ int f47420j;

        /* renamed from: k */
        final /* synthetic */ com.google.gson.f f47421k;

        /* renamed from: l */
        final /* synthetic */ Map<String, byte[]> f47422l;

        /* renamed from: m */
        final /* synthetic */ Map<String, String> f47423m;

        /* renamed from: n */
        final /* synthetic */ Activity f47424n;

        /* renamed from: o */
        final /* synthetic */ File f47425o;

        /* renamed from: p */
        final /* synthetic */ String f47426p;

        /* renamed from: q */
        final /* synthetic */ String f47427q;

        /* renamed from: r */
        final /* synthetic */ String f47428r;

        /* renamed from: s */
        final /* synthetic */ boolean f47429s;

        /* compiled from: ModifyPdf.kt */
        @kotlin.coroutines.jvm.internal.f(c = "com.cv.lufick.pdfeditor.ModifyPdf$modifyAndSavePdf$1$1", f = "ModifyPdf.kt", l = {116}, m = "invokeSuspend")
        /* loaded from: classes2.dex */
        public static final class a extends kotlin.coroutines.jvm.internal.l implements p<g0, bk.e<? super e0>, Object> {

            /* renamed from: f */
            int f47430f;

            /* renamed from: g */
            final /* synthetic */ b f47431g;

            /* renamed from: h */
            final /* synthetic */ w2 f47432h;

            /* renamed from: i */
            final /* synthetic */ f3 f47433i;

            /* renamed from: j */
            final /* synthetic */ int f47434j;

            /* renamed from: k */
            final /* synthetic */ com.google.gson.f f47435k;

            /* renamed from: l */
            final /* synthetic */ Map<String, byte[]> f47436l;

            /* renamed from: m */
            final /* synthetic */ Map<String, String> f47437m;

            /* renamed from: n */
            final /* synthetic */ Activity f47438n;

            /* renamed from: o */
            final /* synthetic */ File f47439o;

            /* renamed from: p */
            final /* synthetic */ String f47440p;

            /* renamed from: q */
            final /* synthetic */ String f47441q;

            /* renamed from: r */
            final /* synthetic */ String f47442r;

            /* renamed from: s */
            final /* synthetic */ boolean f47443s;

            /* compiled from: ModifyPdf.kt */
            @kotlin.coroutines.jvm.internal.f(c = "com.cv.lufick.pdfeditor.ModifyPdf$modifyAndSavePdf$1$1$1", f = "ModifyPdf.kt", l = {}, m = "invokeSuspend")
            /* renamed from: k8.b$c$a$a */
            /* loaded from: classes2.dex */
            public static final class C0607a extends kotlin.coroutines.jvm.internal.l implements p<g0, bk.e<? super e0>, Object> {

                /* renamed from: f */
                int f47444f;

                /* renamed from: g */
                final /* synthetic */ b f47445g;

                /* renamed from: h */
                final /* synthetic */ Activity f47446h;

                /* renamed from: i */
                final /* synthetic */ File f47447i;

                /* renamed from: j */
                final /* synthetic */ String f47448j;

                /* renamed from: k */
                final /* synthetic */ String f47449k;

                /* renamed from: l */
                final /* synthetic */ String f47450l;

                /* renamed from: m */
                final /* synthetic */ boolean f47451m;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0607a(b bVar, Activity activity, File file, String str, String str2, String str3, boolean z10, bk.e<? super C0607a> eVar) {
                    super(2, eVar);
                    this.f47445g = bVar;
                    this.f47446h = activity;
                    this.f47447i = file;
                    this.f47448j = str;
                    this.f47449k = str2;
                    this.f47450l = str3;
                    this.f47451m = z10;
                }

                @Override // jk.p
                /* renamed from: b */
                public final Object invoke(g0 g0Var, bk.e<? super e0> eVar) {
                    return ((C0607a) create(g0Var, eVar)).invokeSuspend(e0.f54843a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final bk.e<e0> create(Object obj, bk.e<?> eVar) {
                    return new C0607a(this.f47445g, this.f47446h, this.f47447i, this.f47448j, this.f47449k, this.f47450l, this.f47451m, eVar);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    ck.c.f();
                    if (this.f47444f == 0) {
                        q.b(obj);
                        this.f47445g.N((WEditorActivity) this.f47446h, this.f47447i, this.f47448j, this.f47449k, this.f47450l, this.f47451m);
                        return e0.f54843a;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(b bVar, w2 w2Var, f3 f3Var, int i10, com.google.gson.f fVar, Map<String, byte[]> map, Map<String, String> map2, Activity activity, File file, String str, String str2, String str3, boolean z10, bk.e<? super a> eVar) {
                super(2, eVar);
                this.f47431g = bVar;
                this.f47432h = w2Var;
                this.f47433i = f3Var;
                this.f47434j = i10;
                this.f47435k = fVar;
                this.f47436l = map;
                this.f47437m = map2;
                this.f47438n = activity;
                this.f47439o = file;
                this.f47440p = str;
                this.f47441q = str2;
                this.f47442r = str3;
                this.f47443s = z10;
            }

            @Override // jk.p
            /* renamed from: b */
            public final Object invoke(g0 g0Var, bk.e<? super e0> eVar) {
                return ((a) create(g0Var, eVar)).invokeSuspend(e0.f54843a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final bk.e<e0> create(Object obj, bk.e<?> eVar) {
                return new a(this.f47431g, this.f47432h, this.f47433i, this.f47434j, this.f47435k, this.f47436l, this.f47437m, this.f47438n, this.f47439o, this.f47440p, this.f47441q, this.f47442r, this.f47443s, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object f10;
                f10 = ck.c.f();
                int i10 = this.f47430f;
                if (i10 != 0) {
                    if (i10 == 1) {
                        q.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    q.b(obj);
                    b bVar = this.f47431g;
                    w2 w2Var = this.f47432h;
                    f3 f3Var = this.f47433i;
                    int i11 = this.f47434j;
                    com.google.gson.f fVar = this.f47435k;
                    r.d(fVar);
                    bVar.V(w2Var, f3Var, i11, fVar, this.f47436l, this.f47437m, this.f47438n);
                    this.f47431g.l(this.f47433i, this.f47432h);
                    z1 c10 = u0.c();
                    C0607a c0607a = new C0607a(this.f47431g, this.f47438n, this.f47439o, this.f47440p, this.f47441q, this.f47442r, this.f47443s, null);
                    this.f47430f = 1;
                    if (sk.g.g(c10, c0607a, this) == f10) {
                        return f10;
                    }
                }
                return e0.f54843a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(w2 w2Var, f3 f3Var, int i10, com.google.gson.f fVar, Map<String, byte[]> map, Map<String, String> map2, Activity activity, File file, String str, String str2, String str3, boolean z10, bk.e<? super c> eVar) {
            super(2, eVar);
            b.this = r1;
            this.f47418h = w2Var;
            this.f47419i = f3Var;
            this.f47420j = i10;
            this.f47421k = fVar;
            this.f47422l = map;
            this.f47423m = map2;
            this.f47424n = activity;
            this.f47425o = file;
            this.f47426p = str;
            this.f47427q = str2;
            this.f47428r = str3;
            this.f47429s = z10;
        }

        @Override // jk.p
        /* renamed from: b */
        public final Object invoke(g0 g0Var, bk.e<? super e0> eVar) {
            return ((c) create(g0Var, eVar)).invokeSuspend(e0.f54843a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final bk.e<e0> create(Object obj, bk.e<?> eVar) {
            return new c(this.f47418h, this.f47419i, this.f47420j, this.f47421k, this.f47422l, this.f47423m, this.f47424n, this.f47425o, this.f47426p, this.f47427q, this.f47428r, this.f47429s, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object f10;
            f10 = ck.c.f();
            int i10 = this.f47416f;
            if (i10 != 0) {
                if (i10 == 1) {
                    q.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                q.b(obj);
                d0 b10 = u0.b();
                a aVar = new a(b.this, this.f47418h, this.f47419i, this.f47420j, this.f47421k, this.f47422l, this.f47423m, this.f47424n, this.f47425o, this.f47426p, this.f47427q, this.f47428r, this.f47429s, null);
                this.f47416f = 1;
                if (sk.g.g(b10, aVar, this) == f10) {
                    return f10;
                }
            }
            return e0.f54843a;
        }
    }

    /* compiled from: ModifyPdf.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.cv.lufick.pdfeditor.ModifyPdf$replaceImageAsDocumentInSource$1", f = "ModifyPdf.kt", l = {IronSourceError.ERROR_BN_INSTANCE_INIT_TIMEOUT}, m = "invokeSuspend")
    /* loaded from: classes2.dex */
    public static final class d extends kotlin.coroutines.jvm.internal.l implements p<g0, bk.e<? super e0>, Object> {

        /* renamed from: f */
        int f47452f;

        /* renamed from: g */
        final /* synthetic */ ArrayList<File> f47453g;

        /* renamed from: h */
        final /* synthetic */ ArrayList<String> f47454h;

        /* renamed from: i */
        final /* synthetic */ WEditorActivity f47455i;

        /* renamed from: j */
        final /* synthetic */ String f47456j;

        /* compiled from: ModifyPdf.kt */
        @kotlin.coroutines.jvm.internal.f(c = "com.cv.lufick.pdfeditor.ModifyPdf$replaceImageAsDocumentInSource$1$1", f = "ModifyPdf.kt", l = {}, m = "invokeSuspend")
        /* loaded from: classes2.dex */
        public static final class a extends kotlin.coroutines.jvm.internal.l implements p<g0, bk.e<? super e0>, Object> {

            /* renamed from: f */
            int f47457f;

            /* renamed from: g */
            final /* synthetic */ WEditorActivity f47458g;

            /* renamed from: h */
            final /* synthetic */ kotlin.jvm.internal.e0 f47459h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(WEditorActivity wEditorActivity, kotlin.jvm.internal.e0 e0Var, bk.e<? super a> eVar) {
                super(2, eVar);
                this.f47458g = wEditorActivity;
                this.f47459h = e0Var;
            }

            @Override // jk.p
            /* renamed from: b */
            public final Object invoke(g0 g0Var, bk.e<? super e0> eVar) {
                return ((a) create(g0Var, eVar)).invokeSuspend(e0.f54843a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final bk.e<e0> create(Object obj, bk.e<?> eVar) {
                return new a(this.f47458g, this.f47459h, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                ck.c.f();
                if (this.f47457f == 0) {
                    q.b(obj);
                    n.f47504a.q(this.f47458g.f0(), this.f47459h.f48046a);
                    return e0.f54843a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* compiled from: ModifyPdf.kt */
        @kotlin.coroutines.jvm.internal.f(c = "com.cv.lufick.pdfeditor.ModifyPdf$replaceImageAsDocumentInSource$1$2", f = "ModifyPdf.kt", l = {}, m = "invokeSuspend")
        /* renamed from: k8.b$d$b */
        /* loaded from: classes2.dex */
        public static final class C0608b extends kotlin.coroutines.jvm.internal.l implements p<g0, bk.e<? super e0>, Object> {

            /* renamed from: f */
            int f47460f;

            /* renamed from: g */
            final /* synthetic */ WEditorActivity f47461g;

            /* renamed from: h */
            final /* synthetic */ com.cv.lufick.common.model.q f47462h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0608b(WEditorActivity wEditorActivity, com.cv.lufick.common.model.q qVar, bk.e<? super C0608b> eVar) {
                super(2, eVar);
                this.f47461g = wEditorActivity;
                this.f47462h = qVar;
            }

            @Override // jk.p
            /* renamed from: b */
            public final Object invoke(g0 g0Var, bk.e<? super e0> eVar) {
                return ((C0608b) create(g0Var, eVar)).invokeSuspend(e0.f54843a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final bk.e<e0> create(Object obj, bk.e<?> eVar) {
                return new C0608b(this.f47461g, this.f47462h, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                ck.c.f();
                if (this.f47460f == 0) {
                    q.b(obj);
                    n nVar = n.f47504a;
                    nVar.q(this.f47461g.f0(), 100);
                    nVar.m(this.f47461g.f0(), true);
                    nVar.o(this.f47461g.f0());
                    a1.a(this.f47462h.A());
                    to.c.d().p(new r0());
                    to.c.d().p(new u());
                    return e0.f54843a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(ArrayList<File> arrayList, ArrayList<String> arrayList2, WEditorActivity wEditorActivity, String str, bk.e<? super d> eVar) {
            super(2, eVar);
            this.f47453g = arrayList;
            this.f47454h = arrayList2;
            this.f47455i = wEditorActivity;
            this.f47456j = str;
        }

        @Override // jk.p
        /* renamed from: b */
        public final Object invoke(g0 g0Var, bk.e<? super e0> eVar) {
            return ((d) create(g0Var, eVar)).invokeSuspend(e0.f54843a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final bk.e<e0> create(Object obj, bk.e<?> eVar) {
            return new d(this.f47453g, this.f47454h, this.f47455i, this.f47456j, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object f10;
            boolean Q;
            String G;
            String G2;
            String G3;
            f10 = ck.c.f();
            int i10 = this.f47452f;
            if (i10 != 0) {
                if (i10 == 1) {
                    q.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                q.b(obj);
                kotlin.jvm.internal.e0 e0Var = new kotlin.jvm.internal.e0();
                e0Var.f48046a = 80;
                int size = this.f47453g.size();
                int i11 = 0;
                while (i11 < size) {
                    String str = this.f47454h.get(i11);
                    r.f(str, "get(...)");
                    String str2 = str;
                    File file = this.f47453g.get(i11);
                    r.f(file, "get(...)");
                    File file2 = file;
                    Q = x.Q(str2, String.valueOf(this.f47455i.Y()), false, 2, null);
                    if (Q) {
                        String name = new File(str2).getName();
                        w4.u(file2, new File(x3.v(this.f47455i), name));
                        r.d(name);
                        G = kotlin.text.u.G(name, String.valueOf(this.f47455i.Y()), "", false, 4, null);
                        G2 = kotlin.text.u.G(G, ".jpg", "", false, 4, null);
                        G3 = kotlin.text.u.G(G2, "_", "", false, 4, null);
                        long parseLong = Long.parseLong(G3);
                        CVDatabaseHandler.c2().i3(parseLong, 0);
                        CVDatabaseHandler.c2().R2(parseLong);
                    } else {
                        long L0 = w4.L0();
                        com.cv.lufick.common.helper.j.b(Uri.fromFile(file2), this.f47455i.Y(), L0);
                        com.cv.lufick.common.helper.j.i("DOCUMENT", this.f47455i.Y(), L0, 1);
                    }
                    CVDatabaseHandler.c2().b3(this.f47455i.Y());
                    file2.delete();
                    i11++;
                    e0Var.f48046a += (i11 * 20) / this.f47453g.size();
                    sk.i.d(androidx.lifecycle.m.a(this.f47455i), u0.c(), null, new a(this.f47455i, e0Var, null), 2, null);
                }
                com.cv.lufick.common.model.q S1 = CVDatabaseHandler.c2().S1(this.f47455i.Y());
                S1.g0(this.f47456j);
                CVDatabaseHandler.c2().Z2(S1);
                com.cv.lufick.common.model.q.A.add(kotlin.coroutines.jvm.internal.b.b(S1.A()));
                z1 c10 = u0.c();
                C0608b c0608b = new C0608b(this.f47455i, S1, null);
                this.f47452f = 1;
                if (sk.g.g(c10, c0608b, this) == f10) {
                    return f10;
                }
            }
            return e0.f54843a;
        }
    }

    /* compiled from: ModifyPdf.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.cv.lufick.pdfeditor.ModifyPdf$saveImagesAsDocumentInHomeScreen$1", f = "ModifyPdf.kt", l = {LevelPlayAdError.ERROR_CODE_LOAD_WHILE_SHOW, 657}, m = "invokeSuspend")
    /* loaded from: classes2.dex */
    public static final class e extends kotlin.coroutines.jvm.internal.l implements p<g0, bk.e<? super e0>, Object> {

        /* renamed from: f */
        int f47463f;

        /* renamed from: g */
        final /* synthetic */ ArrayList<File> f47464g;

        /* renamed from: h */
        final /* synthetic */ String f47465h;

        /* renamed from: i */
        final /* synthetic */ WEditorActivity f47466i;

        /* compiled from: ModifyPdf.kt */
        @kotlin.coroutines.jvm.internal.f(c = "com.cv.lufick.pdfeditor.ModifyPdf$saveImagesAsDocumentInHomeScreen$1$1", f = "ModifyPdf.kt", l = {}, m = "invokeSuspend")
        /* loaded from: classes2.dex */
        public static final class a extends kotlin.coroutines.jvm.internal.l implements p<g0, bk.e<? super e0>, Object> {

            /* renamed from: f */
            int f47467f;

            /* renamed from: g */
            final /* synthetic */ WEditorActivity f47468g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(WEditorActivity wEditorActivity, bk.e<? super a> eVar) {
                super(2, eVar);
                this.f47468g = wEditorActivity;
            }

            @Override // jk.p
            /* renamed from: b */
            public final Object invoke(g0 g0Var, bk.e<? super e0> eVar) {
                return ((a) create(g0Var, eVar)).invokeSuspend(e0.f54843a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final bk.e<e0> create(Object obj, bk.e<?> eVar) {
                return new a(this.f47468g, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                ck.c.f();
                if (this.f47467f == 0) {
                    q.b(obj);
                    n.f47504a.m(this.f47468g.f0(), false);
                    return e0.f54843a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* compiled from: ModifyPdf.kt */
        /* renamed from: k8.b$e$b */
        /* loaded from: classes2.dex */
        public static final class C0609b implements l3 {

            /* renamed from: a */
            final /* synthetic */ kotlin.jvm.internal.e0 f47469a;

            /* renamed from: b */
            final /* synthetic */ kotlin.jvm.internal.e0 f47470b;

            /* renamed from: c */
            final /* synthetic */ WEditorActivity f47471c;

            /* compiled from: ModifyPdf.kt */
            @kotlin.coroutines.jvm.internal.f(c = "com.cv.lufick.pdfeditor.ModifyPdf$saveImagesAsDocumentInHomeScreen$1$2$incrementProgressBG$1", f = "ModifyPdf.kt", l = {}, m = "invokeSuspend")
            /* renamed from: k8.b$e$b$a */
            /* loaded from: classes2.dex */
            static final class a extends kotlin.coroutines.jvm.internal.l implements p<g0, bk.e<? super e0>, Object> {

                /* renamed from: f */
                int f47472f;

                /* renamed from: g */
                final /* synthetic */ WEditorActivity f47473g;

                /* renamed from: h */
                final /* synthetic */ kotlin.jvm.internal.e0 f47474h;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                a(WEditorActivity wEditorActivity, kotlin.jvm.internal.e0 e0Var, bk.e<? super a> eVar) {
                    super(2, eVar);
                    this.f47473g = wEditorActivity;
                    this.f47474h = e0Var;
                }

                @Override // jk.p
                /* renamed from: b */
                public final Object invoke(g0 g0Var, bk.e<? super e0> eVar) {
                    return ((a) create(g0Var, eVar)).invokeSuspend(e0.f54843a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final bk.e<e0> create(Object obj, bk.e<?> eVar) {
                    return new a(this.f47473g, this.f47474h, eVar);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    ck.c.f();
                    if (this.f47472f == 0) {
                        q.b(obj);
                        n.f47504a.q(this.f47473g.f0(), this.f47474h.f48046a);
                        return e0.f54843a;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            C0609b(kotlin.jvm.internal.e0 e0Var, kotlin.jvm.internal.e0 e0Var2, WEditorActivity wEditorActivity) {
                this.f47469a = e0Var;
                this.f47470b = e0Var2;
                this.f47471c = wEditorActivity;
            }

            @Override // com.cv.lufick.common.helper.l3
            public void a(int i10) {
                this.f47470b.f48046a = i10;
            }

            @Override // com.cv.lufick.common.helper.l3
            public void b(int i10, String str, boolean z10) {
                this.f47469a.f48046a += (i10 * 20) / this.f47470b.f48046a;
                sk.i.d(androidx.lifecycle.m.a(this.f47471c), u0.c(), null, new a(this.f47471c, this.f47469a, null), 2, null);
            }
        }

        /* compiled from: ModifyPdf.kt */
        @kotlin.coroutines.jvm.internal.f(c = "com.cv.lufick.pdfeditor.ModifyPdf$saveImagesAsDocumentInHomeScreen$1$3", f = "ModifyPdf.kt", l = {}, m = "invokeSuspend")
        /* loaded from: classes2.dex */
        public static final class c extends kotlin.coroutines.jvm.internal.l implements p<g0, bk.e<? super e0>, Object> {

            /* renamed from: f */
            int f47475f;

            /* renamed from: g */
            final /* synthetic */ WEditorActivity f47476g;

            /* renamed from: h */
            final /* synthetic */ com.cv.lufick.common.model.c f47477h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(WEditorActivity wEditorActivity, com.cv.lufick.common.model.c cVar, bk.e<? super c> eVar) {
                super(2, eVar);
                this.f47476g = wEditorActivity;
                this.f47477h = cVar;
            }

            @Override // jk.p
            /* renamed from: b */
            public final Object invoke(g0 g0Var, bk.e<? super e0> eVar) {
                return ((c) create(g0Var, eVar)).invokeSuspend(e0.f54843a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final bk.e<e0> create(Object obj, bk.e<?> eVar) {
                return new c(this.f47476g, this.f47477h, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                ck.c.f();
                if (this.f47475f == 0) {
                    q.b(obj);
                    n nVar = n.f47504a;
                    nVar.q(this.f47476g.f0(), 100);
                    nVar.m(this.f47476g.f0(), true);
                    nVar.o(this.f47476g.f0());
                    a1.a(this.f47477h.e().A());
                    com.cv.lufick.common.model.q.A.add(kotlin.coroutines.jvm.internal.b.b(this.f47477h.e().A()));
                    to.c.d().p(new r0());
                    to.c.d().p(new u());
                    return e0.f54843a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(ArrayList<File> arrayList, String str, WEditorActivity wEditorActivity, bk.e<? super e> eVar) {
            super(2, eVar);
            this.f47464g = arrayList;
            this.f47465h = str;
            this.f47466i = wEditorActivity;
        }

        @Override // jk.p
        /* renamed from: b */
        public final Object invoke(g0 g0Var, bk.e<? super e0> eVar) {
            return ((e) create(g0Var, eVar)).invokeSuspend(e0.f54843a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final bk.e<e0> create(Object obj, bk.e<?> eVar) {
            return new e(this.f47464g, this.f47465h, this.f47466i, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object f10;
            f10 = ck.c.f();
            int i10 = this.f47463f;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        q.b(obj);
                        return e0.f54843a;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
                return e0.f54843a;
            }
            q.b(obj);
            ArrayList arrayList = new ArrayList();
            Iterator<File> it2 = this.f47464g.iterator();
            r.f(it2, "iterator(...)");
            while (it2.hasNext()) {
                File next = it2.next();
                r.f(next, "next(...)");
                File file = next;
                if (file.exists() && file.length() > 0) {
                    Uri fromFile = Uri.fromFile(file);
                    r.d(fromFile);
                    arrayList.add(fromFile);
                }
            }
            if (arrayList.isEmpty()) {
                z1 c10 = u0.c();
                a aVar = new a(this.f47466i, null);
                this.f47463f = 1;
                if (sk.g.g(c10, aVar, this) == f10) {
                    return f10;
                }
                return e0.f54843a;
            }
            com.cv.lufick.common.model.c cVar = new com.cv.lufick.common.model.c();
            cVar.f13801m = "WEditorActivity";
            cVar.i(null);
            cVar.h(null);
            cVar.f13792d = arrayList;
            cVar.f13804p = this.f47465h;
            kotlin.jvm.internal.e0 e0Var = new kotlin.jvm.internal.e0();
            e0Var.f48046a = 80;
            kotlin.jvm.internal.e0 e0Var2 = new kotlin.jvm.internal.e0();
            WEditorActivity wEditorActivity = this.f47466i;
            com.cv.lufick.common.helper.j.l(wEditorActivity, cVar, new C0609b(e0Var, e0Var2, wEditorActivity));
            Iterator<File> it3 = this.f47464g.iterator();
            r.f(it3, "iterator(...)");
            while (it3.hasNext()) {
                File next2 = it3.next();
                r.f(next2, "next(...)");
                next2.delete();
            }
            z1 c11 = u0.c();
            c cVar2 = new c(this.f47466i, cVar, null);
            this.f47463f = 2;
            if (sk.g.g(c11, cVar2, this) == f10) {
                return f10;
            }
            return e0.f54843a;
        }
    }

    /* compiled from: ModifyPdf.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.cv.lufick.pdfeditor.ModifyPdf$savePdfDocumentToInApp$1", f = "ModifyPdf.kt", l = {1560}, m = "invokeSuspend")
    /* loaded from: classes2.dex */
    public static final class f extends kotlin.coroutines.jvm.internal.l implements p<g0, bk.e<? super e0>, Object> {

        /* renamed from: f */
        int f47478f;

        /* renamed from: g */
        final /* synthetic */ WEditorActivity f47479g;

        /* renamed from: h */
        final /* synthetic */ boolean f47480h;

        /* renamed from: i */
        final /* synthetic */ File f47481i;

        /* renamed from: j */
        final /* synthetic */ long f47482j;

        /* compiled from: ModifyPdf.kt */
        @kotlin.coroutines.jvm.internal.f(c = "com.cv.lufick.pdfeditor.ModifyPdf$savePdfDocumentToInApp$1$1", f = "ModifyPdf.kt", l = {}, m = "invokeSuspend")
        /* loaded from: classes2.dex */
        public static final class a extends kotlin.coroutines.jvm.internal.l implements p<g0, bk.e<? super e0>, Object> {

            /* renamed from: f */
            int f47483f;

            /* renamed from: g */
            final /* synthetic */ WEditorActivity f47484g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(WEditorActivity wEditorActivity, bk.e<? super a> eVar) {
                super(2, eVar);
                this.f47484g = wEditorActivity;
            }

            @Override // jk.p
            /* renamed from: b */
            public final Object invoke(g0 g0Var, bk.e<? super e0> eVar) {
                return ((a) create(g0Var, eVar)).invokeSuspend(e0.f54843a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final bk.e<e0> create(Object obj, bk.e<?> eVar) {
                return new a(this.f47484g, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                ck.c.f();
                if (this.f47483f == 0) {
                    q.b(obj);
                    to.c.d().p("Refresh");
                    to.c.d().p(new r0());
                    to.c.d().p(new u());
                    n nVar = n.f47504a;
                    nVar.m(this.f47484g.f0(), true);
                    nVar.o(this.f47484g.f0());
                    Toast.makeText(this.f47484g, "Document Saved Successfully", 0).show();
                    return e0.f54843a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(WEditorActivity wEditorActivity, boolean z10, File file, long j10, bk.e<? super f> eVar) {
            super(2, eVar);
            this.f47479g = wEditorActivity;
            this.f47480h = z10;
            this.f47481i = file;
            this.f47482j = j10;
        }

        @Override // jk.p
        /* renamed from: b */
        public final Object invoke(g0 g0Var, bk.e<? super e0> eVar) {
            return ((f) create(g0Var, eVar)).invokeSuspend(e0.f54843a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final bk.e<e0> create(Object obj, bk.e<?> eVar) {
            return new f(this.f47479g, this.f47480h, this.f47481i, this.f47482j, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object f10;
            f10 = ck.c.f();
            int i10 = this.f47478f;
            if (i10 != 0) {
                if (i10 == 1) {
                    q.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                q.b(obj);
                com.cv.lufick.common.model.q S1 = CVDatabaseHandler.c2().S1(this.f47479g.Y());
                if (S1 != null && this.f47480h) {
                    File h10 = S1.h(this.f47479g);
                    if (h10 != null && this.f47481i.exists() && this.f47481i.length() > 0) {
                        w4.u(this.f47481i, h10);
                        S1.Q(l4.i.i(h10));
                        com.cv.lufick.common.model.q.A.add(kotlin.coroutines.jvm.internal.b.b(S1.A()));
                        CVDatabaseHandler.c2().c3(S1, false);
                    }
                } else {
                    long L0 = w4.L0();
                    File o10 = x3.o(this.f47479g);
                    File file = new File(o10, L0 + ".pdf");
                    w4.u(this.f47481i, file);
                    p0.d(this.f47482j, new m4.a(file, this.f47481i.getName(), L0));
                    kotlin.coroutines.jvm.internal.b.a(com.cv.lufick.common.model.q.A.add(kotlin.coroutines.jvm.internal.b.b(L0)));
                }
                z1 c10 = u0.c();
                a aVar = new a(this.f47479g, null);
                this.f47478f = 1;
                if (sk.g.g(c10, aVar, this) == f10) {
                    return f10;
                }
            }
            return e0.f54843a;
        }
    }

    /* compiled from: ModifyPdf.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.cv.lufick.pdfeditor.ModifyPdf$shareSaveImageList$2", f = "ModifyPdf.kt", l = {559}, m = "invokeSuspend")
    /* loaded from: classes2.dex */
    public static final class g extends kotlin.coroutines.jvm.internal.l implements p<g0, bk.e<? super e0>, Object> {

        /* renamed from: f */
        int f47485f;

        /* renamed from: g */
        final /* synthetic */ WEditorActivity f47486g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(WEditorActivity wEditorActivity, bk.e<? super g> eVar) {
            super(2, eVar);
            this.f47486g = wEditorActivity;
        }

        @Override // jk.p
        /* renamed from: b */
        public final Object invoke(g0 g0Var, bk.e<? super e0> eVar) {
            return ((g) create(g0Var, eVar)).invokeSuspend(e0.f54843a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final bk.e<e0> create(Object obj, bk.e<?> eVar) {
            return new g(this.f47486g, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object f10;
            f10 = ck.c.f();
            int i10 = this.f47485f;
            if (i10 != 0) {
                if (i10 == 1) {
                    q.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                q.b(obj);
                this.f47485f = 1;
                if (sk.p0.a(1000L, this) == f10) {
                    return f10;
                }
            }
            n nVar = n.f47504a;
            nVar.q(this.f47486g.f0(), 100);
            nVar.m(this.f47486g.f0(), false);
            return e0.f54843a;
        }
    }

    private final float A(com.google.gson.k kVar) {
        if (kVar != null && kVar.v("strokeWidth")) {
            com.google.gson.i s10 = kVar.s("strokeWidth");
            r.d(s10);
            return s10.d();
        }
        return 0.0f;
    }

    private final int B(String str) {
        String upperCase = str.toUpperCase(Locale.ROOT);
        r.f(upperCase, "toUpperCase(...)");
        switch (upperCase.hashCode()) {
            case -531499408:
                if (!upperCase.equals("JUSTIFY")) {
                    return 0;
                }
                return 3;
            case 2332679:
                upperCase.equals("LEFT");
                return 0;
            case 77974012:
                if (!upperCase.equals("RIGHT")) {
                    return 0;
                }
                return 2;
            case 1984282709:
                if (!upperCase.equals("CENTER")) {
                    return 0;
                }
                return 1;
            default:
                return 0;
        }
    }

    private final float C(com.google.gson.k kVar) {
        return kVar.s("top").d();
    }

    private final float D(com.google.gson.k kVar) {
        return kVar.s("width").d();
    }

    private final int E(char c10) {
        boolean z10;
        int i10;
        boolean z11 = true;
        if ('0' <= c10 && c10 < ':') {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return c10 - '0';
        }
        if ('a' > c10 || c10 >= '{') {
            z11 = false;
        }
        if (z11) {
            i10 = c10 - 'a';
        } else {
            i10 = c10 - 'A';
        }
        return i10 + 10;
    }

    private final void F(int i10, w2 w2Var, String str, com.google.gson.f fVar, f3 f3Var) {
        float f10;
        if (i10 > w2Var.C0()) {
            int C0 = w2Var.C0() + 1;
            int C02 = i10 - w2Var.C0();
            for (int i11 = 0; i11 < C02; i11++) {
                float H = w2Var.a1(1).H();
                float y10 = w2Var.a1(1).y();
                Log.d("TAG_TEST_FETCH_JSON", "modifyAndSavePdf: width : " + H + " height: " + y10);
                int i12 = C0 + (-1);
                if (!TextUtils.isEmpty(str)) {
                    int size = fVar.size();
                    for (int i13 = 0; i13 < size; i13++) {
                        com.google.gson.i q10 = fVar.q(i13);
                        if (q10.m() && q10.g().s("pdfPageNo").e() == C0) {
                            i12 = i13;
                        }
                    }
                }
                com.google.gson.i q11 = fVar.q(i12);
                if (q11.m()) {
                    com.google.gson.i s10 = q11.g().s("pdfRenderScale");
                    if (s10 != null) {
                        f10 = s10.d();
                    } else {
                        f10 = 1.0f;
                    }
                    com.google.gson.i s11 = q11.g().s("width");
                    if (s11 != null && s11.n()) {
                        H = s11.d() / f10;
                    }
                    com.google.gson.i s12 = q11.g().s("height");
                    if (s12 != null && s12.n()) {
                        y10 = s12.d() / f10;
                    }
                }
                Log.d("TAG_TEST_FETCH_JSON", "modifyAndSavePdf: width2 : " + H + " height2: " + y10);
                f3Var.d(C0, new com.lowagie.text.e0(H, y10));
                C0++;
            }
        }
    }

    private final boolean G(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        if (f10 >= f14 && f12 <= f16 && f11 >= f15 && f13 <= f17) {
            return true;
        }
        return false;
    }

    private final boolean H(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        if (f14 <= f12 && f16 >= f10 && f15 <= f13 && f17 >= f11) {
            return true;
        }
        return false;
    }

    private final void I(Activity activity, String str, String str2, String str3, String str4, boolean z10, String str5, boolean z11) {
        w2 w2Var;
        File file;
        int b10;
        try {
            com.google.gson.k g10 = com.google.gson.l.d(str2).g();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            r.d(g10);
            O(g10, linkedHashMap, linkedHashMap2);
            File H = x3.H(activity);
            File file2 = new File(H.getPath() + "/savedPDF");
            if ((!file2.exists()) && !file2.mkdirs()) {
                file2 = null;
            }
            if (TextUtils.isEmpty(str)) {
                o<Float, Float> Q = Q(g10, 1000.0f, 1400.0f);
                float floatValue = Q.c().floatValue();
                float floatValue2 = Q.d().floatValue();
                r.d(file2);
                File file3 = new File(file2.getAbsolutePath(), str3 + ".pdf");
                String absolutePath = file3.getAbsolutePath();
                r.f(absolutePath, "getAbsolutePath(...)");
                String n10 = n(absolutePath, floatValue2, floatValue);
                if (TextUtils.isEmpty(n10)) {
                    return;
                }
                w2Var = new w2(new FileInputStream(n10));
                file = file3;
            } else {
                w2 w2Var2 = new w2(new FileInputStream(str));
                r.d(file2);
                w2Var = w2Var2;
                file = new File(file2.getAbsolutePath(), str3 + ".pdf");
            }
            f3 f3Var = new f3(w2Var, new FileOutputStream(file.getPath()));
            com.google.gson.f t10 = g10.t("pages");
            int size = t10.size();
            r.d(t10);
            F(size, w2Var, str, t10, f3Var);
            if (!TextUtils.isEmpty(str)) {
                b10 = ok.g.b(size, w2Var.C0());
                List<Integer> r10 = r(b10, size, t10, z10);
                for (Integer num : r10) {
                    int intValue = num.intValue();
                    if (intValue > w2Var.C0()) {
                        F(intValue, w2Var, str, t10, f3Var);
                        r10 = r10;
                    }
                }
                w2Var.j2(r10);
            }
            r.e(activity, "null cannot be cast to non-null type com.cv.lufick.pdfeditor.WEditorActivity");
            sk.i.d(androidx.lifecycle.m.a((WEditorActivity) activity), null, null, new c(w2Var, f3Var, size, t10, linkedHashMap, linkedHashMap2, activity, file, str3, str4, str5, z11, null), 3, null);
        } catch (Throwable th2) {
            o6.a.h(th2);
        }
    }

    private final void K(WEditorActivity wEditorActivity, ArrayList<File> arrayList, ArrayList<String> arrayList2, String str) {
        sk.i.d(androidx.lifecycle.m.a(wEditorActivity), u0.b(), null, new d(arrayList, arrayList2, wEditorActivity, str, null), 2, null);
    }

    private final void L(WEditorActivity wEditorActivity, ArrayList<File> arrayList, String str) {
        sk.i.d(androidx.lifecycle.m.a(wEditorActivity), u0.b(), null, new e(arrayList, str, wEditorActivity, null), 2, null);
    }

    private final void M(File file, WEditorActivity wEditorActivity, long j10, boolean z10) {
        sk.i.d(androidx.lifecycle.m.a(wEditorActivity), u0.b(), null, new f(wEditorActivity, z10, file, j10, null), 2, null);
    }

    public final void N(WEditorActivity wEditorActivity, File file, String str, String str2, String str3, boolean z10) {
        n nVar = n.f47504a;
        nVar.q(wEditorActivity.f0(), 100);
        if (r.b(str2, "SAVE")) {
            if (r.b(str3, "MODIFY IN APP")) {
                M(file, wEditorActivity, 0L, z10);
                return;
            }
            try {
                wEditorActivity.n0(file.getPath());
                Intent intent = new Intent("android.intent.action.CREATE_DOCUMENT");
                intent.addCategory("android.intent.category.OPENABLE");
                intent.setType("application/pdf");
                intent.putExtra("android.intent.extra.TITLE", str + ".pdf");
                wEditorActivity.startActivityForResult(intent, 444);
                e0 e0Var = e0.f54843a;
                return;
            } catch (Exception e10) {
                o6.a.h(e10);
                return;
            }
        }
        o4.r(file.getPath(), wEditorActivity, str);
        wEditorActivity.r0(System.currentTimeMillis());
        nVar.m(wEditorActivity.f0(), false);
    }

    private final void O(com.google.gson.k kVar, Map<String, byte[]> map, Map<String, String> map2) {
        com.google.gson.i s10 = kVar.s("fontsData");
        if (s10.m()) {
            com.google.gson.k g10 = s10.g();
            Set<String> w10 = g10.w();
            r.f(w10, "keySet(...)");
            for (String str : w10) {
                if (g10.s(str).m()) {
                    com.google.gson.k g11 = g10.s(str).g();
                    byte[] bArr = new byte[g11.w().size()];
                    Set<String> w11 = g11.w();
                    r.f(w11, "keySet(...)");
                    for (String str2 : w11) {
                        r.d(str2);
                        bArr[Integer.parseInt(str2)] = g11.s(str2).c();
                    }
                    map.put(str, bArr);
                } else {
                    map2.put(str, g10.s(str).j());
                }
            }
        }
    }

    private final void P(float f10, w0 w0Var) {
        p1 p1Var = new p1();
        p1Var.I(f10);
        p1Var.J(f10);
        w0Var.v0(p1Var);
    }

    private final o<Float, Float> Q(com.google.gson.k kVar, float f10, float f11) {
        com.google.gson.i q10 = kVar.t("pages").q(0);
        if (q10.m()) {
            com.google.gson.i s10 = q10.g().s("width");
            if (s10 != null && s10.n()) {
                f10 = s10.d();
            }
            com.google.gson.i s11 = q10.g().s("height");
            if (s11 != null && s11.n()) {
                f11 = s11.d();
            }
        }
        return new o<>(Float.valueOf(f11), Float.valueOf(f10));
    }

    private final void R(WEditorActivity wEditorActivity, String str, String str2, String str3, String str4, String str5, String str6, boolean z10) {
        com.google.gson.i s10;
        boolean z11;
        ArrayList<File> arrayList = new ArrayList<>();
        ArrayList<String> arrayList2 = new ArrayList<>();
        com.google.gson.i d10 = com.google.gson.l.d(str);
        if (d10.k() && d10.f().size() > 0) {
            int size = d10.f().size();
            for (int i10 = 0; i10 < size; i10++) {
                com.google.gson.i q10 = d10.f().q(i10);
                if (q10 != null && q10.m() && (s10 = q10.g().s(uc.c.f27944b)) != null && s10.n()) {
                    String j10 = s10.j();
                    r.d(j10);
                    if (j10.length() == 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (!z11) {
                        File file = new File(x3.H(wEditorActivity), j10);
                        if (file.exists()) {
                            arrayList.add(file);
                            com.google.gson.i s11 = q10.g().s("srcPath");
                            if (s11 != null && s11.n()) {
                                arrayList2.add(s11.j());
                            } else {
                                arrayList2.add("");
                            }
                        }
                    }
                }
            }
        }
        if (r.b(str4, "IMAGE_PDF") && r.b(str3, "PDF_STANDARD")) {
            o(wEditorActivity, arrayList, str2, str5, str6, z10);
        } else if (r.b(str6, "MODIFY IN APP")) {
            if (z10) {
                K(wEditorActivity, arrayList, arrayList2, str2);
            } else {
                L(wEditorActivity, arrayList, str2);
            }
        } else if (r.b(str5, "SAVE")) {
            wEditorActivity.d0().q(new k8.a(this, wEditorActivity, arrayList));
        } else {
            SuccessInfoModel successInfoModel = new SuccessInfoModel(q3.e(R.string.shared_successfully));
            successInfoModel.setFileName(q3.e(R.string.share));
            o4.p(wEditorActivity, arrayList, null, successInfoModel, false);
            wEditorActivity.r0(System.currentTimeMillis());
            r.e(wEditorActivity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            sk.i.d(androidx.lifecycle.m.a(wEditorActivity), null, null, new g(wEditorActivity, null), 3, null);
        }
    }

    public static final void S(b bVar, WEditorActivity wEditorActivity, ArrayList arrayList, b0 b0Var) {
        Uri pickedUri = b0Var.f13790a;
        r.f(pickedUri, "pickedUri");
        bVar.m(wEditorActivity, arrayList, pickedUri);
    }

    private final void T(w0 w0Var, int i10, com.lowagie.text.d0 d0Var, float f10, float f11, float f12, int i11, int i12, float f13, float f14, float f15, float f16, float f17, float f18) {
        int i13 = i10;
        if (i13 != 0 && i13 != 1 && i13 != 2) {
            i13 = 0;
        }
        w0Var.m0();
        com.lowagie.text.pdf.l lVar = new com.lowagie.text.pdf.l(w0Var);
        double d10 = (f12 * 3.141592653589793d) / 180.0d;
        float cos = (float) Math.cos(d10);
        float sin = (float) Math.sin(d10);
        w0Var.y(cos, sin, -sin, cos, f10, f11);
        float f19 = 1.13f * f17;
        float f20 = f19 * f16;
        float f21 = ((f19 * 0.222f) + (f20 - f19)) * f18;
        lVar.b(d0Var);
        lVar.C(f20 * f18);
        lVar.t(i13);
        float f22 = 2;
        lVar.G((-f13) / f22, ((-f14) / f22) - f21, (f13 / f22) + (f13 * 0.07f), (f14 / f22) + f21);
        lVar.u(i12);
        lVar.F(i11);
        try {
            lVar.o();
            w0Var.h0();
        } catch (DocumentException e10) {
            throw new ExceptionConverter(e10);
        }
    }

    public final void V(w2 w2Var, f3 f3Var, int i10, com.google.gson.f fVar, Map<String, byte[]> map, Map<String, String> map2, Activity activity) {
        com.google.gson.i q10;
        int C0 = w2Var.C0();
        if (1 <= C0) {
            int i11 = 1;
            while (true) {
                w0 b10 = f3Var.b(i11);
                if (i11 <= i10 && (q10 = fVar.q(i11 - 1)) != null) {
                    float d10 = q10.g().s("pdfRenderScale").d();
                    float f10 = d10 * 1.0f;
                    double d11 = 1 / d10;
                    b10.c1(uj.a.b(d11, d11));
                    com.google.gson.i s10 = q10.g().s("json");
                    if (s10 != null) {
                        com.google.gson.k g10 = com.google.gson.l.d(s10.j()).g();
                        r.d(g10);
                        r.d(b10);
                        e(g10, b10, w2Var, i11, f10);
                        com.google.gson.i s11 = g10.s("objects");
                        if (s11 != null) {
                            g(s11, b10, w2Var, i11, f10, map, map2, activity);
                        }
                    }
                }
                return;
                i11++;
            }
        }
    }

    private final void e(com.google.gson.k kVar, w0 w0Var, w2 w2Var, int i10, float f10) {
        String l10;
        com.google.gson.i s10 = kVar.s("backgroundImage");
        com.google.gson.i s11 = kVar.s("background");
        if (s10 != null && s10.m()) {
            String iVar = s10.g().toString();
            r.f(iVar, "toString(...)");
            f(w0Var, w2Var, i10, iVar, f10);
        } else if (s11 != null && s11.n()) {
            String j10 = s11.j();
            float H = w2Var.a1(i10).H();
            float y10 = w2Var.a1(i10).y();
            l10 = kotlin.text.n.l("{\"fill\": \"" + j10 + "\", \"left\": 0, \"top\": 0,\"height\": " + y10 + ",\"width\": " + H + '}', null, 1, null);
            String iVar2 = com.google.gson.l.d(l10).g().toString();
            r.f(iVar2, "toString(...)");
            h(w0Var, w2Var, iVar2, i10, f10);
        }
    }

    private final void f(w0 w0Var, w2 w2Var, int i10, String str, float f10) {
        com.google.gson.k kVar;
        float u10;
        float u11;
        float u12;
        float u13;
        float f11;
        float f12;
        com.google.gson.i s10;
        com.google.gson.i s11;
        com.google.gson.i s12;
        com.google.gson.i s13;
        try {
            com.google.gson.k g10 = com.google.gson.l.d(str).g();
            float u14 = u("scaleX", g10);
            float u15 = u("scaleY", g10);
            com.google.gson.i s14 = g10.s("boundingRect");
            if (s14 != null) {
                kVar = s14.g();
            } else {
                kVar = null;
            }
            if (kVar != null && (s13 = kVar.s("width")) != null) {
                u10 = s13.d();
            } else {
                u10 = u("width", g10) * u14;
            }
            if (kVar != null && (s12 = kVar.s("height")) != null) {
                u11 = s12.d();
            } else {
                u11 = u("height", g10) * u15;
            }
            com.google.gson.i s15 = g10.s("shadow");
            if (kVar != null && (s11 = kVar.s("left")) != null) {
                u12 = s11.d();
            } else {
                u12 = u("left", g10);
            }
            if (kVar != null && (s10 = kVar.s("top")) != null) {
                u13 = s10.d();
            } else {
                u13 = u("top", g10);
            }
            float y10 = ((w2Var.a1(i10).y() * f10) - u13) - u11;
            com.lowagie.text.o c10 = jf.a.c(w4.s0(g10.s("createdImagePath").j()), null, false);
            if (!s15.l() && s15.m()) {
                com.google.gson.k g11 = s15.g();
                com.google.gson.i s16 = g11.s("offsetY");
                if (s16 != null) {
                    f11 = s16.d();
                } else {
                    f11 = 0.0f;
                }
                float f13 = f11 * u15;
                com.google.gson.i s17 = g11.s("offsetX");
                if (s17 != null) {
                    f12 = s17.d();
                } else {
                    f12 = 0.0f;
                }
                float f14 = f12 * u14;
                if (f14 < 0.0f) {
                    u10 -= f14 * 2.0f;
                    u12 += f14;
                } else {
                    u10 += f14 * 2.0f;
                    u12 -= f14;
                }
                if (f13 < 0.0f) {
                    u11 -= 2.0f * f13;
                    y10 += f13;
                } else {
                    u11 += 2.0f * f13;
                    y10 -= f13;
                }
            }
            c10.U0(u10, u11);
            c10.V0(u12, y10);
            w0Var.f(c10);
        } catch (Throwable unused) {
        }
    }

    private final void g(com.google.gson.i iVar, w0 w0Var, w2 w2Var, int i10, float f10, Map<String, byte[]> map, Map<String, String> map2, Activity activity) {
        com.google.gson.f f11 = iVar.f();
        int size = f11.size();
        for (int i11 = 0; i11 < size; i11++) {
            com.google.gson.k g10 = f11.q(i11).g();
            if (g10.v("createdImagePath")) {
                String iVar2 = g10.toString();
                r.f(iVar2, "toString(...)");
                f(w0Var, w2Var, i10, iVar2, f10);
            } else {
                com.google.gson.i s10 = g10.s("type");
                if (s10 != null) {
                    if (!r.b(s10.j(), "textbox") && !r.b(s10.j(), b9.h.K0)) {
                        String iVar3 = g10.toString();
                        r.f(iVar3, "toString(...)");
                        f(w0Var, w2Var, i10, iVar3, f10);
                    } else {
                        String j10 = g10.s("fontFamily").j();
                        if (map.containsKey(j10) && !r.b(j10, "Lato")) {
                            byte[] bArr = map.get(j10);
                            if (bArr != null) {
                                String iVar4 = g10.toString();
                                r.f(iVar4, "toString(...)");
                                i(activity, bArr, iVar4, w0Var, w2Var, i10, f10);
                            }
                        } else if ((!map2.isEmpty()) && !r.b(j10, "Lato") && !r.b(map2.get(j10), "FONTS_AVAILABLE_IN_WEB")) {
                            String str = map2.get(j10);
                            if (str != null) {
                                String iVar5 = g10.toString();
                                r.f(iVar5, "toString(...)");
                                j(activity, w0Var, w2Var, i10, iVar5, str, f10);
                            }
                        } else if (r.b(j10, "Lato")) {
                            InputStream open = activity.getAssets().open("www/w_assets/fonts/Lato.ttf");
                            r.f(open, "open(...)");
                            byte[] c10 = hk.a.c(open);
                            String iVar6 = g10.toString();
                            r.f(iVar6, "toString(...)");
                            i(activity, c10, iVar6, w0Var, w2Var, i10, f10);
                        } else {
                            String iVar7 = g10.toString();
                            r.f(iVar7, "toString(...)");
                            i(activity, null, iVar7, w0Var, w2Var, i10, f10);
                        }
                    }
                }
            }
        }
    }

    private final void h(w0 w0Var, w2 w2Var, String str, int i10, float f10) {
        com.google.gson.k g10 = com.google.gson.l.d(str).g();
        float u10 = u("scaleX", g10);
        float u11 = u("scaleY", g10);
        r.d(g10);
        float w10 = w(g10) * u11;
        y(g10);
        C(g10);
        float y10 = y(g10);
        float y11 = (w2Var.a1(i10).y() * f10) - g10.s("top").d();
        float f11 = y11 - w10;
        String j10 = g10.s("fill").j();
        r.d(j10);
        sj.a t10 = t(j10);
        float A = A(g10) * u10;
        float u12 = u("opacity", g10);
        u("angle", g10);
        com.lowagie.text.e0 e0Var = new com.lowagie.text.e0(y10, y11, (D(g10) * u10) + y10, f11);
        e0Var.O(t10);
        e0Var.P(15);
        e0Var.R(A);
        e0Var.Q(z(g10));
        P(u12, w0Var);
        w0Var.a0(e0Var);
    }

    private final void i(Activity activity, byte[] bArr, String str, w0 w0Var, w2 w2Var, int i10, float f10) {
        com.google.gson.k g10 = com.google.gson.l.d(str).g();
        if (g10 == null) {
            return;
        }
        String j10 = g10.s(b9.h.K0).j();
        float u10 = u("scaleX", g10);
        float u11 = u("scaleY", g10);
        float d10 = g10.s("fontSize").d() * u11;
        float u12 = u("left", g10);
        float u13 = u("top", g10);
        String j11 = g10.s("fill").j();
        String j12 = g10.s("fontWeight").j();
        String j13 = g10.s("fontStyle").j();
        boolean b10 = g10.s("linethrough").b();
        boolean b11 = g10.s("underline").b();
        r.d(j11);
        sj.a t10 = t(j11);
        float u14 = u("opacity", g10);
        float u15 = u("angle", g10);
        String j14 = g10.s("textAlign").j();
        float d11 = g10.s("lineHeight").d();
        float D = D(g10) * u10;
        float w10 = w(g10) * u11;
        float d12 = g10.s("fontSize").d();
        a k10 = k(D, w10, u12, u13, -u15);
        float a10 = (float) k10.a();
        float y10 = (w2Var.a1(i10).y() * f10) - ((float) k10.b());
        com.lowagie.text.l v10 = v(bArr, d10, t10);
        if (v10 != null) {
            v10.q(0);
        }
        if (b10 && v10 != null) {
            v10.q(v10.l() + 8);
        }
        if (b11 && v10 != null) {
            v10.q(v10.l() + 4);
        }
        r.d(j12);
        Locale ROOT = Locale.ROOT;
        r.f(ROOT, "ROOT");
        String lowerCase = j12.toLowerCase(ROOT);
        r.f(lowerCase, "toLowerCase(...)");
        if (r.b(lowerCase, "bold") && v10 != null) {
            v10.q(v10.l() + 1);
        }
        r.d(j13);
        r.f(ROOT, "ROOT");
        String lowerCase2 = j13.toLowerCase(ROOT);
        r.f(lowerCase2, "toLowerCase(...)");
        if (r.b(lowerCase2, "italic") && v10 != null) {
            v10.q(v10.l() + 2);
        }
        s sVar = new s();
        if (v10 != null) {
            sVar.a(v10);
        }
        InputStream open = activity.getAssets().open("www/w_assets/fonts/Lato.ttf");
        r.f(open, "open(...)");
        com.lowagie.text.l v11 = v(hk.a.c(open), d10, t10);
        if (v11 != null) {
            v11.q(0);
        }
        if (b10 && v11 != null) {
            v11.q(v11.l() + 8);
        }
        if (b11 && v11 != null) {
            v11.q(v11.l() + 4);
        }
        r.f(ROOT, "ROOT");
        String lowerCase3 = j12.toLowerCase(ROOT);
        r.f(lowerCase3, "toLowerCase(...)");
        if (r.b(lowerCase3, "bold") && v11 != null) {
            v11.q(v11.l() + 1);
        }
        r.f(ROOT, "ROOT");
        String lowerCase4 = j13.toLowerCase(ROOT);
        r.f(lowerCase4, "toLowerCase(...)");
        if (r.b(lowerCase4, "italic") && v11 != null) {
            v11.q(v11.l() + 2);
        }
        sVar.a(v11);
        InputStream open2 = activity.getAssets().open("www/w_assets/fonts/NotoSansDevanagari.ttf");
        r.f(open2, "open(...)");
        com.lowagie.text.l v12 = v(hk.a.c(open2), d10, t10);
        if (v12 != null) {
            v12.q(0);
        }
        if (b10 && v12 != null) {
            v12.q(v12.l() + 8);
        }
        if (b11 && v12 != null) {
            v12.q(v12.l() + 4);
        }
        r.f(ROOT, "ROOT");
        String lowerCase5 = j12.toLowerCase(ROOT);
        r.f(lowerCase5, "toLowerCase(...)");
        if (r.b(lowerCase5, "bold") && v12 != null) {
            v12.q(v12.l() + 1);
        }
        r.f(ROOT, "ROOT");
        String lowerCase6 = j13.toLowerCase(ROOT);
        r.f(lowerCase6, "toLowerCase(...)");
        if (r.b(lowerCase6, "italic") && v12 != null) {
            v12.q(v12.l() + 2);
        }
        sVar.a(v12);
        P(u14, w0Var);
        r.d(j14);
        T(w0Var, B(j14), new c0(sVar.b(j10)), a10, y10, -u15, 1, 0, D, w10, d10, d11, d12, u11);
    }

    private final void j(Activity activity, w0 w0Var, w2 w2Var, int i10, String str, String str2, float f10) {
        File file = new File(x3.r(com.cv.lufick.common.helper.c.d()), new File(str2).getName());
        if (!file.exists()) {
            String path = file.getPath();
            r.f(path, "getPath(...)");
            q(str2, path);
        }
        i(activity, hk.a.c(new FileInputStream(file)), str, w0Var, w2Var, i10, f10);
    }

    private final a k(double d10, double d11, double d12, double d13, double d14) {
        double radians = Math.toRadians(d14);
        double d15 = 2;
        double d16 = d10 / d15;
        double d17 = 1;
        double d18 = d11 / d15;
        return new a((d12 - ((d17 - Math.cos(radians)) * d16)) + (Math.sin(radians) * d18) + d16, ((d13 - (Math.sin(radians) * d16)) - ((d17 - Math.cos(radians)) * d18)) + d18);
    }

    public final void l(f3 f3Var, w2 w2Var) {
        try {
            f3Var.g();
            f3Var.a();
            w2Var.close();
        } catch (Throwable unused) {
        }
    }

    private final String n(String str, float f10, float f11) {
        try {
            e1 e1Var = new e1();
            e1Var.c(new com.lowagie.text.e0(f10, f11));
            e1Var.b1(com.lowagie.text.pdf.q3.X(e1Var, new FileOutputStream(str)));
            e1Var.b();
            e1Var.f(new c0(TokenAuthenticationScheme.SCHEME_DELIMITER));
            e1Var.close();
            return str;
        } catch (Throwable th2) {
            throw o6.a.l(th2);
        }
    }

    private final void o(WEditorActivity wEditorActivity, ArrayList<File> arrayList, String str, String str2, String str3, boolean z10) {
        try {
            File H = x3.H(com.cv.lufick.common.helper.c.d());
            File file = new File(H, str + ".pdf");
            com.lowagie.text.i iVar = new com.lowagie.text.i(b3.c(), 0.0f, 0.0f, 0.0f, 0.0f);
            com.lowagie.text.pdf.q3.X(iVar, new FileOutputStream(file));
            iVar.b();
            Iterator<File> it2 = arrayList.iterator();
            r.f(it2, "iterator(...)");
            while (it2.hasNext()) {
                File next = it2.next();
                r.f(next, "next(...)");
                com.lowagie.text.o p10 = h0.p(new com.lowagie.text.e0(iVar.c0(), iVar.t(), iVar.q0(), iVar.C0()), iVar, com.lowagie.text.o.q0(next.getPath()), wEditorActivity, ScaleTypeOptions.SCALE_TYPE_DEFAULT);
                iVar.d();
                iVar.f(p10);
            }
            iVar.close();
            N(wEditorActivity, file, str, str2, str3, z10);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private final String p(String str) {
        boolean K;
        boolean K2;
        K = kotlin.text.u.K(str, "#", false, 2, null);
        if (!K) {
            K2 = kotlin.text.u.K(str, "rgb", false, 2, null);
            if (!K2) {
                try {
                    sj.a a10 = sj.a.a(str);
                    j0 j0Var = j0.f48060a;
                    String format = String.format("#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(a10.e() & 16777215)}, 1));
                    r.f(format, "format(...)");
                    return format;
                } catch (Throwable unused) {
                    return s(str);
                }
            }
        }
        return str;
    }

    private final void q(String str, String str2) {
        try {
            URL url = new URL(str);
            URLConnection openConnection = url.openConnection();
            r.f(openConnection, "openConnection(...)");
            openConnection.connect();
            BufferedInputStream bufferedInputStream = new BufferedInputStream(url.openStream(), UserMetadata.MAX_INTERNAL_KEY_SIZE);
            FileOutputStream fileOutputStream = new FileOutputStream(str2);
            byte[] bArr = new byte[1024];
            while (true) {
                int read = bufferedInputStream.read(bArr);
                if (read != -1) {
                    fileOutputStream.write(bArr, 0, read);
                } else {
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    bufferedInputStream.close();
                    return;
                }
            }
        } catch (Exception unused) {
        }
    }

    private final List<Integer> r(int i10, int i11, com.google.gson.f fVar, boolean z10) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i12 = 0; i12 < i10; i12++) {
            if (i12 < i11) {
                com.google.gson.i q10 = fVar.q(i12);
                if (q10.m()) {
                    int e10 = q10.g().s("pdfPageNo").e();
                    if (q10.g().s("deleted") != null && q10.g().s("deleted").b()) {
                        arrayList2.add(Integer.valueOf(i12));
                    } else {
                        arrayList.add(Integer.valueOf(e10));
                    }
                }
            } else if (!z10) {
                arrayList.add(Integer.valueOf(i12 + 1));
            }
        }
        int size = arrayList2.size();
        int i13 = 0;
        for (int i14 = 0; i14 < size; i14++) {
            fVar.s(((Number) arrayList2.get(i14)).intValue() - i13);
            i13++;
        }
        return arrayList;
    }

    private final String s(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("black", "#000000");
        hashMap.put("blue", "#2962FF");
        hashMap.put("brown", "#3E2723");
        hashMap.put("cyan", "#00B8D4");
        hashMap.put("gray", "#212121");
        hashMap.put("green", "#00C853");
        hashMap.put("indigo", "#304FFE");
        hashMap.put("orange", "#FF6D00");
        hashMap.put("pink", "#C51162");
        hashMap.put("purple", "#AA00FF");
        hashMap.put("red", "#D50000");
        hashMap.put("teal", "#00BFA5");
        hashMap.put("violet", "#7F00FF");
        hashMap.put("white", "#FFFFFF");
        hashMap.put("yellow", "#FFD600");
        hashMap.put("maroon", "#800000");
        hashMap.put("skyblue", "#87CEEB");
        hashMap.put("grey", "#808080");
        String str2 = (String) hashMap.get(str);
        if (str2 == null) {
            return "#FFFFFF";
        }
        return str2;
    }

    private final float u(String str, com.google.gson.k kVar) {
        com.google.gson.i s10;
        if (kVar != null && kVar.v(str) && (s10 = kVar.s(str)) != null && s10.n()) {
            return s10.d();
        }
        return 1.0f;
    }

    private final com.lowagie.text.l v(byte[] bArr, float f10, sj.a aVar) {
        if (bArr == null) {
            return null;
        }
        return new com.lowagie.text.l(com.lowagie.text.pdf.c.f("myFont" + System.currentTimeMillis() + ".ttf", "Identity-H", true, true, bArr, null), f10, -1, aVar);
    }

    private final float w(com.google.gson.k kVar) {
        return kVar.s("height").d();
    }

    private final String x(String str, com.google.gson.k kVar) {
        if (kVar != null && kVar.v(str) && !TextUtils.isEmpty(kVar.s(str).toString()) && !r.b(kVar.s(str).toString(), "null")) {
            com.google.gson.i s10 = kVar.s(str);
            r.d(s10);
            String j10 = s10.j();
            r.f(j10, "getAsString(...)");
            return j10;
        }
        return "";
    }

    private final float y(com.google.gson.k kVar) {
        return kVar.s("left").d();
    }

    private final sj.a z(com.google.gson.k kVar) {
        String x10 = x("stroke", kVar);
        if (!TextUtils.isEmpty(x10)) {
            return t(x10);
        }
        return t("rgba(0, 0, 0, 0)");
    }

    /* JADX WARN: Code restructure failed: missing block: B:259:0x022e, code lost:
        if (H(r24, r25, r24 + r22, r25 + r23, r18 * r17, r26 * r17, r27 * r17, r28 * r17) == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x0250, code lost:
        if (G(r24, r25, r24 + r22, r25 + r23, r18 * r17, r26 * r17, r27 * r17, r28 * r17) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x0252, code lost:
        r10.G(r0);
        r8 = r0 - 1;
        r19 = r30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String J(java.lang.String r38, java.lang.String r39, java.lang.String r40) {
        /*
            Method dump skipped, instructions count: 783
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k8.b.J(java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    public final void U(Activity activity, String fileURL, String jsonString, String fileType, String pdfType, String saveType, String name, boolean z10, String str, boolean z11) {
        r.g(activity, "activity");
        r.g(fileURL, "fileURL");
        r.g(jsonString, "jsonString");
        r.g(fileType, "fileType");
        r.g(pdfType, "pdfType");
        r.g(saveType, "saveType");
        r.g(name, "name");
        if (r.b(pdfType, "PDF") && r.b(fileType, "PDF_STANDARD")) {
            File H = x3.H(activity);
            File file = new File(H.getPath() + "/savedPDF");
            if ((!file.exists()) && !file.mkdirs()) {
                file = null;
            }
            r.d(file);
            String path = new File(file.getAbsolutePath(), "annot.pdf").getPath();
            r.f(path, "getPath(...)");
            I(activity, J(fileURL, path, jsonString), jsonString, name, saveType, z10, str, z11);
            return;
        }
        R((WEditorActivity) activity, jsonString, name, fileType, pdfType, saveType, str, z11);
    }

    public final void m(Activity activity, ArrayList<File> srcFiles, Uri destFolderUri) {
        String j10;
        r.g(activity, "activity");
        r.g(srcFiles, "srcFiles");
        r.g(destFolderUri, "destFolderUri");
        c1.a f10 = c1.a.f(activity, destFolderUri);
        if (f10 != null && f10.c()) {
            sk.i.d(androidx.lifecycle.m.a((WEditorActivity) activity), u0.b(), null, new C0605b(srcFiles, f10, activity, null), 2, null);
            return;
        }
        j10 = kotlin.text.n.j("\n                Error : Destination folder not found. Please choose new location.\n                Location : " + com.cv.lufick.common.helper.e0.i(destFolderUri.getPath()) + "\n                ");
        throw DSException.f(j10, false);
    }

    public final sj.a t(String color) {
        boolean K;
        boolean K2;
        String G;
        String G2;
        String G3;
        List C0;
        sj.a aVar;
        String G4;
        String G5;
        String G6;
        List C02;
        r.g(color, "color");
        String p10 = p(color);
        K = kotlin.text.u.K(p10, "#", false, 2, null);
        int i10 = LoaderCallbackInterface.INIT_FAILED;
        if (!K) {
            K2 = kotlin.text.u.K(p10, "rgb(", false, 2, null);
            if (K2) {
                G4 = kotlin.text.u.G(p10, "rgb(", "", false, 4, null);
                G5 = kotlin.text.u.G(G4, ")", "", false, 4, null);
                G6 = kotlin.text.u.G(G5, TokenAuthenticationScheme.SCHEME_DELIMITER, "", false, 4, null);
                C02 = x.C0(G6, new String[]{SchemaConstants.SEPARATOR_COMMA}, false, 0, 6, null);
                aVar = new sj.a(Integer.parseInt((String) C02.get(0)), Integer.parseInt((String) C02.get(1)), Integer.parseInt((String) C02.get(2)), (int) LoaderCallbackInterface.INIT_FAILED);
            } else {
                G = kotlin.text.u.G(p10, "rgba(", "", false, 4, null);
                G2 = kotlin.text.u.G(G, ")", "", false, 4, null);
                G3 = kotlin.text.u.G(G2, TokenAuthenticationScheme.SCHEME_DELIMITER, "", false, 4, null);
                C0 = x.C0(G3, new String[]{SchemaConstants.SEPARATOR_COMMA}, false, 0, 6, null);
                aVar = new sj.a(Integer.parseInt((String) C0.get(0)), Integer.parseInt((String) C0.get(1)), Integer.parseInt((String) C0.get(2)), (int) (Float.parseFloat((String) C0.get(3)) * ((float) LoaderCallbackInterface.INIT_FAILED)));
            }
            return aVar;
        }
        String substring = p10.substring(1, p10.length());
        r.f(substring, "substring(...)");
        if (8 == substring.length()) {
            i10 = (E(substring.charAt(0)) * 16) + E(substring.charAt(1));
            substring = substring.substring(2, substring.length());
            r.f(substring, "substring(...)");
        }
        return new sj.a((E(substring.charAt(0)) * 16) + E(substring.charAt(1)), (E(substring.charAt(2)) * 16) + E(substring.charAt(3)), (E(substring.charAt(4)) * 16) + E(substring.charAt(5)), i10);
    }
}
