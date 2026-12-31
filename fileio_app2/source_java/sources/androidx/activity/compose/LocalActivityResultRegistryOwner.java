package androidx.activity.compose;
/* compiled from: ActivityResultRegistry.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0019\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\n2\u0006\u0010\u000b\u001a\u00020\u0005H\u0086\u0004R\u0016\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u00058G¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Landroidx/activity/compose/LocalActivityResultRegistryOwner;", "", "()V", "LocalComposition", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/activity/result/ActivityResultRegistryOwner;", "current", "getCurrent", "(Landroidx/compose/runtime/Composer;I)Landroidx/activity/result/ActivityResultRegistryOwner;", "provides", "Landroidx/compose/runtime/ProvidedValue;", "registryOwner", "activity-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LocalActivityResultRegistryOwner {
    public static final int $stable = 0;
    public static final androidx.activity.compose.LocalActivityResultRegistryOwner INSTANCE = null;
    private static final androidx.compose.runtime.ProvidableCompositionLocal<androidx.activity.result.ActivityResultRegistryOwner> LocalComposition = null;

    static {
            androidx.activity.compose.LocalActivityResultRegistryOwner r0 = new androidx.activity.compose.LocalActivityResultRegistryOwner
            r0.<init>()
            androidx.activity.compose.LocalActivityResultRegistryOwner.INSTANCE = r0
            androidx.activity.compose.LocalActivityResultRegistryOwner$LocalComposition$1 r0 = androidx.activity.compose.LocalActivityResultRegistryOwner$LocalComposition$1.INSTANCE
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r1 = 1
            r2 = 0
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.runtime.CompositionLocalKt.compositionLocalOf$default(r2, r0, r1, r2)
            androidx.activity.compose.LocalActivityResultRegistryOwner.LocalComposition = r0
            return
    }

    private LocalActivityResultRegistryOwner() {
            r0 = this;
            r0.<init>()
            return
    }

    public final androidx.activity.result.ActivityResultRegistryOwner getCurrent(androidx.compose.runtime.Composer r3, int r4) {
            r2 = this;
            r4 = 1418020823(0x548547d7, float:4.5794874E12)
            r3.startReplaceableGroup(r4)
            java.lang.String r4 = "C47@1947L7,*48@2022L7:ActivityResultRegistry.kt#q1dkbc"
            androidx.compose.runtime.ComposerKt.sourceInformation(r3, r4)
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.activity.result.ActivityResultRegistryOwner> r4 = androidx.activity.compose.LocalActivityResultRegistryOwner.LocalComposition
            androidx.compose.runtime.CompositionLocal r4 = (androidx.compose.runtime.CompositionLocal) r4
            r0 = 103361330(0x6292b32, float:3.1817102E-35)
            java.lang.String r1 = "C:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r1)
            java.lang.Object r4 = r3.consume(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.activity.result.ActivityResultRegistryOwner r4 = (androidx.activity.result.ActivityResultRegistryOwner) r4
            if (r4 != 0) goto L47
            androidx.compose.runtime.ProvidableCompositionLocal r4 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalContext()
            androidx.compose.runtime.CompositionLocal r4 = (androidx.compose.runtime.CompositionLocal) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r1)
            java.lang.Object r4 = r3.consume(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            android.content.Context r4 = (android.content.Context) r4
        L34:
            boolean r0 = r4 instanceof android.content.ContextWrapper
            if (r0 == 0) goto L44
            boolean r0 = r4 instanceof androidx.activity.result.ActivityResultRegistryOwner
            if (r0 == 0) goto L3d
            goto L45
        L3d:
            android.content.ContextWrapper r4 = (android.content.ContextWrapper) r4
            android.content.Context r4 = r4.getBaseContext()
            goto L34
        L44:
            r4 = 0
        L45:
            androidx.activity.result.ActivityResultRegistryOwner r4 = (androidx.activity.result.ActivityResultRegistryOwner) r4
        L47:
            r3.endReplaceableGroup()
            return r4
    }

    public final androidx.compose.runtime.ProvidedValue<androidx.activity.result.ActivityResultRegistryOwner> provides(androidx.activity.result.ActivityResultRegistryOwner r2) {
            r1 = this;
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.activity.result.ActivityResultRegistryOwner> r0 = androidx.activity.compose.LocalActivityResultRegistryOwner.LocalComposition
            androidx.compose.runtime.ProvidedValue r2 = r0.provides(r2)
            return r2
    }
}
