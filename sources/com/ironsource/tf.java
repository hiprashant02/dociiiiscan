package com.ironsource;

import java.util.ArrayList;
/* loaded from: classes4.dex */
public interface tf {

    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final ArrayList<zb> f27770a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f27771b;

        /* renamed from: c  reason: collision with root package name */
        private int f27772c;

        /* renamed from: d  reason: collision with root package name */
        private Exception f27773d;

        public a(ArrayList<zb> arrayList) {
            this.f27771b = false;
            this.f27772c = -1;
            this.f27770a = arrayList;
        }

        public a a(int i10) {
            return new a(this.f27770a, i10, this.f27771b, this.f27773d);
        }

        public ArrayList<zb> b() {
            return this.f27770a;
        }

        public boolean c() {
            return this.f27771b;
        }

        public String toString() {
            return "EventSendResult{success=" + this.f27771b + ", responseCode=" + this.f27772c + ", exception=" + this.f27773d + '}';
        }

        a(ArrayList<zb> arrayList, int i10, boolean z10, Exception exc) {
            this.f27770a = arrayList;
            this.f27771b = z10;
            this.f27773d = exc;
            this.f27772c = i10;
        }

        public a a(Exception exc) {
            return new a(this.f27770a, this.f27772c, this.f27771b, exc);
        }

        public a a(boolean z10) {
            return new a(this.f27770a, this.f27772c, z10, this.f27773d);
        }

        public String a() {
            if (this.f27771b) {
                return "";
            }
            return "rc=" + this.f27772c + ", ex=" + this.f27773d;
        }
    }

    void a(a aVar);
}
