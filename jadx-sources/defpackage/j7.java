package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import expo.modules.kotlin.exception.DynamicCastException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.SingleType;
import io.github.expo.kolibri.binary.BinaryTag;
import java.io.File;
import java.net.URI;
import java.net.URL;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class j7 extends gb0 {
    public final /* synthetic */ int a;

    public /* synthetic */ j7(int i) {
        this.a = i;
    }

    public static Color g(double[] dArr) {
        if (dArr.length < 3) {
            throw new hi0(jv1.d(dArr.length, "Color components array must contain at least 3 values (red, green, blue), but got "), (Throwable) null);
        }
        Double valueOf = 3 < dArr.length ? Double.valueOf(dArr[3]) : null;
        double doubleValue = valueOf != null ? valueOf.doubleValue() : 1.0d;
        dt dtVar = et.a;
        return f73.k0((float) dArr[0], (float) dArr[1], (float) dArr[2], (float) doubleValue);
    }

    public static Color h(ReadableMap readableMap, xa xaVar) {
        ReactApplicationContext f = xaVar.b.f();
        if (f == null) {
            ya.i("The app context should be created with valid react context.");
            return null;
        }
        Context applicationContext = f.getApplicationContext();
        applicationContext.getClass();
        if (Build.VERSION.SDK_INT >= 26) {
            Color colorInstance = ColorPropConverter.getColorInstance(readableMap, applicationContext);
            if (colorInstance != null) {
                return colorInstance;
            }
            throw new UnexpectedException("ColorPropConverter returned null for a non-null color value.", null);
        }
        Integer color = ColorPropConverter.getColor(readableMap, applicationContext);
        if (color == null) {
            throw new UnexpectedException("ColorPropConverter returned null for a non-null color value.", null);
        }
        int intValue = color.intValue();
        dt dtVar = et.a;
        return f73.l0(intValue);
    }

    public static Color i(String str) {
        float f;
        float f2;
        float f3;
        String obj = yx2.f1(str).toString();
        Locale locale = Locale.ROOT;
        String lowerCase = obj.toLowerCase(locale);
        lowerCase.getClass();
        List list = (List) nt.a.get(lowerCase);
        if (list != null) {
            dt dtVar = et.a;
            return f73.k0(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue(), ((Number) list.get(2)).floatValue(), ((Number) list.get(3)).floatValue());
        }
        Color color = null;
        Color k0 = null;
        if (lowerCase.length() > 0 && pa3.v(lowerCase.charAt(0), '#', false)) {
            jp0 a = nt.g.a(lowerCase);
            if (a != null) {
                String z0 = gy2.z0(2, (CharSequence) ((vj1) a.O0()).get(1));
                pa3.d(16);
                int parseInt = Integer.parseInt(z0, 16);
                String z02 = gy2.z0(2, (CharSequence) ((vj1) a.O0()).get(2));
                pa3.d(16);
                int parseInt2 = Integer.parseInt(z02, 16);
                String z03 = gy2.z0(2, (CharSequence) ((vj1) a.O0()).get(3));
                pa3.d(16);
                int parseInt3 = Integer.parseInt(z03, 16);
                dt dtVar2 = et.a;
                k0 = f73.k0(parseInt / 255.0f, parseInt2 / 255.0f, parseInt3 / 255.0f, 1.0f);
            } else {
                jp0 a2 = nt.h.a(lowerCase);
                if (a2 != null) {
                    String z04 = gy2.z0(2, (CharSequence) ((vj1) a2.O0()).get(1));
                    pa3.d(16);
                    int parseInt4 = Integer.parseInt(z04, 16);
                    String z05 = gy2.z0(2, (CharSequence) ((vj1) a2.O0()).get(2));
                    pa3.d(16);
                    int parseInt5 = Integer.parseInt(z05, 16);
                    String z06 = gy2.z0(2, (CharSequence) ((vj1) a2.O0()).get(3));
                    pa3.d(16);
                    int parseInt6 = Integer.parseInt(z06, 16);
                    String z07 = gy2.z0(2, (CharSequence) ((vj1) a2.O0()).get(4));
                    pa3.d(16);
                    int parseInt7 = Integer.parseInt(z07, 16);
                    dt dtVar3 = et.a;
                    k0 = f73.k0(parseInt4 / 255.0f, parseInt5 / 255.0f, parseInt6 / 255.0f, parseInt7 / 255.0f);
                } else {
                    jp0 a3 = nt.i.a(lowerCase);
                    if (a3 != null) {
                        String str2 = (String) ((vj1) a3.O0()).get(1);
                        pa3.d(16);
                        long parseLong = Long.parseLong(str2, 16);
                        dt dtVar4 = et.a;
                        k0 = f73.k0(((int) ((parseLong >> 24) & 255)) / 255.0f, ((int) ((parseLong >> 16) & 255)) / 255.0f, ((int) ((parseLong >> 8) & 255)) / 255.0f, ((int) (parseLong & 255)) / 255.0f);
                    }
                }
            }
            if (k0 != null) {
                return k0;
            }
            dt dtVar5 = et.a;
            return f73.l0(Color.parseColor(lowerCase));
        }
        String lowerCase2 = yx2.f1(lowerCase).toString().toLowerCase(locale);
        lowerCase2.getClass();
        jp0 a4 = nt.b.a(lowerCase2);
        if (a4 == null) {
            a4 = nt.c.a(lowerCase2);
        }
        if (a4 != null) {
            float d = nt.d((String) ((vj1) a4.O0()).get(1));
            float d2 = nt.d((String) ((vj1) a4.O0()).get(2));
            float d3 = nt.d((String) ((vj1) a4.O0()).get(3));
            CharSequence charSequence = (CharSequence) ((vj1) a4.O0()).get(4);
            float c = nt.c((String) (charSequence.length() != 0 ? charSequence : null));
            dt dtVar6 = et.a;
            color = f73.k0(d, d2, d3, c);
        } else {
            jp0 a5 = nt.d.a(lowerCase2);
            if (a5 == null) {
                a5 = nt.e.a(lowerCase2);
            }
            if (a5 != null) {
                float parseFloat = Float.parseFloat((String) ((vj1) a5.O0()).get(1));
                float parseFloat2 = Float.parseFloat((String) ((vj1) a5.O0()).get(2)) / 100.0f;
                float parseFloat3 = Float.parseFloat((String) ((vj1) a5.O0()).get(3)) / 100.0f;
                CharSequence charSequence2 = (CharSequence) ((vj1) a5.O0()).get(4);
                color = nt.a(parseFloat, a21.k(parseFloat2), a21.k(parseFloat3), nt.c((String) (charSequence2.length() != 0 ? charSequence2 : null)));
            } else {
                jp0 a6 = nt.f.a(lowerCase2);
                if (a6 != null) {
                    float parseFloat4 = Float.parseFloat((String) ((vj1) a6.O0()).get(1));
                    float parseFloat5 = Float.parseFloat((String) ((vj1) a6.O0()).get(2)) / 100.0f;
                    float parseFloat6 = Float.parseFloat((String) ((vj1) a6.O0()).get(3)) / 100.0f;
                    CharSequence charSequence3 = (CharSequence) ((vj1) a6.O0()).get(4);
                    if (charSequence3.length() == 0) {
                        charSequence3 = null;
                    }
                    float c2 = nt.c((String) charSequence3);
                    float k = a21.k(parseFloat5);
                    float k2 = a21.k(parseFloat6);
                    float f4 = k + k2;
                    if (f4 > 1.0f) {
                        k /= f4;
                    }
                    if (f4 > 1.0f) {
                        k2 /= f4;
                    }
                    Color a7 = nt.a(parseFloat4, 1.0f, 0.5f, 1.0f);
                    dt dtVar7 = et.a;
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 26) {
                        f = a7.red();
                    } else {
                        dt dtVar8 = a7 instanceof dt ? (dt) a7 : null;
                        if (dtVar8 == null) {
                            dtVar8 = et.a;
                        }
                        f = dtVar8.a;
                    }
                    float f5 = (1.0f - k) - k2;
                    float f6 = (f * f5) + k;
                    if (i >= 26) {
                        f2 = a7.green();
                    } else {
                        dt dtVar9 = a7 instanceof dt ? (dt) a7 : null;
                        if (dtVar9 == null) {
                            dtVar9 = et.a;
                        }
                        f2 = dtVar9.b;
                    }
                    float f7 = (f2 * f5) + k;
                    if (i >= 26) {
                        f3 = a7.blue();
                    } else {
                        dt dtVar10 = a7 instanceof dt ? (dt) a7 : null;
                        if (dtVar10 == null) {
                            dtVar10 = et.a;
                        }
                        f3 = dtVar10.c;
                    }
                    color = f73.k0(a21.k(f6), a21.k(f7), a21.k((f3 * f5) + k), c2);
                }
            }
        }
        if (color != null) {
            return color;
        }
        dt dtVar11 = et.a;
        return f73.l0(Color.parseColor(lowerCase));
    }

    @Override // defpackage.n63
    public final ExpectedType b() {
        switch (this.a) {
            case 0:
                return new ExpectedType(qy.D);
            case 1:
                return new ExpectedType(new SingleType(qy.l, null), new SingleType(qy.p, null), new SingleType(qy.w, new ExpectedType[]{new ExpectedType(qy.k)}), new SingleType(qy.t, null));
            case 2:
                return new ExpectedType(new SingleType(qy.l, null), new SingleType(qy.p, null));
            case 3:
                return new ExpectedType(qy.k);
            case 4:
                return new ExpectedType(qy.p);
            case BinaryTag.DOUBLE /* 5 */:
                return new ExpectedType(qy.p);
            case BinaryTag.LIST /* 6 */:
                return new ExpectedType(qy.p);
            case BinaryTag.MAP /* 7 */:
                return new ExpectedType(qy.t);
            case 8:
                return new ExpectedType(qy.p);
            default:
                return new ExpectedType(qy.p);
        }
    }

    @Override // defpackage.ss1, defpackage.n63
    public boolean c() {
        switch (this.a) {
            case 1:
                return false;
            case 2:
                return false;
            case 3:
                return false;
            case 4:
                return false;
            case BinaryTag.DOUBLE /* 5 */:
                return false;
            case BinaryTag.LIST /* 6 */:
                return false;
            case BinaryTag.MAP /* 7 */:
                return false;
            case 8:
                return false;
            case 9:
                return false;
            default:
                return super.c();
        }
    }

    @Override // defpackage.gb0
    public final Object e(Object obj, xa xaVar, boolean z) {
        Instant ofEpochMilli;
        ZoneId systemDefault;
        ZonedDateTime atZone;
        LocalDate localDate;
        LocalDate parse;
        Path path;
        DateTimeFormatter unused;
        int i = 0;
        switch (this.a) {
            case 0:
                return obj;
            case 1:
                if (obj instanceof Integer) {
                    int intValue = ((Number) obj).intValue();
                    dt dtVar = et.a;
                    return f73.l0(intValue);
                }
                if (obj instanceof String) {
                    return i((String) obj);
                }
                if (obj instanceof double[]) {
                    return g((double[]) obj);
                }
                if (obj instanceof ReadableMap) {
                    return h((ReadableMap) obj, xaVar);
                }
                throw new UnexpectedException("Unknown argument type: " + ah2.a.b(obj.getClass()), null);
            case 2:
                if (obj instanceof String) {
                    unused = DateTimeFormatter.ISO_DATE_TIME;
                    parse = LocalDate.parse((CharSequence) obj, DateTimeFormatter.ISO_DATE_TIME);
                    parse.getClass();
                    return parse;
                }
                if (!(obj instanceof Long)) {
                    throw new UnexpectedException("Unknown argument type: " + ah2.a.b(obj.getClass()), null);
                }
                ofEpochMilli = Instant.ofEpochMilli(((Number) obj).longValue());
                systemDefault = ZoneId.systemDefault();
                atZone = ofEpochMilli.atZone(systemDefault);
                localDate = atZone.toLocalDate();
                localDate.getClass();
                return localDate;
            case 3:
                return new ab0(n20.j0(((Double) obj).doubleValue()));
            case 4:
                return new File((String) obj);
            case BinaryTag.DOUBLE /* 5 */:
                URI create = URI.create((String) obj);
                create.getClass();
                return create;
            case BinaryTag.LIST /* 6 */:
                path = Paths.get((String) obj, new String[0]);
                path.getClass();
                return path;
            case BinaryTag.MAP /* 7 */:
                ((ReadableMap) obj).toHashMap();
                return new jj1(i);
            case 8:
                return new URL((String) obj);
            default:
                return Uri.parse((String) obj);
        }
    }

    @Override // defpackage.gb0
    public final Object f(Dynamic dynamic, xa xaVar, boolean z) {
        LocalDate parse;
        Instant ofEpochMilli;
        ZoneId systemDefault;
        ZonedDateTime atZone;
        LocalDate localDate;
        Path path;
        Uri parse2;
        DateTimeFormatter unused;
        int i = 0;
        switch (this.a) {
            case 0:
                switch (i7.a[dynamic.getType().ordinal()]) {
                    case 1:
                        return Boolean.valueOf(dynamic.asBoolean());
                    case 2:
                        return Double.valueOf(dynamic.asDouble());
                    case 3:
                        String asString = dynamic.asString();
                        if (asString != null) {
                            return asString;
                        }
                        throw new DynamicCastException(ah2.a.b(String.class));
                    case 4:
                        ReadableMap asMap = dynamic.asMap();
                        if (asMap != null) {
                            return asMap.toHashMap();
                        }
                        throw new DynamicCastException(ah2.a.b(ReadableMap.class));
                    case BinaryTag.DOUBLE /* 5 */:
                        ReadableArray asArray = dynamic.asArray();
                        if (asArray != null) {
                            return asArray.toArrayList();
                        }
                        throw new DynamicCastException(ah2.a.b(ReadableArray.class));
                    case BinaryTag.LIST /* 6 */:
                        throw new hi0(26);
                    default:
                        ka1.a();
                        return null;
                }
            case 1:
                int i2 = mt.a[dynamic.getType().ordinal()];
                if (i2 == 1) {
                    int asDouble = (int) dynamic.asDouble();
                    dt dtVar = et.a;
                    return f73.l0(asDouble);
                }
                if (i2 == 2) {
                    String asString2 = dynamic.asString();
                    if (asString2 != null) {
                        return i(asString2);
                    }
                    throw new DynamicCastException(ah2.a.b(String.class));
                }
                if (i2 != 3) {
                    if (i2 == 4) {
                        ReadableMap asMap2 = dynamic.asMap();
                        if (asMap2 != null) {
                            return h(asMap2, xaVar);
                        }
                        throw new DynamicCastException(ah2.a.b(ReadableMap.class));
                    }
                    throw new UnexpectedException("Unknown argument type: " + dynamic.getType(), null);
                }
                ReadableArray asArray2 = dynamic.asArray();
                if (asArray2 == null) {
                    throw new DynamicCastException(ah2.a.b(ReadableArray.class));
                }
                ArrayList<Object> arrayList = asArray2.toArrayList();
                ArrayList arrayList2 = new ArrayList(ws.T(arrayList));
                for (Object obj : arrayList) {
                    obj.getClass();
                    arrayList2.add((Double) obj);
                }
                double[] dArr = new double[arrayList2.size()];
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    dArr[i] = ((Number) it.next()).doubleValue();
                    i++;
                }
                return g(dArr);
            case 2:
                int i3 = wz.a[dynamic.getType().ordinal()];
                if (i3 == 1) {
                    String asString3 = dynamic.asString();
                    unused = DateTimeFormatter.ISO_DATE_TIME;
                    parse = LocalDate.parse(asString3, DateTimeFormatter.ISO_DATE_TIME);
                    parse.getClass();
                    return parse;
                }
                if (i3 != 2) {
                    throw new UnexpectedException("Unknown argument type: " + dynamic.getType(), null);
                }
                ofEpochMilli = Instant.ofEpochMilli((long) dynamic.asDouble());
                systemDefault = ZoneId.systemDefault();
                atZone = ofEpochMilli.atZone(systemDefault);
                localDate = atZone.toLocalDate();
                localDate.getClass();
                return localDate;
            case 3:
                if (dynamic.getType() == ReadableType.Number) {
                    return new ab0(n20.j0(dynamic.asDouble()));
                }
                ya.r("Expected a number, but received ", dynamic.getType());
                return null;
            case 4:
                String asString4 = dynamic.asString();
                if (asString4 != null) {
                    return new File(asString4);
                }
                throw new bs("Cannot convert " + dynamic.getType() + " to File", (Throwable) null);
            case BinaryTag.DOUBLE /* 5 */:
                URI create = URI.create(dynamic.asString());
                create.getClass();
                return create;
            case BinaryTag.LIST /* 6 */:
                path = Paths.get(dynamic.asString(), new String[0]);
                path.getClass();
                return path;
            case BinaryTag.MAP /* 7 */:
                ReadableMap asMap3 = dynamic.asMap();
                if (asMap3 == null) {
                    throw new DynamicCastException(ah2.a.b(ReadableMap.class));
                }
                asMap3.toHashMap();
                return new jj1(i);
            case 8:
                return new URL(dynamic.asString());
            default:
                String asString5 = dynamic.asString();
                if (asString5 == null || (parse2 = Uri.parse(asString5)) == null) {
                    throw new DynamicCastException(ah2.a.b(Uri.class));
                }
                return parse2;
        }
    }
}
