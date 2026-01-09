package com.cv.docscanner.SelectableOcrHelper;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.SystemClock;
import android.speech.tts.TextToSpeech;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.Toast;
import androidx.webkit.WebViewClientCompat;
import com.cv.docscanner.R;
import com.cv.lufick.common.db.LocalDatabase;
import com.cv.lufick.common.helper.h;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.misc.r;
import com.cv.lufick.common.model.p;
import com.cv.lufick.common.model.w;
import com.ironsource.b9;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import com.ortiz.touchview.TouchImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import n4.f;
import n4.g;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class OCRTouchImageView extends TouchImageView {

    /* renamed from: f0 */
    public static boolean f11034f0 = false;
    String M;
    private Context N;
    private final List<g> O;
    private UntouchableWebViewLayout P;
    private boolean Q;
    private long R;
    private float S;
    private float T;
    int U;
    int V;
    String W;

    /* renamed from: a0 */
    int f11035a0;

    /* renamed from: b0 */
    int f11036b0;

    /* renamed from: c0 */
    private Button f11037c0;

    /* renamed from: d0 */
    private p f11038d0;

    /* renamed from: e0 */
    private ArrayList<p> f11039e0;

    /* loaded from: classes.dex */
    class a implements View.OnTouchListener {
        a() {
            OCRTouchImageView.this = r1;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            boolean z10;
            if (motionEvent.getPointerCount() >= 2) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (OCRTouchImageView.f11034f0) {
                if (z10 || (view.canScrollVertically(-1) && view.canScrollVertically(1))) {
                    OCRTouchImageView.this.getParent().requestDisallowInterceptTouchEvent(true);
                    return false;
                }
            } else if (z10 || (view.canScrollHorizontally(-1) && view.canScrollHorizontally(1))) {
                OCRTouchImageView.this.getParent().requestDisallowInterceptTouchEvent(true);
                return false;
            }
            OCRTouchImageView.this.getParent().requestDisallowInterceptTouchEvent(false);
            return true;
        }
    }

    /* loaded from: classes.dex */
    public class b implements GestureDetector.OnDoubleTapListener {
        b() {
            OCRTouchImageView.this = r1;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            OCRTouchImageView.this.s0();
            return false;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent motionEvent) {
            OCRTouchImageView.this.s0();
            return false;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            OCRTouchImageView.this.s0();
            return false;
        }
    }

    /* loaded from: classes.dex */
    public class c extends WebViewClientCompat {

        /* loaded from: classes.dex */
        class a implements ValueCallback<String> {
            a() {
                c.this = r1;
            }

            @Override // android.webkit.ValueCallback
            /* renamed from: a */
            public void onReceiveValue(String str) {
                OCRTouchImageView.this.y0();
                OCRTouchImageView.this.x0();
            }
        }

        c() {
            OCRTouchImageView.this = r1;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            OCRTouchImageView.this.getImageMatrix().getValues(new float[9]);
            ArrayList arrayList = new ArrayList();
            for (g gVar : OCRTouchImageView.this.O) {
                arrayList.add("{\"left\": " + gVar.f49064b.left + ",\"top\": " + gVar.f49064b.top + ",\"height\": " + gVar.f49064b.height() + ",\"width\": " + gVar.f49064b.width() + ",\"text\": \"" + gVar.f49063a.replace("\"", "\\\"") + "\"}");
            }
            OCRTouchImageView.this.P.evaluateJavascript("generateHtmlContent(" + (b9.i.f23666d + TextUtils.join(SchemaConstants.SEPARATOR_COMMA, arrayList) + b9.i.f23668e) + ", 1.0, 1.0, " + OCRTouchImageView.this.f11035a0 + ", " + OCRTouchImageView.this.f11036b0 + ", " + OCRTouchImageView.this.U + ", " + OCRTouchImageView.this.V + ");", new a());
        }
    }

    /* loaded from: classes.dex */
    public class d extends GestureDetector.SimpleOnGestureListener {
        d() {
            OCRTouchImageView.this = r1;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            OCRTouchImageView.this.P.setTouchable(false);
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            super.onSingleTapConfirmed(motionEvent);
            if (!OCRTouchImageView.this.Q) {
                OCRTouchImageView.this.Q = true;
            } else {
                OCRTouchImageView.this.P.setTouchable(false);
                OCRTouchImageView.this.j0();
            }
            return false;
        }
    }

    /* loaded from: classes.dex */
    public class e {

        /* renamed from: a */
        private final Context f11045a;

        public e(Context context) {
            OCRTouchImageView.this = r1;
            this.f11045a = context;
        }

        @JavascriptInterface
        public void showToast(String str) {
            Toast.makeText(this.f11045a, str, 0).show();
            if (OCRTouchImageView.this.P != null) {
                OCRTouchImageView.this.P.setTouchable(false);
            }
        }
    }

    public OCRTouchImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.M = "LONG_PRESS_TO_SELECT_TEXT";
        this.O = new ArrayList();
        this.Q = true;
        this.W = null;
        v0(context);
        setOnTouchListener(new a());
    }

    private void i0(String str) {
        ((ClipboardManager) getContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("WebView Text", str));
        s0();
        Toast.makeText(this.N, q3.e(R.string.text_copied_to_clipboard), 0).show();
    }

    public void j0() {
        this.P.evaluateJavascript("(function() { window.getSelection().removeAllRanges();})();", null);
    }

    public /* synthetic */ void k0(String str) {
        if (str != null && !str.equals("\"\"") && !str.equals("")) {
            setUpCopyButton(str.replaceAll("\"", "").replaceAll("\\\\n", "\n"));
            return;
        }
        j0();
        Toast.makeText(this.N, q3.e(R.string.text_not_found), 0).show();
    }

    public static /* synthetic */ boolean l0(GestureDetector gestureDetector, View view, MotionEvent motionEvent) {
        gestureDetector.onTouchEvent(motionEvent);
        return false;
    }

    public /* synthetic */ void m0(String str, View view) {
        i0(str);
    }

    public /* synthetic */ void n0(String str) {
        MotionEvent obtain = MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 0, this.S, this.T, 0);
        this.P.dispatchTouchEvent(obtain);
        obtain.setAction(1);
        this.P.dispatchTouchEvent(obtain);
        this.Q = false;
        obtain.recycle();
    }

    public /* synthetic */ boolean o0(View view) {
        this.P.setTouchable(true);
        this.P.evaluateJavascript("selectText(" + this.S + " / window.devicePixelRatio," + this.T + " / window.devicePixelRatio);", new n4.e(this));
        return true;
    }

    private void setUpCopyButton(String str) {
        this.f11037c0.setVisibility(0);
        this.f11037c0.setOnClickListener(new n4.d(this, str));
    }

    private void u0() {
        this.P.setOnTouchListener(new n4.b(new GestureDetector(this.N, new d())));
    }

    private void v0(Context context) {
        this.N = context;
        setOnLongClickListener(new n4.c(this));
        setOnDoubleTapListener(new b());
    }

    private void w0() {
        try {
            UntouchableWebViewLayout untouchableWebViewLayout = this.P;
            if (untouchableWebViewLayout != null) {
                untouchableWebViewLayout.setVisibility(0);
                new TextToSpeech(this.N, new n4.a());
                this.P.setFocusable(false);
                this.P.setBackgroundColor(0);
                this.P.getSettings().setBuiltInZoomControls(false);
                this.P.getSettings().setSupportZoom(false);
                this.P.getSettings().setDisplayZoomControls(false);
                this.P.setFocusableInTouchMode(false);
                this.P.setHorizontalScrollBarEnabled(false);
                this.P.setVerticalScrollBarEnabled(false);
                this.P.getSettings().setJavaScriptEnabled(true);
                this.P.addJavascriptInterface(new e(this.N), "Android");
                this.P.getSettings().setTextZoom(80);
                this.P.loadUrl("file:///android_asset/ocr_html_file.html");
                this.P.setWebViewClient(new c());
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void x0() {
        r.j(this, R.string.long_press_to_copy_text, this.M, true);
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            this.S = motionEvent.getX();
            this.T = motionEvent.getY();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.ortiz.touchview.TouchImageView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        r0();
        Button button = this.f11037c0;
        if (button != null && button.getVisibility() == 0) {
            this.f11037c0.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ortiz.touchview.TouchImageView, android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        y0();
        s0();
    }

    public void q0(p pVar, UntouchableWebViewLayout untouchableWebViewLayout, int i10, int i11, Button button) {
        this.f11035a0 = i10;
        this.f11036b0 = i11;
        this.P = untouchableWebViewLayout;
        this.f11037c0 = button;
        setCurrentId(pVar.B());
        setFileDataModel(pVar);
        this.O.clear();
        try {
            String T0 = LocalDatabase.I0().T0(this.R, "image_ocr_json_text");
            if (!TextUtils.isEmpty(T0)) {
                JSONObject jSONObject = new JSONObject(T0);
                JSONArray jSONArray = jSONObject.getJSONArray(w.f14008p);
                this.U = jSONObject.getInt(w.f14004l);
                this.V = jSONObject.getInt(w.f14005m);
                if (jSONObject.has(w.f14006n)) {
                    this.W = jSONObject.getString(w.f14006n);
                } else {
                    h.a(this.f11039e0, true);
                }
                for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i12);
                    this.O.add(new g(new Rect(jSONObject2.getInt(w.f14000h), jSONObject2.getInt(w.f14002j), jSONObject2.getInt(w.f14001i), jSONObject2.getInt(w.f14003k)), jSONObject2.getString(w.f13999g)));
                }
            }
            w0();
            u0();
        } catch (Throwable unused) {
        }
    }

    public void r0() {
        p pVar = this.f11038d0;
        if (pVar != null) {
            q0(pVar, this.P, this.f11035a0, this.f11036b0, this.f11037c0);
        }
    }

    public void s0() {
        Button button = this.f11037c0;
        if (button != null && button.getVisibility() == 0) {
            j0();
            this.f11037c0.setVisibility(8);
        }
    }

    public void setCurrentId(long j10) {
        this.R = j10;
    }

    public void setFileDataModel(p pVar) {
        this.f11038d0 = pVar;
        ArrayList<p> arrayList = new ArrayList<>();
        this.f11039e0 = arrayList;
        arrayList.add(pVar);
    }

    public void t0() {
        try {
            this.P.evaluateJavascript("selectAllText();", new f(this));
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void y0() {
        if (this.P != null) {
            new Matrix();
            float[] fArr = new float[9];
            getImageMatrix().getValues(fArr);
            float[] fArr2 = {fArr[0], fArr[3], fArr[2], fArr[1], fArr[4], fArr[5]};
            this.P.evaluateJavascript("applyMatrix(" + Arrays.toString(fArr2) + ");", null);
        }
    }

    public static /* synthetic */ void p0(int i10) {
    }
}
