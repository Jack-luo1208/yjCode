package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import expo.modules.kotlin.sharedobjects.SharedObject;
import io.github.expo.kolibri.binary.BinaryTag;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class i9 {
    public final /* synthetic */ int a;
    public int b;
    public Object c;
    public Object d;

    public /* synthetic */ i9(int i) {
        this.a = i;
    }

    public i9(Shader shader, ColorStateList colorStateList, int i) {
        this.a = 1;
        this.c = shader;
        this.d = colorStateList;
        this.b = i;
    }

    public i9(ImageView imageView) {
        this.a = 0;
        this.b = 0;
        this.c = imageView;
    }

    public i9(k32 k32Var, int i, String str) {
        this.a = 5;
        this.c = k32Var;
        this.b = i;
        this.d = str;
    }

    public i9(oc0 oc0Var) {
        this.a = 2;
        this.d = new LinkedHashMap();
        this.b = 0;
        this.c = oc0Var;
    }

    public i9(pk2 pk2Var) {
        this.a = 4;
        this.c = new WeakReference(pk2Var);
        this.b = 1;
        this.d = new LinkedHashMap();
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01e2, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01da, code lost:
    
        if (r13.size() <= 0) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01dc, code lost:
    
        r0 = new defpackage.jp0(r13, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01e3, code lost:
    
        if (r0 == null) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01f5, code lost:
    
        if (r11 == 1) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01f8, code lost:
    
        if (r11 == 2) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01fa, code lost:
    
        r16 = (int[]) r0.i;
        r17 = (float[]) r0.j;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0208, code lost:
    
        if (r10 == 1) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x020a, code lost:
    
        if (r10 == 2) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x020c, code lost:
    
        r0 = android.graphics.Shader.TileMode.CLAMP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x021f, code lost:
    
        r11 = new android.graphics.LinearGradient(r21, r22, r26, r27, r16, r17, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0268, code lost:
    
        return new defpackage.i9(r11, (android.content.res.ColorStateList) null, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0219, code lost:
    
        r0 = android.graphics.Shader.TileMode.MIRROR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x021c, code lost:
    
        r0 = android.graphics.Shader.TileMode.REPEAT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0223, code lost:
    
        r11 = new android.graphics.SweepGradient(r8, r9, (int[]) r0.i, (float[]) r0.j);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0235, code lost:
    
        if (r25 <= 0.0f) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0237, code lost:
    
        r20 = (int[]) r0.i;
        r21 = (float[]) r0.j;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0246, code lost:
    
        if (r10 == 1) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0249, code lost:
    
        if (r10 == 2) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x024b, code lost:
    
        r0 = android.graphics.Shader.TileMode.CLAMP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x025c, code lost:
    
        r11 = new android.graphics.RadialGradient(r8, r9, r25, r20, r21, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0256, code lost:
    
        r0 = android.graphics.Shader.TileMode.MIRROR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0259, code lost:
    
        r0 = android.graphics.Shader.TileMode.REPEAT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0270, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01e7, code lost:
    
        if (r20 == false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01e9, code lost:
    
        r0 = new defpackage.jp0(r6, r5, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01ef, code lost:
    
        r0 = new defpackage.jp0(r6, r12);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.i9 b(android.content.res.Resources r30, int r31, android.content.res.Resources.Theme r32) {
        /*
            Method dump skipped, instructions count: 665
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i9.b(android.content.res.Resources, int, android.content.res.Resources$Theme):i9");
    }

    public static void c(i9 i9Var, oh ohVar) {
        int length = ((int[]) i9Var.d).length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            ((int[]) i9Var.d)[i2] = i;
            zk2.D(i9Var.b, (int[]) i9Var.c, i, ohVar);
            i += 1080;
        }
    }

    public void a() {
        ru ruVar;
        ImageView imageView = (ImageView) this.c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            s90.a(drawable);
        }
        if (drawable == null || (ruVar = (ru) this.d) == null) {
            return;
        }
        d9.e(drawable, ruVar, imageView.getDrawableState());
    }

    public synchronized int d() {
        return ((LinkedHashMap) this.d).size();
    }

    public synchronized ArrayList e(ej ejVar) {
        ArrayList arrayList;
        arrayList = new ArrayList(((LinkedHashMap) this.d).entrySet().size());
        for (Map.Entry entry : ((LinkedHashMap) this.d).entrySet()) {
            if (ejVar.apply(entry.getKey())) {
                arrayList.add(entry);
            }
        }
        return arrayList;
    }

    public synchronized int f() {
        return this.b;
    }

    public boolean g() {
        ColorStateList colorStateList;
        return ((Shader) this.c) == null && (colorStateList = (ColorStateList) this.d) != null && colorStateList.isStateful();
    }

    public void h(AttributeSet attributeSet, int i) {
        int resourceId;
        ImageView imageView = (ImageView) this.c;
        Context context = imageView.getContext();
        int[] iArr = b42.f;
        rz O = rz.O(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) O.j;
        tc3.o(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) O.j, i, 0);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = bq1.v(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                s90.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(O.C(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(s90.c(typedArray.getInt(3, -1), null));
            }
            O.R();
        } catch (Throwable th) {
            O.R();
            throw th;
        }
    }

    public synchronized void i(Object obj, Object obj2) {
        Object remove = ((LinkedHashMap) this.d).remove(obj);
        this.b -= remove == null ? 0 : ((oc0) this.c).j(remove);
        ((LinkedHashMap) this.d).put(obj, obj2);
        this.b += ((oc0) this.c).j(obj2);
    }

    public synchronized Object j(Object obj) {
        Object remove;
        remove = ((LinkedHashMap) this.d).remove(obj);
        this.b -= remove == null ? 0 : ((oc0) this.c).j(remove);
        return remove;
    }

    public synchronized ArrayList k(az1 az1Var) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = ((LinkedHashMap) this.d).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (az1Var.apply(entry.getKey())) {
                arrayList.add(entry.getValue());
                int i = this.b;
                Object value = entry.getValue();
                this.b = i - (value == null ? 0 : ((oc0) this.c).j(value));
                it.remove();
            }
        }
        return arrayList;
    }

    public SharedObject l(int i) {
        SharedObject sharedObject;
        synchronized (this) {
            Pair pair = (Pair) ((LinkedHashMap) this.d).get(new ir2(i));
            sharedObject = pair != null ? (SharedObject) pair.h : null;
        }
        return sharedObject;
    }

    public String toString() {
        switch (this.a) {
            case BinaryTag.DOUBLE /* 5 */:
                StringBuilder sb = new StringBuilder();
                if (((k32) this.c) == k32.HTTP_1_0) {
                    sb.append("HTTP/1.0");
                } else {
                    sb.append("HTTP/1.1");
                }
                sb.append(' ');
                sb.append(this.b);
                sb.append(' ');
                sb.append((String) this.d);
                return sb.toString();
            default:
                return super.toString();
        }
    }
}
