package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.ContextThemeWrapper;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class gj extends j9 implements AccessibilityManager.AccessibilityStateChangeListener {
    public final AccessibilityManager k;
    public BottomSheetBehavior l;
    public final GestureDetector m;
    public boolean n;
    public boolean o;
    public boolean p;
    public final String q;
    public final String r;
    public final cj s;

    public gj(ContextThemeWrapper contextThemeWrapper) {
        super(zk2.L(contextThemeWrapper, null, R.attr.bottomSheetDragHandleStyle, R.style.Widget_Material3_BottomSheet_DragHandle, new int[0]), null, R.attr.bottomSheetDragHandleStyle);
        this.o = false;
        this.p = false;
        this.q = getResources().getString(R.string.bottomsheet_action_expand);
        this.r = getResources().getString(R.string.bottomsheet_action_collapse);
        this.s = new cj(1, this);
        fj fjVar = new fj(0, this);
        Context context = getContext();
        this.m = new GestureDetector(context, fjVar, new Handler(Looper.getMainLooper()));
        this.k = (AccessibilityManager) context.getSystemService("accessibility");
        tc3.p(this, new bb2(3, this));
    }

    private void setBottomSheetBehavior(BottomSheetBehavior<?> bottomSheetBehavior) {
        BottomSheetBehavior bottomSheetBehavior2 = this.l;
        cj cjVar = this.s;
        if (bottomSheetBehavior2 != null) {
            bottomSheetBehavior2.I(cjVar);
            this.l.J(null);
            this.l.Y = null;
        }
        this.l = bottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.J(this);
            BottomSheetBehavior bottomSheetBehavior3 = this.l;
            bottomSheetBehavior3.getClass();
            bottomSheetBehavior3.Y = new WeakReference(this);
            c(this.l.N);
            this.l.w(cjVar);
        }
        setClickable(this.l != null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x000d, code lost:
    
        if (r1 == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean b() {
        /*
            r6 = this;
            com.google.android.material.bottomsheet.BottomSheetBehavior r0 = r6.l
            if (r0 == 0) goto L23
            boolean r1 = r0.b
            int r2 = r0.N
            r3 = 6
            r4 = 3
            r5 = 4
            if (r2 != r5) goto L10
            if (r1 != 0) goto L1d
            goto L1e
        L10:
            if (r2 != r4) goto L17
            if (r1 != 0) goto L15
            goto L1e
        L15:
            r3 = r5
            goto L1e
        L17:
            boolean r6 = r6.n
            if (r6 == 0) goto L1c
            goto L1d
        L1c:
            r4 = r5
        L1d:
            r3 = r4
        L1e:
            r0.P(r3)
            r6 = 1
            return r6
        L23:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj.b():boolean");
    }

    public final void c(int i) {
        if (i == 4) {
            this.n = true;
        } else if (i == 3) {
            this.n = false;
        }
        tc3.n(this, u1.g, this.n ? this.q : this.r, new ej(0, this));
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z) {
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        BottomSheetBehavior<?> bottomSheetBehavior;
        super.onAttachedToWindow();
        View view = this;
        while (true) {
            Object parent = view.getParent();
            bottomSheetBehavior = null;
            view = parent instanceof View ? (View) parent : null;
            if (view == null) {
                break;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof bx) {
                yw ywVar = ((bx) layoutParams).a;
                if (ywVar instanceof BottomSheetBehavior) {
                    bottomSheetBehavior = (BottomSheetBehavior) ywVar;
                    break;
                }
            }
        }
        setBottomSheetBehavior(bottomSheetBehavior);
        AccessibilityManager accessibilityManager = this.k;
        if (accessibilityManager != null) {
            accessibilityManager.addAccessibilityStateChangeListener(this);
            accessibilityManager.isEnabled();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        AccessibilityManager accessibilityManager = this.k;
        if (accessibilityManager != null) {
            accessibilityManager.removeAccessibilityStateChangeListener(this);
        }
        setBottomSheetBehavior(null);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return (this.p || this.o) ? super.onTouchEvent(motionEvent) : this.m.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.p = onClickListener != null;
        super.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.o = onTouchListener != null;
        super.setOnTouchListener(onTouchListener);
    }
}
