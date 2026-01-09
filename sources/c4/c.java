package c4;

import android.os.Build;
import android.text.TextUtils;
import java.io.Serializable;
import java.util.HashMap;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class c implements Serializable {
    private int AC;
    private int ACI;
    private boolean FtF;
    private String ISU;
    private b KN;
    public int LbE;
    private b QlQ;
    public String Ry;
    private String fzd;
    private String jOT;

    /* renamed from: kj  reason: collision with root package name */
    private long f7916kj;
    private boolean pjf;
    public int tU;
    private int vv;
    private int yN;
    private int jC = 204800;
    private int QM = 0;
    private int BOt = 0;
    public final HashMap<String, Object> zJ = new HashMap<>();

    /* renamed from: ri  reason: collision with root package name */
    private int f7918ri = 10000;
    private int eJ = 10000;

    /* renamed from: kp  reason: collision with root package name */
    private int f7917kp = 10000;
    private int pIU = 0;
    private JSONObject qv = new JSONObject();

    public c(String str, b bVar, b bVar2, int i10, int i11) {
        this.ACI = 0;
        this.vv = 0;
        this.ISU = str;
        this.QlQ = bVar;
        this.KN = bVar2;
        this.ACI = i10;
        this.vv = i11;
    }

    public float AC() {
        if (jOT()) {
            return this.KN.z();
        }
        b bVar = this.QlQ;
        if (bVar != null) {
            return bVar.z();
        }
        return -1.0f;
    }

    public int ACI() {
        return this.f7917kp;
    }

    public boolean BOt() {
        if (jOT()) {
            return this.KN.x();
        }
        b bVar = this.QlQ;
        if (bVar != null) {
            return bVar.x();
        }
        return true;
    }

    public int FtF() {
        return this.eJ;
    }

    public long ISU() {
        return this.f7916kj;
    }

    public int KN() {
        return this.yN;
    }

    public boolean LbE() {
        return this.FtF;
    }

    public long QM() {
        if (jOT()) {
            return this.KN.p();
        }
        b bVar = this.QlQ;
        if (bVar != null) {
            return bVar.p();
        }
        return 0L;
    }

    public int QlQ() {
        return this.AC;
    }

    public int Ry() {
        return this.qv.optInt("pitaya_cache_size", 0);
    }

    public b eJ() {
        return this.KN;
    }

    public String fzd() {
        if (jOT()) {
            return this.KN.y();
        }
        b bVar = this.QlQ;
        if (bVar != null) {
            return bVar.y();
        }
        return null;
    }

    public boolean jC() {
        return this.pjf;
    }

    public boolean jOT() {
        b bVar;
        if (this.vv == 1 && (bVar = this.KN) != null && !TextUtils.isEmpty(bVar.B())) {
            if (v3.c.a() == 2) {
                if (Build.VERSION.SDK_INT >= 26) {
                    return true;
                }
            } else if (this.ACI == 1) {
                return true;
            }
        }
        return false;
    }

    public int kj() {
        return this.ACI;
    }

    public int pjf() {
        return this.f7918ri;
    }

    public b ri() {
        return this.QlQ;
    }

    public String tU() {
        return this.ISU;
    }

    public int vv() {
        return this.pIU;
    }

    public String yN() {
        if (jOT()) {
            return this.KN.B();
        }
        b bVar = this.QlQ;
        if (bVar != null) {
            return bVar.B();
        }
        return null;
    }

    public int zJ() {
        if (jOT()) {
            return this.KN.C();
        }
        b bVar = this.QlQ;
        if (bVar != null) {
            return bVar.C();
        }
        return 0;
    }

    public void ISU(int i10) {
        this.pIU = i10;
    }

    public void KN(int i10) {
        this.f7917kp = i10;
    }

    public void LbE(String str) {
        this.Ry = str;
    }

    public synchronized Object QlQ(String str) {
        return this.zJ.get(str);
    }

    public void Ry(String str) {
        this.ISU = str;
    }

    public void tU(String str) {
        this.jOT = str;
    }

    public void LbE(int i10) {
        this.f7918ri = i10;
    }

    public void QlQ(int i10) {
        this.eJ = i10;
    }

    public void Ry(int i10) {
        this.AC = i10;
    }

    public void tU(int i10) {
        this.yN = i10;
    }

    public void Ry(long j10) {
        this.f7916kj = j10;
    }

    public void Ry(boolean z10) {
        this.pjf = z10;
    }

    public void zJ(String str) {
        this.fzd = str;
    }

    public synchronized void Ry(String str, Object obj) {
        this.zJ.put(str, obj);
    }

    public void zJ(int i10) {
        this.tU = i10;
    }
}
