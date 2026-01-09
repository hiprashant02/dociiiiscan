package com.ironsource;
/* loaded from: classes4.dex */
public enum xi {
    NonBidder(1),
    Bidder(2),
    NotSupported(-1);
    

    /* renamed from: b  reason: collision with root package name */
    public static final a f28379b = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final int f28384a;

    /* loaded from: classes4.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final xi a(int i10) {
            xi xiVar;
            boolean z10;
            xi[] values = xi.values();
            int length = values.length;
            int i11 = 0;
            while (true) {
                if (i11 < length) {
                    xiVar = values[i11];
                    if (xiVar.f28384a == i10) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        break;
                    }
                    i11++;
                } else {
                    xiVar = null;
                    break;
                }
            }
            if (xiVar == null) {
                return xi.NotSupported;
            }
            return xiVar;
        }
    }

    xi(int i10) {
        this.f28384a = i10;
    }

    public final int b() {
        return this.f28384a;
    }

    public final boolean b(xi instanceType) {
        kotlin.jvm.internal.r.g(instanceType, "instanceType");
        return instanceType.b() == this.f28384a;
    }
}
