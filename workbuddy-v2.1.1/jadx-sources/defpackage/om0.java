package defpackage;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.os.Build;
import android.util.Log;
import com.facebook.react.bridge.ReactApplicationContext;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lom0;", "Lqn1;", "<init>", "()V", "Lun1;", "a", "()Lun1;", "expo-font_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public class om0 extends qn1 {
    public static final void d(qf2 qf2Var, om0 om0Var, String str, Typeface typeface) {
        v72 v72Var = v72.e;
        v72Var.getClass();
        if (typeface != null) {
            v72Var.b.put(str, typeface);
        }
        Set J0 = us.J0(e(qf2Var, om0Var));
        J0.add(str);
        qf2Var.h = us.G0(J0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final List e(qf2 qf2Var, om0 om0Var) {
        List list = (List) qf2Var.h;
        if (list != null) {
            return list;
        }
        ReactApplicationContext f = om0Var.b().b.f();
        if (f == null) {
            throw new bs(16);
        }
        AssetManager assets = f.getAssets();
        Pattern compile = Pattern.compile("^(.+?)(_bold|_italic|_bold_italic)?\\.(ttf|otf)$");
        compile.getClass();
        Set K0 = us.K0(v72.e.b.keySet());
        String[] list2 = assets.list("fonts/");
        zc0 zc0Var = null;
        if (list2 != null) {
            ArrayList arrayList = new ArrayList();
            for (String str : list2) {
                str.getClass();
                Matcher matcher = compile.matcher(str);
                matcher.getClass();
                jp0 jp0Var = !matcher.find(0) ? null : new jp0(matcher, str);
                String str2 = jp0Var != null ? (String) ((vj1) jp0Var.O0()).get(1) : null;
                if (str2 != null) {
                    arrayList.add(str2);
                }
            }
            zc0Var = arrayList;
        }
        if (zc0Var == null) {
            zc0Var = zc0.h;
        }
        Set J0 = us.J0(K0);
        at.W(J0, zc0Var);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : J0) {
            if (!yx2.M0((String) obj)) {
                arrayList2.add(obj);
            }
        }
        qf2Var.h = arrayList2;
        return arrayList2;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0250 A[Catch: all -> 0x02bc, TryCatch #2 {all -> 0x02bc, blocks: (B:3:0x0030, B:6:0x0066, B:9:0x00be, B:86:0x00ed, B:89:0x00f2, B:92:0x00ff, B:93:0x00f7, B:11:0x0105, B:14:0x011c, B:16:0x0186, B:19:0x01d4, B:45:0x0214, B:48:0x0219, B:51:0x023b, B:52:0x021e, B:21:0x0241, B:23:0x0250, B:25:0x02b1, B:30:0x0260, B:32:0x0268, B:33:0x0272, B:35:0x0278, B:36:0x0282, B:38:0x0288, B:39:0x0292, B:41:0x0298, B:42:0x02a6, B:55:0x020e, B:59:0x01bb, B:62:0x01c0, B:65:0x01cd, B:66:0x01c5, B:69:0x01b6, B:70:0x012f, B:72:0x0137, B:73:0x0141, B:75:0x0147, B:76:0x0151, B:78:0x0157, B:79:0x0161, B:81:0x0167, B:82:0x0179, B:96:0x00e8, B:100:0x00a5, B:103:0x00aa, B:106:0x00b7, B:107:0x00af, B:110:0x00a0, B:111:0x0053, B:113:0x0059, B:114:0x005d, B:57:0x01a6, B:84:0x00d8, B:44:0x01ee, B:98:0x0090), top: B:2:0x0030, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0260 A[Catch: all -> 0x02bc, TryCatch #2 {all -> 0x02bc, blocks: (B:3:0x0030, B:6:0x0066, B:9:0x00be, B:86:0x00ed, B:89:0x00f2, B:92:0x00ff, B:93:0x00f7, B:11:0x0105, B:14:0x011c, B:16:0x0186, B:19:0x01d4, B:45:0x0214, B:48:0x0219, B:51:0x023b, B:52:0x021e, B:21:0x0241, B:23:0x0250, B:25:0x02b1, B:30:0x0260, B:32:0x0268, B:33:0x0272, B:35:0x0278, B:36:0x0282, B:38:0x0288, B:39:0x0292, B:41:0x0298, B:42:0x02a6, B:55:0x020e, B:59:0x01bb, B:62:0x01c0, B:65:0x01cd, B:66:0x01c5, B:69:0x01b6, B:70:0x012f, B:72:0x0137, B:73:0x0141, B:75:0x0147, B:76:0x0151, B:78:0x0157, B:79:0x0161, B:81:0x0167, B:82:0x0179, B:96:0x00e8, B:100:0x00a5, B:103:0x00aa, B:106:0x00b7, B:107:0x00af, B:110:0x00a0, B:111:0x0053, B:113:0x0059, B:114:0x005d, B:57:0x01a6, B:84:0x00d8, B:44:0x01ee, B:98:0x0090), top: B:2:0x0030, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.qn1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.un1 a() {
        /*
            Method dump skipped, instructions count: 705
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om0.a():un1");
    }

    public final Typeface f(String str, String str2) {
        ByteBuffer c;
        ReactApplicationContext f = b().b.f();
        if (f == null) {
            throw new bs(16);
        }
        fn0 P0 = h10.P0(str2, str, f);
        Typeface typeface = null;
        if (Build.VERSION.SDK_INT >= 29 && (c = P0.c()) != null) {
            try {
                typeface = ij.b(c);
            } catch (IOException e) {
                Log.w("ExpoFontLoader", "Couldn't build the weights of '" + str + "' from its `wght` axis, so `fontWeight` won't apply to it — it renders at the font's default weight throughout. Load a separate static font file for each weight you need.", e);
            } catch (RuntimeException e2) {
                Log.e("ExpoFontLoader", "expo-font couldn't build the weights of '" + str + "' because of an internal error, so `fontWeight` won't apply to it. Please report this at https://github.com/expo/expo/issues.", e2);
            }
        }
        return typeface == null ? P0.a() : typeface;
    }
}
