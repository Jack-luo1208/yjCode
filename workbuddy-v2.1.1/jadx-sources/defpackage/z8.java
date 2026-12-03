package defpackage;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.ContentFrameLayout;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class z8 extends l8 implements fm1, LayoutInflater.Factory2 {
    public static final cs2 o0 = new cs2(0);
    public static final int[] p0 = {R.attr.windowBackground};
    public static final boolean q0 = !"robolectric".equals(Build.FINGERPRINT);
    public ra3 A;
    public ActionBarContextView B;
    public PopupWindow C;
    public m8 D;
    public boolean G;
    public ViewGroup H;
    public TextView I;
    public View J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public y8[] S;
    public y8 T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean X;
    public Configuration Y;
    public final int Z;
    public int a0;
    public int b0;
    public boolean c0;
    public u8 d0;
    public u8 e0;
    public boolean f0;
    public int g0;
    public boolean i0;
    public Rect j0;
    public Rect k0;
    public va l0;
    public OnBackInvokedDispatcher m0;
    public OnBackInvokedCallback n0;
    public final Object q;
    public final Context r;
    public Window s;
    public t8 t;
    public pa3 u;
    public wy2 v;
    public CharSequence w;
    public ActionBarOverlayLayout x;
    public n8 y;
    public n8 z;
    public he3 E = null;
    public final boolean F = true;
    public final m8 h0 = new m8(this, 0);

    public z8(Context context, Window window, d8 d8Var, Object obj) {
        x7 x7Var = null;
        this.Z = -100;
        this.r = context;
        this.q = obj;
        if (obj instanceof Dialog) {
            while (true) {
                if (context != null) {
                    if (!(context instanceof x7)) {
                        if (!(context instanceof ContextWrapper)) {
                            break;
                        } else {
                            context = ((ContextWrapper) context).getBaseContext();
                        }
                    } else {
                        x7Var = (x7) context;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (x7Var != null) {
                this.Z = ((z8) x7Var.m()).Z;
            }
        }
        if (this.Z == -100) {
            String name = this.q.getClass().getName();
            cs2 cs2Var = o0;
            Integer num = (Integer) cs2Var.get(name);
            if (num != null) {
                this.Z = num.intValue();
                cs2Var.remove(this.q.getClass().getName());
            }
        }
        if (window != null) {
            o(window);
        }
        d9.d();
    }

    public static hh1 p(Context context) {
        hh1 hh1Var;
        hh1 hh1Var2;
        if (Build.VERSION.SDK_INT >= 33 || (hh1Var = l8.j) == null) {
            return null;
        }
        ih1 ih1Var = hh1Var.a;
        hh1 b = q8.b(context.getApplicationContext().getResources().getConfiguration());
        if (ih1Var.a.isEmpty()) {
            hh1Var2 = hh1.b;
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i = 0;
            while (i < b.a.a.size() + ih1Var.a.size()) {
                Locale locale = i < ih1Var.a.size() ? ih1Var.a.get(i) : b.a.a.get(i - ih1Var.a.size());
                if (locale != null) {
                    linkedHashSet.add(locale);
                }
                i++;
            }
            hh1Var2 = new hh1(new ih1(new LocaleList((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]))));
        }
        return hh1Var2.a.a.isEmpty() ? b : hh1Var2;
    }

    public static Configuration t(Context context, int i, hh1 hh1Var, Configuration configuration, boolean z) {
        int i2 = i != 1 ? i != 2 ? z ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i2 | (configuration2.uiMode & (-49));
        if (hh1Var != null) {
            q8.d(configuration2, hh1Var);
        }
        return configuration2;
    }

    public final y8 A(int i) {
        y8[] y8VarArr = this.S;
        if (y8VarArr == null || y8VarArr.length <= i) {
            y8[] y8VarArr2 = new y8[i + 1];
            if (y8VarArr != null) {
                System.arraycopy(y8VarArr, 0, y8VarArr2, 0, y8VarArr.length);
            }
            this.S = y8VarArr2;
            y8VarArr = y8VarArr2;
        }
        y8 y8Var = y8VarArr[i];
        if (y8Var != null) {
            return y8Var;
        }
        y8 y8Var2 = new y8();
        y8Var2.a = i;
        y8Var2.n = false;
        y8VarArr[i] = y8Var2;
        return y8Var2;
    }

    public final void B() {
        w();
        if (this.M && this.u == null) {
            Object obj = this.q;
            if (obj instanceof Activity) {
                this.u = new rg3((Activity) obj, this.N);
            } else if (obj instanceof Dialog) {
                this.u = new rg3((Dialog) obj);
            }
            pa3 pa3Var = this.u;
            if (pa3Var != null) {
                pa3Var.o0(this.i0);
            }
        }
    }

    public final void C(int i) {
        this.g0 = (1 << i) | this.g0;
        if (this.f0) {
            return;
        }
        View decorView = this.s.getDecorView();
        WeakHashMap weakHashMap = tc3.a;
        decorView.postOnAnimation(this.h0);
        this.f0 = true;
    }

    public final int D(Context context, int i) {
        if (i != -100) {
            if (i != -1) {
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        if (i != 3) {
                            w82.r("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                            return 0;
                        }
                        if (this.e0 == null) {
                            this.e0 = new u8(this, context);
                        }
                        return this.e0.g();
                    }
                } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    return z(context).g();
                }
            }
            return i;
        }
        return -1;
    }

    public final boolean E() {
        boolean z = this.U;
        this.U = false;
        y8 A = A(0);
        if (!A.m) {
            ra3 ra3Var = this.A;
            if (ra3Var != null) {
                ra3Var.b();
                return true;
            }
            B();
            pa3 pa3Var = this.u;
            if (pa3Var == null || !pa3Var.j()) {
                return false;
            }
        } else if (!z) {
            s(A, true);
            return true;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x0176, code lost:
    
        if (r2.m.getCount() > 0) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0156, code lost:
    
        if (r2 != null) goto L77;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void F(defpackage.y8 r18, android.view.KeyEvent r19) {
        /*
            Method dump skipped, instructions count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z8.F(y8, android.view.KeyEvent):void");
    }

    public final boolean G(y8 y8Var, int i, KeyEvent keyEvent) {
        hm1 hm1Var;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((y8Var.k || H(y8Var, keyEvent)) && (hm1Var = y8Var.h) != null) {
            return hm1Var.performShortcut(i, keyEvent, 1);
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x00d3, code lost:
    
        if (r13.h == null) goto L81;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean H(defpackage.y8 r13, android.view.KeyEvent r14) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z8.H(y8, android.view.KeyEvent):boolean");
    }

    public final void I() {
        if (this.G) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final void J() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z = false;
            if (this.m0 != null && (A(0).m || this.A != null)) {
                z = true;
            }
            if (z && this.n0 == null) {
                this.n0 = s8.b(this.m0, this);
            } else {
                if (z || (onBackInvokedCallback = this.n0) == null) {
                    return;
                }
                s8.c(this.m0, onBackInvokedCallback);
                this.n0 = null;
            }
        }
    }

    @Override // defpackage.l8
    public final void a() {
        LayoutInflater from = LayoutInflater.from(this.r);
        if (from.getFactory() == null) {
            from.setFactory2(this);
        } else {
            if (from.getFactory2() instanceof z8) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // defpackage.l8
    public final void b() {
        if (this.u != null) {
            B();
            if (this.u.Q()) {
                return;
            }
            C(0);
        }
    }

    @Override // defpackage.l8
    public final void d() {
        String str;
        this.V = true;
        n(false, true);
        y();
        Object obj = this.q;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    str = a21.A(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e) {
                    throw new IllegalArgumentException(e);
                }
            } catch (IllegalArgumentException unused) {
                str = null;
            }
            if (str != null) {
                pa3 pa3Var = this.u;
                if (pa3Var == null) {
                    this.i0 = true;
                } else {
                    pa3Var.o0(true);
                }
            }
            synchronized (l8.o) {
                l8.f(this);
                l8.n.add(new WeakReference(this));
            }
        }
        this.Y = new Configuration(this.r.getResources().getConfiguration());
        this.W = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.l8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.q
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L11
            java.lang.Object r0 = defpackage.l8.o
            monitor-enter(r0)
            defpackage.l8.f(r3)     // Catch: java.lang.Throwable -> Le
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            goto L11
        Le:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            throw r3
        L11:
            boolean r0 = r3.f0
            if (r0 == 0) goto L20
            android.view.Window r0 = r3.s
            android.view.View r0 = r0.getDecorView()
            m8 r1 = r3.h0
            r0.removeCallbacks(r1)
        L20:
            r0 = 1
            r3.X = r0
            int r0 = r3.Z
            r1 = -100
            if (r0 == r1) goto L4d
            java.lang.Object r0 = r3.q
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L4d
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r0.isChangingConfigurations()
            if (r0 == 0) goto L4d
            cs2 r0 = defpackage.z8.o0
            java.lang.Object r1 = r3.q
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            int r2 = r3.Z
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            goto L5c
        L4d:
            cs2 r0 = defpackage.z8.o0
            java.lang.Object r1 = r3.q
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r0.remove(r1)
        L5c:
            pa3 r0 = r3.u
            if (r0 == 0) goto L63
            r0.b0()
        L63:
            u8 r0 = r3.d0
            if (r0 == 0) goto L6a
            r0.e()
        L6a:
            u8 r3 = r3.e0
            if (r3 == 0) goto L71
            r3.e()
        L71:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z8.e():void");
    }

    @Override // defpackage.l8
    public final boolean g(int i) {
        if (i == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i = 108;
        } else if (i == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i = 109;
        }
        if (this.Q && i == 108) {
            return false;
        }
        if (this.M && i == 1) {
            this.M = false;
        }
        if (i == 1) {
            I();
            this.Q = true;
            return true;
        }
        if (i == 2) {
            I();
            this.K = true;
            return true;
        }
        if (i == 5) {
            I();
            this.L = true;
            return true;
        }
        if (i == 10) {
            I();
            this.O = true;
            return true;
        }
        if (i == 108) {
            I();
            this.M = true;
            return true;
        }
        if (i != 109) {
            return this.s.requestFeature(i);
        }
        I();
        this.N = true;
        return true;
    }

    @Override // defpackage.fm1
    public final boolean h(hm1 hm1Var, MenuItem menuItem) {
        y8 y8Var;
        Window.Callback callback = this.s.getCallback();
        if (callback != null && !this.X) {
            hm1 k = hm1Var.k();
            y8[] y8VarArr = this.S;
            int length = y8VarArr != null ? y8VarArr.length : 0;
            int i = 0;
            while (true) {
                if (i < length) {
                    y8Var = y8VarArr[i];
                    if (y8Var != null && y8Var.h == k) {
                        break;
                    }
                    i++;
                } else {
                    y8Var = null;
                    break;
                }
            }
            if (y8Var != null) {
                return callback.onMenuItemSelected(y8Var.a, menuItem);
            }
        }
        return false;
    }

    @Override // defpackage.l8
    public final void i(int i) {
        w();
        ViewGroup viewGroup = (ViewGroup) this.H.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.r).inflate(i, viewGroup);
        this.t.a(this.s.getCallback());
    }

    @Override // defpackage.l8
    public final void j(View view) {
        w();
        ViewGroup viewGroup = (ViewGroup) this.H.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.t.a(this.s.getCallback());
    }

    @Override // defpackage.l8
    public final void k(View view, ViewGroup.LayoutParams layoutParams) {
        w();
        ViewGroup viewGroup = (ViewGroup) this.H.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.t.a(this.s.getCallback());
    }

    @Override // defpackage.l8
    public final void m(CharSequence charSequence) {
        this.w = charSequence;
        ActionBarOverlayLayout actionBarOverlayLayout = this.x;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(charSequence);
            return;
        }
        pa3 pa3Var = this.u;
        if (pa3Var != null) {
            pa3Var.v0(charSequence);
            return;
        }
        TextView textView = this.I;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00fa A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x018b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean n(boolean r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 591
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z8.n(boolean, boolean):boolean");
    }

    public final void o(Window window) {
        Drawable drawable;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        int resourceId;
        if (this.s != null) {
            w82.r("AppCompat has already installed itself into the Window");
            return;
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof t8) {
            w82.r("AppCompat has already installed itself into the Window");
            return;
        }
        t8 t8Var = new t8(this, callback);
        this.t = t8Var;
        window.setCallback(t8Var);
        Context context = this.r;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, p0);
        if (!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0) {
            drawable = null;
        } else {
            d9 a = d9.a();
            synchronized (a) {
                drawable = a.a.d(context, resourceId, true);
            }
        }
        if (drawable != null) {
            window.setBackgroundDrawable(drawable);
        }
        obtainStyledAttributes.recycle();
        this.s = window;
        if (Build.VERSION.SDK_INT < 33 || (onBackInvokedDispatcher = this.m0) != null) {
            return;
        }
        Object obj = this.q;
        if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.n0) != null) {
            s8.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.n0 = null;
        }
        if (obj instanceof Activity) {
            Activity activity = (Activity) obj;
            if (activity.getWindow() != null) {
                this.m0 = s8.a(activity);
                J();
            }
        }
        this.m0 = null;
        J();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x010e, code lost:
    
        if (r10.equals("ImageButton") == false) goto L24;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.view.LayoutInflater.Factory2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onCreateView(android.view.View r9, java.lang.String r10, android.content.Context r11, android.util.AttributeSet r12) {
        /*
            Method dump skipped, instructions count: 724
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z8.onCreateView(android.view.View, java.lang.String, android.content.Context, android.util.AttributeSet):android.view.View");
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    public final void q(int i, y8 y8Var, hm1 hm1Var) {
        if (hm1Var == null) {
            if (y8Var == null && i >= 0) {
                y8[] y8VarArr = this.S;
                if (i < y8VarArr.length) {
                    y8Var = y8VarArr[i];
                }
            }
            if (y8Var != null) {
                hm1Var = y8Var.h;
            }
        }
        if ((y8Var == null || y8Var.m) && !this.X) {
            t8 t8Var = this.t;
            Window.Callback callback = this.s.getCallback();
            t8Var.getClass();
            try {
                t8Var.l = true;
                callback.onPanelClosed(i, hm1Var);
            } finally {
                t8Var.l = false;
            }
        }
    }

    public final void r(hm1 hm1Var) {
        b3 b3Var;
        if (this.R) {
            return;
        }
        this.R = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.x;
        actionBarOverlayLayout.h();
        ActionMenuView actionMenuView = ((c43) actionBarOverlayLayout.l).a.h;
        if (actionMenuView != null && (b3Var = actionMenuView.A) != null) {
            b3Var.c();
            w2 w2Var = b3Var.B;
            if (w2Var != null && w2Var.b()) {
                w2Var.i.dismiss();
            }
        }
        Window.Callback callback = this.s.getCallback();
        if (callback != null && !this.X) {
            callback.onPanelClosed(108, hm1Var);
        }
        this.R = false;
    }

    public final void s(y8 y8Var, boolean z) {
        x8 x8Var;
        ActionBarOverlayLayout actionBarOverlayLayout;
        if (z && y8Var.a == 0 && (actionBarOverlayLayout = this.x) != null) {
            actionBarOverlayLayout.h();
            if (((c43) actionBarOverlayLayout.l).a.o()) {
                r(y8Var.h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.r.getSystemService("window");
        if (windowManager != null && y8Var.m && (x8Var = y8Var.e) != null) {
            windowManager.removeView(x8Var);
            if (z) {
                q(y8Var.a, y8Var, null);
            }
        }
        y8Var.k = false;
        y8Var.l = false;
        y8Var.m = false;
        y8Var.f = null;
        y8Var.n = true;
        if (this.T == y8Var) {
            this.T = null;
        }
        if (y8Var.a == 0) {
            J();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0037, code lost:
    
        if (r4.dispatchKeyEvent(r7) != false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00e8, code lost:
    
        if (r6.c() != false) goto L81;
     */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean u(android.view.KeyEvent r7) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z8.u(android.view.KeyEvent):boolean");
    }

    public final void v(int i) {
        y8 A = A(i);
        if (A.h != null) {
            Bundle bundle = new Bundle();
            A.h.t(bundle);
            if (bundle.size() > 0) {
                A.p = bundle;
            }
            A.h.w();
            A.h.clear();
        }
        A.o = true;
        A.n = true;
        if ((i == 108 || i == 0) && this.x != null) {
            y8 A2 = A(0);
            A2.k = false;
            H(A2, null);
        }
    }

    public final void w() {
        ViewGroup viewGroup;
        if (this.G) {
            return;
        }
        Context context = this.r;
        int[] iArr = b42.j;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!obtainStyledAttributes.hasValue(117)) {
            obtainStyledAttributes.recycle();
            w82.r("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
            return;
        }
        int i = 0;
        int i2 = 1;
        if (obtainStyledAttributes.getBoolean(WorkletsWebSocket.LENGTH_16_BIT, false)) {
            g(1);
        } else if (obtainStyledAttributes.getBoolean(117, false)) {
            g(108);
        }
        if (obtainStyledAttributes.getBoolean(118, false)) {
            g(109);
        }
        if (obtainStyledAttributes.getBoolean(119, false)) {
            g(10);
        }
        this.P = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        y();
        this.s.getDecorView();
        LayoutInflater from = LayoutInflater.from(context);
        if (this.Q) {
            viewGroup = this.O ? (ViewGroup) from.inflate(ai.workbuddy.mobile.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) from.inflate(ai.workbuddy.mobile.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.P) {
            viewGroup = (ViewGroup) from.inflate(ai.workbuddy.mobile.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.N = false;
            this.M = false;
        } else if (this.M) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(ai.workbuddy.mobile.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new nw(context, typedValue.resourceId) : context).inflate(ai.workbuddy.mobile.R.layout.abc_screen_toolbar, (ViewGroup) null);
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) viewGroup.findViewById(ai.workbuddy.mobile.R.id.decor_content_parent);
            this.x = actionBarOverlayLayout;
            actionBarOverlayLayout.setWindowCallback(this.s.getCallback());
            if (this.N) {
                this.x.g(109);
            }
            if (this.K) {
                this.x.g(2);
            }
            if (this.L) {
                this.x.g(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.M + ", windowActionBarOverlay: " + this.N + ", android:windowIsFloating: " + this.P + ", windowActionModeOverlay: " + this.O + ", windowNoTitle: " + this.Q + " }");
        }
        o7 o7Var = new o7(i2, this);
        WeakHashMap weakHashMap = tc3.a;
        lc3.c(viewGroup, o7Var);
        if (this.x == null) {
            this.I = (TextView) viewGroup.findViewById(ai.workbuddy.mobile.R.id.title);
        }
        boolean z = te3.a;
        try {
            Method method = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(viewGroup, null);
        } catch (IllegalAccessException e) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e2) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e2);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(ai.workbuddy.mobile.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.s.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.s.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new n8(this, i));
        this.H = viewGroup;
        Object obj = this.q;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.w;
        if (!TextUtils.isEmpty(title)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.x;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setWindowTitle(title);
            } else {
                pa3 pa3Var = this.u;
                if (pa3Var != null) {
                    pa3Var.v0(title);
                } else {
                    TextView textView = this.I;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.H.findViewById(R.id.content);
        View decorView = this.s.getDecorView();
        contentFrameLayout2.n.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        obtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
        obtainStyledAttributes2.getValue(WorkletsWebSocket.MAX_CONTROL_PAYLOAD, contentFrameLayout2.getMinWidthMinor());
        if (obtainStyledAttributes2.hasValue(122)) {
            obtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
        }
        if (obtainStyledAttributes2.hasValue(123)) {
            obtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (obtainStyledAttributes2.hasValue(120)) {
            obtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
        }
        if (obtainStyledAttributes2.hasValue(121)) {
            obtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
        }
        obtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.G = true;
        y8 A = A(0);
        if (this.X || A.h != null) {
            return;
        }
        C(108);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
    
        if (r6.h() != false) goto L20;
     */
    @Override // defpackage.fm1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x(defpackage.hm1 r6) {
        /*
            r5 = this;
            androidx.appcompat.widget.ActionBarOverlayLayout r6 = r5.x
            r0 = 1
            r1 = 0
            if (r6 == 0) goto Lc9
            r6.h()
            z00 r6 = r6.l
            c43 r6 = (defpackage.c43) r6
            androidx.appcompat.widget.Toolbar r6 = r6.a
            int r2 = r6.getVisibility()
            if (r2 != 0) goto Lc9
            androidx.appcompat.widget.ActionMenuView r6 = r6.h
            if (r6 == 0) goto Lc9
            boolean r6 = r6.z
            if (r6 == 0) goto Lc9
            android.content.Context r6 = r5.r
            android.view.ViewConfiguration r6 = android.view.ViewConfiguration.get(r6)
            boolean r6 = r6.hasPermanentMenuKey()
            if (r6 == 0) goto L46
            androidx.appcompat.widget.ActionBarOverlayLayout r6 = r5.x
            r6.h()
            z00 r6 = r6.l
            c43 r6 = (defpackage.c43) r6
            androidx.appcompat.widget.Toolbar r6 = r6.a
            androidx.appcompat.widget.ActionMenuView r6 = r6.h
            if (r6 == 0) goto Lc9
            b3 r6 = r6.A
            if (r6 == 0) goto Lc9
            u r2 = r6.C
            if (r2 != 0) goto L46
            boolean r6 = r6.h()
            if (r6 == 0) goto Lc9
        L46:
            android.view.Window r6 = r5.s
            android.view.Window$Callback r6 = r6.getCallback()
            androidx.appcompat.widget.ActionBarOverlayLayout r2 = r5.x
            r2.h()
            z00 r2 = r2.l
            c43 r2 = (defpackage.c43) r2
            androidx.appcompat.widget.Toolbar r2 = r2.a
            boolean r2 = r2.o()
            r3 = 108(0x6c, float:1.51E-43)
            if (r2 == 0) goto L84
            androidx.appcompat.widget.ActionBarOverlayLayout r0 = r5.x
            r0.h()
            z00 r0 = r0.l
            c43 r0 = (defpackage.c43) r0
            androidx.appcompat.widget.Toolbar r0 = r0.a
            androidx.appcompat.widget.ActionMenuView r0 = r0.h
            if (r0 == 0) goto L76
            b3 r0 = r0.A
            if (r0 == 0) goto L76
            boolean r0 = r0.c()
        L76:
            boolean r0 = r5.X
            if (r0 != 0) goto Lc8
            y8 r5 = r5.A(r1)
            hm1 r5 = r5.h
            r6.onPanelClosed(r3, r5)
            return
        L84:
            if (r6 == 0) goto Lc8
            boolean r2 = r5.X
            if (r2 != 0) goto Lc8
            boolean r2 = r5.f0
            if (r2 == 0) goto La1
            int r2 = r5.g0
            r0 = r0 & r2
            if (r0 == 0) goto La1
            android.view.Window r0 = r5.s
            android.view.View r0 = r0.getDecorView()
            m8 r2 = r5.h0
            r0.removeCallbacks(r2)
            r2.run()
        La1:
            y8 r0 = r5.A(r1)
            hm1 r2 = r0.h
            if (r2 == 0) goto Lc8
            boolean r4 = r0.o
            if (r4 != 0) goto Lc8
            android.view.View r4 = r0.g
            boolean r1 = r6.onPreparePanel(r1, r4, r2)
            if (r1 == 0) goto Lc8
            hm1 r0 = r0.h
            r6.onMenuOpened(r3, r0)
            androidx.appcompat.widget.ActionBarOverlayLayout r5 = r5.x
            r5.h()
            z00 r5 = r5.l
            c43 r5 = (defpackage.c43) r5
            androidx.appcompat.widget.Toolbar r5 = r5.a
            r5.u()
        Lc8:
            return
        Lc9:
            y8 r6 = r5.A(r1)
            r6.n = r0
            r5.s(r6, r1)
            r0 = 0
            r5.F(r6, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z8.x(hm1):void");
    }

    public final void y() {
        if (this.s == null) {
            Object obj = this.q;
            if (obj instanceof Activity) {
                o(((Activity) obj).getWindow());
            }
        }
        if (this.s != null) {
            return;
        }
        w82.r("We have not been given a Window");
    }

    public final w8 z(Context context) {
        if (this.d0 == null) {
            if (z53.d == null) {
                Context applicationContext = context.getApplicationContext();
                z53.d = new z53(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.d0 = new u8(this, z53.d);
        }
        return this.d0;
    }
}
