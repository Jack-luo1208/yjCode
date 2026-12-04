package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.facebook.imagepipeline.nativecode.Bitmaps;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class sf implements py1 {
    public static final Bitmap.Config a = Bitmap.Config.ARGB_8888;
    public static Method b;

    @Override // defpackage.py1
    public j10 a(Bitmap bitmap, px1 px1Var) {
        Bitmap.Config config = bitmap.getConfig();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (config == null) {
            config = a;
        }
        j10 a2 = px1Var.a(width, height, config);
        try {
            d((Bitmap) a2.u(), bitmap);
            return a2.clone();
        } finally {
            a2.close();
        }
    }

    @Override // defpackage.py1
    public gm b() {
        return null;
    }

    public void c(Bitmap bitmap) {
    }

    public final void d(Bitmap bitmap, Bitmap bitmap2) {
        if (bitmap.getConfig() == bitmap2.getConfig()) {
            try {
                if (b == null) {
                    int i = Bitmaps.a;
                    b = Bitmaps.class.getDeclaredMethod("copyBitmap", Bitmap.class, Bitmap.class);
                }
                b.invoke(null, bitmap, bitmap2);
            } catch (ClassNotFoundException e) {
                w82.l("Wrong Native code setup, reflection failed.", e);
                return;
            } catch (IllegalAccessException e2) {
                w82.l("Wrong Native code setup, reflection failed.", e2);
                return;
            } catch (NoSuchMethodException e3) {
                w82.l("Wrong Native code setup, reflection failed.", e3);
                return;
            } catch (InvocationTargetException e4) {
                w82.l("Wrong Native code setup, reflection failed.", e4);
                return;
            }
        } else {
            new Canvas(bitmap).drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
        }
        c(bitmap);
    }

    @Override // defpackage.py1
    public final String getName() {
        return "Unknown postprocessor";
    }
}
