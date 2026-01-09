package com.ironsource;
/* loaded from: classes4.dex */
public enum te {
    SendEvent(0),
    NativeController(1);
    

    /* renamed from: b  reason: collision with root package name */
    public static final a f27765b = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final int f27769a;

    /* loaded from: classes4.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final te a(int i10) {
            te teVar;
            boolean z10;
            te[] values = te.values();
            int length = values.length;
            int i11 = 0;
            while (true) {
                if (i11 < length) {
                    teVar = values[i11];
                    if (teVar.b() == i10) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        break;
                    }
                    i11++;
                } else {
                    teVar = null;
                    break;
                }
            }
            if (teVar == null) {
                return te.SendEvent;
            }
            return teVar;
        }
    }

    te(int i10) {
        this.f27769a = i10;
    }

    public final int b() {
        return this.f27769a;
    }
}
