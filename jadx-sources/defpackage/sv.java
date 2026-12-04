package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.BinaryTag;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sv {
    public static final int[] d = {0, 4, 8};
    public static final SparseIntArray e;
    public static final SparseIntArray f;
    public final HashMap a = new HashMap();
    public final boolean b = true;
    public final HashMap c = new HashMap();

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        e = sparseIntArray;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        f = sparseIntArray2;
        sparseIntArray.append(81, 25);
        sparseIntArray.append(82, 26);
        sparseIntArray.append(84, 29);
        sparseIntArray.append(85, 30);
        sparseIntArray.append(91, 36);
        sparseIntArray.append(90, 35);
        sparseIntArray.append(62, 4);
        sparseIntArray.append(61, 3);
        sparseIntArray.append(57, 1);
        sparseIntArray.append(59, 91);
        sparseIntArray.append(58, 92);
        sparseIntArray.append(100, 6);
        sparseIntArray.append(WorkletsWebSocket.HTTP_SWITCHING_PROTOCOLS, 7);
        sparseIntArray.append(69, 17);
        sparseIntArray.append(70, 18);
        sparseIntArray.append(71, 19);
        sparseIntArray.append(0, 27);
        sparseIntArray.append(86, 32);
        sparseIntArray.append(87, 33);
        sparseIntArray.append(68, 10);
        sparseIntArray.append(67, 9);
        sparseIntArray.append(105, 13);
        sparseIntArray.append(108, 16);
        sparseIntArray.append(106, 14);
        sparseIntArray.append(103, 11);
        sparseIntArray.append(107, 15);
        sparseIntArray.append(104, 12);
        sparseIntArray.append(94, 40);
        sparseIntArray.append(79, 39);
        sparseIntArray.append(78, 41);
        sparseIntArray.append(93, 42);
        sparseIntArray.append(77, 20);
        sparseIntArray.append(92, 37);
        sparseIntArray.append(66, 5);
        sparseIntArray.append(80, 87);
        sparseIntArray.append(89, 87);
        sparseIntArray.append(83, 87);
        sparseIntArray.append(60, 87);
        sparseIntArray.append(56, 87);
        sparseIntArray.append(5, 24);
        sparseIntArray.append(7, 28);
        sparseIntArray.append(23, 31);
        sparseIntArray.append(24, 8);
        sparseIntArray.append(6, 34);
        sparseIntArray.append(8, 2);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(4, 21);
        sparseIntArray.append(95, 95);
        sparseIntArray.append(72, 96);
        sparseIntArray.append(2, 22);
        sparseIntArray.append(13, 43);
        sparseIntArray.append(26, 44);
        sparseIntArray.append(21, 45);
        sparseIntArray.append(22, 46);
        sparseIntArray.append(20, 60);
        sparseIntArray.append(18, 47);
        sparseIntArray.append(19, 48);
        sparseIntArray.append(14, 49);
        sparseIntArray.append(15, 50);
        sparseIntArray.append(16, 51);
        sparseIntArray.append(17, 52);
        sparseIntArray.append(25, 53);
        sparseIntArray.append(96, 54);
        sparseIntArray.append(73, 55);
        sparseIntArray.append(97, 56);
        sparseIntArray.append(74, 57);
        sparseIntArray.append(98, 58);
        sparseIntArray.append(75, 59);
        sparseIntArray.append(63, 61);
        sparseIntArray.append(65, 62);
        sparseIntArray.append(64, 63);
        sparseIntArray.append(28, 64);
        sparseIntArray.append(120, 65);
        sparseIntArray.append(35, 66);
        sparseIntArray.append(121, 67);
        sparseIntArray.append(WorkletsWebSocket.RSV_BITS, 79);
        sparseIntArray.append(1, 38);
        sparseIntArray.append(111, 68);
        sparseIntArray.append(99, 69);
        sparseIntArray.append(76, 70);
        sparseIntArray.append(110, 97);
        sparseIntArray.append(32, 71);
        sparseIntArray.append(30, 72);
        sparseIntArray.append(31, 73);
        sparseIntArray.append(33, 74);
        sparseIntArray.append(29, 75);
        sparseIntArray.append(113, 76);
        sparseIntArray.append(88, 77);
        sparseIntArray.append(122, 78);
        sparseIntArray.append(55, 80);
        sparseIntArray.append(54, 81);
        sparseIntArray.append(115, 82);
        sparseIntArray.append(119, 83);
        sparseIntArray.append(118, 84);
        sparseIntArray.append(117, 85);
        sparseIntArray.append(116, 86);
        sparseIntArray2.append(84, 6);
        sparseIntArray2.append(84, 7);
        sparseIntArray2.append(0, 27);
        sparseIntArray2.append(88, 13);
        sparseIntArray2.append(91, 16);
        sparseIntArray2.append(89, 14);
        sparseIntArray2.append(86, 11);
        sparseIntArray2.append(90, 15);
        sparseIntArray2.append(87, 12);
        sparseIntArray2.append(77, 40);
        sparseIntArray2.append(70, 39);
        sparseIntArray2.append(69, 41);
        sparseIntArray2.append(76, 42);
        sparseIntArray2.append(68, 20);
        sparseIntArray2.append(75, 37);
        sparseIntArray2.append(59, 5);
        sparseIntArray2.append(71, 87);
        sparseIntArray2.append(74, 87);
        sparseIntArray2.append(72, 87);
        sparseIntArray2.append(56, 87);
        sparseIntArray2.append(55, 87);
        sparseIntArray2.append(5, 24);
        sparseIntArray2.append(7, 28);
        sparseIntArray2.append(23, 31);
        sparseIntArray2.append(24, 8);
        sparseIntArray2.append(6, 34);
        sparseIntArray2.append(8, 2);
        sparseIntArray2.append(3, 23);
        sparseIntArray2.append(4, 21);
        sparseIntArray2.append(78, 95);
        sparseIntArray2.append(63, 96);
        sparseIntArray2.append(2, 22);
        sparseIntArray2.append(13, 43);
        sparseIntArray2.append(26, 44);
        sparseIntArray2.append(21, 45);
        sparseIntArray2.append(22, 46);
        sparseIntArray2.append(20, 60);
        sparseIntArray2.append(18, 47);
        sparseIntArray2.append(19, 48);
        sparseIntArray2.append(14, 49);
        sparseIntArray2.append(15, 50);
        sparseIntArray2.append(16, 51);
        sparseIntArray2.append(17, 52);
        sparseIntArray2.append(25, 53);
        sparseIntArray2.append(79, 54);
        sparseIntArray2.append(64, 55);
        sparseIntArray2.append(80, 56);
        sparseIntArray2.append(65, 57);
        sparseIntArray2.append(81, 58);
        sparseIntArray2.append(66, 59);
        sparseIntArray2.append(58, 62);
        sparseIntArray2.append(57, 63);
        sparseIntArray2.append(28, 64);
        sparseIntArray2.append(104, 65);
        sparseIntArray2.append(34, 66);
        sparseIntArray2.append(105, 67);
        sparseIntArray2.append(95, 79);
        sparseIntArray2.append(1, 38);
        sparseIntArray2.append(96, 98);
        sparseIntArray2.append(94, 68);
        sparseIntArray2.append(82, 69);
        sparseIntArray2.append(67, 70);
        sparseIntArray2.append(32, 71);
        sparseIntArray2.append(30, 72);
        sparseIntArray2.append(31, 73);
        sparseIntArray2.append(33, 74);
        sparseIntArray2.append(29, 75);
        sparseIntArray2.append(97, 76);
        sparseIntArray2.append(73, 77);
        sparseIntArray2.append(106, 78);
        sparseIntArray2.append(54, 80);
        sparseIntArray2.append(53, 81);
        sparseIntArray2.append(99, 82);
        sparseIntArray2.append(103, 83);
        sparseIntArray2.append(102, 84);
        sparseIntArray2.append(WorkletsWebSocket.HTTP_SWITCHING_PROTOCOLS, 85);
        sparseIntArray2.append(100, 86);
        sparseIntArray2.append(93, 97);
    }

    public static int[] c(gf gfVar, String str) {
        int i;
        String[] split = str.split(",");
        Context context = gfVar.getContext();
        int[] iArr = new int[split.length];
        int i2 = 0;
        int i3 = 0;
        while (i2 < split.length) {
            String trim = split[i2].trim();
            Object obj = null;
            try {
                i = s32.class.getField(trim).getInt(null);
            } catch (Exception unused) {
                i = 0;
            }
            if (i == 0) {
                i = context.getResources().getIdentifier(trim, "id", context.getPackageName());
            }
            if (i == 0 && gfVar.isInEditMode() && (gfVar.getParent() instanceof ConstraintLayout)) {
                ConstraintLayout constraintLayout = (ConstraintLayout) gfVar.getParent();
                if (trim != null) {
                    HashMap hashMap = constraintLayout.t;
                    if (hashMap != null && hashMap.containsKey(trim)) {
                        obj = constraintLayout.t.get(trim);
                    }
                } else {
                    constraintLayout.getClass();
                }
                if (obj != null && (obj instanceof Integer)) {
                    i = ((Integer) obj).intValue();
                }
            }
            iArr[i3] = i;
            i2++;
            i3++;
        }
        return i3 != split.length ? Arrays.copyOf(iArr, i3) : iArr;
    }

    public static nv d(Context context, AttributeSet attributeSet, boolean z) {
        int i;
        int i2;
        nv nvVar = new nv();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z ? t32.c : t32.a);
        String[] strArr = f00.c;
        qv qvVar = nvVar.b;
        rv rvVar = nvVar.e;
        pv pvVar = nvVar.c;
        ov ovVar = nvVar.d;
        int[] iArr = d;
        SparseIntArray sparseIntArray = e;
        if (z) {
            mv mvVar = new mv();
            mvVar.a = new int[10];
            mvVar.b = new int[10];
            mvVar.c = 0;
            mvVar.d = new int[10];
            mvVar.e = new float[10];
            mvVar.f = 0;
            mvVar.g = new int[5];
            mvVar.h = new String[5];
            mvVar.i = 0;
            mvVar.j = new int[4];
            mvVar.k = new boolean[4];
            mvVar.l = 0;
            pvVar.getClass();
            ovVar.getClass();
            rvVar.getClass();
            int i3 = 0;
            for (int indexCount = obtainStyledAttributes.getIndexCount(); i3 < indexCount; indexCount = i2) {
                int index = obtainStyledAttributes.getIndex(i3);
                int i4 = i3;
                switch (f.get(index)) {
                    case 2:
                        i2 = indexCount;
                        mvVar.b(2, obtainStyledAttributes.getDimensionPixelSize(index, ovVar.H));
                        continue;
                    case 3:
                    case 4:
                    case 9:
                    case 10:
                    case 25:
                    case 26:
                    case 29:
                    case 30:
                    case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                    case 33:
                    case 35:
                    case 36:
                    case 61:
                    case 88:
                    case 89:
                    case 90:
                    case 91:
                    case 92:
                    default:
                        StringBuilder sb = new StringBuilder("Unknown attribute 0x");
                        i2 = indexCount;
                        sb.append(Integer.toHexString(index));
                        sb.append("   ");
                        sb.append(sparseIntArray.get(index));
                        Log.w("ConstraintSet", sb.toString());
                        break;
                    case BinaryTag.DOUBLE /* 5 */:
                        i2 = indexCount;
                        mvVar.c(5, obtainStyledAttributes.getString(index));
                        continue;
                    case BinaryTag.LIST /* 6 */:
                        i2 = indexCount;
                        mvVar.b(6, obtainStyledAttributes.getDimensionPixelOffset(index, ovVar.B));
                        break;
                    case BinaryTag.MAP /* 7 */:
                        i2 = indexCount;
                        mvVar.b(7, obtainStyledAttributes.getDimensionPixelOffset(index, ovVar.C));
                        break;
                    case 8:
                        i2 = indexCount;
                        mvVar.b(8, obtainStyledAttributes.getDimensionPixelSize(index, ovVar.I));
                        break;
                    case 11:
                        i2 = indexCount;
                        mvVar.b(11, obtainStyledAttributes.getDimensionPixelSize(index, ovVar.O));
                        break;
                    case 12:
                        i2 = indexCount;
                        mvVar.b(12, obtainStyledAttributes.getDimensionPixelSize(index, ovVar.P));
                        break;
                    case 13:
                        i2 = indexCount;
                        mvVar.b(13, obtainStyledAttributes.getDimensionPixelSize(index, ovVar.L));
                        break;
                    case 14:
                        i2 = indexCount;
                        mvVar.b(14, obtainStyledAttributes.getDimensionPixelSize(index, ovVar.N));
                        break;
                    case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                        i2 = indexCount;
                        mvVar.b(15, obtainStyledAttributes.getDimensionPixelSize(index, ovVar.Q));
                        break;
                    case 16:
                        i2 = indexCount;
                        mvVar.b(16, obtainStyledAttributes.getDimensionPixelSize(index, ovVar.M));
                        break;
                    case 17:
                        i2 = indexCount;
                        mvVar.b(17, obtainStyledAttributes.getDimensionPixelOffset(index, ovVar.d));
                        break;
                    case 18:
                        i2 = indexCount;
                        mvVar.b(18, obtainStyledAttributes.getDimensionPixelOffset(index, ovVar.e));
                        break;
                    case 19:
                        i2 = indexCount;
                        mvVar.a(19, obtainStyledAttributes.getFloat(index, ovVar.f));
                        break;
                    case 20:
                        i2 = indexCount;
                        mvVar.a(20, obtainStyledAttributes.getFloat(index, ovVar.v));
                        break;
                    case 21:
                        i2 = indexCount;
                        mvVar.b(21, obtainStyledAttributes.getLayoutDimension(index, ovVar.c));
                        break;
                    case 22:
                        i2 = indexCount;
                        mvVar.b(22, iArr[obtainStyledAttributes.getInt(index, qvVar.a)]);
                        break;
                    case 23:
                        i2 = indexCount;
                        mvVar.b(23, obtainStyledAttributes.getLayoutDimension(index, ovVar.b));
                        break;
                    case 24:
                        i2 = indexCount;
                        mvVar.b(24, obtainStyledAttributes.getDimensionPixelSize(index, ovVar.E));
                        break;
                    case 27:
                        i2 = indexCount;
                        mvVar.b(27, obtainStyledAttributes.getInt(index, ovVar.D));
                        break;
                    case 28:
                        i2 = indexCount;
                        mvVar.b(28, obtainStyledAttributes.getDimensionPixelSize(index, ovVar.F));
                        break;
                    case 31:
                        i2 = indexCount;
                        mvVar.b(31, obtainStyledAttributes.getDimensionPixelSize(index, ovVar.J));
                        break;
                    case 34:
                        i2 = indexCount;
                        mvVar.b(34, obtainStyledAttributes.getDimensionPixelSize(index, ovVar.G));
                        break;
                    case 37:
                        i2 = indexCount;
                        mvVar.a(37, obtainStyledAttributes.getFloat(index, ovVar.w));
                        break;
                    case 38:
                        i2 = indexCount;
                        int resourceId = obtainStyledAttributes.getResourceId(index, nvVar.a);
                        nvVar.a = resourceId;
                        mvVar.b(38, resourceId);
                        break;
                    case 39:
                        i2 = indexCount;
                        mvVar.a(39, obtainStyledAttributes.getFloat(index, ovVar.T));
                        break;
                    case 40:
                        i2 = indexCount;
                        mvVar.a(40, obtainStyledAttributes.getFloat(index, ovVar.S));
                        break;
                    case 41:
                        i2 = indexCount;
                        mvVar.b(41, obtainStyledAttributes.getInt(index, ovVar.U));
                        break;
                    case 42:
                        i2 = indexCount;
                        mvVar.b(42, obtainStyledAttributes.getInt(index, ovVar.V));
                        break;
                    case 43:
                        i2 = indexCount;
                        mvVar.a(43, obtainStyledAttributes.getFloat(index, qvVar.c));
                        break;
                    case 44:
                        i2 = indexCount;
                        mvVar.d(44, true);
                        mvVar.a(44, obtainStyledAttributes.getDimension(index, rvVar.m));
                        break;
                    case 45:
                        i2 = indexCount;
                        mvVar.a(45, obtainStyledAttributes.getFloat(index, rvVar.b));
                        break;
                    case 46:
                        i2 = indexCount;
                        mvVar.a(46, obtainStyledAttributes.getFloat(index, rvVar.c));
                        break;
                    case 47:
                        i2 = indexCount;
                        mvVar.a(47, obtainStyledAttributes.getFloat(index, rvVar.d));
                        break;
                    case 48:
                        i2 = indexCount;
                        mvVar.a(48, obtainStyledAttributes.getFloat(index, rvVar.e));
                        break;
                    case 49:
                        i2 = indexCount;
                        mvVar.a(49, obtainStyledAttributes.getDimension(index, rvVar.f));
                        break;
                    case 50:
                        i2 = indexCount;
                        mvVar.a(50, obtainStyledAttributes.getDimension(index, rvVar.g));
                        break;
                    case 51:
                        i2 = indexCount;
                        mvVar.a(51, obtainStyledAttributes.getDimension(index, rvVar.i));
                        break;
                    case 52:
                        i2 = indexCount;
                        mvVar.a(52, obtainStyledAttributes.getDimension(index, rvVar.j));
                        break;
                    case 53:
                        i2 = indexCount;
                        mvVar.a(53, obtainStyledAttributes.getDimension(index, rvVar.k));
                        break;
                    case 54:
                        i2 = indexCount;
                        mvVar.b(54, obtainStyledAttributes.getInt(index, ovVar.W));
                        break;
                    case 55:
                        i2 = indexCount;
                        mvVar.b(55, obtainStyledAttributes.getInt(index, ovVar.X));
                        break;
                    case 56:
                        i2 = indexCount;
                        mvVar.b(56, obtainStyledAttributes.getDimensionPixelSize(index, ovVar.Y));
                        break;
                    case 57:
                        i2 = indexCount;
                        mvVar.b(57, obtainStyledAttributes.getDimensionPixelSize(index, ovVar.Z));
                        break;
                    case 58:
                        i2 = indexCount;
                        mvVar.b(58, obtainStyledAttributes.getDimensionPixelSize(index, ovVar.a0));
                        break;
                    case 59:
                        i2 = indexCount;
                        mvVar.b(59, obtainStyledAttributes.getDimensionPixelSize(index, ovVar.b0));
                        break;
                    case 60:
                        i2 = indexCount;
                        mvVar.a(60, obtainStyledAttributes.getFloat(index, rvVar.a));
                        break;
                    case 62:
                        i2 = indexCount;
                        mvVar.b(62, obtainStyledAttributes.getDimensionPixelSize(index, ovVar.z));
                        break;
                    case bq1.t /* 63 */:
                        i2 = indexCount;
                        mvVar.a(63, obtainStyledAttributes.getFloat(index, ovVar.A));
                        break;
                    case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
                        i2 = indexCount;
                        mvVar.b(64, f(obtainStyledAttributes, index, pvVar.a));
                        break;
                    case 65:
                        i2 = indexCount;
                        if (obtainStyledAttributes.peekValue(index).type == 3) {
                            mvVar.c(65, obtainStyledAttributes.getString(index));
                            break;
                        } else {
                            mvVar.c(65, strArr[obtainStyledAttributes.getInteger(index, 0)]);
                            break;
                        }
                    case 66:
                        i2 = indexCount;
                        mvVar.b(66, obtainStyledAttributes.getInt(index, 0));
                        break;
                    case 67:
                        i2 = indexCount;
                        mvVar.a(67, obtainStyledAttributes.getFloat(index, pvVar.e));
                        break;
                    case 68:
                        i2 = indexCount;
                        mvVar.a(68, obtainStyledAttributes.getFloat(index, qvVar.d));
                        break;
                    case 69:
                        i2 = indexCount;
                        mvVar.a(69, obtainStyledAttributes.getFloat(index, 1.0f));
                        break;
                    case 70:
                        i2 = indexCount;
                        mvVar.a(70, obtainStyledAttributes.getFloat(index, 1.0f));
                        break;
                    case 71:
                        i2 = indexCount;
                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                        break;
                    case 72:
                        i2 = indexCount;
                        mvVar.b(72, obtainStyledAttributes.getInt(index, ovVar.e0));
                        break;
                    case 73:
                        i2 = indexCount;
                        mvVar.b(73, obtainStyledAttributes.getDimensionPixelSize(index, ovVar.f0));
                        break;
                    case 74:
                        i2 = indexCount;
                        mvVar.c(74, obtainStyledAttributes.getString(index));
                        break;
                    case 75:
                        i2 = indexCount;
                        mvVar.d(75, obtainStyledAttributes.getBoolean(index, ovVar.m0));
                        break;
                    case 76:
                        i2 = indexCount;
                        mvVar.b(76, obtainStyledAttributes.getInt(index, pvVar.c));
                        break;
                    case 77:
                        i2 = indexCount;
                        mvVar.c(77, obtainStyledAttributes.getString(index));
                        break;
                    case 78:
                        i2 = indexCount;
                        mvVar.b(78, obtainStyledAttributes.getInt(index, qvVar.b));
                        break;
                    case 79:
                        i2 = indexCount;
                        mvVar.a(79, obtainStyledAttributes.getFloat(index, pvVar.d));
                        break;
                    case WorkletsWebSocket.DEFAULT_PORT /* 80 */:
                        i2 = indexCount;
                        mvVar.d(80, obtainStyledAttributes.getBoolean(index, ovVar.k0));
                        break;
                    case 81:
                        i2 = indexCount;
                        mvVar.d(81, obtainStyledAttributes.getBoolean(index, ovVar.l0));
                        break;
                    case 82:
                        i2 = indexCount;
                        mvVar.b(82, obtainStyledAttributes.getInteger(index, pvVar.b));
                        break;
                    case 83:
                        i2 = indexCount;
                        mvVar.b(83, f(obtainStyledAttributes, index, rvVar.h));
                        break;
                    case 84:
                        i2 = indexCount;
                        mvVar.b(84, obtainStyledAttributes.getInteger(index, pvVar.g));
                        break;
                    case 85:
                        i2 = indexCount;
                        mvVar.a(85, obtainStyledAttributes.getFloat(index, pvVar.f));
                        break;
                    case 86:
                        i2 = indexCount;
                        int i5 = obtainStyledAttributes.peekValue(index).type;
                        if (i5 == 1) {
                            int resourceId2 = obtainStyledAttributes.getResourceId(index, -1);
                            pvVar.i = resourceId2;
                            mvVar.b(89, resourceId2);
                            if (pvVar.i != -1) {
                                mvVar.b(88, -2);
                                break;
                            }
                        } else if (i5 == 3) {
                            String string = obtainStyledAttributes.getString(index);
                            pvVar.h = string;
                            mvVar.c(90, string);
                            if (pvVar.h.indexOf("/") > 0) {
                                int resourceId3 = obtainStyledAttributes.getResourceId(index, -1);
                                pvVar.i = resourceId3;
                                mvVar.b(89, resourceId3);
                                mvVar.b(88, -2);
                                break;
                            } else {
                                mvVar.b(88, -1);
                                break;
                            }
                        } else {
                            mvVar.b(88, obtainStyledAttributes.getInteger(index, pvVar.i));
                            break;
                        }
                        break;
                    case 87:
                        i2 = indexCount;
                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                        break;
                    case 93:
                        i2 = indexCount;
                        mvVar.b(93, obtainStyledAttributes.getDimensionPixelSize(index, ovVar.K));
                        break;
                    case 94:
                        i2 = indexCount;
                        mvVar.b(94, obtainStyledAttributes.getDimensionPixelSize(index, ovVar.R));
                        break;
                    case 95:
                        i2 = indexCount;
                        g(mvVar, obtainStyledAttributes, index, 0);
                        break;
                    case 96:
                        i2 = indexCount;
                        g(mvVar, obtainStyledAttributes, index, 1);
                        break;
                    case 97:
                        i2 = indexCount;
                        mvVar.b(97, obtainStyledAttributes.getInt(index, ovVar.n0));
                        break;
                    case 98:
                        i2 = indexCount;
                        int i6 = lo1.z;
                        if (obtainStyledAttributes.peekValue(index).type == 3) {
                            obtainStyledAttributes.getString(index);
                            break;
                        } else {
                            nvVar.a = obtainStyledAttributes.getResourceId(index, nvVar.a);
                            break;
                        }
                }
                i3 = i4 + 1;
            }
        } else {
            int i7 = 0;
            for (int indexCount2 = obtainStyledAttributes.getIndexCount(); i7 < indexCount2; indexCount2 = i) {
                int index2 = obtainStyledAttributes.getIndex(i7);
                if (index2 != 1 && 23 != index2) {
                    if (24 != index2) {
                        pvVar.getClass();
                        ovVar.getClass();
                        rvVar.getClass();
                    }
                }
                switch (sparseIntArray.get(index2)) {
                    case 1:
                        i = indexCount2;
                        ovVar.o = f(obtainStyledAttributes, index2, ovVar.o);
                        continue;
                    case 2:
                        i = indexCount2;
                        ovVar.H = obtainStyledAttributes.getDimensionPixelSize(index2, ovVar.H);
                        continue;
                    case 3:
                        i = indexCount2;
                        ovVar.n = f(obtainStyledAttributes, index2, ovVar.n);
                        continue;
                    case 4:
                        i = indexCount2;
                        ovVar.m = f(obtainStyledAttributes, index2, ovVar.m);
                        continue;
                    case BinaryTag.DOUBLE /* 5 */:
                        i = indexCount2;
                        ovVar.x = obtainStyledAttributes.getString(index2);
                        continue;
                    case BinaryTag.LIST /* 6 */:
                        i = indexCount2;
                        ovVar.B = obtainStyledAttributes.getDimensionPixelOffset(index2, ovVar.B);
                        continue;
                    case BinaryTag.MAP /* 7 */:
                        i = indexCount2;
                        ovVar.C = obtainStyledAttributes.getDimensionPixelOffset(index2, ovVar.C);
                        continue;
                    case 8:
                        i = indexCount2;
                        ovVar.I = obtainStyledAttributes.getDimensionPixelSize(index2, ovVar.I);
                        continue;
                    case 9:
                        i = indexCount2;
                        ovVar.u = f(obtainStyledAttributes, index2, ovVar.u);
                        continue;
                    case 10:
                        i = indexCount2;
                        ovVar.t = f(obtainStyledAttributes, index2, ovVar.t);
                        continue;
                    case 11:
                        i = indexCount2;
                        ovVar.O = obtainStyledAttributes.getDimensionPixelSize(index2, ovVar.O);
                        continue;
                    case 12:
                        i = indexCount2;
                        ovVar.P = obtainStyledAttributes.getDimensionPixelSize(index2, ovVar.P);
                        continue;
                    case 13:
                        i = indexCount2;
                        ovVar.L = obtainStyledAttributes.getDimensionPixelSize(index2, ovVar.L);
                        continue;
                    case 14:
                        i = indexCount2;
                        ovVar.N = obtainStyledAttributes.getDimensionPixelSize(index2, ovVar.N);
                        continue;
                    case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                        i = indexCount2;
                        ovVar.Q = obtainStyledAttributes.getDimensionPixelSize(index2, ovVar.Q);
                        continue;
                    case 16:
                        i = indexCount2;
                        ovVar.M = obtainStyledAttributes.getDimensionPixelSize(index2, ovVar.M);
                        continue;
                    case 17:
                        i = indexCount2;
                        ovVar.d = obtainStyledAttributes.getDimensionPixelOffset(index2, ovVar.d);
                        continue;
                    case 18:
                        i = indexCount2;
                        ovVar.e = obtainStyledAttributes.getDimensionPixelOffset(index2, ovVar.e);
                        continue;
                    case 19:
                        i = indexCount2;
                        ovVar.f = obtainStyledAttributes.getFloat(index2, ovVar.f);
                        continue;
                    case 20:
                        i = indexCount2;
                        ovVar.v = obtainStyledAttributes.getFloat(index2, ovVar.v);
                        continue;
                    case 21:
                        i = indexCount2;
                        ovVar.c = obtainStyledAttributes.getLayoutDimension(index2, ovVar.c);
                        continue;
                    case 22:
                        i = indexCount2;
                        int i8 = obtainStyledAttributes.getInt(index2, qvVar.a);
                        qvVar.a = i8;
                        qvVar.a = iArr[i8];
                        continue;
                    case 23:
                        i = indexCount2;
                        ovVar.b = obtainStyledAttributes.getLayoutDimension(index2, ovVar.b);
                        continue;
                    case 24:
                        i = indexCount2;
                        ovVar.E = obtainStyledAttributes.getDimensionPixelSize(index2, ovVar.E);
                        continue;
                    case 25:
                        i = indexCount2;
                        ovVar.g = f(obtainStyledAttributes, index2, ovVar.g);
                        continue;
                    case 26:
                        i = indexCount2;
                        ovVar.h = f(obtainStyledAttributes, index2, ovVar.h);
                        continue;
                    case 27:
                        i = indexCount2;
                        ovVar.D = obtainStyledAttributes.getInt(index2, ovVar.D);
                        continue;
                    case 28:
                        i = indexCount2;
                        ovVar.F = obtainStyledAttributes.getDimensionPixelSize(index2, ovVar.F);
                        continue;
                    case 29:
                        i = indexCount2;
                        ovVar.i = f(obtainStyledAttributes, index2, ovVar.i);
                        continue;
                    case 30:
                        i = indexCount2;
                        ovVar.j = f(obtainStyledAttributes, index2, ovVar.j);
                        continue;
                    case 31:
                        i = indexCount2;
                        ovVar.J = obtainStyledAttributes.getDimensionPixelSize(index2, ovVar.J);
                        continue;
                    case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                        i = indexCount2;
                        ovVar.r = f(obtainStyledAttributes, index2, ovVar.r);
                        continue;
                    case 33:
                        i = indexCount2;
                        ovVar.s = f(obtainStyledAttributes, index2, ovVar.s);
                        continue;
                    case 34:
                        i = indexCount2;
                        ovVar.G = obtainStyledAttributes.getDimensionPixelSize(index2, ovVar.G);
                        continue;
                    case 35:
                        i = indexCount2;
                        ovVar.l = f(obtainStyledAttributes, index2, ovVar.l);
                        continue;
                    case 36:
                        i = indexCount2;
                        ovVar.k = f(obtainStyledAttributes, index2, ovVar.k);
                        continue;
                    case 37:
                        i = indexCount2;
                        ovVar.w = obtainStyledAttributes.getFloat(index2, ovVar.w);
                        continue;
                    case 38:
                        i = indexCount2;
                        nvVar.a = obtainStyledAttributes.getResourceId(index2, nvVar.a);
                        continue;
                    case 39:
                        i = indexCount2;
                        ovVar.T = obtainStyledAttributes.getFloat(index2, ovVar.T);
                        continue;
                    case 40:
                        i = indexCount2;
                        ovVar.S = obtainStyledAttributes.getFloat(index2, ovVar.S);
                        continue;
                    case 41:
                        i = indexCount2;
                        ovVar.U = obtainStyledAttributes.getInt(index2, ovVar.U);
                        continue;
                    case 42:
                        i = indexCount2;
                        ovVar.V = obtainStyledAttributes.getInt(index2, ovVar.V);
                        continue;
                    case 43:
                        i = indexCount2;
                        qvVar.c = obtainStyledAttributes.getFloat(index2, qvVar.c);
                        continue;
                    case 44:
                        i = indexCount2;
                        rvVar.l = true;
                        rvVar.m = obtainStyledAttributes.getDimension(index2, rvVar.m);
                        continue;
                    case 45:
                        i = indexCount2;
                        rvVar.b = obtainStyledAttributes.getFloat(index2, rvVar.b);
                        continue;
                    case 46:
                        i = indexCount2;
                        rvVar.c = obtainStyledAttributes.getFloat(index2, rvVar.c);
                        continue;
                    case 47:
                        i = indexCount2;
                        rvVar.d = obtainStyledAttributes.getFloat(index2, rvVar.d);
                        continue;
                    case 48:
                        i = indexCount2;
                        rvVar.e = obtainStyledAttributes.getFloat(index2, rvVar.e);
                        continue;
                    case 49:
                        i = indexCount2;
                        rvVar.f = obtainStyledAttributes.getDimension(index2, rvVar.f);
                        continue;
                    case 50:
                        i = indexCount2;
                        rvVar.g = obtainStyledAttributes.getDimension(index2, rvVar.g);
                        continue;
                    case 51:
                        i = indexCount2;
                        rvVar.i = obtainStyledAttributes.getDimension(index2, rvVar.i);
                        continue;
                    case 52:
                        i = indexCount2;
                        rvVar.j = obtainStyledAttributes.getDimension(index2, rvVar.j);
                        continue;
                    case 53:
                        i = indexCount2;
                        rvVar.k = obtainStyledAttributes.getDimension(index2, rvVar.k);
                        continue;
                    case 54:
                        i = indexCount2;
                        ovVar.W = obtainStyledAttributes.getInt(index2, ovVar.W);
                        continue;
                    case 55:
                        i = indexCount2;
                        ovVar.X = obtainStyledAttributes.getInt(index2, ovVar.X);
                        continue;
                    case 56:
                        i = indexCount2;
                        ovVar.Y = obtainStyledAttributes.getDimensionPixelSize(index2, ovVar.Y);
                        continue;
                    case 57:
                        i = indexCount2;
                        ovVar.Z = obtainStyledAttributes.getDimensionPixelSize(index2, ovVar.Z);
                        continue;
                    case 58:
                        i = indexCount2;
                        ovVar.a0 = obtainStyledAttributes.getDimensionPixelSize(index2, ovVar.a0);
                        continue;
                    case 59:
                        i = indexCount2;
                        ovVar.b0 = obtainStyledAttributes.getDimensionPixelSize(index2, ovVar.b0);
                        continue;
                    case 60:
                        i = indexCount2;
                        rvVar.a = obtainStyledAttributes.getFloat(index2, rvVar.a);
                        continue;
                    case 61:
                        i = indexCount2;
                        ovVar.y = f(obtainStyledAttributes, index2, ovVar.y);
                        continue;
                    case 62:
                        i = indexCount2;
                        ovVar.z = obtainStyledAttributes.getDimensionPixelSize(index2, ovVar.z);
                        continue;
                    case bq1.t /* 63 */:
                        i = indexCount2;
                        ovVar.A = obtainStyledAttributes.getFloat(index2, ovVar.A);
                        continue;
                    case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
                        i = indexCount2;
                        pvVar.a = f(obtainStyledAttributes, index2, pvVar.a);
                        continue;
                    case 65:
                        i = indexCount2;
                        if (obtainStyledAttributes.peekValue(index2).type == 3) {
                            obtainStyledAttributes.getString(index2);
                            pvVar.getClass();
                            break;
                        } else {
                            String str = strArr[obtainStyledAttributes.getInteger(index2, 0)];
                            pvVar.getClass();
                            break;
                        }
                    case 66:
                        i = indexCount2;
                        obtainStyledAttributes.getInt(index2, 0);
                        pvVar.getClass();
                        continue;
                    case 67:
                        i = indexCount2;
                        pvVar.e = obtainStyledAttributes.getFloat(index2, pvVar.e);
                        break;
                    case 68:
                        i = indexCount2;
                        qvVar.d = obtainStyledAttributes.getFloat(index2, qvVar.d);
                        break;
                    case 69:
                        i = indexCount2;
                        ovVar.c0 = obtainStyledAttributes.getFloat(index2, 1.0f);
                        break;
                    case 70:
                        i = indexCount2;
                        ovVar.d0 = obtainStyledAttributes.getFloat(index2, 1.0f);
                        break;
                    case 71:
                        i = indexCount2;
                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                        break;
                    case 72:
                        i = indexCount2;
                        ovVar.e0 = obtainStyledAttributes.getInt(index2, ovVar.e0);
                        break;
                    case 73:
                        i = indexCount2;
                        ovVar.f0 = obtainStyledAttributes.getDimensionPixelSize(index2, ovVar.f0);
                        break;
                    case 74:
                        i = indexCount2;
                        ovVar.i0 = obtainStyledAttributes.getString(index2);
                        break;
                    case 75:
                        i = indexCount2;
                        ovVar.m0 = obtainStyledAttributes.getBoolean(index2, ovVar.m0);
                        break;
                    case 76:
                        i = indexCount2;
                        pvVar.c = obtainStyledAttributes.getInt(index2, pvVar.c);
                        break;
                    case 77:
                        i = indexCount2;
                        ovVar.j0 = obtainStyledAttributes.getString(index2);
                        break;
                    case 78:
                        i = indexCount2;
                        qvVar.b = obtainStyledAttributes.getInt(index2, qvVar.b);
                        break;
                    case 79:
                        i = indexCount2;
                        pvVar.d = obtainStyledAttributes.getFloat(index2, pvVar.d);
                        break;
                    case WorkletsWebSocket.DEFAULT_PORT /* 80 */:
                        i = indexCount2;
                        ovVar.k0 = obtainStyledAttributes.getBoolean(index2, ovVar.k0);
                        break;
                    case 81:
                        i = indexCount2;
                        ovVar.l0 = obtainStyledAttributes.getBoolean(index2, ovVar.l0);
                        break;
                    case 82:
                        i = indexCount2;
                        pvVar.b = obtainStyledAttributes.getInteger(index2, pvVar.b);
                        break;
                    case 83:
                        i = indexCount2;
                        rvVar.h = f(obtainStyledAttributes, index2, rvVar.h);
                        break;
                    case 84:
                        i = indexCount2;
                        pvVar.g = obtainStyledAttributes.getInteger(index2, pvVar.g);
                        break;
                    case 85:
                        i = indexCount2;
                        pvVar.f = obtainStyledAttributes.getFloat(index2, pvVar.f);
                        break;
                    case 86:
                        i = indexCount2;
                        int i9 = obtainStyledAttributes.peekValue(index2).type;
                        if (i9 == 1) {
                            pvVar.i = obtainStyledAttributes.getResourceId(index2, -1);
                            break;
                        } else if (i9 == 3) {
                            String string2 = obtainStyledAttributes.getString(index2);
                            pvVar.h = string2;
                            if (string2.indexOf("/") > 0) {
                                pvVar.i = obtainStyledAttributes.getResourceId(index2, -1);
                                break;
                            }
                        } else {
                            obtainStyledAttributes.getInteger(index2, pvVar.i);
                            break;
                        }
                        break;
                    case 87:
                        i = indexCount2;
                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index2) + "   " + sparseIntArray.get(index2));
                        break;
                    case 88:
                    case 89:
                    case 90:
                    default:
                        StringBuilder sb2 = new StringBuilder("Unknown attribute 0x");
                        i = indexCount2;
                        sb2.append(Integer.toHexString(index2));
                        sb2.append("   ");
                        sb2.append(sparseIntArray.get(index2));
                        Log.w("ConstraintSet", sb2.toString());
                        break;
                    case 91:
                        i = indexCount2;
                        ovVar.p = f(obtainStyledAttributes, index2, ovVar.p);
                        break;
                    case 92:
                        i = indexCount2;
                        ovVar.q = f(obtainStyledAttributes, index2, ovVar.q);
                        break;
                    case 93:
                        i = indexCount2;
                        ovVar.K = obtainStyledAttributes.getDimensionPixelSize(index2, ovVar.K);
                        break;
                    case 94:
                        i = indexCount2;
                        ovVar.R = obtainStyledAttributes.getDimensionPixelSize(index2, ovVar.R);
                        break;
                    case 95:
                        i = indexCount2;
                        g(ovVar, obtainStyledAttributes, index2, 0);
                        continue;
                    case 96:
                        i = indexCount2;
                        g(ovVar, obtainStyledAttributes, index2, 1);
                        break;
                    case 97:
                        i = indexCount2;
                        ovVar.n0 = obtainStyledAttributes.getInt(index2, ovVar.n0);
                        break;
                }
                i7++;
            }
        }
        obtainStyledAttributes.recycle();
        return nvVar;
    }

    public static int f(TypedArray typedArray, int i, int i2) {
        int resourceId = typedArray.getResourceId(i, i2);
        return resourceId == -1 ? typedArray.getInt(i, -1) : resourceId;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void g(java.lang.Object r7, android.content.res.TypedArray r8, int r9, int r10) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sv.g(java.lang.Object, android.content.res.TypedArray, int, int):void");
    }

    public static void h(iv ivVar, String str) {
        if (str != null) {
            int length = str.length();
            int indexOf = str.indexOf(44);
            int i = -1;
            if (indexOf > 0 && indexOf < length - 1) {
                String substring = str.substring(0, indexOf);
                i = substring.equalsIgnoreCase("W") ? 0 : substring.equalsIgnoreCase("H") ? 1 : -1;
                r2 = indexOf + 1;
            }
            int indexOf2 = str.indexOf(58);
            try {
                if (indexOf2 < 0 || indexOf2 >= length - 1) {
                    String substring2 = str.substring(r2);
                    if (substring2.length() > 0) {
                        Float.parseFloat(substring2);
                    }
                } else {
                    String substring3 = str.substring(r2, indexOf2);
                    String substring4 = str.substring(indexOf2 + 1);
                    if (substring3.length() > 0 && substring4.length() > 0) {
                        float parseFloat = Float.parseFloat(substring3);
                        float parseFloat2 = Float.parseFloat(substring4);
                        if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                            if (i == 1) {
                                Math.abs(parseFloat2 / parseFloat);
                            } else {
                                Math.abs(parseFloat / parseFloat2);
                            }
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        ivVar.F = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void a(ConstraintLayout constraintLayout) {
        HashSet hashSet;
        int i;
        HashMap hashMap;
        String str;
        sv svVar = this;
        int childCount = constraintLayout.getChildCount();
        HashMap hashMap2 = svVar.c;
        HashSet hashSet2 = new HashSet(hashMap2.keySet());
        int i2 = 0;
        while (i2 < childCount) {
            View childAt = constraintLayout.getChildAt(i2);
            int id = childAt.getId();
            if (!hashMap2.containsKey(Integer.valueOf(id))) {
                StringBuilder sb = new StringBuilder("id unknown ");
                try {
                    str = childAt.getContext().getResources().getResourceEntryName(childAt.getId());
                } catch (Exception unused) {
                    str = "UNKNOWN";
                }
                sb.append(str);
                Log.w("ConstraintSet", sb.toString());
            } else {
                if (svVar.b && id == -1) {
                    ka1.d("All children of ConstraintLayout must have ids to use ConstraintSet");
                    return;
                }
                if (id != -1) {
                    if (hashMap2.containsKey(Integer.valueOf(id))) {
                        hashSet2.remove(Integer.valueOf(id));
                        nv nvVar = (nv) hashMap2.get(Integer.valueOf(id));
                        if (nvVar != null) {
                            qv qvVar = nvVar.b;
                            ov ovVar = nvVar.d;
                            rv rvVar = nvVar.e;
                            if (childAt instanceof gf) {
                                ovVar.g0 = 1;
                                gf gfVar = (gf) childAt;
                                gfVar.setId(id);
                                gfVar.setType(ovVar.e0);
                                gfVar.setMargin(ovVar.f0);
                                gfVar.setAllowsGoneWidget(ovVar.m0);
                                int[] iArr = ovVar.h0;
                                if (iArr != null) {
                                    gfVar.setReferencedIds(iArr);
                                } else {
                                    String str2 = ovVar.i0;
                                    if (str2 != null) {
                                        int[] c = c(gfVar, str2);
                                        ovVar.h0 = c;
                                        gfVar.setReferencedIds(c);
                                    }
                                }
                            }
                            iv ivVar = (iv) childAt.getLayoutParams();
                            ivVar.a();
                            nvVar.a(ivVar);
                            HashMap hashMap3 = nvVar.f;
                            Class<?> cls = childAt.getClass();
                            for (String str3 : hashMap3.keySet()) {
                                fv fvVar = (fv) hashMap3.get(str3);
                                HashSet hashSet3 = hashSet2;
                                String j = !fvVar.a ? st2.j("set", str3) : str3;
                                int i3 = i2;
                                try {
                                    int x = st2.x(fvVar.b);
                                    Class cls2 = Float.TYPE;
                                    Class cls3 = Integer.TYPE;
                                    switch (x) {
                                        case 0:
                                            hashMap = hashMap3;
                                            cls.getMethod(j, cls3).invoke(childAt, Integer.valueOf(fvVar.c));
                                            break;
                                        case 1:
                                            hashMap = hashMap3;
                                            cls.getMethod(j, cls2).invoke(childAt, Float.valueOf(fvVar.d));
                                            break;
                                        case 2:
                                            hashMap = hashMap3;
                                            cls.getMethod(j, cls3).invoke(childAt, Integer.valueOf(fvVar.g));
                                            break;
                                        case 3:
                                            Method method = cls.getMethod(j, Drawable.class);
                                            hashMap = hashMap3;
                                            try {
                                                ColorDrawable colorDrawable = new ColorDrawable();
                                                colorDrawable.setColor(fvVar.g);
                                                method.invoke(childAt, colorDrawable);
                                            } catch (IllegalAccessException e2) {
                                                e = e2;
                                                StringBuilder q = st2.q(" Custom Attribute \"", str3, "\" not found on ");
                                                q.append(cls.getName());
                                                Log.e("TransitionLayout", q.toString());
                                                e.printStackTrace();
                                                hashSet2 = hashSet3;
                                                i2 = i3;
                                                hashMap3 = hashMap;
                                            } catch (NoSuchMethodException e3) {
                                                e = e3;
                                                Log.e("TransitionLayout", e.getMessage());
                                                Log.e("TransitionLayout", " Custom Attribute \"" + str3 + "\" not found on " + cls.getName());
                                                Log.e("TransitionLayout", cls.getName() + " must have a method " + j);
                                                hashSet2 = hashSet3;
                                                i2 = i3;
                                                hashMap3 = hashMap;
                                            } catch (InvocationTargetException e4) {
                                                e = e4;
                                                StringBuilder q2 = st2.q(" Custom Attribute \"", str3, "\" not found on ");
                                                q2.append(cls.getName());
                                                Log.e("TransitionLayout", q2.toString());
                                                e.printStackTrace();
                                                hashSet2 = hashSet3;
                                                i2 = i3;
                                                hashMap3 = hashMap;
                                            }
                                        case 4:
                                            cls.getMethod(j, CharSequence.class).invoke(childAt, fvVar.e);
                                            hashMap = hashMap3;
                                            break;
                                        case BinaryTag.DOUBLE /* 5 */:
                                            cls.getMethod(j, Boolean.TYPE).invoke(childAt, Boolean.valueOf(fvVar.f));
                                            hashMap = hashMap3;
                                            break;
                                        case BinaryTag.LIST /* 6 */:
                                            cls.getMethod(j, cls2).invoke(childAt, Float.valueOf(fvVar.d));
                                            hashMap = hashMap3;
                                            break;
                                        case BinaryTag.MAP /* 7 */:
                                            cls.getMethod(j, cls3).invoke(childAt, Integer.valueOf(fvVar.c));
                                            hashMap = hashMap3;
                                            break;
                                        default:
                                            hashMap = hashMap3;
                                            break;
                                    }
                                } catch (IllegalAccessException e5) {
                                    e = e5;
                                    hashMap = hashMap3;
                                } catch (NoSuchMethodException e6) {
                                    e = e6;
                                    hashMap = hashMap3;
                                } catch (InvocationTargetException e7) {
                                    e = e7;
                                    hashMap = hashMap3;
                                }
                                hashSet2 = hashSet3;
                                i2 = i3;
                                hashMap3 = hashMap;
                            }
                            hashSet = hashSet2;
                            i = i2;
                            childAt.setLayoutParams(ivVar);
                            if (qvVar.b == 0) {
                                childAt.setVisibility(qvVar.a);
                            }
                            childAt.setAlpha(qvVar.c);
                            childAt.setRotation(rvVar.a);
                            childAt.setRotationX(rvVar.b);
                            childAt.setRotationY(rvVar.c);
                            childAt.setScaleX(rvVar.d);
                            childAt.setScaleY(rvVar.e);
                            if (rvVar.h != -1) {
                                if (((View) childAt.getParent()).findViewById(rvVar.h) != null) {
                                    float bottom = (r0.getBottom() + r0.getTop()) / 2.0f;
                                    float right = (r0.getRight() + r0.getLeft()) / 2.0f;
                                    if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                        childAt.setPivotX(right - childAt.getLeft());
                                        childAt.setPivotY(bottom - childAt.getTop());
                                    }
                                }
                            } else {
                                if (!Float.isNaN(rvVar.f)) {
                                    childAt.setPivotX(rvVar.f);
                                }
                                if (!Float.isNaN(rvVar.g)) {
                                    childAt.setPivotY(rvVar.g);
                                }
                            }
                            childAt.setTranslationX(rvVar.i);
                            childAt.setTranslationY(rvVar.j);
                            childAt.setTranslationZ(rvVar.k);
                            if (rvVar.l) {
                                childAt.setElevation(rvVar.m);
                            }
                        }
                    } else {
                        hashSet = hashSet2;
                        i = i2;
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                    }
                    i2 = i + 1;
                    svVar = this;
                    hashSet2 = hashSet;
                }
            }
            hashSet = hashSet2;
            i = i2;
            i2 = i + 1;
            svVar = this;
            hashSet2 = hashSet;
        }
        Iterator it = hashSet2.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            nv nvVar2 = (nv) hashMap2.get(num);
            if (nvVar2 != null) {
                ov ovVar2 = nvVar2.d;
                if (ovVar2.g0 == 1) {
                    Context context = constraintLayout.getContext();
                    gf gfVar2 = new gf(context);
                    gfVar2.h = new int[32];
                    gfVar2.n = new HashMap();
                    gfVar2.j = context;
                    hf hfVar = new hf();
                    hfVar.r0 = 0;
                    hfVar.s0 = true;
                    hfVar.t0 = 0;
                    hfVar.u0 = false;
                    gfVar2.q = hfVar;
                    gfVar2.k = hfVar;
                    gfVar2.i();
                    gfVar2.setVisibility(8);
                    gfVar2.setId(num.intValue());
                    int[] iArr2 = ovVar2.h0;
                    if (iArr2 != null) {
                        gfVar2.setReferencedIds(iArr2);
                    } else {
                        String str4 = ovVar2.i0;
                        if (str4 != null) {
                            int[] c2 = c(gfVar2, str4);
                            ovVar2.h0 = c2;
                            gfVar2.setReferencedIds(c2);
                        }
                    }
                    gfVar2.setType(ovVar2.e0);
                    gfVar2.setMargin(ovVar2.f0);
                    iv d2 = ConstraintLayout.d();
                    gfVar2.i();
                    nvVar2.a(d2);
                    constraintLayout.addView(gfVar2, d2);
                }
                if (ovVar2.a) {
                    View iu0Var = new iu0(constraintLayout.getContext());
                    iu0Var.setId(num.intValue());
                    iv d3 = ConstraintLayout.d();
                    nvVar2.a(d3);
                    constraintLayout.addView(iu0Var, d3);
                }
            }
        }
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt2 = constraintLayout.getChildAt(i4);
            if (childAt2 instanceof gv) {
                ((gv) childAt2).e(constraintLayout);
            }
        }
    }

    public final void b(ConstraintLayout constraintLayout) {
        int i;
        HashMap hashMap;
        HashMap hashMap2;
        sv svVar = this;
        int childCount = constraintLayout.getChildCount();
        HashMap hashMap3 = svVar.c;
        hashMap3.clear();
        int i2 = 0;
        while (i2 < childCount) {
            View childAt = constraintLayout.getChildAt(i2);
            iv ivVar = (iv) childAt.getLayoutParams();
            int id = childAt.getId();
            if (svVar.b && id == -1) {
                ka1.d("All children of ConstraintLayout must have ids to use ConstraintSet");
                return;
            }
            if (!hashMap3.containsKey(Integer.valueOf(id))) {
                hashMap3.put(Integer.valueOf(id), new nv());
            }
            nv nvVar = (nv) hashMap3.get(Integer.valueOf(id));
            if (nvVar == null) {
                i = childCount;
                hashMap = hashMap3;
            } else {
                qv qvVar = nvVar.b;
                ov ovVar = nvVar.d;
                rv rvVar = nvVar.e;
                HashMap hashMap4 = new HashMap();
                Class<?> cls = childAt.getClass();
                HashMap hashMap5 = svVar.a;
                for (String str : hashMap5.keySet()) {
                    fv fvVar = (fv) hashMap5.get(str);
                    int i3 = childCount;
                    try {
                        if (str.equals("BackgroundColor")) {
                            hashMap2 = hashMap3;
                            try {
                                hashMap4.put(str, new fv(fvVar, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor())));
                            } catch (IllegalAccessException e2) {
                                e = e2;
                                e.printStackTrace();
                                childCount = i3;
                                hashMap3 = hashMap2;
                            } catch (NoSuchMethodException e3) {
                                e = e3;
                                e.printStackTrace();
                                childCount = i3;
                                hashMap3 = hashMap2;
                            } catch (InvocationTargetException e4) {
                                e = e4;
                                e.printStackTrace();
                                childCount = i3;
                                hashMap3 = hashMap2;
                            }
                        } else {
                            hashMap2 = hashMap3;
                            hashMap4.put(str, new fv(fvVar, cls.getMethod("getMap" + str, null).invoke(childAt, null)));
                        }
                    } catch (IllegalAccessException e5) {
                        e = e5;
                        hashMap2 = hashMap3;
                    } catch (NoSuchMethodException e6) {
                        e = e6;
                        hashMap2 = hashMap3;
                    } catch (InvocationTargetException e7) {
                        e = e7;
                        hashMap2 = hashMap3;
                    }
                    childCount = i3;
                    hashMap3 = hashMap2;
                }
                i = childCount;
                hashMap = hashMap3;
                nvVar.f = hashMap4;
                nvVar.a = id;
                ovVar.g = ivVar.d;
                ovVar.h = ivVar.e;
                ovVar.i = ivVar.f;
                ovVar.j = ivVar.g;
                ovVar.k = ivVar.h;
                ovVar.l = ivVar.i;
                ovVar.m = ivVar.j;
                ovVar.n = ivVar.k;
                ovVar.o = ivVar.l;
                ovVar.p = ivVar.m;
                ovVar.q = ivVar.n;
                ovVar.r = ivVar.r;
                ovVar.s = ivVar.s;
                ovVar.t = ivVar.t;
                ovVar.u = ivVar.u;
                ovVar.v = ivVar.D;
                ovVar.w = ivVar.E;
                ovVar.x = ivVar.F;
                ovVar.y = ivVar.o;
                ovVar.z = ivVar.p;
                ovVar.A = ivVar.q;
                ovVar.B = ivVar.S;
                ovVar.C = ivVar.T;
                ovVar.D = ivVar.U;
                ovVar.f = ivVar.c;
                ovVar.d = ivVar.a;
                ovVar.e = ivVar.b;
                ovVar.b = ((ViewGroup.MarginLayoutParams) ivVar).width;
                ovVar.c = ((ViewGroup.MarginLayoutParams) ivVar).height;
                ovVar.E = ((ViewGroup.MarginLayoutParams) ivVar).leftMargin;
                ovVar.F = ((ViewGroup.MarginLayoutParams) ivVar).rightMargin;
                ovVar.G = ((ViewGroup.MarginLayoutParams) ivVar).topMargin;
                ovVar.H = ((ViewGroup.MarginLayoutParams) ivVar).bottomMargin;
                ovVar.K = ivVar.C;
                ovVar.S = ivVar.H;
                ovVar.T = ivVar.G;
                ovVar.V = ivVar.J;
                ovVar.U = ivVar.I;
                ovVar.k0 = ivVar.V;
                ovVar.l0 = ivVar.W;
                ovVar.W = ivVar.K;
                ovVar.X = ivVar.L;
                ovVar.Y = ivVar.O;
                ovVar.Z = ivVar.P;
                ovVar.a0 = ivVar.M;
                ovVar.b0 = ivVar.N;
                ovVar.c0 = ivVar.Q;
                ovVar.d0 = ivVar.R;
                ovVar.j0 = ivVar.X;
                ovVar.M = ivVar.w;
                ovVar.O = ivVar.y;
                ovVar.L = ivVar.v;
                ovVar.N = ivVar.x;
                ovVar.Q = ivVar.z;
                ovVar.P = ivVar.A;
                ovVar.R = ivVar.B;
                ovVar.n0 = ivVar.Y;
                ovVar.I = ivVar.getMarginEnd();
                ovVar.J = ivVar.getMarginStart();
                qvVar.a = childAt.getVisibility();
                qvVar.c = childAt.getAlpha();
                rvVar.a = childAt.getRotation();
                rvVar.b = childAt.getRotationX();
                rvVar.c = childAt.getRotationY();
                rvVar.d = childAt.getScaleX();
                rvVar.e = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    rvVar.f = pivotX;
                    rvVar.g = pivotY;
                }
                rvVar.i = childAt.getTranslationX();
                rvVar.j = childAt.getTranslationY();
                rvVar.k = childAt.getTranslationZ();
                if (rvVar.l) {
                    rvVar.m = childAt.getElevation();
                }
                if (childAt instanceof gf) {
                    gf gfVar = (gf) childAt;
                    ovVar.m0 = gfVar.getAllowsGoneWidget();
                    ovVar.h0 = gfVar.getReferencedIds();
                    ovVar.e0 = gfVar.getType();
                    ovVar.f0 = gfVar.getMargin();
                }
            }
            i2++;
            svVar = this;
            childCount = i;
            hashMap3 = hashMap;
        }
    }

    public final void e(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    nv d2 = d(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        d2.d.a = true;
                    }
                    this.c.put(Integer.valueOf(d2.a), d2);
                }
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        } catch (XmlPullParserException e3) {
            e3.printStackTrace();
        }
    }
}
