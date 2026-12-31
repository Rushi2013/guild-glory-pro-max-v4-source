package androidx.compose.material3;
/* compiled from: TabRow.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "Landroidx/compose/ui/Modifier;", "invoke", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class TabRowDefaults$tabIndicatorOffset$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3<androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, java.lang.Integer, androidx.compose.ui.Modifier> {
    final /* synthetic */ androidx.compose.material3.TabPosition $currentTabPosition;

    TabRowDefaults$tabIndicatorOffset$2(androidx.compose.material3.TabPosition r1) {
            r0 = this;
            r0.$currentTabPosition = r1
            r1 = 3
            r0.<init>(r1)
            return
    }

    public static final /* synthetic */ float access$invoke$lambda$1(androidx.compose.runtime.State r0) {
            float r0 = invoke$lambda$1(r0)
            return r0
    }

    private static final float invoke$lambda$0(androidx.compose.runtime.State<androidx.compose.ui.unit.Dp> r0) {
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.unit.Dp r0 = (androidx.compose.ui.unit.Dp) r0
            float r0 = r0.m6313unboximpl()
            return r0
    }

    private static final float invoke$lambda$1(androidx.compose.runtime.State<androidx.compose.ui.unit.Dp> r0) {
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.unit.Dp r0 = (androidx.compose.ui.unit.Dp) r0
            float r0 = r0.m6313unboximpl()
            return r0
    }

    public final androidx.compose.ui.Modifier invoke(androidx.compose.ui.Modifier r9, androidx.compose.runtime.Composer r10, int r11) {
            r8 = this;
            r0 = -1541271084(0xffffffffa42211d4, float:-3.514325E-17)
            r10.startReplaceGroup(r0)
            java.lang.String r1 = "C1266@53909L151,1271@54112L150,1277@54370L53:TabRow.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r1)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L17
            r1 = -1
            java.lang.String r2 = "androidx.compose.material3.TabRowDefaults.tabIndicatorOffset.<anonymous> (TabRow.kt:1265)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r11, r1, r2)
        L17:
            androidx.compose.material3.TabPosition r11 = r8.$currentTabPosition
            float r0 = r11.m2265getWidthD9Ej5fM()
            androidx.compose.animation.core.AnimationSpec r1 = androidx.compose.material3.TabRowKt.access$getTabRowIndicatorSpec$p()
            r5 = 0
            r6 = 12
            r2 = 0
            r3 = 0
            r4 = r10
            androidx.compose.runtime.State r11 = androidx.compose.animation.core.AnimateAsStateKt.m128animateDpAsStateAjpBEmI(r0, r1, r2, r3, r4, r5, r6)
            androidx.compose.material3.TabPosition r0 = r8.$currentTabPosition
            float r1 = r0.m2263getLeftD9Ej5fM()
            androidx.compose.animation.core.AnimationSpec r2 = androidx.compose.material3.TabRowKt.access$getTabRowIndicatorSpec$p()
            r6 = 0
            r7 = 12
            r4 = 0
            r5 = r10
            androidx.compose.runtime.State r0 = androidx.compose.animation.core.AnimateAsStateKt.m128animateDpAsStateAjpBEmI(r1, r2, r3, r4, r5, r6, r7)
            r1 = 0
            r2 = 1
            androidx.compose.ui.Modifier r9 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r9, r1, r2, r3)
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r1 = r1.getBottomStart()
            r2 = 0
            r4 = 2
            androidx.compose.ui.Modifier r9 = androidx.compose.foundation.layout.SizeKt.wrapContentSize$default(r9, r1, r2, r4, r3)
            r1 = -1825077707(0xffffffff93378635, float:-2.3164016E-27)
            java.lang.String r2 = "CC(remember):TabRow.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r1, r2)
            boolean r1 = r10.changed(r0)
            java.lang.Object r2 = r10.rememberedValue()
            if (r1 != 0) goto L6a
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto L75
        L6a:
            androidx.compose.material3.TabRowDefaults$tabIndicatorOffset$2$1$1 r1 = new androidx.compose.material3.TabRowDefaults$tabIndicatorOffset$2$1$1
            r1.<init>(r0)
            r2 = r1
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r10.updateRememberedValue(r2)
        L75:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            androidx.compose.ui.Modifier r9 = androidx.compose.foundation.layout.OffsetKt.offset(r9, r2)
            float r11 = invoke$lambda$0(r11)
            androidx.compose.ui.Modifier r9 = androidx.compose.foundation.layout.SizeKt.m731width3ABfNKs(r9, r11)
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L8f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L8f:
            r10.endReplaceGroup()
            return r9
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ androidx.compose.ui.Modifier invoke(androidx.compose.ui.Modifier r1, androidx.compose.runtime.Composer r2, java.lang.Integer r3) {
            r0 = this;
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            androidx.compose.runtime.Composer r2 = (androidx.compose.runtime.Composer) r2
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            androidx.compose.ui.Modifier r1 = r0.invoke(r1, r2, r3)
            return r1
    }
}
