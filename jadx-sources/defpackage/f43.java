package defpackage;

import ai.workbuddy.mobile.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class f43 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {
    public static f43 r;
    public static f43 s;
    public final View h;
    public final CharSequence i;
    public final int j;
    public final e43 k;
    public final e43 l;
    public int m;
    public int n;
    public g43 o;
    public boolean p;
    public boolean q;

    /* JADX WARN: Type inference failed for: r0v0, types: [e43] */
    /* JADX WARN: Type inference failed for: r0v1, types: [e43] */
    public f43(View view, CharSequence charSequence) {
        final int i = 0;
        this.k = new Runnable(this) { // from class: e43
            public final /* synthetic */ f43 i;

            {
                this.i = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = i;
                f43 f43Var = this.i;
                switch (i2) {
                    case 0:
                        f43Var.c(false);
                        break;
                    default:
                        f43Var.a();
                        break;
                }
            }
        };
        final int i2 = 1;
        this.l = new Runnable(this) { // from class: e43
            public final /* synthetic */ f43 i;

            {
                this.i = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i22 = i2;
                f43 f43Var = this.i;
                switch (i22) {
                    case 0:
                        f43Var.c(false);
                        break;
                    default:
                        f43Var.a();
                        break;
                }
            }
        };
        this.h = view;
        this.i = charSequence;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        Method method = uc3.a;
        this.j = Build.VERSION.SDK_INT >= 28 ? kw.j(viewConfiguration) : viewConfiguration.getScaledTouchSlop() / 2;
        this.q = true;
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    public static void b(f43 f43Var) {
        f43 f43Var2 = r;
        if (f43Var2 != null) {
            f43Var2.h.removeCallbacks(f43Var2.k);
        }
        r = f43Var;
        if (f43Var != null) {
            f43Var.h.postDelayed(f43Var.k, ViewConfiguration.getLongPressTimeout());
        }
    }

    public final void a() {
        f43 f43Var = s;
        View view = this.h;
        if (f43Var == this) {
            s = null;
            g43 g43Var = this.o;
            if (g43Var != null) {
                View view2 = (View) g43Var.j;
                if (view2.getParent() != null) {
                    ((WindowManager) ((Context) g43Var.i).getSystemService("window")).removeView(view2);
                }
                this.o = null;
                this.q = true;
                view.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (r == this) {
            b(null);
        }
        view.removeCallbacks(this.l);
    }

    public final void c(boolean z) {
        int height;
        int i;
        int i2;
        boolean z2;
        int i3;
        int i4;
        long longPressTimeout;
        long j;
        long j2;
        View view = this.h;
        if (view.isAttachedToWindow()) {
            b(null);
            f43 f43Var = s;
            if (f43Var != null) {
                f43Var.a();
            }
            s = this;
            this.p = z;
            g43 g43Var = new g43(view.getContext());
            View view2 = (View) g43Var.j;
            Context context = (Context) g43Var.i;
            this.o = g43Var;
            int i5 = this.m;
            int i6 = this.n;
            boolean z3 = this.p;
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) g43Var.l;
            if (view2.getParent() != null && view2.getParent() != null) {
                ((WindowManager) context.getSystemService("window")).removeView(view2);
            }
            ((TextView) g43Var.k).setText(this.i);
            int[] iArr = (int[]) g43Var.o;
            int[] iArr2 = (int[]) g43Var.n;
            Rect rect = (Rect) g43Var.m;
            layoutParams.token = view.getApplicationWindowToken();
            int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_threshold);
            if (view.getWidth() < dimensionPixelOffset) {
                i5 = view.getWidth() / 2;
            }
            if (view.getHeight() >= dimensionPixelOffset) {
                int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_extra_offset);
                height = i6 + dimensionPixelOffset2;
                i = i6 - dimensionPixelOffset2;
            } else {
                height = view.getHeight();
                i = 0;
            }
            layoutParams.gravity = 49;
            int dimensionPixelOffset3 = context.getResources().getDimensionPixelOffset(z3 ? R.dimen.tooltip_y_offset_touch : R.dimen.tooltip_y_offset_non_touch);
            View rootView = view.getRootView();
            ViewGroup.LayoutParams layoutParams2 = rootView.getLayoutParams();
            int i7 = i5;
            if (!(layoutParams2 instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams2).type != 2) {
                Context context2 = view.getContext();
                while (true) {
                    if (!(context2 instanceof ContextWrapper)) {
                        break;
                    }
                    if (context2 instanceof Activity) {
                        rootView = ((Activity) context2).getWindow().getDecorView();
                        break;
                    }
                    context2 = ((ContextWrapper) context2).getBaseContext();
                }
            }
            if (rootView == null) {
                Log.e("TooltipPopup", "Cannot find app view");
                i4 = 1;
            } else {
                rootView.getWindowVisibleDisplayFrame(rect);
                if (rect.left >= 0 || rect.top >= 0) {
                    i2 = i;
                    z2 = z3;
                    i3 = 0;
                    i4 = 1;
                } else {
                    Resources resources = context.getResources();
                    i4 = 1;
                    i2 = i;
                    z2 = z3;
                    int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
                    int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
                    DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                    i3 = 0;
                    rect.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
                }
                rootView.getLocationOnScreen(iArr);
                view.getLocationOnScreen(iArr2);
                int i8 = iArr2[i3] - iArr[i3];
                iArr2[i3] = i8;
                iArr2[i4] = iArr2[i4] - iArr[i4];
                layoutParams.x = (i8 + i7) - (rootView.getWidth() / 2);
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, i3);
                view2.measure(makeMeasureSpec, makeMeasureSpec);
                int measuredHeight = view2.getMeasuredHeight();
                int i9 = iArr2[i4];
                int i10 = ((i9 + i2) - dimensionPixelOffset3) - measuredHeight;
                int i11 = i9 + height + dimensionPixelOffset3;
                if (z2) {
                    if (i10 >= 0) {
                        layoutParams.y = i10;
                    } else {
                        layoutParams.y = i11;
                    }
                } else if (measuredHeight + i11 <= rect.height()) {
                    layoutParams.y = i11;
                } else {
                    layoutParams.y = i10;
                }
            }
            ((WindowManager) context.getSystemService("window")).addView(view2, layoutParams);
            view.addOnAttachStateChangeListener(this);
            if (this.p) {
                j2 = 2500;
            } else {
                WeakHashMap weakHashMap = tc3.a;
                if ((view.getWindowSystemUiVisibility() & 1) == i4) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = 15000;
                }
                j2 = j - longPressTimeout;
            }
            e43 e43Var = this.l;
            view.removeCallbacks(e43Var);
            view.postDelayed(e43Var, j2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0064, code lost:
    
        if (java.lang.Math.abs(r5 - r3.n) <= r2) goto L30;
     */
    @Override // android.view.View.OnHoverListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onHover(android.view.View r4, android.view.MotionEvent r5) {
        /*
            r3 = this;
            g43 r4 = r3.o
            r0 = 0
            if (r4 == 0) goto La
            boolean r4 = r3.p
            if (r4 == 0) goto La
            goto L6f
        La:
            android.view.View r4 = r3.h
            android.content.Context r1 = r4.getContext()
            java.lang.String r2 = "accessibility"
            java.lang.Object r1 = r1.getSystemService(r2)
            android.view.accessibility.AccessibilityManager r1 = (android.view.accessibility.AccessibilityManager) r1
            boolean r2 = r1.isEnabled()
            if (r2 == 0) goto L25
            boolean r1 = r1.isTouchExplorationEnabled()
            if (r1 == 0) goto L25
            goto L6f
        L25:
            int r1 = r5.getAction()
            r2 = 7
            if (r1 == r2) goto L38
            r4 = 10
            if (r1 == r4) goto L31
            goto L6f
        L31:
            r4 = 1
            r3.q = r4
            r3.a()
            return r0
        L38:
            boolean r4 = r4.isEnabled()
            if (r4 == 0) goto L6f
            g43 r4 = r3.o
            if (r4 != 0) goto L6f
            float r4 = r5.getX()
            int r4 = (int) r4
            float r5 = r5.getY()
            int r5 = (int) r5
            boolean r1 = r3.q
            if (r1 != 0) goto L66
            int r1 = r3.m
            int r1 = r4 - r1
            int r1 = java.lang.Math.abs(r1)
            int r2 = r3.j
            if (r1 > r2) goto L66
            int r1 = r3.n
            int r1 = r5 - r1
            int r1 = java.lang.Math.abs(r1)
            if (r1 <= r2) goto L6f
        L66:
            r3.m = r4
            r3.n = r5
            r3.q = r0
            b(r3)
        L6f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f43.onHover(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        this.m = view.getWidth() / 2;
        this.n = view.getHeight() / 2;
        c(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        a();
    }
}
