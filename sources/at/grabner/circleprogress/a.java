package at.grabner.circleprogress;

import android.animation.TimeInterpolator;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import java.lang.ref.WeakReference;
/* compiled from: AnimationHandler.java */
/* loaded from: classes.dex */
public class a extends Handler {

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<CircleProgressView> f7475a;

    /* renamed from: b  reason: collision with root package name */
    private float f7476b;

    /* renamed from: c  reason: collision with root package name */
    private long f7477c;

    /* renamed from: d  reason: collision with root package name */
    private long f7478d;

    /* renamed from: e  reason: collision with root package name */
    private TimeInterpolator f7479e;

    /* renamed from: f  reason: collision with root package name */
    private TimeInterpolator f7480f;

    /* renamed from: g  reason: collision with root package name */
    private double f7481g;

    /* renamed from: h  reason: collision with root package name */
    private long f7482h;

    /* compiled from: AnimationHandler.java */
    /* renamed from: at.grabner.circleprogress.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class C0107a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f7483a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f7484b;

        static {
            int[] iArr = new int[AnimationState.values().length];
            f7484b = iArr;
            try {
                iArr[AnimationState.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7484b[AnimationState.SPINNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7484b[AnimationState.END_SPINNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7484b[AnimationState.END_SPINNING_START_ANIMATING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f7484b[AnimationState.ANIMATING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[AnimationMsg.values().length];
            f7483a = iArr2;
            try {
                iArr2[AnimationMsg.START_SPINNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f7483a[AnimationMsg.STOP_SPINNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f7483a[AnimationMsg.SET_VALUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f7483a[AnimationMsg.SET_VALUE_ANIMATED.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f7483a[AnimationMsg.TICK.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(CircleProgressView circleProgressView) {
        super(circleProgressView.getContext().getMainLooper());
        this.f7479e = new DecelerateInterpolator();
        this.f7480f = new AccelerateDecelerateInterpolator();
        this.f7482h = 0L;
        this.f7475a = new WeakReference<>(circleProgressView);
    }

    private boolean a(CircleProgressView circleProgressView) {
        float currentTimeMillis = (float) ((System.currentTimeMillis() - this.f7477c) / circleProgressView.f7467x);
        if (currentTimeMillis > 1.0f) {
            currentTimeMillis = 1.0f;
        }
        float interpolation = this.f7480f.getInterpolation(currentTimeMillis);
        float f10 = circleProgressView.f7449o;
        circleProgressView.f7445m = f10 + ((circleProgressView.f7447n - f10) * interpolation);
        if (currentTimeMillis >= 1.0f) {
            return true;
        }
        return false;
    }

    private void b(CircleProgressView circleProgressView) {
        circleProgressView.B = AnimationState.END_SPINNING;
        f(circleProgressView);
        sendEmptyMessageDelayed(AnimationMsg.TICK.ordinal(), circleProgressView.f7469y - (SystemClock.uptimeMillis() - this.f7482h));
    }

    private void c(CircleProgressView circleProgressView, Message message) {
        circleProgressView.B = AnimationState.END_SPINNING_START_ANIMATING;
        circleProgressView.f7449o = 0.0f;
        circleProgressView.f7447n = ((float[]) message.obj)[1];
        this.f7478d = System.currentTimeMillis();
        this.f7476b = circleProgressView.f7457s;
        sendEmptyMessageDelayed(AnimationMsg.TICK.ordinal(), circleProgressView.f7469y - (SystemClock.uptimeMillis() - this.f7482h));
    }

    private void d(Message message, CircleProgressView circleProgressView) {
        Object obj = message.obj;
        circleProgressView.f7449o = ((float[]) obj)[0];
        circleProgressView.f7447n = ((float[]) obj)[1];
        this.f7477c = System.currentTimeMillis();
        circleProgressView.B = AnimationState.ANIMATING;
        sendEmptyMessageDelayed(AnimationMsg.TICK.ordinal(), circleProgressView.f7469y - (SystemClock.uptimeMillis() - this.f7482h));
    }

    private void e(CircleProgressView circleProgressView) {
        circleProgressView.B = AnimationState.SPINNING;
        float f10 = circleProgressView.f7451p;
        float f11 = circleProgressView.f7445m;
        circleProgressView.f7457s = (360.0f / f10) * f11;
        circleProgressView.f7461u = (360.0f / f10) * f11;
        this.f7478d = System.currentTimeMillis();
        this.f7476b = circleProgressView.f7457s;
        this.f7481g = (circleProgressView.f7459t / circleProgressView.f7463v) * circleProgressView.f7469y * 2.0f;
        sendEmptyMessageDelayed(AnimationMsg.TICK.ordinal(), circleProgressView.f7469y - (SystemClock.uptimeMillis() - this.f7482h));
    }

    private void f(CircleProgressView circleProgressView) {
        this.f7481g = (circleProgressView.f7457s / circleProgressView.f7463v) * circleProgressView.f7469y * 2.0f;
        this.f7478d = System.currentTimeMillis();
        this.f7476b = circleProgressView.f7457s;
    }

    private void h(Message message, CircleProgressView circleProgressView) {
        circleProgressView.f7449o = circleProgressView.f7447n;
        float f10 = ((float[]) message.obj)[0];
        circleProgressView.f7447n = f10;
        circleProgressView.f7445m = f10;
        circleProgressView.B = AnimationState.IDLE;
        circleProgressView.invalidate();
    }

    public void g(TimeInterpolator timeInterpolator) {
        this.f7479e = timeInterpolator;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        CircleProgressView circleProgressView = this.f7475a.get();
        if (circleProgressView == null) {
            return;
        }
        AnimationMsg animationMsg = AnimationMsg.values()[message.what];
        AnimationMsg animationMsg2 = AnimationMsg.TICK;
        if (animationMsg == animationMsg2) {
            removeMessages(animationMsg2.ordinal());
        }
        this.f7482h = SystemClock.uptimeMillis();
        int i10 = C0107a.f7484b[circleProgressView.B.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        if (i10 == 5) {
                            int i11 = C0107a.f7483a[animationMsg.ordinal()];
                            if (i11 != 1) {
                                if (i11 != 3) {
                                    if (i11 != 4) {
                                        if (i11 == 5) {
                                            if (a(circleProgressView)) {
                                                circleProgressView.B = AnimationState.IDLE;
                                                circleProgressView.f7445m = circleProgressView.f7447n;
                                            }
                                            sendEmptyMessageDelayed(animationMsg2.ordinal(), circleProgressView.f7469y - (SystemClock.uptimeMillis() - this.f7482h));
                                            circleProgressView.invalidate();
                                            return;
                                        }
                                        return;
                                    }
                                    this.f7477c = System.currentTimeMillis();
                                    circleProgressView.f7449o = circleProgressView.f7445m;
                                    circleProgressView.f7447n = ((float[]) message.obj)[1];
                                    return;
                                }
                                h(message, circleProgressView);
                                return;
                            }
                            e(circleProgressView);
                            return;
                        }
                        return;
                    }
                    int i12 = C0107a.f7483a[animationMsg.ordinal()];
                    if (i12 != 1) {
                        if (i12 != 3) {
                            if (i12 != 4) {
                                if (i12 == 5) {
                                    if (circleProgressView.f7457s > circleProgressView.f7459t && !circleProgressView.f7471z) {
                                        float currentTimeMillis = (float) ((System.currentTimeMillis() - this.f7478d) / this.f7481g);
                                        if (currentTimeMillis > 1.0f) {
                                            currentTimeMillis = 1.0f;
                                        }
                                        circleProgressView.f7457s = this.f7476b * (1.0f - this.f7479e.getInterpolation(currentTimeMillis));
                                    }
                                    float f10 = circleProgressView.f7461u + circleProgressView.f7463v;
                                    circleProgressView.f7461u = f10;
                                    if (f10 > 360.0f && !circleProgressView.f7471z) {
                                        this.f7477c = System.currentTimeMillis();
                                        circleProgressView.f7471z = true;
                                        f(circleProgressView);
                                    }
                                    if (circleProgressView.f7471z) {
                                        circleProgressView.f7461u = 360.0f;
                                        circleProgressView.f7457s -= circleProgressView.f7463v;
                                        a(circleProgressView);
                                        float currentTimeMillis2 = (float) ((System.currentTimeMillis() - this.f7478d) / this.f7481g);
                                        if (currentTimeMillis2 > 1.0f) {
                                            currentTimeMillis2 = 1.0f;
                                        }
                                        circleProgressView.f7457s = this.f7476b * (1.0f - this.f7479e.getInterpolation(currentTimeMillis2));
                                    }
                                    if (circleProgressView.f7457s < 0.1d) {
                                        circleProgressView.B = AnimationState.ANIMATING;
                                        circleProgressView.invalidate();
                                        circleProgressView.f7471z = false;
                                        circleProgressView.f7457s = circleProgressView.f7459t;
                                    } else {
                                        circleProgressView.invalidate();
                                    }
                                    sendEmptyMessageDelayed(animationMsg2.ordinal(), circleProgressView.f7469y - (SystemClock.uptimeMillis() - this.f7482h));
                                    return;
                                }
                                return;
                            }
                            circleProgressView.f7449o = 0.0f;
                            circleProgressView.f7447n = ((float[]) message.obj)[1];
                            sendEmptyMessageDelayed(animationMsg2.ordinal(), circleProgressView.f7469y - (SystemClock.uptimeMillis() - this.f7482h));
                            return;
                        }
                        circleProgressView.f7471z = false;
                        h(message, circleProgressView);
                        return;
                    }
                    circleProgressView.f7471z = false;
                    e(circleProgressView);
                    return;
                }
                int i13 = C0107a.f7483a[animationMsg.ordinal()];
                if (i13 != 1) {
                    if (i13 != 3) {
                        if (i13 != 4) {
                            if (i13 == 5) {
                                float currentTimeMillis3 = (float) ((System.currentTimeMillis() - this.f7478d) / this.f7481g);
                                if (currentTimeMillis3 > 1.0f) {
                                    currentTimeMillis3 = 1.0f;
                                }
                                float interpolation = this.f7476b * (1.0f - this.f7479e.getInterpolation(currentTimeMillis3));
                                circleProgressView.f7457s = interpolation;
                                circleProgressView.f7461u += circleProgressView.f7463v;
                                if (interpolation < 0.01f) {
                                    circleProgressView.B = AnimationState.IDLE;
                                }
                                sendEmptyMessageDelayed(animationMsg2.ordinal(), circleProgressView.f7469y - (SystemClock.uptimeMillis() - this.f7482h));
                                circleProgressView.invalidate();
                                return;
                            }
                            return;
                        }
                        c(circleProgressView, message);
                        return;
                    }
                    h(message, circleProgressView);
                    return;
                }
                circleProgressView.B = AnimationState.SPINNING;
                sendEmptyMessageDelayed(animationMsg2.ordinal(), circleProgressView.f7469y - (SystemClock.uptimeMillis() - this.f7482h));
                return;
            }
            int i14 = C0107a.f7483a[animationMsg.ordinal()];
            if (i14 != 2) {
                if (i14 != 3) {
                    if (i14 != 4) {
                        if (i14 == 5) {
                            float f11 = circleProgressView.f7457s - circleProgressView.f7459t;
                            float currentTimeMillis4 = (float) ((System.currentTimeMillis() - this.f7478d) / this.f7481g);
                            if (currentTimeMillis4 > 1.0f) {
                                currentTimeMillis4 = 1.0f;
                            }
                            float interpolation2 = this.f7479e.getInterpolation(currentTimeMillis4);
                            if (Math.abs(f11) < 1.0f) {
                                circleProgressView.f7457s = circleProgressView.f7459t;
                            } else {
                                float f12 = circleProgressView.f7457s;
                                float f13 = circleProgressView.f7459t;
                                if (f12 < f13) {
                                    float f14 = this.f7476b;
                                    circleProgressView.f7457s = f14 + ((f13 - f14) * interpolation2);
                                } else {
                                    float f15 = this.f7476b;
                                    circleProgressView.f7457s = f15 - ((f15 - f13) * interpolation2);
                                }
                            }
                            float f16 = circleProgressView.f7461u + circleProgressView.f7463v;
                            circleProgressView.f7461u = f16;
                            if (f16 > 360.0f) {
                                circleProgressView.f7461u = 0.0f;
                            }
                            sendEmptyMessageDelayed(animationMsg2.ordinal(), circleProgressView.f7469y - (SystemClock.uptimeMillis() - this.f7482h));
                            circleProgressView.invalidate();
                            return;
                        }
                        return;
                    }
                    c(circleProgressView, message);
                    return;
                }
                h(message, circleProgressView);
                return;
            }
            b(circleProgressView);
            return;
        }
        int i15 = C0107a.f7483a[animationMsg.ordinal()];
        if (i15 != 1) {
            if (i15 != 3) {
                if (i15 != 4) {
                    if (i15 == 5) {
                        removeMessages(animationMsg2.ordinal());
                        return;
                    }
                    return;
                }
                d(message, circleProgressView);
                return;
            }
            h(message, circleProgressView);
            return;
        }
        e(circleProgressView);
    }

    public void i(TimeInterpolator timeInterpolator) {
        this.f7480f = timeInterpolator;
    }
}
