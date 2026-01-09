package c7;

import java.io.IOException;
/* compiled from: GDLFragShd.java */
/* loaded from: classes2.dex */
public class c extends d7.a {

    /* renamed from: h  reason: collision with root package name */
    private boolean f7953h;

    /* renamed from: i  reason: collision with root package name */
    private String f7954i;

    /* renamed from: j  reason: collision with root package name */
    private int f7955j;

    public c(String str) {
        this(str, false);
    }

    private String j() {
        try {
            String str = this.f7954i;
            if (str == null) {
                String b10 = a7.a.b(this.f7955j);
                this.f7954i = b10;
                return b10;
            }
            return str;
        } catch (IOException e10) {
            o6.a.h(e10);
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d7.a
    public String i(String str) {
        String replace;
        String str2;
        if (this.f7953h) {
            StringBuilder sb2 = new StringBuilder();
            if (str.contains("#extension GL_OES_EGL_image_external : require")) {
                str2 = "";
            } else {
                str2 = "#extension GL_OES_EGL_image_external : require\n";
            }
            sb2.append(str2);
            sb2.append(str.replace("_IMG2D", "samplerExternalOES"));
            replace = sb2.toString();
        } else {
            replace = str.replace("_IMG2D", "sampler2D");
        }
        return super.i(replace);
    }

    public c(c cVar, boolean z10) {
        super(cVar.j(), 35632);
        this.f7953h = z10;
    }

    public c(String str, boolean z10) {
        super(str, 35632);
        this.f7954i = str;
        this.f7953h = z10;
    }
}
