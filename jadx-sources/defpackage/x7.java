package defpackage;

import android.R;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.activity.a;
import androidx.appcompat.widget.Toolbar;
import com.facebook.imageutils.JfifUtil;
import io.github.expo.modules.v2.types.CppType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class x7 extends a implements d8 {
    public boolean B;
    public boolean C;
    public z8 E;
    public final oc0 z = new oc0(6, new fp0(this));
    public final androidx.lifecycle.a A = new androidx.lifecycle.a(this);
    public boolean D = true;

    public x7() {
        ((g8) this.l.k).k("android:support:lifecycle", new wt(this, 1));
        final int i = 0;
        j(new xv(this) { // from class: ep0
            public final /* synthetic */ x7 b;

            {
                this.b = this;
            }

            @Override // defpackage.xv
            public final void accept(Object obj) {
                int i2 = i;
                x7 x7Var = this.b;
                switch (i2) {
                    case 0:
                        x7Var.z.G();
                        break;
                    default:
                        x7Var.z.G();
                        break;
                }
            }
        });
        final int i2 = 1;
        this.u.add(new xv(this) { // from class: ep0
            public final /* synthetic */ x7 b;

            {
                this.b = this;
            }

            @Override // defpackage.xv
            public final void accept(Object obj) {
                int i22 = i2;
                x7 x7Var = this.b;
                switch (i22) {
                    case 0:
                        x7Var.z.G();
                        break;
                    default:
                        x7Var.z.G();
                        break;
                }
            }
        });
        k(new xt(this, 1));
    }

    public static boolean p(up0 up0Var) {
        boolean z = false;
        for (dp0 dp0Var : up0Var.c.u()) {
            if (dp0Var != null) {
                fp0 fp0Var = dp0Var.B;
                if ((fp0Var == null ? null : fp0Var.y) != null) {
                    z |= p(dp0Var.m());
                }
                sq0 sq0Var = dp0Var.X;
                if1 if1Var = if1.j;
                if1 if1Var2 = if1.k;
                if (sq0Var != null) {
                    sq0Var.d();
                    if (sq0Var.l.d.compareTo(if1Var2) >= 0) {
                        androidx.lifecycle.a aVar = dp0Var.X.l;
                        aVar.c("setCurrentState");
                        aVar.e(if1Var);
                        z = true;
                    }
                }
                if (dp0Var.W.d.compareTo(if1Var2) >= 0) {
                    androidx.lifecycle.a aVar2 = dp0Var.W;
                    aVar2.c("setCurrentState");
                    aVar2.e(if1Var);
                    z = true;
                }
            }
        }
        return z;
    }

    @Override // android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        l();
        z8 z8Var = (z8) m();
        z8Var.w();
        ((ViewGroup) z8Var.H.findViewById(R.id.content)).addView(view, layoutParams);
        z8Var.t.a(z8Var.s.getCallback());
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        Configuration configuration;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        z8 z8Var = (z8) m();
        z8Var.V = true;
        int i9 = z8Var.Z;
        if (i9 == -100) {
            i9 = l8.i;
        }
        int D = z8Var.D(context, i9);
        int i10 = 0;
        if (l8.c(context) && l8.c(context)) {
            if (Build.VERSION.SDK_INT < 33) {
                synchronized (l8.p) {
                    try {
                        hh1 hh1Var = l8.j;
                        if (hh1Var == null) {
                            if (l8.k == null) {
                                l8.k = hh1.a(jo0.K(context));
                            }
                            if (!l8.k.a.a.isEmpty()) {
                                l8.j = l8.k;
                            }
                        } else if (!hh1Var.equals(l8.k)) {
                            hh1 hh1Var2 = l8.j;
                            l8.k = hh1Var2;
                            jo0.H(context, hh1Var2.a.a.toLanguageTags());
                        }
                    } finally {
                    }
                }
            } else if (!l8.m) {
                l8.h.execute(new h8(context, i10));
            }
        }
        hh1 p = z8.p(context);
        if (context instanceof ContextThemeWrapper) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(z8.t(context, D, p, null, false));
            } catch (IllegalStateException unused) {
            }
            super.attachBaseContext(context);
        }
        if (context instanceof nw) {
            try {
                ((nw) context).a(z8.t(context, D, p, null, false));
            } catch (IllegalStateException unused2) {
            }
            super.attachBaseContext(context);
        }
        if (z8.q0) {
            Configuration configuration2 = new Configuration();
            configuration2.uiMode = -1;
            configuration2.fontScale = 0.0f;
            Configuration configuration3 = context.createConfigurationContext(configuration2).getResources().getConfiguration();
            Configuration configuration4 = context.getResources().getConfiguration();
            configuration3.uiMode = configuration4.uiMode;
            if (configuration3.equals(configuration4)) {
                configuration = null;
            } else {
                configuration = new Configuration();
                configuration.fontScale = 0.0f;
                if (configuration3.diff(configuration4) != 0) {
                    float f = configuration3.fontScale;
                    float f2 = configuration4.fontScale;
                    if (f != f2) {
                        configuration.fontScale = f2;
                    }
                    int i11 = configuration3.mcc;
                    int i12 = configuration4.mcc;
                    if (i11 != i12) {
                        configuration.mcc = i12;
                    }
                    int i13 = configuration3.mnc;
                    int i14 = configuration4.mnc;
                    if (i13 != i14) {
                        configuration.mnc = i14;
                    }
                    q8.a(configuration3, configuration4, configuration);
                    int i15 = configuration3.touchscreen;
                    int i16 = configuration4.touchscreen;
                    if (i15 != i16) {
                        configuration.touchscreen = i16;
                    }
                    int i17 = configuration3.keyboard;
                    int i18 = configuration4.keyboard;
                    if (i17 != i18) {
                        configuration.keyboard = i18;
                    }
                    int i19 = configuration3.keyboardHidden;
                    int i20 = configuration4.keyboardHidden;
                    if (i19 != i20) {
                        configuration.keyboardHidden = i20;
                    }
                    int i21 = configuration3.navigation;
                    int i22 = configuration4.navigation;
                    if (i21 != i22) {
                        configuration.navigation = i22;
                    }
                    int i23 = configuration3.navigationHidden;
                    int i24 = configuration4.navigationHidden;
                    if (i23 != i24) {
                        configuration.navigationHidden = i24;
                    }
                    int i25 = configuration3.orientation;
                    int i26 = configuration4.orientation;
                    if (i25 != i26) {
                        configuration.orientation = i26;
                    }
                    int i27 = configuration3.screenLayout & 15;
                    int i28 = configuration4.screenLayout & 15;
                    if (i27 != i28) {
                        configuration.screenLayout |= i28;
                    }
                    int i29 = configuration3.screenLayout & JfifUtil.MARKER_SOFn;
                    int i30 = configuration4.screenLayout & JfifUtil.MARKER_SOFn;
                    if (i29 != i30) {
                        configuration.screenLayout |= i30;
                    }
                    int i31 = configuration3.screenLayout & 48;
                    int i32 = configuration4.screenLayout & 48;
                    if (i31 != i32) {
                        configuration.screenLayout |= i32;
                    }
                    int i33 = configuration3.screenLayout & CppType.HEAD_FLAGS;
                    int i34 = configuration4.screenLayout & CppType.HEAD_FLAGS;
                    if (i33 != i34) {
                        configuration.screenLayout |= i34;
                    }
                    if (Build.VERSION.SDK_INT >= 26) {
                        i = configuration3.colorMode;
                        int i35 = i & 3;
                        i2 = configuration4.colorMode;
                        if (i35 != (i2 & 3)) {
                            i7 = configuration.colorMode;
                            i8 = configuration4.colorMode;
                            configuration.colorMode = i7 | (i8 & 3);
                        }
                        i3 = configuration3.colorMode;
                        int i36 = i3 & 12;
                        i4 = configuration4.colorMode;
                        if (i36 != (i4 & 12)) {
                            i5 = configuration.colorMode;
                            i6 = configuration4.colorMode;
                            configuration.colorMode = i5 | (i6 & 12);
                        }
                    }
                    int i37 = configuration3.uiMode & 15;
                    int i38 = configuration4.uiMode & 15;
                    if (i37 != i38) {
                        configuration.uiMode |= i38;
                    }
                    int i39 = configuration3.uiMode & 48;
                    int i40 = configuration4.uiMode & 48;
                    if (i39 != i40) {
                        configuration.uiMode |= i40;
                    }
                    int i41 = configuration3.screenWidthDp;
                    int i42 = configuration4.screenWidthDp;
                    if (i41 != i42) {
                        configuration.screenWidthDp = i42;
                    }
                    int i43 = configuration3.screenHeightDp;
                    int i44 = configuration4.screenHeightDp;
                    if (i43 != i44) {
                        configuration.screenHeightDp = i44;
                    }
                    int i45 = configuration3.smallestScreenWidthDp;
                    int i46 = configuration4.smallestScreenWidthDp;
                    if (i45 != i46) {
                        configuration.smallestScreenWidthDp = i46;
                    }
                    int i47 = configuration3.densityDpi;
                    int i48 = configuration4.densityDpi;
                    if (i47 != i48) {
                        configuration.densityDpi = i48;
                    }
                }
            }
            Configuration t = z8.t(context, D, p, configuration, true);
            nw nwVar = new nw(context, ai.workbuddy.mobile.R.style.Theme_AppCompat_Empty);
            nwVar.a(t);
            try {
                if (context.getTheme() != null) {
                    Resources.Theme theme = nwVar.getTheme();
                    if (Build.VERSION.SDK_INT >= 29) {
                        lb.j(theme);
                    } else {
                        synchronized (aq1.l) {
                            if (!aq1.n) {
                                try {
                                    Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", null);
                                    aq1.m = declaredMethod;
                                    declaredMethod.setAccessible(true);
                                } catch (NoSuchMethodException e) {
                                    Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e);
                                }
                                aq1.n = true;
                            }
                            Method method = aq1.m;
                            if (method != null) {
                                try {
                                    method.invoke(theme, null);
                                } catch (IllegalAccessException | InvocationTargetException e2) {
                                    Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e2);
                                    aq1.m = null;
                                }
                            }
                        }
                    }
                }
            } catch (NullPointerException unused3) {
            }
            context = nwVar;
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Activity
    public final void closeOptionsMenu() {
        pa3 n = n();
        if (getWindow().hasFeature(0)) {
            if (n == null || !n.h()) {
                super.closeOptionsMenu();
            }
        }
    }

    @Override // defpackage.cu, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        pa3 n = n();
        if (keyCode == 82 && n != null && n.d0(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003a, code lost:
    
        if (r1.equals("--list-dumpables") == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004a, code lost:
    
        if (android.os.Build.VERSION.SDK_INT < 33) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0043, code lost:
    
        if (r1.equals("--dump-dumpable") == false) goto L37;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void dump(java.lang.String r6, java.io.FileDescriptor r7, java.io.PrintWriter r8, java.lang.String[] r9) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x7.dump(java.lang.String, java.io.FileDescriptor, java.io.PrintWriter, java.lang.String[]):void");
    }

    @Override // android.app.Activity
    public final View findViewById(int i) {
        z8 z8Var = (z8) m();
        z8Var.w();
        return z8Var.s.findViewById(i);
    }

    @Override // android.app.Activity
    public final MenuInflater getMenuInflater() {
        z8 z8Var = (z8) m();
        if (z8Var.v == null) {
            z8Var.B();
            pa3 pa3Var = z8Var.u;
            z8Var.v = new wy2(pa3Var != null ? pa3Var.L() : z8Var.r);
        }
        return z8Var.v;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        int i = ub3.a;
        return super.getResources();
    }

    @Override // android.app.Activity
    public final void invalidateOptionsMenu() {
        m().b();
    }

    public final l8 m() {
        if (this.E == null) {
            k8 k8Var = l8.h;
            this.E = new z8(this, null, this, this);
        }
        return this.E;
    }

    public final pa3 n() {
        z8 z8Var = (z8) m();
        z8Var.B();
        return z8Var.u;
    }

    public final vp0 o() {
        return ((fp0) this.z.i).x;
    }

    @Override // androidx.activity.a, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.z.G();
        super.onActivityResult(i, i2, intent);
    }

    @Override // androidx.activity.a, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        z8 z8Var = (z8) m();
        if (z8Var.M && z8Var.G) {
            z8Var.B();
            pa3 pa3Var = z8Var.u;
            if (pa3Var != null) {
                pa3Var.a0();
            }
        }
        d9 a = d9.a();
        Context context = z8Var.r;
        synchronized (a) {
            qi2 qi2Var = a.a;
            synchronized (qi2Var) {
                ti1 ti1Var = (ti1) qi2Var.b.get(context);
                if (ti1Var != null) {
                    ti1Var.a();
                }
            }
        }
        z8Var.Y = new Configuration(z8Var.r.getResources().getConfiguration());
        z8Var.n(false, false);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onContentChanged() {
    }

    @Override // androidx.activity.a, defpackage.cu, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.A.d(hf1.ON_CREATE);
        vp0 vp0Var = ((fp0) this.z.i).x;
        vp0Var.H = false;
        vp0Var.I = false;
        vp0Var.O.i = false;
        vp0Var.u(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View onCreateView = ((fp0) this.z.i).x.f.onCreateView(view, str, context, attributeSet);
        return onCreateView == null ? super.onCreateView(view, str, context, attributeSet) : onCreateView;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View onCreateView = ((fp0) this.z.i).x.f.onCreateView(null, str, context, attributeSet);
        return onCreateView == null ? super.onCreateView(str, context, attributeSet) : onCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        q();
        m().e();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        Window window;
        if (Build.VERSION.SDK_INT >= 26 || keyEvent.isCtrlPressed() || KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState()) || keyEvent.getRepeatCount() != 0 || KeyEvent.isModifierKey(keyEvent.getKeyCode()) || (window = getWindow()) == null || window.getDecorView() == null || !window.getDecorView().dispatchKeyShortcutEvent(keyEvent)) {
            return super.onKeyDown(i, keyEvent);
        }
        return true;
    }

    @Override // androidx.activity.a, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        Intent y;
        if (!r(i, menuItem)) {
            pa3 n = n();
            if (menuItem.getItemId() != 16908332 || n == null || (n.C() & 4) == 0 || (y = a21.y(this)) == null) {
                return false;
            }
            if (!shouldUpRecreateTask(y)) {
                navigateUpTo(y);
                return true;
            }
            ArrayList arrayList = new ArrayList();
            Intent y2 = a21.y(this);
            if (y2 == null) {
                y2 = a21.y(this);
            }
            if (y2 != null) {
                ComponentName component = y2.getComponent();
                if (component == null) {
                    component = y2.resolveActivity(getPackageManager());
                }
                int size = arrayList.size();
                try {
                    Intent z = a21.z(this, component);
                    while (z != null) {
                        arrayList.add(size, z);
                        z = a21.z(this, z.getComponent());
                    }
                    arrayList.add(y2);
                } catch (PackageManager.NameNotFoundException e) {
                    Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                    throw new IllegalArgumentException(e);
                }
            }
            if (arrayList.isEmpty()) {
                w82.r("No intents added to TaskStackBuilder; cannot startActivities");
                return false;
            }
            Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            startActivities(intentArr, null);
            try {
                finishAffinity();
            } catch (IllegalStateException unused) {
                finish();
            }
        }
        return true;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.C = false;
        ((fp0) this.z.i).x.u(5);
        this.A.d(hf1.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        ((z8) m()).w();
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        s();
        z8 z8Var = (z8) m();
        z8Var.B();
        pa3 pa3Var = z8Var.u;
        if (pa3Var != null) {
            pa3Var.s0(true);
        }
    }

    @Override // androidx.activity.a, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.z.G();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        oc0 oc0Var = this.z;
        oc0Var.G();
        super.onResume();
        this.C = true;
        ((fp0) oc0Var.i).x.z(true);
    }

    @Override // android.app.Activity
    public final void onStart() {
        t();
        ((z8) m()).n(true, false);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.z.G();
    }

    @Override // android.app.Activity
    public final void onStop() {
        u();
        z8 z8Var = (z8) m();
        z8Var.B();
        pa3 pa3Var = z8Var.u;
        if (pa3Var != null) {
            pa3Var.s0(false);
        }
    }

    @Override // android.app.Activity
    public final void onTitleChanged(CharSequence charSequence, int i) {
        super.onTitleChanged(charSequence, i);
        m().m(charSequence);
    }

    @Override // android.app.Activity
    public final void openOptionsMenu() {
        pa3 n = n();
        if (getWindow().hasFeature(0)) {
            if (n == null || !n.e0()) {
                super.openOptionsMenu();
            }
        }
    }

    public final void q() {
        super.onDestroy();
        ((fp0) this.z.i).x.l();
        this.A.d(hf1.ON_DESTROY);
    }

    public final boolean r(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((fp0) this.z.i).x.j();
        }
        return false;
    }

    public final void s() {
        super.onPostResume();
        this.A.d(hf1.ON_RESUME);
        vp0 vp0Var = ((fp0) this.z.i).x;
        vp0Var.H = false;
        vp0Var.I = false;
        vp0Var.O.i = false;
        vp0Var.u(7);
    }

    @Override // android.app.Activity
    public final void setContentView(int i) {
        l();
        m().i(i);
    }

    @Override // androidx.activity.a, android.app.Activity
    public void setContentView(View view) {
        l();
        m().j(view);
    }

    @Override // android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        l();
        m().k(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i) {
        super.setTheme(i);
        ((z8) m()).a0 = i;
    }

    public final void t() {
        oc0 oc0Var = this.z;
        oc0Var.G();
        fp0 fp0Var = (fp0) oc0Var.i;
        super.onStart();
        this.D = false;
        if (!this.B) {
            this.B = true;
            vp0 vp0Var = fp0Var.x;
            vp0Var.H = false;
            vp0Var.I = false;
            vp0Var.O.i = false;
            vp0Var.u(4);
        }
        fp0Var.x.z(true);
        this.A.d(hf1.ON_START);
        vp0 vp0Var2 = fp0Var.x;
        vp0Var2.H = false;
        vp0Var2.I = false;
        vp0Var2.O.i = false;
        vp0Var2.u(5);
    }

    public final void u() {
        super.onStop();
        this.D = true;
        while (p(o())) {
        }
        vp0 vp0Var = ((fp0) this.z.i).x;
        vp0Var.I = true;
        vp0Var.O.i = true;
        vp0Var.u(4);
        this.A.d(hf1.ON_STOP);
    }

    public final void v(Toolbar toolbar) {
        z8 z8Var = (z8) m();
        if (z8Var.q instanceof Activity) {
            z8Var.B();
            pa3 pa3Var = z8Var.u;
            if (pa3Var instanceof rg3) {
                w82.r("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
                return;
            }
            z8Var.v = null;
            if (pa3Var != null) {
                pa3Var.b0();
            }
            z8Var.u = null;
            if (toolbar != null) {
                Object obj = z8Var.q;
                a43 a43Var = new a43(toolbar, obj instanceof Activity ? ((Activity) obj).getTitle() : z8Var.w, z8Var.t);
                z8Var.u = a43Var;
                z8Var.t.i = a43Var.h;
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                z8Var.t.i = null;
            }
            z8Var.b();
        }
    }
}
