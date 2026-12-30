package com.softworks.ytlite;
/* compiled from: TargetStore.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001cB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0014\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\r\u001a\u00020\u000eJ\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0017\u001a\u00020\u0004H\u0002J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0004J\u0010\u0010\u001b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/softworks/ytlite/TargetStore;", "", "()V", "KEY_CACHE", "", "KEY_CACHE_TS", "PREFS", "TAG", "io", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "cache", "", "context", "Landroid/content/Context;", "list", "", "Lcom/softworks/ytlite/TargetStore$Target;", "cached", "enabledTargets", "fetch", "freshTargets", "httpGet", "urlStr", "isEnabled", "", "id", "runFetch", "Target", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app/apk_extracted/classes6.dex */
public final class TargetStore {
    public static final com.softworks.ytlite.TargetStore INSTANCE = null;
    private static final java.lang.String KEY_CACHE = null;
    private static final java.lang.String KEY_CACHE_TS = null;
    private static final java.lang.String PREFS = null;
    private static final java.lang.String TAG = null;
    private static final java.util.concurrent.ExecutorService io = null;

    /* compiled from: TargetStore.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J_\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0013\u0010$\u001a\u00020\b2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\nHÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012¨\u0006("}, d2 = {"Lcom/softworks/ytlite/TargetStore$Target;", "", "id", "", "url", "keywords", "", "enabled", "", "order", "", "node", "sound", "title", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZILjava/lang/String;ZLjava/lang/String;)V", "getEnabled", "()Z", "getId", "()Ljava/lang/String;", "getKeywords", "()Ljava/util/List;", "getNode", "getOrder", "()I", "getSound", "getTitle", "getUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app/apk_extracted/classes6.dex */
    public static final class Target {
        private final boolean enabled;
        private final java.lang.String id;
        private final java.util.List<java.lang.String> keywords;
        private final java.lang.String node;
        private final int order;
        private final boolean sound;
        private final java.lang.String title;
        private final java.lang.String url;

        public Target(java.lang.String r4, java.lang.String r5, java.util.List<java.lang.String> r6, boolean r7, int r8, java.lang.String r9, boolean r10, java.lang.String r11) {
                r3 = this;
                r0 = 2
                byte[] r0 = new byte[r0]
                r0 = {x0070: FILL_ARRAY_DATA  , data: [-103, 40} // fill-array
                r1 = 8
                byte[] r2 = new byte[r1]
                r2 = {x0076: FILL_ARRAY_DATA  , data: [-16, 76, 52, 41, -71, 102, 19, -73} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                r0 = 3
                byte[] r0 = new byte[r0]
                r0 = {x007e: FILL_ARRAY_DATA  , data: [45, -113, -47} // fill-array
                byte[] r2 = new byte[r1]
                r2 = {x0084: FILL_ARRAY_DATA  , data: [88, -3, -67, -74, -82, -8, 105, -63} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                byte[] r0 = new byte[r1]
                r0 = {x008c: FILL_ARRAY_DATA  , data: [-61, 98, -114, -93, 73, -36, 96, -41} // fill-array
                byte[] r2 = new byte[r1]
                r2 = {x0094: FILL_ARRAY_DATA  , data: [-88, 7, -9, -44, 38, -82, 4, -92} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                r0 = 4
                byte[] r0 = new byte[r0]
                r0 = {x009c: FILL_ARRAY_DATA  , data: [-21, -84, 96, -37} // fill-array
                byte[] r2 = new byte[r1]
                r2 = {x00a2: FILL_ARRAY_DATA  , data: [-123, -61, 4, -66, 21, -112, 6, 102} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                r0 = 5
                byte[] r0 = new byte[r0]
                r0 = {x00aa: FILL_ARRAY_DATA  , data: [98, -55, 121, 92, -6} // fill-array
                byte[] r1 = new byte[r1]
                r1 = {x00b2: FILL_ARRAY_DATA  , data: [22, -96, 13, 48, -97, 0, 46, 94} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                r3.<init>()
                r3.id = r4
                r3.url = r5
                r3.keywords = r6
                r3.enabled = r7
                r3.order = r8
                r3.node = r9
                r3.sound = r10
                r3.title = r11
                return
        }

        public static /* synthetic */ com.softworks.ytlite.TargetStore.Target copy$default(com.softworks.ytlite.TargetStore.Target r9, java.lang.String r10, java.lang.String r11, java.util.List r12, boolean r13, int r14, java.lang.String r15, boolean r16, java.lang.String r17, int r18, java.lang.Object r19) {
                r0 = r9
                r1 = r18
                r2 = r1 & 1
                if (r2 == 0) goto La
                java.lang.String r2 = r0.id
                goto Lb
            La:
                r2 = r10
            Lb:
                r3 = r1 & 2
                if (r3 == 0) goto L12
                java.lang.String r3 = r0.url
                goto L13
            L12:
                r3 = r11
            L13:
                r4 = r1 & 4
                if (r4 == 0) goto L1a
                java.util.List<java.lang.String> r4 = r0.keywords
                goto L1b
            L1a:
                r4 = r12
            L1b:
                r5 = r1 & 8
                if (r5 == 0) goto L22
                boolean r5 = r0.enabled
                goto L23
            L22:
                r5 = r13
            L23:
                r6 = r1 & 16
                if (r6 == 0) goto L2a
                int r6 = r0.order
                goto L2b
            L2a:
                r6 = r14
            L2b:
                r7 = r1 & 32
                if (r7 == 0) goto L32
                java.lang.String r7 = r0.node
                goto L33
            L32:
                r7 = r15
            L33:
                r8 = r1 & 64
                if (r8 == 0) goto L3a
                boolean r8 = r0.sound
                goto L3c
            L3a:
                r8 = r16
            L3c:
                r1 = r1 & 128(0x80, float:1.8E-43)
                if (r1 == 0) goto L43
                java.lang.String r1 = r0.title
                goto L45
            L43:
                r1 = r17
            L45:
                r10 = r2
                r11 = r3
                r12 = r4
                r13 = r5
                r14 = r6
                r15 = r7
                r16 = r8
                r17 = r1
                com.softworks.ytlite.TargetStore$Target r0 = r9.copy(r10, r11, r12, r13, r14, r15, r16, r17)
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

        public final java.util.List<java.lang.String> component3() {
                r1 = this;
                java.util.List<java.lang.String> r0 = r1.keywords
                return r0
        }

        public final boolean component4() {
                r1 = this;
                boolean r0 = r1.enabled
                return r0
        }

        public final int component5() {
                r1 = this;
                int r0 = r1.order
                return r0
        }

        public final java.lang.String component6() {
                r1 = this;
                java.lang.String r0 = r1.node
                return r0
        }

        public final boolean component7() {
                r1 = this;
                boolean r0 = r1.sound
                return r0
        }

        public final java.lang.String component8() {
                r1 = this;
                java.lang.String r0 = r1.title
                return r0
        }

        public final com.softworks.ytlite.TargetStore.Target copy(java.lang.String r16, java.lang.String r17, java.util.List<java.lang.String> r18, boolean r19, int r20, java.lang.String r21, boolean r22, java.lang.String r23) {
                r15 = this;
                r0 = 2
                byte[] r0 = new byte[r0]
                r0 = {x007c: FILL_ARRAY_DATA  , data: [115, 104} // fill-array
                r1 = 8
                byte[] r2 = new byte[r1]
                r2 = {x0082: FILL_ARRAY_DATA  , data: [26, 12, 50, -52, -16, -94, -34, 99} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
                r11 = r16
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                r0 = 3
                byte[] r0 = new byte[r0]
                r0 = {x008a: FILL_ARRAY_DATA  , data: [33, -2, 14} // fill-array
                byte[] r2 = new byte[r1]
                r2 = {x0090: FILL_ARRAY_DATA  , data: [84, -116, 98, 72, -63, -54, 24, -8} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
                r12 = r17
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                byte[] r0 = new byte[r1]
                r0 = {x0098: FILL_ARRAY_DATA  , data: [66, 11, 72, 13, -11, -50, -25, 97} // fill-array
                byte[] r2 = new byte[r1]
                r2 = {x00a0: FILL_ARRAY_DATA  , data: [41, 110, 49, 122, -102, -68, -125, 18} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
                r13 = r18
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                r0 = 4
                byte[] r0 = new byte[r0]
                r0 = {x00a8: FILL_ARRAY_DATA  , data: [93, 35, 79, 18} // fill-array
                byte[] r2 = new byte[r1]
                r2 = {x00ae: FILL_ARRAY_DATA  , data: [51, 76, 43, 119, 113, 81, 120, 46} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
                r14 = r21
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                r0 = 5
                byte[] r0 = new byte[r0]
                r0 = {x00b6: FILL_ARRAY_DATA  , data: [-111, -108, -108, 45, 27} // fill-array
                byte[] r1 = new byte[r1]
                r1 = {x00be: FILL_ARRAY_DATA  , data: [-27, -3, -32, 65, 126, 52, -127, -15} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
                r1 = r23
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                com.softworks.ytlite.TargetStore$Target r0 = new com.softworks.ytlite.TargetStore$Target
                r2 = r0
                r3 = r16
                r4 = r17
                r5 = r18
                r6 = r19
                r7 = r20
                r8 = r21
                r9 = r22
                r10 = r23
                r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
                return r0
        }

        public boolean equals(java.lang.Object r6) {
                r5 = this;
                r0 = 1
                if (r5 != r6) goto L4
                return r0
            L4:
                boolean r1 = r6 instanceof com.softworks.ytlite.TargetStore.Target
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                r1 = r6
                com.softworks.ytlite.TargetStore$Target r1 = (com.softworks.ytlite.TargetStore.Target) r1
                java.lang.String r3 = r5.id
                java.lang.String r4 = r1.id
                boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
                if (r3 != 0) goto L18
                return r2
            L18:
                java.lang.String r3 = r5.url
                java.lang.String r4 = r1.url
                boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
                if (r3 != 0) goto L23
                return r2
            L23:
                java.util.List<java.lang.String> r3 = r5.keywords
                java.util.List<java.lang.String> r4 = r1.keywords
                boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
                if (r3 != 0) goto L2e
                return r2
            L2e:
                boolean r3 = r5.enabled
                boolean r4 = r1.enabled
                if (r3 == r4) goto L35
                return r2
            L35:
                int r3 = r5.order
                int r4 = r1.order
                if (r3 == r4) goto L3c
                return r2
            L3c:
                java.lang.String r3 = r5.node
                java.lang.String r4 = r1.node
                boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
                if (r3 != 0) goto L47
                return r2
            L47:
                boolean r3 = r5.sound
                boolean r4 = r1.sound
                if (r3 == r4) goto L4e
                return r2
            L4e:
                java.lang.String r3 = r5.title
                java.lang.String r1 = r1.title
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r1)
                if (r1 != 0) goto L59
                return r2
            L59:
                return r0
        }

        public final boolean getEnabled() {
                r1 = this;
                boolean r0 = r1.enabled
                return r0
        }

        public final java.lang.String getId() {
                r1 = this;
                java.lang.String r0 = r1.id
                return r0
        }

        public final java.util.List<java.lang.String> getKeywords() {
                r1 = this;
                java.util.List<java.lang.String> r0 = r1.keywords
                return r0
        }

        public final java.lang.String getNode() {
                r1 = this;
                java.lang.String r0 = r1.node
                return r0
        }

        public final int getOrder() {
                r1 = this;
                int r0 = r1.order
                return r0
        }

        public final boolean getSound() {
                r1 = this;
                boolean r0 = r1.sound
                return r0
        }

        public final java.lang.String getTitle() {
                r1 = this;
                java.lang.String r0 = r1.title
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
                int r0 = r1 * 31
                java.util.List<java.lang.String> r2 = r3.keywords
                int r2 = r2.hashCode()
                int r0 = r0 + r2
                int r1 = r0 * 31
                boolean r2 = r3.enabled
                int r2 = java.lang.Boolean.hashCode(r2)
                int r1 = r1 + r2
                int r0 = r1 * 31
                int r2 = r3.order
                int r2 = java.lang.Integer.hashCode(r2)
                int r0 = r0 + r2
                int r1 = r0 * 31
                java.lang.String r2 = r3.node
                int r2 = r2.hashCode()
                int r1 = r1 + r2
                int r0 = r1 * 31
                boolean r2 = r3.sound
                int r2 = java.lang.Boolean.hashCode(r2)
                int r0 = r0 + r2
                int r1 = r0 * 31
                java.lang.String r2 = r3.title
                int r2 = r2.hashCode()
                int r1 = r1 + r2
                return r1
        }

        public java.lang.String toString() {
                r10 = this;
                java.lang.String r0 = r10.id
                java.lang.String r1 = r10.url
                java.util.List<java.lang.String> r2 = r10.keywords
                boolean r3 = r10.enabled
                int r4 = r10.order
                java.lang.String r5 = r10.node
                boolean r6 = r10.sound
                java.lang.String r7 = r10.title
                java.lang.StringBuilder r8 = new java.lang.StringBuilder
                r8.<init>()
                java.lang.String r9 = "Target(id="
                java.lang.StringBuilder r8 = r8.append(r9)
                java.lang.StringBuilder r0 = r8.append(r0)
                java.lang.String r8 = ", url="
                java.lang.StringBuilder r0 = r0.append(r8)
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", keywords="
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.StringBuilder r0 = r0.append(r2)
                java.lang.String r1 = ", enabled="
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.StringBuilder r0 = r0.append(r3)
                java.lang.String r1 = ", order="
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.StringBuilder r0 = r0.append(r4)
                java.lang.String r1 = ", node="
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.StringBuilder r0 = r0.append(r5)
                java.lang.String r1 = ", sound="
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.StringBuilder r0 = r0.append(r6)
                java.lang.String r1 = ", title="
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.StringBuilder r0 = r0.append(r7)
                java.lang.String r1 = ")"
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    public static /* synthetic */ java.lang.Thread $r8$lambda$H8nSHLUg4dlK4Zsv7su6TtwaD_Q(java.lang.Runnable r0) {
            java.lang.Thread r0 = io$lambda$1(r0)
            return r0
    }

    public static /* synthetic */ void $r8$lambda$U0DtqbSLGQzKTlT75us2GK3ZiC4(android.content.Context r0) {
            fetch$lambda$4(r0)
            return
    }

    static {
            r0 = 11
            byte[] r0 = new byte[r0]
            r0 = {x005a: FILL_ARRAY_DATA  , data: [110, 32, -38, -64, -64, -26, -107, -41, 85, 51, -51} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0064: FILL_ARRAY_DATA  , data: [58, 65, -88, -89, -91, -110, -58, -93} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            com.softworks.ytlite.TargetStore.TAG = r0
            r0 = 12
            byte[] r0 = new byte[r0]
            r0 = {x006c: FILL_ARRAY_DATA  , data: [-53, 127, -66, 90, 6, 15, -122, -8, -53, 113, -66, 88} // fill-array
            byte[] r2 = new byte[r1]
            r2 = {x0076: FILL_ARRAY_DATA  , data: [-65, 30, -52, 61, 99, 123, -39, -117} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            com.softworks.ytlite.TargetStore.PREFS = r0
            r0 = 5
            byte[] r0 = new byte[r0]
            r0 = {x007e: FILL_ARRAY_DATA  , data: [-82, -116, -45, -81, -75} // fill-array
            byte[] r2 = new byte[r1]
            r2 = {x0086: FILL_ARRAY_DATA  , data: [-51, -19, -80, -57, -48, -78, 88, 124} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            com.softworks.ytlite.TargetStore.KEY_CACHE = r0
            byte[] r0 = new byte[r1]
            r0 = {x008e: FILL_ARRAY_DATA  , data: [20, 94, 115, -9, 71, -58, 28, 66} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x0096: FILL_ARRAY_DATA  , data: [119, 63, 16, -97, 34, -103, 104, 49} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            com.softworks.ytlite.TargetStore.KEY_CACHE_TS = r0
            com.softworks.ytlite.TargetStore r0 = new com.softworks.ytlite.TargetStore
            r0.<init>()
            com.softworks.ytlite.TargetStore.INSTANCE = r0
            com.softworks.ytlite.TargetStore$$ExternalSyntheticLambda0 r0 = new com.softworks.ytlite.TargetStore$$ExternalSyntheticLambda0
            r0.<init>()
            java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.newSingleThreadExecutor(r0)
            com.softworks.ytlite.TargetStore.io = r0
            return
    }

    private TargetStore() {
            r0 = this;
            r0.<init>()
            return
    }

    private final void cache(android.content.Context r11, java.util.List<com.softworks.ytlite.TargetStore.Target> r12) {
            r10 = this;
            org.json.JSONArray r0 = new org.json.JSONArray     // Catch: java.lang.Throwable -> L13e
            r0.<init>()     // Catch: java.lang.Throwable -> L13e
            java.util.Iterator r1 = r12.iterator()     // Catch: java.lang.Throwable -> L13e
        La:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L13e
            r3 = 1
            r4 = 0
            r5 = 8
            if (r2 == 0) goto Lf1
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L13e
            com.softworks.ytlite.TargetStore$Target r2 = (com.softworks.ytlite.TargetStore.Target) r2     // Catch: java.lang.Throwable -> L13e
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L13e
            r6.<init>()     // Catch: java.lang.Throwable -> L13e
            r7 = 2
            byte[] r7 = new byte[r7]     // Catch: java.lang.Throwable -> L13e
            r7 = {x0140: FILL_ARRAY_DATA  , data: [-112, -23} // fill-array     // Catch: java.lang.Throwable -> L13e
            byte[] r8 = new byte[r5]     // Catch: java.lang.Throwable -> L13e
            r8 = {x0146: FILL_ARRAY_DATA  , data: [-7, -115, -4, 4, -85, 103, 47, -84} // fill-array     // Catch: java.lang.Throwable -> L13e
            java.lang.String r7 = com.softworks.ytlite.StringFog.decrypt(r7, r8)     // Catch: java.lang.Throwable -> L13e
            java.lang.String r8 = r2.getId()     // Catch: java.lang.Throwable -> L13e
            org.json.JSONObject r6 = r6.put(r7, r8)     // Catch: java.lang.Throwable -> L13e
            r7 = 3
            byte[] r8 = new byte[r7]     // Catch: java.lang.Throwable -> L13e
            r8 = {x014e: FILL_ARRAY_DATA  , data: [-109, 15, -119} // fill-array     // Catch: java.lang.Throwable -> L13e
            byte[] r9 = new byte[r5]     // Catch: java.lang.Throwable -> L13e
            r9 = {x0154: FILL_ARRAY_DATA  , data: [-26, 125, -27, -128, 42, -16, 5, 62} // fill-array     // Catch: java.lang.Throwable -> L13e
            java.lang.String r8 = com.softworks.ytlite.StringFog.decrypt(r8, r9)     // Catch: java.lang.Throwable -> L13e
            java.lang.String r9 = r2.getUrl()     // Catch: java.lang.Throwable -> L13e
            org.json.JSONObject r6 = r6.put(r8, r9)     // Catch: java.lang.Throwable -> L13e
            byte[] r8 = new byte[r3]     // Catch: java.lang.Throwable -> L13e
            r9 = -11
            r8[r4] = r9     // Catch: java.lang.Throwable -> L13e
            byte[] r9 = new byte[r5]     // Catch: java.lang.Throwable -> L13e
            r9 = {x015c: FILL_ARRAY_DATA  , data: [-112, 101, -59, -79, 117, 34, -1, -99} // fill-array     // Catch: java.lang.Throwable -> L13e
            java.lang.String r8 = com.softworks.ytlite.StringFog.decrypt(r8, r9)     // Catch: java.lang.Throwable -> L13e
            boolean r9 = r2.getEnabled()     // Catch: java.lang.Throwable -> L13e
            org.json.JSONObject r6 = r6.put(r8, r9)     // Catch: java.lang.Throwable -> L13e
            byte[] r8 = new byte[r3]     // Catch: java.lang.Throwable -> L13e
            r9 = 14
            r8[r4] = r9     // Catch: java.lang.Throwable -> L13e
            byte[] r9 = new byte[r5]     // Catch: java.lang.Throwable -> L13e
            r9 = {x0164: FILL_ARRAY_DATA  , data: [97, 70, 17, -85, 84, 119, -92, 7} // fill-array     // Catch: java.lang.Throwable -> L13e
            java.lang.String r8 = com.softworks.ytlite.StringFog.decrypt(r8, r9)     // Catch: java.lang.Throwable -> L13e
            int r9 = r2.getOrder()     // Catch: java.lang.Throwable -> L13e
            org.json.JSONObject r6 = r6.put(r8, r9)     // Catch: java.lang.Throwable -> L13e
            byte[] r8 = new byte[r3]     // Catch: java.lang.Throwable -> L13e
            r9 = -75
            r8[r4] = r9     // Catch: java.lang.Throwable -> L13e
            byte[] r9 = new byte[r5]     // Catch: java.lang.Throwable -> L13e
            r9 = {x016c: FILL_ARRAY_DATA  , data: [-37, 7, -54, -7, 2, -37, -72, -57} // fill-array     // Catch: java.lang.Throwable -> L13e
            java.lang.String r8 = com.softworks.ytlite.StringFog.decrypt(r8, r9)     // Catch: java.lang.Throwable -> L13e
            java.lang.String r9 = r2.getNode()     // Catch: java.lang.Throwable -> L13e
            org.json.JSONObject r6 = r6.put(r8, r9)     // Catch: java.lang.Throwable -> L13e
            byte[] r8 = new byte[r3]     // Catch: java.lang.Throwable -> L13e
            r8[r4] = r7     // Catch: java.lang.Throwable -> L13e
            byte[] r7 = new byte[r5]     // Catch: java.lang.Throwable -> L13e
            r7 = {x0174: FILL_ARRAY_DATA  , data: [112, 68, 57, -43, 111, 116, -47, 114} // fill-array     // Catch: java.lang.Throwable -> L13e
            java.lang.String r7 = com.softworks.ytlite.StringFog.decrypt(r8, r7)     // Catch: java.lang.Throwable -> L13e
            boolean r8 = r2.getSound()     // Catch: java.lang.Throwable -> L13e
            org.json.JSONObject r6 = r6.put(r7, r8)     // Catch: java.lang.Throwable -> L13e
            byte[] r7 = new byte[r3]     // Catch: java.lang.Throwable -> L13e
            r8 = 6
            r7[r4] = r8     // Catch: java.lang.Throwable -> L13e
            byte[] r8 = new byte[r5]     // Catch: java.lang.Throwable -> L13e
            r8 = {x017c: FILL_ARRAY_DATA  , data: [114, -69, 14, -14, -60, -94, -21, -36} // fill-array     // Catch: java.lang.Throwable -> L13e
            java.lang.String r7 = com.softworks.ytlite.StringFog.decrypt(r7, r8)     // Catch: java.lang.Throwable -> L13e
            java.lang.String r8 = r2.getTitle()     // Catch: java.lang.Throwable -> L13e
            org.json.JSONObject r6 = r6.put(r7, r8)     // Catch: java.lang.Throwable -> L13e
            org.json.JSONArray r7 = new org.json.JSONArray     // Catch: java.lang.Throwable -> L13e
            r7.<init>()     // Catch: java.lang.Throwable -> L13e
            java.util.List r8 = r2.getKeywords()     // Catch: java.lang.Throwable -> L13e
            java.util.Iterator r8 = r8.iterator()     // Catch: java.lang.Throwable -> L13e
        Lcb:
            boolean r9 = r8.hasNext()     // Catch: java.lang.Throwable -> L13e
            if (r9 == 0) goto Ldb
            java.lang.Object r9 = r8.next()     // Catch: java.lang.Throwable -> L13e
            java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.Throwable -> L13e
            r7.put(r9)     // Catch: java.lang.Throwable -> L13e
            goto Lcb
        Ldb:
            byte[] r3 = new byte[r3]     // Catch: java.lang.Throwable -> L13e
            r8 = 4
            r3[r4] = r8     // Catch: java.lang.Throwable -> L13e
            byte[] r4 = new byte[r5]     // Catch: java.lang.Throwable -> L13e
            r4 = {x0184: FILL_ARRAY_DATA  , data: [111, -119, -73, -23, 89, -40, -69, 85} // fill-array     // Catch: java.lang.Throwable -> L13e
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r4)     // Catch: java.lang.Throwable -> L13e
            r6.put(r3, r7)     // Catch: java.lang.Throwable -> L13e
            r0.put(r6)     // Catch: java.lang.Throwable -> L13e
            goto La
        Lf1:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L13e
            r1.<init>()     // Catch: java.lang.Throwable -> L13e
            byte[] r2 = new byte[r3]     // Catch: java.lang.Throwable -> L13e
            r3 = 64
            r2[r4] = r3     // Catch: java.lang.Throwable -> L13e
            byte[] r3 = new byte[r5]     // Catch: java.lang.Throwable -> L13e
            r3 = {x018c: FILL_ARRAY_DATA  , data: [52, 16, 70, 62, 89, 24, -3, 116} // fill-array     // Catch: java.lang.Throwable -> L13e
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r3)     // Catch: java.lang.Throwable -> L13e
            org.json.JSONObject r1 = r1.put(r2, r0)     // Catch: java.lang.Throwable -> L13e
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L13e
            r2 = 13
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L13e
            r2 = {x0194: FILL_ARRAY_DATA  , data: [-124, -24, 39, 79, -56, -30, 43, 44, -40, -87, 90, 21, -109} // fill-array     // Catch: java.lang.Throwable -> L13e
            byte[] r3 = new byte[r5]     // Catch: java.lang.Throwable -> L13e
            r3 = {x01a0: FILL_ARRAY_DATA  , data: [-16, -121, 116, 59, -70, -117, 69, 75} // fill-array     // Catch: java.lang.Throwable -> L13e
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r3)     // Catch: java.lang.Throwable -> L13e
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)     // Catch: java.lang.Throwable -> L13e
            java.lang.String r2 = com.softworks.ytlite.TargetStore.PREFS     // Catch: java.lang.Throwable -> L13e
            android.content.SharedPreferences r2 = r11.getSharedPreferences(r2, r4)     // Catch: java.lang.Throwable -> L13e
            android.content.SharedPreferences$Editor r2 = r2.edit()     // Catch: java.lang.Throwable -> L13e
            java.lang.String r3 = com.softworks.ytlite.TargetStore.KEY_CACHE     // Catch: java.lang.Throwable -> L13e
            android.content.SharedPreferences$Editor r2 = r2.putString(r3, r1)     // Catch: java.lang.Throwable -> L13e
            java.lang.String r3 = com.softworks.ytlite.TargetStore.KEY_CACHE_TS     // Catch: java.lang.Throwable -> L13e
            long r4 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L13e
            android.content.SharedPreferences$Editor r2 = r2.putLong(r3, r4)     // Catch: java.lang.Throwable -> L13e
            r2.apply()     // Catch: java.lang.Throwable -> L13e
            goto L13f
        L13e:
            r0 = move-exception
        L13f:
            return
    }

    private final java.util.List<com.softworks.ytlite.TargetStore.Target> cached(android.content.Context r31) {
            r30 = this;
            java.lang.String r0 = ""
            java.lang.String r1 = com.softworks.ytlite.TargetStore.PREFS     // Catch: java.lang.Throwable -> L1c4
            r2 = 0
            r3 = r31
            android.content.SharedPreferences r1 = r3.getSharedPreferences(r1, r2)     // Catch: java.lang.Throwable -> L1c4
            java.lang.String r4 = com.softworks.ytlite.TargetStore.KEY_CACHE_TS     // Catch: java.lang.Throwable -> L1c4
            r5 = 0
            long r7 = r1.getLong(r4, r5)     // Catch: java.lang.Throwable -> L1c4
            int r4 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r4 == 0) goto L1bd
            long r4 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L1c4
            long r4 = r4 - r7
            r9 = 900000(0xdbba0, double:4.44659E-318)
            int r4 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r4 <= 0) goto L27
            r27 = r1
            goto L1bf
        L27:
            java.lang.String r4 = com.softworks.ytlite.TargetStore.KEY_CACHE     // Catch: java.lang.Throwable -> L1c4
            r5 = 0
            java.lang.String r4 = r1.getString(r4, r5)     // Catch: java.lang.Throwable -> L1c4
            if (r4 != 0) goto L35
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()     // Catch: java.lang.Throwable -> L1c4
            return r0
        L35:
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L1c4
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L1c4
            r6 = 1
            byte[] r9 = new byte[r6]     // Catch: java.lang.Throwable -> L1c4
            r10 = 55
            r9[r2] = r10     // Catch: java.lang.Throwable -> L1c4
            r10 = 8
            byte[] r11 = new byte[r10]     // Catch: java.lang.Throwable -> L1c4
            r11 = {x01cc: FILL_ARRAY_DATA  , data: [67, 98, -97, -21, 96, -3, 89, -111} // fill-array     // Catch: java.lang.Throwable -> L1c4
            java.lang.String r9 = com.softworks.ytlite.StringFog.decrypt(r9, r11)     // Catch: java.lang.Throwable -> L1c4
            org.json.JSONArray r5 = r5.optJSONArray(r9)     // Catch: java.lang.Throwable -> L1c4
            if (r5 != 0) goto L57
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()     // Catch: java.lang.Throwable -> L1c4
            return r0
        L57:
            java.util.ArrayList r9 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L1c4
            r9.<init>()     // Catch: java.lang.Throwable -> L1c4
            r11 = 0
            int r12 = r5.length()     // Catch: java.lang.Throwable -> L1c4
        L61:
            if (r11 >= r12) goto L1b4
            org.json.JSONObject r13 = r5.getJSONObject(r11)     // Catch: java.lang.Throwable -> L1c4
            java.util.ArrayList r14 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L1c4
            r14.<init>()     // Catch: java.lang.Throwable -> L1c4
            byte[] r15 = new byte[r6]     // Catch: java.lang.Throwable -> L1c4
            r16 = 72
            r15[r2] = r16     // Catch: java.lang.Throwable -> L1c4
            byte[] r2 = new byte[r10]     // Catch: java.lang.Throwable -> L1c4
            r2 = {x01d4: FILL_ARRAY_DATA  , data: [35, 125, 124, 11, 95, -11, -117, -2} // fill-array     // Catch: java.lang.Throwable -> L1c4
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r15, r2)     // Catch: java.lang.Throwable -> L1c4
            org.json.JSONArray r2 = r13.optJSONArray(r2)     // Catch: java.lang.Throwable -> L1c4
            if (r2 == 0) goto L94
            r15 = 0
            int r6 = r2.length()     // Catch: java.lang.Throwable -> L1c4
        L86:
            if (r15 >= r6) goto L94
            java.lang.String r10 = r2.optString(r15)     // Catch: java.lang.Throwable -> L1c4
            r14.add(r10)     // Catch: java.lang.Throwable -> L1c4
            int r15 = r15 + 1
            r10 = 8
            goto L86
        L94:
            com.softworks.ytlite.TargetStore$Target r6 = new com.softworks.ytlite.TargetStore$Target     // Catch: java.lang.Throwable -> L1c4
            r10 = 2
            byte[] r10 = new byte[r10]     // Catch: java.lang.Throwable -> L1c4
            r10 = {x01dc: FILL_ARRAY_DATA  , data: [-30, -23} // fill-array     // Catch: java.lang.Throwable -> L1c4
            r27 = r1
            r15 = 8
            byte[] r1 = new byte[r15]     // Catch: java.lang.Throwable -> L1c4
            r1 = {x01e2: FILL_ARRAY_DATA  , data: [-117, -115, 43, -120, 63, -103, -126, -60} // fill-array     // Catch: java.lang.Throwable -> L1c4
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r10, r1)     // Catch: java.lang.Throwable -> L1c4
            java.lang.String r1 = r13.optString(r1, r0)     // Catch: java.lang.Throwable -> L1c4
            r10 = 14
            byte[] r15 = new byte[r10]     // Catch: java.lang.Throwable -> L1c4
            r15 = {x01ea: FILL_ARRAY_DATA  , data: [3, 12, 5, -101, -44, -89, -62, -12, 11, 84, 95, -26, -114, -4} // fill-array     // Catch: java.lang.Throwable -> L1c4
            r28 = r2
            r10 = 8
            byte[] r2 = new byte[r10]     // Catch: java.lang.Throwable -> L1c4
            r2 = {x01f6: FILL_ARRAY_DATA  , data: [108, 124, 113, -56, -96, -43, -85, -102} // fill-array     // Catch: java.lang.Throwable -> L1c4
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r15, r2)     // Catch: java.lang.Throwable -> L1c4
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)     // Catch: java.lang.Throwable -> L1c4
            r2 = 3
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L1c4
            r2 = {x01fe: FILL_ARRAY_DATA  , data: [60, -34, -26} // fill-array     // Catch: java.lang.Throwable -> L1c4
            r10 = 8
            byte[] r15 = new byte[r10]     // Catch: java.lang.Throwable -> L1c4
            r15 = {x0204: FILL_ARRAY_DATA  , data: [73, -84, -118, 107, 10, 59, 3, -40} // fill-array     // Catch: java.lang.Throwable -> L1c4
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r15)     // Catch: java.lang.Throwable -> L1c4
            java.lang.String r2 = r13.optString(r2, r0)     // Catch: java.lang.Throwable -> L1c4
            r10 = 14
            byte[] r15 = new byte[r10]     // Catch: java.lang.Throwable -> L1c4
            r15 = {x020c: FILL_ARRAY_DATA  , data: [82, 68, 126, 123, 103, -119, -28, 53, 90, 28, 36, 6, 61, -46} // fill-array     // Catch: java.lang.Throwable -> L1c4
            r10 = 8
            byte[] r3 = new byte[r10]     // Catch: java.lang.Throwable -> L1c4
            r3 = {x0218: FILL_ARRAY_DATA  , data: [61, 52, 10, 40, 19, -5, -115, 91} // fill-array     // Catch: java.lang.Throwable -> L1c4
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r15, r3)     // Catch: java.lang.Throwable -> L1c4
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)     // Catch: java.lang.Throwable -> L1c4
            r21 = r14
            java.util.List r21 = (java.util.List) r21     // Catch: java.lang.Throwable -> L1c4
            r3 = 1
            byte[] r10 = new byte[r3]     // Catch: java.lang.Throwable -> L1c4
            r3 = 82
            r15 = 0
            r10[r15] = r3     // Catch: java.lang.Throwable -> L1c4
            r3 = 8
            byte[] r15 = new byte[r3]     // Catch: java.lang.Throwable -> L1c4
            r15 = {x0220: FILL_ARRAY_DATA  , data: [55, 2, 27, -76, 7, -114, -104, -39} // fill-array     // Catch: java.lang.Throwable -> L1c4
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r10, r15)     // Catch: java.lang.Throwable -> L1c4
            r10 = 1
            boolean r22 = r13.optBoolean(r3, r10)     // Catch: java.lang.Throwable -> L1c4
            byte[] r3 = new byte[r10]     // Catch: java.lang.Throwable -> L1c4
            r10 = -121(0xffffffffffffff87, float:NaN)
            r15 = 0
            r3[r15] = r10     // Catch: java.lang.Throwable -> L1c4
            r10 = 8
            byte[] r15 = new byte[r10]     // Catch: java.lang.Throwable -> L1c4
            r15 = {x0228: FILL_ARRAY_DATA  , data: [-24, -120, 8, -62, -118, -73, -30, -34} // fill-array     // Catch: java.lang.Throwable -> L1c4
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r15)     // Catch: java.lang.Throwable -> L1c4
            r10 = 0
            int r23 = r13.optInt(r3, r10)     // Catch: java.lang.Throwable -> L1c4
            r3 = 1
            byte[] r15 = new byte[r3]     // Catch: java.lang.Throwable -> L1c4
            r3 = 93
            r15[r10] = r3     // Catch: java.lang.Throwable -> L1c4
            r3 = 8
            byte[] r10 = new byte[r3]     // Catch: java.lang.Throwable -> L1c4
            r10 = {x0230: FILL_ARRAY_DATA  , data: [51, 94, 3, 59, 23, -24, 72, 17} // fill-array     // Catch: java.lang.Throwable -> L1c4
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r15, r10)     // Catch: java.lang.Throwable -> L1c4
            java.lang.String r3 = r13.optString(r3, r0)     // Catch: java.lang.Throwable -> L1c4
            r10 = 14
            byte[] r15 = new byte[r10]     // Catch: java.lang.Throwable -> L1c4
            r15 = {x0238: FILL_ARRAY_DATA  , data: [-22, -29, 111, -73, -52, 77, -77, -42, -30, -69, 53, -54, -106, 22} // fill-array     // Catch: java.lang.Throwable -> L1c4
            r29 = r4
            r10 = 8
            byte[] r4 = new byte[r10]     // Catch: java.lang.Throwable -> L1c4
            r4 = {x0244: FILL_ARRAY_DATA  , data: [-123, -109, 27, -28, -72, 63, -38, -72} // fill-array     // Catch: java.lang.Throwable -> L1c4
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r15, r4)     // Catch: java.lang.Throwable -> L1c4
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)     // Catch: java.lang.Throwable -> L1c4
            r4 = 1
            byte[] r10 = new byte[r4]     // Catch: java.lang.Throwable -> L1c4
            r4 = 122(0x7a, float:1.71E-43)
            r15 = 0
            r10[r15] = r4     // Catch: java.lang.Throwable -> L1c4
            r4 = 8
            byte[] r15 = new byte[r4]     // Catch: java.lang.Throwable -> L1c4
            r15 = {x024c: FILL_ARRAY_DATA  , data: [9, 33, 6, 88, -116, 29, -16, -8} // fill-array     // Catch: java.lang.Throwable -> L1c4
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r10, r15)     // Catch: java.lang.Throwable -> L1c4
            r10 = 0
            boolean r25 = r13.optBoolean(r4, r10)     // Catch: java.lang.Throwable -> L1c4
            r4 = 1
            byte[] r15 = new byte[r4]     // Catch: java.lang.Throwable -> L1c4
            r16 = 58
            r15[r10] = r16     // Catch: java.lang.Throwable -> L1c4
            r4 = 8
            byte[] r10 = new byte[r4]     // Catch: java.lang.Throwable -> L1c4
            r10 = {x0254: FILL_ARRAY_DATA  , data: [78, 72, 9, -18, -64, 47, 48, 121} // fill-array     // Catch: java.lang.Throwable -> L1c4
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r15, r10)     // Catch: java.lang.Throwable -> L1c4
            java.lang.String r4 = r13.optString(r4, r0)     // Catch: java.lang.Throwable -> L1c4
            r10 = 14
            byte[] r10 = new byte[r10]     // Catch: java.lang.Throwable -> L1c4
            r10 = {x025c: FILL_ARRAY_DATA  , data: [-5, 101, -76, 34, -76, -80, -44, 44, -13, 61, -18, 95, -18, -21} // fill-array     // Catch: java.lang.Throwable -> L1c4
            r17 = r0
            r15 = 8
            byte[] r0 = new byte[r15]     // Catch: java.lang.Throwable -> L1c4
            r0 = {x0268: FILL_ARRAY_DATA  , data: [-108, 21, -64, 113, -64, -62, -67, 66} // fill-array     // Catch: java.lang.Throwable -> L1c4
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r10, r0)     // Catch: java.lang.Throwable -> L1c4
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)     // Catch: java.lang.Throwable -> L1c4
            r18 = r6
            r19 = r1
            r20 = r2
            r24 = r3
            r26 = r4
            r18.<init>(r19, r20, r21, r22, r23, r24, r25, r26)     // Catch: java.lang.Throwable -> L1c4
            r9.add(r6)     // Catch: java.lang.Throwable -> L1c4
            int r11 = r11 + 1
            r3 = r31
            r10 = r15
            r0 = r17
            r1 = r27
            r4 = r29
            r2 = 0
            r6 = 1
            goto L61
        L1b4:
            r27 = r1
            r29 = r4
            r0 = r9
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> L1c4
            goto L1c3
        L1bd:
            r27 = r1
        L1bf:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()     // Catch: java.lang.Throwable -> L1c4
        L1c3:
            goto L1ca
        L1c4:
            r0 = move-exception
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            r0 = r1
        L1ca:
            return r0
    }

    private static final void fetch$lambda$4(android.content.Context r2) {
            r0 = 8
            byte[] r1 = new byte[r0]
            r1 = {x001a: FILL_ARRAY_DATA  , data: [-37, -18, 8, 107, -47, -93, -53, -84} // fill-array
            byte[] r0 = new byte[r0]
            r0 = {x0022: FILL_ARRAY_DATA  , data: [-1, -115, 103, 5, -91, -58, -77, -40} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r1, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            com.softworks.ytlite.TargetStore r0 = com.softworks.ytlite.TargetStore.INSTANCE
            r0.runFetch(r2)
            return
    }

    private final java.lang.String httpGet(java.lang.String r9) {
            r8 = this;
            r0 = 0
            java.net.URL r1 = new java.net.URL     // Catch: java.lang.Throwable -> Lf5
            r1.<init>(r9)     // Catch: java.lang.Throwable -> Lf5
            java.net.URLConnection r1 = r1.openConnection()     // Catch: java.lang.Throwable -> Lf5
            r2 = 63
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> Lf5
            r2 = {x0126: FILL_ARRAY_DATA  , data: [-31, 115, -3, 47, -19, 98, -94, -31, -31, 105, -27, 99, -81, 100, -29, -20, -18, 117, -27, 99, -71, 110, -29, -31, -32, 104, -68, 45, -72, 109, -81, -81, -5, 127, -31, 38, -19, 107, -94, -7, -18, 40, -1, 38, -71, 47, -117, -5, -5, 118, -60, 17, -127, 66, -84, -31, -31, 99, -14, 55, -92, 110, -83} // fill-array     // Catch: java.lang.Throwable -> Lf5
            r3 = 8
            byte[] r4 = new byte[r3]     // Catch: java.lang.Throwable -> Lf5
            r4 = {x014a: FILL_ARRAY_DATA  , data: [-113, 6, -111, 67, -51, 1, -61, -113} // fill-array     // Catch: java.lang.Throwable -> Lf5
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r4)     // Catch: java.lang.Throwable -> Lf5
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)     // Catch: java.lang.Throwable -> Lf5
            java.net.HttpURLConnection r1 = (java.net.HttpURLConnection) r1     // Catch: java.lang.Throwable -> Lf5
            r2 = 3
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> Lee
            r2 = {x0152: FILL_ARRAY_DATA  , data: [-126, 33, -113} // fill-array     // Catch: java.lang.Throwable -> Lee
            byte[] r4 = new byte[r3]     // Catch: java.lang.Throwable -> Lee
            r4 = {x0158: FILL_ARRAY_DATA  , data: [-59, 100, -37, -83, -103, 34, -27, 125} // fill-array     // Catch: java.lang.Throwable -> Lee
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r4)     // Catch: java.lang.Throwable -> Lee
            r1.setRequestMethod(r2)     // Catch: java.lang.Throwable -> Lee
            java.util.Random r2 = new java.util.Random     // Catch: java.lang.Throwable -> Lee
            r2.<init>()     // Catch: java.lang.Throwable -> Lee
            int r2 = r2.nextInt()     // Catch: java.lang.Throwable -> Lee
            int r2 = java.lang.Math.abs(r2)     // Catch: java.lang.Throwable -> Lee
            int r2 = r2 % 3000
            int r2 = r2 + 5000
            r1.setConnectTimeout(r2)     // Catch: java.lang.Throwable -> Lee
            r1.setReadTimeout(r2)     // Catch: java.lang.Throwable -> Lee
            r4 = 6
            byte[] r4 = new byte[r4]     // Catch: java.lang.Throwable -> Lee
            r4 = {x0160: FILL_ARRAY_DATA  , data: [-75, 116, -44, 61, 117, -102} // fill-array     // Catch: java.lang.Throwable -> Lee
            byte[] r5 = new byte[r3]     // Catch: java.lang.Throwable -> Lee
            r5 = {x0168: FILL_ARRAY_DATA  , data: [-12, 23, -73, 88, 5, -18, -103, 24} // fill-array     // Catch: java.lang.Throwable -> Lee
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r5)     // Catch: java.lang.Throwable -> Lee
            r5 = 16
            byte[] r5 = new byte[r5]     // Catch: java.lang.Throwable -> Lee
            r5 = {x0170: FILL_ARRAY_DATA  , data: [-49, -11, 24, 72, -15, 65, 26, -63, -57, -22, 6, 11, -14, 81, 20, -37} // fill-array     // Catch: java.lang.Throwable -> Lee
            byte[] r6 = new byte[r3]     // Catch: java.lang.Throwable -> Lee
            r6 = {x017c: FILL_ARRAY_DATA  , data: [-82, -123, 104, 36, -104, 34, 123, -75} // fill-array     // Catch: java.lang.Throwable -> Lee
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r5, r6)     // Catch: java.lang.Throwable -> Lee
            r1.setRequestProperty(r4, r5)     // Catch: java.lang.Throwable -> Lee
            r4 = 13
            byte[] r4 = new byte[r4]     // Catch: java.lang.Throwable -> Lee
            r4 = {x0184: FILL_ARRAY_DATA  , data: [-59, -114, 35, 40, 44, 77, -65, 4, -24, -101, 50, 47, 37} // fill-array     // Catch: java.lang.Throwable -> Lee
            byte[] r5 = new byte[r3]     // Catch: java.lang.Throwable -> Lee
            r5 = {x0190: FILL_ARRAY_DATA  , data: [-122, -17, 64, 64, 73, 96, -4, 107} // fill-array     // Catch: java.lang.Throwable -> Lee
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r5)     // Catch: java.lang.Throwable -> Lee
            byte[] r5 = new byte[r3]     // Catch: java.lang.Throwable -> Lee
            r5 = {x0198: FILL_ARRAY_DATA  , data: [78, -109, -82, 108, 38, -90, -12, -47} // fill-array     // Catch: java.lang.Throwable -> Lee
            byte[] r3 = new byte[r3]     // Catch: java.lang.Throwable -> Lee
            r3 = {x01a0: FILL_ARRAY_DATA  , data: [32, -4, -125, 15, 71, -59, -100, -76} // fill-array     // Catch: java.lang.Throwable -> Lee
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r5, r3)     // Catch: java.lang.Throwable -> Lee
            r1.setRequestProperty(r4, r3)     // Catch: java.lang.Throwable -> Lee
            int r3 = r1.getResponseCode()     // Catch: java.lang.Throwable -> Lee
            r4 = 200(0xc8, float:2.8E-43)
            r5 = 0
            if (r4 > r3) goto L9d
            r4 = 300(0x12c, float:4.2E-43)
            if (r3 >= r4) goto L9d
            r5 = 1
        L9d:
            if (r5 != 0) goto Lbf
            java.lang.String r4 = com.softworks.ytlite.TargetStore.TAG     // Catch: java.lang.Throwable -> Lee
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lee
            r5.<init>()     // Catch: java.lang.Throwable -> Lee
            java.lang.String r6 = "targets GET → "
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: java.lang.Throwable -> Lee
            java.lang.StringBuilder r5 = r5.append(r3)     // Catch: java.lang.Throwable -> Lee
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> Lee
            android.util.Log.w(r4, r5)     // Catch: java.lang.Throwable -> Lee
            r1.disconnect()     // Catch: java.lang.Throwable -> Lbc
        Lbb:
            goto Lbe
        Lbc:
            r4 = move-exception
            goto Lbb
        Lbe:
            return r0
        Lbf:
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> Lee
            java.io.InputStreamReader r5 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> Lee
            java.io.InputStream r6 = r1.getInputStream()     // Catch: java.lang.Throwable -> Lee
            r5.<init>(r6)     // Catch: java.lang.Throwable -> Lee
            java.io.Reader r5 = (java.io.Reader) r5     // Catch: java.lang.Throwable -> Lee
            r4.<init>(r5)     // Catch: java.lang.Throwable -> Lee
            java.io.Closeable r4 = (java.io.Closeable) r4     // Catch: java.lang.Throwable -> Lee
            r5 = r4
            java.io.BufferedReader r5 = (java.io.BufferedReader) r5     // Catch: java.lang.Throwable -> Le7
            r6 = 0
            r7 = r5
            java.io.Reader r7 = (java.io.Reader) r7     // Catch: java.lang.Throwable -> Le7
            java.lang.String r7 = kotlin.io.TextStreamsKt.readText(r7)     // Catch: java.lang.Throwable -> Le7
            kotlin.io.CloseableKt.closeFinally(r4, r0)     // Catch: java.lang.Throwable -> Lee
            r1.disconnect()     // Catch: java.lang.Throwable -> Le3
            goto Le4
        Le3:
            r0 = move-exception
        Le4:
            r0 = r7
            goto L125
        Le7:
            r5 = move-exception
            throw r5     // Catch: java.lang.Throwable -> Le9
        Le9:
            r6 = move-exception
            kotlin.io.CloseableKt.closeFinally(r4, r5)     // Catch: java.lang.Throwable -> Lee
            throw r6     // Catch: java.lang.Throwable -> Lee
        Lee:
            r2 = move-exception
            r1.disconnect()     // Catch: java.lang.Throwable -> Lf3
            goto Lf4
        Lf3:
            r3 = move-exception
        Lf4:
            throw r2     // Catch: java.lang.Throwable -> Lf5
        Lf5:
            r1 = move-exception
            java.lang.String r2 = com.softworks.ytlite.TargetStore.TAG
            java.lang.Class r3 = r1.getClass()
            java.lang.String r3 = r3.getSimpleName()
            java.lang.String r4 = r1.getMessage()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "targets GET failed ("
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.StringBuilder r3 = r5.append(r3)
            java.lang.String r5 = "): "
            java.lang.StringBuilder r3 = r3.append(r5)
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            android.util.Log.w(r2, r3)
        L125:
            return r0
    }

    private static final java.lang.Thread io$lambda$1(java.lang.Runnable r4) {
            java.lang.Thread r0 = new java.lang.Thread
            r1 = 14
            byte[] r1 = new byte[r1]
            r1 = {x001e: FILL_ARRAY_DATA  , data: [-60, -41, 95, 61, 49, -73, -33, -94, -1, -60, 72, 119, 61, -84} // fill-array
            r2 = 8
            byte[] r2 = new byte[r2]
            r2 = {x002a: FILL_ARRAY_DATA  , data: [-112, -74, 45, 90, 84, -61, -116, -42} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
            r0.<init>(r4, r1)
            r1 = r0
            r2 = 0
            r3 = 1
            r1.setDaemon(r3)
            return r0
    }

    private final void runFetch(android.content.Context r28) {
            r27 = this;
            r1 = r27
            r2 = r28
            java.lang.String r0 = ""
            com.softworks.ytlite.n r3 = com.softworks.ytlite.n.INSTANCE     // Catch: java.lang.Throwable -> L254
            int r3 = r3.a1()     // Catch: java.lang.Throwable -> L254
            if (r3 == 0) goto Lf
            return
        Lf:
            com.softworks.ytlite.n r3 = com.softworks.ytlite.n.INSTANCE     // Catch: java.lang.Throwable -> L254
            r4 = 1
            java.lang.String r3 = r3.a8(r2, r4)     // Catch: java.lang.Throwable -> L254
            if (r3 != 0) goto L19
            return
        L19:
            java.lang.String r5 = r1.httpGet(r3)     // Catch: java.lang.Throwable -> L254
            if (r5 != 0) goto L20
            return
        L20:
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L254
            r6.<init>(r5)     // Catch: java.lang.Throwable -> L254
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L254
            r7.<init>()     // Catch: java.lang.Throwable -> L254
            java.util.Iterator r8 = r6.keys()     // Catch: java.lang.Throwable -> L254
        L2e:
            boolean r9 = r8.hasNext()     // Catch: java.lang.Throwable -> L254
            if (r9 == 0) goto L20d
            java.lang.Object r9 = r8.next()     // Catch: java.lang.Throwable -> L254
            java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.Throwable -> L254
            org.json.JSONObject r10 = r6.optJSONObject(r9)     // Catch: java.lang.Throwable -> L254
            if (r10 != 0) goto L41
            goto L2e
        L41:
            r15 = r10
            r10 = 2
            byte[] r10 = new byte[r10]     // Catch: java.lang.Throwable -> L254
            r10 = {x0272: FILL_ARRAY_DATA  , data: [55, 26} // fill-array     // Catch: java.lang.Throwable -> L254
            r11 = 8
            byte[] r12 = new byte[r11]     // Catch: java.lang.Throwable -> L254
            r12 = {x0278: FILL_ARRAY_DATA  , data: [94, 126, -35, -58, -116, -69, 34, 84} // fill-array     // Catch: java.lang.Throwable -> L254
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r10, r12)     // Catch: java.lang.Throwable -> L254
            java.lang.String r10 = r15.optString(r10, r0)     // Catch: java.lang.Throwable -> L254
            r12 = 14
            byte[] r13 = new byte[r12]     // Catch: java.lang.Throwable -> L254
            r13 = {x0280: FILL_ARRAY_DATA  , data: [-104, -41, -32, 33, -104, -22, -25, -126, -112, -113, -70, 92, -62, -79} // fill-array     // Catch: java.lang.Throwable -> L254
            byte[] r14 = new byte[r11]     // Catch: java.lang.Throwable -> L254
            r14 = {x028c: FILL_ARRAY_DATA  , data: [-9, -89, -108, 114, -20, -104, -114, -20} // fill-array     // Catch: java.lang.Throwable -> L254
            java.lang.String r13 = com.softworks.ytlite.StringFog.decrypt(r13, r14)     // Catch: java.lang.Throwable -> L254
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r13)     // Catch: java.lang.Throwable -> L254
            java.lang.CharSequence r10 = (java.lang.CharSequence) r10     // Catch: java.lang.Throwable -> L254
            java.lang.CharSequence r10 = kotlin.text.StringsKt.trim(r10)     // Catch: java.lang.Throwable -> L254
            java.lang.String r10 = r10.toString()     // Catch: java.lang.Throwable -> L254
            r14 = r10
            r10 = r14
            java.lang.CharSequence r10 = (java.lang.CharSequence) r10     // Catch: java.lang.Throwable -> L254
            int r10 = r10.length()     // Catch: java.lang.Throwable -> L254
            if (r10 != 0) goto L80
            r10 = r4
            goto L81
        L80:
            r10 = 0
        L81:
            if (r10 != 0) goto L1ff
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L254
            r10.<init>()     // Catch: java.lang.Throwable -> L254
            byte[] r13 = new byte[r11]     // Catch: java.lang.Throwable -> L254
            r13 = {x0294: FILL_ARRAY_DATA  , data: [-70, 53, -76, -25, -87, -62, 92, 25} // fill-array     // Catch: java.lang.Throwable -> L254
            byte[] r4 = new byte[r11]     // Catch: java.lang.Throwable -> L254
            r4 = {x029c: FILL_ARRAY_DATA  , data: [-47, 80, -51, -112, -58, -80, 56, 106} // fill-array     // Catch: java.lang.Throwable -> L254
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r13, r4)     // Catch: java.lang.Throwable -> L254
            org.json.JSONArray r4 = r15.optJSONArray(r4)     // Catch: java.lang.Throwable -> L254
            if (r4 == 0) goto Lef
            r13 = 0
            int r11 = r4.length()     // Catch: java.lang.Throwable -> L254
        La1:
            if (r13 >= r11) goto Le8
            java.lang.String r12 = r4.optString(r13)     // Catch: java.lang.Throwable -> L254
            r19 = r3
            r20 = r4
            r3 = 14
            byte[] r4 = new byte[r3]     // Catch: java.lang.Throwable -> L254
            r4 = {x02a4: FILL_ARRAY_DATA  , data: [-24, -83, 107, -53, 82, 44, -90, -113, -32, -11, 49, -74, 8, 119} // fill-array     // Catch: java.lang.Throwable -> L254
            r21 = r5
            r3 = 8
            byte[] r5 = new byte[r3]     // Catch: java.lang.Throwable -> L254
            r5 = {x02b0: FILL_ARRAY_DATA  , data: [-121, -35, 31, -104, 38, 94, -49, -31} // fill-array     // Catch: java.lang.Throwable -> L254
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r4, r5)     // Catch: java.lang.Throwable -> L254
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r3)     // Catch: java.lang.Throwable -> L254
            java.lang.CharSequence r12 = (java.lang.CharSequence) r12     // Catch: java.lang.Throwable -> L254
            java.lang.CharSequence r3 = kotlin.text.StringsKt.trim(r12)     // Catch: java.lang.Throwable -> L254
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L254
            r4 = r3
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4     // Catch: java.lang.Throwable -> L254
            int r4 = r4.length()     // Catch: java.lang.Throwable -> L254
            if (r4 <= 0) goto Ld7
            r4 = 1
            goto Ld8
        Ld7:
            r4 = 0
        Ld8:
            if (r4 == 0) goto Ldd
            r10.add(r3)     // Catch: java.lang.Throwable -> L254
        Ldd:
            int r13 = r13 + 1
            r3 = r19
            r4 = r20
            r5 = r21
            r12 = 14
            goto La1
        Le8:
            r19 = r3
            r20 = r4
            r21 = r5
            goto Lf5
        Lef:
            r19 = r3
            r20 = r4
            r21 = r5
        Lf5:
            r3 = 3
            byte[] r3 = new byte[r3]     // Catch: java.lang.Throwable -> L254
            r3 = {x02b8: FILL_ARRAY_DATA  , data: [124, -103, 65} // fill-array     // Catch: java.lang.Throwable -> L254
            r4 = 8
            byte[] r5 = new byte[r4]     // Catch: java.lang.Throwable -> L254
            r5 = {x02be: FILL_ARRAY_DATA  , data: [9, -21, 45, -124, -31, 2, -128, -105} // fill-array     // Catch: java.lang.Throwable -> L254
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r5)     // Catch: java.lang.Throwable -> L254
            java.lang.String r3 = r15.optString(r3, r0)     // Catch: java.lang.Throwable -> L254
            r4 = 14
            byte[] r5 = new byte[r4]     // Catch: java.lang.Throwable -> L254
            r5 = {x02c6: FILL_ARRAY_DATA  , data: [-22, 15, -79, 95, -51, 4, -107, 100, -30, 87, -21, 34, -105, 95} // fill-array     // Catch: java.lang.Throwable -> L254
            r4 = 8
            byte[] r11 = new byte[r4]     // Catch: java.lang.Throwable -> L254
            r11 = {x02d2: FILL_ARRAY_DATA  , data: [-123, 127, -59, 12, -71, 118, -4, 10} // fill-array     // Catch: java.lang.Throwable -> L254
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r5, r11)     // Catch: java.lang.Throwable -> L254
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)     // Catch: java.lang.Throwable -> L254
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3     // Catch: java.lang.Throwable -> L254
            java.lang.CharSequence r3 = kotlin.text.StringsKt.trim(r3)     // Catch: java.lang.Throwable -> L254
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L254
            com.softworks.ytlite.patcher.PatcherEngine r4 = com.softworks.ytlite.patcher.PatcherEngine.INSTANCE     // Catch: java.lang.Throwable -> L254
            java.lang.String r4 = r4.videoIdFromUrl(r3)     // Catch: java.lang.Throwable -> L254
            r5 = r3
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5     // Catch: java.lang.Throwable -> L254
            boolean r5 = kotlin.text.StringsKt.isBlank(r5)     // Catch: java.lang.Throwable -> L254
            if (r5 != 0) goto L13e
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r14)     // Catch: java.lang.Throwable -> L254
            if (r5 != 0) goto L152
        L13e:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L254
            r5.<init>()     // Catch: java.lang.Throwable -> L254
            java.lang.String r11 = "https://m.youtube.com/watch?v="
            java.lang.StringBuilder r5 = r5.append(r11)     // Catch: java.lang.Throwable -> L254
            java.lang.StringBuilder r5 = r5.append(r14)     // Catch: java.lang.Throwable -> L254
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L254
            r3 = r5
        L152:
            com.softworks.ytlite.TargetStore$Target r5 = new com.softworks.ytlite.TargetStore$Target     // Catch: java.lang.Throwable -> L254
            r13 = r10
            java.util.List r13 = (java.util.List) r13     // Catch: java.lang.Throwable -> L254
            r11 = 7
            byte[] r11 = new byte[r11]     // Catch: java.lang.Throwable -> L254
            r11 = {x02da: FILL_ARRAY_DATA  , data: [-50, -10, 17, 36, -47, -125, 105} // fill-array     // Catch: java.lang.Throwable -> L254
            r22 = r4
            r12 = 8
            byte[] r4 = new byte[r12]     // Catch: java.lang.Throwable -> L254
            r4 = {x02e2: FILL_ARRAY_DATA  , data: [-85, -104, 112, 70, -67, -26, 13, 96} // fill-array     // Catch: java.lang.Throwable -> L254
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r11, r4)     // Catch: java.lang.Throwable -> L254
            r11 = 1
            boolean r4 = r15.optBoolean(r4, r11)     // Catch: java.lang.Throwable -> L254
            r11 = 5
            byte[] r12 = new byte[r11]     // Catch: java.lang.Throwable -> L254
            r12 = {x02ea: FILL_ARRAY_DATA  , data: [12, -14, 50, -94, -36} // fill-array     // Catch: java.lang.Throwable -> L254
            r24 = r6
            r11 = 8
            byte[] r6 = new byte[r11]     // Catch: java.lang.Throwable -> L254
            r6 = {x02f2: FILL_ARRAY_DATA  , data: [99, -128, 86, -57, -82, 45, -93, 108} // fill-array     // Catch: java.lang.Throwable -> L254
            java.lang.String r6 = com.softworks.ytlite.StringFog.decrypt(r12, r6)     // Catch: java.lang.Throwable -> L254
            int r11 = r7.size()     // Catch: java.lang.Throwable -> L254
            r12 = 1
            int r11 = r11 + r12
            int r6 = r15.optInt(r6, r11)     // Catch: java.lang.Throwable -> L254
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)     // Catch: java.lang.Throwable -> L254
            r11 = 5
            byte[] r12 = new byte[r11]     // Catch: java.lang.Throwable -> L254
            r12 = {x02fa: FILL_ARRAY_DATA  , data: [-25, -105, -85, -43, -9} // fill-array     // Catch: java.lang.Throwable -> L254
            r25 = r8
            r11 = 8
            byte[] r8 = new byte[r11]     // Catch: java.lang.Throwable -> L254
            r8 = {x0302: FILL_ARRAY_DATA  , data: [-108, -8, -34, -69, -109, 41, -32, 112} // fill-array     // Catch: java.lang.Throwable -> L254
            java.lang.String r8 = com.softworks.ytlite.StringFog.decrypt(r12, r8)     // Catch: java.lang.Throwable -> L254
            r11 = 0
            boolean r8 = r15.optBoolean(r8, r11)     // Catch: java.lang.Throwable -> L254
            r11 = 5
            byte[] r11 = new byte[r11]     // Catch: java.lang.Throwable -> L254
            r11 = {x030a: FILL_ARRAY_DATA  , data: [2, -54, 74, 49, 49} // fill-array     // Catch: java.lang.Throwable -> L254
            r16 = r10
            r12 = 8
            byte[] r10 = new byte[r12]     // Catch: java.lang.Throwable -> L254
            r10 = {x0312: FILL_ARRAY_DATA  , data: [118, -93, 62, 93, 84, -126, 122, -2} // fill-array     // Catch: java.lang.Throwable -> L254
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r11, r10)     // Catch: java.lang.Throwable -> L254
            java.lang.String r10 = r15.optString(r10, r0)     // Catch: java.lang.Throwable -> L254
            r11 = 14
            byte[] r11 = new byte[r11]     // Catch: java.lang.Throwable -> L254
            r11 = {x031a: FILL_ARRAY_DATA  , data: [-108, 9, -18, 44, 120, -52, -111, 76, -100, 81, -76, 81, 34, -105} // fill-array     // Catch: java.lang.Throwable -> L254
            r12 = 8
            byte[] r12 = new byte[r12]     // Catch: java.lang.Throwable -> L254
            r12 = {x0326: FILL_ARRAY_DATA  , data: [-5, 121, -102, 127, 12, -66, -8, 34} // fill-array     // Catch: java.lang.Throwable -> L254
            java.lang.String r11 = com.softworks.ytlite.StringFog.decrypt(r11, r12)     // Catch: java.lang.Throwable -> L254
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r11)     // Catch: java.lang.Throwable -> L254
            java.lang.CharSequence r10 = (java.lang.CharSequence) r10     // Catch: java.lang.Throwable -> L254
            java.lang.CharSequence r10 = kotlin.text.StringsKt.trim(r10)     // Catch: java.lang.Throwable -> L254
            java.lang.String r18 = r10.toString()     // Catch: java.lang.Throwable -> L254
            r23 = r16
            r10 = r5
            r11 = r14
            r12 = r3
            r26 = r14
            r14 = r4
            r4 = r15
            r15 = r6
            r16 = r9
            r17 = r8
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18)     // Catch: java.lang.Throwable -> L254
            r7.add(r5)     // Catch: java.lang.Throwable -> L254
            r3 = r19
            r5 = r21
            r6 = r24
            r8 = r25
            r4 = 1
            goto L2e
        L1ff:
            r19 = r3
            r21 = r5
            r24 = r6
            r25 = r8
            r26 = r14
            r4 = r15
            r4 = 1
            goto L2e
        L20d:
            r19 = r3
            r21 = r5
            r24 = r6
            r25 = r8
            r0 = r7
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> L254
            r3 = 0
            int r4 = r0.size()     // Catch: java.lang.Throwable -> L254
            r5 = 1
            if (r4 <= r5) goto L22a
            com.softworks.ytlite.TargetStore$runFetch$$inlined$sortBy$1 r4 = new com.softworks.ytlite.TargetStore$runFetch$$inlined$sortBy$1     // Catch: java.lang.Throwable -> L254
            r4.<init>()     // Catch: java.lang.Throwable -> L254
            java.util.Comparator r4 = (java.util.Comparator) r4     // Catch: java.lang.Throwable -> L254
            kotlin.collections.CollectionsKt.sortWith(r0, r4)     // Catch: java.lang.Throwable -> L254
        L22a:
            r0 = r7
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> L254
            r1.cache(r2, r0)     // Catch: java.lang.Throwable -> L254
            java.lang.String r0 = com.softworks.ytlite.TargetStore.TAG     // Catch: java.lang.Throwable -> L254
            int r3 = r7.size()     // Catch: java.lang.Throwable -> L254
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L254
            r4.<init>()     // Catch: java.lang.Throwable -> L254
            java.lang.String r5 = "fetched "
            java.lang.StringBuilder r4 = r4.append(r5)     // Catch: java.lang.Throwable -> L254
            java.lang.StringBuilder r3 = r4.append(r3)     // Catch: java.lang.Throwable -> L254
            java.lang.String r4 = " targets from Firebase"
            java.lang.StringBuilder r3 = r3.append(r4)     // Catch: java.lang.Throwable -> L254
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L254
            android.util.Log.i(r0, r3)     // Catch: java.lang.Throwable -> L254
            goto L271
        L254:
            r0 = move-exception
            java.lang.String r3 = com.softworks.ytlite.TargetStore.TAG
            java.lang.String r4 = r0.getMessage()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "target fetch failed: "
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.StringBuilder r4 = r5.append(r4)
            java.lang.String r4 = r4.toString()
            android.util.Log.w(r3, r4)
        L271:
            return
    }

    public final java.util.List<com.softworks.ytlite.TargetStore.Target> enabledTargets(android.content.Context r11) {
            r10 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x005c: FILL_ARRAY_DATA  , data: [-109, -9, 37, -52, 12, 6, 38} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x0064: FILL_ARRAY_DATA  , data: [-16, -104, 75, -72, 105, 126, 82, 34} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.util.List r0 = r10.cached(r11)     // Catch: java.lang.Throwable -> L55
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch: java.lang.Throwable -> L55
            r1 = 0
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L55
            r2.<init>()     // Catch: java.lang.Throwable -> L55
            java.util.Collection r2 = (java.util.Collection) r2     // Catch: java.lang.Throwable -> L55
            r3 = r0
            r4 = 0
            java.util.Iterator r5 = r3.iterator()     // Catch: java.lang.Throwable -> L55
        L29:
            boolean r6 = r5.hasNext()     // Catch: java.lang.Throwable -> L55
            if (r6 == 0) goto L41
            java.lang.Object r6 = r5.next()     // Catch: java.lang.Throwable -> L55
            r7 = r6
            com.softworks.ytlite.TargetStore$Target r7 = (com.softworks.ytlite.TargetStore.Target) r7     // Catch: java.lang.Throwable -> L55
            r8 = 0
            boolean r9 = r7.getEnabled()     // Catch: java.lang.Throwable -> L55
            if (r9 == 0) goto L29
            r2.add(r6)     // Catch: java.lang.Throwable -> L55
            goto L29
        L41:
            java.util.List r2 = (java.util.List) r2     // Catch: java.lang.Throwable -> L55
            java.lang.Iterable r2 = (java.lang.Iterable) r2     // Catch: java.lang.Throwable -> L55
            r0 = r2
            r1 = 0
            com.softworks.ytlite.TargetStore$enabledTargets$$inlined$sortedBy$1 r2 = new com.softworks.ytlite.TargetStore$enabledTargets$$inlined$sortedBy$1     // Catch: java.lang.Throwable -> L55
            r2.<init>()     // Catch: java.lang.Throwable -> L55
            java.util.Comparator r2 = (java.util.Comparator) r2     // Catch: java.lang.Throwable -> L55
            java.util.List r2 = kotlin.collections.CollectionsKt.sortedWith(r0, r2)     // Catch: java.lang.Throwable -> L55
            goto L5a
        L55:
            r0 = move-exception
            java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()
        L5a:
            return r2
    }

    public final void fetch(android.content.Context r10) {
            r9 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x0064: FILL_ARRAY_DATA  , data: [82, -88, 53, 18, -13, 19, -96} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x006c: FILL_ARRAY_DATA  , data: [49, -57, 91, 102, -106, 107, -44, 23} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r0 = 1
            java.lang.String r2 = com.softworks.ytlite.TargetStore.PREFS     // Catch: java.lang.Throwable -> L34
            r3 = 0
            android.content.SharedPreferences r2 = r10.getSharedPreferences(r2, r3)     // Catch: java.lang.Throwable -> L34
            long r4 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L34
            java.lang.String r6 = com.softworks.ytlite.TargetStore.KEY_CACHE_TS     // Catch: java.lang.Throwable -> L34
            r7 = 0
            long r6 = r2.getLong(r6, r7)     // Catch: java.lang.Throwable -> L34
            long r4 = r4 - r6
            r6 = 900000(0xdbba0, double:4.44659E-318)
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 <= 0) goto L32
            goto L35
        L32:
            r0 = r3
            goto L35
        L34:
            r2 = move-exception
        L35:
            java.util.concurrent.ExecutorService r2 = com.softworks.ytlite.TargetStore.io
            com.softworks.ytlite.TargetStore$$ExternalSyntheticLambda1 r3 = new com.softworks.ytlite.TargetStore$$ExternalSyntheticLambda1
            r3.<init>(r10)
            java.util.concurrent.Future r2 = r2.submit(r3)
            if (r0 == 0) goto L62
        L44:
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L4c
            r4 = 2000(0x7d0, double:9.88E-321)
            r2.get(r4, r3)     // Catch: java.lang.Throwable -> L4c
            goto L62
        L4c:
            r3 = move-exception
            java.lang.String r4 = com.softworks.ytlite.TargetStore.TAG
            r5 = 59
            byte[] r5 = new byte[r5]
            r5 = {x0074: FILL_ARRAY_DATA  , data: [51, 55, 88, -121, -126, 66, -116, 24, 58, 37, 12, 6, 106, -15, -33, 23, 58, 60, 88, -115, -124, 23, -106, 26, 50, 114, 91, -115, -98, 10, -33, 23, 52, 49, 68, -127, -54, 74, -111, 17, 45, 38, 12, -121, -109, 1, -109, 17, 117, 32, 73, -126, -104, 7, -116, 28, 48, 33, 5} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x0096: FILL_ARRAY_DATA  , data: [85, 82, 44, -28, -22, 98, -1, 116} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r5, r1)
            android.util.Log.w(r4, r1)
        L62:
            return
    }

    public final java.util.List<com.softworks.ytlite.TargetStore.Target> freshTargets(android.content.Context r3) {
            r2 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x001c: FILL_ARRAY_DATA  , data: [-32, 27, 10, 51, 3, 51, 50} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x0024: FILL_ARRAY_DATA  , data: [-125, 116, 100, 71, 102, 75, 70, -83} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r2.fetch(r3)
            java.util.List r0 = r2.enabledTargets(r3)
            return r0
    }

    public final boolean isEnabled(android.content.Context r9, java.lang.String r10) {
            r8 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x005c: FILL_ARRAY_DATA  , data: [-66, -51, 90, 68, 12, -28, 90} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0064: FILL_ARRAY_DATA  , data: [-35, -94, 52, 48, 105, -100, 46, 77} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r0 = 2
            byte[] r0 = new byte[r0]
            r0 = {x006c: FILL_ARRAY_DATA  , data: [115, 108} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x0072: FILL_ARRAY_DATA  , data: [26, 8, -99, 91, 42, 110, 30, 21} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.util.List r0 = r8.enabledTargets(r9)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            r1 = 0
            boolean r2 = r0 instanceof java.util.Collection
            r3 = 0
            if (r2 == 0) goto L3c
            r2 = r0
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L3c
            goto L5b
        L3c:
            java.util.Iterator r2 = r0.iterator()
        L40:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L5a
            java.lang.Object r4 = r2.next()
            r5 = r4
            com.softworks.ytlite.TargetStore$Target r5 = (com.softworks.ytlite.TargetStore.Target) r5
            r6 = 0
            java.lang.String r7 = r5.getId()
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r10)
            if (r5 == 0) goto L40
            r3 = 1
            goto L5b
        L5a:
        L5b:
            return r3
    }
}
