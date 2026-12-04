package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import java.util.ArrayDeque;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class tb3 extends kb3 {
    public static final PorterDuff.Mode q = PorterDuff.Mode.SRC_IN;
    public rb3 i;
    public PorterDuffColorFilter j;
    public ColorFilter k;
    public boolean l;
    public boolean m;
    public final float[] n;
    public final Matrix o;
    public final Rect p;

    public tb3() {
        this.m = true;
        this.n = new float[9];
        this.o = new Matrix();
        this.p = new Rect();
        rb3 rb3Var = new rb3();
        rb3Var.c = null;
        rb3Var.d = q;
        rb3Var.b = new qb3();
        this.i = rb3Var;
    }

    public tb3(rb3 rb3Var) {
        this.m = true;
        this.n = new float[9];
        this.o = new Matrix();
        this.p = new Rect();
        this.i = rb3Var;
        this.j = a(rb3Var.c, rb3Var.d);
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.h;
        if (drawable == null) {
            return false;
        }
        drawable.canApplyTheme();
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.p;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.k;
        if (colorFilter == null) {
            colorFilter = this.j;
        }
        Matrix matrix = this.o;
        canvas.getMatrix(matrix);
        float[] fArr = this.n;
        matrix.getValues(fArr);
        float abs = Math.abs(fArr[0]);
        float abs2 = Math.abs(fArr[4]);
        float abs3 = Math.abs(fArr[1]);
        float abs4 = Math.abs(fArr[3]);
        if (abs3 != 0.0f || abs4 != 0.0f) {
            abs = 1.0f;
            abs2 = 1.0f;
        }
        int width = (int) (rect.width() * abs);
        int min = Math.min(2048, width);
        int min2 = Math.min(2048, (int) (rect.height() * abs2));
        if (min <= 0 || min2 <= 0) {
            return;
        }
        int save = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && getLayoutDirection() == 1) {
            canvas.translate(rect.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        rb3 rb3Var = this.i;
        Bitmap bitmap = rb3Var.f;
        if (bitmap == null || min != bitmap.getWidth() || min2 != rb3Var.f.getHeight()) {
            rb3Var.f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
            rb3Var.k = true;
        }
        boolean z = this.m;
        rb3 rb3Var2 = this.i;
        if (!z) {
            rb3Var2.f.eraseColor(0);
            Canvas canvas2 = new Canvas(rb3Var2.f);
            qb3 qb3Var = rb3Var2.b;
            qb3Var.a(qb3Var.g, qb3.p, canvas2, min, min2);
        } else if (rb3Var2.k || rb3Var2.g != rb3Var2.c || rb3Var2.h != rb3Var2.d || rb3Var2.j != rb3Var2.e || rb3Var2.i != rb3Var2.b.getRootAlpha()) {
            rb3 rb3Var3 = this.i;
            rb3Var3.f.eraseColor(0);
            Canvas canvas3 = new Canvas(rb3Var3.f);
            qb3 qb3Var2 = rb3Var3.b;
            qb3Var2.a(qb3Var2.g, qb3.p, canvas3, min, min2);
            rb3 rb3Var4 = this.i;
            rb3Var4.g = rb3Var4.c;
            rb3Var4.h = rb3Var4.d;
            rb3Var4.i = rb3Var4.b.getRootAlpha();
            rb3Var4.j = rb3Var4.e;
            rb3Var4.k = false;
        }
        rb3 rb3Var5 = this.i;
        if (rb3Var5.b.getRootAlpha() >= 255 && colorFilter == null) {
            paint = null;
        } else {
            if (rb3Var5.l == null) {
                Paint paint2 = new Paint();
                rb3Var5.l = paint2;
                paint2.setFilterBitmap(true);
            }
            rb3Var5.l.setAlpha(rb3Var5.b.getRootAlpha());
            rb3Var5.l.setColorFilter(colorFilter);
            paint = rb3Var5.l;
        }
        canvas.drawBitmap(rb3Var5.f, (Rect) null, rect, paint);
        canvas.restoreToCount(save);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.h;
        return drawable != null ? drawable.getAlpha() : this.i.b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.h;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return this.i.getChangingConfigurations() | super.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.h;
        return drawable != null ? drawable.getColorFilter() : this.k;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.h != null) {
            return new sb3(this.h.getConstantState());
        }
        this.i.a = getChangingConfigurations();
        return this.i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.h;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.i.b.i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.h;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.i.b.h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.h;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int i;
        char c;
        int i2;
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        rb3 rb3Var = this.i;
        rb3Var.b = new qb3();
        TypedArray R = n20.R(resources, theme, attributeSet, n20.a);
        rb3 rb3Var2 = this.i;
        qb3 qb3Var = rb3Var2.b;
        int i3 = !n20.K(xmlPullParser, "tintMode") ? -1 : R.getInt(6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        if (i3 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i3 != 5) {
            if (i3 != 9) {
                switch (i3) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        rb3Var2.d = mode;
        ColorStateList colorStateList = null;
        int i4 = 1;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "tint") != null) {
            TypedValue typedValue = new TypedValue();
            R.getValue(1, typedValue);
            int i5 = typedValue.type;
            if (i5 == 2) {
                w82.s("Failed to resolve attribute at index 1: ", typedValue);
                return;
            }
            if (i5 < 28 || i5 > 31) {
                Resources resources2 = R.getResources();
                int resourceId = R.getResourceId(1, 0);
                ThreadLocal threadLocal = kt.a;
                try {
                    colorStateList = kt.a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception e) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e);
                }
            } else {
                colorStateList = ColorStateList.valueOf(typedValue.data);
            }
        }
        ColorStateList colorStateList2 = colorStateList;
        if (colorStateList2 != null) {
            rb3Var2.c = colorStateList2;
        }
        boolean z = rb3Var2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = R.getBoolean(5, z);
        }
        rb3Var2.e = z;
        float f = qb3Var.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = R.getFloat(7, f);
        }
        qb3Var.j = f;
        float f2 = qb3Var.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = R.getFloat(8, f2);
        }
        qb3Var.k = f2;
        if (qb3Var.j <= 0.0f) {
            throw new XmlPullParserException(R.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f2 <= 0.0f) {
            throw new XmlPullParserException(R.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        qb3Var.h = R.getDimension(3, qb3Var.h);
        float dimension = R.getDimension(2, qb3Var.i);
        qb3Var.i = dimension;
        if (qb3Var.h <= 0.0f) {
            throw new XmlPullParserException(R.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(R.getPositionDescription() + "<vector> tag requires height > 0");
        }
        float alpha = qb3Var.getAlpha();
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
            alpha = R.getFloat(4, alpha);
        }
        qb3Var.setAlpha(alpha);
        String string = R.getString(0);
        if (string != null) {
            qb3Var.m = string;
            qb3Var.o.put(string, qb3Var);
        }
        R.recycle();
        rb3Var.a = getChangingConfigurations();
        rb3Var.k = true;
        rb3 rb3Var3 = this.i;
        qb3 qb3Var2 = rb3Var3.b;
        ArrayDeque arrayDeque = new ArrayDeque();
        nb3 nb3Var = qb3Var2.g;
        fc fcVar = qb3Var2.o;
        arrayDeque.push(nb3Var);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z2 = true;
        while (eventType != i4 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                nb3 nb3Var2 = (nb3) arrayDeque.peek();
                i = depth;
                if ("path".equals(name)) {
                    mb3 mb3Var = new mb3();
                    mb3Var.e = 0.0f;
                    mb3Var.g = 1.0f;
                    mb3Var.h = 1.0f;
                    mb3Var.i = 0.0f;
                    mb3Var.j = 1.0f;
                    mb3Var.k = 0.0f;
                    Paint.Cap cap = Paint.Cap.BUTT;
                    mb3Var.l = cap;
                    Paint.Join join = Paint.Join.MITER;
                    mb3Var.m = join;
                    mb3Var.n = 4.0f;
                    TypedArray R2 = n20.R(resources, theme, attributeSet, n20.c);
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        String string2 = R2.getString(0);
                        if (string2 != null) {
                            mb3Var.b = string2;
                        }
                        String string3 = R2.getString(2);
                        if (string3 != null) {
                            mb3Var.a = ij.i(string3);
                        }
                        mb3Var.f = n20.H(R2, xmlPullParser, theme, "fillColor", 1);
                        float f3 = mb3Var.h;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                            f3 = R2.getFloat(12, f3);
                        }
                        mb3Var.h = f3;
                        int i6 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? R2.getInt(8, -1) : -1;
                        mb3Var.l = i6 != 0 ? i6 != 1 ? i6 != 2 ? mb3Var.l : Paint.Cap.SQUARE : Paint.Cap.ROUND : cap;
                        int i7 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? R2.getInt(9, -1) : -1;
                        mb3Var.m = i7 != 0 ? i7 != 1 ? i7 != 2 ? mb3Var.m : Paint.Join.BEVEL : Paint.Join.ROUND : join;
                        float f4 = mb3Var.n;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                            f4 = R2.getFloat(10, f4);
                        }
                        mb3Var.n = f4;
                        mb3Var.d = n20.H(R2, xmlPullParser, theme, "strokeColor", 3);
                        float f5 = mb3Var.g;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                            f5 = R2.getFloat(11, f5);
                        }
                        mb3Var.g = f5;
                        float f6 = mb3Var.e;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                            f6 = R2.getFloat(4, f6);
                        }
                        mb3Var.e = f6;
                        float f7 = mb3Var.j;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                            f7 = R2.getFloat(6, f7);
                        }
                        mb3Var.j = f7;
                        float f8 = mb3Var.k;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                            f8 = R2.getFloat(7, f8);
                        }
                        mb3Var.k = f8;
                        float f9 = mb3Var.i;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                            f9 = R2.getFloat(5, f9);
                        }
                        mb3Var.i = f9;
                        int i8 = mb3Var.c;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                            i8 = R2.getInt(13, i8);
                        }
                        mb3Var.c = i8;
                    }
                    R2.recycle();
                    nb3Var2.b.add(mb3Var);
                    if (mb3Var.getPathName() != null) {
                        fcVar.put(mb3Var.getPathName(), mb3Var);
                    }
                    rb3Var3.a = rb3Var3.a;
                    z2 = false;
                    c = '\b';
                } else {
                    c = '\b';
                    if ("clip-path".equals(name)) {
                        lb3 lb3Var = new lb3();
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                            TypedArray R3 = n20.R(resources, theme, attributeSet, n20.d);
                            String string4 = R3.getString(0);
                            if (string4 != null) {
                                lb3Var.b = string4;
                            }
                            String string5 = R3.getString(1);
                            if (string5 != null) {
                                lb3Var.a = ij.i(string5);
                            }
                            lb3Var.c = !n20.K(xmlPullParser, "fillType") ? 0 : R3.getInt(2, 0);
                            R3.recycle();
                        }
                        nb3Var2.b.add(lb3Var);
                        if (lb3Var.getPathName() != null) {
                            fcVar.put(lb3Var.getPathName(), lb3Var);
                        }
                        rb3Var3.a = rb3Var3.a;
                    } else if ("group".equals(name)) {
                        nb3 nb3Var3 = new nb3();
                        TypedArray R4 = n20.R(resources, theme, attributeSet, n20.b);
                        float f10 = nb3Var3.c;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                            f10 = R4.getFloat(5, f10);
                        }
                        nb3Var3.c = f10;
                        nb3Var3.d = R4.getFloat(1, nb3Var3.d);
                        nb3Var3.e = R4.getFloat(2, nb3Var3.e);
                        float f11 = nb3Var3.f;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                            f11 = R4.getFloat(3, f11);
                        }
                        nb3Var3.f = f11;
                        float f12 = nb3Var3.g;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                            f12 = R4.getFloat(4, f12);
                        }
                        nb3Var3.g = f12;
                        float f13 = nb3Var3.h;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                            f13 = R4.getFloat(6, f13);
                        }
                        nb3Var3.h = f13;
                        float f14 = nb3Var3.i;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                            f14 = R4.getFloat(7, f14);
                        }
                        nb3Var3.i = f14;
                        String string6 = R4.getString(0);
                        if (string6 != null) {
                            nb3Var3.k = string6;
                        }
                        nb3Var3.c();
                        R4.recycle();
                        nb3Var2.b.add(nb3Var3);
                        arrayDeque.push(nb3Var3);
                        if (nb3Var3.getGroupName() != null) {
                            fcVar.put(nb3Var3.getGroupName(), nb3Var3);
                        }
                        rb3Var3.a = rb3Var3.a;
                    }
                }
                i2 = 1;
            } else {
                i = depth;
                c = '\b';
                i2 = 1;
                if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                    arrayDeque.pop();
                }
            }
            eventType = xmlPullParser.next();
            i4 = i2;
            depth = i;
        }
        if (z2) {
            throw new XmlPullParserException("no path defined");
        }
        this.j = a(rb3Var.c, rb3Var.d);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.h;
        return drawable != null ? drawable.isAutoMirrored() : this.i.e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.h;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        rb3 rb3Var = this.i;
        if (rb3Var == null) {
            return false;
        }
        qb3 qb3Var = rb3Var.b;
        if (qb3Var.n == null) {
            qb3Var.n = Boolean.valueOf(qb3Var.g.a());
        }
        if (qb3Var.n.booleanValue()) {
            return true;
        }
        ColorStateList colorStateList = this.i.c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.l && super.mutate() == this) {
            rb3 rb3Var = this.i;
            rb3 rb3Var2 = new rb3();
            rb3Var2.c = null;
            rb3Var2.d = q;
            if (rb3Var != null) {
                rb3Var2.a = rb3Var.a;
                qb3 qb3Var = new qb3(rb3Var.b);
                rb3Var2.b = qb3Var;
                if (rb3Var.b.e != null) {
                    qb3Var.e = new Paint(rb3Var.b.e);
                }
                if (rb3Var.b.d != null) {
                    rb3Var2.b.d = new Paint(rb3Var.b.d);
                }
                rb3Var2.c = rb3Var.c;
                rb3Var2.d = rb3Var.d;
                rb3Var2.e = rb3Var.e;
            }
            this.i = rb3Var2;
            this.l = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z;
        PorterDuff.Mode mode;
        Drawable drawable = this.h;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        rb3 rb3Var = this.i;
        ColorStateList colorStateList = rb3Var.c;
        if (colorStateList == null || (mode = rb3Var.d) == null) {
            z = false;
        } else {
            this.j = a(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        qb3 qb3Var = rb3Var.b;
        if (qb3Var.n == null) {
            qb3Var.n = Boolean.valueOf(qb3Var.g.a());
        }
        if (qb3Var.n.booleanValue()) {
            boolean b = rb3Var.b.g.b(iArr);
            rb3Var.k |= b;
            if (b) {
                invalidateSelf();
                return true;
            }
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.i.b.getRootAlpha() != i) {
            this.i.b.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z) {
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.setAutoMirrored(z);
        } else {
            this.i.e = z;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.k = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.setTint(i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
            return;
        }
        rb3 rb3Var = this.i;
        if (rb3Var.c != colorStateList) {
            rb3Var.c = colorStateList;
            this.j = a(colorStateList, rb3Var.d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.setTintMode(mode);
            return;
        }
        rb3 rb3Var = this.i;
        if (rb3Var.d != mode) {
            rb3Var.d = mode;
            this.j = a(rb3Var.c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.h;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }
}
