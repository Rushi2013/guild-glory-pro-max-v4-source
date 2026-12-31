package com.nexvo.mods;
/* compiled from: NexvoApi.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/nexvo/mods/Cfg;", "", "tgVerify", "", "tgExpired", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTgVerify", "()Ljava/lang/String;", "getTgExpired", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class Cfg {
    public static final int $stable = 0;
    private final java.lang.String tgExpired;
    private final java.lang.String tgVerify;

    static {
            return
    }

    public Cfg() {
            r2 = this;
            r0 = 0
            r1 = 3
            r2.<init>(r0, r0, r1, r0)
            return
    }

    public Cfg(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "tgVerify"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "tgExpired"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r1.<init>()
            r1.tgVerify = r2
            r1.tgExpired = r3
            return
    }

    public /* synthetic */ Cfg(java.lang.String r2, java.lang.String r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r1 = this;
            r5 = r4 & 1
            java.lang.String r0 = "https://t.me/NexvoMods01"
            if (r5 == 0) goto L7
            r2 = r0
        L7:
            r4 = r4 & 2
            if (r4 == 0) goto Lc
            r3 = r0
        Lc:
            r1.<init>(r2, r3)
            return
    }

    public static /* synthetic */ com.nexvo.mods.Cfg copy$default(com.nexvo.mods.Cfg r0, java.lang.String r1, java.lang.String r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            java.lang.String r1 = r0.tgVerify
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            java.lang.String r2 = r0.tgExpired
        Lc:
            com.nexvo.mods.Cfg r0 = r0.copy(r1, r2)
            return r0
    }

    public final java.lang.String component1() {
            r1 = this;
            java.lang.String r0 = r1.tgVerify
            return r0
    }

    public final java.lang.String component2() {
            r1 = this;
            java.lang.String r0 = r1.tgExpired
            return r0
    }

    public final com.nexvo.mods.Cfg copy(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "tgVerify"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "tgExpired"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.nexvo.mods.Cfg r0 = new com.nexvo.mods.Cfg
            r0.<init>(r2, r3)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.nexvo.mods.Cfg
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.nexvo.mods.Cfg r5 = (com.nexvo.mods.Cfg) r5
            java.lang.String r1 = r4.tgVerify
            java.lang.String r3 = r5.tgVerify
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.tgExpired
            java.lang.String r5 = r5.tgExpired
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final java.lang.String getTgExpired() {
            r1 = this;
            java.lang.String r0 = r1.tgExpired
            return r0
    }

    public final java.lang.String getTgVerify() {
            r1 = this;
            java.lang.String r0 = r1.tgVerify
            return r0
    }

    public int hashCode() {
            r2 = this;
            java.lang.String r0 = r2.tgVerify
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.String r1 = r2.tgExpired
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r4 = this;
            java.lang.String r0 = r4.tgVerify
            java.lang.String r1 = r4.tgExpired
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Cfg(tgVerify="
            r2.<init>(r3)
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.String r2 = ", tgExpired="
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ")"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
