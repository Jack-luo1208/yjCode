package com.facebook.react.modules.core;

import android.util.SparseArray;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UiThreadUtil;
import defpackage.a41;
import defpackage.av0;
import defpackage.b41;
import defpackage.c41;
import defpackage.d41;
import defpackage.e41;
import defpackage.hz;
import defpackage.k60;
import defpackage.n20;
import defpackage.pt;
import defpackage.u62;
import defpackage.v62;
import defpackage.y31;
import defpackage.zu0;
import java.util.PriorityQueue;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class JavaTimerManager implements LifecycleEventListener, av0 {
    public final ReactApplicationContext h;
    public final y31 i;
    public final v62 j;
    public final k60 k;
    public final Object l;
    public final Object m;
    public final SparseArray n;
    public final AtomicBoolean o;
    public final AtomicBoolean p;
    public final e41 q;
    public final hz r;
    public c41 s;
    public boolean t;
    public boolean u;
    public boolean v;
    public final PriorityQueue w;

    public JavaTimerManager(ReactApplicationContext reactApplicationContext, y31 y31Var, v62 v62Var, k60 k60Var) {
        v62Var.getClass();
        k60Var.getClass();
        this.h = reactApplicationContext;
        this.i = y31Var;
        this.j = v62Var;
        this.k = k60Var;
        this.l = new Object();
        this.m = new Object();
        this.n = new SparseArray();
        this.o = new AtomicBoolean(true);
        this.p = new AtomicBoolean(false);
        this.q = new e41(this);
        this.r = new hz(1, this);
        this.w = new PriorityQueue(11, new a41(0, new pt(14)));
        reactApplicationContext.addLifecycleEventListener(this);
        WeakHashMap weakHashMap = zu0.e;
        n20.G(reactApplicationContext).a(this);
    }

    public final void a() {
        WeakHashMap weakHashMap = zu0.e;
        zu0 G = n20.G(this.h);
        if (this.t && this.o.get() && G.b.isEmpty()) {
            this.j.d(u62.k, this.q);
            this.t = false;
        }
    }

    public final void b() {
        if (!this.o.get() || this.p.get()) {
            return;
        }
        a();
    }

    public void createTimer(int i, long j, boolean z) {
        d41 d41Var = new d41((System.nanoTime() / 1000000) + j, i, (int) j, z);
        synchronized (this.l) {
            this.w.add(d41Var);
            this.n.put(i, d41Var);
        }
    }

    public void deleteTimer(int i) {
        synchronized (this.l) {
            d41 d41Var = (d41) this.n.get(i);
            if (d41Var == null) {
                return;
            }
            this.n.remove(i);
            this.w.remove(d41Var);
        }
    }

    @Override // defpackage.av0
    public final void onHeadlessJsTaskFinish(int i) {
        WeakHashMap weakHashMap = zu0.e;
        if (n20.G(this.h).b.isEmpty()) {
            this.p.set(false);
            a();
            b();
        }
    }

    @Override // defpackage.av0
    public final void onHeadlessJsTaskStart(int i) {
        if (this.p.getAndSet(true)) {
            return;
        }
        if (!this.t) {
            this.j.b(u62.k, this.q);
            this.t = true;
        }
        synchronized (this.m) {
            if (this.v && !this.u) {
                this.j.b(u62.l, this.r);
                this.u = true;
            }
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostDestroy() {
        a();
        b();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostPause() {
        this.o.set(true);
        a();
        b();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostResume() {
        this.o.set(false);
        if (!this.t) {
            this.j.b(u62.k, this.q);
            this.t = true;
        }
        synchronized (this.m) {
            if (this.v && !this.u) {
                this.j.b(u62.l, this.r);
                this.u = true;
            }
        }
    }

    public void setSendIdleEvents(boolean z) {
        synchronized (this.m) {
            this.v = z;
        }
        UiThreadUtil.runOnUiThread(new b41(this, z, 0));
    }
}
