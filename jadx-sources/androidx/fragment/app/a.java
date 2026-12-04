package androidx.fragment.app;

import ai.workbuddy.mobile.R;
import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import defpackage.ap0;
import defpackage.b30;
import defpackage.bq0;
import defpackage.bq1;
import defpackage.bu2;
import defpackage.cp0;
import defpackage.cq0;
import defpackage.dp0;
import defpackage.dq0;
import defpackage.du2;
import defpackage.eq0;
import defpackage.eu2;
import defpackage.fp0;
import defpackage.fq0;
import defpackage.hf1;
import defpackage.if1;
import defpackage.jp0;
import defpackage.ko;
import defpackage.l;
import defpackage.lf1;
import defpackage.nf1;
import defpackage.op0;
import defpackage.sq0;
import defpackage.st2;
import defpackage.tc3;
import defpackage.up0;
import defpackage.vp0;
import defpackage.w82;
import defpackage.wc3;
import defpackage.x7;
import defpackage.xg1;
import defpackage.xp0;
import defpackage.ya;
import defpackage.yp0;
import defpackage.z53;
import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.modules.v2.jsi.AttachedRuntime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class a {
    public final jp0 a;
    public final l b;
    public final dp0 c;
    public boolean d = false;
    public int e = -1;

    public a(jp0 jp0Var, l lVar, dp0 dp0Var) {
        this.a = jp0Var;
        this.b = lVar;
        this.c = dp0Var;
    }

    public a(jp0 jp0Var, l lVar, dp0 dp0Var, Bundle bundle) {
        this.a = jp0Var;
        this.b = lVar;
        this.c = dp0Var;
        dp0Var.j = null;
        dp0Var.k = null;
        dp0Var.z = 0;
        dp0Var.v = false;
        dp0Var.r = false;
        dp0 dp0Var2 = dp0Var.n;
        dp0Var.o = dp0Var2 != null ? dp0Var2.l : null;
        dp0Var.n = null;
        dp0Var.i = bundle;
        dp0Var.m = bundle.getBundle("arguments");
    }

    public a(jp0 jp0Var, l lVar, ClassLoader classLoader, op0 op0Var, Bundle bundle) {
        this.a = jp0Var;
        this.b = lVar;
        cq0 cq0Var = (cq0) bundle.getParcelable("state");
        dp0 a = op0Var.a(cq0Var.h);
        a.l = cq0Var.i;
        a.u = cq0Var.j;
        a.w = cq0Var.k;
        a.x = true;
        a.E = cq0Var.l;
        a.F = cq0Var.m;
        a.G = cq0Var.n;
        a.J = cq0Var.o;
        a.s = cq0Var.p;
        a.I = cq0Var.q;
        a.H = cq0Var.r;
        a.V = if1.values()[cq0Var.s];
        a.o = cq0Var.t;
        a.p = cq0Var.u;
        a.Q = cq0Var.v;
        this.c = a;
        a.i = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        a.U(bundle2);
        if (up0.L(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a);
        }
    }

    public final void a() {
        boolean L = up0.L(3);
        dp0 dp0Var = this.c;
        if (L) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + dp0Var);
        }
        Bundle bundle = dp0Var.i;
        if (bundle != null) {
            bundle.getBundle("savedInstanceState");
        }
        dp0Var.C.S();
        dp0Var.h = 3;
        dp0Var.M = false;
        dp0Var.w();
        if (!dp0Var.M) {
            ya.g(dp0Var, " did not call through to super.onActivityCreated()");
            return;
        }
        if (up0.L(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + dp0Var);
        }
        if (dp0Var.O != null) {
            Bundle bundle2 = dp0Var.i;
            Bundle bundle3 = bundle2 != null ? bundle2.getBundle("savedInstanceState") : null;
            SparseArray<Parcelable> sparseArray = dp0Var.j;
            if (sparseArray != null) {
                dp0Var.O.restoreHierarchyState(sparseArray);
                dp0Var.j = null;
            }
            dp0Var.M = false;
            dp0Var.O(bundle3);
            if (!dp0Var.M) {
                ya.g(dp0Var, " did not call through to super.onViewStateRestored()");
                return;
            } else if (dp0Var.O != null) {
                dp0Var.X.c(hf1.ON_CREATE);
            }
        }
        dp0Var.i = null;
        vp0 vp0Var = dp0Var.C;
        vp0Var.H = false;
        vp0Var.I = false;
        vp0Var.O.i = false;
        vp0Var.u(4);
        this.a.y0(dp0Var, false);
    }

    public final void b() {
        View view;
        View view2;
        dp0 dp0Var = this.c;
        dp0 E = up0.E(dp0Var.N);
        dp0 dp0Var2 = dp0Var.D;
        if (E != null && E != dp0Var2) {
            int i = dp0Var.F;
            dq0 dq0Var = eq0.a;
            StringBuilder sb = new StringBuilder("Attempting to nest fragment ");
            sb.append(dp0Var);
            sb.append(" within the view of parent fragment ");
            sb.append(E);
            sb.append(" via container with ID ");
            eq0.b(new bq0(dp0Var, st2.m(sb, i, " without using parent's childFragmentManager")));
            eq0.a(dp0Var).getClass();
        }
        ArrayList arrayList = (ArrayList) this.b.j;
        ViewGroup viewGroup = dp0Var.N;
        int i2 = -1;
        if (viewGroup != null) {
            int indexOf = arrayList.indexOf(dp0Var);
            int i3 = indexOf - 1;
            while (true) {
                if (i3 < 0) {
                    while (true) {
                        indexOf++;
                        if (indexOf >= arrayList.size()) {
                            break;
                        }
                        dp0 dp0Var3 = (dp0) arrayList.get(indexOf);
                        if (dp0Var3.N == viewGroup && (view = dp0Var3.O) != null) {
                            i2 = viewGroup.indexOfChild(view);
                            break;
                        }
                    }
                } else {
                    dp0 dp0Var4 = (dp0) arrayList.get(i3);
                    if (dp0Var4.N == viewGroup && (view2 = dp0Var4.O) != null) {
                        i2 = viewGroup.indexOfChild(view2) + 1;
                        break;
                    }
                    i3--;
                }
            }
        }
        dp0Var.N.addView(dp0Var.O, i2);
    }

    public final void c() {
        a aVar;
        boolean L = up0.L(3);
        dp0 dp0Var = this.c;
        if (L) {
            Log.d("FragmentManager", "moveto ATTACHED: " + dp0Var);
        }
        dp0 dp0Var2 = dp0Var.n;
        l lVar = this.b;
        if (dp0Var2 != null) {
            aVar = (a) ((HashMap) lVar.i).get(dp0Var2.l);
            if (aVar == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(dp0Var);
                dp0 dp0Var3 = dp0Var.n;
                sb.append(" declared target fragment ");
                sb.append(dp0Var3);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
            dp0Var.o = dp0Var.n.l;
            dp0Var.n = null;
        } else {
            String str = dp0Var.o;
            if (str != null) {
                aVar = (a) ((HashMap) lVar.i).get(str);
                if (aVar == null) {
                    StringBuilder sb2 = new StringBuilder("Fragment ");
                    sb2.append(dp0Var);
                    sb2.append(" declared target fragment ");
                    w82.r(st2.o(sb2, dp0Var.o, " that does not belong to this FragmentManager!"));
                    return;
                }
            } else {
                aVar = null;
            }
        }
        if (aVar != null) {
            aVar.k();
        }
        up0 up0Var = dp0Var.A;
        dp0Var.B = up0Var.w;
        dp0Var.D = up0Var.y;
        jp0 jp0Var = this.a;
        jp0Var.E0(dp0Var, false);
        ArrayList arrayList = dp0Var.b0;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            dp0 dp0Var4 = ((ap0) it.next()).a;
            dp0Var4.a0.f();
            bq1.p(dp0Var4);
            Bundle bundle = dp0Var4.i;
            dp0Var4.a0.g(bundle != null ? bundle.getBundle("registryState") : null);
        }
        arrayList.clear();
        dp0Var.C.b(dp0Var.B, dp0Var.j(), dp0Var);
        dp0Var.h = 0;
        dp0Var.M = false;
        dp0Var.y(dp0Var.B.v);
        if (!dp0Var.M) {
            ya.g(dp0Var, " did not call through to super.onAttach()");
            return;
        }
        Iterator it2 = dp0Var.A.p.iterator();
        while (it2.hasNext()) {
            ((yp0) it2.next()).c();
        }
        vp0 vp0Var = dp0Var.C;
        vp0Var.H = false;
        vp0Var.I = false;
        vp0Var.O.i = false;
        vp0Var.u(0);
        jp0Var.z0(dp0Var, false);
    }

    public final int d() {
        dp0 dp0Var = this.c;
        if (dp0Var.A == null) {
            return dp0Var.h;
        }
        int i = this.e;
        int ordinal = dp0Var.V.ordinal();
        if (ordinal == 1) {
            i = Math.min(i, 0);
        } else if (ordinal == 2) {
            i = Math.min(i, 1);
        } else if (ordinal == 3) {
            i = Math.min(i, 5);
        } else if (ordinal != 4) {
            i = Math.min(i, -1);
        }
        if (dp0Var.u) {
            boolean z = dp0Var.v;
            int i2 = this.e;
            if (z) {
                i = Math.max(i2, 2);
                View view = dp0Var.O;
                if (view != null && view.getParent() == null) {
                    i = Math.min(i, 2);
                }
            } else {
                i = i2 < 4 ? Math.min(i, dp0Var.h) : Math.min(i, 1);
            }
        }
        if (dp0Var.w && dp0Var.N == null) {
            i = Math.min(i, 4);
        }
        if (!dp0Var.r) {
            i = Math.min(i, 1);
        }
        ViewGroup viewGroup = dp0Var.N;
        if (viewGroup != null) {
            b30 i3 = b30.i(viewGroup, dp0Var.p());
            du2 f = i3.f(dp0Var);
            int i4 = f != null ? f.b : 0;
            du2 g = i3.g(dp0Var);
            r3 = g != null ? g.b : 0;
            int i5 = i4 == 0 ? -1 : eu2.a[st2.x(i4)];
            if (i5 != -1 && i5 != 1) {
                r3 = i4;
            }
        }
        if (r3 == 2) {
            i = Math.min(i, 6);
        } else if (r3 == 3) {
            i = Math.max(i, 3);
        } else if (dp0Var.s) {
            i = dp0Var.v() ? Math.min(i, 1) : Math.min(i, -1);
        }
        if (dp0Var.P && dp0Var.h < 5) {
            i = Math.min(i, 4);
        }
        if (dp0Var.t) {
            i = Math.max(i, 3);
        }
        if (up0.L(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i + " for " + dp0Var);
        }
        return i;
    }

    public final void e() {
        Bundle bundle;
        boolean L = up0.L(3);
        final dp0 dp0Var = this.c;
        if (L) {
            Log.d("FragmentManager", "moveto CREATED: " + dp0Var);
        }
        Bundle bundle2 = dp0Var.i;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle("savedInstanceState") : null;
        if (dp0Var.T) {
            dp0Var.h = 1;
            Bundle bundle4 = dp0Var.i;
            if (bundle4 == null || (bundle = bundle4.getBundle("childFragmentManager")) == null) {
                return;
            }
            dp0Var.C.Y(bundle);
            vp0 vp0Var = dp0Var.C;
            vp0Var.H = false;
            vp0Var.I = false;
            vp0Var.O.i = false;
            vp0Var.u(1);
            return;
        }
        jp0 jp0Var = this.a;
        jp0Var.F0(dp0Var, false);
        dp0Var.C.S();
        dp0Var.h = 1;
        dp0Var.M = false;
        dp0Var.W.a(new lf1() { // from class: androidx.fragment.app.Fragment$6
            @Override // defpackage.lf1
            public final void d(nf1 nf1Var, hf1 hf1Var) {
                View view;
                if (hf1Var != hf1.ON_STOP || (view = dp0.this.O) == null) {
                    return;
                }
                view.cancelPendingInputEvents();
            }
        });
        dp0Var.z(bundle3);
        dp0Var.T = true;
        if (!dp0Var.M) {
            ya.g(dp0Var, " did not call through to super.onCreate()");
        } else {
            dp0Var.W.d(hf1.ON_CREATE);
            jp0Var.A0(dp0Var, false);
        }
    }

    public final void f() {
        String str;
        dp0 dp0Var = this.c;
        if (dp0Var.u) {
            return;
        }
        if (up0.L(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + dp0Var);
        }
        Bundle bundle = dp0Var.i;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater G = dp0Var.G(bundle2);
        ViewGroup viewGroup2 = dp0Var.N;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = dp0Var.F;
            if (i != 0) {
                if (i == -1) {
                    wc3.a(dp0Var, " for a container view with no id", "Cannot create fragment ");
                    return;
                }
                viewGroup = (ViewGroup) dp0Var.A.x.T(i);
                if (viewGroup == null) {
                    if (!dp0Var.x && !dp0Var.w) {
                        try {
                            str = dp0Var.R().getResources().getResourceName(dp0Var.F);
                        } catch (Resources.NotFoundException unused) {
                            str = AttachedRuntime.DEFAULT_ENGINE_NAME;
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(dp0Var.F) + " (" + str + ") for fragment " + dp0Var);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    dq0 dq0Var = eq0.a;
                    eq0.b(new fq0(dp0Var, viewGroup, 1));
                    eq0.a(dp0Var).getClass();
                }
            }
        }
        dp0Var.N = viewGroup;
        dp0Var.P(G, viewGroup, bundle2);
        if (dp0Var.O != null) {
            if (up0.L(3)) {
                Log.d("FragmentManager", "moveto VIEW_CREATED: " + dp0Var);
            }
            dp0Var.O.setSaveFromParentEnabled(false);
            dp0Var.O.setTag(R.id.fragment_container_view_tag, dp0Var);
            if (viewGroup != null) {
                b();
            }
            if (dp0Var.H) {
                dp0Var.O.setVisibility(8);
            }
            boolean isAttachedToWindow = dp0Var.O.isAttachedToWindow();
            View view = dp0Var.O;
            if (isAttachedToWindow) {
                WeakHashMap weakHashMap = tc3.a;
                view.requestApplyInsets();
            } else {
                view.addOnAttachStateChangeListener(new ko(2, view));
            }
            Bundle bundle3 = dp0Var.i;
            if (bundle3 != null) {
                bundle3.getBundle("savedInstanceState");
            }
            dp0Var.N(dp0Var.O);
            dp0Var.C.u(2);
            this.a.K0(dp0Var, dp0Var.O, false);
            int visibility = dp0Var.O.getVisibility();
            dp0Var.k().n = dp0Var.O.getAlpha();
            if (dp0Var.N != null && visibility == 0) {
                View findFocus = dp0Var.O.findFocus();
                if (findFocus != null) {
                    dp0Var.k().o = findFocus;
                    if (up0.L(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + dp0Var);
                    }
                }
                dp0Var.O.setAlpha(0.0f);
            }
        }
        dp0Var.h = 2;
    }

    public final void g() {
        dp0 d;
        boolean L = up0.L(3);
        dp0 dp0Var = this.c;
        if (L) {
            Log.d("FragmentManager", "movefrom CREATED: " + dp0Var);
        }
        boolean z = true;
        boolean z2 = dp0Var.s && !dp0Var.v();
        l lVar = this.b;
        if (z2) {
            lVar.G(dp0Var.l, null);
        }
        if (!z2) {
            xp0 xp0Var = (xp0) lVar.l;
            if (!((xp0Var.d.containsKey(dp0Var.l) && xp0Var.g) ? xp0Var.h : true)) {
                String str = dp0Var.o;
                if (str != null && (d = lVar.d(str)) != null && d.J) {
                    dp0Var.n = d;
                }
                dp0Var.h = 0;
                return;
            }
        }
        fp0 fp0Var = dp0Var.B;
        if (fp0Var != null) {
            z = ((xp0) lVar.l).h;
        } else {
            x7 x7Var = fp0Var.v;
            if (x7Var != null) {
                z = true ^ x7Var.isChangingConfigurations();
            }
        }
        if (z2 || z) {
            ((xp0) lVar.l).c(dp0Var, false);
        }
        dp0Var.C.l();
        dp0Var.W.d(hf1.ON_DESTROY);
        dp0Var.h = 0;
        dp0Var.M = false;
        dp0Var.T = false;
        dp0Var.D();
        if (!dp0Var.M) {
            ya.g(dp0Var, " did not call through to super.onDestroy()");
            return;
        }
        this.a.B0(dp0Var, false);
        Iterator it = lVar.o().iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar != null) {
                dp0 dp0Var2 = aVar.c;
                if (dp0Var.l.equals(dp0Var2.o)) {
                    dp0Var2.n = dp0Var;
                    dp0Var2.o = null;
                }
            }
        }
        String str2 = dp0Var.o;
        if (str2 != null) {
            dp0Var.n = lVar.d(str2);
        }
        lVar.A(this);
    }

    public final void h() {
        View view;
        boolean L = up0.L(3);
        dp0 dp0Var = this.c;
        if (L) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + dp0Var);
        }
        ViewGroup viewGroup = dp0Var.N;
        if (viewGroup != null && (view = dp0Var.O) != null) {
            viewGroup.removeView(view);
        }
        dp0Var.C.u(1);
        if (dp0Var.O != null) {
            sq0 sq0Var = dp0Var.X;
            sq0Var.d();
            if (sq0Var.l.d.compareTo(if1.j) >= 0) {
                dp0Var.X.c(hf1.ON_DESTROY);
            }
        }
        dp0Var.h = 1;
        dp0Var.M = false;
        dp0Var.E();
        if (!dp0Var.M) {
            ya.g(dp0Var, " did not call through to super.onDestroyView()");
            return;
        }
        bu2 bu2Var = ((xg1) new z53(dp0Var.g(), xg1.e).a(xg1.class)).d;
        if (bu2Var.e() > 0) {
            bu2Var.f(0).getClass();
            ya.a();
            return;
        }
        dp0Var.y = false;
        this.a.L0(dp0Var, false);
        dp0Var.N = null;
        dp0Var.O = null;
        dp0Var.X = null;
        dp0Var.Y.f(null);
        dp0Var.v = false;
    }

    public final void i() {
        boolean L = up0.L(3);
        dp0 dp0Var = this.c;
        if (L) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + dp0Var);
        }
        dp0Var.h = -1;
        dp0Var.M = false;
        dp0Var.F();
        if (!dp0Var.M) {
            ya.g(dp0Var, " did not call through to super.onDetach()");
            return;
        }
        vp0 vp0Var = dp0Var.C;
        if (!vp0Var.J) {
            vp0Var.l();
            dp0Var.C = new vp0();
        }
        this.a.C0(dp0Var, false);
        dp0Var.h = -1;
        dp0Var.B = null;
        dp0Var.D = null;
        dp0Var.A = null;
        if (!dp0Var.s || dp0Var.v()) {
            xp0 xp0Var = (xp0) this.b.l;
            if (!((xp0Var.d.containsKey(dp0Var.l) && xp0Var.g) ? xp0Var.h : true)) {
                return;
            }
        }
        if (up0.L(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + dp0Var);
        }
        dp0Var.s();
    }

    public final void j() {
        dp0 dp0Var = this.c;
        if (dp0Var.u && dp0Var.v && !dp0Var.y) {
            if (up0.L(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + dp0Var);
            }
            Bundle bundle = dp0Var.i;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            dp0Var.P(dp0Var.G(bundle2), null, bundle2);
            View view = dp0Var.O;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                dp0Var.O.setTag(R.id.fragment_container_view_tag, dp0Var);
                if (dp0Var.H) {
                    dp0Var.O.setVisibility(8);
                }
                Bundle bundle3 = dp0Var.i;
                if (bundle3 != null) {
                    bundle3.getBundle("savedInstanceState");
                }
                dp0Var.N(dp0Var.O);
                dp0Var.C.u(2);
                this.a.K0(dp0Var, dp0Var.O, false);
                dp0Var.h = 2;
            }
        }
    }

    public final void k() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        l lVar = this.b;
        boolean z = this.d;
        dp0 dp0Var = this.c;
        if (z) {
            if (up0.L(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + dp0Var);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z2 = false;
            while (true) {
                int d = d();
                int i = dp0Var.h;
                int i2 = 3;
                if (d == i) {
                    if (!z2 && i == -1 && dp0Var.s && !dp0Var.v()) {
                        if (up0.L(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + dp0Var);
                        }
                        ((xp0) lVar.l).c(dp0Var, true);
                        lVar.A(this);
                        if (up0.L(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + dp0Var);
                        }
                        dp0Var.s();
                    }
                    if (dp0Var.S) {
                        if (dp0Var.O != null && (viewGroup = dp0Var.N) != null) {
                            b30 i3 = b30.i(viewGroup, dp0Var.p());
                            if (dp0Var.H) {
                                if (up0.L(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + dp0Var);
                                }
                                i3.d(3, 1, this);
                            } else {
                                if (up0.L(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + dp0Var);
                                }
                                i3.d(2, 1, this);
                            }
                        }
                        up0 up0Var = dp0Var.A;
                        if (up0Var != null && dp0Var.r && up0.M(dp0Var)) {
                            up0Var.G = true;
                        }
                        dp0Var.S = false;
                        dp0Var.C.o();
                    }
                    this.d = false;
                    return;
                }
                if (d <= i) {
                    switch (i - 1) {
                        case -1:
                            i();
                            break;
                        case 0:
                            g();
                            break;
                        case 1:
                            h();
                            dp0Var.h = 1;
                            break;
                        case 2:
                            dp0Var.v = false;
                            dp0Var.h = 2;
                            break;
                        case 3:
                            if (up0.L(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + dp0Var);
                            }
                            if (dp0Var.O != null && dp0Var.j == null) {
                                o();
                            }
                            if (dp0Var.O != null && (viewGroup2 = dp0Var.N) != null) {
                                b30 i4 = b30.i(viewGroup2, dp0Var.p());
                                if (up0.L(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + dp0Var);
                                }
                                i4.d(1, 3, this);
                            }
                            dp0Var.h = 3;
                            break;
                        case 4:
                            q();
                            break;
                        case BinaryTag.DOUBLE /* 5 */:
                            dp0Var.h = 5;
                            break;
                        case BinaryTag.LIST /* 6 */:
                            l();
                            break;
                    }
                } else {
                    switch (i + 1) {
                        case 0:
                            c();
                            break;
                        case 1:
                            e();
                            break;
                        case 2:
                            j();
                            f();
                            break;
                        case 3:
                            a();
                            break;
                        case 4:
                            if (dp0Var.O != null && (viewGroup3 = dp0Var.N) != null) {
                                b30 i5 = b30.i(viewGroup3, dp0Var.p());
                                int visibility = dp0Var.O.getVisibility();
                                if (visibility == 0) {
                                    i2 = 2;
                                } else if (visibility == 4) {
                                    i2 = 4;
                                } else if (visibility != 8) {
                                    throw new IllegalArgumentException("Unknown visibility " + visibility);
                                }
                                if (up0.L(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + dp0Var);
                                }
                                i5.d(i2, 2, this);
                            }
                            dp0Var.h = 4;
                            break;
                        case BinaryTag.DOUBLE /* 5 */:
                            p();
                            break;
                        case BinaryTag.LIST /* 6 */:
                            dp0Var.h = 6;
                            break;
                        case BinaryTag.MAP /* 7 */:
                            n();
                            break;
                    }
                }
                z2 = true;
            }
        } catch (Throwable th) {
            this.d = false;
            throw th;
        }
    }

    public final void l() {
        boolean L = up0.L(3);
        dp0 dp0Var = this.c;
        if (L) {
            Log.d("FragmentManager", "movefrom RESUMED: " + dp0Var);
        }
        dp0Var.C.u(5);
        if (dp0Var.O != null) {
            dp0Var.X.c(hf1.ON_PAUSE);
        }
        dp0Var.W.d(hf1.ON_PAUSE);
        dp0Var.h = 6;
        dp0Var.M = false;
        dp0Var.H();
        if (dp0Var.M) {
            this.a.D0(dp0Var, false);
        } else {
            ya.g(dp0Var, " did not call through to super.onPause()");
        }
    }

    public final void m(ClassLoader classLoader) {
        dp0 dp0Var = this.c;
        Bundle bundle = dp0Var.i;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (dp0Var.i.getBundle("savedInstanceState") == null) {
            dp0Var.i.putBundle("savedInstanceState", new Bundle());
        }
        try {
            dp0Var.j = dp0Var.i.getSparseParcelableArray("viewState");
            dp0Var.k = dp0Var.i.getBundle("viewRegistryState");
            cq0 cq0Var = (cq0) dp0Var.i.getParcelable("state");
            if (cq0Var != null) {
                dp0Var.o = cq0Var.t;
                dp0Var.p = cq0Var.u;
                dp0Var.Q = cq0Var.v;
            }
            if (dp0Var.Q) {
                return;
            }
            dp0Var.P = true;
        } catch (BadParcelableException e) {
            throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + dp0Var, e);
        }
    }

    public final void n() {
        boolean L = up0.L(3);
        dp0 dp0Var = this.c;
        if (L) {
            Log.d("FragmentManager", "moveto RESUMED: " + dp0Var);
        }
        cp0 cp0Var = dp0Var.R;
        View view = cp0Var == null ? null : cp0Var.o;
        if (view != null) {
            if (view != dp0Var.O) {
                for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                    if (parent != dp0Var.O) {
                    }
                }
            }
            boolean requestFocus = view.requestFocus();
            if (up0.L(2)) {
                StringBuilder sb = new StringBuilder("requestFocus: Restoring focused view ");
                sb.append(view);
                sb.append(" ");
                sb.append(requestFocus ? "succeeded" : "failed");
                sb.append(" on Fragment ");
                sb.append(dp0Var);
                sb.append(" resulting in focused view ");
                sb.append(dp0Var.O.findFocus());
                Log.v("FragmentManager", sb.toString());
            }
        }
        dp0Var.k().o = null;
        dp0Var.C.S();
        dp0Var.C.z(true);
        dp0Var.h = 7;
        dp0Var.M = false;
        dp0Var.J();
        if (!dp0Var.M) {
            ya.g(dp0Var, " did not call through to super.onResume()");
            return;
        }
        androidx.lifecycle.a aVar = dp0Var.W;
        hf1 hf1Var = hf1.ON_RESUME;
        aVar.d(hf1Var);
        if (dp0Var.O != null) {
            dp0Var.X.l.d(hf1Var);
        }
        vp0 vp0Var = dp0Var.C;
        vp0Var.H = false;
        vp0Var.I = false;
        vp0Var.O.i = false;
        vp0Var.u(7);
        this.a.G0(dp0Var, false);
        this.b.G(dp0Var.l, null);
        dp0Var.i = null;
        dp0Var.j = null;
        dp0Var.k = null;
    }

    public final void o() {
        dp0 dp0Var = this.c;
        if (dp0Var.O == null) {
            return;
        }
        if (up0.L(2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + dp0Var + " with view " + dp0Var.O);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        dp0Var.O.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            dp0Var.j = sparseArray;
        }
        Bundle bundle = new Bundle();
        dp0Var.X.m.h(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        dp0Var.k = bundle;
    }

    public final void p() {
        boolean L = up0.L(3);
        dp0 dp0Var = this.c;
        if (L) {
            Log.d("FragmentManager", "moveto STARTED: " + dp0Var);
        }
        dp0Var.C.S();
        dp0Var.C.z(true);
        dp0Var.h = 5;
        dp0Var.M = false;
        dp0Var.L();
        if (!dp0Var.M) {
            ya.g(dp0Var, " did not call through to super.onStart()");
            return;
        }
        androidx.lifecycle.a aVar = dp0Var.W;
        hf1 hf1Var = hf1.ON_START;
        aVar.d(hf1Var);
        if (dp0Var.O != null) {
            dp0Var.X.l.d(hf1Var);
        }
        vp0 vp0Var = dp0Var.C;
        vp0Var.H = false;
        vp0Var.I = false;
        vp0Var.O.i = false;
        vp0Var.u(5);
        this.a.I0(dp0Var, false);
    }

    public final void q() {
        boolean L = up0.L(3);
        dp0 dp0Var = this.c;
        if (L) {
            Log.d("FragmentManager", "movefrom STARTED: " + dp0Var);
        }
        vp0 vp0Var = dp0Var.C;
        vp0Var.I = true;
        vp0Var.O.i = true;
        vp0Var.u(4);
        if (dp0Var.O != null) {
            dp0Var.X.c(hf1.ON_STOP);
        }
        dp0Var.W.d(hf1.ON_STOP);
        dp0Var.h = 4;
        dp0Var.M = false;
        dp0Var.M();
        if (dp0Var.M) {
            this.a.J0(dp0Var, false);
        } else {
            ya.g(dp0Var, " did not call through to super.onStop()");
        }
    }
}
