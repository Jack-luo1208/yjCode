package defpackage;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ViewParent;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class c52 extends ad2 {
    public static final /* synthetic */ int H = 0;
    public int D;
    public boolean E;
    public boolean F;
    public b52 G;

    @Override // defpackage.ad2, android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (this.E && (qg0.b(motionEvent) || motionEvent.getActionMasked() == 11 || motionEvent.getActionMasked() == 12)) {
            b52 b52Var = this.G;
            b52Var.getClass();
            if (b52Var.a(motionEvent)) {
                return true;
            }
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    /* JADX WARN: Finally extract failed */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        ArrayDeque arrayDeque;
        ArrayList h;
        int i;
        int i2;
        r42 r42Var;
        motionEvent.getClass();
        if (this.E && motionEvent.getActionMasked() == 0) {
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            obtain.setAction(3);
            super.dispatchTouchEvent(obtain);
            obtain.recycle();
        }
        if (this.E) {
            b52 b52Var = this.G;
            b52Var.getClass();
            motionEvent2 = motionEvent;
            if (b52Var.a(motionEvent2)) {
                return true;
            }
        } else {
            motionEvent2 = motionEvent;
        }
        b52 b52Var2 = this.G;
        if (b52Var2 != null) {
            b52Var2.h = true;
        }
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        b52 b52Var3 = this.G;
        if (b52Var3 != null) {
            wt0 wt0Var = b52Var3.c;
            boolean z = false;
            b52Var3.h = false;
            int i3 = 6;
            int i4 = 5;
            if (b52Var3.i) {
                b52Var3.i = false;
                boolean z2 = (motionEvent2.getActionMasked() == 0 || motionEvent2.getActionMasked() == 5) ? false : true;
                if (wt0Var != null) {
                    long downTime = motionEvent2.getDownTime();
                    arrayDeque = wt0Var.h;
                    h = wt0Var.h();
                    Iterator it = wt0Var.f.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        ut0 ut0Var = (ut0) next;
                        boolean z3 = ((ut0Var instanceof uq1) && ((uq1) ut0Var).X.f(z2)) ? true : z;
                        boolean z4 = !ut0Var.L && ((i2 = ut0Var.m) == i4 || i2 == i3) && (r42Var = ut0Var.g) != null && (z2 || r42Var.K != downTime);
                        if (z3 || z4) {
                            h.add(next);
                        }
                        z = false;
                        i3 = 6;
                        i4 = 5;
                    }
                    try {
                        Iterator it2 = h.iterator();
                        it2.getClass();
                        while (it2.hasNext()) {
                            ut0 ut0Var2 = (ut0) it2.next();
                            if (wt0Var.k.remove(Integer.valueOf(ut0Var2.d))) {
                                wt0Var.g.remove(ut0Var2);
                            }
                        }
                        Iterator it3 = h.iterator();
                        while (it3.hasNext()) {
                            ((ut0) it3.next()).e();
                        }
                        wt0Var.k();
                        h.clear();
                        arrayDeque.addLast(h);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (b52Var3.j) {
                b52Var3.j = false;
                if (wt0Var != null) {
                    long eventTime = motionEvent2.getEventTime();
                    arrayDeque = wt0Var.h;
                    h = wt0Var.h();
                    Iterator it4 = wt0Var.f.iterator();
                    while (it4.hasNext()) {
                        Object next2 = it4.next();
                        ut0 ut0Var3 = (ut0) next2;
                        if (!ut0Var3.L && ((i = ut0Var3.m) == 5 || i == 6)) {
                            r42 r42Var2 = ut0Var3.g;
                            if (r42Var2 != null && r42Var2.L == eventTime) {
                                h.add(next2);
                            }
                        }
                    }
                    try {
                        Iterator it5 = h.iterator();
                        it5.getClass();
                        while (it5.hasNext()) {
                            ut0 ut0Var4 = (ut0) it5.next();
                            if (wt0Var.k.remove(Integer.valueOf(ut0Var4.d))) {
                                wt0Var.g.remove(ut0Var4);
                            }
                        }
                        Iterator it6 = h.iterator();
                        while (it6.hasNext()) {
                            ((ut0) it6.next()).e();
                        }
                        wt0Var.k();
                        h.clear();
                        arrayDeque.addLast(h);
                        return dispatchTouchEvent;
                    } finally {
                        h.clear();
                        arrayDeque.addLast(h);
                    }
                }
            }
        }
        return dispatchTouchEvent;
    }

    public final wt0 getOrchestrator() {
        b52 b52Var = this.G;
        if (b52Var != null) {
            return b52Var.c;
        }
        return null;
    }

    @Override // defpackage.ad2, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        boolean z;
        super.onAttachedToWindow();
        if (!this.F) {
            UiThreadUtil.assertOnUiThread();
            for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
                if (parent instanceof c52) {
                    z = false;
                    break;
                } else {
                    if (parent instanceof tj2) {
                        break;
                    }
                }
            }
        }
        z = true;
        this.E = z;
        if (!z) {
            Log.i("ReactNative", "[GESTURE HANDLER] Gesture handler is already enabled for a parent view");
        }
        if (this.E && this.G == null) {
            Context context = getContext();
            context.getClass();
            this.G = new b52((ReactContext) context, this, this.D);
        }
    }

    public final void q(n42 n42Var) {
        wt0 wt0Var;
        ArrayList<ut0> g;
        b52 b52Var = this.G;
        if (b52Var == null || (wt0Var = b52Var.c) == null || (g = wt0Var.b.g(n42Var)) == null) {
            return;
        }
        for (ut0 ut0Var : g) {
            if (ut0Var instanceof uq1) {
                wt0Var.i(ut0Var, n42Var, -1);
                uq1 uq1Var = (uq1) ut0Var;
                ut0Var.k = true;
                uq1Var.d();
                uq1Var.a(false);
                uq1Var.k();
                ut0Var.k = false;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        if (this.E && z) {
            b52 b52Var = this.G;
            b52Var.getClass();
            wt0 wt0Var = b52Var.c;
            if (wt0Var != null && !b52Var.g) {
                if (b52Var.h) {
                    b52Var.i = true;
                }
                ArrayDeque arrayDeque = wt0Var.h;
                ArrayList h = wt0Var.h();
                Iterator it = wt0Var.f.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    int i = ((ut0) next).m;
                    if (i == 3 || i == 4 || i == 1 || i == 2) {
                        h.add(next);
                    }
                }
                try {
                    Iterator it2 = h.iterator();
                    it2.getClass();
                    while (it2.hasNext()) {
                        ut0 ut0Var = (ut0) it2.next();
                        if (wt0Var.k.remove(Integer.valueOf(ut0Var.d))) {
                            wt0Var.g.remove(ut0Var);
                        }
                    }
                    Iterator it3 = h.iterator();
                    while (it3.hasNext()) {
                        ((ut0) it3.next()).e();
                    }
                    wt0Var.k();
                    h.clear();
                    arrayDeque.addLast(h);
                } catch (Throwable th) {
                    h.clear();
                    arrayDeque.addLast(h);
                    throw th;
                }
            }
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    public final void setModuleId(int i) {
        this.D = i;
    }

    public final void setUnstableForceActive(boolean z) {
        this.F = z;
    }
}
