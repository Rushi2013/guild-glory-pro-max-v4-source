package com.softworks.ytlite;
/* compiled from: EntryPlanner.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\n\u000bB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b¨\u0006\f"}, d2 = {"Lcom/softworks/ytlite/EntryPlanner;", "", "()V", "plan", "Lcom/softworks/ytlite/EntryPlanner$Plan;", "runSeed", "", "targetId", "", "targetUrl", "Path", "Plan", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app/apk_extracted/classes6.dex */
public final class EntryPlanner {
    public static final com.softworks.ytlite.EntryPlanner INSTANCE = null;

    /* compiled from: EntryPlanner.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003¨\u0006\u0004"}, d2 = {"Lcom/softworks/ytlite/EntryPlanner$Path;", "", "(Ljava/lang/String;I)V", "SEARCH", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app/apk_extracted/classes6.dex */
    public enum Path extends java.lang.Enum<com.softworks.ytlite.EntryPlanner.Path> {
        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = null;
        private static final /* synthetic */ com.softworks.ytlite.EntryPlanner.Path[] $VALUES = null;
        public static final com.softworks.ytlite.EntryPlanner.Path SEARCH = null;

        private static final /* synthetic */ com.softworks.ytlite.EntryPlanner.Path[] $values() {
                com.softworks.ytlite.EntryPlanner$Path r0 = com.softworks.ytlite.EntryPlanner.Path.SEARCH
                com.softworks.ytlite.EntryPlanner$Path[] r0 = new com.softworks.ytlite.EntryPlanner.Path[]{r0}
                return r0
        }

        static {
                com.softworks.ytlite.EntryPlanner$Path r0 = new com.softworks.ytlite.EntryPlanner$Path
                r1 = 6
                byte[] r1 = new byte[r1]
                r1 = {x002a: FILL_ARRAY_DATA  , data: [-124, -9, -89, -104, 59, -28} // fill-array
                r2 = 8
                byte[] r2 = new byte[r2]
                r2 = {x0032: FILL_ARRAY_DATA  , data: [-41, -78, -26, -54, 120, -84, -114, -76} // fill-array
                java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
                r2 = 0
                r0.<init>(r1, r2)
                com.softworks.ytlite.EntryPlanner.Path.SEARCH = r0
                com.softworks.ytlite.EntryPlanner$Path[] r0 = $values()
                com.softworks.ytlite.EntryPlanner.Path.$VALUES = r0
                com.softworks.ytlite.EntryPlanner$Path[] r0 = com.softworks.ytlite.EntryPlanner.Path.$VALUES
                java.lang.Enum[] r0 = (java.lang.Enum[]) r0
                kotlin.enums.EnumEntries r0 = kotlin.enums.EnumEntriesKt.enumEntries(r0)
                com.softworks.ytlite.EntryPlanner.Path.$ENTRIES = r0
                return
        }

        Path(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static kotlin.enums.EnumEntries<com.softworks.ytlite.EntryPlanner.Path> getEntries() {
                kotlin.enums.EnumEntries r0 = com.softworks.ytlite.EntryPlanner.Path.$ENTRIES
                return r0
        }

        public static com.softworks.ytlite.EntryPlanner.Path valueOf(java.lang.String r1) {
                java.lang.Class<com.softworks.ytlite.EntryPlanner$Path> r0 = com.softworks.ytlite.EntryPlanner.Path.class
                java.lang.Enum r0 = java.lang.Enum.valueOf(r0, r1)
                com.softworks.ytlite.EntryPlanner$Path r0 = (com.softworks.ytlite.EntryPlanner.Path) r0
                return r0
        }

        public static com.softworks.ytlite.EntryPlanner.Path[] values() {
                com.softworks.ytlite.EntryPlanner$Path[] r0 = com.softworks.ytlite.EntryPlanner.Path.$VALUES
                java.lang.Object r0 = r0.clone()
                com.softworks.ytlite.EntryPlanner$Path[] r0 = (com.softworks.ytlite.EntryPlanner.Path[]) r0
                return r0
        }
    }

    /* compiled from: EntryPlanner.kt */
    @kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/softworks/ytlite/EntryPlanner$Plan;", "", "path", "Lcom/softworks/ytlite/EntryPlanner$Path;", "video", "Lcom/softworks/ytlite/Video;", "seed", "", "(Lcom/softworks/ytlite/EntryPlanner$Path;Lcom/softworks/ytlite/Video;J)V", "getPath", "()Lcom/softworks/ytlite/EntryPlanner$Path;", "getSeed", "()J", "getVideo", "()Lcom/softworks/ytlite/Video;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app/apk_extracted/classes6.dex */
    public static final class Plan {
        private final com.softworks.ytlite.EntryPlanner.Path path;
        private final long seed;
        private final com.softworks.ytlite.Video video;

        public Plan(com.softworks.ytlite.EntryPlanner.Path r4, com.softworks.ytlite.Video r5, long r6) {
                r3 = this;
                r0 = 4
                byte[] r0 = new byte[r0]
                r0 = {x0030: FILL_ARRAY_DATA  , data: [51, 74, 37, 63} // fill-array
                r1 = 8
                byte[] r2 = new byte[r1]
                r2 = {x0036: FILL_ARRAY_DATA  , data: [67, 43, 81, 87, 120, 120, 123, -17} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                r0 = 5
                byte[] r0 = new byte[r0]
                r0 = {x003e: FILL_ARRAY_DATA  , data: [-49, 46, -33, 49, -82} // fill-array
                byte[] r1 = new byte[r1]
                r1 = {x0046: FILL_ARRAY_DATA  , data: [-71, 71, -69, 84, -63, 122, -109, -57} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                r3.<init>()
                r3.path = r4
                r3.video = r5
                r3.seed = r6
                return
        }

        public static /* synthetic */ com.softworks.ytlite.EntryPlanner.Plan copy$default(com.softworks.ytlite.EntryPlanner.Plan r0, com.softworks.ytlite.EntryPlanner.Path r1, com.softworks.ytlite.Video r2, long r3, int r5, java.lang.Object r6) {
                r6 = r5 & 1
                if (r6 == 0) goto L6
                com.softworks.ytlite.EntryPlanner$Path r1 = r0.path
            L6:
                r6 = r5 & 2
                if (r6 == 0) goto Lc
                com.softworks.ytlite.Video r2 = r0.video
            Lc:
                r5 = r5 & 4
                if (r5 == 0) goto L12
                long r3 = r0.seed
            L12:
                com.softworks.ytlite.EntryPlanner$Plan r0 = r0.copy(r1, r2, r3)
                return r0
        }

        public final com.softworks.ytlite.EntryPlanner.Path component1() {
                r1 = this;
                com.softworks.ytlite.EntryPlanner$Path r0 = r1.path
                return r0
        }

        public final com.softworks.ytlite.Video component2() {
                r1 = this;
                com.softworks.ytlite.Video r0 = r1.video
                return r0
        }

        public final long component3() {
                r2 = this;
                long r0 = r2.seed
                return r0
        }

        public final com.softworks.ytlite.EntryPlanner.Plan copy(com.softworks.ytlite.EntryPlanner.Path r4, com.softworks.ytlite.Video r5, long r6) {
                r3 = this;
                r0 = 4
                byte[] r0 = new byte[r0]
                r0 = {x002c: FILL_ARRAY_DATA  , data: [49, 52, -10, -12} // fill-array
                r1 = 8
                byte[] r2 = new byte[r1]
                r2 = {x0032: FILL_ARRAY_DATA  , data: [65, 85, -126, -100, 43, 92, -101, -65} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                r0 = 5
                byte[] r0 = new byte[r0]
                r0 = {x003a: FILL_ARRAY_DATA  , data: [100, 37, 18, -15, -14} // fill-array
                byte[] r1 = new byte[r1]
                r1 = {x0042: FILL_ARRAY_DATA  , data: [18, 76, 118, -108, -99, -17, 95, -48} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                com.softworks.ytlite.EntryPlanner$Plan r0 = new com.softworks.ytlite.EntryPlanner$Plan
                r0.<init>(r4, r5, r6)
                return r0
        }

        public boolean equals(java.lang.Object r8) {
                r7 = this;
                r0 = 1
                if (r7 != r8) goto L4
                return r0
            L4:
                boolean r1 = r8 instanceof com.softworks.ytlite.EntryPlanner.Plan
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                r1 = r8
                com.softworks.ytlite.EntryPlanner$Plan r1 = (com.softworks.ytlite.EntryPlanner.Plan) r1
                com.softworks.ytlite.EntryPlanner$Path r3 = r7.path
                com.softworks.ytlite.EntryPlanner$Path r4 = r1.path
                if (r3 == r4) goto L14
                return r2
            L14:
                com.softworks.ytlite.Video r3 = r7.video
                com.softworks.ytlite.Video r4 = r1.video
                boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
                if (r3 != 0) goto L1f
                return r2
            L1f:
                long r3 = r7.seed
                long r5 = r1.seed
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 == 0) goto L28
                return r2
            L28:
                return r0
        }

        public final com.softworks.ytlite.EntryPlanner.Path getPath() {
                r1 = this;
                com.softworks.ytlite.EntryPlanner$Path r0 = r1.path
                return r0
        }

        public final long getSeed() {
                r2 = this;
                long r0 = r2.seed
                return r0
        }

        public final com.softworks.ytlite.Video getVideo() {
                r1 = this;
                com.softworks.ytlite.Video r0 = r1.video
                return r0
        }

        public int hashCode() {
                r4 = this;
                com.softworks.ytlite.EntryPlanner$Path r0 = r4.path
                int r0 = r0.hashCode()
                int r1 = r0 * 31
                com.softworks.ytlite.Video r2 = r4.video
                int r2 = r2.hashCode()
                int r1 = r1 + r2
                int r0 = r1 * 31
                long r2 = r4.seed
                int r2 = java.lang.Long.hashCode(r2)
                int r0 = r0 + r2
                return r0
        }

        public java.lang.String toString() {
                r6 = this;
                com.softworks.ytlite.EntryPlanner$Path r0 = r6.path
                com.softworks.ytlite.Video r1 = r6.video
                long r2 = r6.seed
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                java.lang.String r5 = "Plan(path="
                java.lang.StringBuilder r4 = r4.append(r5)
                java.lang.StringBuilder r0 = r4.append(r0)
                java.lang.String r4 = ", video="
                java.lang.StringBuilder r0 = r0.append(r4)
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", seed="
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.StringBuilder r0 = r0.append(r2)
                java.lang.String r1 = ")"
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    static {
            com.softworks.ytlite.EntryPlanner r0 = new com.softworks.ytlite.EntryPlanner
            r0.<init>()
            com.softworks.ytlite.EntryPlanner.INSTANCE = r0
            return
    }

    private EntryPlanner() {
            r0 = this;
            r0.<init>()
            return
    }

    public final com.softworks.ytlite.EntryPlanner.Plan plan(long r6) {
            r5 = this;
            com.softworks.ytlite.n r0 = com.softworks.ytlite.n.INSTANCE
            java.lang.String r0 = r0.b1()
            com.softworks.ytlite.n r1 = com.softworks.ytlite.n.INSTANCE
            java.lang.String r1 = r1.b2()
            com.softworks.ytlite.EntryPlanner$Plan r2 = new com.softworks.ytlite.EntryPlanner$Plan
            com.softworks.ytlite.EntryPlanner$Path r3 = com.softworks.ytlite.EntryPlanner.Path.SEARCH
            com.softworks.ytlite.Video r4 = new com.softworks.ytlite.Video
            r4.<init>(r0, r1)
            r2.<init>(r3, r4, r6)
            return r2
    }

    public final com.softworks.ytlite.EntryPlanner.Plan plan(long r4, java.lang.String r6, java.lang.String r7) {
            r3 = this;
            r0 = 8
            byte[] r1 = new byte[r0]
            r1 = {x0034: FILL_ARRAY_DATA  , data: [18, -121, -26, -41, 114, -29, 54, -35} // fill-array
            byte[] r2 = new byte[r0]
            r2 = {x003c: FILL_ARRAY_DATA  , data: [102, -26, -108, -80, 23, -105, 127, -71} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            r1 = 9
            byte[] r1 = new byte[r1]
            r1 = {x0044: FILL_ARRAY_DATA  , data: [-87, 0, 24, -114, -85, -18, -27, 6, -79} // fill-array
            byte[] r0 = new byte[r0]
            r0 = {x004e: FILL_ARRAY_DATA  , data: [-35, 97, 106, -23, -50, -102, -80, 116} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r1, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.softworks.ytlite.EntryPlanner$Plan r0 = new com.softworks.ytlite.EntryPlanner$Plan
            com.softworks.ytlite.EntryPlanner$Path r1 = com.softworks.ytlite.EntryPlanner.Path.SEARCH
            com.softworks.ytlite.Video r2 = new com.softworks.ytlite.Video
            r2.<init>(r6, r7)
            r0.<init>(r1, r2, r4)
            return r0
    }
}
