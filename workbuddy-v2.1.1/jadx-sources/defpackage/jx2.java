package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.Xml;
import java.io.IOException;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class jx2 {
    public final int a;
    public final vq2 b;
    public final int[][] c;
    public final vq2[] d;
    public final ix2 e;
    public final ix2 f;
    public final ix2 g;
    public final ix2 h;

    public jx2(rw0 rw0Var) {
        this.a = rw0Var.b;
        this.b = (vq2) rw0Var.c;
        this.c = (int[][]) rw0Var.d;
        this.d = (vq2[]) rw0Var.e;
        this.e = (ix2) rw0Var.f;
        this.f = (ix2) rw0Var.g;
        this.g = (ix2) rw0Var.h;
        this.h = (ix2) rw0Var.i;
    }

    public static void a(rw0 rw0Var, Context context, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) {
        int depth = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == 1) {
                return;
            }
            int depth2 = xmlResourceParser.getDepth();
            if (depth2 < depth && next == 3) {
                return;
            }
            if (next == 2 && depth2 <= depth && xmlResourceParser.getName().equals("item")) {
                Resources resources = context.getResources();
                int[] iArr = a42.x;
                TypedArray obtainAttributes = theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
                vq2 a = vq2.a(context, obtainAttributes.getResourceId(0, 0), obtainAttributes.getResourceId(1, 0)).a();
                obtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr2 = new int[attributeCount];
                int i = 0;
                for (int i2 = 0; i2 < attributeCount; i2++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i2);
                    if (attributeNameResource != R.attr.shapeAppearance && attributeNameResource != R.attr.shapeAppearanceOverlay) {
                        int i3 = i + 1;
                        if (!attributeSet.getAttributeBooleanValue(i2, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr2[i] = attributeNameResource;
                        i = i3;
                    }
                }
                rw0Var.a(StateSet.trimStateSet(iArr2, i), a);
            }
        }
    }

    public static jx2 b(Context context, TypedArray typedArray, int i) {
        XmlResourceParser xml;
        int next;
        int resourceId = typedArray.getResourceId(i, 0);
        if (resourceId == 0 || !Objects.equals(context.getResources().getResourceTypeName(resourceId), "xml")) {
            return null;
        }
        rw0 rw0Var = new rw0(1);
        rw0Var.d();
        try {
            xml = context.getResources().getXml(resourceId);
        } catch (Resources.NotFoundException | IOException | XmlPullParserException unused) {
            rw0Var.d();
        }
        try {
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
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
                a(rw0Var, context, xml, asAttributeSet, context.getTheme());
            }
            xml.close();
            if (rw0Var.b == 0) {
                return null;
            }
            return new jx2(rw0Var);
        } catch (Throwable th) {
            if (xml != null) {
                try {
                    xml.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final vq2 c() {
        vq2 vq2Var = this.b;
        ix2 ix2Var = this.h;
        ix2 ix2Var2 = this.g;
        ix2 ix2Var3 = this.f;
        ix2 ix2Var4 = this.e;
        if (ix2Var4 == null && ix2Var3 == null && ix2Var2 == null && ix2Var == null) {
            return vq2Var;
        }
        uq2 g = vq2Var.g();
        if (ix2Var4 != null) {
            g.e = ix2Var4.b;
        }
        if (ix2Var3 != null) {
            g.f = ix2Var3.b;
        }
        if (ix2Var2 != null) {
            g.h = ix2Var2.b;
        }
        if (ix2Var != null) {
            g.g = ix2Var.b;
        }
        return g.a();
    }

    public final boolean d() {
        ix2 ix2Var;
        ix2 ix2Var2;
        ix2 ix2Var3;
        ix2 ix2Var4;
        return this.a > 1 || ((ix2Var = this.e) != null && ix2Var.a > 1) || (((ix2Var2 = this.f) != null && ix2Var2.a > 1) || (((ix2Var3 = this.g) != null && ix2Var3.a > 1) || ((ix2Var4 = this.h) != null && ix2Var4.a > 1)));
    }
}
