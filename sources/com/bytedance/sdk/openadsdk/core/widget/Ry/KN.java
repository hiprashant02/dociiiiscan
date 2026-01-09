package com.bytedance.sdk.openadsdk.core.widget.Ry;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewTreeObserver;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.component.utils.qv;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.fzd;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.fzd.Ry.Ry;
import com.bytedance.sdk.openadsdk.utils.uV;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
/* loaded from: classes.dex */
public class KN implements qv.Ry {
    float AC;
    boolean ACI;
    int BOt;
    boolean FtF;
    boolean ISU;
    WebView LbE;
    String QM;
    Context Ry;
    private final boolean VgX;
    float fzd;
    private long gM;
    boolean jC;
    float jOT;
    private boolean kV;

    /* renamed from: kj  reason: collision with root package name */
    float f10931kj;
    long pjf;
    vv tU;
    long vv;
    float yN;
    private final Handler utO = new qv(fzd.tU().getLooper(), this);
    String zJ = "landingpage";
    int KN = 0;

    /* renamed from: bi  reason: collision with root package name */
    private final String f10930bi = ".*\\/serp\\?sc=.*&clkt=\\d+$";
    private final String iy = ".*\\/\\?caf_results=.*&clkt=\\d+$";
    Ry qv = new Ry() { // from class: com.bytedance.sdk.openadsdk.core.widget.Ry.KN.1
        @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.KN.Ry
        public void Ry() {
            KN kn2 = KN.this;
            kn2.jC = true;
            kn2.KN();
            KN kn3 = KN.this;
            kn3.Ry(2, kn3.QM, kn3.BOt);
        }
    };
    GestureDetector Gn = new GestureDetector(FtF.Ry(), new GestureDetector.SimpleOnGestureListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.Ry.KN.2
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            KN.this.FtF = true;
            return false;
        }
    });
    int QlQ = FtF.LbE().LM();

    /* renamed from: ri  reason: collision with root package name */
    Map<Integer, Long> f10933ri = new HashMap();
    Map<Integer, Float> eJ = new HashMap();

    /* renamed from: kp  reason: collision with root package name */
    Map<Integer, Long> f10932kp = new HashMap();
    List<Integer> pIU = new ArrayList();

    /* loaded from: classes.dex */
    public interface Ry {
        void Ry();
    }

    public KN(WebView webView, vv vvVar, Context context, boolean z10) {
        this.tU = vvVar;
        this.LbE = webView;
        this.Ry = context;
        this.VgX = z10;
    }

    private boolean ISU() {
        int i10 = this.KN + 1;
        this.KN = i10;
        if (i10 > this.QlQ) {
            return true;
        }
        if (!"landingpage".equals(this.zJ) && !"landingpage_endcard".equals(this.zJ) && !"landingpage_split_screen".equals(this.zJ) && !"landingpage_direct".equals(this.zJ) && !"landingpage_split_ceiling".equals(this.zJ)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void KN() {
        if (this.eJ.get(Integer.valueOf(this.BOt)) != null) {
            return;
        }
        float height = this.LbE.getHeight() / uV.zJ(this.Ry, this.LbE.getContentHeight());
        if (height < 0.0f || height > 1.0f) {
            height = 0.0f;
        }
        this.eJ.put(Integer.valueOf(this.BOt), Float.valueOf(height));
    }

    private void LbE(String str) {
        if (ISU()) {
            return;
        }
        com.bytedance.sdk.openadsdk.LbE.zJ.Ry(this.tU, new Ry.C0255Ry().Ry(this.QM).tU(Uri.decode(str)).Ry(), this.zJ);
    }

    private boolean QlQ() {
        try {
            int i10 = this.BOt;
            if (i10 == 2 || i10 == 3) {
                if (!Pattern.matches(".*\\/serp\\?sc=.*&clkt=\\d+$", this.QM)) {
                    if (Pattern.matches(".*\\/\\?caf_results=.*&clkt=\\d+$", this.QM)) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return false;
        } catch (Throwable th2) {
            AC.Ry("WebArbitrageBehavior", th2.toString());
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jC() {
        WebBackForwardList copyBackForwardList = this.LbE.copyBackForwardList();
        if (copyBackForwardList != null) {
            int currentIndex = copyBackForwardList.getCurrentIndex() + 1;
            this.BOt = currentIndex;
            if (this.VgX) {
                this.BOt = currentIndex + 1;
            }
        }
    }

    public void tU(String str) {
        this.QM = str;
        jC();
        this.f10933ri.put(Integer.valueOf(this.BOt), Long.valueOf(SystemClock.elapsedRealtime()));
        this.f10932kp.put(Integer.valueOf(this.BOt), Long.valueOf(SystemClock.elapsedRealtime()));
        this.kV = QlQ();
    }

    public void zJ(String str) {
        if (this.ISU) {
            this.ACI = true;
        }
        if (this.BOt == 1 && !TextUtils.isEmpty(str) && str.contains("query=")) {
            int indexOf = str.indexOf("query=") + 6;
            int indexOf2 = str.indexOf("&", indexOf);
            if (indexOf < 0 || indexOf2 >= str.length() || indexOf2 <= indexOf) {
                return;
            }
            LbE(str.substring(indexOf, indexOf2));
        }
    }

    public void Ry(String str) {
        this.zJ = str;
    }

    public void Ry() {
        tU(this.BOt);
    }

    public void Ry(int i10) {
        float height = (i10 + this.LbE.getHeight()) / uV.zJ(this.Ry, this.LbE.getContentHeight());
        Float f10 = this.eJ.get(Integer.valueOf(this.BOt));
        if (height > (f10 == null ? 0.0f : f10.floatValue())) {
            this.eJ.put(Integer.valueOf(this.BOt), Float.valueOf(height));
        }
    }

    public void tU() {
        this.LbE.getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.Ry.KN.3
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public void onWindowFocusChanged(boolean z10) {
                if (!z10) {
                    KN kn2 = KN.this;
                    if (!kn2.jC) {
                        kn2.KN();
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (elapsedRealtime - KN.this.gM >= 50) {
                            KN kn3 = KN.this;
                            kn3.Ry(3, kn3.QM, kn3.BOt);
                            KN.this.gM = elapsedRealtime;
                            return;
                        }
                        return;
                    }
                    kn2.jC = false;
                }
                if (z10) {
                    KN.this.jC();
                    KN kn4 = KN.this;
                    kn4.f10933ri.put(Integer.valueOf(kn4.BOt), Long.valueOf(SystemClock.elapsedRealtime()));
                }
            }
        });
    }

    private void LbE() {
        if (ISU()) {
            return;
        }
        com.bytedance.sdk.openadsdk.fzd.Ry.Ry Ry2 = new Ry.C0255Ry().Ry(this.QM).Ry(this.BOt).LbE(this.jOT).QlQ(this.AC).KN(this.f10931kj).ISU((float) this.vv).Ry();
        Message obtain = Message.obtain();
        obtain.what = 100;
        obtain.obj = Ry2;
        this.utO.sendMessageDelayed(obtain, 20L);
    }

    private void tU(int i10) {
        if (ISU() || this.pIU.contains(Integer.valueOf(i10))) {
            return;
        }
        this.pIU.add(Integer.valueOf(i10));
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Long l10 = this.f10932kp.get(Integer.valueOf(i10));
        com.bytedance.sdk.openadsdk.LbE.zJ.tU(this.tU, new Ry.C0255Ry().Ry(this.QM).Ry(this.BOt).BOt((float) (elapsedRealtime - (l10 != null ? l10.longValue() : elapsedRealtime))).Ry(), this.zJ);
    }

    public Ry zJ() {
        return this.qv;
    }

    private void zJ(int i10) {
        if (ISU()) {
            return;
        }
        KN();
        this.ISU = true;
        com.bytedance.sdk.openadsdk.fzd.Ry.Ry Ry2 = new Ry.C0255Ry().Ry(this.QM).Ry(this.BOt).Ry(this.jOT).tU(this.AC).zJ((float) this.vv).zJ(i10).Ry();
        try {
            if (this.kV) {
                WebView.HitTestResult hitTestResult = this.LbE.getHitTestResult();
                Ry2.Ry(hitTestResult.getExtra());
                Ry2.Ry(hitTestResult.getType());
            }
        } catch (Throwable unused) {
        }
        Message obtain = Message.obtain();
        obtain.what = 200;
        obtain.obj = Ry2;
        this.utO.sendMessageDelayed(obtain, 100L);
    }

    public void Ry(MotionEvent motionEvent) {
        this.Gn.onTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.jOT = motionEvent.getX();
            this.AC = motionEvent.getY();
            this.pjf = SystemClock.elapsedRealtime();
        } else if (action != 1) {
            if (action != 3) {
                return;
            }
            zJ(2);
        } else {
            this.vv = SystemClock.elapsedRealtime() - this.pjf;
            if (tU(motionEvent)) {
                LbE();
            } else {
                zJ(1);
            }
        }
    }

    private boolean tU(MotionEvent motionEvent) {
        this.yN = motionEvent.getX();
        float y10 = motionEvent.getY();
        this.fzd = y10;
        float f10 = this.AC;
        if (y10 - f10 != 0.0f) {
            this.f10931kj = y10 - f10;
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(int i10, String str, int i11) {
        if (ISU()) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Long l10 = this.f10933ri.get(Integer.valueOf(i11));
        long longValue = l10 != null ? l10.longValue() : elapsedRealtime;
        Float f10 = this.eJ.get(Integer.valueOf(i11));
        com.bytedance.sdk.openadsdk.LbE.zJ.zJ(this.tU, new Ry.C0255Ry().Ry(str).Ry(i11).jC((float) (elapsedRealtime - longValue)).QM(f10 == null ? 0.0f : f10.floatValue()).tU(i10).Ry(), this.zJ);
    }

    @Override // com.bytedance.sdk.component.utils.qv.Ry
    public void Ry(Message message) {
        int i10 = message.what;
        com.bytedance.sdk.openadsdk.fzd.Ry.Ry ry = (com.bytedance.sdk.openadsdk.fzd.Ry.Ry) message.obj;
        if (i10 == 100) {
            ry.LbE(this.FtF ? 2 : 1);
            com.bytedance.sdk.openadsdk.LbE.zJ.LbE(this.tU, ry, this.zJ);
            this.FtF = false;
        } else if (i10 == 200) {
            if (this.ACI) {
                Ry(1, ry.zJ(), ry.LbE());
            }
            ry.zJ(this.ACI ? 1 : 0);
            com.bytedance.sdk.openadsdk.LbE.zJ.QlQ(this.tU, ry, this.zJ);
            this.ISU = false;
            this.ACI = false;
        }
    }
}
