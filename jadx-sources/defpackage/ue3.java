package defpackage;

import android.graphics.Matrix;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class ue3 extends aq1 {
    public static boolean u = true;
    public static boolean v = true;
    public static boolean w = true;
    public static boolean x = true;

    public void G0(View view, int i, int i2, int i3, int i4) {
        if (w) {
            try {
                view.setLeftTopRightBottom(i, i2, i3, i4);
            } catch (NoSuchMethodError unused) {
                w = false;
            }
        }
    }

    public void H0(View view, int i) {
        if (Build.VERSION.SDK_INT != 28) {
            if (x) {
                try {
                    view.setTransitionVisibility(i);
                    return;
                } catch (NoSuchMethodError unused) {
                    x = false;
                    return;
                }
            }
            return;
        }
        if (!aq1.t) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                aq1.s = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused2) {
                Log.i("ViewUtilsApi19", "fetchViewFlagsField: ");
            }
            aq1.t = true;
        }
        Field field = aq1.s;
        if (field != null) {
            try {
                aq1.s.setInt(view, (field.getInt(view) & (-13)) | i);
            } catch (IllegalAccessException unused3) {
            }
        }
    }

    public void I0(View view, Matrix matrix) {
        if (u) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                u = false;
            }
        }
    }

    public void J0(ViewGroup viewGroup, Matrix matrix) {
        if (v) {
            try {
                viewGroup.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                v = false;
            }
        }
    }
}
