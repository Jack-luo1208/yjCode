package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.filesystem.legacy.DownloadOptionsLegacy;
import expo.modules.filesystem.legacy.FileSystemUploadOptions;
import expo.modules.filesystem.legacy.RelocatingOptions;
import io.github.expo.kolibri.binary.BinaryTag;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class bj0 implements Function2 {
    public final /* synthetic */ int h;
    public final /* synthetic */ fj0 i;

    public /* synthetic */ bj0(fj0 fj0Var, int i) {
        this.h = i;
        this.i = fj0Var;
    }

    public bj0(fj0 fj0Var, tn1 tn1Var) {
        this.h = 11;
        this.i = fj0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Boolean] */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        vt1 vt1Var;
        Uri parse;
        int i = this.h;
        yh0 yh0Var = yh0.h;
        yh0 yh0Var2 = yh0.i;
        int i2 = 2;
        int i3 = 0;
        int i4 = 1;
        fj0 fj0Var = this.i;
        switch (i) {
            case 0:
                Object obj3 = (h02) obj2;
                ((Object[]) obj).getClass();
                obj3.getClass();
                RelocatingOptions relocatingOptions = (RelocatingOptions) obj3;
                Uri parse2 = Uri.parse(gj0.a(relocatingOptions.getFrom()));
                Uri withAppendedPath = Uri.withAppendedPath(parse2, "..");
                withAppendedPath.getClass();
                fj0Var.l(withAppendedPath, yh0Var2, st2.i("Location '", parse2, "' isn't movable."));
                Uri parse3 = Uri.parse(gj0.a(relocatingOptions.getTo()));
                parse3.getClass();
                fj0Var.k(parse3, yh0Var2);
                if (!a21.h(parse2.getScheme(), "file")) {
                    if (!fj0.q(parse2)) {
                        ya.t(st2.i("Unsupported scheme for location '", parse2, "'."));
                        return null;
                    }
                    o0 p = fj0Var.p(parse2);
                    if (!p.t0()) {
                        throw new hi0(parse2, parse3);
                    }
                    fj0Var.u(p, fj0.t(parse3), false);
                } else if (!fj0.t(parse2).renameTo(fj0.t(parse3))) {
                    throw new hi0(parse2, parse3);
                }
                return Unit.INSTANCE;
            case 1:
                Object obj4 = (h02) obj2;
                ((Object[]) obj).getClass();
                obj4.getClass();
                RelocatingOptions relocatingOptions2 = (RelocatingOptions) obj4;
                Uri parse4 = Uri.parse(gj0.a(relocatingOptions2.getFrom()));
                parse4.getClass();
                fj0Var.l(parse4, yh0Var, st2.i("Location '", parse4, "' isn't readable."));
                Uri parse5 = Uri.parse(gj0.a(relocatingOptions2.getTo()));
                parse5.getClass();
                fj0Var.k(parse5, yh0Var2);
                if (a21.h(parse4.getScheme(), "file")) {
                    File t = fj0.t(parse4);
                    File t2 = fj0.t(parse5);
                    if (t.isDirectory()) {
                        if (Build.VERSION.SDK_INT >= 26) {
                            wu1.m(t, t2);
                        } else {
                            vk0.O(t, t2);
                        }
                    } else if (Build.VERSION.SDK_INT >= 26) {
                        wu1.n(t, t2);
                    } else {
                        vk0.P(t, t2, 4);
                    }
                } else if (fj0.q(parse4)) {
                    o0 p2 = fj0Var.p(parse4);
                    if (!p2.t0()) {
                        throw new hi0(parse4, 4);
                    }
                    fj0Var.u(p2, fj0.t(parse5), true);
                } else if (a21.h(parse4.getScheme(), "content")) {
                    yw0.a(fj0Var.n().getContentResolver().openInputStream(parse4), new FileOutputStream(fj0.t(parse5)));
                } else if (a21.h(parse4.getScheme(), "asset")) {
                    yw0.a(fj0Var.r(parse4), new FileOutputStream(fj0.t(parse5)));
                } else {
                    if (parse4.getScheme() != null) {
                        ya.t(st2.i("Unsupported scheme for location '", parse4, "'."));
                        return null;
                    }
                    yw0.a(fj0Var.s(relocatingOptions2.getFrom()), new FileOutputStream(fj0.t(parse5)));
                }
                return Unit.INSTANCE;
            case 2:
                Object obj5 = (h02) obj2;
                ((Object[]) obj).getClass();
                obj5.getClass();
                Uri parse6 = Uri.parse(gj0.a((String) obj5));
                parse6.getClass();
                fj0Var.k(parse6, yh0Var);
                if (!a21.h(parse6.getScheme(), "file")) {
                    if (fj0.q(parse6)) {
                        throw new hi0(9);
                    }
                    ya.t(st2.i("Unsupported scheme for location '", parse6, "'."));
                    return null;
                }
                File[] listFiles = fj0.t(parse6).listFiles();
                if (listFiles == null) {
                    throw new hi0(parse6, 3);
                }
                ArrayList arrayList = new ArrayList(listFiles.length);
                int length = listFiles.length;
                while (i3 < length) {
                    File file = listFiles[i3];
                    arrayList.add(file != null ? file.getName() : null);
                    i3++;
                }
                return Unit.INSTANCE;
            case 3:
                Object obj6 = (h02) obj2;
                ((Object[]) obj).getClass();
                obj6.getClass();
                String str = (String) obj6;
                Uri parse7 = Uri.parse(gj0.a(str));
                parse7.getClass();
                fj0Var.k(parse7, yh0Var2);
                fj0Var.k(parse7, yh0Var);
                fj0.d(parse7);
                if (!a21.h(parse7.getScheme(), "file")) {
                    throw new hi0(str, 8);
                }
                fj0.e(fj0Var, fj0.t(parse7)).toString();
                return Unit.INSTANCE;
            case 4:
                Object obj7 = (h02) obj2;
                ((Object[]) obj).getClass();
                obj7.getClass();
                Uri parse8 = Uri.parse(gj0.a((String) obj7));
                parse8.getClass();
                fj0Var.k(parse8, yh0Var);
                if (!fj0.q(parse8)) {
                    ya.t(st2.i("The URI '", parse8, "' is not a Storage Access Framework URI. Try using FileSystem.readDirectoryAsync instead."));
                    return null;
                }
                ps2 u0 = o0.u0(fj0Var.n(), parse8);
                if (!u0.t0() || !u0.z0()) {
                    throw new hi0(parse8, 3);
                }
                o0[] E0 = u0.E0();
                ArrayList arrayList2 = new ArrayList(E0.length);
                int length2 = E0.length;
                while (i3 < length2) {
                    arrayList2.add(E0[i3].y0().toString());
                    i3++;
                }
                return Unit.INSTANCE;
            case BinaryTag.DOUBLE /* 5 */:
                Object obj8 = (h02) obj2;
                ((Object[]) obj).getClass();
                obj8.getClass();
                vi0 vi0Var = (vi0) fj0Var.e.get((String) obj8);
                if (vi0Var != null) {
                    vi0Var.a.d();
                }
                return Unit.INSTANCE;
            case BinaryTag.LIST /* 6 */:
                Object obj9 = (h02) obj2;
                ((Object[]) obj).getClass();
                obj9.getClass();
                String str2 = (String) obj9;
                HashMap hashMap = fj0Var.e;
                vi0 vi0Var2 = (vi0) hashMap.get(str2);
                if (vi0Var2 == null) {
                    ya.t("No download object available");
                    return null;
                }
                if (!(vi0Var2 instanceof si0)) {
                    throw new hi0(1);
                }
                vi0Var2.a.d();
                hashMap.remove(str2);
                new Bundle().putString("resumeData", String.valueOf(fj0.t(((si0) vi0Var2).b).length()));
                return Unit.INSTANCE;
            case BinaryTag.MAP /* 7 */:
                Object[] objArr = (Object[]) obj;
                h02 h02Var = (h02) obj2;
                objArr.getClass();
                h02Var.getClass();
                Object obj10 = objArr[0];
                Object obj11 = objArr[1];
                String str3 = (String) objArr[2];
                c9 f = fj0.f(fj0Var, (String) obj10, (String) obj11, (FileSystemUploadOptions) objArr[3], new oc0(3, new yi0(str3, fj0Var)));
                vt1 h = fj0.h(fj0Var);
                h.getClass();
                vd2 vd2Var = new vd2(h, f, false);
                fj0Var.e.put(str3, new vi0(vd2Var));
                vd2Var.e(new xi0(h02Var, fj0Var, i4));
                return Unit.INSTANCE;
            case 8:
                Object[] objArr2 = (Object[]) obj;
                h02 h02Var2 = (h02) obj2;
                objArr2.getClass();
                h02Var2.getClass();
                Object obj12 = objArr2[0];
                Object obj13 = objArr2[1];
                DownloadOptionsLegacy downloadOptionsLegacy = (DownloadOptionsLegacy) objArr2[2];
                String str4 = (String) obj12;
                Uri parse9 = Uri.parse(gj0.a((String) obj13));
                parse9.getClass();
                fj0 fj0Var2 = this.i;
                fj0Var2.k(parse9, yh0Var2);
                fj0.d(parse9);
                if (!yx2.F0(str4, ":")) {
                    ReactApplicationContext n = fj0Var2.n();
                    InputStream openRawResource = n.getResources().openRawResource(n.getResources().getIdentifier(str4, "raw", n.getPackageName()));
                    openRawResource.getClass();
                    rd2 rd2Var = new rd2(zk2.I(openRawResource));
                    File t3 = fj0.t(parse9);
                    t3.delete();
                    qd2 qd2Var = new qd2(zk2.H(t3));
                    qd2Var.s(rd2Var);
                    qd2Var.close();
                    Bundle bundle = new Bundle();
                    bundle.putString("uri", Uri.fromFile(t3).toString());
                    boolean md5 = downloadOptionsLegacy.getMd5();
                    if ((md5 ? Boolean.valueOf(md5) : null) != null) {
                        bundle.putString("md5", fj0.i(fj0Var2, t3));
                    }
                    h02Var2.resolve(bundle);
                } else {
                    if (!"file".equals(parse9.getScheme())) {
                        ya.t(st2.i("Unsupported scheme for location '", parse9, "'."));
                        return null;
                    }
                    i30 i30Var = new i30(3);
                    i30Var.q(str4);
                    if (downloadOptionsLegacy.getHeaders() != null) {
                        for (Map.Entry<String, String> entry : downloadOptionsLegacy.getHeaders().entrySet()) {
                            i30Var.a(entry.getKey(), entry.getValue());
                        }
                    }
                    vt1 h2 = fj0.h(fj0Var2);
                    if (h2 != null) {
                        new vd2(h2, i30Var.b(), false).e(new l(h02Var2, fj0Var2, parse9, downloadOptionsLegacy, 9));
                    } else {
                        h02Var2.f(new hi0(6));
                    }
                }
                return Unit.INSTANCE;
            case 9:
                Object[] objArr3 = (Object[]) obj;
                h02 h02Var3 = (h02) obj2;
                objArr3.getClass();
                h02Var3.getClass();
                Object obj14 = objArr3[0];
                Object obj15 = objArr3[1];
                Object obj16 = objArr3[2];
                Object obj17 = objArr3[3];
                String str5 = (String) objArr3[4];
                DownloadOptionsLegacy downloadOptionsLegacy2 = (DownloadOptionsLegacy) obj17;
                String str6 = (String) obj16;
                String str7 = (String) obj14;
                Uri parse10 = Uri.parse(gj0.a((String) obj15));
                parse10.getClass();
                fj0.d(parse10);
                if (!a21.h(parse10.getScheme(), "file")) {
                    ya.t(st2.i("Unsupported scheme for location '", parse10, "'."));
                    return null;
                }
                zi0 zi0Var = new zi0(str5, str6, fj0Var);
                vt1 h3 = fj0.h(fj0Var);
                if (h3 != null) {
                    ut1 a = h3.a();
                    a.c.add(new em(i2, zi0Var));
                    vt1Var = new vt1(a);
                } else {
                    vt1Var = null;
                }
                if (vt1Var == null) {
                    h02Var3.f(new hi0(6));
                } else {
                    i30 i30Var2 = new i30(3);
                    if (str5 != null) {
                        i30Var2.a("Range", "bytes=" + str5 + "-");
                    }
                    if (downloadOptionsLegacy2.getHeaders() != null) {
                        for (Map.Entry<String, String> entry2 : downloadOptionsLegacy2.getHeaders().entrySet()) {
                            i30Var2.a(entry2.getKey(), entry2.getValue());
                        }
                    }
                    i30Var2.q(str7);
                    vd2 vd2Var2 = new vd2(vt1Var, i30Var2.b(), false);
                    fj0Var.e.put(str6, new si0(parse10, vd2Var2));
                    wa2.G(fj0Var.f, null, null, new he(fj0Var, new ri0(downloadOptionsLegacy2, vd2Var2, fj0.t(parse10), str5 != null, h02Var3), r15, i4), 3);
                }
                return Unit.INSTANCE;
            case 10:
                Object[] objArr4 = (Object[]) obj;
                h02 h02Var4 = (h02) obj2;
                objArr4.getClass();
                h02Var4.getClass();
                String str8 = (String) objArr4[0];
                if (fj0Var.d != null) {
                    throw new hi0(7);
                }
                Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
                if (Build.VERSION.SDK_INT >= 26 && str8 != null && (parse = Uri.parse(gj0.a(str8))) != null) {
                    intent.putExtra("android.provider.extra.INITIAL_URI", parse);
                }
                fj0Var.d = h02Var4;
                fj0Var.b().d().startActivityForResult(intent, 5394);
                return Unit.INSTANCE;
            case 11:
                Object[] objArr5 = (Object[]) obj;
                h02 h02Var5 = (h02) obj2;
                objArr5.getClass();
                h02Var5.getClass();
                c9 f2 = fj0.f(fj0Var, (String) objArr5[0], (String) objArr5[1], (FileSystemUploadOptions) objArr5[2], ls1.l);
                vt1 h4 = fj0.h(fj0Var);
                if (h4 != null) {
                    new vd2(h4, f2, false).e(new xi0(h02Var5, fj0Var, i3));
                } else {
                    h02Var5.f(new hi0(6));
                }
                return Unit.INSTANCE;
            default:
                zt1 zt1Var = (zt1) obj2;
                ((Activity) obj).getClass();
                zt1Var.getClass();
                int i5 = zt1Var.a;
                int i6 = zt1Var.b;
                Intent intent2 = zt1Var.c;
                if (i5 == 5394 && fj0Var.d != null) {
                    Bundle bundle2 = new Bundle();
                    if (i6 != -1 || intent2 == null) {
                        bundle2.putBoolean("granted", false);
                    } else {
                        Uri data = intent2.getData();
                        int flags = intent2.getFlags() & 3;
                        if (data != null) {
                            fj0Var.b().d().getContentResolver().takePersistableUriPermission(data, flags);
                        }
                        bundle2.putBoolean("granted", true);
                        bundle2.putString("directoryUri", String.valueOf(data));
                    }
                    h02 h02Var6 = fj0Var.d;
                    if (h02Var6 != null) {
                        h02Var6.resolve(bundle2);
                    }
                    fj0Var.d = null;
                }
                return Unit.INSTANCE;
        }
    }
}
