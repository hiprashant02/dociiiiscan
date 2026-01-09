package ch;
/* compiled from: DragDropUtil.java */
/* loaded from: classes2.dex */
public class a {
    public static void a(tg.a aVar, int i10, int i11) {
        if (i10 >= i11) {
            for (int i12 = i10 - 1; i12 >= i11; i12--) {
                aVar.C(i12, i12 + 1);
            }
            return;
        }
        while (true) {
            i10++;
            if (i10 <= i11) {
                aVar.C(i10, i10 - 1);
            } else {
                return;
            }
        }
    }
}
