package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import java.io.IOException;
import java.util.ArrayList;
import java.util.TreeMap;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class ik1 extends LinearLayout {
    public final ArrayList h;
    public final ArrayList i;
    public final oc0 j;
    public final a41 k;
    public Integer[] l;
    public ix2 m;
    public jx2 n;
    public int o;
    public lx2 p;
    public boolean q;

    public ik1(Context context, AttributeSet attributeSet) {
        super(zk2.K(context, attributeSet, R.attr.materialButtonToggleGroupStyle, R.style.Widget_Material3_MaterialButtonGroup), attributeSet, R.attr.materialButtonToggleGroupStyle);
        ix2 b;
        XmlResourceParser xml;
        int next;
        lx2 lx2Var;
        int next2;
        this.h = new ArrayList();
        this.i = new ArrayList();
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) this;
        this.j = new oc0(18, materialButtonToggleGroup);
        this.k = new a41(1, materialButtonToggleGroup);
        this.q = true;
        Context context2 = getContext();
        TypedArray Y = pa3.Y(context2, attributeSet, a42.q, R.attr.materialButtonToggleGroupStyle, R.style.Widget_Material3_MaterialButtonGroup, new int[0]);
        if (Y.hasValue(2)) {
            int resourceId = Y.getResourceId(2, 0);
            if (resourceId != 0 && context2.getResources().getResourceTypeName(resourceId).equals("xml")) {
                try {
                    xml = context2.getResources().getXml(resourceId);
                } catch (Resources.NotFoundException | IOException | XmlPullParserException unused) {
                }
                try {
                    lx2Var = new lx2();
                    lx2Var.c = new int[10][];
                    lx2Var.d = new uz1[10];
                    AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
                    do {
                        next2 = xml.next();
                        if (next2 == 2) {
                            break;
                        }
                    } while (next2 != 1);
                    if (next2 != 2) {
                        throw new XmlPullParserException("No start tag found");
                    }
                    if (xml.getName().equals("selector")) {
                        lx2Var.a(context2, xml, asAttributeSet, context2.getTheme());
                    }
                    xml.close();
                    this.p = lx2Var;
                } finally {
                }
            }
            lx2Var = null;
            this.p = lx2Var;
        }
        if (Y.hasValue(4)) {
            jx2 b2 = jx2.b(context2, Y, 4);
            this.n = b2;
            if (b2 == null) {
                rw0 rw0Var = new rw0(vq2.a(context2, Y.getResourceId(4, 0), Y.getResourceId(5, 0)).a());
                this.n = rw0Var.b != 0 ? new jx2(rw0Var) : null;
            }
        }
        if (Y.hasValue(3)) {
            i iVar = new i(0.0f);
            int resourceId2 = Y.getResourceId(3, 0);
            if (resourceId2 == 0) {
                b = ix2.b(vq2.d(Y, 3, iVar));
            } else if (context2.getResources().getResourceTypeName(resourceId2).equals("xml")) {
                try {
                    xml = context2.getResources().getXml(resourceId2);
                    try {
                        b = new ix2();
                        AttributeSet asAttributeSet2 = Xml.asAttributeSet(xml);
                        do {
                            next = xml.next();
                            if (next == 2) {
                                break;
                            }
                        } while (next != 1);
                        if (next != 2) {
                            throw new XmlPullParserException("No start tag found");
                        }
                        if (xml.getName().equals("selector")) {
                            b.d(context2, xml, asAttributeSet2, context2.getTheme());
                        }
                        xml.close();
                    } finally {
                    }
                } catch (Resources.NotFoundException | IOException | XmlPullParserException unused2) {
                    b = ix2.b(iVar);
                }
            } else {
                b = ix2.b(vq2.d(Y, 3, iVar));
            }
            this.m = b;
        }
        this.o = Y.getDimensionPixelSize(1, 0);
        setChildrenDrawingOrderEnabled(true);
        setEnabled(Y.getBoolean(0, true));
        Y.recycle();
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (c(i)) {
                return i;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (c(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private void setGeneratedIdIfNeeded(MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            materialButton.setId(View.generateViewId());
        }
    }

    public final void a() {
        int i;
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i2 = firstVisibleChildIndex + 1; i2 < getChildCount(); i2++) {
            MaterialButton materialButton = (MaterialButton) getChildAt(i2);
            MaterialButton materialButton2 = (MaterialButton) getChildAt(i2 - 1);
            if (this.o <= 0) {
                i = Math.min(materialButton.getStrokeWidth(), materialButton2.getStrokeWidth());
                materialButton.setShouldDrawSurfaceColorStroke(true);
                materialButton2.setShouldDrawSurfaceColorStroke(true);
            } else {
                materialButton.setShouldDrawSurfaceColorStroke(false);
                materialButton2.setShouldDrawSurfaceColorStroke(false);
                i = 0;
            }
            ViewGroup.LayoutParams layoutParams = materialButton.getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
            if (getOrientation() == 0) {
                layoutParams2.setMarginEnd(0);
                layoutParams2.setMarginStart(this.o - i);
                layoutParams2.topMargin = 0;
            } else {
                layoutParams2.bottomMargin = 0;
                layoutParams2.topMargin = this.o - i;
                layoutParams2.setMarginStart(0);
            }
            materialButton.setLayoutParams(layoutParams2);
        }
        if (getChildCount() == 0 || firstVisibleChildIndex == -1) {
            return;
        }
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) ((MaterialButton) getChildAt(firstVisibleChildIndex)).getLayoutParams();
        if (getOrientation() == 1) {
            layoutParams3.topMargin = 0;
            layoutParams3.bottomMargin = 0;
        } else {
            layoutParams3.setMarginEnd(0);
            layoutParams3.setMarginStart(0);
            layoutParams3.leftMargin = 0;
            layoutParams3.rightMargin = 0;
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e("MButtonGroup", "Child views must be of type MaterialButton.");
            return;
        }
        d();
        this.q = true;
        super.addView(view, i, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        materialButton.setOnPressedChangeListenerInternal(this.j);
        this.h.add(materialButton.getShapeAppearanceModel());
        this.i.add(materialButton.getStateListShapeAppearanceModel());
        materialButton.setEnabled(isEnabled());
    }

    public final void b() {
        MaterialButton materialButton;
        MaterialButton materialButton2;
        float max;
        if (this.p == null || getChildCount() == 0) {
            return;
        }
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        int i = Integer.MAX_VALUE;
        for (int i2 = firstVisibleChildIndex; i2 <= lastVisibleChildIndex; i2++) {
            if (c(i2)) {
                if (c(i2) && this.p != null) {
                    MaterialButton materialButton3 = (MaterialButton) getChildAt(i2);
                    lx2 lx2Var = this.p;
                    int width = materialButton3.getWidth();
                    int i3 = -width;
                    for (int i4 = 0; i4 < lx2Var.a; i4++) {
                        kx2 kx2Var = (kx2) lx2Var.d[i4].i;
                        int i5 = kx2Var.a;
                        float f = kx2Var.b;
                        if (i5 == 2) {
                            max = Math.max(i3, f);
                        } else if (i5 == 1) {
                            max = Math.max(i3, width * f);
                        }
                        i3 = (int) max;
                    }
                    int max2 = Math.max(0, i3);
                    int i6 = i2 - 1;
                    while (true) {
                        materialButton = null;
                        if (i6 < 0) {
                            materialButton2 = null;
                            break;
                        } else {
                            if (c(i6)) {
                                materialButton2 = (MaterialButton) getChildAt(i6);
                                break;
                            }
                            i6--;
                        }
                    }
                    int allowedWidthDecrease = materialButton2 == null ? 0 : materialButton2.getAllowedWidthDecrease();
                    int childCount = getChildCount();
                    int i7 = i2 + 1;
                    while (true) {
                        if (i7 >= childCount) {
                            break;
                        }
                        if (c(i7)) {
                            materialButton = (MaterialButton) getChildAt(i7);
                            break;
                        }
                        i7++;
                    }
                    r5 = Math.min(max2, allowedWidthDecrease + (materialButton != null ? materialButton.getAllowedWidthDecrease() : 0));
                }
                if (i2 != firstVisibleChildIndex && i2 != lastVisibleChildIndex) {
                    r5 /= 2;
                }
                i = Math.min(i, r5);
            }
        }
        int i8 = firstVisibleChildIndex;
        while (i8 <= lastVisibleChildIndex) {
            if (c(i8)) {
                ((MaterialButton) getChildAt(i8)).setSizeChange(this.p);
                ((MaterialButton) getChildAt(i8)).setWidthChangeMax((i8 == firstVisibleChildIndex || i8 == lastVisibleChildIndex) ? i : i * 2);
            }
            i8++;
        }
    }

    public final boolean c(int i) {
        return getChildAt(i).getVisibility() != 8;
    }

    public final void d() {
        for (int i = 0; i < getChildCount(); i++) {
            MaterialButton materialButton = (MaterialButton) getChildAt(i);
            LinearLayout.LayoutParams layoutParams = materialButton.C;
            if (layoutParams != null) {
                materialButton.setLayoutParams(layoutParams);
                materialButton.C = null;
                materialButton.z = -1.0f;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        TreeMap treeMap = new TreeMap(this.k);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            treeMap.put((MaterialButton) getChildAt(i), Integer.valueOf(i));
        }
        this.l = (Integer[]) treeMap.values().toArray(new Integer[0]);
        super.dispatchDraw(canvas);
    }

    /* JADX WARN: Type inference failed for: r14v1, types: [int[][], java.io.Serializable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.io.Serializable, vq2[]] */
    public final void e() {
        rw0 rw0Var;
        int i;
        if (!(this.m == null && this.n == null) && this.q) {
            this.q = false;
            int childCount = getChildCount();
            int firstVisibleChildIndex = getFirstVisibleChildIndex();
            int lastVisibleChildIndex = getLastVisibleChildIndex();
            int i2 = 0;
            while (i2 < childCount) {
                MaterialButton materialButton = (MaterialButton) getChildAt(i2);
                if (materialButton.getVisibility() != 8) {
                    boolean z = i2 == firstVisibleChildIndex;
                    boolean z2 = i2 == lastVisibleChildIndex;
                    jx2 jx2Var = this.n;
                    if (jx2Var == null || (!z && !z2)) {
                        jx2Var = (jx2) this.i.get(i2);
                    }
                    if (jx2Var == null) {
                        rw0Var = new rw0((vq2) this.h.get(i2));
                    } else {
                        rw0 rw0Var2 = new rw0(1);
                        int i3 = jx2Var.a;
                        rw0Var2.b = i3;
                        rw0Var2.c = jx2Var.b;
                        int[][] iArr = jx2Var.c;
                        ?? r14 = new int[iArr.length][];
                        rw0Var2.d = r14;
                        vq2[] vq2VarArr = jx2Var.d;
                        rw0Var2.e = new vq2[vq2VarArr.length];
                        System.arraycopy(iArr, 0, r14, 0, i3);
                        System.arraycopy(vq2VarArr, 0, (vq2[]) rw0Var2.e, 0, rw0Var2.b);
                        rw0Var2.f = jx2Var.e;
                        rw0Var2.g = jx2Var.f;
                        rw0Var2.h = jx2Var.g;
                        rw0Var2.i = jx2Var.h;
                        rw0Var = rw0Var2;
                    }
                    boolean z3 = getOrientation() == 0;
                    boolean z4 = getLayoutDirection() == 1;
                    if (z3) {
                        i = z ? 5 : 0;
                        if (z2) {
                            i |= 10;
                        }
                        if (z4) {
                            i = ((i & 10) >> 1) | ((i & 5) << 1);
                        }
                    } else {
                        i = z ? 3 : 0;
                        if (z2) {
                            i |= 12;
                        }
                    }
                    int i4 = ~i;
                    ix2 ix2Var = this.m;
                    if ((i4 | 1) == i4) {
                        rw0Var.f = ix2Var;
                    }
                    if ((i4 | 2) == i4) {
                        rw0Var.g = ix2Var;
                    }
                    if ((i4 | 4) == i4) {
                        rw0Var.h = ix2Var;
                    }
                    if ((i4 | 8) == i4) {
                        rw0Var.i = ix2Var;
                    }
                    jx2 jx2Var2 = rw0Var.b == 0 ? null : new jx2(rw0Var);
                    if (jx2Var2.d()) {
                        materialButton.setStateListShapeAppearanceModel(jx2Var2);
                    } else {
                        materialButton.setShapeAppearanceModel(jx2Var2.c());
                    }
                }
                i2++;
            }
        }
    }

    public lx2 getButtonSizeChange() {
        return this.p;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        Integer[] numArr = this.l;
        if (numArr != null && i2 < numArr.length) {
            return numArr[i2].intValue();
        }
        Log.w("MButtonGroup", "Child order wasn't updated");
        return i2;
    }

    public sx getInnerCornerSize() {
        return this.m.b;
    }

    public ix2 getInnerCornerSizeStateList() {
        return this.m;
    }

    public vq2 getShapeAppearance() {
        jx2 jx2Var = this.n;
        if (jx2Var == null) {
            return null;
        }
        return jx2Var.c();
    }

    public int getSpacing() {
        return this.o;
    }

    public jx2 getStateListShapeAppearance() {
        return this.n;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            d();
            b();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        e();
        a();
        super.onMeasure(i, i2);
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            ((MaterialButton) view).setOnPressedChangeListenerInternal(null);
        }
        int indexOfChild = indexOfChild(view);
        if (indexOfChild >= 0) {
            this.h.remove(indexOfChild);
            this.i.remove(indexOfChild);
        }
        this.q = true;
        e();
        d();
        a();
    }

    public void setButtonSizeChange(lx2 lx2Var) {
        if (this.p != lx2Var) {
            this.p = lx2Var;
            b();
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        for (int i = 0; i < getChildCount(); i++) {
            ((MaterialButton) getChildAt(i)).setEnabled(z);
        }
    }

    public void setInnerCornerSize(sx sxVar) {
        this.m = ix2.b(sxVar);
        this.q = true;
        e();
        invalidate();
    }

    public void setInnerCornerSizeStateList(ix2 ix2Var) {
        this.m = ix2Var;
        this.q = true;
        e();
        invalidate();
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i) {
        if (getOrientation() != i) {
            this.q = true;
        }
        super.setOrientation(i);
    }

    public void setShapeAppearance(vq2 vq2Var) {
        rw0 rw0Var = new rw0(vq2Var);
        this.n = rw0Var.b == 0 ? null : new jx2(rw0Var);
        this.q = true;
        e();
        invalidate();
    }

    public void setSpacing(int i) {
        this.o = i;
        invalidate();
        requestLayout();
    }

    public void setStateListShapeAppearance(jx2 jx2Var) {
        this.n = jx2Var;
        this.q = true;
        e();
        invalidate();
    }
}
