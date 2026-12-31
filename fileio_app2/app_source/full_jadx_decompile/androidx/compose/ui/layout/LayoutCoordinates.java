package androidx.compose.ui.layout;
/* compiled from: LayoutCoordinates.kt */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\u0011\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0010H¦\u0002J\u001a\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u001d\u001a\u00020\u0003H&J\"\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u001fH&ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J.\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010#\u001a\u00020\u0003H\u0016ø\u0001\u0000¢\u0006\u0004\b$\u0010%J\u001a\u0010&\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020\u001fH&ø\u0001\u0000¢\u0006\u0004\b(\u0010)J\u001a\u0010*\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020\u001fH\u0016ø\u0001\u0000¢\u0006\u0004\b+\u0010)J\u001a\u0010,\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020\u001fH&ø\u0001\u0000¢\u0006\u0004\b-\u0010)J\u001a\u0010.\u001a\u00020\u001f2\u0006\u0010/\u001a\u00020\u001fH\u0016ø\u0001\u0000¢\u0006\u0004\b0\u0010)J\"\u00101\u001a\u0002022\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u00103\u001a\u000204H\u0016ø\u0001\u0000¢\u0006\u0004\b5\u00106J\u001a\u00107\u001a\u0002022\u0006\u00103\u001a\u000204H\u0016ø\u0001\u0000¢\u0006\u0004\b8\u00109J\u001a\u0010:\u001a\u00020\u001f2\u0006\u0010;\u001a\u00020\u001fH&ø\u0001\u0000¢\u0006\u0004\b<\u0010)R\u001a\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0007R\u0014\u0010\t\u001a\u0004\u0018\u00010\u0000X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u0004\u0018\u00010\u0000X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0018\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0013\u001a\u00020\u0014X¦\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016ø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006=À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/layout/LayoutCoordinates;", "", "introducesMotionFrameOfReference", "", "getIntroducesMotionFrameOfReference$annotations", "()V", "getIntroducesMotionFrameOfReference", "()Z", "isAttached", "parentCoordinates", "getParentCoordinates", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "parentLayoutCoordinates", "getParentLayoutCoordinates", "providedAlignmentLines", "", "Landroidx/compose/ui/layout/AlignmentLine;", "getProvidedAlignmentLines", "()Ljava/util/Set;", "size", "Landroidx/compose/ui/unit/IntSize;", "getSize-YbymL2g", "()J", "get", "", "alignmentLine", "localBoundingBoxOf", "Landroidx/compose/ui/geometry/Rect;", "sourceCoordinates", "clipBounds", "localPositionOf", "Landroidx/compose/ui/geometry/Offset;", "relativeToSource", "localPositionOf-R5De75A", "(Landroidx/compose/ui/layout/LayoutCoordinates;J)J", "includeMotionFrameOfReference", "localPositionOf-S_NoaFU", "(Landroidx/compose/ui/layout/LayoutCoordinates;JZ)J", "localToRoot", "relativeToLocal", "localToRoot-MK-Hz9U", "(J)J", "localToScreen", "localToScreen-MK-Hz9U", "localToWindow", "localToWindow-MK-Hz9U", "screenToLocal", "relativeToScreen", "screenToLocal-MK-Hz9U", "transformFrom", "", "matrix", "Landroidx/compose/ui/graphics/Matrix;", "transformFrom-EL8BTi8", "(Landroidx/compose/ui/layout/LayoutCoordinates;[F)V", "transformToScreen", "transformToScreen-58bKbWc", "([F)V", "windowToLocal", "relativeToWindow", "windowToLocal-MK-Hz9U", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface LayoutCoordinates {

    /* compiled from: LayoutCoordinates.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        @java.lang.Deprecated
        public static boolean getIntroducesMotionFrameOfReference(androidx.compose.ui.layout.LayoutCoordinates r0) {
                boolean r0 = androidx.compose.ui.layout.LayoutCoordinates.access$getIntroducesMotionFrameOfReference$jd(r0)
                return r0
        }

        public static /* synthetic */ void getIntroducesMotionFrameOfReference$annotations() {
                return
        }

        public static /* synthetic */ androidx.compose.ui.geometry.Rect localBoundingBoxOf$default(androidx.compose.ui.layout.LayoutCoordinates r0, androidx.compose.ui.layout.LayoutCoordinates r1, boolean r2, int r3, java.lang.Object r4) {
                androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.layout.LayoutCoordinates.localBoundingBoxOf$default(r0, r1, r2, r3, r4)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: localPositionOf-S_NoaFU  reason: not valid java name */
        public static long m5193localPositionOfS_NoaFU(androidx.compose.ui.layout.LayoutCoordinates r0, androidx.compose.ui.layout.LayoutCoordinates r1, long r2, boolean r4) {
                long r0 = androidx.compose.ui.layout.LayoutCoordinates.m5177access$localPositionOfS_NoaFU$jd(r0, r1, r2, r4)
                return r0
        }

        /* renamed from: localPositionOf-S_NoaFU$default  reason: not valid java name */
        public static /* synthetic */ long m5194localPositionOfS_NoaFU$default(androidx.compose.ui.layout.LayoutCoordinates r0, androidx.compose.ui.layout.LayoutCoordinates r1, long r2, boolean r4, int r5, java.lang.Object r6) {
                long r0 = androidx.compose.ui.layout.LayoutCoordinates.m5182localPositionOfS_NoaFU$default(r0, r1, r2, r4, r5, r6)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: localToScreen-MK-Hz9U  reason: not valid java name */
        public static long m5195localToScreenMKHz9U(androidx.compose.ui.layout.LayoutCoordinates r0, long r1) {
                long r0 = androidx.compose.ui.layout.LayoutCoordinates.m5178access$localToScreenMKHz9U$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: screenToLocal-MK-Hz9U  reason: not valid java name */
        public static long m5196screenToLocalMKHz9U(androidx.compose.ui.layout.LayoutCoordinates r0, long r1) {
                long r0 = androidx.compose.ui.layout.LayoutCoordinates.m5179access$screenToLocalMKHz9U$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: transformFrom-EL8BTi8  reason: not valid java name */
        public static void m5197transformFromEL8BTi8(androidx.compose.ui.layout.LayoutCoordinates r0, androidx.compose.ui.layout.LayoutCoordinates r1, float[] r2) {
                androidx.compose.ui.layout.LayoutCoordinates.m5180access$transformFromEL8BTi8$jd(r0, r1, r2)
                return
        }

        @java.lang.Deprecated
        /* renamed from: transformToScreen-58bKbWc  reason: not valid java name */
        public static void m5198transformToScreen58bKbWc(androidx.compose.ui.layout.LayoutCoordinates r0, float[] r1) {
                androidx.compose.ui.layout.LayoutCoordinates.m5181access$transformToScreen58bKbWc$jd(r0, r1)
                return
        }
    }

    static /* synthetic */ boolean access$getIntroducesMotionFrameOfReference$jd(androidx.compose.ui.layout.LayoutCoordinates r0) {
            boolean r0 = super.getIntroducesMotionFrameOfReference()
            return r0
    }

    /* renamed from: access$localPositionOf-S_NoaFU$jd  reason: not valid java name */
    static /* synthetic */ long m5177access$localPositionOfS_NoaFU$jd(androidx.compose.ui.layout.LayoutCoordinates r0, androidx.compose.ui.layout.LayoutCoordinates r1, long r2, boolean r4) {
            long r0 = super.mo5185localPositionOfS_NoaFU(r1, r2, r4)
            return r0
    }

    /* renamed from: access$localToScreen-MK-Hz9U$jd  reason: not valid java name */
    static /* synthetic */ long m5178access$localToScreenMKHz9U$jd(androidx.compose.ui.layout.LayoutCoordinates r0, long r1) {
            long r0 = super.mo5187localToScreenMKHz9U(r1)
            return r0
    }

    /* renamed from: access$screenToLocal-MK-Hz9U$jd  reason: not valid java name */
    static /* synthetic */ long m5179access$screenToLocalMKHz9U$jd(androidx.compose.ui.layout.LayoutCoordinates r0, long r1) {
            long r0 = super.mo5189screenToLocalMKHz9U(r1)
            return r0
    }

    /* renamed from: access$transformFrom-EL8BTi8$jd  reason: not valid java name */
    static /* synthetic */ void m5180access$transformFromEL8BTi8$jd(androidx.compose.ui.layout.LayoutCoordinates r0, androidx.compose.ui.layout.LayoutCoordinates r1, float[] r2) {
            super.mo5190transformFromEL8BTi8(r1, r2)
            return
    }

    /* renamed from: access$transformToScreen-58bKbWc$jd  reason: not valid java name */
    static /* synthetic */ void m5181access$transformToScreen58bKbWc$jd(androidx.compose.ui.layout.LayoutCoordinates r0, float[] r1) {
            super.mo5191transformToScreen58bKbWc(r1)
            return
    }

    static /* synthetic */ androidx.compose.ui.geometry.Rect localBoundingBoxOf$default(androidx.compose.ui.layout.LayoutCoordinates r0, androidx.compose.ui.layout.LayoutCoordinates r1, boolean r2, int r3, java.lang.Object r4) {
            if (r4 != 0) goto Lc
            r3 = r3 & 2
            if (r3 == 0) goto L7
            r2 = 1
        L7:
            androidx.compose.ui.geometry.Rect r0 = r0.localBoundingBoxOf(r1, r2)
            return r0
        Lc:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: localBoundingBoxOf"
            r0.<init>(r1)
            throw r0
    }

    /* renamed from: localPositionOf-S_NoaFU$default  reason: not valid java name */
    static /* synthetic */ long m5182localPositionOfS_NoaFU$default(androidx.compose.ui.layout.LayoutCoordinates r0, androidx.compose.ui.layout.LayoutCoordinates r1, long r2, boolean r4, int r5, java.lang.Object r6) {
            if (r6 != 0) goto L16
            r6 = r5 & 2
            if (r6 == 0) goto Lc
            androidx.compose.ui.geometry.Offset$Companion r2 = androidx.compose.ui.geometry.Offset.Companion
            long r2 = r2.m3615getZeroF1C5BW0()
        Lc:
            r5 = r5 & 4
            if (r5 == 0) goto L11
            r4 = 1
        L11:
            long r0 = r0.mo5185localPositionOfS_NoaFU(r1, r2, r4)
            return r0
        L16:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: localPositionOf-S_NoaFU"
            r0.<init>(r1)
            throw r0
    }

    int get(androidx.compose.ui.layout.AlignmentLine r1);

    default boolean getIntroducesMotionFrameOfReference() {
            r1 = this;
            r0 = 0
            return r0
    }

    androidx.compose.ui.layout.LayoutCoordinates getParentCoordinates();

    androidx.compose.ui.layout.LayoutCoordinates getParentLayoutCoordinates();

    java.util.Set<androidx.compose.ui.layout.AlignmentLine> getProvidedAlignmentLines();

    /* renamed from: getSize-YbymL2g  reason: not valid java name */
    long mo5183getSizeYbymL2g();

    boolean isAttached();

    androidx.compose.ui.geometry.Rect localBoundingBoxOf(androidx.compose.ui.layout.LayoutCoordinates r1, boolean r2);

    /* renamed from: localPositionOf-R5De75A  reason: not valid java name */
    long mo5184localPositionOfR5De75A(androidx.compose.ui.layout.LayoutCoordinates r1, long r2);

    /* renamed from: localPositionOf-S_NoaFU  reason: not valid java name */
    default long mo5185localPositionOfS_NoaFU(androidx.compose.ui.layout.LayoutCoordinates r1, long r2, boolean r4) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "localPositionOf is not implemented on this LayoutCoordinates"
            r1.<init>(r2)
            throw r1
    }

    /* renamed from: localToRoot-MK-Hz9U  reason: not valid java name */
    long mo5186localToRootMKHz9U(long r1);

    /* renamed from: localToScreen-MK-Hz9U  reason: not valid java name */
    default long mo5187localToScreenMKHz9U(long r1) {
            r0 = this;
            androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
            long r1 = r1.m3614getUnspecifiedF1C5BW0()
            return r1
    }

    /* renamed from: localToWindow-MK-Hz9U  reason: not valid java name */
    long mo5188localToWindowMKHz9U(long r1);

    /* renamed from: screenToLocal-MK-Hz9U  reason: not valid java name */
    default long mo5189screenToLocalMKHz9U(long r1) {
            r0 = this;
            androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
            long r1 = r1.m3614getUnspecifiedF1C5BW0()
            return r1
    }

    /* renamed from: transformFrom-EL8BTi8  reason: not valid java name */
    default void mo5190transformFromEL8BTi8(androidx.compose.ui.layout.LayoutCoordinates r1, float[] r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "transformFrom is not implemented on this LayoutCoordinates"
            r1.<init>(r2)
            throw r1
    }

    /* renamed from: transformToScreen-58bKbWc  reason: not valid java name */
    default void mo5191transformToScreen58bKbWc(float[] r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "transformToScreen is not implemented on this LayoutCoordinates"
            r2.<init>(r0)
            throw r2
    }

    /* renamed from: windowToLocal-MK-Hz9U  reason: not valid java name */
    long mo5192windowToLocalMKHz9U(long r1);
}
