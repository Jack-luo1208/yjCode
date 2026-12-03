package defpackage;

import android.graphics.PointF;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.events.EventDispatcher;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class z21 {
    public final ViewGroup a;
    public int b;
    public final float[] c;
    public boolean d;
    public long e;
    public final uz1 f;

    public z21(ViewGroup viewGroup) {
        viewGroup.getClass();
        this.a = viewGroup;
        this.b = -1;
        this.c = new float[2];
        this.e = Long.MIN_VALUE;
        this.f = new uz1(23);
    }

    public final void a(MotionEvent motionEvent, EventDispatcher eventDispatcher) {
        if (this.b == -1) {
            wg0.t("ReactNative", "Can't cancel already finished gesture. Is a child View trying to start a gesture from an UP/CANCEL event?");
            return;
        }
        f73.h(!this.d, "Expected to not have already sent a cancel for this gesture");
        f73.i(eventDispatcher);
        my1 my1Var = i43.j;
        int D = a21.D(this.a);
        int i = this.b;
        long j = this.e;
        float[] fArr = this.c;
        eventDispatcher.a(pa3.X(D, i, k43.CANCEL, motionEvent, j, fArr[0], fArr[1], this.f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int b(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        PointF pointF = p43.a;
        ViewGroup viewGroup = this.a;
        viewGroup.getClass();
        UiThreadUtil.assertOnUiThread();
        int id = viewGroup.getId();
        float[] fArr = this.c;
        fArr[0] = x;
        fArr[1] = y;
        View c = p43.c(viewGroup, null, fArr);
        if (c != 0) {
            while (c != 0 && c.getId() <= 0) {
                Object parent = c.getParent();
                c = parent instanceof View ? (View) parent : 0;
            }
            if (c != 0) {
                return c instanceof z62 ? ((z62) c).b(fArr[0], fArr[1]) : c.getId();
            }
        }
        return id;
    }

    public final void c(MotionEvent motionEvent, EventDispatcher eventDispatcher, ReactContext reactContext) {
        UIManager E;
        UIManager E2;
        UIManager E3;
        motionEvent.getClass();
        eventDispatcher.getClass();
        int action = motionEvent.getAction() & 255;
        k43 k43Var = k43.START;
        float[] fArr = this.c;
        ViewGroup viewGroup = this.a;
        if (action == 0) {
            if (this.b != -1) {
                wg0.g("ReactNative", "Got DOWN touch before receiving UP or CANCEL from last gesture");
            }
            this.d = false;
            this.e = motionEvent.getEventTime();
            this.b = b(motionEvent);
            int D = a21.D(viewGroup);
            int i = this.b;
            if (reactContext != null && (E3 = a21.E(reactContext)) != null) {
                E3.markActiveTouchForTag(D, i);
            }
            my1 my1Var = i43.j;
            eventDispatcher.a(pa3.X(a21.D(viewGroup), this.b, k43Var, motionEvent, this.e, fArr[0], fArr[1], this.f));
            return;
        }
        if (this.d) {
            return;
        }
        int i2 = this.b;
        if (i2 == -1) {
            wg0.g("ReactNative", "Unexpected state: received touch event but didn't get starting ACTION_DOWN for this gesture before");
            return;
        }
        k43 k43Var2 = k43.END;
        if (action == 1) {
            b(motionEvent);
            int D2 = a21.D(viewGroup);
            my1 my1Var2 = i43.j;
            eventDispatcher.a(pa3.X(D2, this.b, k43Var2, motionEvent, this.e, fArr[0], fArr[1], this.f));
            int i3 = this.b;
            if (reactContext != null && (E2 = a21.E(reactContext)) != null) {
                E2.sweepActiveTouchForTag(D2, i3);
            }
            this.b = -1;
            this.e = Long.MIN_VALUE;
            return;
        }
        if (action == 2) {
            b(motionEvent);
            my1 my1Var3 = i43.j;
            eventDispatcher.a(pa3.X(a21.D(viewGroup), this.b, k43.MOVE, motionEvent, this.e, fArr[0], fArr[1], this.f));
            return;
        }
        if (action == 5) {
            my1 my1Var4 = i43.j;
            eventDispatcher.a(pa3.X(a21.D(viewGroup), this.b, k43Var, motionEvent, this.e, fArr[0], fArr[1], this.f));
            return;
        }
        if (action == 6) {
            my1 my1Var5 = i43.j;
            eventDispatcher.a(pa3.X(a21.D(viewGroup), this.b, k43Var2, motionEvent, this.e, fArr[0], fArr[1], this.f));
            return;
        }
        if (action != 3) {
            wg0.t("ReactNative", "Warning : touch event was ignored. Action=" + action + " Target=" + i2);
            return;
        }
        if (((SparseIntArray) this.f.i).get((int) motionEvent.getDownTime(), -1) != -1) {
            a(motionEvent, eventDispatcher);
        } else {
            wg0.g("ReactNative", "Received an ACTION_CANCEL touch event for which we have no corresponding ACTION_DOWN");
        }
        int D3 = a21.D(viewGroup);
        int i4 = this.b;
        if (reactContext != null && (E = a21.E(reactContext)) != null) {
            E.sweepActiveTouchForTag(D3, i4);
        }
        this.b = -1;
        this.e = Long.MIN_VALUE;
    }

    public final void d(MotionEvent motionEvent, EventDispatcher eventDispatcher, ReactContext reactContext) {
        UIManager E;
        eventDispatcher.getClass();
        if (this.d) {
            return;
        }
        a(motionEvent, eventDispatcher);
        this.d = true;
        if (this.b != -1) {
            int D = a21.D(this.a);
            int i = this.b;
            if (reactContext != null && (E = a21.E(reactContext)) != null) {
                E.sweepActiveTouchForTag(D, i);
            }
        }
        this.b = -1;
    }
}
