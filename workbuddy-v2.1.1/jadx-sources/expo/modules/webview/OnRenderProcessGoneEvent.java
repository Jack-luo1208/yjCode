package expo.modules.webview;

import defpackage.a21;
import defpackage.jv1;
import defpackage.mv1;
import defpackage.nv1;
import defpackage.ru1;
import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0081\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0001%B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J.\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\u001c\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001d\u0010\u000eR \u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u001c\u0012\u0004\b!\u0010\u001f\u001a\u0004\b \u0010\u000eR \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\"\u0012\u0004\b$\u0010\u001f\u001a\u0004\b#\u0010\u0011¨\u0006&"}, d2 = {"Lexpo/modules/webview/OnRenderProcessGoneEvent;", "Lexpo/modules/kotlin/records/Record;", "Lnv1;", "", "url", "title", "", "didCrash", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "Lmv1;", "getIntrospectionData", "()Lmv1;", "component1", "()Ljava/lang/String;", "component2", "component3", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Z)Lexpo/modules/webview/OnRenderProcessGoneEvent;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getUrl", "getUrl$annotations", "()V", "getTitle", "getTitle$annotations", "Z", "getDidCrash", "getDidCrash$annotations", "ru1", "expo-dom-webview_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final /* data */ class OnRenderProcessGoneEvent implements Record, nv1 {
    public boolean didCrash;
    public String title;
    public String url;

    public OnRenderProcessGoneEvent(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        this.url = str;
        this.title = str2;
        this.didCrash = z;
    }

    public static /* synthetic */ OnRenderProcessGoneEvent copy$default(OnRenderProcessGoneEvent onRenderProcessGoneEvent, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = onRenderProcessGoneEvent.url;
        }
        if ((i & 2) != 0) {
            str2 = onRenderProcessGoneEvent.title;
        }
        if ((i & 4) != 0) {
            z = onRenderProcessGoneEvent.didCrash;
        }
        return onRenderProcessGoneEvent.copy(str, str2, z);
    }

    @Field
    public static /* synthetic */ void getDidCrash$annotations() {
    }

    @Field
    public static /* synthetic */ void getTitle$annotations() {
    }

    @Field
    public static /* synthetic */ void getUrl$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getDidCrash() {
        return this.didCrash;
    }

    public final OnRenderProcessGoneEvent copy(String url, String title, boolean didCrash) {
        url.getClass();
        title.getClass();
        return new OnRenderProcessGoneEvent(url, title, didCrash);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnRenderProcessGoneEvent)) {
            return false;
        }
        OnRenderProcessGoneEvent onRenderProcessGoneEvent = (OnRenderProcessGoneEvent) other;
        return a21.h(this.url, onRenderProcessGoneEvent.url) && a21.h(this.title, onRenderProcessGoneEvent.title) && this.didCrash == onRenderProcessGoneEvent.didCrash;
    }

    public final boolean getDidCrash() {
        return this.didCrash;
    }

    @Override // defpackage.nv1
    public mv1 getIntrospectionData() {
        return ru1.a;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return Boolean.hashCode(this.didCrash) + ((this.title.hashCode() + (this.url.hashCode() * 31)) * 31);
    }

    public String toString() {
        String str = this.url;
        String str2 = this.title;
        boolean z = this.didCrash;
        StringBuilder h = jv1.h("OnRenderProcessGoneEvent(url=", str, ", title=", str2, ", didCrash=");
        h.append(z);
        h.append(")");
        return h.toString();
    }
}
