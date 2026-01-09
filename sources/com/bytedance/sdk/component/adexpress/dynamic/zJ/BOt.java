package com.bytedance.sdk.component.adexpress.dynamic.zJ;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.io;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.microsoft.identity.common.java.eststelemetry.PublicApiId;
/* loaded from: classes.dex */
public class BOt {
    public static ISU Ry(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ qlQ, com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU isu, com.bytedance.sdk.component.adexpress.dynamic.LbE.BOt bOt, com.bytedance.sdk.component.adexpress.tU.yN yNVar) {
        String str = null;
        if (context == null || qlQ == null || isu == null) {
            return null;
        }
        String cD = isu.cD();
        String qv = yNVar.qv();
        cD.hashCode();
        char c10 = 65535;
        switch (cD.hashCode()) {
            case 48:
                if (cD.equals("0")) {
                    c10 = 0;
                    break;
                }
                break;
            case 49:
                if (cD.equals("1")) {
                    c10 = 1;
                    break;
                }
                break;
            case 50:
                if (cD.equals("2")) {
                    c10 = 2;
                    break;
                }
                break;
            case 53:
                if (cD.equals("5")) {
                    c10 = 3;
                    break;
                }
                break;
            case 54:
                if (cD.equals("6")) {
                    c10 = 4;
                    break;
                }
                break;
            case 55:
                if (cD.equals(io.f24811e)) {
                    c10 = 5;
                    break;
                }
                break;
            case 56:
                if (cD.equals("8")) {
                    c10 = 6;
                    break;
                }
                break;
            case 57:
                if (cD.equals("9")) {
                    c10 = 7;
                    break;
                }
                break;
            case 1567:
                if (cD.equals("10")) {
                    c10 = '\b';
                    break;
                }
                break;
            case 1568:
                if (cD.equals("11")) {
                    c10 = '\t';
                    break;
                }
                break;
            case 1569:
                if (cD.equals("12")) {
                    c10 = '\n';
                    break;
                }
                break;
            case 1570:
                if (cD.equals("13")) {
                    c10 = 11;
                    break;
                }
                break;
            case 1571:
                if (cD.equals("14")) {
                    c10 = '\f';
                    break;
                }
                break;
            case 1573:
                if (cD.equals("16")) {
                    c10 = '\r';
                    break;
                }
                break;
            case 1574:
                if (cD.equals("17")) {
                    c10 = 14;
                    break;
                }
                break;
            case 1575:
                if (cD.equals("18")) {
                    c10 = 15;
                    break;
                }
                break;
            case 1598:
                if (cD.equals("20")) {
                    c10 = 16;
                    break;
                }
                break;
            case IronSourceConstants.RV_OPERATIONAL_LOAD_AD /* 1600 */:
                if (cD.equals(PublicApiId.PCA_ACQUIRE_TOKEN_SILENT_ASYNC_WITH_PARAMETERS)) {
                    c10 = 17;
                    break;
                }
                break;
            case IronSourceConstants.RV_OPERATIONAL_LOAD_SUCCESS /* 1601 */:
                if (cD.equals(PublicApiId.SINGLE_ACCOUNT_PCA_ACQUIRE_TOKEN_SILENT_WITH_PARAMETERS)) {
                    c10 = 18;
                    break;
                }
                break;
            case IronSourceConstants.RV_OPERATIONAL_LOAD_FAILED /* 1602 */:
                if (cD.equals(PublicApiId.SINGLE_ACCOUNT_PCA_ACQUIRE_TOKEN_SILENT_ASYNC_WITH_PARAMETERS)) {
                    c10 = 19;
                    break;
                }
                break;
            case 1603:
                if (cD.equals(PublicApiId.SINGLE_ACCOUNT_PCA_ACQUIRE_TOKEN_SILENT_WITH_SCOPES_AUTHORITY)) {
                    c10 = 20;
                    break;
                }
                break;
            case 1607:
                if (cD.equals(PublicApiId.BROKER_ACQUIRE_TOKEN_SILENT_WITH_PARAMETERS_CALLBACK)) {
                    c10 = 21;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return new QlQ(context, qlQ, isu);
            case 1:
                return new zJ(context, qlQ, isu);
            case 2:
                return new tU(context, qlQ, isu);
            case 3:
                if (isu.Jl() == 1) {
                    return new FtF(context, qlQ, isu, isu.Un());
                }
                return new pjf(context, qlQ, isu);
            case 4:
            case '\t':
                return new fzd(context, qlQ, isu);
            case 5:
            case '\f':
                return new AC(context, qlQ, isu);
            case 6:
                return new yN(context, qlQ, isu);
            case 7:
            case '\r':
                return new kj(context, qlQ, isu, cD, bOt.Ry(), bOt.tU(), bOt.LbE(), bOt.ISU());
            case '\b':
                return new LbE(context, qlQ, isu);
            case '\n':
                return new pjf(context, qlQ, isu);
            case 11:
                return new FtF(context, qlQ, isu);
            case 14:
            case 15:
                return new vv(context, qlQ, isu, cD, bOt);
            case 16:
                if (com.bytedance.sdk.component.adexpress.LbE.tU()) {
                    return new jOT(context, qlQ, isu, qv + "static/lotties/glass-swipe/glass-swipe.json", "20");
                }
                if (!TextUtils.isEmpty(qv)) {
                    str = qv + "brush_mask.json";
                }
                return new jOT(context, qlQ, isu, str, "20");
            case 17:
                if (com.bytedance.sdk.component.adexpress.LbE.tU()) {
                    return new jOT(context, qlQ, isu, qv + "static/lotties/202327swiper-up-star/index.json", PublicApiId.PCA_ACQUIRE_TOKEN_SILENT_ASYNC_WITH_PARAMETERS);
                }
                return new ACI(context, qlQ, isu);
            case 18:
                if (!com.bytedance.sdk.component.adexpress.LbE.tU()) {
                    return null;
                }
                return new jOT(context, qlQ, isu, qv + "static/lotties/202327swiper-up-star/click.json", PublicApiId.SINGLE_ACCOUNT_PCA_ACQUIRE_TOKEN_SILENT_WITH_PARAMETERS);
            case 19:
                if (com.bytedance.sdk.component.adexpress.LbE.tU()) {
                    return new Ry(context, qlQ, isu);
                }
                if (!TextUtils.isEmpty(qv)) {
                    str = qv + "swiper_up_star.json";
                }
                return new jOT(context, qlQ, isu, str, PublicApiId.SINGLE_ACCOUNT_PCA_ACQUIRE_TOKEN_SILENT_ASYNC_WITH_PARAMETERS);
            case 20:
                if (!com.bytedance.sdk.component.adexpress.LbE.tU()) {
                    return null;
                }
                return new jOT(context, qlQ, isu, qv + "static/lotties/gesture-slide.json", PublicApiId.SINGLE_ACCOUNT_PCA_ACQUIRE_TOKEN_SILENT_WITH_SCOPES_AUTHORITY);
            case 21:
                return new KN(context, qlQ, isu, bOt.Ry(), bOt.tU(), bOt.LbE(), bOt.ISU());
            default:
                return null;
        }
    }
}
