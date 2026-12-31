package androidx.compose.foundation.lazy.layout;
/* compiled from: LazyLayoutItemContentFactory.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a>\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005H\u0003ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\r"}, d2 = {"SkippableItem", "", "itemProvider", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemProvider;", "saveableStateHolder", "Landroidx/compose/foundation/lazy/layout/StableValue;", "Landroidx/compose/runtime/saveable/SaveableStateHolder;", "index", "", "key", "", "SkippableItem-JVlU9Rs", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutItemProvider;Ljava/lang/Object;ILjava/lang/Object;Landroidx/compose/runtime/Composer;I)V", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyLayoutItemContentFactoryKt {
    /* renamed from: SkippableItem-JVlU9Rs  reason: not valid java name */
    private static final void m849SkippableItemJVlU9Rs(androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider r7, java.lang.Object r8, int r9, java.lang.Object r10, androidx.compose.runtime.Composer r11, int r12) {
            r0 = 1439843069(0x55d242fd, float:2.8898144E13)
            androidx.compose.runtime.Composer r11 = r11.startRestartGroup(r0)
            java.lang.String r1 = "C(SkippableItem)P(1,3:c#foundation.lazy.layout.StableValue!,2:c#foundation.lazy.layout.StableValue)134@4769L51,134@4736L84:LazyLayoutItemContentFactory.kt#wow0x6"
            androidx.compose.runtime.ComposerKt.sourceInformation(r11, r1)
            r1 = r12 & 6
            if (r1 != 0) goto L1b
            boolean r1 = r11.changed(r7)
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
            boolean r2 = r11.changed(r9)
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
            boolean r2 = r11.changed(r10)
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
            if (r2 != r3) goto L5d
            boolean r2 = r11.getSkipping()
            if (r2 != 0) goto L59
            goto L5d
        L59:
            r11.skipToGroupEnd()
            goto L8b
        L5d:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L69
            r2 = -1
            java.lang.String r3 = "androidx.compose.foundation.lazy.layout.SkippableItem (LazyLayoutItemContentFactory.kt:133)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L69:
            r0 = r8
            androidx.compose.runtime.saveable.SaveableStateHolder r0 = (androidx.compose.runtime.saveable.SaveableStateHolder) r0
            androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactoryKt$SkippableItem$1 r1 = new androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactoryKt$SkippableItem$1
            r1.<init>(r7, r9, r10)
            r2 = 54
            r3 = 980966366(0x3a785bde, float:9.4741385E-4)
            r4 = 1
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r3, r4, r1, r11, r2)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r2 = 48
            r0.SaveableStateProvider(r10, r1, r11, r2)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L8b
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L8b:
            androidx.compose.runtime.ScopeUpdateScope r11 = r11.endRestartGroup()
            if (r11 == 0) goto La1
            androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactoryKt$SkippableItem$2 r6 = new androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactoryKt$SkippableItem$2
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5)
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r11.updateScope(r6)
        La1:
            return
    }

    /* renamed from: access$SkippableItem-JVlU9Rs  reason: not valid java name */
    public static final /* synthetic */ void m850access$SkippableItemJVlU9Rs(androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider r0, java.lang.Object r1, int r2, java.lang.Object r3, androidx.compose.runtime.Composer r4, int r5) {
            m849SkippableItemJVlU9Rs(r0, r1, r2, r3, r4, r5)
            return
    }
}
