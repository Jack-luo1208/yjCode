package expo.modules.filesystem;

import defpackage.g90;
import defpackage.mv1;
import defpackage.nv1;
import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0011B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R6\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\n\u0010\u000b\u0012\u0004\b\u0010\u0010\u0004\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lexpo/modules/filesystem/DownloadTaskOptions;", "Lexpo/modules/kotlin/records/Record;", "Lnv1;", "<init>", "()V", "Lmv1;", "getIntrospectionData", "()Lmv1;", "", "", "headers", "Ljava/util/Map;", "getHeaders", "()Ljava/util/Map;", "setHeaders", "(Ljava/util/Map;)V", "getHeaders$annotations", "g90", "expo-file-system_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class DownloadTaskOptions implements Record, nv1 {
    public Map<String, String> headers;

    @Field
    public static /* synthetic */ void getHeaders$annotations() {
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    @Override // defpackage.nv1
    public mv1 getIntrospectionData() {
        return g90.a;
    }

    public final void setHeaders(Map<String, String> map) {
        this.headers = map;
    }
}
