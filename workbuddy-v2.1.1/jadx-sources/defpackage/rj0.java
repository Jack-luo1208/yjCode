package defpackage;

import expo.modules.filesystem.DownloadTaskOptions;
import expo.modules.filesystem.FileSystemDirectory;
import expo.modules.filesystem.FileSystemDownloadTask;
import expo.modules.filesystem.FileSystemFile;
import expo.modules.filesystem.FileSystemFileHandle;
import expo.modules.filesystem.FileSystemPath;
import expo.modules.filesystem.FileSystemUploadTask;
import expo.modules.filesystem.RelocationOptions;
import expo.modules.filesystem.UploadTaskOptions;
import io.github.expo.kolibri.binary.BinaryTag;
import java.net.URI;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class rj0 extends ez2 implements xr0 {
    public final /* synthetic */ int h;
    public int i;
    public /* synthetic */ Object[] j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rj0(int i) {
        super(3, null);
        this.h = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rj0(int i, pw pwVar, int i2) {
        super(i, pwVar);
        this.h = i2;
    }

    @Override // defpackage.xr0
    public final Object f(Object obj, Object obj2, Object obj3) {
        Object[] objArr = (Object[]) obj2;
        pw pwVar = (pw) obj3;
        switch (this.h) {
            case 0:
                rj0 rj0Var = new rj0(3, pwVar, 0);
                rj0Var.j = objArr;
                return rj0Var.invokeSuspend(Unit.INSTANCE);
            case 1:
                rj0 rj0Var2 = new rj0(3, pwVar, 1);
                rj0Var2.j = objArr;
                return rj0Var2.invokeSuspend(Unit.INSTANCE);
            case 2:
                rj0 rj0Var3 = new rj0(3, pwVar, 2);
                rj0Var3.j = objArr;
                return rj0Var3.invokeSuspend(Unit.INSTANCE);
            case 3:
                rj0 rj0Var4 = new rj0(3, pwVar, 3);
                rj0Var4.j = objArr;
                return rj0Var4.invokeSuspend(Unit.INSTANCE);
            case 4:
                rj0 rj0Var5 = new rj0(3, pwVar, 4);
                rj0Var5.j = objArr;
                return rj0Var5.invokeSuspend(Unit.INSTANCE);
            case BinaryTag.DOUBLE /* 5 */:
                rj0 rj0Var6 = new rj0(3, pwVar, 5);
                rj0Var6.j = objArr;
                return rj0Var6.invokeSuspend(Unit.INSTANCE);
            case BinaryTag.LIST /* 6 */:
                rj0 rj0Var7 = new rj0(3, pwVar, 6);
                rj0Var7.j = objArr;
                return rj0Var7.invokeSuspend(Unit.INSTANCE);
            case BinaryTag.MAP /* 7 */:
                rj0 rj0Var8 = new rj0(3, pwVar, 7);
                rj0Var8.j = objArr;
                return rj0Var8.invokeSuspend(Unit.INSTANCE);
            case 8:
                rj0 rj0Var9 = new rj0(3, pwVar, 8);
                rj0Var9.j = objArr;
                return rj0Var9.invokeSuspend(Unit.INSTANCE);
            case 9:
                rj0 rj0Var10 = new rj0(3, pwVar, 9);
                rj0Var10.j = objArr;
                return rj0Var10.invokeSuspend(Unit.INSTANCE);
            case 10:
                rj0 rj0Var11 = new rj0(3, pwVar, 10);
                rj0Var11.j = objArr;
                return rj0Var11.invokeSuspend(Unit.INSTANCE);
            case 11:
                rj0 rj0Var12 = new rj0(3, pwVar, 11);
                rj0Var12.j = objArr;
                return rj0Var12.invokeSuspend(Unit.INSTANCE);
            default:
                rj0 rj0Var13 = new rj0(3, pwVar, 12);
                rj0Var13.j = objArr;
                return rj0Var13.invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // defpackage.mf
    public final Object invokeSuspend(Object obj) {
        Object[] objArr;
        Object[] objArr2;
        Object[] objArr3;
        Object[] objArr4;
        ny nyVar;
        Map<String, String> headers;
        Map<String, String> headers2;
        int i = 2;
        final int i2 = 0;
        final int i3 = 1;
        switch (this.h) {
            case 0:
                Object[] objArr5 = this.j;
                fy fyVar = fy.h;
                int i4 = this.i;
                if (i4 != 0) {
                    if (i4 == 1) {
                        f73.f0(obj);
                        return obj;
                    }
                    w82.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                f73.f0(obj);
                FileSystemFile fileSystemFile = (FileSystemFile) objArr5[0];
                l20 l20Var = k80.a;
                a20 a20Var = a20.h;
                hj0 hj0Var = new hj0(fileSystemFile, null, i2);
                this.j = null;
                this.i = 1;
                Object i0 = wa2.i0(a20Var, hj0Var, this);
                return i0 == fyVar ? fyVar : i0;
            case 1:
                Object[] objArr6 = this.j;
                fy fyVar2 = fy.h;
                int i5 = this.i;
                int i6 = 1;
                if (i5 != 0) {
                    if (i5 == 1) {
                        f73.f0(obj);
                        return obj;
                    }
                    w82.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                f73.f0(obj);
                Object obj2 = objArr6[0];
                String str = (String) objArr6[1];
                l20 l20Var2 = k80.a;
                a20 a20Var2 = a20.h;
                ej0 ej0Var = new ej0((FileSystemFile) obj2, str, null, i6);
                this.j = null;
                this.i = 1;
                Object i02 = wa2.i0(a20Var2, ej0Var, this);
                return i02 == fyVar2 ? fyVar2 : i02;
            case 2:
                Object[] objArr7 = this.j;
                fy fyVar3 = fy.h;
                int i7 = this.i;
                if (i7 == 0) {
                    f73.f0(obj);
                    Object obj3 = objArr7[0];
                    Object obj4 = objArr7[1];
                    RelocationOptions relocationOptions = (RelocationOptions) objArr7[2];
                    FileSystemPath fileSystemPath = (FileSystemPath) obj4;
                    FileSystemFile fileSystemFile2 = (FileSystemFile) obj3;
                    if (relocationOptions == null) {
                        objArr = null;
                        relocationOptions = new RelocationOptions(false, 1, null);
                    } else {
                        objArr = null;
                    }
                    this.j = objArr;
                    this.i = 1;
                    if (fileSystemFile2.y(fileSystemPath, relocationOptions, this) == fyVar3) {
                        return fyVar3;
                    }
                } else {
                    if (i7 != 1) {
                        w82.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    f73.f0(obj);
                }
                return Unit.INSTANCE;
            case 3:
                Object[] objArr8 = this.j;
                fy fyVar4 = fy.h;
                int i8 = this.i;
                if (i8 == 0) {
                    f73.f0(obj);
                    Object obj5 = objArr8[0];
                    Object obj6 = objArr8[1];
                    RelocationOptions relocationOptions2 = (RelocationOptions) objArr8[2];
                    FileSystemPath fileSystemPath2 = (FileSystemPath) obj6;
                    FileSystemFile fileSystemFile3 = (FileSystemFile) obj5;
                    if (relocationOptions2 == null) {
                        objArr2 = null;
                        relocationOptions2 = new RelocationOptions(false, 1, null);
                    } else {
                        objArr2 = null;
                    }
                    this.j = objArr2;
                    this.i = 1;
                    if (fileSystemFile3.M(fileSystemPath2, relocationOptions2, this) == fyVar4) {
                        return fyVar4;
                    }
                } else {
                    if (i8 != 1) {
                        w82.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    f73.f0(obj);
                }
                return Unit.INSTANCE;
            case 4:
                Object[] objArr9 = this.j;
                fy fyVar5 = fy.h;
                int i9 = this.i;
                if (i9 != 0) {
                    if (i9 == 1) {
                        f73.f0(obj);
                        return obj;
                    }
                    w82.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                f73.f0(obj);
                FileSystemFile fileSystemFile4 = (FileSystemFile) objArr9[0];
                l20 l20Var3 = k80.a;
                a20 a20Var3 = a20.h;
                hj0 hj0Var2 = new hj0(fileSystemFile4, null, i3);
                this.j = null;
                this.i = 1;
                Object i03 = wa2.i0(a20Var3, hj0Var2, this);
                return i03 == fyVar5 ? fyVar5 : i03;
            case BinaryTag.DOUBLE /* 5 */:
                Object[] objArr10 = this.j;
                fy fyVar6 = fy.h;
                int i10 = this.i;
                if (i10 != 0) {
                    if (i10 == 1) {
                        f73.f0(obj);
                        return obj;
                    }
                    w82.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                f73.f0(obj);
                FileSystemFile fileSystemFile5 = (FileSystemFile) objArr10[0];
                l20 l20Var4 = k80.a;
                a20 a20Var4 = a20.h;
                hj0 hj0Var3 = new hj0(fileSystemFile5, null, i);
                this.j = null;
                this.i = 1;
                Object i04 = wa2.i0(a20Var4, hj0Var3, this);
                return i04 == fyVar6 ? fyVar6 : i04;
            case BinaryTag.LIST /* 6 */:
                Object[] objArr11 = this.j;
                fy fyVar7 = fy.h;
                int i11 = this.i;
                if (i11 != 0) {
                    if (i11 == 1) {
                        f73.f0(obj);
                        return obj;
                    }
                    w82.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                f73.f0(obj);
                Object obj7 = objArr11[0];
                long longValue = ((Number) objArr11[1]).longValue();
                l20 l20Var5 = k80.a;
                a20 a20Var5 = a20.h;
                jx jxVar = new jx((FileSystemFileHandle) obj7, longValue, null, 1);
                this.j = null;
                this.i = 1;
                Object i05 = wa2.i0(a20Var5, jxVar, this);
                return i05 == fyVar7 ? fyVar7 : i05;
            case BinaryTag.MAP /* 7 */:
                Object[] objArr12 = this.j;
                fy fyVar8 = fy.h;
                int i12 = this.i;
                if (i12 == 0) {
                    f73.f0(obj);
                    Object obj8 = objArr12[0];
                    byte[] bArr = (byte[]) objArr12[1];
                    l20 l20Var6 = k80.a;
                    a20 a20Var6 = a20.h;
                    ej0 ej0Var2 = new ej0((FileSystemFileHandle) obj8, bArr, null, i);
                    this.j = null;
                    this.i = 1;
                    if (wa2.i0(a20Var6, ej0Var2, this) == fyVar8) {
                        return fyVar8;
                    }
                } else {
                    if (i12 != 1) {
                        w82.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    f73.f0(obj);
                }
                return Unit.INSTANCE;
            case 8:
                Object[] objArr13 = this.j;
                fy fyVar9 = fy.h;
                int i13 = this.i;
                if (i13 == 0) {
                    f73.f0(obj);
                    Object obj9 = objArr13[0];
                    Object obj10 = objArr13[1];
                    RelocationOptions relocationOptions3 = (RelocationOptions) objArr13[2];
                    FileSystemPath fileSystemPath3 = (FileSystemPath) obj10;
                    FileSystemDirectory fileSystemDirectory = (FileSystemDirectory) obj9;
                    if (relocationOptions3 == null) {
                        objArr3 = null;
                        relocationOptions3 = new RelocationOptions(false, 1, null);
                    } else {
                        objArr3 = null;
                    }
                    this.j = objArr3;
                    this.i = 1;
                    if (fileSystemDirectory.y(fileSystemPath3, relocationOptions3, this) == fyVar9) {
                        return fyVar9;
                    }
                } else {
                    if (i13 != 1) {
                        w82.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    f73.f0(obj);
                }
                return Unit.INSTANCE;
            case 9:
                Object[] objArr14 = this.j;
                fy fyVar10 = fy.h;
                int i14 = this.i;
                if (i14 == 0) {
                    f73.f0(obj);
                    Object obj11 = objArr14[0];
                    Object obj12 = objArr14[1];
                    RelocationOptions relocationOptions4 = (RelocationOptions) objArr14[2];
                    FileSystemPath fileSystemPath4 = (FileSystemPath) obj12;
                    FileSystemDirectory fileSystemDirectory2 = (FileSystemDirectory) obj11;
                    if (relocationOptions4 == null) {
                        objArr4 = null;
                        relocationOptions4 = new RelocationOptions(false, 1, null);
                    } else {
                        objArr4 = null;
                    }
                    this.j = objArr4;
                    this.i = 1;
                    if (fileSystemDirectory2.M(fileSystemPath4, relocationOptions4, this) == fyVar10) {
                        return fyVar10;
                    }
                } else {
                    if (i14 != 1) {
                        w82.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    f73.f0(obj);
                }
                return Unit.INSTANCE;
            case 10:
                Object[] objArr15 = this.j;
                fy fyVar11 = fy.h;
                int i15 = this.i;
                if (i15 == 0) {
                    f73.f0(obj);
                    Object obj13 = objArr15[0];
                    Object obj14 = objArr15[1];
                    Object obj15 = objArr15[2];
                    UploadTaskOptions uploadTaskOptions = (UploadTaskOptions) objArr15[3];
                    FileSystemFile fileSystemFile6 = (FileSystemFile) obj15;
                    String str2 = (String) obj14;
                    final FileSystemUploadTask fileSystemUploadTask = (FileSystemUploadTask) obj13;
                    this.j = null;
                    this.i = 1;
                    fileSystemUploadTask.getClass();
                    fileSystemFile6.O(yh0.h);
                    fileSystemUploadTask.k = false;
                    n93 J = fileSystemFile6.J();
                    if (!J.exists()) {
                        throw new tl2("File does not exist", 8);
                    }
                    int i16 = bk0.a[uploadTaskOptions.getUploadType().ordinal()];
                    if (i16 == 1) {
                        String uuid = UUID.randomUUID().toString();
                        uuid.getClass();
                        nl nlVar = nl.k;
                        nl m = nb0.m(uuid);
                        fl1 fl1Var = wo1.e;
                        ArrayList arrayList = new ArrayList();
                        fl1 fl1Var2 = wo1.f;
                        fl1Var2.getClass();
                        if (fl1Var2.b.equals("multipart")) {
                            Map<String, String> parameters = uploadTaskOptions.getParameters();
                            if (parameters != null) {
                                for (Map.Entry<String, String> entry : parameters.entrySet()) {
                                    String key = entry.getKey();
                                    String value = entry.getValue();
                                    key.getClass();
                                    value.getClass();
                                    zh2.Companion.getClass();
                                    arrayList.add(jo0.j(key, null, yh2.a(value, null)));
                                }
                            }
                            String fileName = J.getFileName();
                            if (fileName == null) {
                                fileName = "upload";
                            }
                            String mimeType = uploadTaskOptions.getMimeType();
                            if (mimeType == null && (mimeType = J.getType()) == null && (mimeType = URLConnection.guessContentTypeFromName(fileName)) == null) {
                                mimeType = "application/octet-stream";
                            }
                            String fieldName = uploadTaskOptions.getFieldName();
                            if (fieldName == null) {
                                fieldName = fileName;
                            }
                            arrayList.add(jo0.j(fieldName, fileName, new ny(J, mimeType)));
                            if (arrayList.isEmpty()) {
                                w82.r("Multipart body must have at least one part.");
                            } else {
                                nyVar = new ny(new wo1(m, fl1Var2, ka3.w(arrayList)), new Function2() { // from class: ak0
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj16, Object obj17) {
                                        int i17 = i2;
                                        FileSystemUploadTask fileSystemUploadTask2 = fileSystemUploadTask;
                                        Long l = (Long) obj16;
                                        switch (i17) {
                                            case 0:
                                                long longValue2 = l.longValue();
                                                long longValue3 = ((Long) obj17).longValue();
                                                vt1 vt1Var = FileSystemUploadTask.n;
                                                fileSystemUploadTask2.r(longValue2, longValue3);
                                                break;
                                            default:
                                                long longValue4 = l.longValue();
                                                long longValue5 = ((Long) obj17).longValue();
                                                vt1 vt1Var2 = FileSystemUploadTask.n;
                                                fileSystemUploadTask2.r(longValue4, longValue5);
                                                break;
                                        }
                                        return Unit.INSTANCE;
                                    }
                                });
                            }
                        } else {
                            ka1.j("multipart != ", fl1Var2);
                        }
                        return null;
                    }
                    if (i16 == 2) {
                        nyVar = new ny(new ny(J, (String) null), new Function2() { // from class: ak0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj16, Object obj17) {
                                int i17 = i3;
                                FileSystemUploadTask fileSystemUploadTask2 = fileSystemUploadTask;
                                Long l = (Long) obj16;
                                switch (i17) {
                                    case 0:
                                        long longValue2 = l.longValue();
                                        long longValue3 = ((Long) obj17).longValue();
                                        vt1 vt1Var = FileSystemUploadTask.n;
                                        fileSystemUploadTask2.r(longValue2, longValue3);
                                        break;
                                    default:
                                        long longValue4 = l.longValue();
                                        long longValue5 = ((Long) obj17).longValue();
                                        vt1 vt1Var2 = FileSystemUploadTask.n;
                                        fileSystemUploadTask2.r(longValue4, longValue5);
                                        break;
                                }
                                return Unit.INSTANCE;
                            }
                        });
                    } else {
                        ka1.a();
                    }
                    i30 i30Var = new i30(3);
                    i30Var.q(str2);
                    Map<String, String> headers3 = uploadTaskOptions.getHeaders();
                    if (headers3 != null) {
                        for (Map.Entry<String, String> entry2 : headers3.entrySet()) {
                            i30Var.a(entry2.getKey(), entry2.getValue());
                        }
                    }
                    i30Var.k(uploadTaskOptions.getHttpMethod(), nyVar);
                    c9 b = i30Var.b();
                    sn snVar = new sn(1, a21.G(this));
                    snVar.u();
                    AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                    vt1 vt1Var = FileSystemUploadTask.n;
                    vt1Var.getClass();
                    vd2 vd2Var = new vd2(vt1Var, b, false);
                    fileSystemUploadTask.j = vd2Var;
                    vd2Var.e(new rz(fileSystemUploadTask, atomicBoolean, snVar, 15));
                    snVar.w(new j(13, fileSystemUploadTask));
                    Object s = snVar.s();
                    return s == fyVar11 ? fyVar11 : s;
                }
                if (i15 == 1) {
                    f73.f0(obj);
                    return obj;
                }
                w82.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 11:
                Object[] objArr16 = this.j;
                fy fyVar12 = fy.h;
                int i17 = this.i;
                if (i17 != 0) {
                    if (i17 == 1) {
                        f73.f0(obj);
                        return obj;
                    }
                    w82.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                f73.f0(obj);
                Object obj16 = objArr16[0];
                Object obj17 = objArr16[1];
                Object obj18 = objArr16[2];
                Object obj19 = objArr16[3];
                DownloadTaskOptions downloadTaskOptions = (DownloadTaskOptions) objArr16[4];
                String str3 = (String) obj19;
                FileSystemPath fileSystemPath5 = (FileSystemPath) obj18;
                URI uri = (URI) obj17;
                FileSystemDownloadTask fileSystemDownloadTask = (FileSystemDownloadTask) obj16;
                fileSystemPath5.O(yh0.i);
                this.j = null;
                this.i = 1;
                fileSystemDownloadTask.k = false;
                fileSystemDownloadTask.l = false;
                try {
                    long parseLong = Long.parseLong(str3);
                    fileSystemDownloadTask.n = parseLong;
                    n93 S = jo0.S(fileSystemPath5, uri);
                    fileSystemDownloadTask.m = S;
                    i30 i30Var2 = new i30(3);
                    String uri2 = uri.toString();
                    uri2.getClass();
                    i30Var2.q(uri2);
                    i30Var2.a("Range", "bytes=" + parseLong + "-");
                    if (downloadTaskOptions != null && (headers = downloadTaskOptions.getHeaders()) != null) {
                        for (Map.Entry<String, String> entry3 : headers.entrySet()) {
                            i30Var2.a(entry3.getKey(), entry3.getValue());
                        }
                    }
                    c9 b2 = i30Var2.b();
                    l20 l20Var7 = k80.a;
                    Object i06 = wa2.i0(a20.h, new oi0(fileSystemDownloadTask, b2, S, true, parseLong, null), this);
                    return i06 == fyVar12 ? fyVar12 : i06;
                } catch (NumberFormatException unused) {
                    throw new hi0(17);
                }
            default:
                Object[] objArr17 = this.j;
                fy fyVar13 = fy.h;
                int i18 = this.i;
                if (i18 != 0) {
                    if (i18 == 1) {
                        f73.f0(obj);
                        return obj;
                    }
                    w82.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                f73.f0(obj);
                Object obj20 = objArr17[0];
                Object obj21 = objArr17[1];
                Object obj22 = objArr17[2];
                DownloadTaskOptions downloadTaskOptions2 = (DownloadTaskOptions) objArr17[3];
                FileSystemPath fileSystemPath6 = (FileSystemPath) obj22;
                URI uri3 = (URI) obj21;
                FileSystemDownloadTask fileSystemDownloadTask2 = (FileSystemDownloadTask) obj20;
                fileSystemPath6.O(yh0.i);
                this.j = null;
                this.i = 1;
                fileSystemDownloadTask2.k = false;
                fileSystemDownloadTask2.l = false;
                fileSystemDownloadTask2.n = 0L;
                n93 S2 = jo0.S(fileSystemPath6, uri3);
                fileSystemDownloadTask2.m = S2;
                i30 i30Var3 = new i30(3);
                String uri4 = uri3.toString();
                uri4.getClass();
                i30Var3.q(uri4);
                if (downloadTaskOptions2 != null && (headers2 = downloadTaskOptions2.getHeaders()) != null) {
                    for (Map.Entry<String, String> entry4 : headers2.entrySet()) {
                        i30Var3.a(entry4.getKey(), entry4.getValue());
                    }
                }
                c9 b3 = i30Var3.b();
                l20 l20Var8 = k80.a;
                Object i07 = wa2.i0(a20.h, new oi0(fileSystemDownloadTask2, b3, S2, false, 0L, null), this);
                return i07 == fyVar13 ? fyVar13 : i07;
        }
    }
}
