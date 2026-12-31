package androidx.lifecycle.compose;
/* compiled from: DropUnlessLifecycle.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a+\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0006\u001a+\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0006\u001a3\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0003¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"dropUnlessResumed", "Lkotlin/Function0;", "", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "block", "(Landroidx/lifecycle/LifecycleOwner;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)Lkotlin/jvm/functions/Function0;", "dropUnlessStarted", "dropUnlessStateIsAtLeast", "state", "Landroidx/lifecycle/Lifecycle$State;", "(Landroidx/lifecycle/Lifecycle$State;Landroidx/lifecycle/LifecycleOwner;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)Lkotlin/jvm/functions/Function0;", "lifecycle-runtime-compose_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class DropUnlessLifecycleKt {
    public static final kotlin.jvm.functions.Function0<kotlin.Unit> dropUnlessResumed(androidx.lifecycle.LifecycleOwner r7, kotlin.jvm.functions.Function0<kotlin.Unit> r8, androidx.compose.runtime.Composer r9, int r10, int r11) {
            r0 = 1331131589(0x4f5774c5, float:3.614754E9)
            r9.startReplaceableGroup(r0)
            java.lang.String r1 = "C(dropUnlessResumed)P(1)104@4047L7,106@4095L62:DropUnlessLifecycle.kt#2vxrgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r9, r1)
            r11 = r11 & 1
            if (r11 == 0) goto L26
            androidx.compose.runtime.ProvidableCompositionLocal r7 = androidx.lifecycle.compose.LocalLifecycleOwnerKt.getLocalLifecycleOwner()
            androidx.compose.runtime.CompositionLocal r7 = (androidx.compose.runtime.CompositionLocal) r7
            r11 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r1 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r11, r1)
            java.lang.Object r7 = r9.consume(r7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            androidx.lifecycle.LifecycleOwner r7 = (androidx.lifecycle.LifecycleOwner) r7
        L26:
            r2 = r7
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L33
            r7 = -1
            java.lang.String r11 = "androidx.lifecycle.compose.dropUnlessResumed (DropUnlessLifecycle.kt:106)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r10, r7, r11)
        L33:
            androidx.lifecycle.Lifecycle$State r1 = androidx.lifecycle.Lifecycle.State.RESUMED
            int r7 = r10 << 3
            r10 = r7 & 112(0x70, float:1.57E-43)
            r10 = r10 | 6
            r7 = r7 & 896(0x380, float:1.256E-42)
            r5 = r10 | r7
            r6 = 0
            r3 = r8
            r4 = r9
            kotlin.jvm.functions.Function0 r7 = dropUnlessStateIsAtLeast(r1, r2, r3, r4, r5, r6)
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L4f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L4f:
            r9.endReplaceableGroup()
            return r7
    }

    public static final kotlin.jvm.functions.Function0<kotlin.Unit> dropUnlessStarted(androidx.lifecycle.LifecycleOwner r7, kotlin.jvm.functions.Function0<kotlin.Unit> r8, androidx.compose.runtime.Composer r9, int r10, int r11) {
            r0 = 1207869935(0x47fea1ef, float:130371.87)
            r9.startReplaceableGroup(r0)
            java.lang.String r1 = "C(dropUnlessStarted)P(1)80@3057L7,82@3105L62:DropUnlessLifecycle.kt#2vxrgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r9, r1)
            r11 = r11 & 1
            if (r11 == 0) goto L26
            androidx.compose.runtime.ProvidableCompositionLocal r7 = androidx.lifecycle.compose.LocalLifecycleOwnerKt.getLocalLifecycleOwner()
            androidx.compose.runtime.CompositionLocal r7 = (androidx.compose.runtime.CompositionLocal) r7
            r11 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r1 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r11, r1)
            java.lang.Object r7 = r9.consume(r7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            androidx.lifecycle.LifecycleOwner r7 = (androidx.lifecycle.LifecycleOwner) r7
        L26:
            r2 = r7
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L33
            r7 = -1
            java.lang.String r11 = "androidx.lifecycle.compose.dropUnlessStarted (DropUnlessLifecycle.kt:82)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r10, r7, r11)
        L33:
            androidx.lifecycle.Lifecycle$State r1 = androidx.lifecycle.Lifecycle.State.STARTED
            int r7 = r10 << 3
            r10 = r7 & 112(0x70, float:1.57E-43)
            r10 = r10 | 6
            r7 = r7 & 896(0x380, float:1.256E-42)
            r5 = r10 | r7
            r6 = 0
            r3 = r8
            r4 = r9
            kotlin.jvm.functions.Function0 r7 = dropUnlessStateIsAtLeast(r1, r2, r3, r4, r5, r6)
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L4f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L4f:
            r9.endReplaceableGroup()
            return r7
    }

    private static final kotlin.jvm.functions.Function0<kotlin.Unit> dropUnlessStateIsAtLeast(androidx.lifecycle.Lifecycle.State r4, androidx.lifecycle.LifecycleOwner r5, kotlin.jvm.functions.Function0<kotlin.Unit> r6, androidx.compose.runtime.Composer r7, int r8, int r9) {
            r0 = -2057956404(0xffffffff855613cc, float:-1.0065868E-35)
            r7.startReplaceableGroup(r0)
            java.lang.String r1 = "C(dropUnlessStateIsAtLeast)P(2,1)48@1927L7,56@2225L107:DropUnlessLifecycle.kt#2vxrgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r7, r1)
            r9 = r9 & 2
            if (r9 == 0) goto L26
            androidx.compose.runtime.ProvidableCompositionLocal r5 = androidx.lifecycle.compose.LocalLifecycleOwnerKt.getLocalLifecycleOwner()
            androidx.compose.runtime.CompositionLocal r5 = (androidx.compose.runtime.CompositionLocal) r5
            r9 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r1 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r9, r1)
            java.lang.Object r5 = r7.consume(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            androidx.lifecycle.LifecycleOwner r5 = (androidx.lifecycle.LifecycleOwner) r5
        L26:
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L32
            r9 = -1
            java.lang.String r1 = "androidx.lifecycle.compose.dropUnlessStateIsAtLeast (DropUnlessLifecycle.kt:50)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r8, r9, r1)
        L32:
            androidx.lifecycle.Lifecycle$State r9 = androidx.lifecycle.Lifecycle.State.DESTROYED
            if (r4 == r9) goto L9c
            r9 = 565432844(0x21b3d20c, float:1.2185111E-18)
            r7.startReplaceableGroup(r9)
            java.lang.String r9 = "CC(remember):DropUnlessLifecycle.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r7, r9)
            boolean r9 = r7.changedInstance(r5)
            r0 = r8 & 14
            r0 = r0 ^ 6
            r1 = 0
            r2 = 1
            r3 = 4
            if (r0 <= r3) goto L54
            boolean r0 = r7.changed(r4)
            if (r0 != 0) goto L58
        L54:
            r0 = r8 & 6
            if (r0 != r3) goto L5a
        L58:
            r0 = r2
            goto L5b
        L5a:
            r0 = r1
        L5b:
            r9 = r9 | r0
            r0 = r8 & 896(0x380, float:1.256E-42)
            r0 = r0 ^ 384(0x180, float:5.38E-43)
            r3 = 256(0x100, float:3.59E-43)
            if (r0 <= r3) goto L6a
            boolean r0 = r7.changed(r6)
            if (r0 != 0) goto L6e
        L6a:
            r8 = r8 & 384(0x180, float:5.38E-43)
            if (r8 != r3) goto L6f
        L6e:
            r1 = r2
        L6f:
            r8 = r9 | r1
            java.lang.Object r9 = r7.rememberedValue()
            if (r8 != 0) goto L7f
            androidx.compose.runtime.Composer$Companion r8 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r8 = r8.getEmpty()
            if (r9 != r8) goto L8a
        L7f:
            androidx.lifecycle.compose.DropUnlessLifecycleKt$dropUnlessStateIsAtLeast$2$1 r8 = new androidx.lifecycle.compose.DropUnlessLifecycleKt$dropUnlessStateIsAtLeast$2$1
            r8.<init>(r5, r4, r6)
            r9 = r8
            kotlin.jvm.functions.Function0 r9 = (kotlin.jvm.functions.Function0) r9
            r7.updateRememberedValue(r9)
        L8a:
            kotlin.jvm.functions.Function0 r9 = (kotlin.jvm.functions.Function0) r9
            r7.endReplaceableGroup()
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L98
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L98:
            r7.endReplaceableGroup()
            return r9
        L9c:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Target state is not allowed to be `Lifecycle.State.DESTROYED` because Compose disposes of the composition before `Lifecycle.Event.ON_DESTROY` observers are invoked."
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
    }
}
