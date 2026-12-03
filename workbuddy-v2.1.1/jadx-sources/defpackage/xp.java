package defpackage;

import android.net.Uri;
import android.view.ViewParent;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.swmansion.reanimated.NativeProxy;
import com.swmansion.reanimated.nativeProxy.EventHandler;
import com.swmansion.rnscreens.ScreenFragment;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.modules.v2.sharedobjects.SharedClassId;
import io.github.expo.modules.v2.sharedobjects.SharedObjectRegistry;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class xp implements Function1 {
    public final /* synthetic */ int h;

    public /* synthetic */ xp(int i) {
        this.h = i;
    }

    public /* synthetic */ xp(o62 o62Var, int i) {
        this.h = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit nativeCallGuard$lambda$0;
        ViewParent endViewTransitions$lambda$9;
        Class isScreenContainer$lambda$12;
        SharedClassId reserve$lambda$1;
        int i = 0;
        switch (this.h) {
            case 0:
                ((Object[]) obj).getClass();
                return Unit.INSTANCE;
            case 1:
                tx txVar = (tx) obj;
                if (txVar instanceof xx) {
                    return (xx) txVar;
                }
                return null;
            case 2:
                r63 r63Var = (r63) obj;
                r63Var.getClass();
                return r63Var.toString();
            case 3:
                Enum r9 = (Enum) obj;
                r9.getClass();
                return jv1.g("'", r9.name(), "'");
            case 4:
                nativeCallGuard$lambda$0 = EventHandler.nativeCallGuard$lambda$0((jr0) obj);
                return nativeCallGuard$lambda$0;
            case BinaryTag.DOUBLE /* 5 */:
                obj.getClass();
                throw new ClassCastException();
            case BinaryTag.LIST /* 6 */:
                obj.getClass();
                throw new ClassCastException();
            case BinaryTag.MAP /* 7 */:
                obj.getClass();
                throw new ClassCastException();
            case 8:
                n93 n93Var = (n93) obj;
                n93Var.getClass();
                return Boolean.valueOf(n93Var.isFile());
            case 9:
                Pair pair = (Pair) obj;
                pair.getClass();
                File file = (File) pair.h;
                String path = ((File) pair.i).getPath();
                path.getClass();
                return Boolean.valueOf(gy2.D0(path, file.getCanonicalPath() + "/", false));
            case 10:
                ut0 ut0Var = (ut0) obj;
                ut0Var.getClass();
                int i2 = ut0Var.h;
                return Boolean.valueOf((i2 == 3 || i2 == 1 || i2 == 5) && !ut0Var.M);
            case 11:
                xn1 xn1Var = (xn1) obj;
                xn1Var.getClass();
                return xn1Var.c.f;
            case 12:
                File file2 = (File) obj;
                file2.getClass();
                return new o31(Uri.fromFile(file2));
            case 13:
                endViewTransitions$lambda$9 = NativeProxy.endViewTransitions$lambda$9((ViewParent) obj);
                return endViewTransitions$lambda$9;
            case 14:
                isScreenContainer$lambda$12 = NativeProxy.isScreenContainer$lambda$12((Class) obj);
                return isScreenContainer$lambda$12;
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                aj2 aj2Var = (aj2) obj;
                aj2Var.getClass();
                return String.valueOf(aj2Var.h);
            case 16:
                Class cls = (Class) obj;
                cls.getClass();
                return new rv1(new oc0(cls), false, null);
            case 17:
                Class cls2 = (Class) obj;
                cls2.getClass();
                return new rv1(new oc0(cls2), true, null);
            case 18:
                ((Class) obj).getClass();
                return new ConcurrentHashMap();
            case 19:
                ((Class) obj).getClass();
                return new ConcurrentHashMap();
            case 20:
                Map map = (Map) obj;
                map.getClass();
                return map;
            case 21:
                obj.getClass();
                throw new ClassCastException();
            case 22:
                obj.getClass();
                throw new ClassCastException();
            case 23:
                kd2 kd2Var = (kd2) obj;
                lj1[] lj1VarArr = ReadableMapBuffer.k;
                kd2Var.getClass();
                StringBuilder sb = new StringBuilder();
                int i3 = kd2Var.a;
                ReadableMapBuffer readableMapBuffer = kd2Var.b;
                ByteBuffer byteBuffer = readableMapBuffer.h;
                sb.append(readableMapBuffer.h.getShort(i3) & 65535);
                sb.append('=');
                switch (kd2Var.f().ordinal()) {
                    case 0:
                        kd2Var.a(lj1.h);
                        sb.append(readableMapBuffer.h.getInt(i3 + 4) == 1);
                        break;
                    case 1:
                        sb.append(kd2Var.c());
                        break;
                    case 2:
                        sb.append(kd2Var.b());
                        break;
                    case 3:
                        sb.append('\"');
                        sb.append(kd2Var.e());
                        sb.append('\"');
                        break;
                    case 4:
                        sb.append(kd2Var.d().toString());
                        break;
                    case BinaryTag.DOUBLE /* 5 */:
                        kd2Var.a(lj1.m);
                        sb.append(byteBuffer.getLong(i3 + 4));
                        break;
                    case BinaryTag.LIST /* 6 */:
                        kd2Var.a(lj1.n);
                        int i4 = byteBuffer.getInt(i3 + 4) + readableMapBuffer.k(readableMapBuffer.j);
                        int[] iArr = new int[byteBuffer.getInt(i3 + 8) / 4];
                        ByteBuffer order = byteBuffer.duplicate().order(byteBuffer.order());
                        order.position(i4);
                        order.asIntBuffer().get(iArr);
                        String arrays = Arrays.toString(iArr);
                        arrays.getClass();
                        sb.append(arrays);
                        break;
                    case BinaryTag.MAP /* 7 */:
                        kd2Var.a(lj1.o);
                        int i5 = byteBuffer.getInt(i3 + 4) + readableMapBuffer.k(readableMapBuffer.j);
                        double[] dArr = new double[byteBuffer.getInt(i3 + 8) / 8];
                        ByteBuffer order2 = byteBuffer.duplicate().order(byteBuffer.order());
                        order2.position(i5);
                        order2.asDoubleBuffer().get(dArr);
                        String arrays2 = Arrays.toString(dArr);
                        arrays2.getClass();
                        sb.append(arrays2);
                        break;
                    case 8:
                        kd2Var.a(lj1.p);
                        ArrayList arrayList = new ArrayList();
                        int i6 = byteBuffer.getInt(i3 + 4) + readableMapBuffer.k(readableMapBuffer.j);
                        int i7 = byteBuffer.getInt(i3 + 8);
                        while (i < i7) {
                            int i8 = byteBuffer.getInt(i6 + i);
                            int i9 = i + 4;
                            arrayList.add(readableMapBuffer.c(i6 + i9));
                            i = i9 + i8;
                        }
                        sb.append(arrayList.toString());
                        break;
                    default:
                        ka1.a();
                        return null;
                }
                return sb;
            case 24:
                en2 en2Var = (en2) obj;
                en2Var.getClass();
                return Boolean.valueOf(((ScreenFragment) en2Var).a0().getActivityState() == km2.h);
            case 25:
                en2 en2Var2 = (en2) obj;
                en2Var2.getClass();
                return Boolean.valueOf(en2Var2.c());
            case 26:
                zp2 zp2Var = (zp2) obj;
                zp2Var.getClass();
                return zp2Var.iterator();
            case 27:
                return obj;
            case 28:
                return Boolean.valueOf(obj == null);
            default:
                reserve$lambda$1 = SharedObjectRegistry.reserve$lambda$1((Class) obj);
                return reserve$lambda$1;
        }
    }
}
