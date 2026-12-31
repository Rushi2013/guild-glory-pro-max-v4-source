package androidx.compose.foundation.layout;
/* compiled from: WindowInsets.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0096\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0018\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0018\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0018\u001a\u00020\u0010H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\t\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001b"}, d2 = {"Landroidx/compose/foundation/layout/LimitInsets;", "Landroidx/compose/foundation/layout/WindowInsets;", "insets", "sides", "Landroidx/compose/foundation/layout/WindowInsetsSides;", "(Landroidx/compose/foundation/layout/WindowInsets;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "getInsets", "()Landroidx/compose/foundation/layout/WindowInsets;", "getSides-JoeWqyM", "()I", "I", "equals", "", "other", "", "getBottom", "", "density", "Landroidx/compose/ui/unit/Density;", "getLeft", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getRight", "getTop", "hashCode", "toString", "", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class LimitInsets implements androidx.compose.foundation.layout.WindowInsets {
    private final androidx.compose.foundation.layout.WindowInsets insets;
    private final int sides;

    private LimitInsets(androidx.compose.foundation.layout.WindowInsets r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.insets = r1
            r0.sides = r2
            return
    }

    public /* synthetic */ LimitInsets(androidx.compose.foundation.layout.WindowInsets r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.foundation.layout.LimitInsets
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.layout.WindowInsets r1 = r4.insets
            androidx.compose.foundation.layout.LimitInsets r5 = (androidx.compose.foundation.layout.LimitInsets) r5
            androidx.compose.foundation.layout.WindowInsets r3 = r5.insets
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 == 0) goto L21
            int r1 = r4.sides
            int r5 = r5.sides
            boolean r5 = androidx.compose.foundation.layout.WindowInsetsSides.m761equalsimpl0(r1, r5)
            if (r5 == 0) goto L21
            goto L22
        L21:
            r0 = r2
        L22:
            return r0
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public int getBottom(androidx.compose.ui.unit.Density r3) {
            r2 = this;
            int r0 = r2.sides
            androidx.compose.foundation.layout.WindowInsetsSides$Companion r1 = androidx.compose.foundation.layout.WindowInsetsSides.Companion
            int r1 = r1.m772getBottomJoeWqyM()
            boolean r0 = androidx.compose.foundation.layout.WindowInsetsSides.m762hasAnybkgdKaI$foundation_layout_release(r0, r1)
            if (r0 == 0) goto L15
            androidx.compose.foundation.layout.WindowInsets r0 = r2.insets
            int r3 = r0.getBottom(r3)
            goto L16
        L15:
            r3 = 0
        L16:
            return r3
    }

    public final androidx.compose.foundation.layout.WindowInsets getInsets() {
            r1 = this;
            androidx.compose.foundation.layout.WindowInsets r0 = r1.insets
            return r0
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public int getLeft(androidx.compose.ui.unit.Density r3, androidx.compose.ui.unit.LayoutDirection r4) {
            r2 = this;
            androidx.compose.ui.unit.LayoutDirection r0 = androidx.compose.ui.unit.LayoutDirection.Ltr
            if (r4 != r0) goto Lb
            androidx.compose.foundation.layout.WindowInsetsSides$Companion r0 = androidx.compose.foundation.layout.WindowInsetsSides.Companion
            int r0 = r0.m768getAllowLeftInLtrJoeWqyM$foundation_layout_release()
            goto L11
        Lb:
            androidx.compose.foundation.layout.WindowInsetsSides$Companion r0 = androidx.compose.foundation.layout.WindowInsetsSides.Companion
            int r0 = r0.m769getAllowLeftInRtlJoeWqyM$foundation_layout_release()
        L11:
            int r1 = r2.sides
            boolean r0 = androidx.compose.foundation.layout.WindowInsetsSides.m762hasAnybkgdKaI$foundation_layout_release(r1, r0)
            if (r0 == 0) goto L20
            androidx.compose.foundation.layout.WindowInsets r0 = r2.insets
            int r3 = r0.getLeft(r3, r4)
            goto L21
        L20:
            r3 = 0
        L21:
            return r3
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public int getRight(androidx.compose.ui.unit.Density r3, androidx.compose.ui.unit.LayoutDirection r4) {
            r2 = this;
            androidx.compose.ui.unit.LayoutDirection r0 = androidx.compose.ui.unit.LayoutDirection.Ltr
            if (r4 != r0) goto Lb
            androidx.compose.foundation.layout.WindowInsetsSides$Companion r0 = androidx.compose.foundation.layout.WindowInsetsSides.Companion
            int r0 = r0.m770getAllowRightInLtrJoeWqyM$foundation_layout_release()
            goto L11
        Lb:
            androidx.compose.foundation.layout.WindowInsetsSides$Companion r0 = androidx.compose.foundation.layout.WindowInsetsSides.Companion
            int r0 = r0.m771getAllowRightInRtlJoeWqyM$foundation_layout_release()
        L11:
            int r1 = r2.sides
            boolean r0 = androidx.compose.foundation.layout.WindowInsetsSides.m762hasAnybkgdKaI$foundation_layout_release(r1, r0)
            if (r0 == 0) goto L20
            androidx.compose.foundation.layout.WindowInsets r0 = r2.insets
            int r3 = r0.getRight(r3, r4)
            goto L21
        L20:
            r3 = 0
        L21:
            return r3
    }

    /* renamed from: getSides-JoeWqyM  reason: not valid java name */
    public final int m636getSidesJoeWqyM() {
            r1 = this;
            int r0 = r1.sides
            return r0
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public int getTop(androidx.compose.ui.unit.Density r3) {
            r2 = this;
            int r0 = r2.sides
            androidx.compose.foundation.layout.WindowInsetsSides$Companion r1 = androidx.compose.foundation.layout.WindowInsetsSides.Companion
            int r1 = r1.m778getTopJoeWqyM()
            boolean r0 = androidx.compose.foundation.layout.WindowInsetsSides.m762hasAnybkgdKaI$foundation_layout_release(r0, r1)
            if (r0 == 0) goto L15
            androidx.compose.foundation.layout.WindowInsets r0 = r2.insets
            int r3 = r0.getTop(r3)
            goto L16
        L15:
            r3 = 0
        L16:
            return r3
    }

    public int hashCode() {
            r2 = this;
            androidx.compose.foundation.layout.WindowInsets r0 = r2.insets
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            int r1 = r2.sides
            int r1 = androidx.compose.foundation.layout.WindowInsetsSides.m763hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "("
            r0.<init>(r1)
            androidx.compose.foundation.layout.WindowInsets r1 = r2.insets
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = " only "
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.sides
            java.lang.String r1 = androidx.compose.foundation.layout.WindowInsetsSides.m765toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
