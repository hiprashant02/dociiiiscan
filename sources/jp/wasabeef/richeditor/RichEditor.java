package jp.wasabeef.richeditor;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
/* loaded from: classes5.dex */
public class RichEditor extends WebView {

    /* renamed from: a  reason: collision with root package name */
    private boolean f47308a;

    /* renamed from: b  reason: collision with root package name */
    private String f47309b;

    /* renamed from: c  reason: collision with root package name */
    private e f47310c;

    /* renamed from: d  reason: collision with root package name */
    private d f47311d;

    /* loaded from: classes5.dex */
    public enum Type {
        BOLD,
        ITALIC,
        SUBSCRIPT,
        SUPERSCRIPT,
        STRIKETHROUGH,
        UNDERLINE,
        H1,
        H2,
        H3,
        H4,
        H5,
        H6,
        ORDEREDLIST,
        UNORDEREDLIST,
        JUSTIFYCENTER,
        JUSTIFYFULL,
        JUSTUFYLEFT,
        JUSTIFYRIGHT
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f47312a;

        a(String str) {
            this.f47312a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            RichEditor.this.i(this.f47312a);
        }
    }

    /* loaded from: classes5.dex */
    public interface b {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes5.dex */
    public class c extends WebViewClient {
        protected c() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            RichEditor.this.f47308a = str.equalsIgnoreCase("file:///android_asset/editor.html");
            RichEditor.b(RichEditor.this);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            try {
                String decode = URLDecoder.decode(str, "UTF-8");
                if (TextUtils.indexOf(str, "re-callback://") == 0) {
                    RichEditor.this.f(decode);
                    return true;
                } else if (TextUtils.indexOf(str, "re-state://") == 0) {
                    RichEditor.this.A(decode);
                    return true;
                } else {
                    return super.shouldOverrideUrlLoading(webView, str);
                }
            } catch (UnsupportedEncodingException unused) {
                return false;
            }
        }
    }

    /* loaded from: classes5.dex */
    public interface d {
        void a(String str, List<Type> list);
    }

    /* loaded from: classes5.dex */
    public interface e {
        void a(String str);
    }

    public RichEditor(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842885);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(String str) {
        Type[] values;
        String upperCase = str.replaceFirst("re-state://", "").toUpperCase(Locale.ENGLISH);
        ArrayList arrayList = new ArrayList();
        for (Type type : Type.values()) {
            if (TextUtils.indexOf(upperCase, type.name()) != -1) {
                arrayList.add(type);
            }
        }
        d dVar = this.f47311d;
        if (dVar != null) {
            dVar.a(upperCase, arrayList);
        }
    }

    static /* synthetic */ b b(RichEditor richEditor) {
        richEditor.getClass();
        return null;
    }

    private void e(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{16842927});
        int i10 = obtainStyledAttributes.getInt(0, -1);
        if (i10 != 1) {
            if (i10 != 3) {
                if (i10 != 5) {
                    if (i10 != 48) {
                        if (i10 != 80) {
                            if (i10 != 16) {
                                if (i10 == 17) {
                                    i("javascript:RE.setVerticalAlign(\"middle\")");
                                    i("javascript:RE.setTextAlign(\"center\")");
                                }
                            } else {
                                i("javascript:RE.setVerticalAlign(\"middle\")");
                            }
                        } else {
                            i("javascript:RE.setVerticalAlign(\"bottom\")");
                        }
                    } else {
                        i("javascript:RE.setVerticalAlign(\"top\")");
                    }
                } else {
                    i("javascript:RE.setTextAlign(\"right\")");
                }
            } else {
                i("javascript:RE.setTextAlign(\"left\")");
            }
        } else {
            i("javascript:RE.setTextAlign(\"center\")");
        }
        obtainStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(String str) {
        String replaceFirst = str.replaceFirst("re-callback://", "");
        this.f47309b = replaceFirst;
        e eVar = this.f47310c;
        if (eVar != null) {
            eVar.a(replaceFirst);
        }
    }

    private String g(int i10) {
        return String.format("#%06X", Integer.valueOf(i10 & 16777215));
    }

    private void l(String str) {
        evaluateJavascript(str, null);
    }

    public void B() {
        i("javascript:RE.undo();");
    }

    public String getHtml() {
        return this.f47309b;
    }

    protected c h() {
        return new c();
    }

    protected void i(String str) {
        if (this.f47308a) {
            l(str);
        } else {
            postDelayed(new a(str), 100L);
        }
    }

    public void j() {
        requestFocus();
        i("javascript:RE.focus();");
    }

    public void k() {
        i("javascript:RE.prepareInsert();");
        i("javascript:RE.setTodo('" + wj.a.b() + "');");
    }

    public void m() {
        i("javascript:RE.redo();");
    }

    public void n() {
        i("javascript:RE.setJustifyCenter();");
    }

    public void o() {
        i("javascript:RE.setJustifyLeft();");
    }

    public void p() {
        i("javascript:RE.setJustifyRight();");
    }

    public void q() {
        i("javascript:RE.setBold();");
    }

    public void r() {
        i("javascript:RE.setBullets();");
    }

    public void s() {
        i("javascript:RE.setIndent();");
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        Bitmap d10 = wj.a.d(drawable);
        String c10 = wj.a.c(d10);
        d10.recycle();
        i("javascript:RE.setBackgroundImage('url(data:image/png;base64," + c10 + ")');");
    }

    @Override // android.webkit.WebView, android.view.View
    public void setBackgroundColor(int i10) {
        super.setBackgroundColor(i10);
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        Bitmap a10 = wj.a.a(getContext(), i10);
        String c10 = wj.a.c(a10);
        a10.recycle();
        i("javascript:RE.setBackgroundImage('url(data:image/png;base64," + c10 + ")');");
    }

    public void setEditorBackgroundColor(int i10) {
        setBackgroundColor(i10);
    }

    public void setEditorFontColor(int i10) {
        String g10 = g(i10);
        i("javascript:RE.setBaseTextColor('" + g10 + "');");
    }

    public void setEditorFontSize(int i10) {
        i("javascript:RE.setBaseFontSize('" + i10 + "px');");
    }

    public void setEditorHeight(int i10) {
        i("javascript:RE.setHeight('" + i10 + "px');");
    }

    public void setEditorWidth(int i10) {
        i("javascript:RE.setWidth('" + i10 + "px');");
    }

    public void setFontSize(int i10) {
        if (i10 > 7 || i10 < 1) {
            Log.e("RichEditor", "Font size should have a value between 1-7");
        }
        i("javascript:RE.setFontSize('" + i10 + "');");
    }

    public void setHeading(int i10) {
        i("javascript:RE.setHeading('" + i10 + "');");
    }

    public void setHtml(String str) {
        if (str == null) {
            str = "";
        }
        try {
            i("javascript:RE.setHtml('" + URLEncoder.encode(str, "UTF-8") + "');");
        } catch (UnsupportedEncodingException unused) {
        }
        this.f47309b = str;
    }

    public void setInputEnabled(Boolean bool) {
        i("javascript:RE.setInputEnabled(" + bool + ")");
    }

    public void setOnDecorationChangeListener(d dVar) {
        this.f47311d = dVar;
    }

    public void setOnTextChangeListener(e eVar) {
        this.f47310c = eVar;
    }

    @Override // android.view.View
    public void setPadding(int i10, int i11, int i12, int i13) {
        super.setPadding(i10, i11, i12, i13);
        i("javascript:RE.setPadding('" + i10 + "px', '" + i11 + "px', '" + i12 + "px', '" + i13 + "px');");
    }

    @Override // android.view.View
    public void setPaddingRelative(int i10, int i11, int i12, int i13) {
        setPadding(i10, i11, i12, i13);
    }

    public void setPlaceholder(String str) {
        i("javascript:RE.setPlaceholder('" + str + "');");
    }

    public void setTextBackgroundColor(int i10) {
        i("javascript:RE.prepareInsert();");
        String g10 = g(i10);
        i("javascript:RE.setTextBackgroundColor('" + g10 + "');");
    }

    public void setTextColor(int i10) {
        i("javascript:RE.prepareInsert();");
        String g10 = g(i10);
        i("javascript:RE.setTextColor('" + g10 + "');");
    }

    public void t() {
        i("javascript:RE.setItalic();");
    }

    public void u() {
        i("javascript:RE.setNumbers();");
    }

    public void v() {
        i("javascript:RE.setOutdent();");
    }

    public void w() {
        i("javascript:RE.setStrikeThrough();");
    }

    public void x() {
        i("javascript:RE.setSubscript();");
    }

    public void y() {
        i("javascript:RE.setSuperscript();");
    }

    public void z() {
        i("javascript:RE.setUnderline();");
    }

    public RichEditor(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f47308a = false;
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        getSettings().setJavaScriptEnabled(true);
        setWebChromeClient(new WebChromeClient());
        setWebViewClient(h());
        loadUrl("file:///android_asset/editor.html");
        e(context, attributeSet);
    }

    public void setBackground(String str) {
        i("javascript:RE.setBackgroundImage('url(" + str + ")');");
    }

    public void setOnInitialLoadListener(b bVar) {
    }
}
