package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerListener;
import com.facebook.react.bridge.UiThreadUtil;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fj1 implements UIManagerListener {
    public final FrameLayout h;
    public final boolean i;
    public ej1 j;
    public WeakReference k;
    public Rect l;
    public boolean m;

    public fj1(FrameLayout frameLayout, boolean z) {
        this.h = frameLayout;
        this.i = z;
    }

    public final void a() {
        float y;
        int height;
        ej1 ej1Var = this.j;
        if (ej1Var == null) {
            return;
        }
        FrameLayout frameLayout = this.h;
        ad2 ad2Var = (ad2) frameLayout.getChildAt(0);
        if (ad2Var == null) {
            return;
        }
        boolean z = this.i;
        int scrollX = z ? frameLayout.getScrollX() : frameLayout.getScrollY();
        int childCount = ad2Var.getChildCount();
        for (int i = ej1Var.a; i < childCount; i++) {
            View childAt = ad2Var.getChildAt(i);
            if (z) {
                y = childAt.getX();
                height = childAt.getWidth();
            } else {
                y = childAt.getY();
                height = childAt.getHeight();
            }
            if (y + height > scrollX || i == ad2Var.getChildCount() - 1) {
                this.k = new WeakReference(childAt);
                Rect rect = new Rect();
                childAt.getHitRect(rect);
                this.l = rect;
                return;
            }
        }
    }

    public final UIManager b() {
        ReactContext reactContext = (ReactContext) this.h.getContext();
        if (reactContext == null) {
            w82.r("Required value was null.");
            return null;
        }
        UIManager E = a21.E(reactContext);
        if (E != null) {
            return E;
        }
        w82.r("Required value was null.");
        return null;
    }

    public final void c() {
        if (this.m) {
            return;
        }
        this.m = true;
        b().addUIManagerEventListener(this);
    }

    public final void d() {
        if (this.m) {
            this.m = false;
            b().removeUIManagerEventListener(this);
        }
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void didDispatchMountItems(UIManager uIManager) {
        uIManager.getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.react.bridge.UIManagerListener
    public final void didMountItems(UIManager uIManager) {
        Rect rect;
        View view;
        uIManager.getClass();
        ej1 ej1Var = this.j;
        if (ej1Var == null) {
            return;
        }
        Integer num = ej1Var.b;
        WeakReference weakReference = this.k;
        if (weakReference == null || (rect = this.l) == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        Rect rect2 = new Rect();
        view.getHitRect(rect2);
        boolean z = this.i;
        FrameLayout frameLayout = this.h;
        if (z) {
            int i = rect2.left - rect.left;
            if (i != 0) {
                int scrollX = frameLayout.getScrollX();
                ib2 ib2Var = (ib2) frameLayout;
                ib2Var.g(i + scrollX, frameLayout.getScrollY());
                this.l = rect2;
                if (num == null || scrollX > num.intValue()) {
                    return;
                }
                ib2Var.i(0, frameLayout.getScrollY());
                return;
            }
            return;
        }
        int i2 = rect2.top - rect.top;
        if (i2 != 0) {
            int scrollY = frameLayout.getScrollY();
            ib2 ib2Var2 = (ib2) frameLayout;
            ib2Var2.g(frameLayout.getScrollX(), i2 + scrollY);
            this.l = rect2;
            if (num == null || scrollY > num.intValue()) {
                return;
            }
            ib2Var2.i(frameLayout.getScrollX(), 0);
        }
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void didScheduleMountItems(UIManager uIManager) {
        uIManager.getClass();
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void willDispatchViewUpdates(UIManager uIManager) {
        uIManager.getClass();
        UiThreadUtil.runOnUiThread(new x4(29, this));
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public final void willMountItems(UIManager uIManager) {
        uIManager.getClass();
        a();
    }
}
