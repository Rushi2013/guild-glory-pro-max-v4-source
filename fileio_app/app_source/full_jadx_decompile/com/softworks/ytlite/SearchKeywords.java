package com.softworks.ytlite;
/* compiled from: SearchKeywords.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J8\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\u0006\u0010\u0010\u001a\u00020\u0011JF\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\u0006\u0010\u0010\u001a\u00020\u0011JH\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0018\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/softworks/ytlite/SearchKeywords;", "", "()V", "POOL", "", "", "getPOOL", "()Ljava/util/List;", "nextKeyword", "Lkotlin/Pair;", "", "b0", "", "usedIndex", "used", "", "context", "Landroid/content/Context;", "nextTargetKeyword", "pool", "pickFrom", "vary", "kw", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app/apk_extracted/classes6.dex */
public final class SearchKeywords {
    public static final com.softworks.ytlite.SearchKeywords INSTANCE = null;
    private static final java.util.List<java.lang.String> POOL = null;

    static {
            com.softworks.ytlite.SearchKeywords r0 = new com.softworks.ytlite.SearchKeywords
            r0.<init>()
            com.softworks.ytlite.SearchKeywords.INSTANCE = r0
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            com.softworks.ytlite.SearchKeywords.POOL = r0
            return
    }

    private SearchKeywords() {
            r0 = this;
            r0.<init>()
            return
    }

    private final kotlin.Pair<java.lang.String, java.lang.Integer> pickFrom(java.util.List<java.lang.String> r7, long r8, int r10, java.util.Set<java.lang.String> r11, android.content.Context r12) {
            r6 = this;
            int r0 = (int) r8
            java.util.Random r1 = new java.util.Random
            r1.<init>()
            int r2 = r7.size()
            int r1 = r1.nextInt(r2)
            r0 = r0 ^ r1
            int r1 = r7.size()
            int r0 = java.lang.Math.floorMod(r0, r1)
            r1 = r0
            r2 = 0
        L19:
            int r3 = r7.size()
            if (r2 >= r3) goto L45
            java.lang.Object r3 = r7.get(r1)
            java.lang.String r3 = (java.lang.String) r3
            boolean r4 = r11.contains(r3)
            if (r4 != 0) goto L3a
            java.lang.String r4 = r6.vary(r3, r12)
            int r5 = r10 + 1
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            kotlin.Pair r4 = kotlin.TuplesKt.to(r4, r5)
            return r4
        L3a:
            int r2 = r2 + 1
            int r4 = r1 + 1
            int r5 = r7.size()
            int r1 = r4 % r5
            goto L19
        L45:
            java.lang.String r3 = ""
            java.lang.Integer r4 = java.lang.Integer.valueOf(r10)
            kotlin.Pair r3 = kotlin.TuplesKt.to(r3, r4)
            return r3
    }

    private final java.lang.String vary(java.lang.String r4, android.content.Context r5) {
            r3 = this;
            r0 = r4
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            if (r0 != 0) goto L57
            int r0 = r4.length()
            r1 = 5
            if (r0 >= r1) goto L11
            goto L57
        L11:
            java.util.Random r0 = new java.util.Random
            r0.<init>()
            int r0 = r0.nextInt()
            int r0 = java.lang.Math.abs(r0)
            int r0 = r0 % 100
            com.softworks.ytlite.DeviceProfile r1 = com.softworks.ytlite.DeviceProfile.INSTANCE
            int r1 = r1.prefixPercent(r5)
            if (r0 >= r1) goto L56
            com.softworks.ytlite.DeviceProfile r0 = com.softworks.ytlite.DeviceProfile.INSTANCE
            java.util.List r0 = r0.prefixes(r5)
            java.util.Random r1 = new java.util.Random
            r1.<init>()
            int r1 = r1.nextInt()
            int r1 = java.lang.Math.abs(r1)
            int r2 = r0.size()
            int r1 = r1 % r2
            java.lang.Object r1 = r0.get(r1)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.StringBuilder r1 = r2.append(r1)
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.String r1 = r1.toString()
            return r1
        L56:
            return r4
        L57:
            return r4
    }

    public final java.util.List<java.lang.String> getPOOL() {
            r1 = this;
            java.util.List<java.lang.String> r0 = com.softworks.ytlite.SearchKeywords.POOL
            return r0
    }

    public final kotlin.Pair<java.lang.String, java.lang.Integer> nextKeyword(long r9, int r11, java.util.Set<java.lang.String> r12, android.content.Context r13) {
            r8 = this;
            r0 = 4
            byte[] r0 = new byte[r0]
            r0 = {x0048: FILL_ARRAY_DATA  , data: [48, -102, -12, -21} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x004e: FILL_ARRAY_DATA  , data: [69, -23, -111, -113, 96, -2, 41, 113} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x0056: FILL_ARRAY_DATA  , data: [57, 4, -26, -88, -99, -106, -30} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x005e: FILL_ARRAY_DATA  , data: [90, 107, -120, -36, -8, -18, -106, -112} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            com.softworks.ytlite.n r0 = com.softworks.ytlite.n.INSTANCE
            java.util.List r0 = r0.b3()
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L3d
            java.lang.String r1 = ""
            java.lang.Integer r2 = java.lang.Integer.valueOf(r11)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            return r1
        L3d:
            r1 = r8
            r2 = r0
            r3 = r9
            r5 = r11
            r6 = r12
            r7 = r13
            kotlin.Pair r1 = r1.pickFrom(r2, r3, r5, r6, r7)
            return r1
    }

    public final kotlin.Pair<java.lang.String, java.lang.Integer> nextTargetKeyword(java.util.List<java.lang.String> r9, long r10, int r12, java.util.Set<java.lang.String> r13, android.content.Context r14) {
            r8 = this;
            r0 = 4
            byte[] r1 = new byte[r0]
            r1 = {x0066: FILL_ARRAY_DATA  , data: [64, -49, -120, 107} // fill-array
            r2 = 8
            byte[] r3 = new byte[r2]
            r3 = {x006c: FILL_ARRAY_DATA  , data: [48, -96, -25, 7, 94, -29, 77, -62} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r1)
            byte[] r0 = new byte[r0]
            r0 = {x0074: FILL_ARRAY_DATA  , data: [-35, 1, 112, -68} // fill-array
            byte[] r1 = new byte[r2]
            r1 = {x007a: FILL_ARRAY_DATA  , data: [-88, 114, 21, -40, -47, 116, 61, -37} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x0082: FILL_ARRAY_DATA  , data: [44, 92, -99, -119, 72, 100, -24} // fill-array
            byte[] r1 = new byte[r2]
            r1 = {x008a: FILL_ARRAY_DATA  , data: [79, 51, -13, -3, 45, 28, -100, -5} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            r0 = r9
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L44
            r2 = r9
            goto L4b
        L44:
            com.softworks.ytlite.n r0 = com.softworks.ytlite.n.INSTANCE
            java.util.List r0 = r0.b3()
            r2 = r0
        L4b:
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L5c
            java.lang.String r0 = ""
            java.lang.Integer r1 = java.lang.Integer.valueOf(r12)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            return r0
        L5c:
            r1 = r8
            r3 = r10
            r5 = r12
            r6 = r13
            r7 = r14
            kotlin.Pair r0 = r1.pickFrom(r2, r3, r5, r6, r7)
            return r0
    }
}
