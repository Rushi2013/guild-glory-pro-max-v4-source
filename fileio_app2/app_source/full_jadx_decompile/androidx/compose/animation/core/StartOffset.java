package androidx.compose.animation.core;
/* compiled from: AnimationSpec.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0002\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0006\u0010\nJ\u001a\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0002\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00058Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\r\u0010\fR\u000e\u0010\b\u001a\u00020\tX\u0080\u0004¢\u0006\u0002\n\u0000\u0088\u0001\b\u0092\u0001\u00020\t\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0019"}, d2 = {"Landroidx/compose/animation/core/StartOffset;", "", "offsetMillis", "", "offsetType", "Landroidx/compose/animation/core/StartOffsetType;", "constructor-impl", "(II)J", "value", "", "(J)J", "getOffsetMillis-impl", "(J)I", "getOffsetType-Eo1U57Q", "equals", "", "other", "equals-impl", "(JLjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(J)Ljava/lang/String;", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class StartOffset {
    private final long value;

    private /* synthetic */ StartOffset(long r1) {
            r0 = this;
            r0.<init>()
            r0.value = r1
            return
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.animation.core.StartOffset m171boximpl(long r1) {
            androidx.compose.animation.core.StartOffset r0 = new androidx.compose.animation.core.StartOffset
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static long m172constructorimpl(int r0, int r1) {
            int r0 = r0 * r1
            long r0 = (long) r0
            long r0 = m173constructorimpl(r0)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    private static long m173constructorimpl(long r0) {
            return r0
    }

    /* renamed from: constructor-impl$default  reason: not valid java name */
    public static /* synthetic */ long m174constructorimpl$default(int r0, int r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r2 = r2 & 2
            if (r2 == 0) goto La
            androidx.compose.animation.core.StartOffsetType$Companion r1 = androidx.compose.animation.core.StartOffsetType.Companion
            int r1 = r1.m189getDelayEo1U57Q()
        La:
            long r0 = m172constructorimpl(r0, r1)
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m175equalsimpl(long r4, java.lang.Object r6) {
            boolean r0 = r6 instanceof androidx.compose.animation.core.StartOffset
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.animation.core.StartOffset r6 = (androidx.compose.animation.core.StartOffset) r6
            long r2 = r6.m181unboximpl()
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 == 0) goto L11
            return r1
        L11:
            r4 = 1
            return r4
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m176equalsimpl0(long r0, long r2) {
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    /* renamed from: getOffsetMillis-impl  reason: not valid java name */
    public static final int m177getOffsetMillisimpl(long r0) {
            int r0 = (int) r0
            int r0 = java.lang.Math.abs(r0)
            return r0
    }

    /* renamed from: getOffsetType-Eo1U57Q  reason: not valid java name */
    public static final int m178getOffsetTypeEo1U57Q(long r2) {
            r0 = 0
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            r3 = 1
            if (r2 <= 0) goto L9
            r2 = r3
            goto La
        L9:
            r2 = 0
        La:
            if (r2 != r3) goto L13
            androidx.compose.animation.core.StartOffsetType$Companion r2 = androidx.compose.animation.core.StartOffsetType.Companion
            int r2 = r2.m190getFastForwardEo1U57Q()
            goto L1b
        L13:
            if (r2 != 0) goto L1c
            androidx.compose.animation.core.StartOffsetType$Companion r2 = androidx.compose.animation.core.StartOffsetType.Companion
            int r2 = r2.m189getDelayEo1U57Q()
        L1b:
            return r2
        L1c:
            kotlin.NoWhenBranchMatchedException r2 = new kotlin.NoWhenBranchMatchedException
            r2.<init>()
            throw r2
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m179hashCodeimpl(long r0) {
            int r0 = java.lang.Long.hashCode(r0)
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m180toStringimpl(long r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "StartOffset(value="
            r0.<init>(r1)
            java.lang.StringBuilder r2 = r0.append(r2)
            r3 = 41
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            return r2
    }

    public boolean equals(java.lang.Object r3) {
            r2 = this;
            long r0 = r2.value
            boolean r3 = m175equalsimpl(r0, r3)
            return r3
    }

    public int hashCode() {
            r2 = this;
            long r0 = r2.value
            int r0 = m179hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            long r0 = r2.value
            java.lang.String r0 = m180toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ long m181unboximpl() {
            r2 = this;
            long r0 = r2.value
            return r0
    }
}
