package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class e92 extends pt0 {
    public static final Matrix I = new Matrix();
    public o21 A;
    public d92 B;
    public tw C;
    public int D;
    public boolean E;
    public ReadableMap F;
    public float G;
    public zy0 H;
    public final b0 o;
    public final Object p;
    public final ArrayList q;
    public bz0 r;
    public bz0 s;
    public Drawable t;
    public le u;
    public int v;
    public gm2 w;
    public Shader.TileMode x;
    public boolean y;
    public b92 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e92(v23 v23Var, b0 b0Var, Object obj) {
        super(v23Var);
        v23Var.getClass();
        Resources resources = v23Var.getResources();
        ot0 ot0Var = new ot0();
        ot0Var.a = resources;
        fm2 fm2Var = ot0.h;
        ot0Var.b = fm2Var;
        ot0Var.c = fm2Var;
        ot0Var.d = fm2Var;
        ot0Var.e = fm2Var;
        ot0Var.f = ot0.i;
        ot0Var.g = null;
        kk2 kk2Var = new kk2();
        kk2Var.a = 2;
        kk2Var.c = 0;
        kk2Var.d = false;
        float[] fArr = new float[8];
        kk2Var.b = fArr;
        Arrays.fill(fArr, 0.0f);
        kk2Var.d = true;
        ot0Var.g = kk2Var;
        nt0 nt0Var = new nt0(ot0Var);
        setHierarchy(nt0Var);
        this.o = b0Var;
        this.p = obj;
        this.q = new ArrayList();
        this.w = fm2.i;
        this.x = Shader.TileMode.CLAMP;
        this.D = -1;
        this.G = 1.0f;
        this.H = zy0.i;
        setLegacyVisibilityHandlingEnabled(true);
    }

    public static Unit c(e92 e92Var, Canvas canvas) {
        try {
            super.onDraw(canvas);
        } catch (RuntimeException e) {
            if (e92Var.B != null) {
                Context context = e92Var.getContext();
                context.getClass();
                a21.x((ReactContext) context).a(new ky0(a21.D(e92Var), e92Var.getId(), 1, e.getMessage(), null, 0, 0, 0, 0));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static cy0 d(String str) {
        cy0 cy0Var = cy0.h;
        if (str == null) {
            return cy0Var;
        }
        switch (str.hashCode()) {
            case -1564134880:
                if (str.equals("force-cache")) {
                    return cy0.j;
                }
                return cy0Var;
            case -934641255:
                if (str.equals("reload")) {
                    return cy0.i;
                }
                return cy0Var;
            case 706834161:
                if (str.equals("only-if-cached")) {
                    return cy0.k;
                }
                return cy0Var;
            case 1544803905:
                str.equals("default");
                return cy0Var;
            default:
                return cy0Var;
        }
    }

    private final ki2 getResizeOptions() {
        int round = Math.round(getWidth() * this.G);
        int round2 = Math.round(getHeight() * this.G);
        if (round <= 0 || round2 <= 0) {
            return null;
        }
        return new ki2(round, round2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:208:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e() {
        /*
            Method dump skipped, instructions count: 1260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e92.e():void");
    }

    public final bz0 getImageSource$ReactAndroid() {
        return this.r;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        f00.o(this, canvas, new wa(this, 6, canvas));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i <= 0 || i2 <= 0) {
            return;
        }
        boolean z = true;
        if (!this.y && this.q.size() <= 1 && this.x == Shader.TileMode.CLAMP) {
            z = false;
        }
        this.y = z;
        e();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        f00.a0(this, Integer.valueOf(i));
    }

    public final void setBlurRadius(float f) {
        int c0 = ((int) jo0.c0(f)) / 2;
        this.A = c0 == 0 ? null : new o21(c0);
        this.y = true;
    }

    public final void setBorderColor(int i) {
        f00.b0(this, qi1.i, Integer.valueOf(i));
    }

    public final void setBorderRadius(float f) {
        f00.c0(this, ni.h, Float.isNaN(f) ? null : new df1(jo0.b0(f), ef1.h));
    }

    public final void setBorderWidth(float f) {
        f00.e0(this, qi1.i, Float.valueOf(f));
    }

    public final void setControllerListener(tw twVar) {
        this.C = twVar;
        this.y = true;
        e();
    }

    public final void setDefaultSource(String str) {
        Context context = getContext();
        context.getClass();
        Drawable a = ni2.a(context, str);
        if (a21.h(this.t, a)) {
            return;
        }
        this.t = a;
        this.y = true;
    }

    public final void setFadeDuration(int i) {
        this.D = i;
    }

    public final void setHeaders(ReadableMap readableMap) {
        this.F = readableMap;
    }

    public final void setImageSource$ReactAndroid(bz0 bz0Var) {
        this.r = bz0Var;
    }

    public final void setLoadingIndicatorSource(String str) {
        le leVar;
        Context context = getContext();
        context.getClass();
        Drawable a = ni2.a(context, str);
        if (a != null) {
            leVar = new le(a);
            leVar.m = 0.0f;
            leVar.n = false;
            leVar.k = WorkletsWebSocket.CLOSE_NORMAL;
            leVar.l = true;
        } else {
            leVar = null;
        }
        if (a21.h(this.u, leVar)) {
            return;
        }
        this.u = leVar;
        this.y = true;
    }

    public final void setOverlayColor(int i) {
        if (this.v != i) {
            this.v = i;
            this.y = true;
        }
    }

    public final void setProgressiveRenderingEnabled(boolean z) {
        this.E = z;
    }

    public final void setResizeMethod(zy0 zy0Var) {
        zy0Var.getClass();
        if (this.H != zy0Var) {
            this.H = zy0Var;
            this.y = true;
        }
    }

    public final void setResizeMultiplier(float f) {
        if (Math.abs(this.G - f) > 9.999999747378752E-5d) {
            this.G = f;
            this.y = true;
        }
    }

    public final void setScaleType(gm2 gm2Var) {
        gm2Var.getClass();
        if (this.w != gm2Var) {
            this.w = gm2Var;
            this.y = true;
        }
    }

    public final void setShouldNotifyLoadEvents(boolean z) {
        if (z == (this.B != null)) {
            return;
        }
        if (z) {
            Context context = getContext();
            context.getClass();
            this.B = new d92(a21.x((ReactContext) context), this);
        } else {
            this.B = null;
        }
        this.y = true;
    }

    public final void setSource(ReadableArray readableArray) {
        ArrayList arrayList = new ArrayList();
        cy0 cy0Var = cy0.h;
        if (readableArray == null || readableArray.size() == 0) {
            Context context = getContext();
            context.getClass();
            arrayList.add(new bz0(context, "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mNkYAAAAAYAAjCB0C8AAAAASUVORK5CYII=", cy0Var, 12));
        } else {
            if (readableArray.size() == 1) {
                ReadableMap map = readableArray.getMap(0);
                if (map == null) {
                    w82.r("Required value was null.");
                    return;
                }
                cy0 d = d(map.getString("cache"));
                Context context2 = getContext();
                context2.getClass();
                bz0 bz0Var = new bz0(context2, map.getString("uri"), d, 12);
                if (a21.h(Uri.EMPTY, bz0Var.c)) {
                    map.getString("uri");
                    Context context3 = getContext();
                    context3.getClass();
                    bz0Var = new bz0(context3, "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mNkYAAAAAYAAjCB0C8AAAAASUVORK5CYII=", cy0Var, 12);
                }
                arrayList.add(bz0Var);
            } else {
                int size = readableArray.size();
                for (int i = 0; i < size; i++) {
                    ReadableMap map2 = readableArray.getMap(i);
                    if (map2 != null) {
                        cy0 d2 = d(map2.getString("cache"));
                        Context context4 = getContext();
                        context4.getClass();
                        bz0 bz0Var2 = new bz0(context4, map2.getString("uri"), map2.getDouble("width"), map2.getDouble("height"), d2);
                        if (a21.h(Uri.EMPTY, bz0Var2.c)) {
                            map2.getString("uri");
                            Context context5 = getContext();
                            context5.getClass();
                            bz0Var2 = new bz0(context5, "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mNkYAAAAAYAAjCB0C8AAAAASUVORK5CYII=", cy0Var, 12);
                        }
                        arrayList.add(bz0Var2);
                    }
                }
            }
        }
        ArrayList arrayList2 = this.q;
        if (a21.h(arrayList2, arrayList)) {
            return;
        }
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        this.y = true;
    }

    public final void setTileMode(Shader.TileMode tileMode) {
        tileMode.getClass();
        if (this.x != tileMode) {
            this.x = tileMode;
            this.z = tileMode != Shader.TileMode.CLAMP ? new b92(this) : null;
            this.y = true;
        }
    }
}
