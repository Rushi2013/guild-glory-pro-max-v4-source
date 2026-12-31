package androidx.compose.ui.layout;
/* compiled from: LookaheadScope.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J2\u0010\u0007\u001a\u00020\b*\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0016ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\f\u0010\u000f\u001a\u00020\u0003*\u00020\u0003H&R\u0016\u0010\u0002\u001a\u00020\u0003*\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/layout/LookaheadScope;", "", "lookaheadScopeCoordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "getLookaheadScopeCoordinates", "(Landroidx/compose/ui/layout/Placeable$PlacementScope;)Landroidx/compose/ui/layout/LayoutCoordinates;", "localLookaheadPositionOf", "Landroidx/compose/ui/geometry/Offset;", "sourceCoordinates", "relativeToSource", "includeMotionFrameOfReference", "", "localLookaheadPositionOf-au-aQtc", "(Landroidx/compose/ui/layout/LayoutCoordinates;Landroidx/compose/ui/layout/LayoutCoordinates;JZ)J", "toLookaheadCoordinates", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface LookaheadScope {
    /* renamed from: localLookaheadPositionOf-au-aQtc$default  reason: not valid java name */
    static /* synthetic */ long m5203localLookaheadPositionOfauaQtc$default(androidx.compose.ui.layout.LookaheadScope r6, androidx.compose.ui.layout.LayoutCoordinates r7, androidx.compose.ui.layout.LayoutCoordinates r8, long r9, boolean r11, int r12, java.lang.Object r13) {
            if (r13 != 0) goto L1b
            r13 = r12 & 2
            if (r13 == 0) goto Lc
            androidx.compose.ui.geometry.Offset$Companion r9 = androidx.compose.ui.geometry.Offset.Companion
            long r9 = r9.m3615getZeroF1C5BW0()
        Lc:
            r3 = r9
            r9 = r12 & 4
            if (r9 == 0) goto L12
            r11 = 1
        L12:
            r5 = r11
            r0 = r6
            r1 = r7
            r2 = r8
            long r6 = r0.mo109localLookaheadPositionOfauaQtc(r1, r2, r3, r5)
            return r6
        L1b:
            java.lang.UnsupportedOperationException r6 = new java.lang.UnsupportedOperationException
            java.lang.String r7 = "Super calls with default arguments not supported in this target, function: localLookaheadPositionOf-au-aQtc"
            r6.<init>(r7)
            throw r6
    }

    androidx.compose.ui.layout.LayoutCoordinates getLookaheadScopeCoordinates(androidx.compose.ui.layout.Placeable.PlacementScope r1);

    /* renamed from: localLookaheadPositionOf-au-aQtc */
    default long mo109localLookaheadPositionOfauaQtc(androidx.compose.ui.layout.LayoutCoordinates r1, androidx.compose.ui.layout.LayoutCoordinates r2, long r3, boolean r5) {
            r0 = this;
            long r1 = androidx.compose.ui.layout.LookaheadScopeKt.m5204localLookaheadPositionOfFgt4K4Q(r0, r1, r2, r3, r5)
            return r1
    }

    androidx.compose.ui.layout.LayoutCoordinates toLookaheadCoordinates(androidx.compose.ui.layout.LayoutCoordinates r1);
}
