package androidx.activity.compose;
/* compiled from: BackHandler.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0019\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\n2\u0006\u0010\u000b\u001a\u00020\u0005H\u0086\u0004R\u0016\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u00058G¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Landroidx/activity/compose/LocalOnBackPressedDispatcherOwner;", "", "()V", "LocalOnBackPressedDispatcherOwner", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/activity/OnBackPressedDispatcherOwner;", "current", "getCurrent", "(Landroidx/compose/runtime/Composer;I)Landroidx/activity/OnBackPressedDispatcherOwner;", "provides", "Landroidx/compose/runtime/ProvidedValue;", "dispatcherOwner", "activity-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LocalOnBackPressedDispatcherOwner {
    public static final int $stable = 0;
    public static final androidx.activity.compose.LocalOnBackPressedDispatcherOwner INSTANCE = null;
    private static final androidx.compose.runtime.ProvidableCompositionLocal<androidx.activity.OnBackPressedDispatcherOwner> LocalOnBackPressedDispatcherOwner = null;

    static {
            androidx.activity.compose.LocalOnBackPressedDispatcherOwner r0 = new androidx.activity.compose.LocalOnBackPressedDispatcherOwner
            r0.<init>()
            androidx.activity.compose.LocalOnBackPressedDispatcherOwner.INSTANCE = r0
            androidx.activity.compose.LocalOnBackPressedDispatcherOwner$LocalOnBackPressedDispatcherOwner$1 r0 = androidx.activity.compose.LocalOnBackPressedDispatcherOwner$LocalOnBackPressedDispatcherOwner$1.INSTANCE
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r1 = 1
            r2 = 0
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.runtime.CompositionLocalKt.compositionLocalOf$default(r2, r0, r1, r2)
            androidx.activity.compose.LocalOnBackPressedDispatcherOwner.LocalOnBackPressedDispatcherOwner = r0
            return
    }

    private LocalOnBackPressedDispatcherOwner() {
            r0 = this;
            r0.<init>()
            return
    }

    public final androidx.activity.OnBackPressedDispatcherOwner getCurrent(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            r5 = -2068013981(0xffffffff84bc9c63, float:-4.4342206E-36)
            r4.startReplaceableGroup(r5)
            java.lang.String r5 = "C50@2094L7,*52@2246L7:BackHandler.kt#q1dkbc"
            androidx.compose.runtime.ComposerKt.sourceInformation(r4, r5)
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.activity.OnBackPressedDispatcherOwner> r5 = androidx.activity.compose.LocalOnBackPressedDispatcherOwner.LocalOnBackPressedDispatcherOwner
            androidx.compose.runtime.CompositionLocal r5 = (androidx.compose.runtime.CompositionLocal) r5
            r0 = 103361330(0x6292b32, float:3.1817102E-35)
            java.lang.String r1 = "C:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r0, r1)
            java.lang.Object r5 = r4.consume(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            androidx.activity.OnBackPressedDispatcherOwner r5 = (androidx.activity.OnBackPressedDispatcherOwner) r5
            r2 = 1680121597(0x64249efd, float:1.2146889E22)
            r4.startReplaceableGroup(r2)
            java.lang.String r2 = "51@2127L7"
            androidx.compose.runtime.ComposerKt.sourceInformation(r4, r2)
            if (r5 != 0) goto L43
            androidx.compose.runtime.ProvidableCompositionLocal r5 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalView()
            androidx.compose.runtime.CompositionLocal r5 = (androidx.compose.runtime.CompositionLocal) r5
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r0, r1)
            java.lang.Object r5 = r4.consume(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            android.view.View r5 = (android.view.View) r5
            androidx.activity.OnBackPressedDispatcherOwner r5 = androidx.activity.ViewTreeOnBackPressedDispatcherOwner.get(r5)
        L43:
            r4.endReplaceableGroup()
            if (r5 != 0) goto L6d
            androidx.compose.runtime.ProvidableCompositionLocal r5 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalContext()
            androidx.compose.runtime.CompositionLocal r5 = (androidx.compose.runtime.CompositionLocal) r5
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r0, r1)
            java.lang.Object r5 = r4.consume(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            android.content.Context r5 = (android.content.Context) r5
        L5a:
            boolean r0 = r5 instanceof android.content.ContextWrapper
            if (r0 == 0) goto L6a
            boolean r0 = r5 instanceof androidx.activity.OnBackPressedDispatcherOwner
            if (r0 == 0) goto L63
            goto L6b
        L63:
            android.content.ContextWrapper r5 = (android.content.ContextWrapper) r5
            android.content.Context r5 = r5.getBaseContext()
            goto L5a
        L6a:
            r5 = 0
        L6b:
            androidx.activity.OnBackPressedDispatcherOwner r5 = (androidx.activity.OnBackPressedDispatcherOwner) r5
        L6d:
            r4.endReplaceableGroup()
            return r5
    }

    public final androidx.compose.runtime.ProvidedValue<androidx.activity.OnBackPressedDispatcherOwner> provides(androidx.activity.OnBackPressedDispatcherOwner r2) {
            r1 = this;
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.activity.OnBackPressedDispatcherOwner> r0 = androidx.activity.compose.LocalOnBackPressedDispatcherOwner.LocalOnBackPressedDispatcherOwner
            androidx.compose.runtime.ProvidedValue r2 = r0.provides(r2)
            return r2
    }
}
