package defpackage;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.CompoundButton;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class g8 {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Object g;

    public g8(int i) {
        this.a = i;
        switch (i) {
            case 3:
                this.g = new pl2();
                this.f = true;
                break;
            default:
                this.d = false;
                this.e = false;
                this.f = true;
                this.b = null;
                this.c = w90.c ? new w90() : w90.b;
                break;
        }
    }

    public /* synthetic */ g8(TextView textView, int i) {
        this.a = i;
        this.b = null;
        this.c = null;
        this.d = false;
        this.e = false;
        this.g = textView;
    }

    public void a() {
        CompoundButton compoundButton = (CompoundButton) this.g;
        Drawable buttonDrawable = compoundButton.getButtonDrawable();
        if (buttonDrawable != null) {
            if (this.d || this.e) {
                Drawable mutate = buttonDrawable.mutate();
                if (this.d) {
                    mutate.setTintList((ColorStateList) this.b);
                }
                if (this.e) {
                    mutate.setTintMode((PorterDuff.Mode) this.c);
                }
                if (mutate.isStateful()) {
                    mutate.setState(compoundButton.getDrawableState());
                }
                compoundButton.setButtonDrawable(mutate);
            }
        }
    }

    public void b() {
        f8 f8Var = (f8) this.g;
        Drawable checkMarkDrawable = f8Var.getCheckMarkDrawable();
        if (checkMarkDrawable != null) {
            if (this.d || this.e) {
                Drawable mutate = checkMarkDrawable.mutate();
                if (this.d) {
                    mutate.setTintList((ColorStateList) this.b);
                }
                if (this.e) {
                    mutate.setTintMode((PorterDuff.Mode) this.c);
                }
                if (mutate.isStateful()) {
                    mutate.setState(f8Var.getDrawableState());
                }
                f8Var.setCheckMarkDrawable(mutate);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void c() {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g8.c():void");
    }

    public void d() {
        if (this.e && this.f) {
            c();
        } else {
            f();
        }
    }

    public Bundle e(String str) {
        if (!this.e) {
            w82.r("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
            return null;
        }
        Bundle bundle = (Bundle) this.b;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle.getBundle(str);
        Bundle bundle3 = (Bundle) this.b;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = (Bundle) this.b;
        if (bundle4 != null && !bundle4.isEmpty()) {
            return bundle2;
        }
        this.b = null;
        return bundle2;
    }

    public void f() {
        u90 u90Var;
        if (this.d) {
            w90 w90Var = (w90) this.c;
            v90 v90Var = v90.o;
            w90Var.a(v90Var);
            this.d = false;
            if (!h() || (u90Var = (u90) this.b) == null) {
                return;
            }
            y yVar = (y) u90Var;
            ir0.d0();
            wg0.a.getClass();
            if (js1.k(2)) {
                wg0.l(y.s, "controller %x %s: onDetach", Integer.valueOf(System.identityHashCode(yVar)), yVar.h);
            }
            yVar.a.a(v90Var);
            yVar.j = false;
            i30 i30Var = yVar.b;
            i30Var.getClass();
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                synchronized (i30Var.d) {
                    try {
                        if (!((ArrayList) i30Var.b).contains(yVar)) {
                            ((ArrayList) i30Var.b).add(yVar);
                            boolean z = ((ArrayList) i30Var.b).size() == 1;
                            if (z) {
                                ((Handler) i30Var.e).post((a5) i30Var.f);
                            }
                        }
                    } finally {
                    }
                }
            } else {
                yVar.m();
            }
            ir0.d0();
        }
    }

    public zl2 g() {
        String str;
        zl2 zl2Var;
        Iterator it = ((pl2) this.g).iterator();
        do {
            ll2 ll2Var = (ll2) it;
            if (!ll2Var.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) ll2Var.next();
            entry.getClass();
            str = (String) entry.getKey();
            zl2Var = (zl2) entry.getValue();
        } while (!a21.h(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return zl2Var;
    }

    public boolean h() {
        u90 u90Var = (u90) this.b;
        return u90Var != null && ((y) u90Var).f == ((x90) this.g);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005e A[Catch: all -> 0x003d, TryCatch #1 {all -> 0x003d, blocks: (B:3:0x0024, B:5:0x002b, B:8:0x0031, B:9:0x0057, B:11:0x005e, B:12:0x0065, B:14:0x006c, B:21:0x0040, B:23:0x0046, B:25:0x004c), top: B:2:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006c A[Catch: all -> 0x003d, TRY_LEAVE, TryCatch #1 {all -> 0x003d, blocks: (B:3:0x0024, B:5:0x002b, B:8:0x0031, B:9:0x0057, B:11:0x005e, B:12:0x0065, B:14:0x006c, B:21:0x0040, B:23:0x0046, B:25:0x004c), top: B:2:0x0024 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void i(android.util.AttributeSet r9, int r10) {
        /*
            r8 = this;
            java.lang.Object r8 = r8.g
            r0 = r8
            android.widget.CompoundButton r0 = (android.widget.CompoundButton) r0
            android.content.Context r8 = r0.getContext()
            int[] r2 = defpackage.b42.m
            rz r8 = defpackage.rz.O(r8, r9, r2, r10)
            java.lang.Object r1 = r8.j
            r7 = r1
            android.content.res.TypedArray r7 = (android.content.res.TypedArray) r7
            android.content.Context r1 = r0.getContext()
            java.lang.Object r3 = r8.j
            r4 = r3
            android.content.res.TypedArray r4 = (android.content.res.TypedArray) r4
            r6 = 0
            r3 = r9
            r5 = r10
            defpackage.tc3.o(r0, r1, r2, r3, r4, r5, r6)
            r9 = 1
            boolean r10 = r7.hasValue(r9)     // Catch: java.lang.Throwable -> L3d
            r1 = 0
            if (r10 == 0) goto L40
            int r9 = r7.getResourceId(r9, r1)     // Catch: java.lang.Throwable -> L3d
            if (r9 == 0) goto L40
            android.content.Context r10 = r0.getContext()     // Catch: java.lang.Throwable -> L3d android.content.res.Resources.NotFoundException -> L40
            android.graphics.drawable.Drawable r9 = defpackage.bq1.v(r10, r9)     // Catch: java.lang.Throwable -> L3d android.content.res.Resources.NotFoundException -> L40
            r0.setButtonDrawable(r9)     // Catch: java.lang.Throwable -> L3d android.content.res.Resources.NotFoundException -> L40
            goto L57
        L3d:
            r0 = move-exception
            r9 = r0
            goto L7d
        L40:
            boolean r9 = r7.hasValue(r1)     // Catch: java.lang.Throwable -> L3d
            if (r9 == 0) goto L57
            int r9 = r7.getResourceId(r1, r1)     // Catch: java.lang.Throwable -> L3d
            if (r9 == 0) goto L57
            android.content.Context r10 = r0.getContext()     // Catch: java.lang.Throwable -> L3d
            android.graphics.drawable.Drawable r9 = defpackage.bq1.v(r10, r9)     // Catch: java.lang.Throwable -> L3d
            r0.setButtonDrawable(r9)     // Catch: java.lang.Throwable -> L3d
        L57:
            r9 = 2
            boolean r10 = r7.hasValue(r9)     // Catch: java.lang.Throwable -> L3d
            if (r10 == 0) goto L65
            android.content.res.ColorStateList r9 = r8.C(r9)     // Catch: java.lang.Throwable -> L3d
            r0.setButtonTintList(r9)     // Catch: java.lang.Throwable -> L3d
        L65:
            r9 = 3
            boolean r10 = r7.hasValue(r9)     // Catch: java.lang.Throwable -> L3d
            if (r10 == 0) goto L79
            r10 = -1
            int r9 = r7.getInt(r9, r10)     // Catch: java.lang.Throwable -> L3d
            r10 = 0
            android.graphics.PorterDuff$Mode r9 = defpackage.s90.c(r9, r10)     // Catch: java.lang.Throwable -> L3d
            r0.setButtonTintMode(r9)     // Catch: java.lang.Throwable -> L3d
        L79:
            r8.R()
            return
        L7d:
            r8.R()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g8.i(android.util.AttributeSet, int):void");
    }

    public void j(boolean z) {
        if (this.f == z) {
            return;
        }
        ((w90) this.c).a(z ? v90.x : v90.y);
        this.f = z;
        d();
    }

    public void k(String str, zl2 zl2Var) {
        Object obj;
        zl2Var.getClass();
        pl2 pl2Var = (pl2) this.g;
        ml2 c = pl2Var.c(str);
        if (c != null) {
            obj = c.i;
        } else {
            ml2 ml2Var = new ml2(str, zl2Var);
            pl2Var.k++;
            ml2 ml2Var2 = pl2Var.i;
            if (ml2Var2 == null) {
                pl2Var.h = ml2Var;
                pl2Var.i = ml2Var;
            } else {
                ml2Var2.j = ml2Var;
                ml2Var.k = ml2Var2;
                pl2Var.i = ml2Var;
            }
            obj = null;
        }
        if (((zl2) obj) == null) {
            return;
        }
        ya.i("SavedStateProvider with the given key is already registered");
    }

    public void l() {
        if (!this.f) {
            w82.r("Can not perform this action after onSaveInstanceState");
            return;
        }
        v7 v7Var = (v7) this.c;
        if (v7Var == null) {
            v7Var = new v7(this);
        }
        this.c = v7Var;
        try {
            bf1.class.getDeclaredConstructor(null);
            v7 v7Var2 = (v7) this.c;
            if (v7Var2 != null) {
                ((LinkedHashSet) v7Var2.b).add(bf1.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + bf1.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    public void m(u90 u90Var) {
        w90 w90Var = (w90) this.c;
        boolean z = this.d;
        if (z) {
            f();
        }
        if (h()) {
            w90Var.a(v90.k);
            u90 u90Var2 = (u90) this.b;
            if (u90Var2 != null) {
                ((lx1) u90Var2).r(null);
            }
        }
        this.b = u90Var;
        if (u90Var != null) {
            w90Var.a(v90.j);
            ((lx1) ((u90) this.b)).r((x90) this.g);
        } else {
            w90Var.a(v90.l);
        }
        if (z) {
            c();
        }
    }

    public String toString() {
        switch (this.a) {
            case 2:
                rz Q = wu1.Q(this);
                Q.n("controllerAttached", this.d);
                Q.n("holderAttached", this.e);
                Q.n("drawableVisible", this.f);
                Q.o("events", ((w90) this.c).a.toString());
                return Q.toString();
            default:
                return super.toString();
        }
    }
}
