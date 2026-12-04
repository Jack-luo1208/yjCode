package defpackage;

import ai.workbuddy.mobile.R;
import android.animation.Animator;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.a;
import androidx.lifecycle.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class dp0 implements ComponentCallbacks, View.OnCreateContextMenuListener, nf1, ee3, su0, am2 {
    public static final Object d0 = new Object();
    public up0 A;
    public fp0 B;
    public dp0 D;
    public int E;
    public int F;
    public String G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean M;
    public ViewGroup N;
    public View O;
    public boolean P;
    public cp0 R;
    public boolean S;
    public boolean T;
    public String U;
    public if1 V;
    public a W;
    public sq0 X;
    public final b Y;
    public bm2 Z;
    public ie a0;
    public final ArrayList b0;
    public final ap0 c0;
    public Bundle i;
    public SparseArray j;
    public Bundle k;
    public Bundle m;
    public dp0 n;
    public int p;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public int z;
    public int h = -1;
    public String l = UUID.randomUUID().toString();
    public String o = null;
    public Boolean q = null;
    public vp0 C = new vp0();
    public final boolean L = true;
    public boolean Q = true;

    public dp0() {
        new zo0(0, this);
        this.V = if1.l;
        this.Y = new b();
        new AtomicInteger();
        this.b0 = new ArrayList();
        this.c0 = new ap0(this);
        r();
    }

    public Animator A(boolean z) {
        return null;
    }

    public void B(Menu menu, MenuInflater menuInflater) {
    }

    public View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return null;
    }

    public void D() {
        this.M = true;
    }

    public void E() {
        this.M = true;
    }

    public void F() {
        this.M = true;
    }

    public LayoutInflater G(Bundle bundle) {
        fp0 fp0Var = this.B;
        if (fp0Var == null) {
            w82.r("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
            return null;
        }
        x7 x7Var = fp0Var.y;
        LayoutInflater cloneInContext = x7Var.getLayoutInflater().cloneInContext(x7Var);
        cloneInContext.setFactory2(this.C.f);
        return cloneInContext;
    }

    public void H() {
        this.M = true;
    }

    public void I(Menu menu) {
    }

    public void J() {
        this.M = true;
    }

    public void K(Bundle bundle) {
    }

    public void L() {
        this.M = true;
    }

    public void M() {
        this.M = true;
    }

    public void N(View view) {
    }

    public void O(Bundle bundle) {
        this.M = true;
    }

    public void P(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.C.S();
        this.y = true;
        this.X = new sq0(this, g(), new x4(23, this));
        View C = C(layoutInflater, viewGroup);
        this.O = C;
        sq0 sq0Var = this.X;
        if (C == null) {
            if (sq0Var.l == null) {
                this.X = null;
                return;
            } else {
                w82.r("Called getViewLifecycleOwner() but onCreateView() returned null");
                return;
            }
        }
        sq0Var.d();
        if (up0.L(3)) {
            Log.d("FragmentManager", "Setting ViewLifecycleOwner on View " + this.O + " for Fragment " + this);
        }
        View view = this.O;
        sq0 sq0Var2 = this.X;
        view.getClass();
        view.setTag(R.id.view_tree_lifecycle_owner, sq0Var2);
        View view2 = this.O;
        sq0 sq0Var3 = this.X;
        view2.getClass();
        view2.setTag(R.id.view_tree_view_model_store_owner, sq0Var3);
        View view3 = this.O;
        sq0 sq0Var4 = this.X;
        view3.getClass();
        view3.setTag(R.id.view_tree_saved_state_registry_owner, sq0Var4);
        this.Y.f(this.X);
    }

    public final x7 Q() {
        x7 l = l();
        if (l != null) {
            return l;
        }
        ya.p(this, " not attached to an activity.", "Fragment ");
        return null;
    }

    public final Context R() {
        Context n = n();
        if (n != null) {
            return n;
        }
        ya.p(this, " not attached to a context.", "Fragment ");
        return null;
    }

    public final View S() {
        View view = this.O;
        if (view != null) {
            return view;
        }
        ya.p(this, " did not return a View from onCreateView() or this was called before onCreateView().", "Fragment ");
        return null;
    }

    public final void T(int i, int i2, int i3, int i4) {
        if (this.R == null && i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return;
        }
        k().b = i;
        k().c = i2;
        k().d = i3;
        k().e = i4;
    }

    public final void U(Bundle bundle) {
        up0 up0Var = this.A;
        if (up0Var != null) {
            if (up0Var == null ? false : up0Var.Q()) {
                w82.r("Fragment already added and state has been saved");
                return;
            }
        }
        this.m = bundle;
    }

    public final void V() {
        if (this.R == null || !k().p) {
            return;
        }
        if (this.B == null) {
            k().p = false;
        } else if (Looper.myLooper() != this.B.w.getLooper()) {
            this.B.w.postAtFrontOfQueue(new zo0(1, this));
        } else {
            i(true);
        }
    }

    @Override // defpackage.am2
    public final g8 b() {
        return (g8) this.a0.k;
    }

    @Override // defpackage.su0
    public final ce3 e() {
        Application application = null;
        if (this.A == null) {
            w82.r("Can't access ViewModels from detached fragment");
            return null;
        }
        if (this.Z == null) {
            Context applicationContext = R().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            if (application == null && up0.L(3)) {
                Log.d("FragmentManager", "Could not find Application instance from Context " + R().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
            }
            this.Z = new bm2(application, this, this.m);
        }
        return this.Z;
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    @Override // defpackage.su0
    public final ap1 f() {
        Application application;
        Context applicationContext = R().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && up0.L(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + R().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        ap1 ap1Var = new ap1();
        LinkedHashMap linkedHashMap = (LinkedHashMap) ap1Var.h;
        if (application != null) {
            linkedHashMap.put(nb0.t, application);
        }
        linkedHashMap.put(bq1.m, this);
        linkedHashMap.put(bq1.n, this);
        Bundle bundle = this.m;
        if (bundle != null) {
            linkedHashMap.put(bq1.o, bundle);
        }
        return ap1Var;
    }

    @Override // defpackage.ee3
    public final de3 g() {
        if (this.A == null) {
            w82.r("Can't access ViewModels from detached fragment");
            return null;
        }
        if (o() == 1) {
            w82.r("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        HashMap hashMap = this.A.O.f;
        de3 de3Var = (de3) hashMap.get(this.l);
        if (de3Var != null) {
            return de3Var;
        }
        de3 de3Var2 = new de3();
        hashMap.put(this.l, de3Var2);
        return de3Var2;
    }

    @Override // defpackage.nf1
    public final a h() {
        return this.W;
    }

    public final void i(boolean z) {
        ViewGroup viewGroup;
        up0 up0Var;
        cp0 cp0Var = this.R;
        if (cp0Var != null) {
            cp0Var.p = false;
        }
        if (this.O == null || (viewGroup = this.N) == null || (up0Var = this.A) == null) {
            return;
        }
        b30 i = b30.i(viewGroup, up0Var);
        i.k();
        if (z) {
            this.B.w.post(new a5(14, i));
        } else {
            i.e();
        }
    }

    public aq1 j() {
        return new bp0(this);
    }

    public final cp0 k() {
        if (this.R == null) {
            cp0 cp0Var = new cp0();
            cp0Var.g = null;
            Object obj = d0;
            cp0Var.h = obj;
            cp0Var.i = null;
            cp0Var.j = obj;
            cp0Var.k = obj;
            cp0Var.n = 1.0f;
            cp0Var.o = null;
            this.R = cp0Var;
        }
        return this.R;
    }

    public final x7 l() {
        fp0 fp0Var = this.B;
        if (fp0Var == null) {
            return null;
        }
        return fp0Var.u;
    }

    public final up0 m() {
        if (this.B != null) {
            return this.C;
        }
        ya.p(this, " has not been attached yet.", "Fragment ");
        return null;
    }

    public final Context n() {
        fp0 fp0Var = this.B;
        if (fp0Var == null) {
            return null;
        }
        return fp0Var.v;
    }

    public final int o() {
        if1 if1Var = this.V;
        return (if1Var == if1.i || this.D == null) ? if1Var.ordinal() : Math.min(if1Var.ordinal(), this.D.o());
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.M = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        Q().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.M = true;
    }

    public final up0 p() {
        up0 up0Var = this.A;
        if (up0Var != null) {
            return up0Var;
        }
        ya.p(this, " not associated with a fragment manager.", "Fragment ");
        return null;
    }

    public final String q(int i) {
        return R().getResources().getString(i);
    }

    public final void r() {
        this.W = new a(this);
        this.a0 = new ie(this);
        this.Z = null;
        ArrayList arrayList = this.b0;
        ap0 ap0Var = this.c0;
        if (arrayList.contains(ap0Var)) {
            return;
        }
        if (this.h < 0) {
            arrayList.add(ap0Var);
            return;
        }
        dp0 dp0Var = ap0Var.a;
        dp0Var.a0.f();
        bq1.p(dp0Var);
        Bundle bundle = dp0Var.i;
        dp0Var.a0.g(bundle != null ? bundle.getBundle("registryState") : null);
    }

    public final void s() {
        r();
        this.U = this.l;
        this.l = UUID.randomUUID().toString();
        this.r = false;
        this.s = false;
        this.u = false;
        this.v = false;
        this.x = false;
        this.z = 0;
        this.A = null;
        this.C = new vp0();
        this.B = null;
        this.E = 0;
        this.F = 0;
        this.G = null;
        this.H = false;
        this.I = false;
    }

    public final boolean t() {
        return this.B != null && this.r;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.l);
        if (this.E != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.E));
        }
        if (this.G != null) {
            sb.append(" tag=");
            sb.append(this.G);
        }
        sb.append(")");
        return sb.toString();
    }

    public final boolean u() {
        if (this.H) {
            return true;
        }
        up0 up0Var = this.A;
        if (up0Var != null) {
            dp0 dp0Var = this.D;
            up0Var.getClass();
            if (dp0Var == null ? false : dp0Var.u()) {
                return true;
            }
        }
        return false;
    }

    public final boolean v() {
        return this.z > 0;
    }

    public void w() {
        this.M = true;
    }

    public void x(int i, int i2, Intent intent) {
        if (up0.L(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void y(Context context) {
        this.M = true;
        fp0 fp0Var = this.B;
        if ((fp0Var == null ? null : fp0Var.u) != null) {
            this.M = true;
        }
    }

    public void z(Bundle bundle) {
        Bundle bundle2;
        this.M = true;
        Bundle bundle3 = this.i;
        if (bundle3 != null && (bundle2 = bundle3.getBundle("childFragmentManager")) != null) {
            this.C.Y(bundle2);
            vp0 vp0Var = this.C;
            vp0Var.H = false;
            vp0Var.I = false;
            vp0Var.O.i = false;
            vp0Var.u(1);
        }
        vp0 vp0Var2 = this.C;
        if (vp0Var2.v >= 1) {
            return;
        }
        vp0Var2.H = false;
        vp0Var2.I = false;
        vp0Var2.O.i = false;
        vp0Var2.u(1);
    }
}
