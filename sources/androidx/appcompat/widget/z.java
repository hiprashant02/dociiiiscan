package androidx.appcompat.widget;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
/* compiled from: AppCompatTextClassifierHelper.java */
/* loaded from: classes.dex */
final class z {

    /* renamed from: a  reason: collision with root package name */
    private TextView f1839a;

    /* renamed from: b  reason: collision with root package name */
    private TextClassifier f1840b;

    /* compiled from: AppCompatTextClassifierHelper.java */
    /* loaded from: classes.dex */
    private static final class a {
        static TextClassifier a(TextView textView) {
            TextClassifier textClassifier;
            TextClassifier textClassifier2;
            TextClassificationManager a10 = w.a(textView.getContext().getSystemService(TextClassificationManager.class));
            if (a10 != null) {
                textClassifier2 = a10.getTextClassifier();
                return textClassifier2;
            }
            textClassifier = TextClassifier.NO_OP;
            return textClassifier;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public z(TextView textView) {
        this.f1839a = (TextView) androidx.core.util.i.g(textView);
    }

    public TextClassifier a() {
        TextClassifier textClassifier = this.f1840b;
        if (textClassifier == null) {
            return a.a(this.f1839a);
        }
        return textClassifier;
    }

    public void b(TextClassifier textClassifier) {
        this.f1840b = textClassifier;
    }
}
