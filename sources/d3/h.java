package d3;
/* compiled from: IntegerArrayAdapter.java */
/* loaded from: classes.dex */
public final class h implements a<int[]> {
    @Override // d3.a
    public int a() {
        return 4;
    }

    @Override // d3.a
    /* renamed from: c */
    public int b(int[] iArr) {
        return iArr.length;
    }

    @Override // d3.a
    /* renamed from: d */
    public int[] newArray(int i10) {
        return new int[i10];
    }

    @Override // d3.a
    public String getTag() {
        return "IntegerArrayPool";
    }
}
