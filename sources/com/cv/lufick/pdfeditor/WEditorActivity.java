package com.cv.lufick.pdfeditor;

import android.content.Intent;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.WebView;
import android.widget.Toast;
import androidx.lifecycle.m;
import com.cv.docscanner.DocumentSubTypeEnum;
import com.cv.docscanner.R;
import com.cv.docscanner.intents.SavePathDialogFragment;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.enums.DocumentCategoryEnum;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x1;
import com.cv.lufick.common.helper.x3;
import com.cv.lufick.imagepicker.NewGalleryActivity;
import com.inmobi.commons.core.configs.TelemetryConfig;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import g5.e2;
import g5.j8;
import g5.l6;
import g5.z7;
import java.io.File;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import jk.p;
import k8.h;
import k8.k;
import k8.n;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.r;
import kotlin.text.u;
import kotlin.text.x;
import org.json.JSONArray;
import sk.g;
import sk.g0;
import sk.i;
import sk.u0;
import sk.z1;
import xj.e0;
import xj.q;
import yj.s;
import yj.z;
/* compiled from: WEditorActivity.kt */
/* loaded from: classes2.dex */
public final class WEditorActivity extends com.cv.lufick.common.activity.b implements h5.e {

    /* renamed from: a */
    public WebView f15028a;

    /* renamed from: b */
    private k f15029b;

    /* renamed from: c */
    private k8.f f15030c;

    /* renamed from: d */
    private k8.e f15031d;

    /* renamed from: e */
    public j8 f15032e;

    /* renamed from: f */
    private String f15033f = "";

    /* renamed from: g */
    private SelectImage f15034g = SelectImage.IMAGE_FOR_ADD_IN_PAGE;

    /* renamed from: h */
    private long f15035h = -1;

    /* renamed from: i */
    private long f15036i = -1;

    /* compiled from: WEditorActivity.kt */
    /* loaded from: classes2.dex */
    public static final class SelectImage {
        private static final /* synthetic */ dk.a $ENTRIES;
        private static final /* synthetic */ SelectImage[] $VALUES;
        public static final SelectImage IMAGE_FOR_PAGE_CREATION = new SelectImage("IMAGE_FOR_PAGE_CREATION", 0);
        public static final SelectImage IMAGE_FOR_PAGE_ADDITION = new SelectImage("IMAGE_FOR_PAGE_ADDITION", 1);
        public static final SelectImage IMAGE_FOR_ADD_IN_PAGE = new SelectImage("IMAGE_FOR_ADD_IN_PAGE", 2);
        public static final SelectImage IMAGE_FOR_REPLACE_IN_PAGE = new SelectImage("IMAGE_FOR_REPLACE_IN_PAGE", 3);
        public static final SelectImage IMAGE_FOR_ADD_IN_CANVAS_BACKGROUND = new SelectImage("IMAGE_FOR_ADD_IN_CANVAS_BACKGROUND", 4);
        public static final SelectImage IMAGE_FOR_ADD_IN_PATTERN = new SelectImage("IMAGE_FOR_ADD_IN_PATTERN", 5);

        private static final /* synthetic */ SelectImage[] $values() {
            return new SelectImage[]{IMAGE_FOR_PAGE_CREATION, IMAGE_FOR_PAGE_ADDITION, IMAGE_FOR_ADD_IN_PAGE, IMAGE_FOR_REPLACE_IN_PAGE, IMAGE_FOR_ADD_IN_CANVAS_BACKGROUND, IMAGE_FOR_ADD_IN_PATTERN};
        }

        static {
            SelectImage[] $values = $values();
            $VALUES = $values;
            $ENTRIES = dk.b.a($values);
        }

        private SelectImage(String str, int i10) {
            super(str, i10);
        }

        public static dk.a<SelectImage> getEntries() {
            return $ENTRIES;
        }

        public static SelectImage valueOf(String str) {
            return (SelectImage) Enum.valueOf(SelectImage.class, str);
        }

        public static SelectImage[] values() {
            return (SelectImage[]) $VALUES.clone();
        }
    }

    /* compiled from: WEditorActivity.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.cv.lufick.pdfeditor.WEditorActivity$deleteCreatedFiles$1", f = "WEditorActivity.kt", l = {}, m = "invokeSuspend")
    /* loaded from: classes2.dex */
    public static final class a extends l implements p<g0, bk.e<? super e0>, Object> {

        /* renamed from: f */
        int f15037f;

        /* renamed from: g */
        final /* synthetic */ File f15038g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(File file, bk.e<? super a> eVar) {
            super(2, eVar);
            this.f15038g = file;
        }

        @Override // jk.p
        /* renamed from: b */
        public final Object invoke(g0 g0Var, bk.e<? super e0> eVar) {
            return ((a) create(g0Var, eVar)).invokeSuspend(e0.f54843a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final bk.e<e0> create(Object obj, bk.e<?> eVar) {
            return new a(this.f15038g, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            ck.c.f();
            if (this.f15037f == 0) {
                q.b(obj);
                x1.b(this.f15038g);
                return e0.f54843a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* compiled from: WEditorActivity.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.cv.lufick.pdfeditor.WEditorActivity$editScannedDocument$1", f = "WEditorActivity.kt", l = {IronSourceError.ERROR_PLACEMENT_CAPPED}, m = "invokeSuspend")
    /* loaded from: classes2.dex */
    public static final class b extends l implements p<g0, bk.e<? super e0>, Object> {

        /* renamed from: f */
        int f15039f;

        /* renamed from: g */
        final /* synthetic */ ArrayList<String> f15040g;

        /* renamed from: h */
        final /* synthetic */ WEditorActivity f15041h;

        /* renamed from: i */
        final /* synthetic */ jk.l<String, Object> f15042i;

        /* compiled from: WEditorActivity.kt */
        @kotlin.coroutines.jvm.internal.f(c = "com.cv.lufick.pdfeditor.WEditorActivity$editScannedDocument$1$1", f = "WEditorActivity.kt", l = {}, m = "invokeSuspend")
        /* loaded from: classes2.dex */
        public static final class a extends l implements p<g0, bk.e<? super e0>, Object> {

            /* renamed from: f */
            int f15043f;

            /* renamed from: g */
            final /* synthetic */ jk.l<String, Object> f15044g;

            /* renamed from: h */
            final /* synthetic */ String f15045h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(jk.l<? super String, ? extends Object> lVar, String str, bk.e<? super a> eVar) {
                super(2, eVar);
                this.f15044g = lVar;
                this.f15045h = str;
            }

            @Override // jk.p
            /* renamed from: b */
            public final Object invoke(g0 g0Var, bk.e<? super e0> eVar) {
                return ((a) create(g0Var, eVar)).invokeSuspend(e0.f54843a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final bk.e<e0> create(Object obj, bk.e<?> eVar) {
                return new a(this.f15044g, this.f15045h, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                ck.c.f();
                if (this.f15043f == 0) {
                    q.b(obj);
                    this.f15044g.invoke(this.f15045h);
                    return e0.f54843a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(ArrayList<String> arrayList, WEditorActivity wEditorActivity, jk.l<? super String, ? extends Object> lVar, bk.e<? super b> eVar) {
            super(2, eVar);
            this.f15040g = arrayList;
            this.f15041h = wEditorActivity;
            this.f15042i = lVar;
        }

        @Override // jk.p
        /* renamed from: b */
        public final Object invoke(g0 g0Var, bk.e<? super e0> eVar) {
            return ((b) create(g0Var, eVar)).invokeSuspend(e0.f54843a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final bk.e<e0> create(Object obj, bk.e<?> eVar) {
            return new b(this.f15040g, this.f15041h, this.f15042i, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object f10;
            String G;
            int a02;
            f10 = ck.c.f();
            int i10 = this.f15039f;
            if (i10 != 0) {
                if (i10 == 1) {
                    q.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                q.b(obj);
                ArrayList arrayList = new ArrayList();
                Iterator<String> it2 = this.f15040g.iterator();
                r.f(it2, "iterator(...)");
                while (it2.hasNext()) {
                    String next = it2.next();
                    r.f(next, "next(...)");
                    String str = next;
                    File file = new File(str);
                    String a03 = this.f15041h.a0(str);
                    WEditorActivity wEditorActivity = this.f15041h;
                    String name = file.getName();
                    r.f(name, "getName(...)");
                    G = u.G(name, TokenAuthenticationScheme.SCHEME_DELIMITER, "", false, 4, null);
                    String S = wEditorActivity.S(a03, G);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("/w_asset_dir_cache/");
                    a02 = x.a0(S, "editable_pdf", 0, false, 6, null);
                    String substring = S.substring(a02);
                    r.f(substring, "substring(...)");
                    sb2.append(substring);
                    arrayList.add(sb2.toString());
                }
                String jSONArray = new JSONArray(arrayList.toArray(new String[0])).toString();
                r.f(jSONArray, "toString(...)");
                z1 c10 = u0.c();
                a aVar = new a(this.f15042i, jSONArray, null);
                this.f15039f = 1;
                if (g.g(c10, aVar, this) == f10) {
                    return f10;
                }
            }
            return e0.f54843a;
        }
    }

    /* compiled from: WEditorActivity.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.cv.lufick.pdfeditor.WEditorActivity$onActivityResult$1", f = "WEditorActivity.kt", l = {342}, m = "invokeSuspend")
    /* loaded from: classes2.dex */
    static final class c extends l implements p<g0, bk.e<? super e0>, Object> {

        /* renamed from: f */
        int f15046f;

        /* renamed from: h */
        final /* synthetic */ String f15048h;

        /* renamed from: i */
        final /* synthetic */ f0<File> f15049i;

        /* renamed from: j */
        final /* synthetic */ ArrayList<Uri> f15050j;

        /* compiled from: WEditorActivity.kt */
        @kotlin.coroutines.jvm.internal.f(c = "com.cv.lufick.pdfeditor.WEditorActivity$onActivityResult$1$1", f = "WEditorActivity.kt", l = {}, m = "invokeSuspend")
        /* loaded from: classes2.dex */
        public static final class a extends l implements p<g0, bk.e<? super e0>, Object> {

            /* renamed from: f */
            int f15051f;

            /* renamed from: g */
            final /* synthetic */ WEditorActivity f15052g;

            /* renamed from: h */
            final /* synthetic */ String f15053h;

            /* renamed from: i */
            final /* synthetic */ f0<File> f15054i;

            /* renamed from: j */
            final /* synthetic */ ArrayList<Uri> f15055j;

            /* compiled from: WEditorActivity.kt */
            /* renamed from: com.cv.lufick.pdfeditor.WEditorActivity$c$a$a */
            /* loaded from: classes2.dex */
            public /* synthetic */ class C0299a {

                /* renamed from: a */
                public static final /* synthetic */ int[] f15056a;

                static {
                    int[] iArr = new int[SelectImage.values().length];
                    try {
                        iArr[SelectImage.IMAGE_FOR_ADD_IN_PAGE.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[SelectImage.IMAGE_FOR_PAGE_CREATION.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[SelectImage.IMAGE_FOR_PAGE_ADDITION.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[SelectImage.IMAGE_FOR_REPLACE_IN_PAGE.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    try {
                        iArr[SelectImage.IMAGE_FOR_ADD_IN_PATTERN.ordinal()] = 5;
                    } catch (NoSuchFieldError unused5) {
                    }
                    try {
                        iArr[SelectImage.IMAGE_FOR_ADD_IN_CANVAS_BACKGROUND.ordinal()] = 6;
                    } catch (NoSuchFieldError unused6) {
                    }
                    f15056a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(WEditorActivity wEditorActivity, String str, f0<File> f0Var, ArrayList<Uri> arrayList, bk.e<? super a> eVar) {
                super(2, eVar);
                this.f15052g = wEditorActivity;
                this.f15053h = str;
                this.f15054i = f0Var;
                this.f15055j = arrayList;
            }

            @Override // jk.p
            /* renamed from: b */
            public final Object invoke(g0 g0Var, bk.e<? super e0> eVar) {
                return ((a) create(g0Var, eVar)).invokeSuspend(e0.f54843a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final bk.e<e0> create(Object obj, bk.e<?> eVar) {
                return new a(this.f15052g, this.f15053h, this.f15054i, this.f15055j, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                String G;
                int a02;
                Uri uri;
                String G2;
                String G3;
                String G4;
                Object M;
                ck.c.f();
                if (this.f15051f == 0) {
                    q.b(obj);
                    WEditorActivity wEditorActivity = this.f15052g;
                    String str = this.f15053h;
                    String name = this.f15054i.f48048a.getName();
                    r.f(name, "getName(...)");
                    G = u.G(name, TokenAuthenticationScheme.SCHEME_DELIMITER, "", false, 4, null);
                    String S = wEditorActivity.S(str, G);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("/w_asset_dir_cache/");
                    a02 = x.a0(S, "editable_pdf", 0, false, 6, null);
                    String substring = S.substring(a02);
                    r.f(substring, "substring(...)");
                    sb2.append(substring);
                    String sb3 = sb2.toString();
                    switch (C0299a.f15056a[this.f15052g.e0().ordinal()]) {
                        case 1:
                            n.f47504a.c(this.f15052g.f0(), sb3);
                            break;
                        case 2:
                            WEditorActivity wEditorActivity2 = this.f15052g;
                            ArrayList<Uri> arrayList = this.f15055j;
                            if (arrayList != null) {
                                M = z.M(arrayList, arrayList.size() - 1);
                                uri = (Uri) M;
                            } else {
                                uri = null;
                            }
                            String b02 = w4.b0(wEditorActivity2, uri);
                            r.f(b02, "getFileNameFromURI(...)");
                            G2 = u.G(b02, ".jpg", "", false, 4, null);
                            G3 = u.G(G2, ".png", "", false, 4, null);
                            G4 = u.G(G3, "jpeg", "", false, 4, null);
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(sb3);
                            String jSONArray = new JSONArray(arrayList2.toArray(new String[0])).toString();
                            r.f(jSONArray, "toString(...)");
                            n.f47504a.j(this.f15052g.f0(), jSONArray, G4);
                            break;
                        case 3:
                            n.f47504a.d(this.f15052g.f0(), sb3);
                            break;
                        case 4:
                            n.f47504a.p(this.f15052g.f0(), sb3);
                            break;
                        case 5:
                            n.f47504a.e(this.f15052g.f0(), sb3);
                            break;
                        case 6:
                            n.f47504a.b(this.f15052g.f0(), sb3);
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    n.f47504a.i(this.f15052g.f0());
                    return e0.f54843a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, f0<File> f0Var, ArrayList<Uri> arrayList, bk.e<? super c> eVar) {
            super(2, eVar);
            WEditorActivity.this = r1;
            this.f15048h = str;
            this.f15049i = f0Var;
            this.f15050j = arrayList;
        }

        @Override // jk.p
        /* renamed from: b */
        public final Object invoke(g0 g0Var, bk.e<? super e0> eVar) {
            return ((c) create(g0Var, eVar)).invokeSuspend(e0.f54843a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final bk.e<e0> create(Object obj, bk.e<?> eVar) {
            return new c(this.f15048h, this.f15049i, this.f15050j, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object f10;
            f10 = ck.c.f();
            int i10 = this.f15046f;
            if (i10 != 0) {
                if (i10 == 1) {
                    q.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                q.b(obj);
                WEditorActivity wEditorActivity = WEditorActivity.this;
                String str = this.f15048h;
                r.d(str);
                String a02 = wEditorActivity.a0(str);
                z1 c10 = u0.c();
                a aVar = new a(WEditorActivity.this, a02, this.f15049i, this.f15050j, null);
                this.f15046f = 1;
                if (g.g(c10, aVar, this) == f10) {
                    return f10;
                }
            }
            return e0.f54843a;
        }
    }

    /* compiled from: WEditorActivity.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.cv.lufick.pdfeditor.WEditorActivity$onActivityResult$2", f = "WEditorActivity.kt", l = {396}, m = "invokeSuspend")
    /* loaded from: classes2.dex */
    static final class d extends l implements p<g0, bk.e<? super e0>, Object> {

        /* renamed from: f */
        int f15057f;

        /* renamed from: h */
        final /* synthetic */ String f15059h;

        /* compiled from: WEditorActivity.kt */
        @kotlin.coroutines.jvm.internal.f(c = "com.cv.lufick.pdfeditor.WEditorActivity$onActivityResult$2$1", f = "WEditorActivity.kt", l = {}, m = "invokeSuspend")
        /* loaded from: classes2.dex */
        public static final class a extends l implements p<g0, bk.e<? super e0>, Object> {

            /* renamed from: f */
            int f15060f;

            /* renamed from: g */
            final /* synthetic */ WEditorActivity f15061g;

            /* renamed from: h */
            final /* synthetic */ String f15062h;

            /* renamed from: i */
            final /* synthetic */ File f15063i;

            /* compiled from: WEditorActivity.kt */
            /* renamed from: com.cv.lufick.pdfeditor.WEditorActivity$d$a$a */
            /* loaded from: classes2.dex */
            public /* synthetic */ class C0300a {

                /* renamed from: a */
                public static final /* synthetic */ int[] f15064a;

                static {
                    int[] iArr = new int[SelectImage.values().length];
                    try {
                        iArr[SelectImage.IMAGE_FOR_ADD_IN_PAGE.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[SelectImage.IMAGE_FOR_REPLACE_IN_PAGE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    f15064a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(WEditorActivity wEditorActivity, String str, File file, bk.e<? super a> eVar) {
                super(2, eVar);
                this.f15061g = wEditorActivity;
                this.f15062h = str;
                this.f15063i = file;
            }

            @Override // jk.p
            /* renamed from: b */
            public final Object invoke(g0 g0Var, bk.e<? super e0> eVar) {
                return ((a) create(g0Var, eVar)).invokeSuspend(e0.f54843a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final bk.e<e0> create(Object obj, bk.e<?> eVar) {
                return new a(this.f15061g, this.f15062h, this.f15063i, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                String G;
                int a02;
                ck.c.f();
                if (this.f15060f == 0) {
                    q.b(obj);
                    WEditorActivity wEditorActivity = this.f15061g;
                    String str = this.f15062h;
                    String name = this.f15063i.getName();
                    r.f(name, "getName(...)");
                    G = u.G(name, TokenAuthenticationScheme.SCHEME_DELIMITER, "", false, 4, null);
                    String S = wEditorActivity.S(str, G);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("/w_asset_dir_cache/");
                    a02 = x.a0(S, "editable_pdf", 0, false, 6, null);
                    String substring = S.substring(a02);
                    r.f(substring, "substring(...)");
                    sb2.append(substring);
                    String sb3 = sb2.toString();
                    int i10 = C0300a.f15064a[this.f15061g.e0().ordinal()];
                    if (i10 != 1) {
                        if (i10 == 2) {
                            n.f47504a.p(this.f15061g.f0(), sb3);
                        }
                    } else {
                        n.f47504a.f(this.f15061g.f0(), sb3);
                    }
                    n.f47504a.i(this.f15061g.f0());
                    return e0.f54843a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, bk.e<? super d> eVar) {
            super(2, eVar);
            WEditorActivity.this = r1;
            this.f15059h = str;
        }

        @Override // jk.p
        /* renamed from: b */
        public final Object invoke(g0 g0Var, bk.e<? super e0> eVar) {
            return ((d) create(g0Var, eVar)).invokeSuspend(e0.f54843a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final bk.e<e0> create(Object obj, bk.e<?> eVar) {
            return new d(this.f15059h, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object f10;
            f10 = ck.c.f();
            int i10 = this.f15057f;
            if (i10 != 0) {
                if (i10 == 1) {
                    q.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                q.b(obj);
                String a02 = WEditorActivity.this.a0(this.f15059h);
                File file = new File(a02);
                z1 c10 = u0.c();
                a aVar = new a(WEditorActivity.this, a02, file, null);
                this.f15057f = 1;
                if (g.g(c10, aVar, this) == f10) {
                    return f10;
                }
            }
            return e0.f54843a;
        }
    }

    private final void R() {
        getWindow().setStatusBarColor(androidx.core.content.b.getColor(this, 17170445));
        try {
            getWindow().setBackgroundDrawable(g.a.b(this, R.drawable.pdf_editor_toolbar_bg));
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public final String S(String str, String str2) {
        File file = new File(str);
        if (file.exists()) {
            File file2 = new File(x3.H(com.cv.lufick.common.helper.c.d()), "editable_pdf");
            if (!file2.exists() && !file2.mkdirs()) {
                throw new RuntimeException("Unable to create SignatureDir Directory " + file2.getPath());
            }
            File file3 = new File(file2.getPath(), str2);
            w4.u(file, file3);
            if (file3.exists()) {
                String path = file3.getPath();
                r.f(path, "getPath(...)");
                return path;
            }
            return "";
        }
        return "";
    }

    private final void T(Bundle bundle, Intent intent) {
        ArrayList<String> arrayList;
        boolean w10;
        boolean z10 = false;
        if (bundle == null) {
            V(false);
        }
        v0();
        if (intent == null || (arrayList = intent.getStringArrayListExtra("PATH_LIST")) == null) {
            arrayList = new ArrayList<>();
        }
        long j10 = -1;
        if (intent != null) {
            j10 = intent.getLongExtra("FOLDER_ID", -1L);
        }
        this.f15035h = j10;
        if (arrayList.size() == 1) {
            String str = arrayList.get(0);
            r.f(str, "get(...)");
            w10 = u.w(str, ".pdf", false, 2, null);
            if (w10) {
                String str2 = arrayList.get(0);
                r.f(str2, "get(...)");
                this.f15033f = S(str2, "editable.pdf");
                h0();
                return;
            }
        }
        if (!arrayList.isEmpty()) {
            X(arrayList, new k8.g(this));
            return;
        }
        if (this.f15033f.length() == 0) {
            z10 = true;
        }
        if (z10 && bundle != null) {
            String string = bundle.getString("PDF_PATH");
            if (string == null) {
                string = "";
            }
            this.f15033f = string;
        }
        h0();
    }

    public static final e0 U(WEditorActivity wEditorActivity, String imageArrayStr) {
        boolean z10;
        r.g(imageArrayStr, "imageArrayStr");
        if (imageArrayStr.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            wEditorActivity.f15033f = imageArrayStr;
            wEditorActivity.h0();
        } else {
            wEditorActivity.finish();
        }
        return e0.f54843a;
    }

    public static /* synthetic */ void W(WEditorActivity wEditorActivity, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        wEditorActivity.V(z10);
    }

    private final void X(ArrayList<String> arrayList, jk.l<? super String, ? extends Object> lVar) {
        if (!arrayList.isEmpty()) {
            i.d(m.a(this), u0.b(), null, new b(arrayList, this, lVar, null), 2, null);
        } else {
            lVar.invoke("");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0042, code lost:
        if (r7.equals("jpeg") == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0057, code lost:
        if (r7.equals(com.box.androidsdk.content.models.BoxRepresentation.TYPE_JPG) == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:?, code lost:
        return android.graphics.Bitmap.CompressFormat.JPEG;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final android.graphics.Bitmap.CompressFormat Z(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r1 = "."
            r2 = 0
            r3 = 0
            r4 = 6
            r5 = 0
            r0 = r7
            int r0 = kotlin.text.j.g0(r0, r1, r2, r3, r4, r5)
            int r0 = r0 + 1
            java.lang.String r7 = r7.substring(r0)
            java.lang.String r0 = "substring(...)"
            kotlin.jvm.internal.r.f(r7, r0)
            java.util.Locale r0 = java.util.Locale.getDefault()
            java.lang.String r1 = "getDefault(...)"
            kotlin.jvm.internal.r.f(r0, r1)
            java.lang.String r7 = r7.toLowerCase(r0)
            java.lang.String r0 = "toLowerCase(...)"
            kotlin.jvm.internal.r.f(r7, r0)
            int r0 = r7.hashCode()
            switch(r0) {
                case 105441: goto L51;
                case 111145: goto L45;
                case 3268712: goto L3c;
                case 3645340: goto L30;
                default: goto L2f;
            }
        L2f:
            goto L5d
        L30:
            java.lang.String r0 = "webp"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L39
            goto L5d
        L39:
            android.graphics.Bitmap$CompressFormat r7 = android.graphics.Bitmap.CompressFormat.WEBP
            goto L5f
        L3c:
            java.lang.String r0 = "jpeg"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L5a
            goto L5d
        L45:
            java.lang.String r0 = "png"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L4e
            goto L5d
        L4e:
            android.graphics.Bitmap$CompressFormat r7 = android.graphics.Bitmap.CompressFormat.PNG
            goto L5f
        L51:
            java.lang.String r0 = "jpg"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L5a
            goto L5d
        L5a:
            android.graphics.Bitmap$CompressFormat r7 = android.graphics.Bitmap.CompressFormat.JPEG
            goto L5f
        L5d:
            android.graphics.Bitmap$CompressFormat r7 = android.graphics.Bitmap.CompressFormat.JPEG
        L5f:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cv.lufick.pdfeditor.WEditorActivity.Z(java.lang.String):android.graphics.Bitmap$CompressFormat");
    }

    private final void h0() {
        k kVar = new k(this, f0());
        this.f15029b = kVar;
        kVar.d();
        k kVar2 = this.f15029b;
        if (kVar2 == null) {
            r.x("webViewController");
            kVar2 = null;
        }
        kVar2.e();
        this.f15030c = new k8.f(this);
        p0(new j8(this));
        s0();
    }

    public static final e0 j0(WEditorActivity wEditorActivity, String it2) {
        r.g(it2, "it");
        if (r.b(it2, "true")) {
            W(wEditorActivity, false, 1, null);
            super.onBackPressed();
        }
        return e0.f54843a;
    }

    public static final e0 k0(WEditorActivity wEditorActivity, com.cv.lufick.common.model.q qVar, String imageArrayStr) {
        boolean z10;
        r.g(imageArrayStr, "imageArrayStr");
        if (imageArrayStr.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            n nVar = n.f47504a;
            WebView f02 = wEditorActivity.f0();
            String D = qVar.D();
            r.f(D, "getName(...)");
            nVar.j(f02, imageArrayStr, D);
        }
        return e0.f54843a;
    }

    private final void l0(Intent intent) {
        Uri uri;
        if (intent != null) {
            uri = intent.getData();
        } else {
            uri = null;
        }
        HashSet hashSet = new HashSet();
        r.d(uri);
        hashSet.add(uri);
        new z7(this, hashSet, new e(uri)).f(new File(x3.j(this)), false, "");
    }

    public final void o0(ArrayList<File> arrayList, String str) {
        int a02;
        String G;
        if (arrayList.size() > 0) {
            File file = arrayList.get(0);
            r.f(file, "get(...)");
            File file2 = file;
            String absolutePath = file2.getAbsolutePath();
            if (absolutePath == null) {
                absolutePath = "";
            }
            if (TextUtils.isEmpty(str)) {
                str = file2.getName();
            }
            String str2 = str;
            String S = S(absolutePath, "editable.pdf");
            StringBuilder sb2 = new StringBuilder();
            sb2.append("/w_asset_dir_cache/");
            a02 = x.a0(S, "editable_pdf", 0, false, 6, null);
            String substring = S.substring(a02);
            r.f(substring, "substring(...)");
            sb2.append(substring);
            String sb3 = sb2.toString();
            n nVar = n.f47504a;
            WebView f02 = f0();
            r.d(str2);
            G = u.G(str2, ".pdf", "", false, 4, null);
            nVar.n(f02, sb3, G);
            return;
        }
        Toast.makeText(this, "Failed to select file. Please, try again.", 1).show();
        n.f47504a.k(f0());
    }

    private final void s0() {
        f0().addJavascriptInterface(new com.cv.lufick.pdfeditor.a(this), "JSInterface");
    }

    private final void u0() {
        try {
            int f10 = com.cv.lufick.common.helper.c.d().f().f("pdf_editor_intro_key", 0);
            if (f10 >= 1) {
                return;
            }
            com.cv.lufick.common.helper.c.d().f().l("pdf_editor_intro_key", f10 + 1);
            e2.I(this, q3.e(R.string.pdf_editor_intro_dialog_title), q3.e(R.string.pdf_editor_intro_dialog_description), R.drawable.intro_image_for_pdf_editor, com.lufick.globalappsmodule.theme.b.d(), new f());
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public final void V(boolean z10) {
        File H = x3.H(com.cv.lufick.common.helper.c.d());
        if (H.exists()) {
            if (z10) {
                i.d(m.a(this), u0.b(), null, new a(H, null), 2, null);
            } else {
                x1.b(H);
            }
        }
    }

    public final long Y() {
        return this.f15035h;
    }

    public final String a0(String filePath) {
        int b10;
        int i10;
        r.g(filePath, "filePath");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(filePath, options);
        int i11 = options.outWidth;
        int i12 = options.outHeight;
        b10 = ok.g.b(i11, i12);
        int i13 = IronSourceConstants.RV_OPERATIONAL_LOAD_AD;
        if (b10 > 1600) {
            if (i11 == b10) {
                i10 = (i12 * IronSourceConstants.RV_OPERATIONAL_LOAD_AD) / i11;
            } else {
                int i14 = (i11 * IronSourceConstants.RV_OPERATIONAL_LOAD_AD) / i12;
                i10 = 1600;
                i13 = i14;
            }
            w4.t1(w4.q1(filePath, i13, i10), filePath, Z(filePath));
        }
        return filePath;
    }

    public final void b0() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType("application/pdf");
        intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", false);
        startActivityForResult(intent, 333);
    }

    public final String c0() {
        return this.f15033f;
    }

    public final j8 d0() {
        j8 j8Var = this.f15032e;
        if (j8Var != null) {
            return j8Var;
        }
        r.x("safDocHelper");
        return null;
    }

    public final SelectImage e0() {
        return this.f15034g;
    }

    public final WebView f0() {
        WebView webView = this.f15028a;
        if (webView != null) {
            return webView;
        }
        r.x("webView");
        return null;
    }

    public final void g0() {
        try {
            k8.e eVar = this.f15031d;
            if (eVar != null) {
                eVar.dismiss();
            }
            this.f15031d = null;
        } catch (Throwable th2) {
            if (!w4.s(o6.a.d(th2), "Can not perform this action after onSaveInstanceState")) {
                o6.a.h(th2);
            }
        }
    }

    public final void i0() {
        SavePathDialogFragment savePathDialogFragment = new SavePathDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("ACTION", "FOR_PDF_EDITOR");
        bundle.putString("TOOL_BAR_TITLE", q3.e(R.string.select_docs));
        bundle.putString("TOOL_BAR_SUB_TITLE", q3.e(R.string.select_document_for_edit));
        bundle.putString("CONFIRMATION_DIALOG_MSG", q3.e(R.string.are_you_sure_want_to_edit));
        savePathDialogFragment.setArguments(bundle);
        androidx.fragment.app.f0 q10 = getSupportFragmentManager().q();
        r.f(q10, "beginTransaction(...)");
        savePathDialogFragment.show(q10, "ExternalIntentPdfToImage");
    }

    public final void m0(long j10) {
        this.f15035h = j10;
    }

    public final void n0(String str) {
        r.g(str, "<set-?>");
        this.f15033f = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Type inference failed for: r12v16, types: [T, java.io.File] */
    @Override // androidx.fragment.app.j, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        Uri data;
        OutputStream outputStream;
        k8.f fVar;
        String stringExtra;
        super.onActivityResult(i10, i11, intent);
        if (d0().k(i10)) {
            if (i11 == -1) {
                d0().j(i10, intent);
            } else {
                n.f47504a.m(f0(), false);
            }
        } else if (i10 != 111) {
            if (i10 != 333) {
                if (i10 != 444) {
                    if (i10 == 555) {
                        if (i11 == -1) {
                            if (intent != null && (stringExtra = intent.getStringExtra("SIGNATURE_PATH")) != null) {
                                i.d(m.a(this), u0.b(), null, new d(stringExtra, null), 2, null);
                                return;
                            }
                            return;
                        }
                        n.f47504a.k(f0());
                    }
                } else if (i11 == -1) {
                    if (intent != null) {
                        try {
                            data = intent.getData();
                        } catch (Exception unused) {
                        }
                    } else {
                        data = null;
                    }
                    if (data != null) {
                        outputStream = getContentResolver().openOutputStream(data);
                    } else {
                        outputStream = null;
                    }
                    k8.f fVar2 = this.f15030c;
                    if (fVar2 == null) {
                        r.x("saveFileToInternals");
                        fVar = null;
                    } else {
                        fVar = fVar2;
                    }
                    r.d(outputStream);
                    k8.f.b(fVar, outputStream, this.f15033f, false, 4, null);
                    n nVar = n.f47504a;
                    nVar.m(f0(), true);
                    nVar.o(f0());
                } else {
                    n.f47504a.m(f0(), false);
                }
            } else if (i11 == -1) {
                l0(intent);
            } else {
                Toast.makeText(this, "Failed to select file. Please try again.", 1).show();
                n.f47504a.k(f0());
            }
        } else if (i11 == -1) {
            if (intent != null) {
                ArrayList<Uri> a10 = NewGalleryActivity.f14978y.a(intent);
                f0 f0Var = new f0();
                if (a10 != null && a10.size() > 0) {
                    f0Var.f48048a = com.cv.lufick.common.helper.e0.q(a10.get(a10.size() - 1));
                }
                T t10 = f0Var.f48048a;
                if (t10 != 0 && ((File) t10).exists()) {
                    i.d(m.a(this), u0.b(), null, new c(((File) f0Var.f48048a).getPath(), f0Var, a10, null), 2, null);
                } else {
                    Toast.makeText(this, q3.e(R.string.file_not_found), 0).show();
                }
            }
        } else {
            n.f47504a.k(f0());
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        n.f47504a.g(f0(), new h(this));
    }

    @Override // h5.e
    public void onCancel() {
        n.f47504a.k(f0());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        R();
        super.onCreate(bundle);
        setRequestedOrientation(5);
        setContentView(R.layout.weditor_activity_layout);
        t0((WebView) findViewById(R.id.editor_webview));
        T(bundle, getIntent());
        u0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        v0();
        T(null, intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.f15036i > 0 && System.currentTimeMillis() - this.f15036i > TelemetryConfig.DEFAULT_LOG_RETRY_INTERVAL) {
            n.f47504a.o(f0());
            Toast.makeText(this, "Document shared successfully!", 0).show();
            this.f15036i = -1L;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        boolean z10;
        boolean w10;
        r.g(outState, "outState");
        super.onSaveInstanceState(outState);
        if (this.f15033f.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            w10 = u.w(this.f15033f, ".json", false, 2, null);
            if (w10) {
                outState.putString("PDF_PATH", this.f15033f);
            }
        }
    }

    public final void p0(j8 j8Var) {
        r.g(j8Var, "<set-?>");
        this.f15032e = j8Var;
    }

    public final void q0(SelectImage selectImage) {
        r.g(selectImage, "<set-?>");
        this.f15034g = selectImage;
    }

    @Override // h5.e
    public void r(com.cv.lufick.common.model.q qVar, boolean z10, boolean z11, boolean z12) {
        long j10;
        DocumentSubTypeEnum documentSubTypeEnum;
        if (qVar != null) {
            j10 = qVar.A();
        } else {
            j10 = 0;
        }
        this.f15035h = j10;
        if (qVar != null && qVar.m() == DocumentCategoryEnum.FILE_DOCUMENT_CATEGORY && qVar.n() == DocumentSubTypeEnum.PDF) {
            File h10 = qVar.h(this);
            if (h10 == null) {
                return;
            }
            ArrayList<File> arrayList = new ArrayList<>();
            arrayList.add(h10);
            String D = qVar.D();
            r.f(D, "getName(...)");
            o0(arrayList, D);
        } else if (qVar != null && qVar.m() != DocumentCategoryEnum.FILE_DOCUMENT_CATEGORY) {
            ArrayList<String> arrayList2 = new ArrayList<>();
            ArrayList<com.cv.lufick.common.model.p> s12 = CVDatabaseHandler.c2().s1(this.f15035h);
            String i10 = x3.i(com.cv.lufick.common.helper.c.d());
            File P = com.cv.lufick.common.model.p.P(i10);
            File f10 = com.cv.lufick.common.model.p.f(i10);
            Iterator<com.cv.lufick.common.model.p> it2 = s12.iterator();
            r.f(it2, "iterator(...)");
            while (it2.hasNext()) {
                File R = it2.next().R(P, f10);
                if (R.exists()) {
                    arrayList2.add(R.getPath());
                }
            }
            X(arrayList2, new k8.i(this, qVar));
        } else {
            n.f47504a.k(f0());
            StringBuilder sb2 = new StringBuilder();
            if (qVar != null) {
                documentSubTypeEnum = qVar.n();
            } else {
                documentSubTypeEnum = null;
            }
            sb2.append(documentSubTypeEnum);
            sb2.append(" of document can't be edited. Please select only pdf");
            Toast.makeText(this, sb2.toString(), 1).show();
        }
    }

    public final void r0(long j10) {
        this.f15036i = j10;
    }

    public final void t0(WebView webView) {
        r.g(webView, "<set-?>");
        this.f15028a = webView;
    }

    public final void v0() {
        if (this.f15031d == null) {
            this.f15031d = new k8.e();
            androidx.fragment.app.f0 q10 = getSupportFragmentManager().q();
            r.f(q10, "beginTransaction(...)");
            k8.e eVar = this.f15031d;
            if (eVar != null) {
                eVar.show(q10, "PDF_LOADER_SCREEN");
            }
        }
    }

    /* compiled from: WEditorActivity.kt */
    /* loaded from: classes2.dex */
    public static final class f implements l6 {
        f() {
        }

        @Override // g5.l6
        public void a() {
        }

        @Override // g5.l6
        public void b() {
        }
    }

    /* compiled from: WEditorActivity.kt */
    /* loaded from: classes2.dex */
    public static final class e implements z7.a {

        /* renamed from: b */
        final /* synthetic */ Uri f15066b;

        e(Uri uri) {
            WEditorActivity.this = r1;
            this.f15066b = uri;
        }

        @Override // g5.z7.a
        public void b(ArrayList<m4.a> arrayList, boolean z10) {
            int t10;
            if (arrayList != null) {
                t10 = s.t(arrayList, 10);
                ArrayList arrayList2 = new ArrayList(t10);
                for (m4.a aVar : arrayList) {
                    arrayList2.add(aVar.f48739a);
                }
                WEditorActivity wEditorActivity = WEditorActivity.this;
                String b02 = w4.b0(wEditorActivity, this.f15066b);
                r.f(b02, "getFileNameFromURI(...)");
                wEditorActivity.o0(arrayList2, b02);
            }
        }

        @Override // g5.z7.a
        public void a(m4.a aVar, boolean z10) {
        }
    }

    @Override // h5.e
    public void B(long j10, boolean z10, boolean z11, boolean z12) {
    }
}
