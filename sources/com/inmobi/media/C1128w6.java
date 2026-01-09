package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
/* renamed from: com.inmobi.media.w6  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1128w6 extends Ic {

    /* renamed from: d  reason: collision with root package name */
    public final byte[] f23079d;

    /* renamed from: e  reason: collision with root package name */
    public final long f23080e;

    /* renamed from: f  reason: collision with root package name */
    public final InterfaceC0879f5 f23081f;

    /* renamed from: g  reason: collision with root package name */
    public final WeakReference f23082g;

    /* renamed from: h  reason: collision with root package name */
    public short f23083h;

    /* renamed from: i  reason: collision with root package name */
    public String f23084i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1128w6(Q0 adUnit, C1131w9 oAManager, byte[] response, long j10, InterfaceC0879f5 interfaceC0879f5) {
        super(adUnit, (byte) 3);
        kotlin.jvm.internal.r.g(adUnit, "adUnit");
        kotlin.jvm.internal.r.g(oAManager, "oAManager");
        kotlin.jvm.internal.r.g(response, "response");
        this.f23079d = response;
        this.f23080e = j10;
        this.f23081f = interfaceC0879f5;
        this.f23082g = new WeakReference(oAManager);
    }

    @Override // com.inmobi.media.Ic
    public final void a(Object obj) {
        HashMap i10;
        C1136x0 c1136x0 = (C1136x0) obj;
        InterfaceC0879f5 interfaceC0879f5 = this.f23081f;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("LoadWithResponseWorker", "onComplete");
        }
        C1131w9 c1131w9 = (C1131w9) this.f23082g.get();
        if (c1131w9 == null) {
            InterfaceC0879f5 interfaceC0879f52 = this.f23081f;
            if (interfaceC0879f52 != null) {
                ((C0894g5) interfaceC0879f52).b("LoadWithResponseWorker", "oAManager is null");
            }
        } else if (c1136x0 == null) {
            short s10 = this.f23083h;
            if (s10 != 0) {
                i10 = yj.m0.i(xj.u.a("errorCode", Short.valueOf(s10)));
                String str = this.f23084i;
                if (str != null) {
                    i10.put("reason", str);
                }
                c1131w9.f23090a.b((Map<String, Object>) i10);
            }
            c1131w9.f23090a.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), (short) 0);
            InterfaceC0879f5 interfaceC0879f53 = this.f23081f;
            if (interfaceC0879f53 != null) {
                ((C0894g5) interfaceC0879f53).b("LoadWithResponseWorker", "adSet null. fail with error code - " + ((int) this.f23083h));
            }
        } else {
            InterfaceC0879f5 interfaceC0879f54 = this.f23081f;
            if (interfaceC0879f54 != null) {
                ((C0894g5) interfaceC0879f54).c("LoadWithResponseWorker", "loading response");
            }
            c1131w9.f23090a.b(c1136x0);
        }
    }

    @Override // com.inmobi.media.E1
    public final void c() {
        Q0 q02;
        super.c();
        InterfaceC0879f5 interfaceC0879f5 = this.f23081f;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).b("LoadWithResponseWorker", "Encountered OOM");
        }
        C1131w9 c1131w9 = (C1131w9) this.f23082g.get();
        if (c1131w9 != null && (q02 = c1131w9.f23090a) != null) {
            q02.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY), (short) 2146);
        }
    }

    @Override // com.inmobi.media.E1
    public final void a() {
        InterfaceC0879f5 interfaceC0879f5 = this.f23081f;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("LoadWithResponseWorker", "execute task start");
        }
        C1131w9 c1131w9 = (C1131w9) this.f23082g.get();
        if (c1131w9 == null) {
            InterfaceC0879f5 interfaceC0879f52 = this.f23081f;
            if (interfaceC0879f52 != null) {
                ((C0894g5) interfaceC0879f52).b("LoadWithResponseWorker", "OAManager null. failing.");
            }
            this.f23083h = (short) 2142;
            b(null);
            return;
        }
        InterfaceC0879f5 interfaceC0879f53 = this.f23081f;
        if (interfaceC0879f53 != null) {
            ((C0894g5) interfaceC0879f53).a("LoadWithResponseWorker", "getting network response from byte array");
        }
        byte[] value = this.f23079d;
        kotlin.jvm.internal.r.g(value, "response");
        C0988m9 mResponse = new C0988m9();
        kotlin.jvm.internal.r.g(value, "value");
        if (value.length == 0) {
            mResponse.f22719b = new byte[0];
        } else {
            byte[] bArr = new byte[value.length];
            mResponse.f22719b = bArr;
            System.arraycopy(value, 0, bArr, 0, value.length);
        }
        kotlin.jvm.internal.r.g(mResponse, "mResponse");
        C0928i9 c0928i9 = mResponse.f22720c;
        if (c0928i9 != null) {
            switch (T.f21970a[c0928i9.f22567a.ordinal()]) {
                case 1:
                    new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE);
                    break;
                case 2:
                    InMobiAdRequestStatus inMobiAdRequestStatus = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_INVALID);
                    C0928i9 c0928i92 = mResponse.f22720c;
                    String str = c0928i92 != null ? c0928i92.f22568b : null;
                    if (str != null) {
                        inMobiAdRequestStatus.setCustomMessage(str);
                        break;
                    }
                    break;
                case 3:
                    new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_TIMED_OUT);
                    break;
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.SERVER_ERROR);
                    break;
                case 9:
                    new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.GDPR_COMPLIANCE_ENFORCED);
                    break;
                default:
                    new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR);
                    break;
            }
        }
        try {
            InterfaceC0879f5 interfaceC0879f54 = this.f23081f;
            if (interfaceC0879f54 != null) {
                ((C0894g5) interfaceC0879f54).a("LoadWithResponseWorker", "start parsing response");
            }
            JSONObject jsonResponse = new JSONObject(mResponse.a());
            long j10 = jsonResponse.getLong(com.ironsource.b9.f23485j);
            if (this.f23080e == j10) {
                InterfaceC0879f5 interfaceC0879f55 = this.f23081f;
                if (interfaceC0879f55 != null) {
                    ((C0894g5) interfaceC0879f55).e("placementID", String.valueOf(j10));
                }
                InterfaceC0879f5 interfaceC0879f56 = this.f23081f;
                if (interfaceC0879f56 != null) {
                    ((C0894g5) interfaceC0879f56).a("LoadWithResponseWorker", "placement id match - success");
                }
                A0 p10 = c1131w9.f23090a.p();
                p10.getClass();
                kotlin.jvm.internal.r.g(jsonResponse, "jsonResponse");
                b(p10.a(jsonResponse));
                return;
            }
            InterfaceC0879f5 interfaceC0879f57 = this.f23081f;
            if (interfaceC0879f57 != null) {
                ((C0894g5) interfaceC0879f57).b("LoadWithResponseWorker", "Placement Id of Request and response doesn't match");
            }
            this.f23083h = (short) 2144;
            throw new K(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), this.f23083h);
        } catch (K e10) {
            this.f23083h = e10.f21602b;
            InterfaceC0879f5 interfaceC0879f58 = this.f23081f;
            if (interfaceC0879f58 != null) {
                String e11 = Q0.e();
                kotlin.jvm.internal.r.f(e11, "<get-TAG>(...)");
                ((C0894g5) interfaceC0879f58).a(e11, "Exception while parsing OAResponse", e10);
            }
            b(null);
        } catch (JSONException e12) {
            this.f23083h = (short) 2145;
            this.f23084i = e12.getMessage();
            InterfaceC0879f5 interfaceC0879f59 = this.f23081f;
            if (interfaceC0879f59 != null) {
                String e13 = Q0.e();
                kotlin.jvm.internal.r.f(e13, "<get-TAG>(...)");
                ((C0894g5) interfaceC0879f59).a(e13, "Exception while parsing OAResponse", e12);
            }
            b(null);
        }
    }
}
