package defpackage;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class p43 {
    public static final PointF a = new PointF();
    public static final float[] b = new float[2];
    public static final Matrix c = new Matrix();

    public static final ArrayList a(float f, float f2, ViewGroup viewGroup, float[] fArr) {
        viewGroup.getClass();
        fArr.getClass();
        UiThreadUtil.assertOnUiThread();
        fArr[0] = f;
        fArr[1] = f2;
        ArrayList arrayList = new ArrayList();
        View c2 = c(viewGroup, arrayList, fArr);
        if (c2 != null) {
            int i = 0;
            while (c2 != null && c2.getId() <= 0) {
                Object parent = c2.getParent();
                c2 = parent instanceof View ? (View) parent : null;
                i++;
            }
            if (i > 0 && i <= arrayList.size()) {
                arrayList.subList(i, arrayList.size());
            }
            if (c2 != null) {
                int b2 = c2 instanceof z62 ? ((z62) c2).b(fArr[0], fArr[1]) : c2.getId();
                if (b2 != c2.getId()) {
                    arrayList.add(0, new o43(null, b2));
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0064, code lost:
    
        if ("scroll".equals(r0) == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006f, code lost:
    
        if (((android.view.ViewGroup) r11).getClipChildren() != false) goto L54;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.view.View b(float[] r10, android.view.View r11, java.util.EnumSet r12, java.util.List r13) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p43.b(float[], android.view.View, java.util.EnumSet, java.util.List):android.view.View");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static View c(View view, List list, float[] fArr) {
        boolean z = view instanceof oa2;
        ay1 ay1Var = ay1.l;
        ay1 pointerEvents = z ? ((oa2) view).getPointerEvents() : ay1Var;
        if (!view.isEnabled()) {
            int ordinal = pointerEvents.ordinal();
            if (ordinal == 2) {
                pointerEvents = ay1.i;
            } else if (ordinal == 3) {
                pointerEvents = ay1.j;
            }
        }
        int ordinal2 = pointerEvents.ordinal();
        if (ordinal2 == 0) {
            return null;
        }
        n43 n43Var = n43.i;
        if (ordinal2 != 1) {
            n43 n43Var2 = n43.h;
            if (ordinal2 == 2) {
                EnumSet of = EnumSet.of(n43Var2);
                of.getClass();
                View b2 = b(fArr, view, of, list);
                if (b2 != null && list != null) {
                    list.add(new o43(view, view.getId()));
                }
                return b2;
            }
            if (pointerEvents != ay1Var) {
                wg0.t("ReactNative", "Unknown pointer event type: " + pointerEvents);
            }
            if ((view instanceof a72) && d(view, fArr[0], fArr[1])) {
                float f = fArr[0];
                float f2 = fArr[1];
                if (((a72) view).d()) {
                    if (list != null) {
                        list.add(new o43(view, view.getId()));
                        return view;
                    }
                }
            }
            EnumSet of2 = EnumSet.of(n43Var2, n43Var);
            of2.getClass();
            View b3 = b(fArr, view, of2, list);
            if (b3 != null && list != null) {
                list.add(new o43(view, view.getId()));
            }
            return b3;
        }
        EnumSet of3 = EnumSet.of(n43Var);
        of3.getClass();
        View b4 = b(fArr, view, of3, list);
        if (b4 != null) {
            if (list != null) {
                list.add(new o43(view, view.getId()));
            }
            return b4;
        }
        if (!(view instanceof z62) || !d(view, fArr[0], fArr[1]) || ((z62) view).b(fArr[0], fArr[1]) == view.getId()) {
            return null;
        }
        if (list != null) {
            list.add(new o43(view, view.getId()));
        }
        return view;
    }

    public static boolean d(View view, float f, float f2) {
        ad2 ad2Var = view instanceof ad2 ? (ad2) view : null;
        Rect hitSlopRect = ad2Var != null ? ad2Var.getHitSlopRect() : null;
        return hitSlopRect != null ? f >= ((float) (-hitSlopRect.left)) && f < ((float) (view.getWidth() + hitSlopRect.right)) && f2 >= ((float) (-hitSlopRect.top)) && f2 < ((float) (view.getHeight() + hitSlopRect.bottom)) : f >= 0.0f && f < ((float) view.getWidth()) && f2 >= 0.0f && f2 < ((float) view.getHeight());
    }
}
