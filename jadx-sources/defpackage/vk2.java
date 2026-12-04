package defpackage;

import android.graphics.Point;
import android.os.Build;
import android.view.RoundedCorner;
import android.view.View;
import android.view.WindowInsets;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class vk2 {
    public static final float a = 1.0f - (((float) Math.sqrt(2.0d)) / 2.0f);

    public static final kb0 a(View view, kb0 kb0Var, ArrayList arrayList, qx qxVar) {
        view.getClass();
        qxVar.getClass();
        if (qxVar == qx.h || arrayList == null || Build.VERSION.SDK_INT < 31) {
            return kb0Var;
        }
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        float f = iArr[0];
        float f2 = iArr[1];
        float width = f + view.getWidth();
        float height = f2 + view.getHeight();
        float min = Math.min(view.getWidth(), view.getHeight()) / 2.0f;
        if (qxVar == qx.i) {
            return kb0.a(kb0Var, Math.max(kb0Var.a, Math.max(b(arrayList, f, width, f2, height, min, 0), b(arrayList, f, width, f2, height, min, 1))), 0.0f, Math.max(kb0Var.c, Math.max(b(arrayList, f, width, f2, height, min, 3), b(arrayList, f, width, f2, height, min, 2))), 0.0f, 10);
        }
        return kb0.a(kb0Var, 0.0f, Math.max(kb0Var.b, Math.max(b(arrayList, f, width, f2, height, min, 1), b(arrayList, f, width, f2, height, min, 2))), 0.0f, Math.max(kb0Var.d, Math.max(b(arrayList, f, width, f2, height, min, 0), b(arrayList, f, width, f2, height, min, 3))), 5);
    }

    public static final float b(List list, float f, float f2, float f3, float f4, float f5, int i) {
        int radius;
        Point center;
        RoundedCorner j = ek2.j(list.get(i));
        if (j == null) {
            return 0.0f;
        }
        radius = j.getRadius();
        float f6 = radius;
        center = j.getCenter();
        center.getClass();
        if (i == 0 || i == 3) {
            f2 = center.x - f6;
        } else {
            f = center.x + f6;
        }
        return jo0.X(Math.max(Math.min(f6 - Math.max(f - f2, (i == 0 || i == 1) ? f3 - (center.y - f6) : (center.y + f6) - f4), f5), 0.0f) * a);
    }

    public static final ArrayList c(View view) {
        WindowInsets rootWindowInsets;
        RoundedCorner roundedCorner;
        view.getClass();
        if (Build.VERSION.SDK_INT < 31 || (rootWindowInsets = view.getRootWindowInsets()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(4);
        for (int i = 0; i < 4; i++) {
            roundedCorner = rootWindowInsets.getRoundedCorner(i);
            arrayList.add(roundedCorner);
        }
        return arrayList;
    }
}
