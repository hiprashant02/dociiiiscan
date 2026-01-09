package com.inmobi.media;

import android.view.MotionEvent;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
/* loaded from: classes4.dex */
public final class Z6 {

    /* renamed from: a  reason: collision with root package name */
    public final Ya f22194a;

    /* renamed from: b  reason: collision with root package name */
    public final String f22195b;

    /* renamed from: c  reason: collision with root package name */
    public float f22196c;

    /* renamed from: d  reason: collision with root package name */
    public float f22197d;

    /* renamed from: e  reason: collision with root package name */
    public float f22198e;

    /* renamed from: f  reason: collision with root package name */
    public float f22199f;

    /* renamed from: g  reason: collision with root package name */
    public int f22200g;

    /* renamed from: h  reason: collision with root package name */
    public int f22201h;

    /* renamed from: i  reason: collision with root package name */
    public float f22202i;

    /* renamed from: j  reason: collision with root package name */
    public JSONArray f22203j;

    /* renamed from: k  reason: collision with root package name */
    public MotionEvent f22204k;

    /* renamed from: l  reason: collision with root package name */
    public int f22205l;

    public Z6(Ya mListener) {
        kotlin.jvm.internal.r.g(mListener, "mListener");
        this.f22194a = mListener;
        this.f22195b = Z6.class.getSimpleName();
        this.f22205l = Integer.MAX_VALUE;
        this.f22200g = -1;
        this.f22201h = -1;
    }

    public final void a(MotionEvent endEvent) {
        List m10;
        Integer num;
        String j10;
        List m11;
        float f10;
        float f11;
        float f12;
        String str;
        List m12;
        String j11;
        List m13;
        List m14;
        List m15;
        List m16;
        String j12;
        kotlin.jvm.internal.r.g(endEvent, "event");
        int actionMasked = endEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6) {
                                String TAG = this.f22195b;
                                kotlin.jvm.internal.r.f(TAG, "TAG");
                                endEvent.toString();
                                this.f22201h = -1;
                                if (this.f22202i <= 30.0f) {
                                    str = " \n ";
                                } else {
                                    MotionEvent initialEvent = this.f22204k;
                                    if (initialEvent != null) {
                                        Ya ya2 = this.f22194a;
                                        kotlin.jvm.internal.r.g(this, "movementGestureDetector");
                                        kotlin.jvm.internal.r.g(initialEvent, "initialEvent");
                                        kotlin.jvm.internal.r.g(endEvent, "endEvent");
                                        if (!ya2.getRenderingConfig().getSupportedGestures().contains(3)) {
                                            InterfaceC0879f5 interfaceC0879f5 = ya2.f22137i;
                                            if (interfaceC0879f5 != null) {
                                                String TAG2 = Ya.P0;
                                                kotlin.jvm.internal.r.f(TAG2, "TAG");
                                                ((C0894g5) interfaceC0879f5).c(TAG2, "Rotation gesture is disabled from config");
                                            }
                                        } else {
                                            InterfaceC0879f5 interfaceC0879f52 = ya2.f22137i;
                                            if (interfaceC0879f52 != null) {
                                                String str2 = Ya.P0;
                                                StringBuilder a10 = AbstractC0940j6.a(str2, "TAG", " Rotation detected ");
                                                a10.append(this.f22202i);
                                                a10.append(" \n ");
                                                a10.append(initialEvent);
                                                a10.append(" \n ");
                                                a10.append(endEvent);
                                                j12 = kotlin.text.n.j(a10.toString());
                                                ((C0894g5) interfaceC0879f52).a(str2, j12);
                                            }
                                            JSONArray jSONArray = new JSONArray();
                                            str = " \n ";
                                            m13 = yj.r.m(Integer.valueOf(AbstractC1152y2.c(initialEvent.getX())), Integer.valueOf(AbstractC1152y2.c(initialEvent.getY())));
                                            jSONArray.put(new JSONArray((Collection) m13));
                                            m14 = yj.r.m(Integer.valueOf(AbstractC1152y2.c(initialEvent.getX(1))), Integer.valueOf(AbstractC1152y2.c(initialEvent.getY(1))));
                                            jSONArray.put(new JSONArray((Collection) m14));
                                            m15 = yj.r.m(Integer.valueOf(AbstractC1152y2.c(endEvent.getX())), Integer.valueOf(AbstractC1152y2.c(endEvent.getY())));
                                            jSONArray.put(new JSONArray((Collection) m15));
                                            m16 = yj.r.m(Integer.valueOf(AbstractC1152y2.c(endEvent.getX(1))), Integer.valueOf(AbstractC1152y2.c(endEvent.getY(1))));
                                            jSONArray.put(new JSONArray((Collection) m16));
                                            ya2.b("window.imraidview.onGestureDetected('3', '" + jSONArray + "');");
                                            this.f22202i = 0.0f;
                                        }
                                    }
                                    str = " \n ";
                                    this.f22202i = 0.0f;
                                }
                                float x10 = endEvent.getX() - endEvent.getX(1);
                                float y10 = endEvent.getY() - endEvent.getY(1);
                                if (Math.abs(((int) Math.sqrt((y10 * y10) + (x10 * x10))) - this.f22205l) > 500) {
                                    MotionEvent initialEvent2 = this.f22204k;
                                    if (initialEvent2 != null) {
                                        Ya ya3 = this.f22194a;
                                        kotlin.jvm.internal.r.g(this, "movementGestureDetector");
                                        kotlin.jvm.internal.r.g(initialEvent2, "initialEvent");
                                        kotlin.jvm.internal.r.g(endEvent, "endEvent");
                                        if (!ya3.getRenderingConfig().getSupportedGestures().contains(4)) {
                                            InterfaceC0879f5 interfaceC0879f53 = ya3.f22137i;
                                            if (interfaceC0879f53 != null) {
                                                String TAG3 = Ya.P0;
                                                kotlin.jvm.internal.r.f(TAG3, "TAG");
                                                ((C0894g5) interfaceC0879f53).c(TAG3, "Pinch gesture is disabled from config");
                                            }
                                        } else {
                                            InterfaceC0879f5 interfaceC0879f54 = ya3.f22137i;
                                            if (interfaceC0879f54 != null) {
                                                String TAG4 = Ya.P0;
                                                kotlin.jvm.internal.r.f(TAG4, "TAG");
                                                j11 = kotlin.text.n.j(" onScaleDetected\n " + initialEvent2 + str + endEvent);
                                                ((C0894g5) interfaceC0879f54).a(TAG4, j11);
                                            }
                                            JSONArray jSONArray2 = new JSONArray();
                                            float f13 = 2;
                                            m12 = yj.r.m(Integer.valueOf(AbstractC1152y2.c((endEvent.getX(1) + endEvent.getX()) / f13)), Integer.valueOf(AbstractC1152y2.c((endEvent.getY(1) + endEvent.getY()) / f13)));
                                            jSONArray2.put(new JSONArray((Collection) m12));
                                            ya3.b("window.imraidview.onGestureDetected('4', '" + jSONArray2 + "');");
                                        }
                                    }
                                    this.f22205l = Integer.MAX_VALUE;
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        String TAG5 = this.f22195b;
                        kotlin.jvm.internal.r.f(TAG5, "TAG");
                        endEvent.toString();
                        this.f22201h = endEvent.getPointerId(endEvent.getActionIndex());
                        this.f22204k = MotionEvent.obtain(endEvent);
                        int findPointerIndex = endEvent.findPointerIndex(this.f22200g);
                        int findPointerIndex2 = endEvent.findPointerIndex(this.f22201h);
                        if (findPointerIndex >= 0) {
                            this.f22198e = endEvent.getX(findPointerIndex);
                            this.f22199f = endEvent.getY(findPointerIndex);
                        } else {
                            C1127w5 c1127w5 = C1127w5.f23075a;
                            C0846d2 event = new C0846d2(new IllegalArgumentException("Index for mPtrID1=" + this.f22200g + " is " + findPointerIndex + " | Pointer count=" + endEvent.getPointerCount()));
                            kotlin.jvm.internal.r.g(event, "event");
                            C1127w5.f23078d.a(event);
                        }
                        if (findPointerIndex2 >= 0) {
                            this.f22196c = endEvent.getX(findPointerIndex2);
                            this.f22197d = endEvent.getY(findPointerIndex2);
                        } else {
                            C1127w5 c1127w52 = C1127w5.f23075a;
                            C0846d2 event2 = new C0846d2(new IllegalArgumentException("Index for mPtrID2=" + this.f22201h + " is " + findPointerIndex2 + " | Pointer count=" + endEvent.getPointerCount()));
                            kotlin.jvm.internal.r.g(event2, "event");
                            C1127w5.f23078d.a(event2);
                        }
                        float f14 = this.f22198e - this.f22196c;
                        float f15 = this.f22199f - this.f22197d;
                        this.f22205l = (int) Math.sqrt((f15 * f15) + (f14 * f14));
                        return;
                    }
                    String TAG6 = this.f22195b;
                    kotlin.jvm.internal.r.f(TAG6, "TAG");
                    endEvent.toString();
                    this.f22200g = -1;
                    this.f22201h = -1;
                    return;
                }
                float f16 = 0.0f;
                JSONArray jSONArray3 = this.f22203j;
                int i10 = this.f22200g;
                if (i10 != -1 && this.f22201h != -1) {
                    int findPointerIndex3 = endEvent.findPointerIndex(i10);
                    int findPointerIndex4 = endEvent.findPointerIndex(this.f22201h);
                    if (findPointerIndex3 >= 0) {
                        f11 = endEvent.getX(findPointerIndex3);
                        f10 = endEvent.getY(findPointerIndex3);
                    } else {
                        C1127w5 c1127w53 = C1127w5.f23075a;
                        C0846d2 event3 = new C0846d2(new IllegalArgumentException("Index for mPtrID1=" + this.f22200g + " is " + findPointerIndex3 + " | Pointer count=" + endEvent.getPointerCount()));
                        kotlin.jvm.internal.r.g(event3, "event");
                        C1127w5.f23078d.a(event3);
                        f10 = 0.0f;
                        f11 = 0.0f;
                    }
                    if (findPointerIndex4 >= 0) {
                        float x11 = endEvent.getX(findPointerIndex4);
                        f16 = endEvent.getY(findPointerIndex4);
                        f12 = x11;
                    } else {
                        C1127w5 c1127w54 = C1127w5.f23075a;
                        C0846d2 event4 = new C0846d2(new IllegalArgumentException("Index for mPtrID1=" + this.f22201h + " is " + findPointerIndex4 + " | Pointer count=" + endEvent.getPointerCount()));
                        kotlin.jvm.internal.r.g(event4, "event");
                        C1127w5.f23078d.a(event4);
                        f12 = 0.0f;
                    }
                    float degrees = ((float) Math.toDegrees(((float) Math.atan2(this.f22197d - this.f22199f, this.f22196c - this.f22198e)) - ((float) Math.atan2(f16 - f10, f12 - f11)))) % 360;
                    if (degrees < -180.0f) {
                        degrees += 360.0f;
                    }
                    if (degrees > 180.0f) {
                        degrees -= 360.0f;
                    }
                    this.f22202i = Math.abs(degrees);
                    return;
                } else if (i10 != -1 && jSONArray3 != null && jSONArray3.length() > 0 && jSONArray3.length() < 50) {
                    try {
                        int c10 = AbstractC1152y2.c(endEvent.getX());
                        int c11 = AbstractC1152y2.c(endEvent.getY());
                        JSONArray jSONArray4 = jSONArray3.getJSONArray(jSONArray3.length() - 1);
                        m11 = yj.r.m(Integer.valueOf(c10), Integer.valueOf(c11));
                        JSONArray jSONArray5 = new JSONArray((Collection) m11);
                        float f17 = jSONArray4.getInt(0) - jSONArray5.getInt(0);
                        float f18 = jSONArray4.getInt(1) - jSONArray5.getInt(1);
                        if (((int) Math.sqrt((f18 * f18) + (f17 * f17))) > 100) {
                            jSONArray3.put(jSONArray5);
                            return;
                        }
                        return;
                    } catch (JSONException unused) {
                        return;
                    }
                } else {
                    return;
                }
            }
            String TAG7 = this.f22195b;
            kotlin.jvm.internal.r.f(TAG7, "TAG");
            endEvent.toString();
            this.f22200g = -1;
            JSONArray jSONArray6 = this.f22203j;
            if (jSONArray6 != null && jSONArray6.length() > 5) {
                Ya ya4 = this.f22194a;
                kotlin.jvm.internal.r.g(this, "movementGestureDetector");
                if (!ya4.getRenderingConfig().getSupportedGestures().contains(2)) {
                    InterfaceC0879f5 interfaceC0879f55 = ya4.f22137i;
                    if (interfaceC0879f55 != null) {
                        String TAG8 = Ya.P0;
                        kotlin.jvm.internal.r.f(TAG8, "TAG");
                        ((C0894g5) interfaceC0879f55).c(TAG8, "Pan gesture is disabled from config");
                    }
                } else {
                    InterfaceC0879f5 interfaceC0879f56 = ya4.f22137i;
                    if (interfaceC0879f56 != null) {
                        String str3 = Ya.P0;
                        StringBuilder a11 = AbstractC0940j6.a(str3, "TAG", "onPanDetected\n ");
                        JSONArray jSONArray7 = this.f22203j;
                        if (jSONArray7 != null) {
                            num = Integer.valueOf(jSONArray7.length());
                        } else {
                            num = null;
                        }
                        a11.append(num);
                        a11.append(" \n ");
                        a11.append(this.f22203j);
                        j10 = kotlin.text.n.j(a11.toString());
                        ((C0894g5) interfaceC0879f56).a(str3, j10);
                    }
                    ya4.b("window.imraidview.onGestureDetected('2', '" + this.f22203j + "');");
                }
                this.f22203j = new JSONArray();
                return;
            }
            return;
        }
        String TAG9 = this.f22195b;
        kotlin.jvm.internal.r.f(TAG9, "TAG");
        endEvent.toString();
        this.f22200g = endEvent.getPointerId(endEvent.getActionIndex());
        this.f22203j = new JSONArray();
        m10 = yj.r.m(Integer.valueOf(AbstractC1152y2.c(endEvent.getX())), Integer.valueOf(AbstractC1152y2.c(endEvent.getY())));
        JSONArray jSONArray8 = new JSONArray((Collection) m10);
        JSONArray jSONArray9 = this.f22203j;
        if (jSONArray9 != null) {
            jSONArray9.put(jSONArray8);
        }
    }
}
