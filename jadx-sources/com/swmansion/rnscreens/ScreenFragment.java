package com.swmansion.rnscreens;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import defpackage.a21;
import defpackage.aq1;
import defpackage.b41;
import defpackage.cn2;
import defpackage.dn2;
import defpackage.dp0;
import defpackage.en2;
import defpackage.jn2;
import defpackage.jo0;
import defpackage.pm2;
import defpackage.tm2;
import defpackage.vn2;
import defpackage.x7;
import defpackage.z90;
import java.util.ArrayList;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0005\u0006B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/swmansion/rnscreens/ScreenFragment;", "Ldp0;", "Len2;", "<init>", "()V", "cn2", "dn2", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public class ScreenFragment extends dp0 implements en2 {
    public final pm2 e0;
    public final ArrayList f0;
    public boolean g0;
    public float h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;

    public ScreenFragment() {
        this.f0 = new ArrayList();
        this.h0 = -1.0f;
        this.i0 = true;
        this.j0 = true;
        throw new IllegalStateException("Screen fragments should never be restored. Follow instructions from https://github.com/software-mansion/react-native-screens/issues/17#issuecomment-424704067 to properly configure your main activity.");
    }

    public ScreenFragment(pm2 pm2Var) {
        pm2Var.getClass();
        this.f0 = new ArrayList();
        this.h0 = -1.0f;
        this.i0 = true;
        this.j0 = true;
        this.e0 = pm2Var;
    }

    @Override // defpackage.dp0
    public View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        a0().setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        Context n = n();
        if (n == null) {
            return null;
        }
        dn2 dn2Var = new dn2(n);
        pm2 a0 = a0();
        jo0.Q(a0);
        dn2Var.addView(a0);
        return dn2Var;
    }

    @Override // defpackage.dp0
    public final void D() {
        this.M = true;
        tm2 container = a0().getContainer();
        if (container == null || !container.c(a0().getFragmentWrapper())) {
            Context context = a0().getContext();
            if (context instanceof ReactContext) {
                int C = a21.C(context);
                a0().getId();
                a21.x((ReactContext) context).a(new z90(C, a0().getId(), 15));
            }
        }
        this.f0.clear();
    }

    @Override // defpackage.dp0
    public final void J() {
        this.M = true;
        if (this.g0) {
            this.g0 = false;
            aq1.A0(a0(), b0(), c0());
        }
    }

    public final void W() {
        Context context = a0().getContext();
        context.getClass();
        ReactContext reactContext = (ReactContext) context;
        int C = a21.C(reactContext);
        a0().getId();
        a21.x(reactContext).a(new z90(C, a0().getId(), 9));
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001d, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x001f, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0027, code lost:
    
        if (r0.j0 == false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        if (r0.i0 == false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void X(defpackage.cn2 r7, defpackage.en2 r8) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swmansion.rnscreens.ScreenFragment.X(cn2, en2):void");
    }

    public final void Y(float f, boolean z) {
        if (!(this instanceof ScreenStackFragment) || this.h0 == f) {
            return;
        }
        float max = Math.max(0.0f, Math.min(1.0f, f));
        this.h0 = max;
        short s = (short) (max == 0.0f ? 1 : max == 1.0f ? 2 : 3);
        ScreenStackFragment screenStackFragment = (ScreenStackFragment) this;
        tm2 container = screenStackFragment.a0().getContainer();
        boolean goingForward = container instanceof jn2 ? ((jn2) container).getGoingForward() : false;
        Context context = screenStackFragment.a0().getContext();
        context.getClass();
        ReactContext reactContext = (ReactContext) context;
        screenStackFragment.a0().getId();
        a21.x(reactContext).a(new vn2(a21.C(reactContext), screenStackFragment.a0().getId(), this.h0, z, goingForward, s));
    }

    public final void Z(boolean z) {
        this.k0 = !z;
        dp0 dp0Var = this.D;
        if (dp0Var != null && (dp0Var instanceof ScreenFragment) && ((ScreenFragment) dp0Var).k0) {
            return;
        }
        if (this.h >= 7) {
            UiThreadUtil.runOnUiThread(new b41(z, this, 2));
        } else if (z) {
            X(cn2.j, this);
            Y(1.0f, true);
        } else {
            X(cn2.k, this);
            Y(0.0f, true);
        }
    }

    public final pm2 a0() {
        pm2 pm2Var = this.e0;
        if (pm2Var != null) {
            return pm2Var;
        }
        a21.Z("screen");
        throw null;
    }

    public final Activity b0() {
        dp0 fragment;
        x7 l;
        x7 l2 = l();
        if (l2 != null) {
            return l2;
        }
        Context context = a0().getContext();
        if (context instanceof ReactContext) {
            ReactContext reactContext = (ReactContext) context;
            if (reactContext.getCurrentActivity() != null) {
                return reactContext.getCurrentActivity();
            }
        }
        for (ViewParent container = a0().getContainer(); container != null; container = container.getParent()) {
            if ((container instanceof pm2) && (fragment = ((pm2) container).getFragment()) != null && (l = fragment.l()) != null) {
                return l;
            }
        }
        return null;
    }

    @Override // defpackage.en2
    public boolean c() {
        return false;
    }

    public final ReactContext c0() {
        if (n() instanceof ReactContext) {
            Context n = n();
            n.getClass();
            return (ReactContext) n;
        }
        if (a0().getContext() instanceof ReactContext) {
            Context context = a0().getContext();
            context.getClass();
            return (ReactContext) context;
        }
        for (ViewParent container = a0().getContainer(); container != null; container = container.getParent()) {
            if (container instanceof pm2) {
                pm2 pm2Var = (pm2) container;
                if (pm2Var.getContext() instanceof ReactContext) {
                    Context context2 = pm2Var.getContext();
                    context2.getClass();
                    return (ReactContext) context2;
                }
            }
        }
        return null;
    }

    @Override // defpackage.en2
    public void d() {
        x7 l = l();
        if (l == null) {
            this.g0 = true;
        } else {
            aq1.A0(a0(), l, c0());
        }
    }
}
