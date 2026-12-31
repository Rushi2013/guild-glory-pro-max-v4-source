package androidx.compose.ui.node;
/* compiled from: LookaheadDelegate.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/node/PlaceableResult;", "Landroidx/compose/ui/node/OwnerScope;", "result", "Landroidx/compose/ui/layout/MeasureResult;", "placeable", "Landroidx/compose/ui/node/LookaheadCapablePlaceable;", "(Landroidx/compose/ui/layout/MeasureResult;Landroidx/compose/ui/node/LookaheadCapablePlaceable;)V", "isValidOwnerScope", "", "()Z", "getPlaceable", "()Landroidx/compose/ui/node/LookaheadCapablePlaceable;", "getResult", "()Landroidx/compose/ui/layout/MeasureResult;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class PlaceableResult implements androidx.compose.ui.node.OwnerScope {
    private final androidx.compose.ui.node.LookaheadCapablePlaceable placeable;
    private final androidx.compose.ui.layout.MeasureResult result;

    public PlaceableResult(androidx.compose.ui.layout.MeasureResult r1, androidx.compose.ui.node.LookaheadCapablePlaceable r2) {
            r0 = this;
            r0.<init>()
            r0.result = r1
            r0.placeable = r2
            return
    }

    public static /* synthetic */ androidx.compose.ui.node.PlaceableResult copy$default(androidx.compose.ui.node.PlaceableResult r0, androidx.compose.ui.layout.MeasureResult r1, androidx.compose.ui.node.LookaheadCapablePlaceable r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            androidx.compose.ui.layout.MeasureResult r1 = r0.result
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            androidx.compose.ui.node.LookaheadCapablePlaceable r2 = r0.placeable
        Lc:
            androidx.compose.ui.node.PlaceableResult r0 = r0.copy(r1, r2)
            return r0
    }

    public final androidx.compose.ui.layout.MeasureResult component1() {
            r1 = this;
            androidx.compose.ui.layout.MeasureResult r0 = r1.result
            return r0
    }

    public final androidx.compose.ui.node.LookaheadCapablePlaceable component2() {
            r1 = this;
            androidx.compose.ui.node.LookaheadCapablePlaceable r0 = r1.placeable
            return r0
    }

    public final androidx.compose.ui.node.PlaceableResult copy(androidx.compose.ui.layout.MeasureResult r2, androidx.compose.ui.node.LookaheadCapablePlaceable r3) {
            r1 = this;
            androidx.compose.ui.node.PlaceableResult r0 = new androidx.compose.ui.node.PlaceableResult
            r0.<init>(r2, r3)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.node.PlaceableResult
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.node.PlaceableResult r5 = (androidx.compose.ui.node.PlaceableResult) r5
            androidx.compose.ui.layout.MeasureResult r1 = r4.result
            androidx.compose.ui.layout.MeasureResult r3 = r5.result
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            androidx.compose.ui.node.LookaheadCapablePlaceable r1 = r4.placeable
            androidx.compose.ui.node.LookaheadCapablePlaceable r5 = r5.placeable
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final androidx.compose.ui.node.LookaheadCapablePlaceable getPlaceable() {
            r1 = this;
            androidx.compose.ui.node.LookaheadCapablePlaceable r0 = r1.placeable
            return r0
    }

    public final androidx.compose.ui.layout.MeasureResult getResult() {
            r1 = this;
            androidx.compose.ui.layout.MeasureResult r0 = r1.result
            return r0
    }

    public int hashCode() {
            r2 = this;
            androidx.compose.ui.layout.MeasureResult r0 = r2.result
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            androidx.compose.ui.node.LookaheadCapablePlaceable r1 = r2.placeable
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.OwnerScope
    public boolean isValidOwnerScope() {
            r1 = this;
            androidx.compose.ui.node.LookaheadCapablePlaceable r0 = r1.placeable
            androidx.compose.ui.layout.LayoutCoordinates r0 = r0.getCoordinates()
            boolean r0 = r0.isAttached()
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PlaceableResult(result="
            r0.<init>(r1)
            androidx.compose.ui.layout.MeasureResult r1 = r2.result
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", placeable="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.node.LookaheadCapablePlaceable r1 = r2.placeable
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
