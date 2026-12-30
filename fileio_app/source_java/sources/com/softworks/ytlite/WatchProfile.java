package com.softworks.ytlite;
/* compiled from: WatchProfile.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0013\b\u0016\u0018\u00002\u00020\u0001:\u0002\u001c\u001dB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u001b\u001a\u00020\u0000R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0014\u0010\u0014\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\rR\u0014\u0010\u0016\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\rR\u0014\u0010\u0018\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/softworks/ytlite/WatchProfile;", "", "seed", "", "(J)V", "actions", "", "Lcom/softworks/ytlite/WatchProfile$Action;", "getActions", "()Ljava/util/List;", "backSec", "", "getBackSec", "()I", "jitter", "getJitter", "pauseMs", "getPauseMs", "scrollPauseMs", "getScrollPauseMs", "scrollSteps", "getScrollSteps", "skipSec", "getSkipSec", "watchMs", "getWatchMs", "()J", "asRepeat", "Action", "WatchProfileImpl", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app/apk_extracted/classes6.dex */
public class WatchProfile {
    private final java.util.List<com.softworks.ytlite.WatchProfile.Action> actions;
    private final int backSec;
    private final int jitter;
    private final int pauseMs;
    private final int scrollPauseMs;
    private final int scrollSteps;
    private final int skipSec;
    private final long watchMs;

    /* compiled from: WatchProfile.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/softworks/ytlite/WatchProfile$Action;", "", "(Ljava/lang/String;I)V", "SKIP", "BACK", "PAUSE", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app/apk_extracted/classes6.dex */
    public enum Action extends java.lang.Enum<com.softworks.ytlite.WatchProfile.Action> {
        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = null;
        private static final /* synthetic */ com.softworks.ytlite.WatchProfile.Action[] $VALUES = null;
        public static final com.softworks.ytlite.WatchProfile.Action BACK = null;
        public static final com.softworks.ytlite.WatchProfile.Action PAUSE = null;
        public static final com.softworks.ytlite.WatchProfile.Action SKIP = null;

        private static final /* synthetic */ com.softworks.ytlite.WatchProfile.Action[] $values() {
                com.softworks.ytlite.WatchProfile$Action r0 = com.softworks.ytlite.WatchProfile.Action.SKIP
                com.softworks.ytlite.WatchProfile$Action r1 = com.softworks.ytlite.WatchProfile.Action.BACK
                com.softworks.ytlite.WatchProfile$Action r2 = com.softworks.ytlite.WatchProfile.Action.PAUSE
                com.softworks.ytlite.WatchProfile$Action[] r0 = new com.softworks.ytlite.WatchProfile.Action[]{r0, r1, r2}
                return r0
        }

        static {
                com.softworks.ytlite.WatchProfile$Action r0 = new com.softworks.ytlite.WatchProfile$Action
                r1 = 4
                byte[] r2 = new byte[r1]
                r2 = {x0058: FILL_ARRAY_DATA  , data: [-43, -38, 119, 14} // fill-array
                r3 = 8
                byte[] r4 = new byte[r3]
                r4 = {x005e: FILL_ARRAY_DATA  , data: [-122, -111, 62, 94, -20, -30, -56, -103} // fill-array
                java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r4)
                r4 = 0
                r0.<init>(r2, r4)
                com.softworks.ytlite.WatchProfile.Action.SKIP = r0
                com.softworks.ytlite.WatchProfile$Action r0 = new com.softworks.ytlite.WatchProfile$Action
                byte[] r1 = new byte[r1]
                r1 = {x0066: FILL_ARRAY_DATA  , data: [-4, 39, -56, -21} // fill-array
                byte[] r2 = new byte[r3]
                r2 = {x006c: FILL_ARRAY_DATA  , data: [-66, 102, -117, -96, 74, 108, -105, -79} // fill-array
                java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
                r2 = 1
                r0.<init>(r1, r2)
                com.softworks.ytlite.WatchProfile.Action.BACK = r0
                com.softworks.ytlite.WatchProfile$Action r0 = new com.softworks.ytlite.WatchProfile$Action
                r1 = 5
                byte[] r1 = new byte[r1]
                r1 = {x0074: FILL_ARRAY_DATA  , data: [42, -86, 58, 60, 16} // fill-array
                byte[] r2 = new byte[r3]
                r2 = {x007c: FILL_ARRAY_DATA  , data: [122, -21, 111, 111, 85, 36, -51, 74} // fill-array
                java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
                r2 = 2
                r0.<init>(r1, r2)
                com.softworks.ytlite.WatchProfile.Action.PAUSE = r0
                com.softworks.ytlite.WatchProfile$Action[] r0 = $values()
                com.softworks.ytlite.WatchProfile.Action.$VALUES = r0
                com.softworks.ytlite.WatchProfile$Action[] r0 = com.softworks.ytlite.WatchProfile.Action.$VALUES
                java.lang.Enum[] r0 = (java.lang.Enum[]) r0
                kotlin.enums.EnumEntries r0 = kotlin.enums.EnumEntriesKt.enumEntries(r0)
                com.softworks.ytlite.WatchProfile.Action.$ENTRIES = r0
                return
        }

        Action(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static kotlin.enums.EnumEntries<com.softworks.ytlite.WatchProfile.Action> getEntries() {
                kotlin.enums.EnumEntries r0 = com.softworks.ytlite.WatchProfile.Action.$ENTRIES
                return r0
        }

        public static com.softworks.ytlite.WatchProfile.Action valueOf(java.lang.String r1) {
                java.lang.Class<com.softworks.ytlite.WatchProfile$Action> r0 = com.softworks.ytlite.WatchProfile.Action.class
                java.lang.Enum r0 = java.lang.Enum.valueOf(r0, r1)
                com.softworks.ytlite.WatchProfile$Action r0 = (com.softworks.ytlite.WatchProfile.Action) r0
                return r0
        }

        public static com.softworks.ytlite.WatchProfile.Action[] values() {
                com.softworks.ytlite.WatchProfile$Action[] r0 = com.softworks.ytlite.WatchProfile.Action.$VALUES
                java.lang.Object r0 = r0.clone()
                com.softworks.ytlite.WatchProfile$Action[] r0 = (com.softworks.ytlite.WatchProfile.Action[]) r0
                return r0
        }
    }

    /* compiled from: WatchProfile.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\b\u0002\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\b¢\u0006\u0002\u0010\u000eR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\t\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u000b\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0014\u0010\n\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0014\u0010\r\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0014\u0010\f\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/softworks/ytlite/WatchProfile$WatchProfileImpl;", "Lcom/softworks/ytlite/WatchProfile;", "watchMs", "", "actions", "", "Lcom/softworks/ytlite/WatchProfile$Action;", "skipSec", "", "backSec", "pauseMs", "jitter", "scrollSteps", "scrollPauseMs", "(JLjava/util/List;IIIIII)V", "getActions", "()Ljava/util/List;", "getBackSec", "()I", "getJitter", "getPauseMs", "getScrollPauseMs", "getScrollSteps", "getSkipSec", "getWatchMs", "()J", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app/apk_extracted/classes6.dex */
    private static final class WatchProfileImpl extends com.softworks.ytlite.WatchProfile {
        private final java.util.List<com.softworks.ytlite.WatchProfile.Action> actions;
        private final int backSec;
        private final int jitter;
        private final int pauseMs;
        private final int scrollPauseMs;
        private final int scrollSteps;
        private final int skipSec;
        private final long watchMs;

        public WatchProfileImpl(long r3, java.util.List<? extends com.softworks.ytlite.WatchProfile.Action> r5, int r6, int r7, int r8, int r9, int r10, int r11) {
                r2 = this;
                r0 = 7
                byte[] r0 = new byte[r0]
                r0 = {x002a: FILL_ARRAY_DATA  , data: [-79, 44, 40, 38, -84, -2, -90} // fill-array
                r1 = 8
                byte[] r1 = new byte[r1]
                r1 = {x0032: FILL_ARRAY_DATA  , data: [-48, 79, 92, 79, -61, -112, -43, -87} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                r0 = 0
                r2.<init>(r0)
                r2.watchMs = r3
                r2.actions = r5
                r2.skipSec = r6
                r2.backSec = r7
                r2.pauseMs = r8
                r2.jitter = r9
                r2.scrollSteps = r10
                r2.scrollPauseMs = r11
                return
        }

        @Override // com.softworks.ytlite.WatchProfile
        public java.util.List<com.softworks.ytlite.WatchProfile.Action> getActions() {
                r1 = this;
                java.util.List<com.softworks.ytlite.WatchProfile$Action> r0 = r1.actions
                return r0
        }

        @Override // com.softworks.ytlite.WatchProfile
        public int getBackSec() {
                r1 = this;
                int r0 = r1.backSec
                return r0
        }

        @Override // com.softworks.ytlite.WatchProfile
        public int getJitter() {
                r1 = this;
                int r0 = r1.jitter
                return r0
        }

        @Override // com.softworks.ytlite.WatchProfile
        public int getPauseMs() {
                r1 = this;
                int r0 = r1.pauseMs
                return r0
        }

        @Override // com.softworks.ytlite.WatchProfile
        public int getScrollPauseMs() {
                r1 = this;
                int r0 = r1.scrollPauseMs
                return r0
        }

        @Override // com.softworks.ytlite.WatchProfile
        public int getScrollSteps() {
                r1 = this;
                int r0 = r1.scrollSteps
                return r0
        }

        @Override // com.softworks.ytlite.WatchProfile
        public int getSkipSec() {
                r1 = this;
                int r0 = r1.skipSec
                return r0
        }

        @Override // com.softworks.ytlite.WatchProfile
        public long getWatchMs() {
                r2 = this;
                long r0 = r2.watchMs
                return r0
        }
    }

    public WatchProfile(long r8) {
            r7 = this;
            r7.<init>()
            java.util.Random r0 = new java.util.Random
            r1 = 24301(0x5eed, double:1.20063E-319)
            long r1 = r1 ^ r8
            r0.<init>(r1)
            r1 = 540000(0x83d60, double:2.667954E-318)
            float r1 = (float) r1
            float r2 = r0.nextFloat()
            r3 = 1058642330(0x3f19999a, float:0.6)
            float r2 = r2 * r3
            r3 = 1053609165(0x3ecccccd, float:0.4)
            float r2 = r2 + r3
            float r1 = r1 * r2
            long r1 = (long) r1
            r3 = 60000(0xea60, double:2.9644E-319)
            long r1 = r1 + r3
            r7.watchMs = r1
            java.util.List r1 = kotlin.collections.CollectionsKt.createListBuilder()
            r2 = r1
            r3 = 0
            r4 = 100
            int r5 = r0.nextInt(r4)
            r6 = 25
            if (r5 >= r6) goto L3a
            com.softworks.ytlite.WatchProfile$Action r5 = com.softworks.ytlite.WatchProfile.Action.SKIP
            r2.add(r5)
        L3a:
            int r5 = r0.nextInt(r4)
            r6 = 18
            if (r5 >= r6) goto L47
            com.softworks.ytlite.WatchProfile$Action r5 = com.softworks.ytlite.WatchProfile.Action.BACK
            r2.add(r5)
        L47:
            int r4 = r0.nextInt(r4)
            r5 = 22
            if (r4 >= r5) goto L54
            com.softworks.ytlite.WatchProfile$Action r4 = com.softworks.ytlite.WatchProfile.Action.PAUSE
            r2.add(r4)
        L54:
            java.util.List r1 = kotlin.collections.CollectionsKt.build(r1)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.List r1 = kotlin.collections.CollectionsKt.shuffled(r1, r0)
            r7.actions = r1
            r1 = 8
            int r1 = r0.nextInt(r1)
            int r1 = r1 + 3
            r7.skipSec = r1
            r1 = 5
            int r1 = r0.nextInt(r1)
            int r1 = r1 + 2
            r7.backSec = r1
            r1 = 2200(0x898, float:3.083E-42)
            int r1 = r0.nextInt(r1)
            int r1 = r1 + 800
            r7.pauseMs = r1
            r1 = 1700(0x6a4, float:2.382E-42)
            int r1 = r0.nextInt(r1)
            int r1 = r1 + 800
            r7.jitter = r1
            r1 = 4
            int r1 = r0.nextInt(r1)
            int r1 = r1 + 2
            r7.scrollSteps = r1
            r1 = 1000(0x3e8, float:1.401E-42)
            int r1 = r0.nextInt(r1)
            int r1 = r1 + 500
            r7.scrollPauseMs = r1
            return
    }

    public final com.softworks.ytlite.WatchProfile asRepeat() {
            r15 = this;
            com.softworks.ytlite.WatchProfile$WatchProfileImpl r10 = new com.softworks.ytlite.WatchProfile$WatchProfileImpl
            r0 = 45000(0xafc8, double:2.2233E-319)
            float r2 = (float) r0
            double r3 = java.lang.Math.random()
            float r3 = (float) r3
            float r2 = r2 * r3
            long r2 = (long) r2
            long r1 = r2 + r0
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
            r4 = 0
            r5 = 0
            r6 = 0
            double r7 = java.lang.Math.random()
            r0 = 900(0x384, float:1.261E-42)
            double r11 = (double) r0
            double r7 = r7 * r11
            int r0 = (int) r7
            int r7 = r0 + 600
            double r8 = java.lang.Math.random()
            r0 = 2
            double r11 = (double) r0
            double r8 = r8 * r11
            int r0 = (int) r8
            int r8 = r0 + 1
            double r11 = java.lang.Math.random()
            r0 = 500(0x1f4, float:7.0E-43)
            double r13 = (double) r0
            double r11 = r11 * r13
            int r0 = (int) r11
            int r9 = r0 + 400
            r0 = r10
            r0.<init>(r1, r3, r4, r5, r6, r7, r8, r9)
            com.softworks.ytlite.WatchProfile r10 = (com.softworks.ytlite.WatchProfile) r10
            return r10
    }

    public java.util.List<com.softworks.ytlite.WatchProfile.Action> getActions() {
            r1 = this;
            java.util.List<com.softworks.ytlite.WatchProfile$Action> r0 = r1.actions
            return r0
    }

    public int getBackSec() {
            r1 = this;
            int r0 = r1.backSec
            return r0
    }

    public int getJitter() {
            r1 = this;
            int r0 = r1.jitter
            return r0
    }

    public int getPauseMs() {
            r1 = this;
            int r0 = r1.pauseMs
            return r0
    }

    public int getScrollPauseMs() {
            r1 = this;
            int r0 = r1.scrollPauseMs
            return r0
    }

    public int getScrollSteps() {
            r1 = this;
            int r0 = r1.scrollSteps
            return r0
    }

    public int getSkipSec() {
            r1 = this;
            int r0 = r1.skipSec
            return r0
    }

    public long getWatchMs() {
            r2 = this;
            long r0 = r2.watchMs
            return r0
    }
}
