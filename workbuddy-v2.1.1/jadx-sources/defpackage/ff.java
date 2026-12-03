package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Xml;
import java.io.IOException;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ff {
    public final ef a;
    public final ef b = new ef();
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final int i;
    public final int j;
    public final int k;
    public int l;

    public ff(Context context, ef efVar) {
        AttributeSet attributeSet;
        int i;
        int next;
        ef efVar2 = efVar == null ? new ef() : efVar;
        int i2 = efVar2.h;
        if (i2 != 0) {
            try {
                XmlResourceParser xml = context.getResources().getXml(i2);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                if (!TextUtils.equals(xml.getName(), "badge")) {
                    throw new XmlPullParserException("Must have a <" + ((Object) "badge") + "> start tag");
                }
                AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
                attributeSet = asAttributeSet;
                i = asAttributeSet.getStyleAttribute();
            } catch (IOException | XmlPullParserException e) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load badge resource ID #0x" + Integer.toHexString(i2));
                notFoundException.initCause(e);
                throw notFoundException;
            }
        } else {
            attributeSet = null;
            i = 0;
        }
        TypedArray Y = pa3.Y(context, attributeSet, a42.c, R.attr.badgeStyle, i == 0 ? R.style.Widget_MaterialComponents_Badge : i, new int[0]);
        Resources resources = context.getResources();
        this.c = Y.getDimensionPixelSize(5, -1);
        this.i = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_horizontal_edge_offset);
        this.j = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_text_horizontal_edge_offset);
        this.d = Y.getDimensionPixelSize(15, -1);
        this.e = Y.getDimension(13, resources.getDimension(R.dimen.m3_badge_size));
        this.g = Y.getDimension(18, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.f = Y.getDimension(4, resources.getDimension(R.dimen.m3_badge_size));
        this.h = Y.getDimension(14, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.k = Y.getInt(25, 1);
        this.l = Y.getInt(2, 0);
        ef efVar3 = this.b;
        int i3 = efVar2.p;
        efVar3.p = i3 == -2 ? 255 : i3;
        int i4 = efVar2.r;
        if (i4 != -2) {
            efVar3.r = i4;
        } else {
            boolean hasValue = Y.hasValue(24);
            ef efVar4 = this.b;
            if (hasValue) {
                efVar4.r = Y.getInt(24, 0);
            } else {
                efVar4.r = -1;
            }
        }
        String str = efVar2.q;
        if (str != null) {
            this.b.q = str;
        } else if (Y.hasValue(8)) {
            this.b.q = Y.getString(8);
        }
        ef efVar5 = this.b;
        efVar5.v = efVar2.v;
        CharSequence charSequence = efVar2.w;
        efVar5.w = charSequence == null ? context.getString(R.string.mtrl_badge_numberless_content_description) : charSequence;
        ef efVar6 = this.b;
        int i5 = efVar2.x;
        efVar6.x = i5 == 0 ? R.plurals.mtrl_badge_content_description : i5;
        int i6 = efVar2.y;
        efVar6.y = i6 == 0 ? R.string.mtrl_exceed_max_badge_number_content_description : i6;
        Boolean bool = efVar2.A;
        efVar6.A = Boolean.valueOf(bool == null || bool.booleanValue());
        ef efVar7 = this.b;
        int i7 = efVar2.s;
        efVar7.s = i7 == -2 ? Y.getInt(22, -2) : i7;
        ef efVar8 = this.b;
        int i8 = efVar2.t;
        efVar8.t = i8 == -2 ? Y.getInt(23, -2) : i8;
        ef efVar9 = this.b;
        Integer num = efVar2.l;
        efVar9.l = Integer.valueOf(num == null ? Y.getResourceId(6, R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num.intValue());
        ef efVar10 = this.b;
        Integer num2 = efVar2.m;
        efVar10.m = Integer.valueOf(num2 == null ? Y.getResourceId(7, 0) : num2.intValue());
        ef efVar11 = this.b;
        Integer num3 = efVar2.n;
        efVar11.n = Integer.valueOf(num3 == null ? Y.getResourceId(16, R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num3.intValue());
        ef efVar12 = this.b;
        Integer num4 = efVar2.o;
        efVar12.o = Integer.valueOf(num4 == null ? Y.getResourceId(17, 0) : num4.intValue());
        ef efVar13 = this.b;
        Integer num5 = efVar2.i;
        efVar13.i = Integer.valueOf(num5 == null ? f00.D(context, Y, 1).getDefaultColor() : num5.intValue());
        ef efVar14 = this.b;
        Integer num6 = efVar2.k;
        efVar14.k = Integer.valueOf(num6 == null ? Y.getResourceId(9, R.style.TextAppearance_MaterialComponents_Badge) : num6.intValue());
        Integer num7 = efVar2.j;
        if (num7 != null) {
            this.b.j = num7;
        } else {
            boolean hasValue2 = Y.hasValue(10);
            ef efVar15 = this.b;
            if (hasValue2) {
                efVar15.j = Integer.valueOf(f00.D(context, Y, 10).getDefaultColor());
            } else {
                int intValue = efVar15.k.intValue();
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(intValue, b42.x);
                obtainStyledAttributes.getDimension(0, 0.0f);
                ColorStateList D = f00.D(context, obtainStyledAttributes, 3);
                f00.D(context, obtainStyledAttributes, 4);
                f00.D(context, obtainStyledAttributes, 5);
                obtainStyledAttributes.getInt(2, 0);
                obtainStyledAttributes.getInt(1, 1);
                int i9 = obtainStyledAttributes.hasValue(12) ? 12 : 10;
                obtainStyledAttributes.getResourceId(i9, 0);
                obtainStyledAttributes.getString(i9);
                obtainStyledAttributes.getBoolean(14, false);
                f00.D(context, obtainStyledAttributes, 6);
                obtainStyledAttributes.getFloat(7, 0.0f);
                obtainStyledAttributes.getFloat(8, 0.0f);
                obtainStyledAttributes.getFloat(9, 0.0f);
                obtainStyledAttributes.recycle();
                TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(intValue, a42.z);
                obtainStyledAttributes2.hasValue(0);
                obtainStyledAttributes2.getFloat(0, 0.0f);
                if (Build.VERSION.SDK_INT >= 26) {
                    obtainStyledAttributes2.getString(obtainStyledAttributes2.hasValue(3) ? 3 : 1);
                }
                obtainStyledAttributes2.recycle();
                this.b.j = Integer.valueOf(D.getDefaultColor());
            }
        }
        ef efVar16 = this.b;
        Integer num8 = efVar2.z;
        efVar16.z = Integer.valueOf(num8 == null ? Y.getInt(3, 8388661) : num8.intValue());
        ef efVar17 = this.b;
        Integer num9 = efVar2.B;
        efVar17.B = Integer.valueOf(num9 == null ? Y.getDimensionPixelSize(12, resources.getDimensionPixelSize(R.dimen.mtrl_badge_long_text_horizontal_padding)) : num9.intValue());
        ef efVar18 = this.b;
        Integer num10 = efVar2.C;
        efVar18.C = Integer.valueOf(num10 == null ? Y.getDimensionPixelSize(11, resources.getDimensionPixelSize(R.dimen.m3_badge_with_text_vertical_padding)) : num10.intValue());
        ef efVar19 = this.b;
        Integer num11 = efVar2.D;
        efVar19.D = Integer.valueOf(num11 == null ? Y.getDimensionPixelOffset(19, 0) : num11.intValue());
        ef efVar20 = this.b;
        Integer num12 = efVar2.E;
        efVar20.E = Integer.valueOf(num12 == null ? Y.getDimensionPixelOffset(26, 0) : num12.intValue());
        ef efVar21 = this.b;
        Integer num13 = efVar2.F;
        efVar21.F = Integer.valueOf(num13 == null ? Y.getDimensionPixelOffset(20, efVar21.D.intValue()) : num13.intValue());
        ef efVar22 = this.b;
        Integer num14 = efVar2.G;
        efVar22.G = Integer.valueOf(num14 == null ? Y.getDimensionPixelOffset(27, efVar22.E.intValue()) : num14.intValue());
        ef efVar23 = this.b;
        Integer num15 = efVar2.J;
        efVar23.J = Integer.valueOf(num15 == null ? Y.getDimensionPixelOffset(21, 0) : num15.intValue());
        ef efVar24 = this.b;
        Integer num16 = efVar2.H;
        efVar24.H = Integer.valueOf(num16 == null ? 0 : num16.intValue());
        ef efVar25 = this.b;
        Integer num17 = efVar2.I;
        efVar25.I = Integer.valueOf(num17 == null ? 0 : num17.intValue());
        ef efVar26 = this.b;
        Boolean bool2 = efVar2.K;
        efVar26.K = Boolean.valueOf(bool2 == null ? Y.getBoolean(0, false) : bool2.booleanValue());
        Y.recycle();
        Locale locale = efVar2.u;
        ef efVar27 = this.b;
        if (locale == null) {
            efVar27.u = Locale.getDefault(Locale.Category.FORMAT);
        } else {
            efVar27.u = locale;
        }
        this.a = efVar2;
    }

    public final boolean a() {
        return this.b.q != null;
    }
}
