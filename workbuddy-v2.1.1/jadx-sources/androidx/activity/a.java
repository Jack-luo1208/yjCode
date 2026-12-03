package androidx.activity;

import ai.workbuddy.mobile.R;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import defpackage.a5;
import defpackage.am2;
import defpackage.ap1;
import defpackage.au;
import defpackage.bm2;
import defpackage.bq1;
import defpackage.bu;
import defpackage.c7;
import defpackage.ce3;
import defpackage.cu;
import defpackage.de3;
import defpackage.ee3;
import defpackage.f00;
import defpackage.g8;
import defpackage.hf1;
import defpackage.ie;
import defpackage.if1;
import defpackage.iw;
import defpackage.ix1;
import defpackage.jr0;
import defpackage.ju1;
import defpackage.lf1;
import defpackage.lu1;
import defpackage.nb0;
import defpackage.nf1;
import defpackage.np0;
import defpackage.rz;
import defpackage.su0;
import defpackage.th2;
import defpackage.to1;
import defpackage.vh2;
import defpackage.w82;
import defpackage.wt;
import defpackage.x4;
import defpackage.x7;
import defpackage.xt;
import defpackage.xv;
import defpackage.yt;
import defpackage.zt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class a extends cu implements ee3, su0, am2, ju1 {
    public final iw i = new iw();
    public final rz j;
    public final androidx.lifecycle.a k;
    public final ie l;
    public de3 m;
    public bm2 n;
    public b o;
    public final bu p;
    public final ie q;
    public final yt r;
    public final CopyOnWriteArrayList s;
    public final CopyOnWriteArrayList t;
    public final CopyOnWriteArrayList u;
    public final CopyOnWriteArrayList v;
    public final CopyOnWriteArrayList w;
    public boolean x;
    public boolean y;

    public a() {
        final x7 x7Var = (x7) this;
        this.j = new rz(new x4(6, x7Var));
        androidx.lifecycle.a aVar = new androidx.lifecycle.a(this);
        this.k = aVar;
        ie ieVar = new ie(this);
        this.l = ieVar;
        this.o = null;
        bu buVar = new bu(x7Var);
        this.p = buVar;
        this.q = new ie(buVar, new c7(7, x7Var));
        new AtomicInteger();
        this.r = new yt(x7Var);
        this.s = new CopyOnWriteArrayList();
        this.t = new CopyOnWriteArrayList();
        this.u = new CopyOnWriteArrayList();
        this.v = new CopyOnWriteArrayList();
        this.w = new CopyOnWriteArrayList();
        this.x = false;
        this.y = false;
        aVar.a(new lf1() { // from class: androidx.activity.ComponentActivity$2
            @Override // defpackage.lf1
            public final void d(nf1 nf1Var, hf1 hf1Var) {
                if (hf1Var == hf1.ON_STOP) {
                    Window window = x7.this.getWindow();
                    View peekDecorView = window != null ? window.peekDecorView() : null;
                    if (peekDecorView != null) {
                        peekDecorView.cancelPendingInputEvents();
                    }
                }
            }
        });
        aVar.a(new lf1() { // from class: androidx.activity.ComponentActivity$3
            @Override // defpackage.lf1
            public final void d(nf1 nf1Var, hf1 hf1Var) {
                if (hf1Var == hf1.ON_DESTROY) {
                    x7.this.i.b = null;
                    if (!x7.this.isChangingConfigurations()) {
                        x7.this.g().a();
                    }
                    bu buVar2 = x7.this.p;
                    x7 x7Var2 = buVar2.k;
                    x7Var2.getWindow().getDecorView().removeCallbacks(buVar2);
                    x7Var2.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(buVar2);
                }
            }
        });
        aVar.a(new lf1() { // from class: androidx.activity.ComponentActivity$4
            @Override // defpackage.lf1
            public final void d(nf1 nf1Var, hf1 hf1Var) {
                x7 x7Var2 = x7.this;
                if (x7Var2.m == null) {
                    au auVar = (au) x7Var2.getLastNonConfigurationInstance();
                    if (auVar != null) {
                        x7Var2.m = auVar.a;
                    }
                    if (x7Var2.m == null) {
                        x7Var2.m = new de3();
                    }
                }
                x7Var2.k.f(this);
            }
        });
        ieVar.f();
        bq1.p(this);
        ((g8) ieVar.k).k("android:support:activity-result", new wt(x7Var, 0));
        k(new xt(x7Var, 0));
    }

    @Override // defpackage.ju1
    public final b a() {
        if (this.o == null) {
            this.o = new b(new a5(5, this));
            this.k.a(new lf1() { // from class: androidx.activity.ComponentActivity$6
                @Override // defpackage.lf1
                public final void d(nf1 nf1Var, hf1 hf1Var) {
                    if (hf1Var != hf1.ON_CREATE || Build.VERSION.SDK_INT < 33) {
                        return;
                    }
                    b bVar = a.this.o;
                    OnBackInvokedDispatcher a = zt.a((a) nf1Var);
                    bVar.getClass();
                    a.getClass();
                    bVar.e = a;
                    bVar.d(bVar.g);
                }
            });
        }
        return this.o;
    }

    @Override // defpackage.am2
    public final g8 b() {
        return (g8) this.l.k;
    }

    @Override // defpackage.su0
    public final ce3 e() {
        if (this.n == null) {
            this.n = new bm2(getApplication(), this, getIntent() != null ? getIntent().getExtras() : null);
        }
        return this.n;
    }

    @Override // defpackage.su0
    public final ap1 f() {
        ap1 ap1Var = new ap1();
        LinkedHashMap linkedHashMap = (LinkedHashMap) ap1Var.h;
        if (getApplication() != null) {
            linkedHashMap.put(nb0.t, getApplication());
        }
        linkedHashMap.put(bq1.m, this);
        linkedHashMap.put(bq1.n, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(bq1.o, getIntent().getExtras());
        }
        return ap1Var;
    }

    @Override // defpackage.ee3
    public final de3 g() {
        if (getApplication() == null) {
            w82.r("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
            return null;
        }
        if (this.m == null) {
            au auVar = (au) getLastNonConfigurationInstance();
            if (auVar != null) {
                this.m = auVar.a;
            }
            if (this.m == null) {
                this.m = new de3();
            }
        }
        return this.m;
    }

    @Override // defpackage.nf1
    public final androidx.lifecycle.a h() {
        return this.k;
    }

    public final void j(xv xvVar) {
        this.s.add(xvVar);
    }

    public final void k(lu1 lu1Var) {
        iw iwVar = this.i;
        iwVar.getClass();
        if (iwVar.b != null) {
            lu1Var.a();
        }
        iwVar.a.add(lu1Var);
    }

    public final void l() {
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        View decorView2 = getWindow().getDecorView();
        decorView2.getClass();
        decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        decorView3.getClass();
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        decorView4.getClass();
        decorView4.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        View decorView5 = getWindow().getDecorView();
        decorView5.getClass();
        decorView5.setTag(R.id.report_drawn, this);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (this.r.a(i, i2, intent)) {
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        a().c();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Iterator it = this.s.iterator();
        while (it.hasNext()) {
            ((xv) it.next()).accept(configuration);
        }
    }

    @Override // defpackage.cu, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.l.g(bundle);
        iw iwVar = this.i;
        iwVar.getClass();
        iwVar.b = this;
        Iterator it = iwVar.a.iterator();
        while (it.hasNext()) {
            ((lu1) it.next()).a();
        }
        super.onCreate(bundle);
        int i = vh2.i;
        th2.b(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0) {
            return true;
        }
        super.onCreatePanelMenu(i, menu);
        MenuInflater menuInflater = getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.j.j).iterator();
        while (it.hasNext()) {
            ((np0) it.next()).a.k(menu, menuInflater);
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            Iterator it = ((CopyOnWriteArrayList) this.j.j).iterator();
            while (it.hasNext()) {
                if (((np0) it.next()).a.p()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z) {
        if (this.x) {
            return;
        }
        Iterator it = this.v.iterator();
        while (it.hasNext()) {
            ((xv) it.next()).accept(new to1(z));
        }
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        this.x = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.x = false;
            Iterator it = this.v.iterator();
            while (it.hasNext()) {
                xv xvVar = (xv) it.next();
                configuration.getClass();
                xvVar.accept(new to1(z));
            }
        } catch (Throwable th) {
            this.x = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Iterator it = this.u.iterator();
        while (it.hasNext()) {
            ((xv) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        Iterator it = ((CopyOnWriteArrayList) this.j.j).iterator();
        while (it.hasNext()) {
            ((np0) it.next()).a.q();
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.y) {
            return;
        }
        Iterator it = this.w.iterator();
        while (it.hasNext()) {
            ((xv) it.next()).accept(new ix1(z));
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        this.y = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.y = false;
            Iterator it = this.w.iterator();
            while (it.hasNext()) {
                xv xvVar = (xv) it.next();
                configuration.getClass();
                xvVar.accept(new ix1(z));
            }
        } catch (Throwable th) {
            this.y = false;
            throw th;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        if (i != 0) {
            return true;
        }
        super.onPreparePanel(i, view, menu);
        Iterator it = ((CopyOnWriteArrayList) this.j.j).iterator();
        while (it.hasNext()) {
            ((np0) it.next()).a.t(menu);
        }
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (this.r.a(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        au auVar;
        de3 de3Var = this.m;
        if (de3Var == null && (auVar = (au) getLastNonConfigurationInstance()) != null) {
            de3Var = auVar.a;
        }
        if (de3Var == null) {
            return null;
        }
        au auVar2 = new au();
        auVar2.a = de3Var;
        return auVar2;
    }

    @Override // defpackage.cu, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        androidx.lifecycle.a aVar = this.k;
        if (aVar != null) {
            aVar.c("setCurrentState");
            aVar.e(if1.j);
        }
        super.onSaveInstanceState(bundle);
        this.l.h(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.t.iterator();
        while (it.hasNext()) {
            ((xv) it.next()).accept(Integer.valueOf(i));
        }
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (f00.R()) {
                Trace.beginSection(f00.p0("reportFullyDrawn() for ComponentActivity"));
            }
            super.reportFullyDrawn();
            ie ieVar = this.q;
            synchronized (ieVar.j) {
                try {
                    ieVar.i = true;
                    Iterator it = ((ArrayList) ieVar.k).iterator();
                    while (it.hasNext()) {
                        ((jr0) it.next()).invoke();
                    }
                    ((ArrayList) ieVar.k).clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        l();
        View decorView = getWindow().getDecorView();
        bu buVar = this.p;
        if (!buVar.j) {
            buVar.j = true;
            decorView.getViewTreeObserver().addOnDrawListener(buVar);
        }
        super.setContentView(view);
    }
}
