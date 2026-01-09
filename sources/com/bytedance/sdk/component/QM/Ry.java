package com.bytedance.sdk.component.QM;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.Gn;
import com.bytedance.sdk.component.utils.ISU;
import com.bytedance.sdk.component.utils.qv;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Ry implements View.OnTouchListener, qv.Ry {
    private long AC;
    private float ACI;
    private float FtF;
    private volatile float ISU;
    private final Context KN;
    private final List<Integer> LbE;
    private final int QlQ;
    private ViewConfiguration eJ;
    private volatile float jC;
    private long jOT;
    private boolean pjf;

    /* renamed from: ri  reason: collision with root package name */
    private View.OnTouchListener f10681ri;
    private final int tU;
    private String vv;
    private int yN;
    private final int zJ;
    private float QM = -1.0f;
    private float BOt = -1.0f;

    /* renamed from: kj  reason: collision with root package name */
    private final Handler f10679kj = new qv(ISU.Ry().getLooper(), this);
    InterfaceC0195Ry Ry = new InterfaceC0195Ry() { // from class: com.bytedance.sdk.component.QM.Ry.1
        @Override // com.bytedance.sdk.component.QM.Ry.InterfaceC0195Ry
        public void Ry() {
            if (Ry.this.QM == -1.0f && Ry.this.BOt == -1.0f && Ry.this.AC == -1) {
                float unused = Ry.this.QM;
                float unused2 = Ry.this.BOt;
                Ry ry = Ry.this;
                ry.QM = ry.ISU;
                Ry ry2 = Ry.this;
                ry2.BOt = ry2.jC;
                Ry ry3 = Ry.this;
                ry3.AC = ry3.jOT;
                Ry.this.pjf = true;
            }
            float unused3 = Ry.this.QM;
            float unused4 = Ry.this.BOt;
        }

        @Override // com.bytedance.sdk.component.QM.Ry.InterfaceC0195Ry
        public void Ry(int i10) {
            Ry.this.yN = i10;
            Ry.this.tU();
        }
    };

    /* renamed from: kp  reason: collision with root package name */
    private int f10680kp = -1;
    private final List<Integer> fzd = new ArrayList();

    /* renamed from: com.bytedance.sdk.component.QM.Ry$Ry  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0195Ry {
        void Ry();

        void Ry(int i10);
    }

    public Ry(Context context, int i10, int i11, List<Integer> list, int i12) {
        this.KN = context;
        if (i10 == -1) {
            this.tU = Gn.Ry(context);
        } else {
            this.tU = Gn.Ry(context, i10);
        }
        this.zJ = Gn.Ry(context, i11);
        this.LbE = list;
        this.QlQ = i12;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        motionEvent.getX();
        motionEvent.getY();
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        this.jOT = SystemClock.elapsedRealtime();
        this.ISU = x10;
        this.jC = y10;
        if (action != 0) {
            if (action == 1 && Ry(x10, y10)) {
                int Ry = Ry(this.ISU, this.jC, this.jOT);
                boolean z10 = !this.fzd.contains(Integer.valueOf(this.yN));
                Ry(view, motionEvent, Ry, z10);
                if (z10) {
                    this.fzd.add(Integer.valueOf(this.yN));
                }
                if (Ry == 0) {
                    motionEvent.setAction(3);
                }
            }
        } else {
            this.FtF = x10;
            this.ACI = y10;
        }
        View.OnTouchListener onTouchListener = this.f10681ri;
        if (onTouchListener != null) {
            return onTouchListener.onTouch(view, motionEvent);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tU() {
        this.QM = -1.0f;
        this.BOt = -1.0f;
        this.AC = -1L;
    }

    public void Ry(View.OnTouchListener onTouchListener) {
        this.f10681ri = onTouchListener;
    }

    public InterfaceC0195Ry Ry() {
        return this.Ry;
    }

    private void Ry(View view, MotionEvent motionEvent, int i10, boolean z10) {
        String url;
        JSONObject jSONObject = new JSONObject();
        WebView webView = view instanceof WebView ? (WebView) view : null;
        if (webView != null) {
            try {
                url = webView.getUrl();
            } catch (Throwable unused) {
            }
        } else {
            url = "";
        }
        jSONObject.put("arbi_current_url", url);
        jSONObject.put("click_x", motionEvent.getX());
        jSONObject.put("click_y", motionEvent.getY());
        int i11 = 1;
        jSONObject.put("is_interceptor", i10 == 0 ? 1 : 0);
        if (!z10) {
            i11 = 0;
        }
        jSONObject.put("is_first_click", i11);
        jSONObject.put("click_timestamp", System.currentTimeMillis());
        jSONObject.put("arbi_interceptor_type", i10);
        jSONObject.put("current_url_index", this.yN);
        Message obtain = Message.obtain();
        obtain.what = 100;
        obtain.obj = jSONObject;
        this.f10679kj.sendMessageDelayed(obtain, 200L);
    }

    private boolean Ry(float f10, float f11) {
        if (this.eJ == null) {
            this.eJ = ViewConfiguration.get(this.KN);
        }
        if (this.f10680kp == -1) {
            this.f10680kp = this.eJ.getScaledTouchSlop();
        }
        return Math.abs(f10 - this.FtF) <= ((float) this.f10680kp) && Math.abs(f11 - this.ACI) <= ((float) this.f10680kp);
    }

    public void Ry(String str) {
        this.vv = str;
    }

    private int Ry(float f10, float f11, long j10) {
        if (this.QM == -1.0f && this.BOt == -1.0f && this.AC == -1) {
            return 1;
        }
        if (this.LbE.contains(Integer.valueOf(this.yN))) {
            if (j10 - this.AC > this.QlQ) {
                tU();
                return 3;
            }
            float abs = Math.abs(f10 - this.QM);
            float abs2 = Math.abs(f11 - this.BOt);
            if (abs > this.tU / 2.0f || abs2 > this.zJ / 2.0f) {
                tU();
                return 4;
            }
            return 0;
        }
        return 2;
    }

    @Override // com.bytedance.sdk.component.utils.qv.Ry
    public void Ry(Message message) {
        int i10 = message.what;
        Object obj = message.obj;
        JSONObject jSONObject = new JSONObject();
        if (i10 == 100) {
            if (obj instanceof JSONObject) {
                jSONObject = (JSONObject) obj;
                try {
                    jSONObject.put("is_trigger_jump", this.pjf ? 1 : 0);
                    this.pjf = false;
                } catch (Throwable unused) {
                }
            }
            if (com.bytedance.sdk.component.QM.Ry.Ry.Ry().tU() != null) {
                com.bytedance.sdk.component.QM.Ry.Ry.Ry().tU().Ry(this.vv, "arbitrage_click_event", jSONObject);
            }
        }
    }
}
