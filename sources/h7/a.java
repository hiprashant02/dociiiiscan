package h7;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import com.cv.docscanner.R;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.DoodleBrushModeEnum;
import d7.e;
import e7.c;
import l7.g;
import z6.g0;
import z6.w;
/* compiled from: BrushDrawer.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final double f44322a;

    /* renamed from: b  reason: collision with root package name */
    private final double f44323b;

    /* renamed from: c  reason: collision with root package name */
    private final int f44324c;

    /* renamed from: d  reason: collision with root package name */
    private final c f44325d;

    /* renamed from: e  reason: collision with root package name */
    private g f44326e;

    /* renamed from: g  reason: collision with root package name */
    private Paint f44328g;

    /* renamed from: h  reason: collision with root package name */
    private y6.c f44329h;

    /* renamed from: i  reason: collision with root package name */
    private w f44330i;

    /* renamed from: j  reason: collision with root package name */
    private g0 f44331j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f44332k = true;

    /* renamed from: f  reason: collision with root package name */
    private Bitmap f44327f = a();

    public a(c cVar, g gVar) {
        this.f44325d = cVar;
        this.f44326e = gVar;
        double d10 = cVar.f41919a;
        this.f44322a = d10;
        this.f44323b = d10;
        int ceil = (int) Math.ceil(255.0d / (((d10 / (Math.max(cVar.f41926h, gVar.g(1.0d)) * 2.0d)) * (1.0d - cVar.f41920b)) + 1.0d));
        this.f44324c = ceil;
        Paint paint = new Paint();
        this.f44328g = paint;
        paint.setAntiAlias(true);
        this.f44328g.setFilterBitmap(true);
        this.f44328g.setAlpha(ceil);
    }

    public Bitmap a() {
        Bitmap a10 = l7.a.c().a((int) Math.ceil(this.f44326e.c(this.f44325d.f41919a * 2.0d)), (int) Math.ceil(this.f44326e.c(this.f44325d.f41919a * 2.0d)), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(a10);
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        float c10 = (float) this.f44326e.c(this.f44325d.f41919a);
        paint.setShader(new RadialGradient(c10, c10, c10, new int[]{-1, 16777215}, new float[]{(float) this.f44325d.f41920b, 1.0f}, Shader.TileMode.CLAMP));
        paint.setAlpha(this.f44325d.f41921c);
        canvas.drawCircle(c10, c10, c10, paint);
        Bitmap copy = a10.copy(Bitmap.Config.ARGB_8888, false);
        l7.a.c().e(a10);
        return copy;
    }

    public e b() {
        DoodleBrushModeEnum doodleBrushModeEnum = this.f44325d.f41925g;
        if (doodleBrushModeEnum == DoodleBrushModeEnum.STAMP) {
            this.f44331j.o();
            this.f44331j.r(c());
            this.f44331j.q(0.0f, 0.0f, 0.0f, this.f44325d.f41924f);
            this.f44331j.s((float) this.f44326e.c(this.f44325d.f41923e * 2.0d));
            return this.f44331j;
        } else if (doodleBrushModeEnum == DoodleBrushModeEnum.ERASE) {
            this.f44330i.o();
            this.f44330i.r(this.f44329h);
            this.f44330i.q(Color.red(this.f44325d.f41922d) / 255.0f, Color.green(this.f44325d.f41922d) / 255.0f, Color.blue(this.f44325d.f41922d) / 255.0f, (float) this.f44325d.f41920b);
            this.f44330i.s((float) this.f44326e.c(this.f44325d.f41919a * 5.0d));
            return this.f44330i;
        } else {
            this.f44330i.o();
            this.f44330i.r(this.f44329h);
            this.f44330i.q(Color.red(this.f44325d.f41922d) / 255.0f, Color.green(this.f44325d.f41922d) / 255.0f, Color.blue(this.f44325d.f41922d) / 255.0f, (float) this.f44325d.f41920b);
            this.f44330i.s((float) this.f44326e.c(this.f44325d.f41919a * 2.0d));
            return this.f44330i;
        }
    }

    public y6.c c() {
        Bitmap bitmap = this.f44327f;
        if (bitmap != null) {
            bitmap.recycle();
        }
        Bitmap decodeResource = BitmapFactory.decodeResource(com.cv.lufick.common.helper.c.d().getResources(), R.drawable.coine1);
        this.f44327f = decodeResource;
        this.f44329h.A(decodeResource);
        return this.f44329h;
    }

    public void d() {
        if (this.f44332k) {
            this.f44332k = false;
            y6.c cVar = new y6.c();
            this.f44329h = cVar;
            cVar.t(9729, 33071);
            this.f44329h.A(this.f44327f);
            this.f44330i = new w();
            this.f44331j = new g0();
        }
    }
}
