package w9;

import com.github.barteksc.pdfviewer.util.FitPolicy;
import com.shockwave.pdfium.util.Size;
import com.shockwave.pdfium.util.SizeF;
/* compiled from: PageSizeCalculator.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private FitPolicy f54171a;

    /* renamed from: b  reason: collision with root package name */
    private final Size f54172b;

    /* renamed from: c  reason: collision with root package name */
    private final Size f54173c;

    /* renamed from: d  reason: collision with root package name */
    private final Size f54174d;

    /* renamed from: e  reason: collision with root package name */
    private SizeF f54175e;

    /* renamed from: f  reason: collision with root package name */
    private SizeF f54176f;

    /* renamed from: g  reason: collision with root package name */
    private float f54177g;

    /* renamed from: h  reason: collision with root package name */
    private float f54178h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f54179i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PageSizeCalculator.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f54180a;

        static {
            int[] iArr = new int[FitPolicy.values().length];
            f54180a = iArr;
            try {
                iArr[FitPolicy.HEIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f54180a[FitPolicy.BOTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public c(FitPolicy fitPolicy, Size size, Size size2, Size size3, boolean z10) {
        this.f54171a = fitPolicy;
        this.f54172b = size;
        this.f54173c = size2;
        this.f54174d = size3;
        this.f54179i = z10;
        b();
    }

    private void b() {
        int i10 = a.f54180a[this.f54171a.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                SizeF e10 = e(this.f54172b, this.f54174d.getWidth());
                this.f54175e = e10;
                this.f54177g = e10.getWidth() / this.f54172b.getWidth();
                Size size = this.f54173c;
                this.f54176f = e(size, size.getWidth() * this.f54177g);
                return;
            }
            float width = c(this.f54172b, this.f54174d.getWidth(), this.f54174d.getHeight()).getWidth() / this.f54172b.getWidth();
            Size size2 = this.f54173c;
            SizeF c10 = c(size2, size2.getWidth() * width, this.f54174d.getHeight());
            this.f54176f = c10;
            this.f54178h = c10.getHeight() / this.f54173c.getHeight();
            SizeF c11 = c(this.f54172b, this.f54174d.getWidth(), this.f54172b.getHeight() * this.f54178h);
            this.f54175e = c11;
            this.f54177g = c11.getWidth() / this.f54172b.getWidth();
            return;
        }
        SizeF d10 = d(this.f54173c, this.f54174d.getHeight());
        this.f54176f = d10;
        this.f54178h = d10.getHeight() / this.f54173c.getHeight();
        Size size3 = this.f54172b;
        this.f54175e = d(size3, size3.getHeight() * this.f54178h);
    }

    private SizeF c(Size size, float f10, float f11) {
        float width = size.getWidth() / size.getHeight();
        float floor = (float) Math.floor(f10 / width);
        if (floor > f11) {
            f10 = (float) Math.floor(width * f11);
        } else {
            f11 = floor;
        }
        return new SizeF(f10, f11);
    }

    private SizeF d(Size size, float f10) {
        return new SizeF((float) Math.floor(f10 / (size.getHeight() / size.getWidth())), f10);
    }

    private SizeF e(Size size, float f10) {
        return new SizeF(f10, (float) Math.floor(f10 / (size.getWidth() / size.getHeight())));
    }

    public SizeF a(Size size) {
        float width;
        float height;
        if (size.getWidth() > 0 && size.getHeight() > 0) {
            if (this.f54179i) {
                width = this.f54174d.getWidth();
            } else {
                width = size.getWidth() * this.f54177g;
            }
            if (this.f54179i) {
                height = this.f54174d.getHeight();
            } else {
                height = size.getHeight() * this.f54178h;
            }
            int i10 = a.f54180a[this.f54171a.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    return e(size, width);
                }
                return c(size, width, height);
            }
            return d(size, height);
        }
        return new SizeF(0.0f, 0.0f);
    }

    public SizeF f() {
        return this.f54176f;
    }

    public SizeF g() {
        return this.f54175e;
    }
}
