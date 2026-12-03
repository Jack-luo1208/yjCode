package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import defpackage.cg1;
import defpackage.gv;
import defpackage.hv;
import defpackage.iu0;
import defpackage.iv;
import defpackage.ju0;
import defpackage.jv;
import defpackage.kv;
import defpackage.lv;
import defpackage.m9;
import defpackage.nr2;
import defpackage.sv;
import defpackage.t32;
import defpackage.tv;
import defpackage.uv;
import defpackage.vv;
import io.github.expo.kolibri.binary.BinaryTag;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {
    public static nr2 y;
    public final SparseArray h;
    public final ArrayList i;
    public final uv j;
    public int k;
    public int l;
    public int m;
    public int n;
    public boolean o;
    public int p;
    public sv q;
    public m9 r;
    public int s;
    public HashMap t;
    public final SparseArray u;
    public final jv v;
    public int w;
    public int x;

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.h = new SparseArray();
        this.i = new ArrayList(4);
        this.j = new uv();
        this.k = 0;
        this.l = 0;
        this.m = Integer.MAX_VALUE;
        this.n = Integer.MAX_VALUE;
        this.o = true;
        this.p = 257;
        this.q = null;
        this.r = null;
        this.s = -1;
        this.t = new HashMap();
        this.u = new SparseArray();
        this.v = new jv(this, this);
        this.w = 0;
        this.x = 0;
        f(attributeSet, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.h = new SparseArray();
        this.i = new ArrayList(4);
        this.j = new uv();
        this.k = 0;
        this.l = 0;
        this.m = Integer.MAX_VALUE;
        this.n = Integer.MAX_VALUE;
        this.o = true;
        this.p = 257;
        this.q = null;
        this.r = null;
        this.s = -1;
        this.t = new HashMap();
        this.u = new SparseArray();
        this.v = new jv(this, this);
        this.w = 0;
        this.x = 0;
        f(attributeSet, i);
    }

    public static iv d() {
        iv ivVar = new iv(-2, -2);
        ivVar.a = -1;
        ivVar.b = -1;
        ivVar.c = -1.0f;
        ivVar.d = -1;
        ivVar.e = -1;
        ivVar.f = -1;
        ivVar.g = -1;
        ivVar.h = -1;
        ivVar.i = -1;
        ivVar.j = -1;
        ivVar.k = -1;
        ivVar.l = -1;
        ivVar.m = -1;
        ivVar.n = -1;
        ivVar.o = -1;
        ivVar.p = 0;
        ivVar.q = 0.0f;
        ivVar.r = -1;
        ivVar.s = -1;
        ivVar.t = -1;
        ivVar.u = -1;
        ivVar.v = Integer.MIN_VALUE;
        ivVar.w = Integer.MIN_VALUE;
        ivVar.x = Integer.MIN_VALUE;
        ivVar.y = Integer.MIN_VALUE;
        ivVar.z = Integer.MIN_VALUE;
        ivVar.A = Integer.MIN_VALUE;
        ivVar.B = Integer.MIN_VALUE;
        ivVar.C = 0;
        ivVar.D = 0.5f;
        ivVar.E = 0.5f;
        ivVar.F = null;
        ivVar.G = -1.0f;
        ivVar.H = -1.0f;
        ivVar.I = 0;
        ivVar.J = 0;
        ivVar.K = 0;
        ivVar.L = 0;
        ivVar.M = 0;
        ivVar.N = 0;
        ivVar.O = 0;
        ivVar.P = 0;
        ivVar.Q = 1.0f;
        ivVar.R = 1.0f;
        ivVar.S = -1;
        ivVar.T = -1;
        ivVar.U = -1;
        ivVar.V = false;
        ivVar.W = false;
        ivVar.X = null;
        ivVar.Y = 0;
        ivVar.Z = true;
        ivVar.a0 = true;
        ivVar.b0 = false;
        ivVar.c0 = false;
        ivVar.d0 = false;
        ivVar.e0 = -1;
        ivVar.f0 = -1;
        ivVar.g0 = -1;
        ivVar.h0 = -1;
        ivVar.i0 = Integer.MIN_VALUE;
        ivVar.j0 = Integer.MIN_VALUE;
        ivVar.k0 = 0.5f;
        ivVar.o0 = new tv();
        return ivVar;
    }

    private int getPaddingWidth() {
        int max = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int max2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return max2 > 0 ? max2 : max;
    }

    public static nr2 getSharedValues() {
        if (y == null) {
            nr2 nr2Var = new nr2();
            new SparseIntArray();
            new HashMap();
            y = nr2Var;
        }
        return y;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof iv;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList arrayList = this.i;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i = 0; i < size; i++) {
                ((gv) arrayList.get(i)).getClass();
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] split = ((String) tag).split(",");
                    if (split.length == 4) {
                        int parseInt = Integer.parseInt(split[0]);
                        int parseInt2 = Integer.parseInt(split[1]);
                        int parseInt3 = Integer.parseInt(split[2]);
                        int i3 = (int) ((parseInt / 1080.0f) * width);
                        int i4 = (int) ((parseInt2 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f = i3;
                        float f2 = i4;
                        float f3 = i3 + ((int) ((parseInt3 / 1080.0f) * width));
                        canvas.drawLine(f, f2, f3, f2, paint);
                        float parseInt4 = i4 + ((int) ((Integer.parseInt(split[3]) / 1920.0f) * height));
                        canvas.drawLine(f3, f2, f3, parseInt4, paint);
                        canvas.drawLine(f3, parseInt4, f, parseInt4, paint);
                        canvas.drawLine(f, parseInt4, f, f2, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f, f2, f3, parseInt4, paint);
                        canvas.drawLine(f, parseInt4, f3, f2, paint);
                    }
                }
            }
        }
    }

    public final tv e(View view) {
        if (view == this) {
            return this.j;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof iv) {
            return ((iv) view.getLayoutParams()).o0;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof iv) {
            return ((iv) view.getLayoutParams()).o0;
        }
        return null;
    }

    public final void f(AttributeSet attributeSet, int i) {
        uv uvVar = this.j;
        uvVar.e0 = this;
        jv jvVar = this.v;
        uvVar.t0 = jvVar;
        uvVar.r0.f = jvVar;
        this.h.put(getId(), this);
        this.q = null;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, t32.b, i, 0);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                if (index == 16) {
                    this.k = obtainStyledAttributes.getDimensionPixelOffset(index, this.k);
                } else if (index == 17) {
                    this.l = obtainStyledAttributes.getDimensionPixelOffset(index, this.l);
                } else if (index == 14) {
                    this.m = obtainStyledAttributes.getDimensionPixelOffset(index, this.m);
                } else if (index == 15) {
                    this.n = obtainStyledAttributes.getDimensionPixelOffset(index, this.n);
                } else if (index == 112) {
                    this.p = obtainStyledAttributes.getInt(index, this.p);
                } else if (index == 55) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            g(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.r = null;
                        }
                    }
                } else if (index == 34) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, 0);
                    try {
                        sv svVar = new sv();
                        this.q = svVar;
                        svVar.e(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.q = null;
                    }
                    this.s = resourceId2;
                }
            }
            obtainStyledAttributes.recycle();
        }
        uvVar.C0 = this.p;
        cg1.p = uvVar.R(512);
    }

    @Override // android.view.View
    public final void forceLayout() {
        this.o = true;
        super.forceLayout();
    }

    public final void g(int i) {
        String str;
        Context context = getContext();
        m9 m9Var = new m9(21, false);
        m9Var.i = new SparseArray();
        m9Var.j = new SparseArray();
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            kv kvVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                m9Var.G(context, xml);
                                break;
                            } else {
                                break;
                            }
                        case 80204913:
                            if (name.equals("State")) {
                                kvVar = new kv(context, xml);
                                ((SparseArray) m9Var.i).put(kvVar.a, kvVar);
                                break;
                            } else {
                                break;
                            }
                        case 1382829617:
                            str = "StateSet";
                            name.equals(str);
                            break;
                        case 1657696882:
                            str = "layoutDescription";
                            name.equals(str);
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                lv lvVar = new lv(context, xml);
                                if (kvVar != null) {
                                    ((ArrayList) kvVar.c).add(lvVar);
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
        this.r = m9Var;
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return d();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        iv ivVar = new iv(context, attributeSet);
        ivVar.a = -1;
        ivVar.b = -1;
        ivVar.c = -1.0f;
        ivVar.d = -1;
        ivVar.e = -1;
        ivVar.f = -1;
        ivVar.g = -1;
        ivVar.h = -1;
        ivVar.i = -1;
        ivVar.j = -1;
        ivVar.k = -1;
        ivVar.l = -1;
        ivVar.m = -1;
        ivVar.n = -1;
        ivVar.o = -1;
        ivVar.p = 0;
        ivVar.q = 0.0f;
        ivVar.r = -1;
        ivVar.s = -1;
        ivVar.t = -1;
        ivVar.u = -1;
        ivVar.v = Integer.MIN_VALUE;
        ivVar.w = Integer.MIN_VALUE;
        ivVar.x = Integer.MIN_VALUE;
        ivVar.y = Integer.MIN_VALUE;
        ivVar.z = Integer.MIN_VALUE;
        ivVar.A = Integer.MIN_VALUE;
        ivVar.B = Integer.MIN_VALUE;
        ivVar.C = 0;
        ivVar.D = 0.5f;
        ivVar.E = 0.5f;
        ivVar.F = null;
        ivVar.G = -1.0f;
        ivVar.H = -1.0f;
        ivVar.I = 0;
        ivVar.J = 0;
        ivVar.K = 0;
        ivVar.L = 0;
        ivVar.M = 0;
        ivVar.N = 0;
        ivVar.O = 0;
        ivVar.P = 0;
        ivVar.Q = 1.0f;
        ivVar.R = 1.0f;
        ivVar.S = -1;
        ivVar.T = -1;
        ivVar.U = -1;
        ivVar.V = false;
        ivVar.W = false;
        ivVar.X = null;
        ivVar.Y = 0;
        ivVar.Z = true;
        ivVar.a0 = true;
        ivVar.b0 = false;
        ivVar.c0 = false;
        ivVar.d0 = false;
        ivVar.e0 = -1;
        ivVar.f0 = -1;
        ivVar.g0 = -1;
        ivVar.h0 = -1;
        ivVar.i0 = Integer.MIN_VALUE;
        ivVar.j0 = Integer.MIN_VALUE;
        ivVar.k0 = 0.5f;
        ivVar.o0 = new tv();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t32.b);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            int i2 = hv.a.get(index);
            switch (i2) {
                case 1:
                    ivVar.U = obtainStyledAttributes.getInt(index, ivVar.U);
                    break;
                case 2:
                    int resourceId = obtainStyledAttributes.getResourceId(index, ivVar.o);
                    ivVar.o = resourceId;
                    if (resourceId == -1) {
                        ivVar.o = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    ivVar.p = obtainStyledAttributes.getDimensionPixelSize(index, ivVar.p);
                    break;
                case 4:
                    float f = obtainStyledAttributes.getFloat(index, ivVar.q) % 360.0f;
                    ivVar.q = f;
                    if (f < 0.0f) {
                        ivVar.q = (360.0f - f) % 360.0f;
                        break;
                    } else {
                        break;
                    }
                case BinaryTag.DOUBLE /* 5 */:
                    ivVar.a = obtainStyledAttributes.getDimensionPixelOffset(index, ivVar.a);
                    break;
                case BinaryTag.LIST /* 6 */:
                    ivVar.b = obtainStyledAttributes.getDimensionPixelOffset(index, ivVar.b);
                    break;
                case BinaryTag.MAP /* 7 */:
                    ivVar.c = obtainStyledAttributes.getFloat(index, ivVar.c);
                    break;
                case 8:
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, ivVar.d);
                    ivVar.d = resourceId2;
                    if (resourceId2 == -1) {
                        ivVar.d = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    int resourceId3 = obtainStyledAttributes.getResourceId(index, ivVar.e);
                    ivVar.e = resourceId3;
                    if (resourceId3 == -1) {
                        ivVar.e = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 10:
                    int resourceId4 = obtainStyledAttributes.getResourceId(index, ivVar.f);
                    ivVar.f = resourceId4;
                    if (resourceId4 == -1) {
                        ivVar.f = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    int resourceId5 = obtainStyledAttributes.getResourceId(index, ivVar.g);
                    ivVar.g = resourceId5;
                    if (resourceId5 == -1) {
                        ivVar.g = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    int resourceId6 = obtainStyledAttributes.getResourceId(index, ivVar.h);
                    ivVar.h = resourceId6;
                    if (resourceId6 == -1) {
                        ivVar.h = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    int resourceId7 = obtainStyledAttributes.getResourceId(index, ivVar.i);
                    ivVar.i = resourceId7;
                    if (resourceId7 == -1) {
                        ivVar.i = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    int resourceId8 = obtainStyledAttributes.getResourceId(index, ivVar.j);
                    ivVar.j = resourceId8;
                    if (resourceId8 == -1) {
                        ivVar.j = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                    int resourceId9 = obtainStyledAttributes.getResourceId(index, ivVar.k);
                    ivVar.k = resourceId9;
                    if (resourceId9 == -1) {
                        ivVar.k = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    int resourceId10 = obtainStyledAttributes.getResourceId(index, ivVar.l);
                    ivVar.l = resourceId10;
                    if (resourceId10 == -1) {
                        ivVar.l = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    int resourceId11 = obtainStyledAttributes.getResourceId(index, ivVar.r);
                    ivVar.r = resourceId11;
                    if (resourceId11 == -1) {
                        ivVar.r = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 18:
                    int resourceId12 = obtainStyledAttributes.getResourceId(index, ivVar.s);
                    ivVar.s = resourceId12;
                    if (resourceId12 == -1) {
                        ivVar.s = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 19:
                    int resourceId13 = obtainStyledAttributes.getResourceId(index, ivVar.t);
                    ivVar.t = resourceId13;
                    if (resourceId13 == -1) {
                        ivVar.t = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 20:
                    int resourceId14 = obtainStyledAttributes.getResourceId(index, ivVar.u);
                    ivVar.u = resourceId14;
                    if (resourceId14 == -1) {
                        ivVar.u = obtainStyledAttributes.getInt(index, -1);
                        break;
                    } else {
                        break;
                    }
                case 21:
                    ivVar.v = obtainStyledAttributes.getDimensionPixelSize(index, ivVar.v);
                    break;
                case 22:
                    ivVar.w = obtainStyledAttributes.getDimensionPixelSize(index, ivVar.w);
                    break;
                case 23:
                    ivVar.x = obtainStyledAttributes.getDimensionPixelSize(index, ivVar.x);
                    break;
                case 24:
                    ivVar.y = obtainStyledAttributes.getDimensionPixelSize(index, ivVar.y);
                    break;
                case 25:
                    ivVar.z = obtainStyledAttributes.getDimensionPixelSize(index, ivVar.z);
                    break;
                case 26:
                    ivVar.A = obtainStyledAttributes.getDimensionPixelSize(index, ivVar.A);
                    break;
                case 27:
                    ivVar.V = obtainStyledAttributes.getBoolean(index, ivVar.V);
                    break;
                case 28:
                    ivVar.W = obtainStyledAttributes.getBoolean(index, ivVar.W);
                    break;
                case 29:
                    ivVar.D = obtainStyledAttributes.getFloat(index, ivVar.D);
                    break;
                case 30:
                    ivVar.E = obtainStyledAttributes.getFloat(index, ivVar.E);
                    break;
                case 31:
                    int i3 = obtainStyledAttributes.getInt(index, 0);
                    ivVar.K = i3;
                    if (i3 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                        break;
                    } else {
                        break;
                    }
                case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                    int i4 = obtainStyledAttributes.getInt(index, 0);
                    ivVar.L = i4;
                    if (i4 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                        break;
                    } else {
                        break;
                    }
                case 33:
                    try {
                        ivVar.M = obtainStyledAttributes.getDimensionPixelSize(index, ivVar.M);
                        break;
                    } catch (Exception unused) {
                        if (obtainStyledAttributes.getInt(index, ivVar.M) == -2) {
                            ivVar.M = -2;
                            break;
                        } else {
                            break;
                        }
                    }
                case 34:
                    try {
                        ivVar.O = obtainStyledAttributes.getDimensionPixelSize(index, ivVar.O);
                        break;
                    } catch (Exception unused2) {
                        if (obtainStyledAttributes.getInt(index, ivVar.O) == -2) {
                            ivVar.O = -2;
                            break;
                        } else {
                            break;
                        }
                    }
                case 35:
                    ivVar.Q = Math.max(0.0f, obtainStyledAttributes.getFloat(index, ivVar.Q));
                    ivVar.K = 2;
                    break;
                case 36:
                    try {
                        ivVar.N = obtainStyledAttributes.getDimensionPixelSize(index, ivVar.N);
                        break;
                    } catch (Exception unused3) {
                        if (obtainStyledAttributes.getInt(index, ivVar.N) == -2) {
                            ivVar.N = -2;
                            break;
                        } else {
                            break;
                        }
                    }
                case 37:
                    try {
                        ivVar.P = obtainStyledAttributes.getDimensionPixelSize(index, ivVar.P);
                        break;
                    } catch (Exception unused4) {
                        if (obtainStyledAttributes.getInt(index, ivVar.P) == -2) {
                            ivVar.P = -2;
                            break;
                        } else {
                            break;
                        }
                    }
                case 38:
                    ivVar.R = Math.max(0.0f, obtainStyledAttributes.getFloat(index, ivVar.R));
                    ivVar.L = 2;
                    break;
                default:
                    switch (i2) {
                        case 44:
                            sv.h(ivVar, obtainStyledAttributes.getString(index));
                            break;
                        case 45:
                            ivVar.G = obtainStyledAttributes.getFloat(index, ivVar.G);
                            break;
                        case 46:
                            ivVar.H = obtainStyledAttributes.getFloat(index, ivVar.H);
                            break;
                        case 47:
                            ivVar.I = obtainStyledAttributes.getInt(index, 0);
                            break;
                        case 48:
                            ivVar.J = obtainStyledAttributes.getInt(index, 0);
                            break;
                        case 49:
                            ivVar.S = obtainStyledAttributes.getDimensionPixelOffset(index, ivVar.S);
                            break;
                        case 50:
                            ivVar.T = obtainStyledAttributes.getDimensionPixelOffset(index, ivVar.T);
                            break;
                        case 51:
                            ivVar.X = obtainStyledAttributes.getString(index);
                            break;
                        case 52:
                            int resourceId15 = obtainStyledAttributes.getResourceId(index, ivVar.m);
                            ivVar.m = resourceId15;
                            if (resourceId15 == -1) {
                                ivVar.m = obtainStyledAttributes.getInt(index, -1);
                                break;
                            } else {
                                break;
                            }
                        case 53:
                            int resourceId16 = obtainStyledAttributes.getResourceId(index, ivVar.n);
                            ivVar.n = resourceId16;
                            if (resourceId16 == -1) {
                                ivVar.n = obtainStyledAttributes.getInt(index, -1);
                                break;
                            } else {
                                break;
                            }
                        case 54:
                            ivVar.C = obtainStyledAttributes.getDimensionPixelSize(index, ivVar.C);
                            break;
                        case 55:
                            ivVar.B = obtainStyledAttributes.getDimensionPixelSize(index, ivVar.B);
                            break;
                        default:
                            switch (i2) {
                                case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
                                    sv.g(ivVar, obtainStyledAttributes, index, 0);
                                    break;
                                case 65:
                                    sv.g(ivVar, obtainStyledAttributes, index, 1);
                                    break;
                                case 66:
                                    ivVar.Y = obtainStyledAttributes.getInt(index, ivVar.Y);
                                    break;
                            }
                    }
            }
        }
        obtainStyledAttributes.recycle();
        ivVar.a();
        return ivVar;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        iv ivVar = new iv(layoutParams);
        ivVar.a = -1;
        ivVar.b = -1;
        ivVar.c = -1.0f;
        ivVar.d = -1;
        ivVar.e = -1;
        ivVar.f = -1;
        ivVar.g = -1;
        ivVar.h = -1;
        ivVar.i = -1;
        ivVar.j = -1;
        ivVar.k = -1;
        ivVar.l = -1;
        ivVar.m = -1;
        ivVar.n = -1;
        ivVar.o = -1;
        ivVar.p = 0;
        ivVar.q = 0.0f;
        ivVar.r = -1;
        ivVar.s = -1;
        ivVar.t = -1;
        ivVar.u = -1;
        ivVar.v = Integer.MIN_VALUE;
        ivVar.w = Integer.MIN_VALUE;
        ivVar.x = Integer.MIN_VALUE;
        ivVar.y = Integer.MIN_VALUE;
        ivVar.z = Integer.MIN_VALUE;
        ivVar.A = Integer.MIN_VALUE;
        ivVar.B = Integer.MIN_VALUE;
        ivVar.C = 0;
        ivVar.D = 0.5f;
        ivVar.E = 0.5f;
        ivVar.F = null;
        ivVar.G = -1.0f;
        ivVar.H = -1.0f;
        ivVar.I = 0;
        ivVar.J = 0;
        ivVar.K = 0;
        ivVar.L = 0;
        ivVar.M = 0;
        ivVar.N = 0;
        ivVar.O = 0;
        ivVar.P = 0;
        ivVar.Q = 1.0f;
        ivVar.R = 1.0f;
        ivVar.S = -1;
        ivVar.T = -1;
        ivVar.U = -1;
        ivVar.V = false;
        ivVar.W = false;
        ivVar.X = null;
        ivVar.Y = 0;
        ivVar.Z = true;
        ivVar.a0 = true;
        ivVar.b0 = false;
        ivVar.c0 = false;
        ivVar.d0 = false;
        ivVar.e0 = -1;
        ivVar.f0 = -1;
        ivVar.g0 = -1;
        ivVar.h0 = -1;
        ivVar.i0 = Integer.MIN_VALUE;
        ivVar.j0 = Integer.MIN_VALUE;
        ivVar.k0 = 0.5f;
        ivVar.o0 = new tv();
        return ivVar;
    }

    public int getMaxHeight() {
        return this.n;
    }

    public int getMaxWidth() {
        return this.m;
    }

    public int getMinHeight() {
        return this.l;
    }

    public int getMinWidth() {
        return this.k;
    }

    public int getOptimizationLevel() {
        return this.j.C0;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x034b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(defpackage.uv r27, int r28, int r29, int r30) {
        /*
            Method dump skipped, instructions count: 1745
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.h(uv, int, int, int):void");
    }

    public final void i(tv tvVar, iv ivVar, SparseArray sparseArray, int i, int i2) {
        View view = (View) this.h.get(i);
        tv tvVar2 = (tv) sparseArray.get(i);
        if (tvVar2 == null || view == null || !(view.getLayoutParams() instanceof iv)) {
            return;
        }
        ivVar.b0 = true;
        if (i2 == 6) {
            iv ivVar2 = (iv) view.getLayoutParams();
            ivVar2.b0 = true;
            ivVar2.o0.D = true;
        }
        tvVar.i(6).b(tvVar2.i(i2), ivVar.C, ivVar.B, true);
        tvVar.D = true;
        tvVar.i(3).j();
        tvVar.i(5).j();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        boolean isInEditMode = isInEditMode();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            iv ivVar = (iv) childAt.getLayoutParams();
            tv tvVar = ivVar.o0;
            if (childAt.getVisibility() != 8 || ivVar.c0 || ivVar.d0 || isInEditMode) {
                int o = tvVar.o();
                int p = tvVar.p();
                childAt.layout(o, p, tvVar.n() + o, tvVar.k() + p);
            }
        }
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        if (size > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                ((gv) arrayList.get(i6)).getClass();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:284:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0354  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onMeasure(int r35, int r36) {
        /*
            Method dump skipped, instructions count: 1562
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        tv e = e(view);
        if ((view instanceof iu0) && !(e instanceof ju0)) {
            iv ivVar = (iv) view.getLayoutParams();
            ju0 ju0Var = new ju0();
            ivVar.o0 = ju0Var;
            ivVar.c0 = true;
            ju0Var.N(ivVar.U);
        }
        if (view instanceof gv) {
            gv gvVar = (gv) view;
            gvVar.i();
            ((iv) view.getLayoutParams()).d0 = true;
            ArrayList arrayList = this.i;
            if (!arrayList.contains(gvVar)) {
                arrayList.add(gvVar);
            }
        }
        this.h.put(view.getId(), view);
        this.o = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.h.remove(view.getId());
        tv e = e(view);
        this.j.p0.remove(e);
        e.z();
        this.i.remove(view);
        this.o = true;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.o = true;
        super.requestLayout();
    }

    public void setConstraintSet(sv svVar) {
        this.q = svVar;
    }

    @Override // android.view.View
    public void setId(int i) {
        int id = getId();
        SparseArray sparseArray = this.h;
        sparseArray.remove(id);
        super.setId(i);
        sparseArray.put(getId(), this);
    }

    public void setMaxHeight(int i) {
        if (i == this.n) {
            return;
        }
        this.n = i;
        requestLayout();
    }

    public void setMaxWidth(int i) {
        if (i == this.m) {
            return;
        }
        this.m = i;
        requestLayout();
    }

    public void setMinHeight(int i) {
        if (i == this.l) {
            return;
        }
        this.l = i;
        requestLayout();
    }

    public void setMinWidth(int i) {
        if (i == this.k) {
            return;
        }
        this.k = i;
        requestLayout();
    }

    public void setOnConstraintsChanged(vv vvVar) {
        m9 m9Var = this.r;
        if (m9Var != null) {
            m9Var.getClass();
        }
    }

    public void setOptimizationLevel(int i) {
        this.p = i;
        uv uvVar = this.j;
        uvVar.C0 = i;
        cg1.p = uvVar.R(512);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
