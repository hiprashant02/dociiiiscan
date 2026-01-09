package com.ironsource;
/* loaded from: classes4.dex */
public enum us {
    Off(0),
    CurrentlyLoadedAds(1),
    CurrentlyLoadedAdsAndFullHistory(2);
    

    /* renamed from: b  reason: collision with root package name */
    public static final a f27984b = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final int f27989a;

    /* loaded from: classes4.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final us a(int i10) {
            us usVar;
            boolean z10;
            us[] values = us.values();
            int length = values.length;
            int i11 = 0;
            while (true) {
                if (i11 < length) {
                    usVar = values[i11];
                    if (usVar.f27989a == i10) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        break;
                    }
                    i11++;
                } else {
                    usVar = null;
                    break;
                }
            }
            if (usVar == null) {
                return us.CurrentlyLoadedAds;
            }
            return usVar;
        }
    }

    us(int i10) {
        this.f27989a = i10;
    }

    public final int b() {
        return this.f27989a;
    }
}
