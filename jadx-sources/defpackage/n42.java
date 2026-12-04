package defpackage;

import android.R;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.PaintDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.TypedValue;
import android.view.Choreographer;
import android.view.Display;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.swmansion.gesturehandler.react.RNGestureHandlerModule;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class n42 extends ViewGroup implements rq1, oa2 {
    public static n42 s0;
    public static n42 t0;
    public float A;
    public float B;
    public float C;
    public int D;
    public int E;
    public float F;
    public float G;
    public float H;
    public Integer I;
    public float J;
    public float K;
    public boolean L;
    public ay1 M;
    public boolean N;
    public long O;
    public int P;
    public boolean Q;
    public AnimatorSet R;
    public PaintDrawable S;
    public long T;
    public j42 U;
    public z7 V;
    public h42 W;
    public z7 a0;
    public i42 b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public m42 f0;
    public final int[] g0;
    public Integer h;
    public boolean h0;
    public Integer i;
    public RippleDrawable i0;
    public boolean j;
    public boolean j0;
    public boolean k;
    public boolean k0;
    public Integer l;
    public boolean l0;
    public Double m;
    public boolean m0;
    public Boolean n;
    public boolean n0;
    public String o;
    public boolean o0;
    public qq1 p;
    public long p0;
    public Integer q;
    public boolean q0;
    public boolean r;
    public boolean s;
    public boolean t;
    public int u;
    public int v;
    public int w;
    public boolean x;
    public int y;
    public float z;
    public static final TypedValue r0 = new TypedValue();
    public static final n10 u0 = new n10(3);
    public static final k42 v0 = new k42();

    public n42(v23 v23Var) {
        super(v23Var);
        this.s = true;
        this.u = 50;
        this.v = 100;
        this.w = -1;
        this.x = true;
        this.y = -1;
        this.z = 1.0f;
        this.A = 1.0f;
        this.B = 1.0f;
        this.C = 1.0f;
        this.D = 50;
        this.E = 100;
        this.F = -1.0f;
        this.G = -1.0f;
        this.H = -1.0f;
        this.M = ay1.l;
        this.O = -1L;
        this.P = -1;
        this.g0 = new int[2];
        setOnClickListener(u0);
        setClickable(true);
        setFocusable(true);
        this.N = true;
        setClipChildren(false);
    }

    private final float getAnimatorDurationScale() {
        float durationScale;
        if (Build.VERSION.SDK_INT >= 33) {
            durationScale = ValueAnimator.getDurationScale();
            return durationScale;
        }
        try {
            return Settings.Global.getFloat(getContext().getContentResolver(), "animator_duration_scale");
        } catch (Settings.SettingNotFoundException unused) {
            return 1.0f;
        }
    }

    private final boolean getEffectiveHover() {
        return this.d0 && isEnabled();
    }

    private final boolean getHasOpacityAnimation() {
        return (this.z == 1.0f && this.A == 1.0f && getHoverOpacity() == 1.0f) ? false : true;
    }

    private final boolean getHasScaleAnimation() {
        return (this.B == 1.0f && this.C == 1.0f && getHoverScale() == 1.0f) ? false : true;
    }

    private final boolean getHasUnderlayAnimation() {
        if (this.S != null) {
            return (this.J == this.K && getHoverUnderlayOpacity() == this.K) ? false : true;
        }
        return false;
    }

    private final float getRestingOpacity() {
        return getEffectiveHover() ? getHoverOpacity() : this.A;
    }

    private final float getRestingScale() {
        return getEffectiveHover() ? getHoverScale() : this.C;
    }

    private final float getRestingUnderlayOpacity() {
        return getEffectiveHover() ? getHoverUnderlayOpacity() : this.K;
    }

    public static void o(n42 n42Var, long j) {
        n42Var.U = null;
        n42Var.r(n42Var.getRestingOpacity(), n42Var.getRestingScale(), n42Var.getRestingUnderlayOpacity(), j);
    }

    public static boolean z(pc pcVar) {
        Iterator it = pcVar.iterator();
        while (true) {
            e0 e0Var = (e0) it;
            if (!e0Var.hasNext()) {
                return false;
            }
            View view = (View) e0Var.next();
            if (view instanceof n42) {
                n42 n42Var = (n42) view;
                if (n42Var.k0 || n42Var.isPressed()) {
                    return true;
                }
            }
            if ((view instanceof ViewGroup) && z(new pc(5, (ViewGroup) view))) {
                return true;
            }
        }
    }

    public final boolean A(MotionEvent motionEvent) {
        return motionEvent.getX() >= 0.0f && motionEvent.getY() >= 0.0f && motionEvent.getX() < ((float) getWidth()) && motionEvent.getY() < ((float) getHeight());
    }

    public final void B() {
        ColorStateList colorStateList;
        RippleDrawable rippleDrawable;
        PaintDrawable paintDrawable;
        if (this.N) {
            this.N = false;
            setForeground(null);
            Integer num = this.h;
            if (num != null && num.intValue() == 0) {
                rippleDrawable = null;
            } else {
                int[][] iArr = {new int[]{R.attr.state_enabled}};
                Integer num2 = this.i;
                Integer num3 = this.h;
                if (num3 != null) {
                    colorStateList = new ColorStateList(iArr, new int[]{num3.intValue()});
                } else {
                    Resources.Theme theme = getContext().getTheme();
                    TypedValue typedValue = r0;
                    theme.resolveAttribute(R.attr.colorControlHighlight, typedValue, true);
                    colorStateList = new ColorStateList(iArr, new int[]{typedValue.data});
                }
                rippleDrawable = new RippleDrawable(colorStateList, null, this.k ? null : new ShapeDrawable(new RectShape()));
                if (num2 != null) {
                    rippleDrawable.setRadius((int) jo0.c0(num2.intValue()));
                }
            }
            Integer num4 = this.I;
            boolean z = num4 != null && Color.alpha(num4.intValue()) == 0;
            boolean z2 = (this.K == 0.0f && this.J == 0.0f && getHoverUnderlayOpacity() == 0.0f) ? false : true;
            if (z || !z2) {
                paintDrawable = null;
            } else {
                Integer num5 = this.I;
                paintDrawable = new PaintDrawable(num5 != null ? num5.intValue() : -16777216);
                paintDrawable.setAlpha((int) (this.K * 255.0f));
            }
            this.S = paintDrawable;
            if (paintDrawable != null) {
                paintDrawable.setCallback(this);
            }
            if (!this.j || rippleDrawable == null) {
                this.i0 = rippleDrawable;
                if (rippleDrawable != null) {
                    rippleDrawable.setCallback(this);
                }
            } else {
                setForeground(rippleDrawable);
                this.i0 = null;
            }
            s();
        }
    }

    @Override // defpackage.rq1
    public final boolean a() {
        return false;
    }

    @Override // defpackage.rq1
    public final void b(MotionEvent motionEvent) {
    }

    @Override // defpackage.rq1
    public final Boolean c(ut0 ut0Var) {
        ut0Var.getClass();
        return null;
    }

    @Override // defpackage.rq1
    public final boolean d() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        PaintDrawable paintDrawable = this.S;
        if (paintDrawable != null) {
            canvas.save();
            f00.o(this, canvas, null);
            paintDrawable.setBounds(0, 0, getWidth(), getHeight());
            paintDrawable.draw(canvas);
            canvas.restore();
        }
        RippleDrawable rippleDrawable = this.i0;
        if (rippleDrawable != null) {
            if (!this.k) {
                canvas.save();
                f00.o(this, canvas, null);
            }
            rippleDrawable.setBounds(0, 0, getWidth(), getHeight());
            rippleDrawable.draw(canvas);
            if (!this.k) {
                canvas.restore();
            }
        }
        if (!this.j0) {
            super.dispatchDraw(canvas);
            return;
        }
        canvas.save();
        f00.o(this, canvas, null);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDrawableHotspotChanged(float f, float f2) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (motionEvent.getActionMasked() == 0) {
            this.n0 = true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void drawableHotspotChanged(float f, float f2) {
        n42 n42Var = s0;
        if (n42Var == null || n42Var == this) {
            super.drawableHotspotChanged(f, f2);
            RippleDrawable rippleDrawable = this.i0;
            if (rippleDrawable != null) {
                rippleDrawable.setHotspot(f, f2);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        RippleDrawable rippleDrawable = this.i0;
        if (rippleDrawable == null || !rippleDrawable.isStateful()) {
            return;
        }
        rippleDrawable.setState(getDrawableState());
    }

    @Override // defpackage.rq1
    public final boolean e(List list, uq1 uq1Var) {
        if (list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ut0 ut0Var = (ut0) it.next();
            if (!ut0Var.I(uq1Var) && !uq1Var.I(ut0Var) && !a21.h(ut0Var.f, this) && !(ut0Var instanceof nv0)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.rq1
    public final boolean f(boolean z) {
        return z || !this.n0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x0094, code lost:
    
        if (r8 == r7) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x009d, code lost:
    
        if ((r8 != null ? r8.s : false) == false) goto L50;
     */
    @Override // defpackage.rq1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean g(android.view.MotionEvent r8) {
        /*
            r7 = this;
            int r0 = r8.getAction()
            r1 = 0
            r2 = 3
            if (r0 == r2) goto La4
            int r0 = r8.getAction()
            r3 = 1
            if (r0 == r3) goto La4
            int r8 = r8.getActionMasked()
            r0 = 6
            if (r8 != r0) goto L18
            goto La4
        L18:
            r8 = r1
        L19:
            int r0 = r7.getChildCount()
            if (r8 >= r0) goto L21
            r0 = r3
            goto L22
        L21:
            r0 = r1
        L22:
            if (r0 == 0) goto L88
            int r0 = r8 + 1
            android.view.View r8 = r7.getChildAt(r8)
            if (r8 == 0) goto L82
            boolean r4 = r8 instanceof defpackage.n42
            if (r4 == 0) goto L3f
            r4 = r8
            n42 r4 = (defpackage.n42) r4
            boolean r5 = r4.k0
            if (r5 != 0) goto La0
            boolean r4 = r4.isPressed()
            if (r4 == 0) goto L3f
            goto La0
        L3f:
            boolean r4 = r8 instanceof android.view.ViewGroup
            if (r4 == 0) goto L80
            android.view.ViewGroup r8 = (android.view.ViewGroup) r8
            e0 r4 = new e0
            r4.<init>(r2, r8)
        L4a:
            boolean r8 = r4.hasNext()
            if (r8 == 0) goto L7c
            java.lang.Object r8 = r4.next()
            android.view.View r8 = (android.view.View) r8
            boolean r5 = r8 instanceof defpackage.n42
            if (r5 == 0) goto L68
            r5 = r8
            n42 r5 = (defpackage.n42) r5
            boolean r6 = r5.k0
            if (r6 != 0) goto L7a
            boolean r5 = r5.isPressed()
            if (r5 == 0) goto L68
            goto L7a
        L68:
            boolean r5 = r8 instanceof android.view.ViewGroup
            if (r5 == 0) goto L4a
            android.view.ViewGroup r8 = (android.view.ViewGroup) r8
            pc r5 = new pc
            r6 = 5
            r5.<init>(r6, r8)
            boolean r8 = z(r5)
            if (r8 == 0) goto L4a
        L7a:
            r8 = r3
            goto L7d
        L7c:
            r8 = r1
        L7d:
            if (r8 == 0) goto L80
            goto La0
        L80:
            r8 = r0
            goto L19
        L82:
            java.lang.IndexOutOfBoundsException r7 = new java.lang.IndexOutOfBoundsException
            r7.<init>()
            throw r7
        L88:
            n42 r8 = defpackage.n42.s0
            if (r8 != 0) goto L90
            defpackage.n42.s0 = r7
        L8e:
            r1 = r3
            goto La0
        L90:
            boolean r0 = r7.s
            if (r0 == 0) goto L97
            if (r8 != r7) goto La0
        L96:
            goto L8e
        L97:
            if (r8 == 0) goto L9c
            boolean r8 = r8.s
            goto L9d
        L9c:
            r8 = r1
        L9d:
            if (r8 != 0) goto La0
            goto L96
        La0:
            if (r1 == 0) goto La4
            r7.k0 = r3
        La4:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n42.g(android.view.MotionEvent):boolean");
    }

    public final float getActiveOpacity() {
        return this.z;
    }

    public final float getActiveScale() {
        return this.B;
    }

    public final float getActiveUnderlayOpacity() {
        return this.J;
    }

    public final float getDefaultOpacity() {
        return this.A;
    }

    public final float getDefaultScale() {
        return this.C;
    }

    public final float getDefaultUnderlayOpacity() {
        return this.K;
    }

    public final boolean getExclusive() {
        return this.s;
    }

    public final boolean getHasLongPressHandler() {
        return this.t;
    }

    public final int getHoverAnimationInDuration() {
        return this.D;
    }

    public final int getHoverAnimationOutDuration() {
        return this.E;
    }

    public final float getHoverOpacity() {
        float f = this.F;
        return f < 0.0f ? this.A : f;
    }

    public final float getHoverScale() {
        float f = this.G;
        return f < 0.0f ? this.C : f;
    }

    public final float getHoverUnderlayOpacity() {
        float f = this.H;
        return f < 0.0f ? this.K : f;
    }

    public final boolean getImmediatePressOut() {
        return this.x;
    }

    public final int getLongPressAnimationOutDuration() {
        int i = this.y;
        return i < 0 ? this.v : i;
    }

    public final int getLongPressDuration() {
        return this.w;
    }

    public final Boolean getManagedHandlerCancelOnLeave() {
        return this.n;
    }

    public final qq1 getManagedHandlerHitSlop() {
        return this.p;
    }

    public final boolean getManagedHandlerNeedsUpdate() {
        return this.r;
    }

    public final Integer getManagedHandlerTag() {
        return this.l;
    }

    public final String getManagedHandlerTestID() {
        return this.o;
    }

    public final Integer getModuleId() {
        return this.q;
    }

    public final boolean getNeedsOffscreenAlphaCompositing() {
        return this.L;
    }

    public final Double getPendingHandlerTag() {
        return this.m;
    }

    @Override // defpackage.oa2
    public ay1 getPointerEvents() {
        return this.M;
    }

    public final Integer getRippleColor() {
        return this.h;
    }

    public final Integer getRippleRadius() {
        return this.i;
    }

    public final int getTapAnimationInDuration() {
        return this.u;
    }

    public final int getTapAnimationOutDuration() {
        return this.v;
    }

    public final Integer getUnderlayColor() {
        return this.I;
    }

    public final boolean getUseBorderlessDrawable() {
        return this.k;
    }

    public final boolean getUseDrawableOnForeground() {
        return this.j;
    }

    @Override // defpackage.rq1
    public final Boolean h(View view, MotionEvent motionEvent) {
        if (view != null) {
            return Boolean.valueOf(view.onTouchEvent(motionEvent));
        }
        return null;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.L;
    }

    @Override // defpackage.rq1
    public final boolean i() {
        return false;
    }

    @Override // defpackage.rq1
    public final void j(MotionEvent motionEvent) {
        if (s0 == this) {
            s0 = null;
            t0 = this;
        }
        this.k0 = false;
    }

    @Override // defpackage.rq1
    public final void k(uq1 uq1Var, int i) {
        if (i == 2) {
            this.n0 = false;
        }
        if (this.l == null) {
            return;
        }
        boolean z = this.m0;
        if (i == 2) {
            z7 z7Var = this.V;
            if (z7Var != null) {
                Handler handler = getHandler();
                if (handler != null) {
                    handler.removeCallbacks(z7Var);
                }
                z7Var.run();
            }
            this.p0 = SystemClock.uptimeMillis();
            this.q0 = false;
            this.l0 = false;
            if (uq1Var.b <= 0) {
                this.o0 = false;
                w(l42.i, uq1Var);
            }
        }
        if (i == 1 || i == 3 || i == 5) {
            if (z) {
                x(uq1Var);
            }
            z7 z7Var2 = this.a0;
            if (z7Var2 != null) {
                Handler handler2 = getHandler();
                if (handler2 != null) {
                    handler2.removeCallbacks(z7Var2);
                }
                this.a0 = null;
            }
        }
        if (i == 5 && !this.l0 && z) {
            w(l42.h, uq1Var);
        }
        if (i == 1 || i == 3 || i == 5) {
            my1 my1Var = h42.g;
            h42 W = pa3.W(this, uq1Var, l42.n);
            if (this.V != null) {
                this.W = W;
            } else {
                u(W);
            }
        }
    }

    @Override // defpackage.rq1
    public final void l(uq1 uq1Var) {
        boolean z;
        if (this.l == null || (z = uq1Var.k) == this.m0) {
            return;
        }
        if (z) {
            z7 z7Var = this.V;
            if (z7Var != null) {
                Handler handler = getHandler();
                if (handler != null) {
                    handler.removeCallbacks(z7Var);
                }
                z7Var.run();
            }
            w(l42.i, uq1Var);
            return;
        }
        x(uq1Var);
        z7 z7Var2 = this.a0;
        if (z7Var2 != null) {
            Handler handler2 = getHandler();
            if (handler2 != null) {
                handler2.removeCallbacks(z7Var2);
            }
            this.a0 = null;
        }
    }

    @Override // defpackage.rq1
    public final boolean m() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Handler handler;
        Handler handler2;
        j42 j42Var = this.U;
        if (j42Var != null && (handler2 = getHandler()) != null) {
            handler2.removeCallbacks(j42Var);
        }
        this.U = null;
        z7 z7Var = this.V;
        if (z7Var != null) {
            Handler handler3 = getHandler();
            if (handler3 != null) {
                handler3.removeCallbacks(z7Var);
            }
            z7Var.run();
        }
        z7 z7Var2 = this.a0;
        if (z7Var2 != null && (handler = getHandler()) != null) {
            handler.removeCallbacks(z7Var2);
        }
        this.a0 = null;
        t();
        AnimatorSet animatorSet = this.R;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.R = null;
        this.d0 = false;
        s();
        if (s0 == this) {
            s0 = null;
        }
        if (t0 == this) {
            t0 = null;
        }
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.view.Choreographer$FrameCallback, i42] */
    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        int actionMasked = motionEvent.getActionMasked();
        int i = 2;
        if (actionMasked == 9) {
            t();
            if (!this.d0) {
                this.d0 = true;
                Activity a = qg0.a(getContext());
                View findViewById = a != null ? a.findViewById(R.id.content) : null;
                int[] iArr = this.g0;
                if (findViewById != null) {
                    findViewById.getLocationOnScreen(iArr);
                } else {
                    iArr[0] = 0;
                    iArr[1] = 0;
                }
                int toolType = motionEvent.getToolType(0);
                if (toolType != 1) {
                    if (toolType != 2) {
                        if (toolType != 3) {
                            if (toolType != 4) {
                                i = 4;
                            }
                        }
                    }
                    i = 1;
                } else {
                    i = 0;
                }
                this.f0 = y(motionEvent, i);
                v();
                p();
            }
        } else if (actionMasked == 10) {
            if (isPressed()) {
                this.d0 = false;
                this.e0 = false;
                int toolType2 = motionEvent.getToolType(0);
                if (toolType2 != 1) {
                    if (toolType2 != 2) {
                        if (toolType2 != 3) {
                            if (toolType2 != 4) {
                                i = 4;
                            }
                        }
                    }
                    i = 1;
                } else {
                    i = 0;
                }
                this.f0 = y(motionEvent, i);
                v();
            } else {
                t();
                int toolType3 = motionEvent.getToolType(0);
                if (toolType3 != 1) {
                    if (toolType3 != 2) {
                        if (toolType3 != 3) {
                            if (toolType3 != 4) {
                                i = 4;
                            }
                        }
                    }
                    i = 1;
                } else {
                    i = 0;
                }
                final m42 y = y(motionEvent, i);
                ?? r1 = new Choreographer.FrameCallback() { // from class: i42
                    @Override // android.view.Choreographer.FrameCallback
                    public final void doFrame(long j) {
                        n42 n42Var = n42.this;
                        n42Var.b0 = null;
                        n42Var.d0 = false;
                        n42Var.f0 = y;
                        n42Var.v();
                        n42Var.p();
                    }
                };
                this.b0 = r1;
                Choreographer.getInstance().postFrameCallback(r1);
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        accessibilityNodeInfo.getClass();
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        Object tag = getTag(ai.workbuddy.mobile.R.id.react_test_id);
        if (tag instanceof String) {
            accessibilityNodeInfo.setViewIdResourceName((String) tag);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        onTouchEvent(motionEvent);
        return isPressed();
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        this.Q = true;
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.N = true;
        B();
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0068, code lost:
    
        if (r0 != 6) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f6, code lost:
    
        if (defpackage.n42.s0 == r9) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0103, code lost:
    
        r7 = r10.getActionMasked();
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0107, code lost:
    
        if (r7 == 0) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0109, code lost:
    
        if (r7 == 1) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x010b, code lost:
    
        if (r7 == 2) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x010d, code lost:
    
        if (r7 == 3) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x010f, code lost:
    
        if (r7 == 5) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0111, code lost:
    
        if (r7 == 6) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0114, code lost:
    
        r10 = A(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x011a, code lost:
    
        if (r10 == r9.c0) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x011c, code lost:
    
        r9.c0 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x011e, code lost:
    
        if (r10 == false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0120, code lost:
    
        setPressed(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0123, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0124, code lost:
    
        q();
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0127, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0128, code lost:
    
        r9.c0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x012a, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x012b, code lost:
    
        r9.c0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0101, code lost:
    
        if ((r7 != null ? r7.s : false) == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0097, code lost:
    
        if (r0 != 4) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x00b9, code lost:
    
        if (r0 != 4) goto L75;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f0  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n42.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void p() {
        if (isPressed()) {
            return;
        }
        if (getEffectiveHover()) {
            r(getHoverOpacity(), getHoverScale(), getHoverUnderlayOpacity(), this.D);
        } else {
            r(this.A, this.C, this.K, this.E);
        }
    }

    @Override // android.view.View
    public final boolean performClick() {
        int i = 0;
        while (true) {
            boolean z = true;
            if (i < getChildCount()) {
                int i2 = i + 1;
                View childAt = getChildAt(i);
                if (childAt == null) {
                    throw new IndexOutOfBoundsException();
                }
                if (childAt instanceof n42) {
                    n42 n42Var = (n42) childAt;
                    if (!n42Var.k0) {
                        if (n42Var.isPressed()) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                if (childAt instanceof ViewGroup) {
                    e0 e0Var = new e0(3, (ViewGroup) childAt);
                    while (true) {
                        if (!e0Var.hasNext()) {
                            z = false;
                            break;
                        }
                        View view = (View) e0Var.next();
                        if (view instanceof n42) {
                            n42 n42Var2 = (n42) view;
                            if (!n42Var2.k0) {
                                if (n42Var2.isPressed()) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        if ((view instanceof ViewGroup) && z(new pc(5, (ViewGroup) view))) {
                            break;
                        }
                    }
                    if (z) {
                        break;
                    }
                }
                i = i2;
            } else {
                Context context = getContext();
                context.getClass();
                Object systemService = context.getSystemService("accessibility");
                systemService.getClass();
                if (((AccessibilityManager) systemService).isTouchExplorationEnabled() && !isPressed()) {
                    int i3 = c52.H;
                    c52 z2 = f00.z(this);
                    if (z2 != null) {
                        z2.q(this);
                    }
                } else if (this.Q) {
                    int i4 = c52.H;
                    c52 z3 = f00.z(this);
                    if (z3 != null) {
                        z3.q(this);
                    }
                    this.Q = false;
                }
                if (t0 == this) {
                    if (s0 == this) {
                        s0 = null;
                        t0 = this;
                    }
                    t0 = null;
                    return super.performClick();
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [j42, java.lang.Runnable] */
    public final void q() {
        Handler handler;
        j42 j42Var = this.U;
        if (j42Var != null && (handler = getHandler()) != null) {
            handler.removeCallbacks(j42Var);
        }
        long j = this.u;
        final long j2 = this.v;
        long j3 = this.w;
        long longPressAnimationOutDuration = getLongPressAnimationOutDuration();
        long uptimeMillis = SystemClock.uptimeMillis() - this.T;
        if (j3 >= 0 && uptimeMillis >= j3) {
            r(getRestingOpacity(), getRestingScale(), getRestingUnderlayOpacity(), longPressAnimationOutDuration);
            return;
        }
        if (uptimeMillis >= j) {
            r(getRestingOpacity(), getRestingScale(), getRestingUnderlayOpacity(), j2);
            return;
        }
        if (2 * uptimeMillis >= j2) {
            r(getRestingOpacity(), getRestingScale(), getRestingUnderlayOpacity(), uptimeMillis);
            return;
        }
        long j4 = j - uptimeMillis;
        r(this.z, this.B, this.J, j4);
        ?? r1 = new Runnable() { // from class: j42
            @Override // java.lang.Runnable
            public final void run() {
                n42.o(n42.this, j2);
            }
        };
        this.U = r1;
        Handler handler2 = getHandler();
        if (handler2 != 0) {
            handler2.postDelayed(r1, (long) (j4 * getAnimatorDurationScale()));
        }
    }

    public final void r(float f, float f2, float f3, long j) {
        float f4;
        if (getHasOpacityAnimation() || getHasScaleAnimation() || getHasUnderlayAnimation()) {
            AnimatorSet animatorSet = this.R;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            this.R = null;
            float animatorDurationScale = (long) (j * getAnimatorDurationScale());
            Display display = getDisplay();
            if (display != null) {
                Display.Mode[] supportedModes = display.getSupportedModes();
                supportedModes.getClass();
                float f5 = 0.0f;
                for (Display.Mode mode : supportedModes) {
                    if (mode.getRefreshRate() > f5) {
                        f5 = mode.getRefreshRate();
                    }
                }
                if (f5 <= 0.0f) {
                    f5 = display.getRefreshRate() > 0.0f ? display.getRefreshRate() : 60.0f;
                }
                f4 = 1000.0f / f5;
            } else {
                f4 = 16.0f;
            }
            if (animatorDurationScale < f4) {
                if (getHasOpacityAnimation()) {
                    setAlpha(f);
                }
                if (getHasScaleAnimation()) {
                    setScaleX(f2);
                    setScaleY(f2);
                }
                if (getHasUnderlayAnimation()) {
                    PaintDrawable paintDrawable = this.S;
                    paintDrawable.getClass();
                    paintDrawable.setAlpha((int) (f3 * 255.0f));
                    return;
                }
                return;
            }
            ArrayList arrayList = new ArrayList();
            if (getHasOpacityAnimation()) {
                arrayList.add(ObjectAnimator.ofFloat(this, "alpha", f));
            }
            if (getHasScaleAnimation()) {
                arrayList.add(ObjectAnimator.ofFloat(this, "scaleX", f2));
                arrayList.add(ObjectAnimator.ofFloat(this, "scaleY", f2));
            }
            if (getHasUnderlayAnimation()) {
                PaintDrawable paintDrawable2 = this.S;
                paintDrawable2.getClass();
                arrayList.add(ObjectAnimator.ofInt(paintDrawable2, "alpha", (int) (f3 * 255.0f)));
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(arrayList);
            animatorSet2.setDuration(j);
            animatorSet2.setInterpolator(new jh0(1));
            animatorSet2.start();
            this.R = animatorSet2;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        Integer num;
        Integer num2;
        wt0 orchestrator;
        Map map;
        ut0 f;
        super.requestDisallowInterceptTouchEvent(z);
        if (!z || (num = this.q) == null || (num2 = this.l) == null) {
            return;
        }
        int intValue = num2.intValue();
        int i = c52.H;
        c52 z2 = f00.z(this);
        if (z2 == null || (orchestrator = z2.getOrchestrator()) == null) {
            return;
        }
        RNGestureHandlerModule.Companion.getClass();
        map = RNGestureHandlerModule.registries;
        z42 z42Var = (z42) map.get(num);
        if (z42Var == null || (f = z42Var.f(intValue)) == null || orchestrator.l || f.f == null) {
            return;
        }
        f.e();
    }

    public final void s() {
        if (getHasOpacityAnimation()) {
            setAlpha(this.A);
        }
        if (getHasScaleAnimation()) {
            setScaleX(this.C);
            setScaleY(this.C);
        }
        PaintDrawable paintDrawable = this.S;
        if (paintDrawable != null) {
            paintDrawable.setAlpha((int) (this.K * 255.0f));
        }
    }

    public final void setActiveOpacity(float f) {
        this.z = f;
    }

    public final void setActiveScale(float f) {
        this.B = f;
    }

    public final void setActiveUnderlayOpacity(float f) {
        this.J = f;
        this.N = true;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        f00.a0(this, Integer.valueOf(i));
    }

    public final void setDefaultOpacity(float f) {
        this.A = f;
    }

    public final void setDefaultScale(float f) {
        this.C = f;
    }

    public final void setDefaultUnderlayOpacity(float f) {
        this.K = f;
        this.N = true;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        n42 n42Var;
        Handler handler;
        boolean z2 = z != isEnabled();
        super.setEnabled(z);
        if (z2) {
            if (z || !isPressed()) {
                n42Var = this;
            } else {
                setPressed(false);
                j42 j42Var = this.U;
                if (j42Var != null && (handler = getHandler()) != null) {
                    handler.removeCallbacks(j42Var);
                }
                this.U = null;
                n42Var = this;
                n42Var.r(getRestingOpacity(), getRestingScale(), getRestingUnderlayOpacity(), 0L);
            }
            n42Var.r = true;
            n42Var.v();
            if (n42Var.d0) {
                n42Var.p();
            }
        }
    }

    public final void setExclusive(boolean z) {
        this.s = z;
    }

    public final void setHasLongPressHandler(boolean z) {
        this.t = z;
    }

    public final void setHoverAnimationInDuration(int i) {
        this.D = i;
    }

    public final void setHoverAnimationOutDuration(int i) {
        this.E = i;
    }

    public final void setHoverOpacity(float f) {
        this.F = f;
    }

    public final void setHoverScale(float f) {
        this.G = f;
    }

    public final void setHoverUnderlayOpacity(float f) {
        this.H = f;
        this.N = true;
    }

    public final void setImmediatePressOut(boolean z) {
        this.x = z;
    }

    public final void setLongPressAnimationOutDuration(int i) {
        this.y = i;
    }

    public final void setLongPressDuration(int i) {
        this.w = i;
    }

    public final void setManagedHandlerCancelOnLeave(Boolean bool) {
        this.n = bool;
        this.r = true;
    }

    public final void setManagedHandlerHitSlop(qq1 qq1Var) {
        this.p = qq1Var;
        this.r = true;
    }

    public final void setManagedHandlerNeedsUpdate(boolean z) {
        this.r = z;
    }

    public final void setManagedHandlerTag(Integer num) {
        this.l = num;
    }

    public final void setManagedHandlerTestID(String str) {
        this.o = str;
        this.r = true;
    }

    public final void setModuleId(Integer num) {
        this.q = num;
        this.r = true;
    }

    public final void setNeedsOffscreenAlphaCompositing(boolean z) {
        this.L = z;
    }

    public final void setOverflow(String str) {
        this.j0 = a21.h(str, "hidden");
        invalidate();
    }

    public final void setPendingHandlerTag(Double d) {
        this.m = d;
        this.r = true;
    }

    public void setPointerEvents(ay1 ay1Var) {
        ay1Var.getClass();
        this.M = ay1Var;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        boolean z2;
        n42 n42Var;
        Integer num;
        Map map;
        int i;
        n42 n42Var2;
        boolean z3;
        if (!this.s && ((n42Var2 = s0) == null || !n42Var2.s)) {
            int i2 = 0;
            while (true) {
                if (!(i2 < getChildCount())) {
                    z2 = true;
                    break;
                }
                int i3 = i2 + 1;
                View childAt = getChildAt(i2);
                if (childAt == null) {
                    throw new IndexOutOfBoundsException();
                }
                if (childAt instanceof n42) {
                    n42 n42Var3 = (n42) childAt;
                    if (!n42Var3.k0) {
                        if (n42Var3.isPressed()) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                if (childAt instanceof ViewGroup) {
                    e0 e0Var = new e0(3, (ViewGroup) childAt);
                    while (e0Var.hasNext()) {
                        View view = (View) e0Var.next();
                        if (view instanceof n42) {
                            n42 n42Var4 = (n42) view;
                            if (!n42Var4.k0) {
                                if (n42Var4.isPressed()) {
                                }
                            }
                            z3 = true;
                            break;
                        }
                        if ((view instanceof ViewGroup) && z(new pc(5, (ViewGroup) view))) {
                            z3 = true;
                            break;
                        }
                    }
                    z3 = false;
                    if (z3) {
                        break;
                    }
                }
                i2 = i3;
            }
        }
        z2 = false;
        if (!z || s0 == this || z2) {
            this.k0 = z;
            super.setPressed(z);
            if (z) {
                j42 j42Var = this.U;
                if (j42Var != null) {
                    Handler handler = getHandler();
                    if (handler != null) {
                        handler.removeCallbacks(j42Var);
                    }
                    this.U = null;
                }
                this.T = SystemClock.uptimeMillis();
                n42Var = this;
                n42Var.r(this.z, this.B, this.J, this.u);
                Integer num2 = n42Var.q;
                if (num2 != null && (num = n42Var.l) != null) {
                    int intValue = num.intValue();
                    RNGestureHandlerModule.Companion.getClass();
                    map = RNGestureHandlerModule.registries;
                    z42 z42Var = (z42) map.get(num2);
                    Object f = z42Var != null ? z42Var.f(intValue) : null;
                    uq1 uq1Var = f instanceof uq1 ? (uq1) f : null;
                    if (uq1Var != null && ((i = uq1Var.h) == 2 || i == 4)) {
                        if (!n42Var.m0) {
                            n42Var.w(l42.i, uq1Var);
                        }
                        if (!n42Var.q0) {
                            n42Var.q0 = true;
                            if (n42Var.t && n42Var.w >= 0) {
                                long uptimeMillis = SystemClock.uptimeMillis() - n42Var.p0;
                                z7 z7Var = new z7(n42Var, 11, uq1Var);
                                n42Var.a0 = z7Var;
                                Handler handler2 = n42Var.getHandler();
                                if (handler2 != null) {
                                    long j = n42Var.w - uptimeMillis;
                                    if (j < 0) {
                                        j = 0;
                                    }
                                    handler2.postDelayed(z7Var, j);
                                }
                            }
                        }
                    }
                }
            } else {
                n42Var = this;
                n42Var.q();
            }
        } else {
            n42Var = this;
        }
        if (z || s0 != n42Var) {
            return;
        }
        n42Var.k0 = false;
    }

    public final void setRippleColor(Integer num) {
        this.h = num;
        this.N = true;
    }

    public final void setRippleRadius(Integer num) {
        this.i = num;
        this.N = true;
    }

    public final void setTapAnimationInDuration(int i) {
        this.u = i;
    }

    public final void setTapAnimationOutDuration(int i) {
        this.v = i;
    }

    public final void setTouched(boolean z) {
        this.k0 = z;
    }

    public final void setUnderlayColor(Integer num) {
        this.I = num;
        this.N = true;
    }

    public final void setUseBorderlessDrawable(boolean z) {
        this.k = z;
    }

    public final void setUseDrawableOnForeground(boolean z) {
        this.j = z;
        this.N = true;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final void t() {
        i42 i42Var = this.b0;
        if (i42Var != null) {
            Choreographer.getInstance().removeFrameCallback(i42Var);
        }
        this.b0 = null;
    }

    public final void u(h42 h42Var) {
        Context context = getContext();
        ReactContext reactContext = context instanceof ReactContext ? (ReactContext) context : null;
        if (reactContext == null) {
            return;
        }
        getId();
        a21.x(reactContext).a(h42Var);
    }

    public final void v() {
        boolean effectiveHover;
        if (this.l == null || (effectiveHover = getEffectiveHover()) == this.h0) {
            return;
        }
        this.h0 = effectiveHover;
        l42 l42Var = effectiveHover ? l42.l : l42.m;
        m42 m42Var = this.f0;
        if (m42Var == null) {
            return;
        }
        Context context = getContext();
        ReactContext reactContext = context instanceof ReactContext ? (ReactContext) context : null;
        if (reactContext == null) {
            return;
        }
        getId();
        EventDispatcher x = a21.x(reactContext);
        h42 h42Var = (h42) h42.g.b();
        if (h42Var == null) {
            h42Var = new h42();
        }
        h42Var.j(a21.D(this), getId());
        h42Var.e = l42Var;
        h42Var.f = new g42(jo0.b0(m42Var.a), jo0.b0(m42Var.b), jo0.b0(m42Var.c), jo0.b0(m42Var.d), 1, m42Var.e, m42Var.f);
        x.a(h42Var);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        drawable.getClass();
        return super.verifyDrawable(drawable) || drawable.equals(this.S) || drawable.equals(this.i0);
    }

    public final void w(l42 l42Var, uq1 uq1Var) {
        my1 my1Var = h42.g;
        u(pa3.W(this, uq1Var, l42Var));
        if (l42Var == l42.i) {
            this.m0 = true;
        } else if (l42Var == l42.j) {
            this.m0 = false;
        }
    }

    public final void x(uq1 uq1Var) {
        long uptimeMillis = this.u - (SystemClock.uptimeMillis() - this.T);
        boolean z = this.x;
        l42 l42Var = l42.j;
        if (z || !this.o0 || uptimeMillis <= 0) {
            w(l42Var, uq1Var);
            return;
        }
        my1 my1Var = h42.g;
        h42 W = pa3.W(this, uq1Var, l42Var);
        this.m0 = false;
        z7 z7Var = new z7(this, 12, W);
        this.V = z7Var;
        Handler handler = getHandler();
        if (handler != null) {
            handler.postDelayed(z7Var, uptimeMillis);
        }
    }

    public final m42 y(MotionEvent motionEvent, int i) {
        Integer num;
        Map map;
        ut0 f;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        float rawX = motionEvent.getRawX();
        int[] iArr = this.g0;
        boolean z = false;
        float f2 = rawX - iArr[0];
        float rawY = motionEvent.getRawY() - iArr[1];
        float x2 = motionEvent.getX();
        float y2 = motionEvent.getY();
        Integer num2 = this.q;
        if (num2 != null && (num = this.l) != null) {
            int intValue = num.intValue();
            RNGestureHandlerModule.Companion.getClass();
            map = RNGestureHandlerModule.registries;
            z42 z42Var = (z42) map.get(num2);
            if (z42Var != null && (f = z42Var.f(intValue)) != null) {
                z = f.t(this, x2, y2);
            }
        }
        return new m42(x, y, f2, rawY, i, z);
    }
}
