package androidx.compose.material3;
/* compiled from: NavigationDrawer.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bJ\u001b\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0017¢\u0006\u0002\u0010\u001aJ\u001b\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0017¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001c\u001a\u00020\u00192\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0096\u0002J\b\u0010\u001f\u001a\u00020 H\u0016J\u001b\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0017¢\u0006\u0002\u0010\u001aJ\u001b\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0017¢\u0006\u0002\u0010\u001aR\u0019\u0010\t\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0007\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0010\u0010\rR\u0019\u0010\u0005\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0011\u0010\rR\u0019\u0010\n\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0012\u0010\rR\u0019\u0010\b\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0013\u0010\rR\u0019\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0014\u0010\rR\u0019\u0010\u0006\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0015\u0010\r\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006#"}, d2 = {"Landroidx/compose/material3/DefaultDrawerItemsColor;", "Landroidx/compose/material3/NavigationDrawerItemColors;", "selectedIconColor", "Landroidx/compose/ui/graphics/Color;", "unselectedIconColor", "selectedTextColor", "unselectedTextColor", "selectedContainerColor", "unselectedContainerColor", "selectedBadgeColor", "unselectedBadgeColor", "(JJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getSelectedBadgeColor-0d7_KjU", "()J", "J", "getSelectedContainerColor-0d7_KjU", "getSelectedIconColor-0d7_KjU", "getSelectedTextColor-0d7_KjU", "getUnselectedBadgeColor-0d7_KjU", "getUnselectedContainerColor-0d7_KjU", "getUnselectedIconColor-0d7_KjU", "getUnselectedTextColor-0d7_KjU", "badgeColor", "Landroidx/compose/runtime/State;", "selected", "", "(ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "containerColor", "equals", "other", "", "hashCode", "", "iconColor", "textColor", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DefaultDrawerItemsColor implements androidx.compose.material3.NavigationDrawerItemColors {
    private final long selectedBadgeColor;
    private final long selectedContainerColor;
    private final long selectedIconColor;
    private final long selectedTextColor;
    private final long unselectedBadgeColor;
    private final long unselectedContainerColor;
    private final long unselectedIconColor;
    private final long unselectedTextColor;

    private DefaultDrawerItemsColor(long r4, long r6, long r8, long r10, long r12, long r14, long r16, long r18) {
            r3 = this;
            r0 = r3
            r3.<init>()
            r1 = r4
            r0.selectedIconColor = r1
            r1 = r6
            r0.unselectedIconColor = r1
            r1 = r8
            r0.selectedTextColor = r1
            r1 = r10
            r0.unselectedTextColor = r1
            r1 = r12
            r0.selectedContainerColor = r1
            r1 = r14
            r0.unselectedContainerColor = r1
            r1 = r16
            r0.selectedBadgeColor = r1
            r1 = r18
            r0.unselectedBadgeColor = r1
            return
    }

    public /* synthetic */ DefaultDrawerItemsColor(long r1, long r3, long r5, long r7, long r9, long r11, long r13, long r15, kotlin.jvm.internal.DefaultConstructorMarker r17) {
            r0 = this;
            r0.<init>(r1, r3, r5, r7, r9, r11, r13, r15)
            return
    }

    @Override // androidx.compose.material3.NavigationDrawerItemColors
    public androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> badgeColor(boolean r4, androidx.compose.runtime.Composer r5, int r6) {
            r3 = this;
            r0 = -561675044(0xffffffffde8584dc, float:-4.8105283E18)
            r5.startReplaceGroup(r0)
            java.lang.String r1 = "C(badgeColor)1101@44962L80:NavigationDrawer.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r5, r1)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L17
            r1 = -1
            java.lang.String r2 = "androidx.compose.material3.DefaultDrawerItemsColor.badgeColor (NavigationDrawer.kt:1100)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r6, r1, r2)
        L17:
            if (r4 == 0) goto L1c
            long r0 = r3.selectedBadgeColor
            goto L1e
        L1c:
            long r0 = r3.unselectedBadgeColor
        L1e:
            androidx.compose.ui.graphics.Color r4 = androidx.compose.ui.graphics.Color.m3830boximpl(r0)
            r6 = 0
            androidx.compose.runtime.State r4 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(r4, r5, r6)
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L30
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L30:
            r5.endReplaceGroup()
            return r4
    }

    @Override // androidx.compose.material3.NavigationDrawerItemColors
    public androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> containerColor(boolean r4, androidx.compose.runtime.Composer r5, int r6) {
            r3 = this;
            r0 = -433512770(0xffffffffe6291ebe, float:-1.9966176E23)
            r5.startReplaceGroup(r0)
            java.lang.String r1 = "C(containerColor)1094@44750L110:NavigationDrawer.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r5, r1)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L17
            r1 = -1
            java.lang.String r2 = "androidx.compose.material3.DefaultDrawerItemsColor.containerColor (NavigationDrawer.kt:1093)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r6, r1, r2)
        L17:
            if (r4 == 0) goto L1c
            long r0 = r3.selectedContainerColor
            goto L1e
        L1c:
            long r0 = r3.unselectedContainerColor
        L1e:
            androidx.compose.ui.graphics.Color r4 = androidx.compose.ui.graphics.Color.m3830boximpl(r0)
            r6 = 0
            androidx.compose.runtime.State r4 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(r4, r5, r6)
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L30
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L30:
            r5.endReplaceGroup()
            return r4
    }

    public boolean equals(java.lang.Object r7) {
            r6 = this;
            if (r6 != r7) goto L4
            r7 = 1
            return r7
        L4:
            boolean r0 = r7 instanceof androidx.compose.material3.DefaultDrawerItemsColor
            r1 = 0
            if (r0 != 0) goto La
            return r1
        La:
            long r2 = r6.selectedIconColor
            androidx.compose.material3.DefaultDrawerItemsColor r7 = (androidx.compose.material3.DefaultDrawerItemsColor) r7
            long r4 = r7.selectedIconColor
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r0 != 0) goto L17
            return r1
        L17:
            long r2 = r6.unselectedIconColor
            long r4 = r7.unselectedIconColor
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r0 != 0) goto L22
            return r1
        L22:
            long r2 = r6.selectedTextColor
            long r4 = r7.selectedTextColor
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r0 != 0) goto L2d
            return r1
        L2d:
            long r2 = r6.unselectedTextColor
            long r4 = r7.unselectedTextColor
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r0 != 0) goto L38
            return r1
        L38:
            long r2 = r6.selectedContainerColor
            long r4 = r7.selectedContainerColor
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r0 != 0) goto L43
            return r1
        L43:
            long r2 = r6.unselectedContainerColor
            long r4 = r7.unselectedContainerColor
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r0 != 0) goto L4e
            return r1
        L4e:
            long r2 = r6.selectedBadgeColor
            long r4 = r7.selectedBadgeColor
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r0 != 0) goto L59
            return r1
        L59:
            long r0 = r6.unselectedBadgeColor
            long r2 = r7.unselectedBadgeColor
            boolean r7 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r0, r2)
            return r7
    }

    /* renamed from: getSelectedBadgeColor-0d7_KjU  reason: not valid java name */
    public final long m1732getSelectedBadgeColor0d7_KjU() {
            r2 = this;
            long r0 = r2.selectedBadgeColor
            return r0
    }

    /* renamed from: getSelectedContainerColor-0d7_KjU  reason: not valid java name */
    public final long m1733getSelectedContainerColor0d7_KjU() {
            r2 = this;
            long r0 = r2.selectedContainerColor
            return r0
    }

    /* renamed from: getSelectedIconColor-0d7_KjU  reason: not valid java name */
    public final long m1734getSelectedIconColor0d7_KjU() {
            r2 = this;
            long r0 = r2.selectedIconColor
            return r0
    }

    /* renamed from: getSelectedTextColor-0d7_KjU  reason: not valid java name */
    public final long m1735getSelectedTextColor0d7_KjU() {
            r2 = this;
            long r0 = r2.selectedTextColor
            return r0
    }

    /* renamed from: getUnselectedBadgeColor-0d7_KjU  reason: not valid java name */
    public final long m1736getUnselectedBadgeColor0d7_KjU() {
            r2 = this;
            long r0 = r2.unselectedBadgeColor
            return r0
    }

    /* renamed from: getUnselectedContainerColor-0d7_KjU  reason: not valid java name */
    public final long m1737getUnselectedContainerColor0d7_KjU() {
            r2 = this;
            long r0 = r2.unselectedContainerColor
            return r0
    }

    /* renamed from: getUnselectedIconColor-0d7_KjU  reason: not valid java name */
    public final long m1738getUnselectedIconColor0d7_KjU() {
            r2 = this;
            long r0 = r2.unselectedIconColor
            return r0
    }

    /* renamed from: getUnselectedTextColor-0d7_KjU  reason: not valid java name */
    public final long m1739getUnselectedTextColor0d7_KjU() {
            r2 = this;
            long r0 = r2.unselectedTextColor
            return r0
    }

    public int hashCode() {
            r3 = this;
            long r0 = r3.selectedIconColor
            int r0 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r0)
            int r0 = r0 * 31
            long r1 = r3.unselectedIconColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.selectedTextColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.unselectedTextColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.selectedContainerColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.unselectedContainerColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.selectedBadgeColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.unselectedBadgeColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.material3.NavigationDrawerItemColors
    public androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> iconColor(boolean r4, androidx.compose.runtime.Composer r5, int r6) {
            r3 = this;
            r0 = 1141354218(0x4407aeea, float:542.73303)
            r5.startReplaceGroup(r0)
            java.lang.String r1 = "C(iconColor)1084@44387L78:NavigationDrawer.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r5, r1)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L17
            r1 = -1
            java.lang.String r2 = "androidx.compose.material3.DefaultDrawerItemsColor.iconColor (NavigationDrawer.kt:1083)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r6, r1, r2)
        L17:
            if (r4 == 0) goto L1c
            long r0 = r3.selectedIconColor
            goto L1e
        L1c:
            long r0 = r3.unselectedIconColor
        L1e:
            androidx.compose.ui.graphics.Color r4 = androidx.compose.ui.graphics.Color.m3830boximpl(r0)
            r6 = 0
            androidx.compose.runtime.State r4 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(r4, r5, r6)
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L30
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L30:
            r5.endReplaceGroup()
            return r4
    }

    @Override // androidx.compose.material3.NavigationDrawerItemColors
    public androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> textColor(boolean r4, androidx.compose.runtime.Composer r5, int r6) {
            r3 = this;
            r0 = 1275109558(0x4c00a0b6, float:3.3719E7)
            r5.startReplaceGroup(r0)
            java.lang.String r1 = "C(textColor)1089@44566L78:NavigationDrawer.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r5, r1)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L17
            r1 = -1
            java.lang.String r2 = "androidx.compose.material3.DefaultDrawerItemsColor.textColor (NavigationDrawer.kt:1088)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r6, r1, r2)
        L17:
            if (r4 == 0) goto L1c
            long r0 = r3.selectedTextColor
            goto L1e
        L1c:
            long r0 = r3.unselectedTextColor
        L1e:
            androidx.compose.ui.graphics.Color r4 = androidx.compose.ui.graphics.Color.m3830boximpl(r0)
            r6 = 0
            androidx.compose.runtime.State r4 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(r4, r5, r6)
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L30
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L30:
            r5.endReplaceGroup()
            return r4
    }
}
