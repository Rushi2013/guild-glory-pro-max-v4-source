package com.softworks.ytlite;
/* compiled from: DeviceProfile.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001aB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0012\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u0014\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u000e\u0010\u0015\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00172\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0018\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u001a\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000b2\u0006\u0010\r\u001a\u00020\u000eR\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/softworks/ytlite/DeviceProfile;", "", "()V", "DEFAULT_PREFIXES", "", "", "[Ljava/lang/String;", "PREFS_DEVICE", "profile", "Lcom/softworks/ytlite/DeviceProfile$DeviceProfileData;", "activeWindow", "Lkotlin/Pair;", "", "context", "Landroid/content/Context;", "bandOffsetMs", "", "filterLongPercent", "filterVideoPercent", "hbOffset", "load", "prefixPercent", "prefixes", "", "tailOffset", "typingGap", "DeviceProfileData", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app/apk_extracted/classes6.dex */
public final class DeviceProfile {
    private static final java.lang.String[] DEFAULT_PREFIXES = null;
    public static final com.softworks.ytlite.DeviceProfile INSTANCE = null;
    private static final java.lang.String PREFS_DEVICE = null;
    private static com.softworks.ytlite.DeviceProfile.DeviceProfileData profile;

    /* compiled from: DeviceProfile.kt */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b%\b\u0082\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\n\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\n\u0012\u0006\u0010\u0012\u001a\u00020\n¢\u0006\u0002\u0010\u0013J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0010HÆ\u0003J\t\u0010&\u001a\u00020\nHÆ\u0003J\t\u0010'\u001a\u00020\nHÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010+\u001a\u00020\nHÆ\u0003J\t\u0010,\u001a\u00020\nHÆ\u0003J\t\u0010-\u001a\u00020\nHÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\nHÆ\u0003J\u0087\u0001\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\n2\b\b\u0002\u0010\u0012\u001a\u00020\nHÆ\u0001J\u0013\u00101\u001a\u00020\u00102\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u00020\nHÖ\u0001J\t\u00104\u001a\u00020\bHÖ\u0001R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0012\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0011\u0010\u0011\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017¨\u00065"}, d2 = {"Lcom/softworks/ytlite/DeviceProfile$DeviceProfileData;", "", "typingBaseMin", "", "typingBaseMax", "hbOffset", "prefixes", "", "", "prefixPercent", "", "filterVideoPercent", "filterLongPercent", "bandOffsetMs", "tailOffset", "windowEnabled", "", "windowStartHour", "windowLenHours", "(JJJLjava/util/List;IIIJIZII)V", "getBandOffsetMs", "()J", "getFilterLongPercent", "()I", "getFilterVideoPercent", "getHbOffset", "getPrefixPercent", "getPrefixes", "()Ljava/util/List;", "getTailOffset", "getTypingBaseMax", "getTypingBaseMin", "getWindowEnabled", "()Z", "getWindowLenHours", "getWindowStartHour", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app/apk_extracted/classes6.dex */
    private static final class DeviceProfileData {
        private final long bandOffsetMs;
        private final int filterLongPercent;
        private final int filterVideoPercent;
        private final long hbOffset;
        private final int prefixPercent;
        private final java.util.List<java.lang.String> prefixes;
        private final int tailOffset;
        private final long typingBaseMax;
        private final long typingBaseMin;
        private final boolean windowEnabled;
        private final int windowLenHours;
        private final int windowStartHour;

        public DeviceProfileData(long r17, long r19, long r21, java.util.List<java.lang.String> r23, int r24, int r25, int r26, long r27, int r29, boolean r30, int r31, int r32) {
                r16 = this;
                r0 = r16
                r1 = r23
                r2 = 8
                byte[] r3 = new byte[r2]
                r3 = {x004a: FILL_ARRAY_DATA  , data: [92, -25, -76, -59, -92, -127, 77, -81} // fill-array
                byte[] r2 = new byte[r2]
                r2 = {x0052: FILL_ARRAY_DATA  , data: [44, -107, -47, -93, -51, -7, 40, -36} // fill-array
                java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r3, r2)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r2)
                r16.<init>()
                r2 = r17
                r0.typingBaseMin = r2
                r4 = r19
                r0.typingBaseMax = r4
                r6 = r21
                r0.hbOffset = r6
                r0.prefixes = r1
                r8 = r24
                r0.prefixPercent = r8
                r9 = r25
                r0.filterVideoPercent = r9
                r10 = r26
                r0.filterLongPercent = r10
                r11 = r27
                r0.bandOffsetMs = r11
                r13 = r29
                r0.tailOffset = r13
                r14 = r30
                r0.windowEnabled = r14
                r15 = r31
                r0.windowStartHour = r15
                r1 = r32
                r0.windowLenHours = r1
                return
        }

        public static /* synthetic */ com.softworks.ytlite.DeviceProfile.DeviceProfileData copy$default(com.softworks.ytlite.DeviceProfile.DeviceProfileData r16, long r17, long r19, long r21, java.util.List r23, int r24, int r25, int r26, long r27, int r29, boolean r30, int r31, int r32, int r33, java.lang.Object r34) {
                r0 = r16
                r1 = r33
                r2 = r1 & 1
                if (r2 == 0) goto Lb
                long r2 = r0.typingBaseMin
                goto Ld
            Lb:
                r2 = r17
            Ld:
                r4 = r1 & 2
                if (r4 == 0) goto L14
                long r4 = r0.typingBaseMax
                goto L16
            L14:
                r4 = r19
            L16:
                r6 = r1 & 4
                if (r6 == 0) goto L1d
                long r6 = r0.hbOffset
                goto L1f
            L1d:
                r6 = r21
            L1f:
                r8 = r1 & 8
                if (r8 == 0) goto L26
                java.util.List<java.lang.String> r8 = r0.prefixes
                goto L28
            L26:
                r8 = r23
            L28:
                r9 = r1 & 16
                if (r9 == 0) goto L2f
                int r9 = r0.prefixPercent
                goto L31
            L2f:
                r9 = r24
            L31:
                r10 = r1 & 32
                if (r10 == 0) goto L38
                int r10 = r0.filterVideoPercent
                goto L3a
            L38:
                r10 = r25
            L3a:
                r11 = r1 & 64
                if (r11 == 0) goto L41
                int r11 = r0.filterLongPercent
                goto L43
            L41:
                r11 = r26
            L43:
                r12 = r1 & 128(0x80, float:1.8E-43)
                if (r12 == 0) goto L4a
                long r12 = r0.bandOffsetMs
                goto L4c
            L4a:
                r12 = r27
            L4c:
                r14 = r1 & 256(0x100, float:3.59E-43)
                if (r14 == 0) goto L53
                int r14 = r0.tailOffset
                goto L55
            L53:
                r14 = r29
            L55:
                r15 = r1 & 512(0x200, float:7.17E-43)
                if (r15 == 0) goto L5c
                boolean r15 = r0.windowEnabled
                goto L5e
            L5c:
                r15 = r30
            L5e:
                r30 = r15
                r15 = r1 & 1024(0x400, float:1.435E-42)
                if (r15 == 0) goto L67
                int r15 = r0.windowStartHour
                goto L69
            L67:
                r15 = r31
            L69:
                r1 = r1 & 2048(0x800, float:2.87E-42)
                if (r1 == 0) goto L70
                int r1 = r0.windowLenHours
                goto L72
            L70:
                r1 = r32
            L72:
                r17 = r2
                r19 = r4
                r21 = r6
                r23 = r8
                r24 = r9
                r25 = r10
                r26 = r11
                r27 = r12
                r29 = r14
                r31 = r15
                r32 = r1
                com.softworks.ytlite.DeviceProfile$DeviceProfileData r0 = r16.copy(r17, r19, r21, r23, r24, r25, r26, r27, r29, r30, r31, r32)
                return r0
        }

        public final long component1() {
                r2 = this;
                long r0 = r2.typingBaseMin
                return r0
        }

        public final boolean component10() {
                r1 = this;
                boolean r0 = r1.windowEnabled
                return r0
        }

        public final int component11() {
                r1 = this;
                int r0 = r1.windowStartHour
                return r0
        }

        public final int component12() {
                r1 = this;
                int r0 = r1.windowLenHours
                return r0
        }

        public final long component2() {
                r2 = this;
                long r0 = r2.typingBaseMax
                return r0
        }

        public final long component3() {
                r2 = this;
                long r0 = r2.hbOffset
                return r0
        }

        public final java.util.List<java.lang.String> component4() {
                r1 = this;
                java.util.List<java.lang.String> r0 = r1.prefixes
                return r0
        }

        public final int component5() {
                r1 = this;
                int r0 = r1.prefixPercent
                return r0
        }

        public final int component6() {
                r1 = this;
                int r0 = r1.filterVideoPercent
                return r0
        }

        public final int component7() {
                r1 = this;
                int r0 = r1.filterLongPercent
                return r0
        }

        public final long component8() {
                r2 = this;
                long r0 = r2.bandOffsetMs
                return r0
        }

        public final int component9() {
                r1 = this;
                int r0 = r1.tailOffset
                return r0
        }

        public final com.softworks.ytlite.DeviceProfile.DeviceProfileData copy(long r21, long r23, long r25, java.util.List<java.lang.String> r27, int r28, int r29, int r30, long r31, int r33, boolean r34, int r35, int r36) {
                r20 = this;
                r1 = r21
                r3 = r23
                r5 = r25
                r7 = r27
                r8 = r28
                r9 = r29
                r10 = r30
                r11 = r31
                r13 = r33
                r14 = r34
                r15 = r35
                r16 = r36
                r0 = 8
                r17 = r1
                byte[] r1 = new byte[r0]
                r1 = {x003a: FILL_ARRAY_DATA  , data: [-80, -62, 89, -109, -85, 59, -49, 42} // fill-array
                byte[] r0 = new byte[r0]
                r0 = {x0042: FILL_ARRAY_DATA  , data: [-64, -80, 60, -11, -62, 67, -86, 89} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r1, r0)
                r1 = r27
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                com.softworks.ytlite.DeviceProfile$DeviceProfileData r19 = new com.softworks.ytlite.DeviceProfile$DeviceProfileData
                r0 = r19
                r1 = r17
                r0.<init>(r1, r3, r5, r7, r8, r9, r10, r11, r13, r14, r15, r16)
                return r19
        }

        public boolean equals(java.lang.Object r8) {
                r7 = this;
                r0 = 1
                if (r7 != r8) goto L4
                return r0
            L4:
                boolean r1 = r8 instanceof com.softworks.ytlite.DeviceProfile.DeviceProfileData
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                r1 = r8
                com.softworks.ytlite.DeviceProfile$DeviceProfileData r1 = (com.softworks.ytlite.DeviceProfile.DeviceProfileData) r1
                long r3 = r7.typingBaseMin
                long r5 = r1.typingBaseMin
                int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r3 == 0) goto L16
                return r2
            L16:
                long r3 = r7.typingBaseMax
                long r5 = r1.typingBaseMax
                int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r3 == 0) goto L1f
                return r2
            L1f:
                long r3 = r7.hbOffset
                long r5 = r1.hbOffset
                int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r3 == 0) goto L28
                return r2
            L28:
                java.util.List<java.lang.String> r3 = r7.prefixes
                java.util.List<java.lang.String> r4 = r1.prefixes
                boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
                if (r3 != 0) goto L33
                return r2
            L33:
                int r3 = r7.prefixPercent
                int r4 = r1.prefixPercent
                if (r3 == r4) goto L3a
                return r2
            L3a:
                int r3 = r7.filterVideoPercent
                int r4 = r1.filterVideoPercent
                if (r3 == r4) goto L41
                return r2
            L41:
                int r3 = r7.filterLongPercent
                int r4 = r1.filterLongPercent
                if (r3 == r4) goto L48
                return r2
            L48:
                long r3 = r7.bandOffsetMs
                long r5 = r1.bandOffsetMs
                int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r3 == 0) goto L51
                return r2
            L51:
                int r3 = r7.tailOffset
                int r4 = r1.tailOffset
                if (r3 == r4) goto L58
                return r2
            L58:
                boolean r3 = r7.windowEnabled
                boolean r4 = r1.windowEnabled
                if (r3 == r4) goto L5f
                return r2
            L5f:
                int r3 = r7.windowStartHour
                int r4 = r1.windowStartHour
                if (r3 == r4) goto L66
                return r2
            L66:
                int r3 = r7.windowLenHours
                int r1 = r1.windowLenHours
                if (r3 == r1) goto L6d
                return r2
            L6d:
                return r0
        }

        public final long getBandOffsetMs() {
                r2 = this;
                long r0 = r2.bandOffsetMs
                return r0
        }

        public final int getFilterLongPercent() {
                r1 = this;
                int r0 = r1.filterLongPercent
                return r0
        }

        public final int getFilterVideoPercent() {
                r1 = this;
                int r0 = r1.filterVideoPercent
                return r0
        }

        public final long getHbOffset() {
                r2 = this;
                long r0 = r2.hbOffset
                return r0
        }

        public final int getPrefixPercent() {
                r1 = this;
                int r0 = r1.prefixPercent
                return r0
        }

        public final java.util.List<java.lang.String> getPrefixes() {
                r1 = this;
                java.util.List<java.lang.String> r0 = r1.prefixes
                return r0
        }

        public final int getTailOffset() {
                r1 = this;
                int r0 = r1.tailOffset
                return r0
        }

        public final long getTypingBaseMax() {
                r2 = this;
                long r0 = r2.typingBaseMax
                return r0
        }

        public final long getTypingBaseMin() {
                r2 = this;
                long r0 = r2.typingBaseMin
                return r0
        }

        public final boolean getWindowEnabled() {
                r1 = this;
                boolean r0 = r1.windowEnabled
                return r0
        }

        public final int getWindowLenHours() {
                r1 = this;
                int r0 = r1.windowLenHours
                return r0
        }

        public final int getWindowStartHour() {
                r1 = this;
                int r0 = r1.windowStartHour
                return r0
        }

        public int hashCode() {
                r4 = this;
                long r0 = r4.typingBaseMin
                int r0 = java.lang.Long.hashCode(r0)
                int r1 = r0 * 31
                long r2 = r4.typingBaseMax
                int r2 = java.lang.Long.hashCode(r2)
                int r1 = r1 + r2
                int r0 = r1 * 31
                long r2 = r4.hbOffset
                int r2 = java.lang.Long.hashCode(r2)
                int r0 = r0 + r2
                int r1 = r0 * 31
                java.util.List<java.lang.String> r2 = r4.prefixes
                int r2 = r2.hashCode()
                int r1 = r1 + r2
                int r0 = r1 * 31
                int r2 = r4.prefixPercent
                int r2 = java.lang.Integer.hashCode(r2)
                int r0 = r0 + r2
                int r1 = r0 * 31
                int r2 = r4.filterVideoPercent
                int r2 = java.lang.Integer.hashCode(r2)
                int r1 = r1 + r2
                int r0 = r1 * 31
                int r2 = r4.filterLongPercent
                int r2 = java.lang.Integer.hashCode(r2)
                int r0 = r0 + r2
                int r1 = r0 * 31
                long r2 = r4.bandOffsetMs
                int r2 = java.lang.Long.hashCode(r2)
                int r1 = r1 + r2
                int r0 = r1 * 31
                int r2 = r4.tailOffset
                int r2 = java.lang.Integer.hashCode(r2)
                int r0 = r0 + r2
                int r1 = r0 * 31
                boolean r2 = r4.windowEnabled
                int r2 = java.lang.Boolean.hashCode(r2)
                int r1 = r1 + r2
                int r0 = r1 * 31
                int r2 = r4.windowStartHour
                int r2 = java.lang.Integer.hashCode(r2)
                int r0 = r0 + r2
                int r1 = r0 * 31
                int r2 = r4.windowLenHours
                int r2 = java.lang.Integer.hashCode(r2)
                int r1 = r1 + r2
                return r1
        }

        public java.lang.String toString() {
                r18 = this;
                r0 = r18
                long r1 = r0.typingBaseMin
                long r3 = r0.typingBaseMax
                long r5 = r0.hbOffset
                java.util.List<java.lang.String> r7 = r0.prefixes
                int r8 = r0.prefixPercent
                int r9 = r0.filterVideoPercent
                int r10 = r0.filterLongPercent
                long r11 = r0.bandOffsetMs
                int r13 = r0.tailOffset
                boolean r14 = r0.windowEnabled
                int r15 = r0.windowStartHour
                r16 = r15
                int r15 = r0.windowLenHours
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                r17 = r15
                java.lang.String r15 = "DeviceProfileData(typingBaseMin="
                java.lang.StringBuilder r0 = r0.append(r15)
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", typingBaseMax="
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.StringBuilder r0 = r0.append(r3)
                java.lang.String r1 = ", hbOffset="
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.StringBuilder r0 = r0.append(r5)
                java.lang.String r1 = ", prefixes="
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.StringBuilder r0 = r0.append(r7)
                java.lang.String r1 = ", prefixPercent="
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.StringBuilder r0 = r0.append(r8)
                java.lang.String r1 = ", filterVideoPercent="
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.StringBuilder r0 = r0.append(r9)
                java.lang.String r1 = ", filterLongPercent="
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.StringBuilder r0 = r0.append(r10)
                java.lang.String r1 = ", bandOffsetMs="
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.StringBuilder r0 = r0.append(r11)
                java.lang.String r1 = ", tailOffset="
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.StringBuilder r0 = r0.append(r13)
                java.lang.String r1 = ", windowEnabled="
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.StringBuilder r0 = r0.append(r14)
                java.lang.String r1 = ", windowStartHour="
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = r16
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", windowLenHours="
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = r17
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ")"
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    static {
            r0 = 21
            byte[] r0 = new byte[r0]
            r0 = {x00b8: FILL_ARRAY_DATA  , data: [117, -40, 25, -67, -98, 102, 22, 36, 105, -38, 28, -73, -113, 92, 57, 50, 99, -54, 28, -72, -113} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x00c8: FILL_ARRAY_DATA  , data: [12, -84, 117, -44, -22, 3, 73, 64} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            com.softworks.ytlite.DeviceProfile.PREFS_DEVICE = r0
            com.softworks.ytlite.DeviceProfile r0 = new com.softworks.ytlite.DeviceProfile
            r0.<init>()
            com.softworks.ytlite.DeviceProfile.INSTANCE = r0
            r0 = 7
            byte[] r2 = new byte[r0]
            r2 = {x00d0: FILL_ARRAY_DATA  , data: [50, -106, 16, -54, 79, -58, 74} // fill-array
            byte[] r3 = new byte[r1]
            r3 = {x00d8: FILL_ARRAY_DATA  , data: [90, -7, 103, -22, 59, -87, 106, -110} // fill-array
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r2, r3)
            r2 = 5
            byte[] r3 = new byte[r2]
            r3 = {x00e0: FILL_ARRAY_DATA  , data: [91, 19, -42, 76, -115} // fill-array
            byte[] r5 = new byte[r1]
            r5 = {x00e8: FILL_ARRAY_DATA  , data: [57, 118, -91, 56, -83, -113, 96, 62} // fill-array
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r3, r5)
            r3 = 4
            byte[] r6 = new byte[r3]
            r6 = {x00f0: FILL_ARRAY_DATA  , data: [71, -106, -103, 60} // fill-array
            byte[] r7 = new byte[r1]
            r7 = {x00f6: FILL_ARRAY_DATA  , data: [41, -13, -18, 28, 91, -76, -6, 37} // fill-array
            java.lang.String r6 = com.softworks.ytlite.StringFog.decrypt(r6, r7)
            byte[] r7 = new byte[r1]
            r7 = {x00fe: FILL_ARRAY_DATA  , data: [-45, -40, 85, 50, -111, 24, -111, 81} // fill-array
            byte[] r8 = new byte[r1]
            r8 = {x0106: FILL_ARRAY_DATA  , data: [-92, -73, 39, 89, -8, 118, -10, 113} // fill-array
            java.lang.String r7 = com.softworks.ytlite.StringFog.decrypt(r7, r8)
            byte[] r8 = new byte[r3]
            r8 = {x010e: FILL_ARRAY_DATA  , data: [22, 119, -98, -67} // fill-array
            byte[] r9 = new byte[r1]
            r9 = {x0114: FILL_ARRAY_DATA  , data: [98, 5, -25, -99, 14, 9, -21, -57} // fill-array
            java.lang.String r8 = com.softworks.ytlite.StringFog.decrypt(r8, r9)
            byte[] r2 = new byte[r2]
            r2 = {x011c: FILL_ARRAY_DATA  , data: [-117, 62, -71, -115, -56} // fill-array
            byte[] r9 = new byte[r1]
            r9 = {x0124: FILL_ARRAY_DATA  , data: [-18, 95, -54, -12, -24, -42, 56, -96} // fill-array
            java.lang.String r9 = com.softworks.ytlite.StringFog.decrypt(r2, r9)
            byte[] r2 = new byte[r3]
            r2 = {x012c: FILL_ARRAY_DATA  , data: [-58, 87, 2, 29} // fill-array
            byte[] r3 = new byte[r1]
            r3 = {x0132: FILL_ARRAY_DATA  , data: [-78, 56, 114, 61, -118, -120, 5, -118} // fill-array
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r2, r3)
            byte[] r2 = new byte[r0]
            r2 = {x013a: FILL_ARRAY_DATA  , data: [2, -95, -78, 31, 38, 37, 3} // fill-array
            byte[] r3 = new byte[r1]
            r3 = {x0142: FILL_ARRAY_DATA  , data: [99, -62, -58, 106, 71, 73, 35, 16} // fill-array
            java.lang.String r11 = com.softworks.ytlite.StringFog.decrypt(r2, r3)
            byte[] r2 = new byte[r0]
            r2 = {x014a: FILL_ARRAY_DATA  , data: [-75, -52, 22, -60, -115, -68, -60} // fill-array
            byte[] r3 = new byte[r1]
            r3 = {x0152: FILL_ARRAY_DATA  , data: [-39, -83, 98, -95, -2, -56, -28, -73} // fill-array
            java.lang.String r12 = com.softworks.ytlite.StringFog.decrypt(r2, r3)
            byte[] r0 = new byte[r0]
            r0 = {x015a: FILL_ARRAY_DATA  , data: [-70, -126, 42, -16, 67, 69, 34} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x0162: FILL_ARRAY_DATA  , data: [-55, -21, 71, -128, 47, 32, 2, 80} // fill-array
            java.lang.String r13 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            java.lang.String[] r0 = new java.lang.String[]{r4, r5, r6, r7, r8, r9, r10, r11, r12, r13}
            com.softworks.ytlite.DeviceProfile.DEFAULT_PREFIXES = r0
            return
    }

    private DeviceProfile() {
            r0 = this;
            r0.<init>()
            return
    }

    private final com.softworks.ytlite.DeviceProfile.DeviceProfileData load(android.content.Context r37) {
            r36 = this;
            com.softworks.ytlite.DeviceProfile$DeviceProfileData r0 = com.softworks.ytlite.DeviceProfile.profile
            if (r0 == 0) goto L6
            r1 = 0
            return r0
        L6:
            android.content.Context r0 = r37.getApplicationContext()
            java.lang.String r1 = com.softworks.ytlite.DeviceProfile.PREFS_DEVICE
            r2 = 0
            android.content.SharedPreferences r0 = r0.getSharedPreferences(r1, r2)
            java.util.Random r1 = new java.util.Random
            android.content.Context r3 = r37.getApplicationContext()
            r4 = 12
            byte[] r4 = new byte[r4]
            r4 = {x0124: FILL_ARRAY_DATA  , data: [89, 33, 21, 92, 5, 63, 120, 53, 82, 48, 31, 70} // fill-array
            r5 = 8
            byte[] r6 = new byte[r5]
            r6 = {x012e: FILL_ARRAY_DATA  , data: [32, 85, 121, 53, 113, 90, 39, 69} // fill-array
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r6)
            android.content.SharedPreferences r2 = r3.getSharedPreferences(r4, r2)
            r3 = 11
            byte[] r3 = new byte[r3]
            r3 = {x0136: FILL_ARRAY_DATA  , data: [87, 121, -5, -97, -10, -77, -54, -105, 86, 121, -23} // fill-array
            byte[] r4 = new byte[r5]
            r4 = {x0140: FILL_ARRAY_DATA  , data: [51, 28, -115, -10, -107, -42, -107, -28} // fill-array
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r4)
            r4 = 0
            long r2 = r2.getLong(r3, r4)
            long r4 = java.lang.System.currentTimeMillis()
            long r2 = r2 ^ r4
            r1.<init>(r2)
            long r2 = r1.nextLong()
            r4 = 161(0xa1, double:7.95E-322)
            long r2 = java.lang.Math.floorMod(r2, r4)
            r6 = 80
            long r2 = r2 + r6
            long r6 = r1.nextLong()
            long r4 = java.lang.Math.floorMod(r6, r4)
            r6 = 340(0x154, double:1.68E-321)
            long r4 = r4 + r6
            long r6 = r1.nextLong()
            r8 = 1501(0x5dd, double:7.416E-321)
            long r6 = java.lang.Math.floorMod(r6, r8)
            java.lang.String[] r8 = com.softworks.ytlite.DeviceProfile.DEFAULT_PREFIXES
            java.util.List r13 = kotlin.collections.ArraysKt.toMutableList(r8)
            int r8 = r13.size()
            int r8 = r8 + (-1)
            if (r8 < 0) goto L9a
        L7b:
            r9 = r8
            int r8 = r8 + (-1)
            int r10 = r1.nextInt()
            int r11 = r9 + 1
            int r10 = java.lang.Math.floorMod(r10, r11)
            java.lang.Object r11 = r13.get(r9)
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r12 = r13.get(r10)
            r13.set(r9, r12)
            r13.set(r10, r11)
            if (r8 >= 0) goto L7b
        L9a:
            r8 = r13
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            r9 = 5
            java.util.List r25 = kotlin.collections.CollectionsKt.take(r8, r9)
            r15 = r25
            long r8 = r1.nextLong()
            r10 = 9
            long r8 = java.lang.Math.floorMod(r8, r10)
            int r8 = (int) r8
            int r8 = r8 + 9
            r9 = 4
            int r8 = r8 - r9
            r12 = 3
            r14 = 15
            int r26 = kotlin.ranges.RangesKt.coerceIn(r8, r12, r14)
            r17 = r26
            r27 = r13
            long r12 = r1.nextLong()
            long r10 = java.lang.Math.floorMod(r12, r10)
            int r10 = (int) r10
            int r10 = r10 + 9
            int r10 = r10 - r9
            r8 = 3
            int r28 = kotlin.ranges.RangesKt.coerceIn(r10, r8, r14)
            r18 = r28
            long r10 = r1.nextLong()
            r12 = 4001(0xfa1, double:1.977E-320)
            long r10 = java.lang.Math.floorMod(r10, r12)
            r12 = 2000(0x7d0, double:9.88E-321)
            long r29 = r10 - r12
            r19 = r29
            long r10 = r1.nextLong()
            r12 = 3
            long r10 = java.lang.Math.floorMod(r10, r12)
            r12 = 1
            long r10 = r10 - r12
            int r13 = (int) r10
            r21 = r13
            r31 = 0
            r22 = r31
            long r10 = r1.nextLong()
            int r8 = com.softworks.ytlite.DeviceProfile$$ExternalSyntheticBackport0.m(r10, r9)
            int r32 = r8 + 6
            r24 = r32
            long r8 = r1.nextLong()
            r10 = 24
            long r8 = java.lang.Math.floorMod(r8, r10)
            int r14 = (int) r8
            r23 = r14
            com.softworks.ytlite.DeviceProfile$DeviceProfileData r33 = new com.softworks.ytlite.DeviceProfile$DeviceProfileData
            r8 = r33
            r16 = 12
            r9 = r2
            r11 = r4
            r34 = r13
            r35 = r14
            r13 = r6
            r8.<init>(r9, r11, r13, r15, r16, r17, r18, r19, r21, r22, r23, r24)
            com.softworks.ytlite.DeviceProfile.profile = r8
            return r8
    }

    public final kotlin.Pair<java.lang.Integer, java.lang.Integer> activeWindow(android.content.Context r5) {
            r4 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x003c: FILL_ARRAY_DATA  , data: [90, -74, -97, 42, 43, 46, 6} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x0044: FILL_ARRAY_DATA  , data: [57, -39, -15, 94, 78, 86, 114, 63} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.softworks.ytlite.DeviceProfile$DeviceProfileData r0 = r4.load(r5)
            boolean r1 = r0.getWindowEnabled()
            if (r1 == 0) goto L3a
            int r1 = r0.getWindowStartHour()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r2 = r0.getWindowStartHour()
            int r3 = r0.getWindowLenHours()
            int r2 = r2 + r3
            int r2 = r2 % 24
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            goto L3b
        L3a:
            r1 = 0
        L3b:
            return r1
    }

    public final long bandOffsetMs(android.content.Context r3) {
            r2 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x001e: FILL_ARRAY_DATA  , data: [-10, 2, 89, 98, -115, 106, 15} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x0026: FILL_ARRAY_DATA  , data: [-107, 109, 55, 22, -24, 18, 123, 26} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.softworks.ytlite.DeviceProfile$DeviceProfileData r0 = r2.load(r3)
            long r0 = r0.getBandOffsetMs()
            return r0
    }

    public final int filterLongPercent(android.content.Context r3) {
            r2 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x001e: FILL_ARRAY_DATA  , data: [49, -11, -78, 116, -41, 17, -60} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x0026: FILL_ARRAY_DATA  , data: [82, -102, -36, 0, -78, 105, -80, -12} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.softworks.ytlite.DeviceProfile$DeviceProfileData r0 = r2.load(r3)
            int r0 = r0.getFilterLongPercent()
            return r0
    }

    public final int filterVideoPercent(android.content.Context r3) {
            r2 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x001e: FILL_ARRAY_DATA  , data: [65, 38, -14, 67, -41, -28, -6} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x0026: FILL_ARRAY_DATA  , data: [34, 73, -100, 55, -78, -100, -114, 67} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.softworks.ytlite.DeviceProfile$DeviceProfileData r0 = r2.load(r3)
            int r0 = r0.getFilterVideoPercent()
            return r0
    }

    public final long hbOffset(android.content.Context r3) {
            r2 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x001e: FILL_ARRAY_DATA  , data: [-116, -118, -49, 65, 0, 0, 33} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x0026: FILL_ARRAY_DATA  , data: [-17, -27, -95, 53, 101, 120, 85, 93} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.softworks.ytlite.DeviceProfile$DeviceProfileData r0 = r2.load(r3)
            long r0 = r0.getHbOffset()
            return r0
    }

    public final int prefixPercent(android.content.Context r3) {
            r2 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x001e: FILL_ARRAY_DATA  , data: [76, 13, 10, -115, -123, 9, 28} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x0026: FILL_ARRAY_DATA  , data: [47, 98, 100, -7, -32, 113, 104, -99} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.softworks.ytlite.DeviceProfile$DeviceProfileData r0 = r2.load(r3)
            int r0 = r0.getPrefixPercent()
            return r0
    }

    public final java.util.List<java.lang.String> prefixes(android.content.Context r3) {
            r2 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x001e: FILL_ARRAY_DATA  , data: [9, -25, -97, 62, -66, 125, -24} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x0026: FILL_ARRAY_DATA  , data: [106, -120, -15, 74, -37, 5, -100, -55} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.softworks.ytlite.DeviceProfile$DeviceProfileData r0 = r2.load(r3)
            java.util.List r0 = r0.getPrefixes()
            return r0
    }

    public final int tailOffset(android.content.Context r3) {
            r2 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x001e: FILL_ARRAY_DATA  , data: [63, -34, 6, -51, -70, 14, -29} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x0026: FILL_ARRAY_DATA  , data: [92, -79, 104, -71, -33, 118, -105, -7} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.softworks.ytlite.DeviceProfile$DeviceProfileData r0 = r2.load(r3)
            int r0 = r0.getTailOffset()
            return r0
    }

    public final kotlin.Pair<java.lang.Long, java.lang.Long> typingGap(android.content.Context r5) {
            r4 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x002e: FILL_ARRAY_DATA  , data: [124, -73, 73, 101, -98, -60, 127} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x0036: FILL_ARRAY_DATA  , data: [31, -40, 39, 17, -5, -68, 11, -4} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.softworks.ytlite.DeviceProfile$DeviceProfileData r0 = r4.load(r5)
            long r1 = r0.getTypingBaseMin()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            long r2 = r0.getTypingBaseMax()
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            return r1
    }
}
