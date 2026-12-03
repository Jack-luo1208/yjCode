package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.Layout;
import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class bz1 {
    public static final bz1 a = new bz1();
    public static ArrayList b;
    public static ArrayList c;

    public final void a(Layout layout, Canvas canvas, Path path, Paint paint) {
        layout.getClass();
        canvas.getClass();
        if (path != null) {
            if (b == null) {
                b = new ArrayList();
            }
            if (c == null) {
                c = new ArrayList();
            }
        }
        layout.draw(canvas, b, c, path, paint, 0);
    }
}
