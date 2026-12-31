package com.nexvo.mods;
/* compiled from: NexvoApi.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/nexvo/mods/DevInfo;", "", "exists", "", "expireAt", "", "recId", "", "<init>", "(ZJLjava/lang/String;)V", "getExists", "()Z", "getExpireAt", "()J", "getRecId", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class DevInfo {
    public static final int $stable = 0;
    private final boolean exists;
    private final long expireAt;
    private final java.lang.String recId;

    static {
            return
    }

    public DevInfo(boolean r2, long r3, java.lang.String r5) {
            r1 = this;
            java.lang.String r0 = "recId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r1.<init>()
            r1.exists = r2
            r1.expireAt = r3
            r1.recId = r5
            return
    }

    public static /* synthetic */ com.nexvo.mods.DevInfo copy$default(com.nexvo.mods.DevInfo r0, boolean r1, long r2, java.lang.String r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L6
            boolean r1 = r0.exists
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lc
            long r2 = r0.expireAt
        Lc:
            r5 = r5 & 4
            if (r5 == 0) goto L12
            java.lang.String r4 = r0.recId
        L12:
            com.nexvo.mods.DevInfo r0 = r0.copy(r1, r2, r4)
            return r0
    }

    public final boolean component1() {
            r1 = this;
            boolean r0 = r1.exists
            return r0
    }

    public final long component2() {
            r2 = this;
            long r0 = r2.expireAt
            return r0
    }

    public final java.lang.String component3() {
            r1 = this;
            java.lang.String r0 = r1.recId
            return r0
    }

    public final com.nexvo.mods.DevInfo copy(boolean r2, long r3, java.lang.String r5) {
            r1 = this;
            java.lang.String r0 = "recId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.nexvo.mods.DevInfo r0 = new com.nexvo.mods.DevInfo
            r0.<init>(r2, r3, r5)
            return r0
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof com.nexvo.mods.DevInfo
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.nexvo.mods.DevInfo r8 = (com.nexvo.mods.DevInfo) r8
            boolean r1 = r7.exists
            boolean r3 = r8.exists
            if (r1 == r3) goto L13
            return r2
        L13:
            long r3 = r7.expireAt
            long r5 = r8.expireAt
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L1c
            return r2
        L1c:
            java.lang.String r1 = r7.recId
            java.lang.String r8 = r8.recId
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r8)
            if (r8 != 0) goto L27
            return r2
        L27:
            return r0
    }

    public final boolean getExists() {
            r1 = this;
            boolean r0 = r1.exists
            return r0
    }

    public final long getExpireAt() {
            r2 = this;
            long r0 = r2.expireAt
            return r0
    }

    public final java.lang.String getRecId() {
            r1 = this;
            java.lang.String r0 = r1.recId
            return r0
    }

    public int hashCode() {
            r3 = this;
            boolean r0 = r3.exists
            int r0 = java.lang.Boolean.hashCode(r0)
            int r0 = r0 * 31
            long r1 = r3.expireAt
            int r1 = java.lang.Long.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r3.recId
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r6 = this;
            boolean r0 = r6.exists
            long r1 = r6.expireAt
            java.lang.String r3 = r6.recId
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "DevInfo(exists="
            r4.<init>(r5)
            java.lang.StringBuilder r0 = r4.append(r0)
            java.lang.String r4 = ", expireAt="
            java.lang.StringBuilder r0 = r0.append(r4)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", recId="
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r1 = ")"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
