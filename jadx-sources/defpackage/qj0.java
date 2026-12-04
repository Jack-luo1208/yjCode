package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.facebook.react.bridge.ReactApplicationContext;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import expo.modules.filesystem.FilePreviewOptions;
import expo.modules.filesystem.FileSystemFile;
import expo.modules.filesystem.FileSystemWatcher;
import expo.modules.filesystem.PathInfo;
import expo.modules.filesystem.WatchOptions;
import expo.modules.filesystem.WriteOptions;
import expo.modules.kotlin.services.FilePermissionService;
import expo.modules.kotlin.types.Either;
import io.github.expo.kolibri.binary.BinaryTag;
import java.io.File;
import java.net.URI;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class qj0 implements Function1 {
    public final /* synthetic */ int h;
    public final /* synthetic */ wj0 i;

    public /* synthetic */ qj0(wj0 wj0Var, int i) {
        this.h = i;
        this.i = wj0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.h;
        boolean z = false;
        wj0 wj0Var = this.i;
        switch (i) {
            case 0:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                String str = (String) objArr[0];
                tw2 tw2Var = wj0Var.c;
                tw2Var.getClass();
                str.getClass();
                km kmVar = (km) ((ConcurrentHashMap) tw2Var.i).remove(str);
                if (kmVar != null) {
                    ((vd2) kmVar).d();
                }
                return Unit.INSTANCE;
            case 1:
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                File file = new File((URI) objArr2[0]);
                wj0Var.b().c();
                ReactApplicationContext f = wj0Var.b().b.f();
                if (f == null) {
                    throw new bs(16);
                }
                String path = file.getPath();
                path.getClass();
                return (FilePermissionService.a(f, path).contains(yh0.h) && file.exists()) ? new PathInfo(file.exists(), Boolean.valueOf(file.isDirectory())) : new PathInfo(false, null);
            case 2:
                ((Object[]) obj).getClass();
                Object obj2 = wj0Var.b().a().a.get();
                if (obj2 == null) {
                    ya.i("Required value was null.");
                    return null;
                }
                File filesDir = ((Context) obj2).getFilesDir();
                filesDir.getClass();
                return Long.valueOf(filesDir.getTotalSpace());
            case 3:
                ((Object[]) obj).getClass();
                Object obj3 = wj0Var.b().a().a.get();
                if (obj3 == null) {
                    ya.i("Required value was null.");
                    return null;
                }
                File filesDir2 = ((Context) obj3).getFilesDir();
                filesDir2.getClass();
                return Long.valueOf(filesDir2.getUsableSpace());
            case 4:
                Object[] objArr3 = (Object[]) obj;
                objArr3.getClass();
                Object obj4 = objArr3[0];
                FilePreviewOptions filePreviewOptions = (FilePreviewOptions) objArr3[1];
                FileSystemFile fileSystemFile = (FileSystemFile) obj4;
                fileSystemFile.P();
                if (fileSystemFile.W()) {
                    Uri Q = fileSystemFile.Q();
                    String mimeType = filePreviewOptions != null ? filePreviewOptions.getMimeType() : null;
                    if (mimeType == null) {
                        mimeType = fileSystemFile.J().getType();
                    }
                    if (mimeType != null) {
                        Intent intent = new Intent("android.intent.action.VIEW");
                        intent.setDataAndTypeAndNormalize(Q, mimeType);
                        intent.addFlags(1);
                        ReactApplicationContext f2 = wj0Var.b().b.f();
                        if (f2 == null) {
                            throw new bs(10);
                        }
                        List<ResolveInfo> queryIntentActivities = f2.getPackageManager().queryIntentActivities(intent, WorkletsWebSocket.MAX_HANDSHAKE_BYTES);
                        queryIntentActivities.getClass();
                        z = !queryIntentActivities.isEmpty();
                    }
                }
                return Boolean.valueOf(z);
            case BinaryTag.DOUBLE /* 5 */:
                Object[] objArr4 = (Object[]) obj;
                objArr4.getClass();
                Object obj5 = objArr4[0];
                FilePreviewOptions filePreviewOptions2 = (FilePreviewOptions) objArr4[1];
                FileSystemFile fileSystemFile2 = (FileSystemFile) obj5;
                fileSystemFile2.P();
                if (!fileSystemFile2.W()) {
                    Uri uri = fileSystemFile2.j;
                    uri.getClass();
                    throw new bs("File does not exist: '" + uri + "'", (Throwable) null);
                }
                Uri Q2 = fileSystemFile2.Q();
                String mimeType2 = filePreviewOptions2 != null ? filePreviewOptions2.getMimeType() : null;
                if (mimeType2 == null) {
                    mimeType2 = fileSystemFile2.J().getType();
                }
                if (mimeType2 == null) {
                    throw new bs(null, null);
                }
                Intent intent2 = new Intent("android.intent.action.VIEW");
                intent2.setDataAndTypeAndNormalize(Q2, mimeType2);
                intent2.addFlags(1);
                ReactApplicationContext f3 = wj0Var.b().b.f();
                if (f3 == null) {
                    throw new bs(10);
                }
                List<ResolveInfo> queryIntentActivities2 = f3.getPackageManager().queryIntentActivities(intent2, WorkletsWebSocket.MAX_HANDSHAKE_BYTES);
                queryIntentActivities2.getClass();
                if (queryIntentActivities2.isEmpty()) {
                    throw new bs(mimeType2, null);
                }
                ReactApplicationContext f4 = wj0Var.b().b.f();
                if (f4 == null) {
                    throw new bs(10);
                }
                List<ResolveInfo> queryIntentActivities3 = f4.getPackageManager().queryIntentActivities(intent2, WorkletsWebSocket.MAX_HANDSHAKE_BYTES);
                queryIntentActivities3.getClass();
                for (ResolveInfo resolveInfo : queryIntentActivities3) {
                    ReactApplicationContext f5 = wj0Var.b().b.f();
                    if (f5 == null) {
                        throw new bs(10);
                    }
                    f5.grantUriPermission(resolveInfo.activityInfo.packageName, Q2, 1);
                }
                try {
                    wj0Var.b().d().startActivity(intent2);
                    return Unit.INSTANCE;
                } catch (ActivityNotFoundException e) {
                    throw new bs(mimeType2, e);
                }
            case BinaryTag.LIST /* 6 */:
                Object[] objArr5 = (Object[]) obj;
                objArr5.getClass();
                wj0.d(wj0Var, (FileSystemFile) objArr5[0], (Either) objArr5[1], (WriteOptions) objArr5[2]);
                return Unit.INSTANCE;
            default:
                Object[] objArr6 = (Object[]) obj;
                objArr6.getClass();
                return new FileSystemWatcher(wj0Var.b(), (Uri) objArr6[0], (WatchOptions) objArr6[1]);
        }
    }
}
