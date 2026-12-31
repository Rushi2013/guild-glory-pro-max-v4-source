package androidx.compose.foundation.text.selection;
/* compiled from: SelectionHandles.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0016\u0010\u0015\u001a\u00020\u0005HÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0010J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0004\u001a\u00020\u0005ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\""}, d2 = {"Landroidx/compose/foundation/text/selection/SelectionHandleInfo;", "", "handle", "Landroidx/compose/foundation/text/Handle;", "position", "Landroidx/compose/ui/geometry/Offset;", "anchor", "Landroidx/compose/foundation/text/selection/SelectionHandleAnchor;", "visible", "", "(Landroidx/compose/foundation/text/Handle;JLandroidx/compose/foundation/text/selection/SelectionHandleAnchor;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getAnchor", "()Landroidx/compose/foundation/text/selection/SelectionHandleAnchor;", "getHandle", "()Landroidx/compose/foundation/text/Handle;", "getPosition-F1C5BW0", "()J", "J", "getVisible", "()Z", "component1", "component2", "component2-F1C5BW0", "component3", "component4", "copy", "copy-ubNVwUQ", "(Landroidx/compose/foundation/text/Handle;JLandroidx/compose/foundation/text/selection/SelectionHandleAnchor;Z)Landroidx/compose/foundation/text/selection/SelectionHandleInfo;", "equals", "other", "hashCode", "", "toString", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SelectionHandleInfo {
    public static final int $stable = 0;
    private final androidx.compose.foundation.text.selection.SelectionHandleAnchor anchor;
    private final androidx.compose.foundation.text.Handle handle;
    private final long position;
    private final boolean visible;

    static {
            return
    }

    private SelectionHandleInfo(androidx.compose.foundation.text.Handle r1, long r2, androidx.compose.foundation.text.selection.SelectionHandleAnchor r4, boolean r5) {
            r0 = this;
            r0.<init>()
            r0.handle = r1
            r0.position = r2
            r0.anchor = r4
            r0.visible = r5
            return
    }

    public /* synthetic */ SelectionHandleInfo(androidx.compose.foundation.text.Handle r1, long r2, androidx.compose.foundation.text.selection.SelectionHandleAnchor r4, boolean r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r0.<init>(r1, r2, r4, r5)
            return
    }

    /* renamed from: copy-ubNVwUQ$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.foundation.text.selection.SelectionHandleInfo m1339copyubNVwUQ$default(androidx.compose.foundation.text.selection.SelectionHandleInfo r3, androidx.compose.foundation.text.Handle r4, long r5, androidx.compose.foundation.text.selection.SelectionHandleAnchor r7, boolean r8, int r9, java.lang.Object r10) {
            r10 = r9 & 1
            if (r10 == 0) goto L6
            androidx.compose.foundation.text.Handle r4 = r3.handle
        L6:
            r10 = r9 & 2
            if (r10 == 0) goto Lc
            long r5 = r3.position
        Lc:
            r0 = r5
            r5 = r9 & 4
            if (r5 == 0) goto L13
            androidx.compose.foundation.text.selection.SelectionHandleAnchor r7 = r3.anchor
        L13:
            r10 = r7
            r5 = r9 & 8
            if (r5 == 0) goto L1a
            boolean r8 = r3.visible
        L1a:
            r2 = r8
            r5 = r3
            r6 = r4
            r7 = r0
            r9 = r10
            r10 = r2
            androidx.compose.foundation.text.selection.SelectionHandleInfo r3 = r5.m1341copyubNVwUQ(r6, r7, r9, r10)
            return r3
    }

    public final androidx.compose.foundation.text.Handle component1() {
            r1 = this;
            androidx.compose.foundation.text.Handle r0 = r1.handle
            return r0
    }

    /* renamed from: component2-F1C5BW0  reason: not valid java name */
    public final long m1340component2F1C5BW0() {
            r2 = this;
            long r0 = r2.position
            return r0
    }

    public final androidx.compose.foundation.text.selection.SelectionHandleAnchor component3() {
            r1 = this;
            androidx.compose.foundation.text.selection.SelectionHandleAnchor r0 = r1.anchor
            return r0
    }

    public final boolean component4() {
            r1 = this;
            boolean r0 = r1.visible
            return r0
    }

    /* renamed from: copy-ubNVwUQ  reason: not valid java name */
    public final androidx.compose.foundation.text.selection.SelectionHandleInfo m1341copyubNVwUQ(androidx.compose.foundation.text.Handle r9, long r10, androidx.compose.foundation.text.selection.SelectionHandleAnchor r12, boolean r13) {
            r8 = this;
            androidx.compose.foundation.text.selection.SelectionHandleInfo r7 = new androidx.compose.foundation.text.selection.SelectionHandleInfo
            r6 = 0
            r0 = r7
            r1 = r9
            r2 = r10
            r4 = r12
            r5 = r13
            r0.<init>(r1, r2, r4, r5, r6)
            return r7
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.compose.foundation.text.selection.SelectionHandleInfo
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.text.selection.SelectionHandleInfo r8 = (androidx.compose.foundation.text.selection.SelectionHandleInfo) r8
            androidx.compose.foundation.text.Handle r1 = r7.handle
            androidx.compose.foundation.text.Handle r3 = r8.handle
            if (r1 == r3) goto L13
            return r2
        L13:
            long r3 = r7.position
            long r5 = r8.position
            boolean r1 = androidx.compose.ui.geometry.Offset.m3596equalsimpl0(r3, r5)
            if (r1 != 0) goto L1e
            return r2
        L1e:
            androidx.compose.foundation.text.selection.SelectionHandleAnchor r1 = r7.anchor
            androidx.compose.foundation.text.selection.SelectionHandleAnchor r3 = r8.anchor
            if (r1 == r3) goto L25
            return r2
        L25:
            boolean r1 = r7.visible
            boolean r8 = r8.visible
            if (r1 == r8) goto L2c
            return r2
        L2c:
            return r0
    }

    public final androidx.compose.foundation.text.selection.SelectionHandleAnchor getAnchor() {
            r1 = this;
            androidx.compose.foundation.text.selection.SelectionHandleAnchor r0 = r1.anchor
            return r0
    }

    public final androidx.compose.foundation.text.Handle getHandle() {
            r1 = this;
            androidx.compose.foundation.text.Handle r0 = r1.handle
            return r0
    }

    /* renamed from: getPosition-F1C5BW0  reason: not valid java name */
    public final long m1342getPositionF1C5BW0() {
            r2 = this;
            long r0 = r2.position
            return r0
    }

    public final boolean getVisible() {
            r1 = this;
            boolean r0 = r1.visible
            return r0
    }

    public int hashCode() {
            r3 = this;
            androidx.compose.foundation.text.Handle r0 = r3.handle
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            long r1 = r3.position
            int r1 = androidx.compose.ui.geometry.Offset.m3601hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.foundation.text.selection.SelectionHandleAnchor r1 = r3.anchor
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r3.visible
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SelectionHandleInfo(handle="
            r0.<init>(r1)
            androidx.compose.foundation.text.Handle r1 = r3.handle
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", position="
            java.lang.StringBuilder r0 = r0.append(r1)
            long r1 = r3.position
            java.lang.String r1 = androidx.compose.ui.geometry.Offset.m3607toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", anchor="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.text.selection.SelectionHandleAnchor r1 = r3.anchor
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", visible="
            java.lang.StringBuilder r0 = r0.append(r1)
            boolean r1 = r3.visible
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
