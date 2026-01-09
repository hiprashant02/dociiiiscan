package com.inmobi.media;

import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoWcdma;
import org.json.JSONException;
import org.json.JSONObject;
/* renamed from: com.inmobi.media.e2  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0861e2 {

    /* renamed from: a  reason: collision with root package name */
    public String f22426a;

    /* renamed from: b  reason: collision with root package name */
    public int f22427b;

    /* renamed from: c  reason: collision with root package name */
    public int f22428c;

    public C0861e2() {
    }

    public static String a(String mcc, String mnc, int i10, int i11, int i12, int i13) {
        kotlin.jvm.internal.r.g(mcc, "mcc");
        kotlin.jvm.internal.r.g(mnc, "mnc");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(mcc);
        sb2.append('#');
        sb2.append(mnc);
        sb2.append('#');
        sb2.append(i10);
        sb2.append('#');
        sb2.append(i11);
        sb2.append('#');
        sb2.append(i12 == -1 ? "" : Integer.valueOf(i12));
        sb2.append('#');
        sb2.append(i13 != Integer.MAX_VALUE ? Integer.valueOf(i13) : "");
        return sb2.toString();
    }

    public C0861e2(CellInfo cellInfo, String mcc, String mnc, int i10) {
        kotlin.jvm.internal.r.g(mcc, "mcc");
        kotlin.jvm.internal.r.g(mnc, "mnc");
        if (cellInfo instanceof CellInfoGsm) {
            this.f22428c = i10;
            CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
            this.f22427b = cellInfoGsm.getCellSignalStrength().getDbm();
            CellIdentityGsm cellIdentity = cellInfoGsm.getCellIdentity();
            kotlin.jvm.internal.r.f(cellIdentity, "getCellIdentity(...)");
            this.f22426a = a(mcc, mnc, cellIdentity.getLac(), cellIdentity.getCid(), -1, Integer.MAX_VALUE);
        } else if (cellInfo instanceof CellInfoCdma) {
            this.f22428c = i10;
            CellInfoCdma cellInfoCdma = (CellInfoCdma) cellInfo;
            this.f22427b = cellInfoCdma.getCellSignalStrength().getDbm();
            CellIdentityCdma cellIdentity2 = cellInfoCdma.getCellIdentity();
            kotlin.jvm.internal.r.f(cellIdentity2, "getCellIdentity(...)");
            int systemId = cellIdentity2.getSystemId();
            int networkId = cellIdentity2.getNetworkId();
            int basestationId = cellIdentity2.getBasestationId();
            kotlin.jvm.internal.r.g(mcc, "mcc");
            this.f22426a = mcc + '#' + systemId + '#' + networkId + '#' + basestationId;
        } else if (cellInfo instanceof CellInfoWcdma) {
            this.f22428c = i10;
            CellInfoWcdma cellInfoWcdma = (CellInfoWcdma) cellInfo;
            this.f22427b = cellInfoWcdma.getCellSignalStrength().getDbm();
            CellIdentityWcdma cellIdentity3 = cellInfoWcdma.getCellIdentity();
            kotlin.jvm.internal.r.f(cellIdentity3, "getCellIdentity(...)");
            this.f22426a = a(mcc, mnc, cellIdentity3.getLac(), cellIdentity3.getCid(), cellIdentity3.getPsc(), Integer.MAX_VALUE);
        }
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.f22426a);
            int i10 = this.f22427b;
            if (i10 != Integer.MAX_VALUE) {
                jSONObject.put("ss", i10);
            }
            jSONObject.put("nt", this.f22428c);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }
}
