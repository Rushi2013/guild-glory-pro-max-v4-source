package androidx.compose.foundation.lazy.layout;
/* compiled from: LazyLayoutPinnableItem.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a:\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0011\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u00010\t¢\u0006\u0002\b\nH\u0007¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"LazyLayoutPinnableItem", "", "key", "", "index", "", "pinnedItemList", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/Object;ILandroidx/compose/foundation/lazy/layout/LazyLayoutPinnedItemList;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyLayoutPinnableItemKt {
    public static final void LazyLayoutPinnableItem(java.lang.Object r7, int r8, androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList r9, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r10, androidx.compose.runtime.Composer r11, int r12) {
            r0 = -2079116560(0xffffffff841332f0, float:-1.7303156E-36)
            androidx.compose.runtime.Composer r11 = r11.startRestartGroup(r0)
            java.lang.String r1 = "C(LazyLayoutPinnableItem)P(2,1,3)53@2119L77,55@2294L7,56@2337L43,56@2306L74,57@2385L103:LazyLayoutPinnableItem.kt#wow0x6"
            androidx.compose.runtime.ComposerKt.sourceInformation(r11, r1)
            r1 = r12 & 6
            if (r1 != 0) goto L1b
            boolean r1 = r11.changedInstance(r7)
            if (r1 == 0) goto L18
            r1 = 4
            goto L19
        L18:
            r1 = 2
        L19:
            r1 = r1 | r12
            goto L1c
        L1b:
            r1 = r12
        L1c:
            r2 = r12 & 48
            if (r2 != 0) goto L2c
            boolean r2 = r11.changed(r8)
            if (r2 == 0) goto L29
            r2 = 32
            goto L2b
        L29:
            r2 = 16
        L2b:
            r1 = r1 | r2
        L2c:
            r2 = r12 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L3c
            boolean r2 = r11.changedInstance(r9)
            if (r2 == 0) goto L39
            r2 = 256(0x100, float:3.59E-43)
            goto L3b
        L39:
            r2 = 128(0x80, float:1.8E-43)
        L3b:
            r1 = r1 | r2
        L3c:
            r2 = r12 & 3072(0xc00, float:4.305E-42)
            if (r2 != 0) goto L4c
            boolean r2 = r11.changedInstance(r10)
            if (r2 == 0) goto L49
            r2 = 2048(0x800, float:2.87E-42)
            goto L4b
        L49:
            r2 = 1024(0x400, float:1.435E-42)
        L4b:
            r1 = r1 | r2
        L4c:
            r2 = r1 & 1171(0x493, float:1.641E-42)
            r3 = 1170(0x492, float:1.64E-42)
            if (r2 != r3) goto L5e
            boolean r2 = r11.getSkipping()
            if (r2 != 0) goto L59
            goto L5e
        L59:
            r11.skipToGroupEnd()
            goto Lfa
        L5e:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L6a
            r2 = -1
            java.lang.String r3 = "androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItem (LazyLayoutPinnableItem.kt:52)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L6a:
            r0 = -752868363(0xffffffffd32023f5, float:-6.87798E11)
            java.lang.String r2 = "CC(remember):LazyLayoutPinnableItem.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r0, r2)
            boolean r0 = r11.changed(r7)
            boolean r3 = r11.changed(r9)
            r0 = r0 | r3
            java.lang.Object r3 = r11.rememberedValue()
            if (r0 != 0) goto L89
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r3 != r0) goto L91
        L89:
            androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItem r3 = new androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItem
            r3.<init>(r7, r9)
            r11.updateRememberedValue(r3)
        L91:
            androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItem r3 = (androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItem) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            r3.setIndex(r8)
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.layout.PinnableContainerKt.getLocalPinnableContainer()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            r4 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r5 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r4, r5)
            java.lang.Object r0 = r11.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.ui.layout.PinnableContainer r0 = (androidx.compose.ui.layout.PinnableContainer) r0
            r3.setParentPinnableContainer(r0)
            r0 = -752861421(0xffffffffd3203f13, float:-6.88253E11)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r0, r2)
            boolean r0 = r11.changed(r3)
            java.lang.Object r2 = r11.rememberedValue()
            if (r0 != 0) goto Lcb
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r2 != r0) goto Ld6
        Lcb:
            androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItemKt$LazyLayoutPinnableItem$1$1 r0 = new androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItemKt$LazyLayoutPinnableItem$1$1
            r0.<init>(r3)
            r2 = r0
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r11.updateRememberedValue(r2)
        Ld6:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            r0 = 0
            androidx.compose.runtime.EffectsKt.DisposableEffect(r3, r2, r11, r0)
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.layout.PinnableContainerKt.getLocalPinnableContainer()
            androidx.compose.runtime.ProvidedValue r0 = r0.provides(r3)
            int r2 = androidx.compose.runtime.ProvidedValue.$stable
            int r1 = r1 >> 6
            r1 = r1 & 112(0x70, float:1.57E-43)
            r1 = r1 | r2
            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(r0, r10, r11, r1)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lfa
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lfa:
            androidx.compose.runtime.ScopeUpdateScope r11 = r11.endRestartGroup()
            if (r11 == 0) goto L110
            androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItemKt$LazyLayoutPinnableItem$2 r6 = new androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItemKt$LazyLayoutPinnableItem$2
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5)
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r11.updateScope(r6)
        L110:
            return
    }
}
