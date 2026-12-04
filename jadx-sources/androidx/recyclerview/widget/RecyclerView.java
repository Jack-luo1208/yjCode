package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import defpackage.a5;
import defpackage.af2;
import defpackage.at0;
import defpackage.bf2;
import defpackage.bg1;
import defpackage.cf2;
import defpackage.cs2;
import defpackage.ct0;
import defpackage.dd3;
import defpackage.df2;
import defpackage.gf2;
import defpackage.h20;
import defpackage.hf2;
import defpackage.i30;
import defpackage.if2;
import defpackage.ip;
import defpackage.jf2;
import defpackage.jm1;
import defpackage.le2;
import defpackage.lf2;
import defpackage.me2;
import defpackage.nb0;
import defpackage.nc3;
import defpackage.ne2;
import defpackage.nh0;
import defpackage.or1;
import defpackage.pe2;
import defpackage.pr1;
import defpackage.qe2;
import defpackage.qs2;
import defpackage.r3;
import defpackage.re2;
import defpackage.rz;
import defpackage.s43;
import defpackage.se2;
import defpackage.st2;
import defpackage.tc3;
import defpackage.ti1;
import defpackage.uc;
import defpackage.uc3;
import defpackage.ve2;
import defpackage.w82;
import defpackage.we2;
import defpackage.xe2;
import defpackage.y32;
import defpackage.ya;
import defpackage.ye2;
import defpackage.ze2;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements or1 {
    public static final int[] D0 = {R.attr.nestedScrollingEnabled};
    public static final Class[] E0;
    public static final le2 F0;
    public int A;
    public int A0;
    public boolean B;
    public int B0;
    public boolean C;
    public final me2 C0;
    public boolean D;
    public int E;
    public final AccessibilityManager F;
    public boolean G;
    public boolean H;
    public int I;
    public int J;
    public qe2 K;
    public EdgeEffect L;
    public EdgeEffect M;
    public EdgeEffect N;
    public EdgeEffect O;
    public re2 P;
    public int Q;
    public int R;
    public VelocityTracker S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int a0;
    public xe2 b0;
    public final int c0;
    public final int d0;
    public final float e0;
    public final float f0;
    public boolean g0;
    public final nb0 h;
    public final if2 h0;
    public final bf2 i;
    public ct0 i0;
    public df2 j;
    public final at0 j0;
    public final i30 k;
    public final gf2 k0;
    public final rz l;
    public ye2 l0;
    public final qs2 m;
    public ArrayList m0;
    public boolean n;
    public boolean n0;
    public final Rect o;
    public boolean o0;
    public final Rect p;
    public final me2 p0;
    public final RectF q;
    public boolean q0;
    public ne2 r;
    public lf2 r0;
    public ve2 s;
    public final int[] s0;
    public final ArrayList t;
    public pr1 t0;
    public final ArrayList u;
    public final int[] u0;
    public final ArrayList v;
    public final int[] v0;
    public nh0 w;
    public final int[] w0;
    public boolean x;
    public final ArrayList x0;
    public boolean y;
    public final a5 y0;
    public boolean z;
    public boolean z0;

    static {
        Class cls = Integer.TYPE;
        E0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        F0 = new le2(0);
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, ai.workbuddy.mobile.R.attr.recyclerViewStyle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v2 */
    public RecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        float a;
        char c;
        boolean z;
        char c2;
        TypedArray typedArray;
        int i2;
        Constructor constructor;
        Object[] objArr;
        this.h = new nb0(this);
        this.i = new bf2(this);
        this.m = new qs2(8);
        this.o = new Rect();
        this.p = new Rect();
        this.q = new RectF();
        this.t = new ArrayList();
        this.u = new ArrayList();
        this.v = new ArrayList();
        this.A = 0;
        this.G = false;
        this.H = false;
        this.I = 0;
        this.J = 0;
        this.K = new qe2();
        h20 h20Var = new h20();
        h20Var.a = null;
        h20Var.b = new ArrayList();
        h20Var.c = 120L;
        h20Var.d = 120L;
        h20Var.e = 250L;
        h20Var.f = 250L;
        h20Var.g = true;
        h20Var.h = new ArrayList();
        h20Var.i = new ArrayList();
        h20Var.j = new ArrayList();
        h20Var.k = new ArrayList();
        h20Var.l = new ArrayList();
        h20Var.m = new ArrayList();
        h20Var.n = new ArrayList();
        h20Var.o = new ArrayList();
        h20Var.p = new ArrayList();
        h20Var.q = new ArrayList();
        h20Var.r = new ArrayList();
        this.P = h20Var;
        this.Q = 0;
        this.R = -1;
        this.e0 = Float.MIN_VALUE;
        this.f0 = Float.MIN_VALUE;
        this.g0 = true;
        this.h0 = new if2(this);
        this.j0 = new at0();
        gf2 gf2Var = new gf2();
        gf2Var.a = -1;
        gf2Var.b = 0;
        gf2Var.c = 0;
        gf2Var.d = 1;
        gf2Var.e = 0;
        gf2Var.f = false;
        gf2Var.g = false;
        gf2Var.h = false;
        gf2Var.i = false;
        gf2Var.j = false;
        gf2Var.k = false;
        this.k0 = gf2Var;
        this.n0 = false;
        this.o0 = false;
        me2 me2Var = new me2(this);
        this.p0 = me2Var;
        this.q0 = false;
        this.s0 = new int[2];
        this.u0 = new int[2];
        this.v0 = new int[2];
        this.w0 = new int[2];
        this.x0 = new ArrayList();
        this.y0 = new a5(18, this);
        this.A0 = 0;
        this.B0 = 0;
        this.C0 = new me2(this);
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.a0 = viewConfiguration.getScaledTouchSlop();
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            Method method = uc3.a;
            a = jm1.b(viewConfiguration);
        } else {
            a = uc3.a(viewConfiguration, context);
        }
        this.e0 = a;
        this.f0 = i3 >= 26 ? jm1.c(viewConfiguration) : uc3.a(viewConfiguration, context);
        this.c0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.d0 = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.P.a = me2Var;
        this.k = new i30(new me2(this));
        this.l = new rz(new me2(this));
        WeakHashMap weakHashMap = tc3.a;
        if ((i3 >= 26 ? nc3.a(this) : 0) == 0 && i3 >= 26) {
            nc3.b(this, 8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.F = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new lf2(this));
        int[] iArr = y32.a;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        tc3.o(this, context, iArr, attributeSet, obtainStyledAttributes, i, 0);
        String string = obtainStyledAttributes.getString(8);
        if (obtainStyledAttributes.getInt(2, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.n = obtainStyledAttributes.getBoolean(1, true);
        if (obtainStyledAttributes.getBoolean(3, false)) {
            StateListDrawable stateListDrawable = (StateListDrawable) obtainStyledAttributes.getDrawable(6);
            Drawable drawable = obtainStyledAttributes.getDrawable(7);
            StateListDrawable stateListDrawable2 = (StateListDrawable) obtainStyledAttributes.getDrawable(4);
            Drawable drawable2 = obtainStyledAttributes.getDrawable(5);
            if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
                ya.i("Trying to set fast scroller without both required drawables.".concat(y()));
                throw null;
            }
            Resources resources = getContext().getResources();
            c = 3;
            c2 = 2;
            z = 1;
            typedArray = obtainStyledAttributes;
            i2 = 4;
            new nh0(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(ai.workbuddy.mobile.R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(ai.workbuddy.mobile.R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(ai.workbuddy.mobile.R.dimen.fastscroll_margin));
        } else {
            c = 3;
            z = 1;
            c2 = 2;
            typedArray = obtainStyledAttributes;
            i2 = 4;
        }
        typedArray.recycle();
        if (string != null) {
            String trim = string.trim();
            if (!trim.isEmpty()) {
                if (trim.charAt(0) == '.') {
                    trim = context.getPackageName() + trim;
                } else if (!trim.contains(".")) {
                    trim = RecyclerView.class.getPackage().getName() + '.' + trim;
                }
                String str = trim;
                try {
                    Class asSubclass = Class.forName(str, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(ve2.class);
                    try {
                        constructor = asSubclass.getConstructor(E0);
                        objArr = new Object[i2];
                        objArr[0] = context;
                        objArr[z] = attributeSet;
                        objArr[c2] = Integer.valueOf(i);
                        objArr[c] = 0;
                    } catch (NoSuchMethodException e) {
                        try {
                            constructor = asSubclass.getConstructor(null);
                            objArr = null;
                        } catch (NoSuchMethodException e2) {
                            e2.initCause(e);
                            throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + str, e2);
                        }
                    }
                    constructor.setAccessible(z);
                    setLayoutManager((ve2) constructor.newInstance(objArr));
                } catch (ClassCastException e3) {
                    w82.e(attributeSet.getPositionDescription(), ": Class is not a LayoutManager ", str, e3);
                    throw null;
                } catch (ClassNotFoundException e4) {
                    w82.e(attributeSet.getPositionDescription(), ": Unable to find LayoutManager ", str, e4);
                    throw null;
                } catch (IllegalAccessException e5) {
                    w82.e(attributeSet.getPositionDescription(), ": Cannot access non-public constructor ", str, e5);
                    throw null;
                } catch (InstantiationException e6) {
                    w82.e(attributeSet.getPositionDescription(), ": Could not instantiate the LayoutManager: ", str, e6);
                    throw null;
                } catch (InvocationTargetException e7) {
                    w82.e(attributeSet.getPositionDescription(), ": Could not instantiate the LayoutManager: ", str, e7);
                    throw null;
                }
            }
        }
        int[] iArr2 = D0;
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i, 0);
        tc3.o(this, context, iArr2, attributeSet, obtainStyledAttributes2, i, 0);
        boolean z2 = obtainStyledAttributes2.getBoolean(0, true);
        obtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z2);
    }

    public static RecyclerView D(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView D = D(viewGroup.getChildAt(i));
            if (D != null) {
                return D;
            }
        }
        return null;
    }

    public static jf2 I(View view) {
        if (view == null) {
            return null;
        }
        return ((we2) view.getLayoutParams()).a;
    }

    private pr1 getScrollingChildHelper() {
        if (this.t0 == null) {
            this.t0 = new pr1(this);
        }
        return this.t0;
    }

    public static void j(jf2 jf2Var) {
        WeakReference weakReference = jf2Var.b;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            while (view != null) {
                if (view == jf2Var.a) {
                    return;
                }
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            jf2Var.b = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View A(android.view.View r3) {
        /*
            r2 = this;
            android.view.ViewParent r0 = r3.getParent()
        L4:
            if (r0 == 0) goto L14
            if (r0 == r2) goto L14
            boolean r1 = r0 instanceof android.view.View
            if (r1 == 0) goto L14
            r3 = r0
            android.view.View r3 = (android.view.View) r3
            android.view.ViewParent r0 = r3.getParent()
            goto L4
        L14:
            if (r0 != r2) goto L17
            return r3
        L17:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.A(android.view.View):android.view.View");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0061 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean B(android.view.MotionEvent r12) {
        /*
            r11 = this;
            int r0 = r12.getAction()
            java.util.ArrayList r1 = r11.v
            int r2 = r1.size()
            r3 = 0
            r4 = r3
        Lc:
            if (r4 >= r2) goto L64
            java.lang.Object r5 = r1.get(r4)
            nh0 r5 = (defpackage.nh0) r5
            int r6 = r5.v
            r7 = 1
            r8 = 2
            if (r6 != r7) goto L59
            float r6 = r12.getX()
            float r9 = r12.getY()
            boolean r6 = r5.d(r6, r9)
            float r9 = r12.getX()
            float r10 = r12.getY()
            boolean r9 = r5.c(r9, r10)
            int r10 = r12.getAction()
            if (r10 != 0) goto L61
            if (r6 != 0) goto L3c
            if (r9 == 0) goto L61
        L3c:
            if (r9 == 0) goto L49
            r5.w = r7
            float r6 = r12.getX()
            int r6 = (int) r6
            float r6 = (float) r6
            r5.p = r6
            goto L55
        L49:
            if (r6 == 0) goto L55
            r5.w = r8
            float r6 = r12.getY()
            int r6 = (int) r6
            float r6 = (float) r6
            r5.m = r6
        L55:
            r5.f(r8)
            goto L5b
        L59:
            if (r6 != r8) goto L61
        L5b:
            r6 = 3
            if (r0 == r6) goto L61
            r11.w = r5
            return r7
        L61:
            int r4 = r4 + 1
            goto Lc
        L64:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.B(android.view.MotionEvent):boolean");
    }

    public final void C(int[] iArr) {
        rz rzVar = this.l;
        int B = rzVar.B();
        if (B == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < B; i3++) {
            jf2 I = I(rzVar.A(i3));
            if (!I.o()) {
                int b = I.b();
                if (b < i) {
                    i = b;
                }
                if (b > i2) {
                    i2 = b;
                }
            }
        }
        iArr[0] = i;
        iArr[1] = i2;
    }

    public final jf2 E(int i) {
        jf2 jf2Var = null;
        if (this.G) {
            return null;
        }
        rz rzVar = this.l;
        int K = rzVar.K();
        for (int i2 = 0; i2 < K; i2++) {
            jf2 I = I(rzVar.J(i2));
            if (I != null && !I.h() && F(I) == i) {
                if (!((ArrayList) rzVar.k).contains(I.a)) {
                    return I;
                }
                jf2Var = I;
            }
        }
        return jf2Var;
    }

    public final int F(jf2 jf2Var) {
        if ((jf2Var.j & 524) == 0 && jf2Var.e()) {
            int i = jf2Var.c;
            ArrayList arrayList = (ArrayList) this.k.b;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                r3 r3Var = (r3) arrayList.get(i2);
                int i3 = r3Var.a;
                if (i3 != 1) {
                    if (i3 == 2) {
                        int i4 = r3Var.b;
                        if (i4 <= i) {
                            int i5 = r3Var.c;
                            if (i4 + i5 <= i) {
                                i -= i5;
                            }
                        } else {
                            continue;
                        }
                    } else if (i3 == 8) {
                        int i6 = r3Var.b;
                        if (i6 == i) {
                            i = r3Var.c;
                        } else {
                            if (i6 < i) {
                                i--;
                            }
                            if (r3Var.c <= i) {
                                i++;
                            }
                        }
                    }
                } else if (r3Var.b <= i) {
                    i += r3Var.c;
                }
            }
            return i;
        }
        return -1;
    }

    public final long G(jf2 jf2Var) {
        return this.r.b ? jf2Var.e : jf2Var.c;
    }

    public final jf2 H(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return I(view);
        }
        ya.m("View ", view, " is not a direct child of ", this);
        return null;
    }

    public final Rect J(View view) {
        we2 we2Var = (we2) view.getLayoutParams();
        boolean z = we2Var.c;
        Rect rect = we2Var.b;
        if (!z || (this.k0.g && (we2Var.a.k() || we2Var.a.f()))) {
            return rect;
        }
        rect.set(0, 0, 0, 0);
        ArrayList arrayList = this.u;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Rect rect2 = this.o;
            rect2.set(0, 0, 0, 0);
            ((se2) arrayList.get(i)).getClass();
            ((we2) view.getLayoutParams()).a.getClass();
            rect2.set(0, 0, 0, 0);
            rect.left += rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        we2Var.c = false;
        return rect;
    }

    public final boolean K() {
        return !this.z || this.G || this.k.i();
    }

    public final boolean L() {
        return this.I > 0;
    }

    public final void M(int i) {
        if (this.s == null) {
            return;
        }
        setScrollState(2);
        this.s.o0(i);
        awakenScrollBars();
    }

    public final void N() {
        rz rzVar = this.l;
        int K = rzVar.K();
        for (int i = 0; i < K; i++) {
            ((we2) rzVar.J(i).getLayoutParams()).c = true;
        }
        ArrayList arrayList = this.i.c;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            we2 we2Var = (we2) ((jf2) arrayList.get(i2)).a.getLayoutParams();
            if (we2Var != null) {
                we2Var.c = true;
            }
        }
    }

    public final void O(int i, int i2, boolean z) {
        int i3 = i + i2;
        rz rzVar = this.l;
        int K = rzVar.K();
        for (int i4 = 0; i4 < K; i4++) {
            jf2 I = I(rzVar.J(i4));
            if (I != null && !I.o()) {
                int i5 = I.c;
                gf2 gf2Var = this.k0;
                if (i5 >= i3) {
                    I.l(-i2, z);
                    gf2Var.f = true;
                } else if (i5 >= i) {
                    I.a(8);
                    I.l(-i2, z);
                    I.c = i - 1;
                    gf2Var.f = true;
                }
            }
        }
        bf2 bf2Var = this.i;
        ArrayList arrayList = bf2Var.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            jf2 jf2Var = (jf2) arrayList.get(size);
            if (jf2Var != null) {
                int i6 = jf2Var.c;
                if (i6 >= i3) {
                    jf2Var.l(-i2, z);
                } else if (i6 >= i) {
                    jf2Var.a(8);
                    bf2Var.f(size);
                }
            }
        }
        requestLayout();
    }

    public final void P() {
        this.I++;
    }

    public final void Q(boolean z) {
        int i;
        AccessibilityManager accessibilityManager;
        int i2 = this.I - 1;
        this.I = i2;
        if (i2 < 1) {
            this.I = 0;
            if (z) {
                int i3 = this.E;
                this.E = 0;
                if (i3 != 0 && (accessibilityManager = this.F) != null && accessibilityManager.isEnabled()) {
                    AccessibilityEvent obtain = AccessibilityEvent.obtain();
                    obtain.setEventType(2048);
                    obtain.setContentChangeTypes(i3);
                    sendAccessibilityEventUnchecked(obtain);
                }
                ArrayList arrayList = this.x0;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    jf2 jf2Var = (jf2) arrayList.get(size);
                    if (jf2Var.a.getParent() == this && !jf2Var.o() && (i = jf2Var.q) != -1) {
                        View view = jf2Var.a;
                        WeakHashMap weakHashMap = tc3.a;
                        view.setImportantForAccessibility(i);
                        jf2Var.q = -1;
                    }
                }
                arrayList.clear();
            }
        }
    }

    public final void R(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.R) {
            int i = actionIndex == 0 ? 1 : 0;
            this.R = motionEvent.getPointerId(i);
            int x = (int) (motionEvent.getX(i) + 0.5f);
            this.V = x;
            this.T = x;
            int y = (int) (motionEvent.getY(i) + 0.5f);
            this.W = y;
            this.U = y;
        }
    }

    public final void S() {
        if (this.q0 || !this.x) {
            return;
        }
        WeakHashMap weakHashMap = tc3.a;
        postOnAnimation(this.y0);
        this.q0 = true;
    }

    public final void T(jf2 jf2Var, uc ucVar) {
        jf2Var.j &= -8193;
        boolean z = this.k0.h;
        qs2 qs2Var = this.m;
        if (z && jf2Var.k() && !jf2Var.h() && !jf2Var.o()) {
            ((ti1) qs2Var.i).d(G(jf2Var), jf2Var);
        }
        cs2 cs2Var = (cs2) qs2Var.h;
        dd3 dd3Var = (dd3) cs2Var.get(jf2Var);
        if (dd3Var == null) {
            dd3Var = dd3.a();
            cs2Var.put(jf2Var, dd3Var);
        }
        dd3Var.b = ucVar;
        dd3Var.a |= 4;
    }

    public final void U(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.o;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof we2) {
            we2 we2Var = (we2) layoutParams;
            if (!we2Var.c) {
                Rect rect2 = we2Var.b;
                rect.left -= rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        this.s.l0(this, view, this.o, !this.z, view2 == null);
    }

    public final void V() {
        VelocityTracker velocityTracker = this.S;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean z = false;
        c0(0);
        EdgeEffect edgeEffect = this.L;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z = this.L.isFinished();
        }
        EdgeEffect edgeEffect2 = this.M;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z |= this.M.isFinished();
        }
        EdgeEffect edgeEffect3 = this.N;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z |= this.N.isFinished();
        }
        EdgeEffect edgeEffect4 = this.O;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z |= this.O.isFinished();
        }
        if (z) {
            WeakHashMap weakHashMap = tc3.a;
            postInvalidateOnAnimation();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean W(int r18, int r19, android.view.MotionEvent r20, int r21) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.W(int, int, android.view.MotionEvent, int):boolean");
    }

    public final void X(int i, int i2, int[] iArr) {
        jf2 jf2Var;
        a0();
        P();
        int i3 = s43.a;
        Trace.beginSection("RV Scroll");
        gf2 gf2Var = this.k0;
        z(gf2Var);
        bf2 bf2Var = this.i;
        int n0 = i != 0 ? this.s.n0(i, bf2Var, gf2Var) : 0;
        int p0 = i2 != 0 ? this.s.p0(i2, bf2Var, gf2Var) : 0;
        Trace.endSection();
        rz rzVar = this.l;
        int B = rzVar.B();
        for (int i4 = 0; i4 < B; i4++) {
            View A = rzVar.A(i4);
            jf2 H = H(A);
            if (H != null && (jf2Var = H.i) != null) {
                View view = jf2Var.a;
                int left = A.getLeft();
                int top = A.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        Q(true);
        b0(false);
        if (iArr != null) {
            iArr[0] = n0;
            iArr[1] = p0;
        }
    }

    public final void Y(int i) {
        bg1 bg1Var;
        if (this.C) {
            return;
        }
        setScrollState(0);
        if2 if2Var = this.h0;
        if2Var.n.removeCallbacks(if2Var);
        if2Var.j.abortAnimation();
        ve2 ve2Var = this.s;
        if (ve2Var != null && (bg1Var = ve2Var.e) != null) {
            bg1Var.i();
        }
        ve2 ve2Var2 = this.s;
        if (ve2Var2 == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            ve2Var2.o0(i);
            awakenScrollBars();
        }
    }

    public final void Z(int i, int i2, boolean z) {
        ve2 ve2Var = this.s;
        if (ve2Var == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.C) {
            return;
        }
        if (!ve2Var.d()) {
            i = 0;
        }
        if (!this.s.e()) {
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        if (z) {
            int i3 = i != 0 ? 1 : 0;
            if (i2 != 0) {
                i3 |= 2;
            }
            getScrollingChildHelper().g(i3, 1);
        }
        this.h0.b(i, i2, Integer.MIN_VALUE, null);
    }

    public final void a0() {
        int i = this.A + 1;
        this.A = i;
        if (i != 1 || this.C) {
            return;
        }
        this.B = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        ve2 ve2Var = this.s;
        if (ve2Var != null) {
            ve2Var.getClass();
        }
        super.addFocusables(arrayList, i, i2);
    }

    public final void b0(boolean z) {
        if (this.A < 1) {
            this.A = 1;
        }
        if (!z && !this.C) {
            this.B = false;
        }
        if (this.A == 1) {
            if (z && this.B && !this.C && this.s != null && this.r != null) {
                o();
            }
            if (!this.C) {
                this.B = false;
            }
        }
        this.A--;
    }

    public final void c0(int i) {
        getScrollingChildHelper().h(i);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof we2) && this.s.f((we2) layoutParams);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        ve2 ve2Var = this.s;
        if (ve2Var != null && ve2Var.d()) {
            return this.s.j(this.k0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        ve2 ve2Var = this.s;
        if (ve2Var != null && ve2Var.d()) {
            return this.s.k(this.k0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        ve2 ve2Var = this.s;
        if (ve2Var != null && ve2Var.d()) {
            return this.s.l(this.k0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        ve2 ve2Var = this.s;
        if (ve2Var != null && ve2Var.e()) {
            return this.s.m(this.k0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        ve2 ve2Var = this.s;
        if (ve2Var != null && ve2Var.e()) {
            return this.s.n(this.k0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        ve2 ve2Var = this.s;
        if (ve2Var != null && ve2Var.e()) {
            return this.s.o(this.k0);
        }
        return 0;
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        return getScrollingChildHelper().a(f, f2, z);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f, float f2) {
        return getScrollingChildHelper().b(f, f2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i, i2, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return getScrollingChildHelper().d(i, i2, i3, i4, iArr, 0, null);
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z;
        super.draw(canvas);
        ArrayList arrayList = this.u;
        int size = arrayList.size();
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            ((se2) arrayList.get(i)).b(canvas, this);
        }
        EdgeEffect edgeEffect = this.L;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z = false;
        } else {
            int save = canvas.save();
            int paddingBottom = this.n ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.L;
            z = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect3 = this.M;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int save2 = canvas.save();
            if (this.n) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.M;
            z |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(save2);
        }
        EdgeEffect edgeEffect5 = this.N;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int save3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.n ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.N;
            z |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(save3);
        }
        EdgeEffect edgeEffect7 = this.O;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int save4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.n) {
                canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.O;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z2 = true;
            }
            z |= z2;
            canvas.restoreToCount(save4);
        }
        if ((z || this.P == null || arrayList.size() <= 0 || !this.P.f()) ? z : true) {
            WeakHashMap weakHashMap = tc3.a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public final void f(jf2 jf2Var) {
        View view = jf2Var.a;
        boolean z = view.getParent() == this;
        this.i.k(H(view));
        boolean j = jf2Var.j();
        rz rzVar = this.l;
        if (j) {
            rzVar.q(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z) {
            rzVar.p(-1, view, true);
            return;
        }
        int indexOfChild = ((me2) rzVar.i).a.indexOfChild(view);
        if (indexOfChild < 0) {
            w82.o("view is not a child, cannot hide ", view);
        } else {
            ((ip) rzVar.j).i(indexOfChild);
            rzVar.M(view);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0196, code lost:
    
        if ((r5 * r6) >= 0) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0162, code lost:
    
        if (r16 > 0) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0180, code lost:
    
        if (r5 > 0) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0183, code lost:
    
        if (r16 < 0) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0186, code lost:
    
        if (r5 < 0) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x018e, code lost:
    
        if ((r5 * r6) <= 0) goto L136;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00cc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0154  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View focusSearch(android.view.View r18, int r19) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.focusSearch(android.view.View, int):android.view.View");
    }

    public final void g(se2 se2Var) {
        ve2 ve2Var = this.s;
        if (ve2Var != null) {
            ve2Var.c("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.u;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        arrayList.add(se2Var);
        N();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        ve2 ve2Var = this.s;
        if (ve2Var != null) {
            return ve2Var.r();
        }
        w82.r("RecyclerView has no LayoutManager".concat(y()));
        return null;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        ve2 ve2Var = this.s;
        if (ve2Var != null) {
            return ve2Var.s(getContext(), attributeSet);
        }
        w82.r("RecyclerView has no LayoutManager".concat(y()));
        return null;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        ve2 ve2Var = this.s;
        if (ve2Var != null) {
            return ve2Var.t(layoutParams);
        }
        w82.r("RecyclerView has no LayoutManager".concat(y()));
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public ne2 getAdapter() {
        return this.r;
    }

    @Override // android.view.View
    public int getBaseline() {
        ve2 ve2Var = this.s;
        if (ve2Var == null) {
            return super.getBaseline();
        }
        ve2Var.getClass();
        return -1;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        return super.getChildDrawingOrder(i, i2);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.n;
    }

    public lf2 getCompatAccessibilityDelegate() {
        return this.r0;
    }

    public qe2 getEdgeEffectFactory() {
        return this.K;
    }

    public re2 getItemAnimator() {
        return this.P;
    }

    public int getItemDecorationCount() {
        return this.u.size();
    }

    public ve2 getLayoutManager() {
        return this.s;
    }

    public int getMaxFlingVelocity() {
        return this.d0;
    }

    public int getMinFlingVelocity() {
        return this.c0;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public xe2 getOnFlingListener() {
        return this.b0;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.g0;
    }

    public af2 getRecycledViewPool() {
        return this.i.c();
    }

    public int getScrollState() {
        return this.Q;
    }

    public final void h(ye2 ye2Var) {
        if (this.m0 == null) {
            this.m0 = new ArrayList();
        }
        this.m0.add(ye2Var);
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().f(0);
    }

    public final void i(String str) {
        if (!L()) {
            if (this.J > 0) {
                Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(y()));
            }
        } else if (str == null) {
            w82.r("Cannot call this method while RecyclerView is computing a layout or scrolling".concat(y()));
        } else {
            w82.r(str);
        }
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.x;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.C;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().d;
    }

    public final void k() {
        rz rzVar = this.l;
        int K = rzVar.K();
        for (int i = 0; i < K; i++) {
            jf2 I = I(rzVar.J(i));
            if (!I.o()) {
                I.d = -1;
                I.g = -1;
            }
        }
        bf2 bf2Var = this.i;
        ArrayList arrayList = bf2Var.a;
        ArrayList arrayList2 = bf2Var.c;
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            jf2 jf2Var = (jf2) arrayList2.get(i2);
            jf2Var.d = -1;
            jf2Var.g = -1;
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            jf2 jf2Var2 = (jf2) arrayList.get(i3);
            jf2Var2.d = -1;
            jf2Var2.g = -1;
        }
        ArrayList arrayList3 = bf2Var.b;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i4 = 0; i4 < size3; i4++) {
                jf2 jf2Var3 = (jf2) bf2Var.b.get(i4);
                jf2Var3.d = -1;
                jf2Var3.g = -1;
            }
        }
    }

    public final void l(int i, int i2) {
        boolean z;
        EdgeEffect edgeEffect = this.L;
        if (edgeEffect == null || edgeEffect.isFinished() || i <= 0) {
            z = false;
        } else {
            this.L.onRelease();
            z = this.L.isFinished();
        }
        EdgeEffect edgeEffect2 = this.N;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i < 0) {
            this.N.onRelease();
            z |= this.N.isFinished();
        }
        EdgeEffect edgeEffect3 = this.M;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i2 > 0) {
            this.M.onRelease();
            z |= this.M.isFinished();
        }
        EdgeEffect edgeEffect4 = this.O;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i2 < 0) {
            this.O.onRelease();
            z |= this.O.isFinished();
        }
        if (z) {
            WeakHashMap weakHashMap = tc3.a;
            postInvalidateOnAnimation();
        }
    }

    public final void m() {
        if (!this.z || this.G) {
            int i = s43.a;
            Trace.beginSection("RV FullInvalidate");
            o();
            Trace.endSection();
            return;
        }
        i30 i30Var = this.k;
        if (i30Var.i()) {
            i30Var.getClass();
            if (i30Var.i()) {
                int i2 = s43.a;
                Trace.beginSection("RV FullInvalidate");
                o();
                Trace.endSection();
            }
        }
    }

    public final void n(int i, int i2) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap weakHashMap = tc3.a;
        setMeasuredDimension(ve2.g(i, paddingRight, getMinimumWidth()), ve2.g(i2, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:154:0x0354, code lost:
    
        if (((java.util.ArrayList) r7.k).contains(getFocusedChild()) == false) goto L223;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x03f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o() {
        /*
            Method dump skipped, instructions count: 1045
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.o():void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x005a, code lost:
    
        if (r1 >= 30.0f) goto L20;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAttachedToWindow() {
        /*
            r5 = this;
            super.onAttachedToWindow()
            r0 = 0
            r5.I = r0
            r1 = 1
            r5.x = r1
            boolean r2 = r5.z
            if (r2 == 0) goto L15
            boolean r2 = r5.isLayoutRequested()
            if (r2 != 0) goto L15
            r2 = r1
            goto L16
        L15:
            r2 = r0
        L16:
            r5.z = r2
            ve2 r2 = r5.s
            if (r2 == 0) goto L21
            r2.g = r1
            r2.R(r5)
        L21:
            r5.q0 = r0
            java.lang.ThreadLocal r0 = defpackage.ct0.l
            java.lang.Object r1 = r0.get()
            ct0 r1 = (defpackage.ct0) r1
            r5.i0 = r1
            if (r1 != 0) goto L6b
            ct0 r1 = new ct0
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.h = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.k = r2
            r5.i0 = r1
            java.util.WeakHashMap r1 = defpackage.tc3.a
            android.view.Display r1 = r5.getDisplay()
            boolean r2 = r5.isInEditMode()
            if (r2 != 0) goto L5d
            if (r1 == 0) goto L5d
            float r1 = r1.getRefreshRate()
            r2 = 1106247680(0x41f00000, float:30.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 < 0) goto L5d
            goto L5f
        L5d:
            r1 = 1114636288(0x42700000, float:60.0)
        L5f:
            ct0 r2 = r5.i0
            r3 = 1315859240(0x4e6e6b28, float:1.0E9)
            float r3 = r3 / r1
            long r3 = (long) r3
            r2.j = r3
            r0.set(r2)
        L6b:
            ct0 r0 = r5.i0
            java.util.ArrayList r0 = r0.h
            r0.add(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onAttachedToWindow():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        bg1 bg1Var;
        super.onDetachedFromWindow();
        re2 re2Var = this.P;
        if (re2Var != null) {
            re2Var.e();
        }
        setScrollState(0);
        if2 if2Var = this.h0;
        if2Var.n.removeCallbacks(if2Var);
        if2Var.j.abortAnimation();
        ve2 ve2Var = this.s;
        if (ve2Var != null && (bg1Var = ve2Var.e) != null) {
            bg1Var.i();
        }
        this.x = false;
        ve2 ve2Var2 = this.s;
        if (ve2Var2 != null) {
            ve2Var2.g = false;
            ve2Var2.S(this);
        }
        this.x0.clear();
        removeCallbacks(this.y0);
        this.m.getClass();
        while (dd3.d.b() != null) {
        }
        ct0 ct0Var = this.i0;
        if (ct0Var != null) {
            ct0Var.h.remove(this);
            this.i0 = null;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.u;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((se2) arrayList.get(i)).a(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0082  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onGenericMotionEvent(android.view.MotionEvent r14) {
        /*
            Method dump skipped, instructions count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (!this.C) {
            this.w = null;
            if (B(motionEvent)) {
                V();
                setScrollState(0);
                return true;
            }
            ve2 ve2Var = this.s;
            if (ve2Var != null) {
                boolean d = ve2Var.d();
                boolean e = this.s.e();
                if (this.S == null) {
                    this.S = VelocityTracker.obtain();
                }
                this.S.addMovement(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                if (actionMasked == 0) {
                    if (this.D) {
                        this.D = false;
                    }
                    this.R = motionEvent.getPointerId(0);
                    int x = (int) (motionEvent.getX() + 0.5f);
                    this.V = x;
                    this.T = x;
                    int y = (int) (motionEvent.getY() + 0.5f);
                    this.W = y;
                    this.U = y;
                    if (this.Q == 2) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        setScrollState(1);
                        c0(1);
                    }
                    int[] iArr = this.v0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    int i = d;
                    if (e) {
                        i = (d ? 1 : 0) | 2;
                    }
                    getScrollingChildHelper().g(i, 0);
                } else if (actionMasked == 1) {
                    this.S.clear();
                    c0(0);
                } else if (actionMasked == 2) {
                    int findPointerIndex = motionEvent.findPointerIndex(this.R);
                    if (findPointerIndex < 0) {
                        Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.R + " not found. Did any MotionEvents get skipped?");
                        return false;
                    }
                    int x2 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
                    int y2 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
                    if (this.Q != 1) {
                        int i2 = x2 - this.T;
                        int i3 = y2 - this.U;
                        if (d == 0 || Math.abs(i2) <= this.a0) {
                            z = false;
                        } else {
                            this.V = x2;
                            z = true;
                        }
                        if (e && Math.abs(i3) > this.a0) {
                            this.W = y2;
                            z = true;
                        }
                        if (z) {
                            setScrollState(1);
                        }
                    }
                } else if (actionMasked == 3) {
                    V();
                    setScrollState(0);
                } else if (actionMasked == 5) {
                    this.R = motionEvent.getPointerId(actionIndex);
                    int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                    this.V = x3;
                    this.T = x3;
                    int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                    this.W = y3;
                    this.U = y3;
                } else if (actionMasked == 6) {
                    R(motionEvent);
                }
                if (this.Q == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = s43.a;
        Trace.beginSection("RV OnLayout");
        o();
        Trace.endSection();
        this.z = true;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ve2 ve2Var = this.s;
        if (ve2Var == null) {
            n(i, i2);
            return;
        }
        boolean L = ve2Var.L();
        boolean z = false;
        gf2 gf2Var = this.k0;
        if (!L) {
            if (this.y) {
                this.s.b.n(i, i2);
                return;
            }
            if (gf2Var.k) {
                setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
                return;
            }
            ne2 ne2Var = this.r;
            if (ne2Var != null) {
                gf2Var.e = ne2Var.a();
            } else {
                gf2Var.e = 0;
            }
            a0();
            this.s.b.n(i, i2);
            b0(false);
            gf2Var.g = false;
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        this.s.b.n(i, i2);
        if (mode == 1073741824 && mode2 == 1073741824) {
            z = true;
        }
        this.z0 = z;
        if (z || this.r == null) {
            return;
        }
        if (gf2Var.d == 1) {
            p();
        }
        this.s.r0(i, i2);
        gf2Var.i = true;
        q();
        this.s.t0(i, i2);
        if (this.s.w0()) {
            this.s.r0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
            gf2Var.i = true;
            q();
            this.s.t0(i, i2);
        }
        this.A0 = getMeasuredWidth();
        this.B0 = getMeasuredHeight();
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (L()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof df2)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        df2 df2Var = (df2) parcelable;
        this.j = df2Var;
        super.onRestoreInstanceState(df2Var.h);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        df2 df2Var = new df2(super.onSaveInstanceState());
        df2 df2Var2 = this.j;
        if (df2Var2 != null) {
            df2Var.j = df2Var2.j;
            return df2Var;
        }
        ve2 ve2Var = this.s;
        if (ve2Var != null) {
            df2Var.j = ve2Var.f0();
            return df2Var;
        }
        df2Var.j = null;
        return df2Var;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        this.O = null;
        this.M = null;
        this.N = null;
        this.L = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:197:0x0402, code lost:
    
        if (r2 < r5) goto L196;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x020d  */
    /* JADX WARN: Type inference failed for: r9v24, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v26 */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r31) {
        /*
            Method dump skipped, instructions count: 1189
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:355:0x03ec A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:359:0x03cf A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x023f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x019e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p() {
        /*
            Method dump skipped, instructions count: 1363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.p():void");
    }

    public final void q() {
        a0();
        P();
        gf2 gf2Var = this.k0;
        gf2Var.a(6);
        this.k.e();
        gf2Var.e = this.r.a();
        gf2Var.c = 0;
        if (this.j != null) {
            ne2 ne2Var = this.r;
            int x = st2.x(ne2Var.c);
            if (x == 1 ? ne2Var.a() > 0 : x != 2) {
                Parcelable parcelable = this.j.j;
                if (parcelable != null) {
                    this.s.e0(parcelable);
                }
                this.j = null;
            }
        }
        gf2Var.g = false;
        this.s.c0(this.i, gf2Var);
        gf2Var.f = false;
        gf2Var.j = gf2Var.j && this.P != null;
        gf2Var.d = 4;
        Q(true);
        b0(false);
    }

    public final boolean r(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i, i2, i3, iArr, iArr2);
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z) {
        jf2 I = I(view);
        if (I != null) {
            if (I.j()) {
                I.j &= -257;
            } else if (!I.o()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + I + y());
            }
        }
        view.clearAnimation();
        I(view);
        super.removeDetachedView(view, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        bg1 bg1Var = this.s.e;
        if ((bg1Var == null || !bg1Var.e) && !L() && view2 != null) {
            U(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        return this.s.l0(this, view, rect, z, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        ArrayList arrayList = this.v;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((nh0) arrayList.get(i)).getClass();
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.A != 0 || this.C) {
            this.B = true;
        } else {
            super.requestLayout();
        }
    }

    public final void s(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        getScrollingChildHelper().d(i, i2, i3, i4, iArr, i5, iArr2);
    }

    @Override // android.view.View
    public final void scrollBy(int i, int i2) {
        ve2 ve2Var = this.s;
        if (ve2Var == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.C) {
            return;
        }
        boolean d = ve2Var.d();
        boolean e = this.s.e();
        if (d || e) {
            if (!d) {
                i = 0;
            }
            if (!e) {
                i2 = 0;
            }
            W(i, i2, null, 0);
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (!L()) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        } else {
            int contentChangeTypes = accessibilityEvent != null ? accessibilityEvent.getContentChangeTypes() : 0;
            this.E |= contentChangeTypes != 0 ? contentChangeTypes : 0;
        }
    }

    public void setAccessibilityDelegateCompat(lf2 lf2Var) {
        this.r0 = lf2Var;
        tc3.p(this, lf2Var);
    }

    public void setAdapter(ne2 ne2Var) {
        setLayoutFrozen(false);
        ne2 ne2Var2 = this.r;
        nb0 nb0Var = this.h;
        if (ne2Var2 != null) {
            ne2Var2.a.unregisterObserver(nb0Var);
            this.r.getClass();
        }
        re2 re2Var = this.P;
        if (re2Var != null) {
            re2Var.e();
        }
        ve2 ve2Var = this.s;
        bf2 bf2Var = this.i;
        if (ve2Var != null) {
            ve2Var.h0(bf2Var);
            this.s.i0(bf2Var);
        }
        bf2Var.a.clear();
        bf2Var.e();
        i30 i30Var = this.k;
        i30Var.n((ArrayList) i30Var.b);
        i30Var.n((ArrayList) i30Var.c);
        ne2 ne2Var3 = this.r;
        this.r = ne2Var;
        if (ne2Var != null) {
            ne2Var.a.registerObserver(nb0Var);
        }
        ve2 ve2Var2 = this.s;
        if (ve2Var2 != null) {
            ve2Var2.Q();
        }
        ne2 ne2Var4 = this.r;
        bf2Var.a.clear();
        bf2Var.e();
        af2 c = bf2Var.c();
        if (ne2Var3 != null) {
            c.b--;
        }
        if (c.b == 0) {
            SparseArray sparseArray = c.a;
            for (int i = 0; i < sparseArray.size(); i++) {
                ((ze2) sparseArray.valueAt(i)).a.clear();
            }
        }
        if (ne2Var4 != null) {
            c.b++;
        }
        this.k0.f = true;
        this.H |= false;
        this.G = true;
        rz rzVar = this.l;
        int K = rzVar.K();
        for (int i2 = 0; i2 < K; i2++) {
            jf2 I = I(rzVar.J(i2));
            if (I != null && !I.o()) {
                I.a(6);
            }
        }
        N();
        ArrayList arrayList = bf2Var.c;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            jf2 jf2Var = (jf2) arrayList.get(i3);
            if (jf2Var != null) {
                jf2Var.a(6);
                jf2Var.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
            }
        }
        ne2 ne2Var5 = bf2Var.h.r;
        if (ne2Var5 == null || !ne2Var5.b) {
            bf2Var.e();
        }
        requestLayout();
    }

    public void setChildDrawingOrderCallback(pe2 pe2Var) {
        if (pe2Var == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        if (z != this.n) {
            this.O = null;
            this.M = null;
            this.N = null;
            this.L = null;
        }
        this.n = z;
        super.setClipToPadding(z);
        if (this.z) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(qe2 qe2Var) {
        qe2Var.getClass();
        this.K = qe2Var;
        this.O = null;
        this.M = null;
        this.N = null;
        this.L = null;
    }

    public void setHasFixedSize(boolean z) {
        this.y = z;
    }

    public void setItemAnimator(re2 re2Var) {
        re2 re2Var2 = this.P;
        if (re2Var2 != null) {
            re2Var2.e();
            this.P.a = null;
        }
        this.P = re2Var;
        if (re2Var != null) {
            re2Var.a = this.p0;
        }
    }

    public void setItemViewCacheSize(int i) {
        bf2 bf2Var = this.i;
        bf2Var.e = i;
        bf2Var.l();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z) {
        suppressLayout(z);
    }

    public void setLayoutManager(ve2 ve2Var) {
        RecyclerView recyclerView;
        bg1 bg1Var;
        if (ve2Var == this.s) {
            return;
        }
        setScrollState(0);
        if2 if2Var = this.h0;
        if2Var.n.removeCallbacks(if2Var);
        if2Var.j.abortAnimation();
        ve2 ve2Var2 = this.s;
        if (ve2Var2 != null && (bg1Var = ve2Var2.e) != null) {
            bg1Var.i();
        }
        ve2 ve2Var3 = this.s;
        bf2 bf2Var = this.i;
        if (ve2Var3 != null) {
            re2 re2Var = this.P;
            if (re2Var != null) {
                re2Var.e();
            }
            this.s.h0(bf2Var);
            this.s.i0(bf2Var);
            bf2Var.a.clear();
            bf2Var.e();
            if (this.x) {
                ve2 ve2Var4 = this.s;
                ve2Var4.g = false;
                ve2Var4.S(this);
            }
            this.s.u0(null);
            this.s = null;
        } else {
            bf2Var.a.clear();
            bf2Var.e();
        }
        rz rzVar = this.l;
        ((ip) rzVar.j).h();
        ArrayList arrayList = (ArrayList) rzVar.k;
        int size = arrayList.size() - 1;
        while (true) {
            recyclerView = ((me2) rzVar.i).a;
            if (size < 0) {
                break;
            }
            jf2 I = I((View) arrayList.get(size));
            if (I != null) {
                int i = I.p;
                if (recyclerView.L()) {
                    I.q = i;
                    recyclerView.x0.add(I);
                } else {
                    View view = I.a;
                    WeakHashMap weakHashMap = tc3.a;
                    view.setImportantForAccessibility(i);
                }
                I.p = 0;
            }
            arrayList.remove(size);
            size--;
        }
        int childCount = recyclerView.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = recyclerView.getChildAt(i2);
            I(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
        this.s = ve2Var;
        if (ve2Var != null) {
            if (ve2Var.b != null) {
                StringBuilder sb = new StringBuilder("LayoutManager ");
                sb.append(ve2Var);
                String y = ve2Var.b.y();
                sb.append(" is already attached to a RecyclerView:");
                sb.append(y);
                throw new IllegalArgumentException(sb.toString());
            }
            ve2Var.u0(this);
            if (this.x) {
                ve2 ve2Var5 = this.s;
                ve2Var5.g = true;
                ve2Var5.R(this);
            }
        }
        bf2Var.l();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition == null) {
            super.setLayoutTransition(null);
        } else {
            ya.i("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        pr1 scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.d) {
            ViewGroup viewGroup = scrollingChildHelper.c;
            WeakHashMap weakHashMap = tc3.a;
            viewGroup.stopNestedScroll();
        }
        scrollingChildHelper.d = z;
    }

    public void setOnFlingListener(xe2 xe2Var) {
        this.b0 = xe2Var;
    }

    @Deprecated
    public void setOnScrollListener(ye2 ye2Var) {
        this.l0 = ye2Var;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.g0 = z;
    }

    public void setRecycledViewPool(af2 af2Var) {
        bf2 bf2Var = this.i;
        if (bf2Var.g != null) {
            r0.b--;
        }
        bf2Var.g = af2Var;
        if (af2Var == null || bf2Var.h.getAdapter() == null) {
            return;
        }
        bf2Var.g.b++;
    }

    @Deprecated
    public void setRecyclerListener(cf2 cf2Var) {
    }

    public void setScrollState(int i) {
        bg1 bg1Var;
        if (i == this.Q) {
            return;
        }
        this.Q = i;
        if (i != 2) {
            if2 if2Var = this.h0;
            if2Var.n.removeCallbacks(if2Var);
            if2Var.j.abortAnimation();
            ve2 ve2Var = this.s;
            if (ve2Var != null && (bg1Var = ve2Var.e) != null) {
                bg1Var.i();
            }
        }
        ve2 ve2Var2 = this.s;
        if (ve2Var2 != null) {
            ve2Var2.g0(i);
        }
        ye2 ye2Var = this.l0;
        if (ye2Var != null) {
            ye2Var.a(i);
        }
        ArrayList arrayList = this.m0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((ye2) this.m0.get(size)).a(i);
            }
        }
    }

    public void setScrollingTouchSlop(int i) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i != 0) {
            if (i == 1) {
                this.a0 = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i + "; using default value");
        }
        this.a0 = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(hf2 hf2Var) {
        this.i.getClass();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i) {
        return getScrollingChildHelper().g(i, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        getScrollingChildHelper().h(0);
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z) {
        bg1 bg1Var;
        if (z != this.C) {
            i("Do not suppressLayout in layout or scroll");
            if (!z) {
                this.C = false;
                if (this.B && this.s != null && this.r != null) {
                    requestLayout();
                }
                this.B = false;
                return;
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
            this.C = true;
            this.D = true;
            setScrollState(0);
            if2 if2Var = this.h0;
            if2Var.n.removeCallbacks(if2Var);
            if2Var.j.abortAnimation();
            ve2 ve2Var = this.s;
            if (ve2Var == null || (bg1Var = ve2Var.e) == null) {
                return;
            }
            bg1Var.i();
        }
    }

    public final void t(int i, int i2) {
        this.J++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i, scrollY - i2);
        ye2 ye2Var = this.l0;
        if (ye2Var != null) {
            ye2Var.b(this, i, i2);
        }
        ArrayList arrayList = this.m0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((ye2) this.m0.get(size)).b(this, i, i2);
            }
        }
        this.J--;
    }

    public final void u() {
        if (this.O != null) {
            return;
        }
        this.K.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.O = edgeEffect;
        if (this.n) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final void v() {
        if (this.L != null) {
            return;
        }
        this.K.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.L = edgeEffect;
        if (this.n) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void w() {
        if (this.N != null) {
            return;
        }
        this.K.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.N = edgeEffect;
        if (this.n) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void x() {
        if (this.M != null) {
            return;
        }
        this.K.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.M = edgeEffect;
        if (this.n) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final String y() {
        return " " + super.toString() + ", adapter:" + this.r + ", layout:" + this.s + ", context:" + getContext();
    }

    public final void z(gf2 gf2Var) {
        if (getScrollState() != 2) {
            gf2Var.getClass();
            return;
        }
        OverScroller overScroller = this.h0.j;
        overScroller.getFinalX();
        overScroller.getCurrX();
        gf2Var.getClass();
        overScroller.getFinalY();
        overScroller.getCurrY();
    }
}
