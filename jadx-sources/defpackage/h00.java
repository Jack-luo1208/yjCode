package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class h00 extends View {
    public final Paint h;
    public final HashMap i;
    public final HashMap j;
    public final Paint k;
    public List l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h00(v23 v23Var) {
        super(v23Var);
        v23Var.getClass();
        Paint paint = new Paint();
        this.h = paint;
        this.i = new HashMap();
        this.j = new HashMap();
        Paint paint2 = new Paint();
        this.k = paint2;
        this.l = new ArrayList();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(6.0f);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(-859248897);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        for (Object obj : this.i.values()) {
            obj.getClass();
            t43 t43Var = (t43) obj;
            int i = t43Var.c;
            Paint paint = this.h;
            paint.setColor(i);
            canvas.drawRect(t43Var.b, paint);
            int i2 = t43Var.a;
            g00 g00Var = new g00(i2, 0, this);
            Integer valueOf = Integer.valueOf(i2);
            HashMap hashMap = this.j;
            if (!hashMap.containsKey(valueOf)) {
                hashMap.put(Integer.valueOf(i2), g00Var);
                UiThreadUtil.runOnUiThread(g00Var, 2000L);
            }
        }
        Iterator it = this.l.iterator();
        while (it.hasNext()) {
            canvas.drawRect((RectF) it.next(), this.k);
        }
    }

    public final void setHighlightedElementsRectangles(List<RectF> list) {
        list.getClass();
        this.l = list;
        invalidate();
    }

    public final void setTraceUpdates(List<t43> list) {
        list.getClass();
        for (t43 t43Var : list) {
            int i = t43Var.a;
            Integer valueOf = Integer.valueOf(i);
            HashMap hashMap = this.j;
            if (hashMap.containsKey(valueOf)) {
                Runnable runnable = (Runnable) hashMap.get(Integer.valueOf(i));
                if (runnable != null) {
                    UiThreadUtil.removeOnUiThread(runnable);
                }
                hashMap.remove(Integer.valueOf(i));
            }
            this.i.put(Integer.valueOf(i), t43Var);
        }
        invalidate();
    }
}
