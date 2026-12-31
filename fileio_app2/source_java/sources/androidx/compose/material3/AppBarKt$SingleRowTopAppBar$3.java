package androidx.compose.material3;
/* compiled from: AppBar.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "(Landroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AppBarKt$SingleRowTopAppBar$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> {
    final /* synthetic */ kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> $actionsRow;
    final /* synthetic */ boolean $centeredTitle;
    final /* synthetic */ androidx.compose.material3.TopAppBarColors $colors;
    final /* synthetic */ float $expandedHeight;
    final /* synthetic */ kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> $navigationIcon;
    final /* synthetic */ androidx.compose.material3.TopAppBarScrollBehavior $scrollBehavior;
    final /* synthetic */ kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> $title;
    final /* synthetic */ androidx.compose.ui.text.TextStyle $titleTextStyle;
    final /* synthetic */ androidx.compose.foundation.layout.WindowInsets $windowInsets;

    public static /* synthetic */ float $r8$lambda$Jy4IvEdqzHN3aGMNx5CdlBqWDnM(androidx.compose.material3.TopAppBarScrollBehavior r0) {
            float r0 = invoke$lambda$1$lambda$0(r0)
            return r0
    }

    AppBarKt$SingleRowTopAppBar$3(androidx.compose.foundation.layout.WindowInsets r1, float r2, androidx.compose.material3.TopAppBarScrollBehavior r3, androidx.compose.material3.TopAppBarColors r4, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r5, androidx.compose.ui.text.TextStyle r6, boolean r7, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r8, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r9) {
            r0 = this;
            r0.$windowInsets = r1
            r0.$expandedHeight = r2
            r0.$scrollBehavior = r3
            r0.$colors = r4
            r0.$title = r5
            r0.$titleTextStyle = r6
            r0.$centeredTitle = r7
            r0.$navigationIcon = r8
            r0.$actionsRow = r9
            r1 = 2
            r0.<init>(r1)
            return
    }

    private static final float invoke$lambda$1$lambda$0(androidx.compose.material3.TopAppBarScrollBehavior r0) {
            if (r0 == 0) goto Ld
            androidx.compose.material3.TopAppBarState r0 = r0.getState()
            if (r0 == 0) goto Ld
            float r0 = r0.getHeightOffset()
            goto Le
        Ld:
            r0 = 0
        Le:
            return r0
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer r1, java.lang.Integer r2) {
            r0 = this;
            androidx.compose.runtime.Composer r1 = (androidx.compose.runtime.Composer) r1
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r0.invoke(r1, r2)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
    }

    public final void invoke(androidx.compose.runtime.Composer r22, int r23) {
            r21 = this;
            r0 = r21
            r13 = r22
            r1 = r23
            java.lang.String r2 = "C1933@88685L45,1927@88379L998:AppBar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r13, r2)
            r2 = r1 & 3
            r3 = 2
            if (r2 != r3) goto L1c
            boolean r2 = r22.getSkipping()
            if (r2 != 0) goto L17
            goto L1c
        L17:
            r22.skipToGroupEnd()
            goto Lc2
        L1c:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L2b
            r2 = -1
            java.lang.String r3 = "androidx.compose.material3.SingleRowTopAppBar.<anonymous> (AppBar.kt:1927)"
            r4 = -1943739546(0xffffffff8c24e366, float:-1.2702531E-31)
            androidx.compose.runtime.ComposerKt.traceEventStart(r4, r1, r2, r3)
        L2b:
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            androidx.compose.foundation.layout.WindowInsets r2 = r0.$windowInsets
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.WindowInsetsPaddingKt.windowInsetsPadding(r1, r2)
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.draw.ClipKt.clipToBounds(r1)
            float r2 = r0.$expandedHeight
            r3 = 1
            r4 = 0
            r5 = 0
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m714heightInVpY3zN4$default(r1, r5, r2, r3, r4)
            r2 = 660708484(0x27619c84, float:3.130987E-15)
            java.lang.String r3 = "CC(remember):AppBar.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r2, r3)
            androidx.compose.material3.TopAppBarScrollBehavior r2 = r0.$scrollBehavior
            boolean r2 = r13.changed(r2)
            androidx.compose.material3.TopAppBarScrollBehavior r3 = r0.$scrollBehavior
            java.lang.Object r4 = r22.rememberedValue()
            if (r2 != 0) goto L60
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r4 != r2) goto L68
        L60:
            androidx.compose.material3.AppBarKt$SingleRowTopAppBar$3$$ExternalSyntheticLambda0 r4 = new androidx.compose.material3.AppBarKt$SingleRowTopAppBar$3$$ExternalSyntheticLambda0
            r4.<init>(r3)
            r13.updateRememberedValue(r4)
        L68:
            r2 = r4
            androidx.compose.material3.ScrolledOffset r2 = (androidx.compose.material3.ScrolledOffset) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r22)
            androidx.compose.material3.TopAppBarColors r3 = r0.$colors
            long r3 = r3.m2533getNavigationIconContentColor0d7_KjU()
            androidx.compose.material3.TopAppBarColors r5 = r0.$colors
            long r5 = r5.m2535getTitleContentColor0d7_KjU()
            androidx.compose.material3.TopAppBarColors r7 = r0.$colors
            long r7 = r7.m2531getActionIconContentColor0d7_KjU()
            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> r9 = r0.$title
            androidx.compose.ui.text.TextStyle r10 = r0.$titleTextStyle
            androidx.compose.foundation.layout.Arrangement r11 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical r11 = r11.getCenter()
            r12 = r11
            androidx.compose.foundation.layout.Arrangement$Vertical r12 = (androidx.compose.foundation.layout.Arrangement.Vertical) r12
            boolean r11 = r0.$centeredTitle
            if (r11 == 0) goto L9a
            androidx.compose.foundation.layout.Arrangement r11 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical r11 = r11.getCenter()
            androidx.compose.foundation.layout.Arrangement$Horizontal r11 = (androidx.compose.foundation.layout.Arrangement.Horizontal) r11
            goto La0
        L9a:
            androidx.compose.foundation.layout.Arrangement r11 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Horizontal r11 = r11.getStart()
        La0:
            r18 = r11
            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> r11 = r0.$navigationIcon
            r16 = r11
            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> r11 = r0.$actionsRow
            r17 = r11
            r19 = 113246208(0x6c00000, float:7.2222373E-35)
            r20 = 3126(0xc36, float:4.38E-42)
            r11 = 1065353216(0x3f800000, float:1.0)
            r14 = 0
            r15 = 0
            r13 = r18
            r18 = r22
            androidx.compose.material3.AppBarKt.m1456access$TopAppBarLayoutkXwM9vE(r1, r2, r3, r5, r7, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto Lc2
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lc2:
            return
    }
}
