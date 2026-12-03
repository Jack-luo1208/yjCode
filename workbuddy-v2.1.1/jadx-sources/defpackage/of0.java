package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class of0 extends tw2 {
    public final /* synthetic */ pf0 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public of0(pf0 pf0Var) {
        super(2);
        this.m = pf0Var;
    }

    @Override // defpackage.tw2
    public final boolean E(int i, int i2, Bundle bundle) {
        int i3;
        pf0 pf0Var = this.m;
        View view = pf0Var.i;
        if (i == -1) {
            WeakHashMap weakHashMap = tc3.a;
            return view.performAccessibilityAction(i2, bundle);
        }
        if (i2 == 1) {
            return pf0Var.w(i);
        }
        if (i2 == 2) {
            return pf0Var.j(i);
        }
        if (i2 != 64) {
            if (i2 != 128) {
                return pf0Var.s(i, i2);
            }
            if (pf0Var.k != i) {
                return false;
            }
            pf0Var.k = Integer.MIN_VALUE;
            view.invalidate();
            pf0Var.x(i, WorkletsWebSocket.MAX_HANDSHAKE_BYTES);
            return true;
        }
        AccessibilityManager accessibilityManager = pf0Var.h;
        if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled() || (i3 = pf0Var.k) == i) {
            return false;
        }
        if (i3 != Integer.MIN_VALUE) {
            pf0Var.k = Integer.MIN_VALUE;
            view.invalidate();
            pf0Var.x(i3, WorkletsWebSocket.MAX_HANDSHAKE_BYTES);
        }
        pf0Var.k = i;
        view.invalidate();
        pf0Var.x(i, 32768);
        return true;
    }

    @Override // defpackage.tw2
    public final b2 v(int i) {
        return new b2(AccessibilityNodeInfo.obtain(this.m.q(i).a));
    }

    @Override // defpackage.tw2
    public final b2 w(int i) {
        pf0 pf0Var = this.m;
        int i2 = i == 2 ? pf0Var.k : pf0Var.l;
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return v(i2);
    }
}
