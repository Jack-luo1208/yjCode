package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class rg1 implements xr2 {
    public static final Method H;
    public static final Method I;
    public final Handler C;
    public Rect E;
    public boolean F;
    public final l9 G;
    public final Context h;
    public ListAdapter i;
    public oa0 j;
    public int m;
    public int n;
    public boolean p;
    public boolean q;
    public boolean r;
    public wy u;
    public View v;
    public AdapterView.OnItemClickListener w;
    public AdapterView.OnItemSelectedListener x;
    public final int k = -2;
    public int l = -2;
    public final int o = WorkletsWebSocket.CLOSE_PROTOCOL_ERROR;
    public int s = 0;
    public final int t = Integer.MAX_VALUE;
    public final og1 y = new og1(this, 1);
    public final qg1 z = new qg1(0, this);
    public final pg1 A = new pg1(this);
    public final og1 B = new og1(this, 0);
    public final Rect D = new Rect();

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                H = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                I = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    public rg1(Context context, AttributeSet attributeSet, int i, int i2) {
        int resourceId;
        this.h = context;
        this.C = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b42.o, i, 0);
        this.m = obtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.n = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.p = true;
        }
        obtainStyledAttributes.recycle();
        l9 l9Var = new l9(context, attributeSet, i, 0);
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, b42.s, i, 0);
        if (obtainStyledAttributes2.hasValue(2)) {
            l9Var.setOverlapAnchor(obtainStyledAttributes2.getBoolean(2, false));
        }
        l9Var.setBackgroundDrawable((!obtainStyledAttributes2.hasValue(0) || (resourceId = obtainStyledAttributes2.getResourceId(0, 0)) == 0) ? obtainStyledAttributes2.getDrawable(0) : bq1.v(context, resourceId));
        obtainStyledAttributes2.recycle();
        this.G = l9Var;
        l9Var.setInputMethodMode(1);
    }

    @Override // defpackage.xr2
    public final void a() {
        int i;
        int paddingBottom;
        oa0 oa0Var;
        oa0 oa0Var2 = this.j;
        Context context = this.h;
        l9 l9Var = this.G;
        if (oa0Var2 == null) {
            oa0 b = b(context, !this.F);
            this.j = b;
            b.setAdapter(this.i);
            this.j.setOnItemClickListener(this.w);
            this.j.setFocusable(true);
            this.j.setFocusableInTouchMode(true);
            this.j.setOnItemSelectedListener(new lg1(r4, this));
            this.j.setOnScrollListener(this.A);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.x;
            if (onItemSelectedListener != null) {
                this.j.setOnItemSelectedListener(onItemSelectedListener);
            }
            l9Var.setContentView(this.j);
        }
        Drawable background = l9Var.getBackground();
        Rect rect = this.D;
        if (background != null) {
            background.getPadding(rect);
            int i2 = rect.top;
            i = rect.bottom + i2;
            if (!this.p) {
                this.n = -i2;
            }
        } else {
            rect.setEmpty();
            i = 0;
        }
        int a = mg1.a(l9Var, this.v, this.n, l9Var.getInputMethodMode() == 2);
        int i3 = this.k;
        if (i3 == -1) {
            paddingBottom = a + i;
        } else {
            int i4 = this.l;
            int a2 = this.j.a(i4 != -2 ? i4 != -1 ? View.MeasureSpec.makeMeasureSpec(i4, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE), a);
            paddingBottom = a2 + (a2 > 0 ? this.j.getPaddingBottom() + this.j.getPaddingTop() + i : 0);
        }
        boolean z = l9Var.getInputMethodMode() == 2;
        l9Var.setWindowLayoutType(this.o);
        if (l9Var.isShowing()) {
            if (this.v.isAttachedToWindow()) {
                int i5 = this.l;
                if (i5 == -1) {
                    i5 = -1;
                } else if (i5 == -2) {
                    i5 = this.v.getWidth();
                }
                if (i3 == -1) {
                    i3 = z ? paddingBottom : -1;
                    int i6 = this.l;
                    if (z) {
                        l9Var.setWidth(i6 == -1 ? -1 : 0);
                        l9Var.setHeight(0);
                    } else {
                        l9Var.setWidth(i6 == -1 ? -1 : 0);
                        l9Var.setHeight(-1);
                    }
                } else if (i3 == -2) {
                    i3 = paddingBottom;
                }
                l9Var.setOutsideTouchable(true);
                View view = this.v;
                int i7 = i5;
                int i8 = this.m;
                int i9 = this.n;
                int i10 = i7 < 0 ? -1 : i7;
                if (i3 < 0) {
                    i3 = -1;
                }
                l9Var.update(view, i8, i9, i10, i3);
                return;
            }
            return;
        }
        int i11 = this.l;
        if (i11 == -1) {
            i11 = -1;
        } else if (i11 == -2) {
            i11 = this.v.getWidth();
        }
        if (i3 == -1) {
            i3 = -1;
        } else if (i3 == -2) {
            i3 = paddingBottom;
        }
        l9Var.setWidth(i11);
        l9Var.setHeight(i3);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = H;
            if (method != null) {
                try {
                    method.invoke(l9Var, Boolean.TRUE);
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            ng1.b(l9Var, true);
        }
        l9Var.setOutsideTouchable(true);
        l9Var.setTouchInterceptor(this.z);
        if (this.r) {
            l9Var.setOverlapAnchor(this.q);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = I;
            if (method2 != null) {
                try {
                    method2.invoke(l9Var, this.E);
                } catch (Exception e) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e);
                }
            }
        } else {
            ng1.a(l9Var, this.E);
        }
        l9Var.showAsDropDown(this.v, this.m, this.n, this.s);
        this.j.setSelection(-1);
        if ((!this.F || this.j.isInTouchMode()) && (oa0Var = this.j) != null) {
            oa0Var.setListSelectionHidden(true);
            oa0Var.requestLayout();
        }
        if (this.F) {
            return;
        }
        this.C.post(this.B);
    }

    public oa0 b(Context context, boolean z) {
        return new oa0(context, z);
    }

    @Override // defpackage.xr2
    public final boolean c() {
        return this.G.isShowing();
    }

    public final int d() {
        return this.m;
    }

    @Override // defpackage.xr2
    public final void dismiss() {
        l9 l9Var = this.G;
        l9Var.dismiss();
        l9Var.setContentView(null);
        this.j = null;
        this.C.removeCallbacks(this.y);
    }

    public final Drawable e() {
        return this.G.getBackground();
    }

    public final void g(Drawable drawable) {
        this.G.setBackgroundDrawable(drawable);
    }

    @Override // defpackage.xr2
    public final oa0 h() {
        return this.j;
    }

    public final void k(int i) {
        this.n = i;
        this.p = true;
    }

    public final void m(int i) {
        this.m = i;
    }

    public final int o() {
        if (this.p) {
            return this.n;
        }
        return 0;
    }

    public void q(ListAdapter listAdapter) {
        wy wyVar = this.u;
        if (wyVar == null) {
            this.u = new wy(1, this);
        } else {
            ListAdapter listAdapter2 = this.i;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(wyVar);
            }
        }
        this.i = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.u);
        }
        oa0 oa0Var = this.j;
        if (oa0Var != null) {
            oa0Var.setAdapter(this.i);
        }
    }

    public final void r(int i) {
        Drawable background = this.G.getBackground();
        if (background == null) {
            this.l = i;
            return;
        }
        Rect rect = this.D;
        background.getPadding(rect);
        this.l = rect.left + rect.right + i;
    }
}
