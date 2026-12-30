package com.softworks.ytlite;
/* compiled from: Config.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/softworks/ytlite/Video;", "", "id", "", "url", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getUrl", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app/apk_extracted/classes6.dex */
public final class Video {
    private final java.lang.String id;
    private final java.lang.String url;

    public Video(java.lang.String r4, java.lang.String r5) {
            r3 = this;
            r0 = 2
            byte[] r0 = new byte[r0]
            r0 = {x002e: FILL_ARRAY_DATA  , data: [10, 60} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0034: FILL_ARRAY_DATA  , data: [99, 88, 64, -47, 91, 56, -56, -81} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r0 = 3
            byte[] r0 = new byte[r0]
            r0 = {x003c: FILL_ARRAY_DATA  , data: [76, 43, 40} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x0042: FILL_ARRAY_DATA  , data: [57, 89, 68, -52, -122, 37, 38, -71} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r3.<init>()
            r3.id = r4
            r3.url = r5
            return
    }

    public static /* synthetic */ com.softworks.ytlite.Video copy$default(com.softworks.ytlite.Video r0, java.lang.String r1, java.lang.String r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            java.lang.String r1 = r0.id
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            java.lang.String r2 = r0.url
        Lc:
            com.softworks.ytlite.Video r0 = r0.copy(r1, r2)
            return r0
    }

    public final java.lang.String component1() {
            r1 = this;
            java.lang.String r0 = r1.id
            return r0
    }

    public final java.lang.String component2() {
            r1 = this;
            java.lang.String r0 = r1.url
            return r0
    }

    public final com.softworks.ytlite.Video copy(java.lang.String r4, java.lang.String r5) {
            r3 = this;
            r0 = 2
            byte[] r0 = new byte[r0]
            r0 = {x002c: FILL_ARRAY_DATA  , data: [-15, 108} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0032: FILL_ARRAY_DATA  , data: [-104, 8, -8, 11, -9, -113, 127, 19} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r0 = 3
            byte[] r0 = new byte[r0]
            r0 = {x003a: FILL_ARRAY_DATA  , data: [71, -98, -119} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x0040: FILL_ARRAY_DATA  , data: [50, -20, -27, -8, -70, -102, -33, 39} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.softworks.ytlite.Video r0 = new com.softworks.ytlite.Video
            r0.<init>(r4, r5)
            return r0
    }

    public boolean equals(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof com.softworks.ytlite.Video
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            r1 = r6
            com.softworks.ytlite.Video r1 = (com.softworks.ytlite.Video) r1
            java.lang.String r3 = r5.id
            java.lang.String r4 = r1.id
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r3 != 0) goto L18
            return r2
        L18:
            java.lang.String r3 = r5.url
            java.lang.String r1 = r1.url
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r1)
            if (r1 != 0) goto L23
            return r2
        L23:
            return r0
    }

    public final java.lang.String getId() {
            r1 = this;
            java.lang.String r0 = r1.id
            return r0
    }

    public final java.lang.String getUrl() {
            r1 = this;
            java.lang.String r0 = r1.url
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.id
            int r0 = r0.hashCode()
            int r1 = r0 * 31
            java.lang.String r2 = r3.url
            int r2 = r2.hashCode()
            int r1 = r1 + r2
            return r1
    }

    public java.lang.String toString() {
            r4 = this;
            java.lang.String r0 = r4.id
            java.lang.String r1 = r4.url
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Video(id="
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.String r2 = ", url="
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ")"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
