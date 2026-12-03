package defpackage;

import ai.workbuddy.mobile.MainActivity;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.lifecycle.LifecycleCoroutineScopeImpl;
import androidx.lifecycle.a;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class o62 extends f62 {
    public final MainActivity f;
    public f62 g;
    public final ArrayList h;
    public final ArrayList i;
    public final fc j;
    public final qz2 k;
    public final qz2 l;
    public final st m;
    public final fp1 n;
    public final qz2 o;

    public o62(MainActivity mainActivity, yi1 yi1Var) {
        super((c62) mainActivity, (String) null);
        this.f = mainActivity;
        this.g = yi1Var;
        qz2 qz2Var = dg0.b;
        List u = ij.u();
        ArrayList arrayList = new ArrayList();
        Iterator it = u.iterator();
        while (it.hasNext()) {
            List f = ((yv1) it.next()).f(this.f);
            f.getClass();
            at.W(arrayList, f);
        }
        this.h = arrayList;
        qz2 qz2Var2 = dg0.b;
        List u2 = ij.u();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = u2.iterator();
        while (it2.hasNext()) {
            ((yv1) it2.next()).e();
            List list = Collections.EMPTY_LIST;
            list.getClass();
            at.W(arrayList2, list);
        }
        this.i = arrayList2;
        final int i = 0;
        this.j = new fc(0);
        this.k = new qz2(new jr0(this) { // from class: g62
            public final /* synthetic */ o62 i;

            {
                this.i = this;
            }

            @Override // defpackage.jr0
            public final Object invoke() {
                int i2 = i;
                o62 o62Var = this.i;
                switch (i2) {
                    case 0:
                        return o62Var.g.getReactHost();
                    default:
                        if (bq2.Q(bq2.T(us.b0(o62Var.i), new q(11, o62Var))) == null) {
                            return null;
                        }
                        ya.a();
                        return null;
                }
            }
        });
        final int i2 = 1;
        this.l = new qz2(new jr0(this) { // from class: g62
            public final /* synthetic */ o62 i;

            {
                this.i = this;
            }

            @Override // defpackage.jr0
            public final Object invoke() {
                int i22 = i2;
                o62 o62Var = this.i;
                switch (i22) {
                    case 0:
                        return o62Var.g.getReactHost();
                    default:
                        if (bq2.Q(bq2.T(us.b0(o62Var.i), new q(11, o62Var))) == null) {
                            return null;
                        }
                        ya.a();
                        return null;
                }
            }
        });
        st stVar = new st(true);
        stVar.A(null);
        this.m = stVar;
        this.n = new fp1();
        this.o = new qz2(new s5(16));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit a(defpackage.o62 r4, defpackage.rw r5) {
        /*
            boolean r0 = r5 instanceof defpackage.h62
            if (r0 == 0) goto L13
            r0 = r5
            h62 r0 = (defpackage.h62) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            h62 r0 = new h62
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.h
            int r0 = r0.j
            if (r0 == 0) goto L2e
            r4 = 1
            if (r0 != r4) goto L27
            defpackage.f73.f0(r5)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L27:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.w82.r(r4)
            r4 = 0
            return r4
        L2e:
            defpackage.f73.f0(r5)
            ai.workbuddy.mobile.MainActivity r4 = r4.f
            r4.getClass()
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o62.a(o62, rw):kotlin.Unit");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00e4 A[LOOP:0: B:11:0x00de->B:13:0x00e4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(defpackage.o62 r7, java.lang.String r8, boolean r9, defpackage.rw r10) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o62.b(o62, java.lang.String, boolean, rw):java.lang.Object");
    }

    public static /* synthetic */ void g(o62 o62Var, Function2 function2) {
        o62Var.f(hy.h, function2);
    }

    public final void c() {
        if (this.l.getValue() == null) {
            return;
        }
        ya.a();
    }

    @Override // defpackage.f62
    public final Bundle composeLaunchOptions() {
        return (Bundle) d("composeLaunchOptions");
    }

    @Override // defpackage.f62
    public final va2 createRootView() {
        return (va2) d("createRootView");
    }

    public final Object d(String str) {
        fc fcVar = this.j;
        Method method = (Method) fcVar.get(str);
        if (method == null) {
            method = f62.class.getDeclaredMethod(str, null);
            method.setAccessible(true);
            fcVar.put(str, method);
        }
        return method.invoke(this.g, null);
    }

    public final void e(Class[] clsArr, Object[] objArr) {
        fc fcVar = this.j;
        Method method = (Method) fcVar.get("loadApp");
        if (method == null) {
            method = f62.class.getDeclaredMethod("loadApp", (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            method.setAccessible(true);
            fcVar.put("loadApp", method);
        }
        method.invoke(this.g, Arrays.copyOf(objArr, objArr.length));
    }

    public final void f(hy hyVar, Function2 function2) {
        LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl;
        MainActivity mainActivity = this.f;
        mainActivity.getClass();
        a aVar = mainActivity.k;
        aVar.getClass();
        AtomicReference atomicReference = aVar.a;
        loop0: while (true) {
            lifecycleCoroutineScopeImpl = (LifecycleCoroutineScopeImpl) atomicReference.get();
            int i = 1;
            pw pwVar = null;
            if (lifecycleCoroutineScopeImpl == null) {
                vx ry2Var = new ry2();
                l20 l20Var = k80.a;
                nu0 nu0Var = zi1.a.j;
                nu0Var.getClass();
                if (nu0Var != xc0.h) {
                    ry2Var = (vx) nu0Var.fold(ry2Var, new pt(i));
                }
                lifecycleCoroutineScopeImpl = new LifecycleCoroutineScopeImpl(aVar, ry2Var);
                while (!atomicReference.compareAndSet(null, lifecycleCoroutineScopeImpl)) {
                    if (atomicReference.get() != null) {
                        break;
                    }
                }
                l20 l20Var2 = k80.a;
                wa2.G(lifecycleCoroutineScopeImpl, zi1.a.j, null, new ej0(5, pwVar, lifecycleCoroutineScopeImpl), 2);
                break loop0;
            }
            break;
        }
        wa2.G(lifecycleCoroutineScopeImpl, null, hyVar, new i62(this, function2, null), 1);
    }

    @Override // defpackage.f62
    public final Context getContext() {
        return (Context) d("getContext");
    }

    @Override // defpackage.f62
    public final Bundle getLaunchOptions() {
        return (Bundle) d("getLaunchOptions");
    }

    @Override // defpackage.f62
    public final String getMainComponentName() {
        return this.g.getMainComponentName();
    }

    @Override // defpackage.f62
    public final Activity getPlainActivity() {
        return (Activity) d("getPlainActivity");
    }

    @Override // defpackage.f62
    public final e72 getReactDelegate() {
        return (e72) d("getReactDelegate");
    }

    @Override // defpackage.f62
    public final e82 getReactHost() {
        return (e82) this.k.getValue();
    }

    @Override // defpackage.f62
    public final i92 getReactInstanceManager() {
        i92 reactInstanceManager = this.g.getReactInstanceManager();
        reactInstanceManager.getClass();
        return reactInstanceManager;
    }

    @Override // defpackage.f62
    public final boolean isFabricEnabled() {
        return ((Boolean) d("isFabricEnabled")).booleanValue();
    }

    @Override // defpackage.f62
    public final boolean isWideColorGamutEnabled() {
        return ((Boolean) d("isWideColorGamutEnabled")).booleanValue();
    }

    @Override // defpackage.f62
    public final void loadApp(String str) {
        f(hy.j, new he(this, str, null, 3));
    }

    @Override // defpackage.f62
    public final void onActivityResult(int i, int i2, Intent intent) {
        g(this, new k62(this, i, i2, intent, null));
    }

    @Override // defpackage.f62
    public final boolean onBackPressed() {
        boolean z;
        if (this.m.C()) {
            ArrayList arrayList = this.h;
            ArrayList arrayList2 = new ArrayList(ws.T(arrayList));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((p62) it.next()).getClass();
                arrayList2.add(Boolean.FALSE);
            }
            Iterator it2 = arrayList2.iterator();
            loop1: while (true) {
                z = false;
                while (it2.hasNext()) {
                    boolean booleanValue = ((Boolean) it2.next()).booleanValue();
                    if (z || booleanValue) {
                        z = true;
                    }
                }
            }
            boolean onBackPressed = this.g.onBackPressed();
            if (z || onBackPressed) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.f62
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        g(this, new he(this, configuration, null, 4));
    }

    @Override // defpackage.f62
    public final void onCreate(Bundle bundle) {
        ArrayList arrayList = this.i;
        f62 f62Var = (f62) bq2.Q(bq2.T(us.b0(arrayList), new xp(this, 21)));
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw st2.d(it);
        }
        MainActivity mainActivity = this.f;
        if (f62Var == null || f62Var.equals(this)) {
            f(hy.j, new l62(this, null, 0));
        } else {
            Field declaredField = c62.class.getDeclaredField("F");
            declaredField.setAccessible(true);
            Field declaredField2 = Field.class.getDeclaredField("accessFlags");
            declaredField2.setAccessible(true);
            declaredField2.setInt(declaredField, declaredField.getModifiers() & (-17));
            declaredField.set(mainActivity, f62Var);
            this.g = f62Var;
            f62Var.onCreate(bundle);
        }
        Iterator it2 = this.h.iterator();
        while (it2.hasNext()) {
            ((p62) it2.next()).a(mainActivity);
        }
    }

    @Override // defpackage.f62
    public final void onDestroy() {
        wa2.G((ey) this.o.getValue(), null, null, new m62(this, null), 3);
    }

    @Override // defpackage.f62
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        boolean z;
        keyEvent.getClass();
        if (this.m.C()) {
            ArrayList arrayList = this.i;
            ArrayList arrayList2 = new ArrayList(ws.T(arrayList));
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                throw st2.d(it);
            }
            Iterator it2 = arrayList2.iterator();
            loop0: while (true) {
                z = false;
                while (it2.hasNext()) {
                    boolean booleanValue = ((Boolean) it2.next()).booleanValue();
                    if (z || booleanValue) {
                        z = true;
                    }
                }
            }
            if (z || this.g.onKeyDown(i, keyEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.f62
    public final boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        boolean z;
        keyEvent.getClass();
        if (this.m.C()) {
            ArrayList arrayList = this.i;
            ArrayList arrayList2 = new ArrayList(ws.T(arrayList));
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                throw st2.d(it);
            }
            Iterator it2 = arrayList2.iterator();
            loop0: while (true) {
                z = false;
                while (it2.hasNext()) {
                    boolean booleanValue = ((Boolean) it2.next()).booleanValue();
                    if (z || booleanValue) {
                        z = true;
                    }
                }
            }
            if (z || this.g.onKeyLongPress(i, keyEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.f62
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        boolean z;
        keyEvent.getClass();
        if (this.m.C()) {
            ArrayList arrayList = this.i;
            ArrayList arrayList2 = new ArrayList(ws.T(arrayList));
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                throw st2.d(it);
            }
            Iterator it2 = arrayList2.iterator();
            loop0: while (true) {
                z = false;
                while (it2.hasNext()) {
                    boolean booleanValue = ((Boolean) it2.next()).booleanValue();
                    if (z || booleanValue) {
                        z = true;
                    }
                }
            }
            if (z || this.g.onKeyUp(i, keyEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.f62
    public final boolean onNewIntent(Intent intent) {
        boolean z;
        if (this.m.C()) {
            ArrayList arrayList = this.h;
            ArrayList arrayList2 = new ArrayList(ws.T(arrayList));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(Boolean.valueOf(((p62) it.next()).onNewIntent(intent)));
            }
            Iterator it2 = arrayList2.iterator();
            loop1: while (true) {
                z = false;
                while (it2.hasNext()) {
                    boolean booleanValue = ((Boolean) it2.next()).booleanValue();
                    if (z || booleanValue) {
                        z = true;
                    }
                }
            }
            boolean onNewIntent = this.g.onNewIntent(intent);
            if (z || onNewIntent) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.f62
    public final void onPause() {
        g(this, new l62(this, null, 1));
    }

    @Override // defpackage.f62
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        if (i == 19534) {
            return;
        }
        g(this, new m62(this, i, strArr, iArr, (pw) null));
    }

    @Override // defpackage.f62
    public final void onResume() {
        g(this, new l62(this, null, 2));
    }

    @Override // defpackage.f62
    public final void onUserLeaveHint() {
        g(this, new l62(this, null, 3));
    }

    @Override // defpackage.f62
    public final void onWindowFocusChanged(boolean z) {
        g(this, new n62(this, z, null));
    }

    @Override // defpackage.f62
    public final void requestPermissions(String[] strArr, int i, ax1 ax1Var) {
        strArr.getClass();
        g(this, new m62(this, strArr, i, ax1Var, (pw) null));
    }
}
