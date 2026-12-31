package androidx.compose.ui.platform;
/* compiled from: AndroidCompositionLocals.android.kt */
@kotlin.Metadata(d1 = {"\u0000d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u001a(\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0011\u0010\u001d\u001a\r\u0012\u0004\u0012\u00020\u001a0\u001e¢\u0006\u0002\b\u001fH\u0001¢\u0006\u0002\u0010 \u001a\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0002\u001a\u001f\u0010%\u001a\u00020\t2\u0006\u0010&\u001a\u00020\u00062\b\u0010'\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0002\u0010(\u001a\u0015\u0010)\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\u0006H\u0003¢\u0006\u0002\u0010*\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0004\"\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0004\" \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00018FX\u0087\u0004¢\u0006\f\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004\"\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0004\"\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0004\"\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0004¨\u0006+²\u0006\n\u0010'\u001a\u00020\u0002X\u008a\u008e\u0002"}, d2 = {"LocalConfiguration", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroid/content/res/Configuration;", "getLocalConfiguration", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "LocalContext", "Landroid/content/Context;", "getLocalContext", "LocalImageVectorCache", "Landroidx/compose/ui/res/ImageVectorCache;", "getLocalImageVectorCache", "LocalLifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "getLocalLifecycleOwner$annotations", "()V", "getLocalLifecycleOwner", "LocalResourceIdCache", "Landroidx/compose/ui/res/ResourceIdCache;", "getLocalResourceIdCache", "LocalSavedStateRegistryOwner", "Landroidx/savedstate/SavedStateRegistryOwner;", "getLocalSavedStateRegistryOwner", "LocalView", "Landroid/view/View;", "getLocalView", "ProvideAndroidCompositionLocals", "", "owner", "Landroidx/compose/ui/platform/AndroidComposeView;", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/ui/platform/AndroidComposeView;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "noLocalProvidedFor", "", "name", "", "obtainImageVectorCache", "context", "configuration", "(Landroid/content/Context;Landroid/content/res/Configuration;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/res/ImageVectorCache;", "obtainResourceIdCache", "(Landroid/content/Context;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/res/ResourceIdCache;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidCompositionLocals_androidKt {
    private static final androidx.compose.runtime.ProvidableCompositionLocal<android.content.res.Configuration> LocalConfiguration = null;
    private static final androidx.compose.runtime.ProvidableCompositionLocal<android.content.Context> LocalContext = null;
    private static final androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.res.ImageVectorCache> LocalImageVectorCache = null;
    private static final androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.res.ResourceIdCache> LocalResourceIdCache = null;
    private static final androidx.compose.runtime.ProvidableCompositionLocal<androidx.savedstate.SavedStateRegistryOwner> LocalSavedStateRegistryOwner = null;
    private static final androidx.compose.runtime.ProvidableCompositionLocal<android.view.View> LocalView = null;

    static {
            androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$LocalConfiguration$1 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$LocalConfiguration$1.INSTANCE
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r1 = 1
            r2 = 0
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.runtime.CompositionLocalKt.compositionLocalOf$default(r2, r0, r1, r2)
            androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.LocalConfiguration = r0
            androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$LocalContext$1 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$LocalContext$1.INSTANCE
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.runtime.CompositionLocalKt.staticCompositionLocalOf(r0)
            androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.LocalContext = r0
            androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$LocalImageVectorCache$1 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$LocalImageVectorCache$1.INSTANCE
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.runtime.CompositionLocalKt.staticCompositionLocalOf(r0)
            androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.LocalImageVectorCache = r0
            androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$LocalResourceIdCache$1 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$LocalResourceIdCache$1.INSTANCE
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.runtime.CompositionLocalKt.staticCompositionLocalOf(r0)
            androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.LocalResourceIdCache = r0
            androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$LocalSavedStateRegistryOwner$1 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$LocalSavedStateRegistryOwner$1.INSTANCE
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.runtime.CompositionLocalKt.staticCompositionLocalOf(r0)
            androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.LocalSavedStateRegistryOwner = r0
            androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$LocalView$1 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$LocalView$1.INSTANCE
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.runtime.CompositionLocalKt.staticCompositionLocalOf(r0)
            androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.LocalView = r0
            return
    }

    public static final void ProvideAndroidCompositionLocals(androidx.compose.ui.platform.AndroidComposeView r16, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r17, androidx.compose.runtime.Composer r18, int r19) {
            r0 = r16
            r1 = r17
            r2 = r19
            r3 = 1396852028(0x5342453c, float:8.343852E11)
            r4 = r18
            androidx.compose.runtime.Composer r4 = r4.startRestartGroup(r3)
            java.lang.String r5 = "C(ProvideAndroidCompositionLocals)P(1)96@3347L87,100@3476L37,102@3536L39,107@3776L102,110@3906L81,110@3883L104,116@4016L46,117@4089L30,119@4191L7,130@4811L151,120@4236L726:AndroidCompositionLocals.android.kt#itgzvw"
            androidx.compose.runtime.ComposerKt.sourceInformation(r4, r5)
            r5 = r2 & 6
            r7 = 2
            if (r5 != 0) goto L24
            boolean r5 = r4.changedInstance(r0)
            if (r5 == 0) goto L21
            r5 = 4
            goto L22
        L21:
            r5 = r7
        L22:
            r5 = r5 | r2
            goto L25
        L24:
            r5 = r2
        L25:
            r8 = r2 & 48
            if (r8 != 0) goto L35
            boolean r8 = r4.changedInstance(r1)
            if (r8 == 0) goto L32
            r8 = 32
            goto L34
        L32:
            r8 = 16
        L34:
            r5 = r5 | r8
        L35:
            r8 = r5 & 19
            r9 = 18
            if (r8 != r9) goto L47
            boolean r8 = r4.getSkipping()
            if (r8 != 0) goto L42
            goto L47
        L42:
            r4.skipToGroupEnd()
            goto L1da
        L47:
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L53
            r8 = -1
            java.lang.String r9 = "androidx.compose.ui.platform.ProvideAndroidCompositionLocals (AndroidCompositionLocals.android.kt:91)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r5, r8, r9)
        L53:
            android.content.Context r3 = r16.getContext()
            r5 = -1970600807(0xffffffff8a8b0499, float:-1.3386943E-32)
            java.lang.String r8 = "CC(remember):AndroidCompositionLocals.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r5, r8)
            java.lang.Object r5 = r4.rememberedValue()
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r5 != r9) goto L80
            android.content.res.Configuration r5 = new android.content.res.Configuration
            android.content.res.Resources r9 = r3.getResources()
            android.content.res.Configuration r9 = r9.getConfiguration()
            r5.<init>(r9)
            r9 = 0
            androidx.compose.runtime.MutableState r5 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r5, r9, r7, r9)
            r4.updateRememberedValue(r5)
        L80:
            androidx.compose.runtime.MutableState r5 = (androidx.compose.runtime.MutableState) r5
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            r9 = -1970596729(0xffffffff8a8b1487, float:-1.3392935E-32)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r9, r8)
            java.lang.Object r9 = r4.rememberedValue()
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r9 != r10) goto La1
            androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$1$1 r9 = new androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$1$1
            r9.<init>(r5)
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            r4.updateRememberedValue(r9)
        La1:
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            r0.setConfigurationChangeObserver(r9)
            r9 = -1970594807(0xffffffff8a8b1c09, float:-1.3395759E-32)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r9, r8)
            java.lang.Object r9 = r4.rememberedValue()
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r9 != r10) goto Lc3
            androidx.compose.ui.platform.AndroidUriHandler r9 = new androidx.compose.ui.platform.AndroidUriHandler
            r9.<init>(r3)
            r4.updateRememberedValue(r9)
        Lc3:
            androidx.compose.ui.platform.AndroidUriHandler r9 = (androidx.compose.ui.platform.AndroidUriHandler) r9
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            androidx.compose.ui.platform.AndroidComposeView$ViewTreeOwners r10 = r16.getViewTreeOwners()
            if (r10 == 0) goto L1eb
            r11 = -1970587064(0xffffffff8a8b3a48, float:-1.3407136E-32)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r11, r8)
            java.lang.Object r11 = r4.rememberedValue()
            androidx.compose.runtime.Composer$Companion r12 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r12 = r12.getEmpty()
            if (r11 != r12) goto Lee
            r11 = r0
            android.view.View r11 = (android.view.View) r11
            androidx.savedstate.SavedStateRegistryOwner r12 = r10.getSavedStateRegistryOwner()
            androidx.compose.ui.platform.DisposableSaveableStateRegistry r11 = androidx.compose.ui.platform.DisposableSaveableStateRegistry_androidKt.DisposableSaveableStateRegistry(r11, r12)
            r4.updateRememberedValue(r11)
        Lee:
            androidx.compose.ui.platform.DisposableSaveableStateRegistry r11 = (androidx.compose.ui.platform.DisposableSaveableStateRegistry) r11
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            r13 = -1970582925(0xffffffff8a8b4a73, float:-1.3413218E-32)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r13, r8)
            boolean r8 = r4.changedInstance(r11)
            java.lang.Object r13 = r4.rememberedValue()
            if (r8 != 0) goto L10d
            androidx.compose.runtime.Composer$Companion r8 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r8 = r8.getEmpty()
            if (r13 != r8) goto L118
        L10d:
            androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$2$1 r8 = new androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$2$1
            r8.<init>(r11)
            r13 = r8
            kotlin.jvm.functions.Function1 r13 = (kotlin.jvm.functions.Function1) r13
            r4.updateRememberedValue(r13)
        L118:
            kotlin.jvm.functions.Function1 r13 = (kotlin.jvm.functions.Function1) r13
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            r8 = 6
            androidx.compose.runtime.EffectsKt.DisposableEffect(r12, r13, r4, r8)
            android.content.res.Configuration r12 = ProvideAndroidCompositionLocals$lambda$1(r5)
            r13 = 0
            androidx.compose.ui.res.ImageVectorCache r12 = obtainImageVectorCache(r3, r12, r4, r13)
            androidx.compose.ui.res.ResourceIdCache r14 = obtainResourceIdCache(r3, r4, r13)
            androidx.compose.runtime.CompositionLocal r15 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalScrollCaptureInProgress()
            r8 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r6 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r8, r6)
            java.lang.Object r6 = r4.consume(r15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            boolean r8 = r16.getScrollCaptureInProgress$ui_release()
            r6 = r6 | r8
            r8 = 9
            androidx.compose.runtime.ProvidedValue[] r8 = new androidx.compose.runtime.ProvidedValue[r8]
            androidx.compose.runtime.ProvidableCompositionLocal<android.content.res.Configuration> r15 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.LocalConfiguration
            android.content.res.Configuration r5 = ProvideAndroidCompositionLocals$lambda$1(r5)
            androidx.compose.runtime.ProvidedValue r5 = r15.provides(r5)
            r8[r13] = r5
            androidx.compose.runtime.ProvidableCompositionLocal<android.content.Context> r5 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.LocalContext
            androidx.compose.runtime.ProvidedValue r3 = r5.provides(r3)
            r5 = 1
            r8[r5] = r3
            androidx.compose.runtime.ProvidableCompositionLocal r3 = androidx.lifecycle.compose.LocalLifecycleOwnerKt.getLocalLifecycleOwner()
            androidx.lifecycle.LifecycleOwner r13 = r10.getLifecycleOwner()
            androidx.compose.runtime.ProvidedValue r3 = r3.provides(r13)
            r8[r7] = r3
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.savedstate.SavedStateRegistryOwner> r3 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.LocalSavedStateRegistryOwner
            androidx.savedstate.SavedStateRegistryOwner r7 = r10.getSavedStateRegistryOwner()
            androidx.compose.runtime.ProvidedValue r3 = r3.provides(r7)
            r7 = 3
            r8[r7] = r3
            androidx.compose.runtime.ProvidableCompositionLocal r3 = androidx.compose.runtime.saveable.SaveableStateRegistryKt.getLocalSaveableStateRegistry()
            androidx.compose.runtime.ProvidedValue r3 = r3.provides(r11)
            r7 = 4
            r8[r7] = r3
            androidx.compose.runtime.ProvidableCompositionLocal<android.view.View> r3 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.LocalView
            android.view.View r7 = r16.getView()
            androidx.compose.runtime.ProvidedValue r3 = r3.provides(r7)
            r7 = 5
            r8[r7] = r3
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.res.ImageVectorCache> r3 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.LocalImageVectorCache
            androidx.compose.runtime.ProvidedValue r3 = r3.provides(r12)
            r7 = 6
            r8[r7] = r3
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.res.ResourceIdCache> r3 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.LocalResourceIdCache
            androidx.compose.runtime.ProvidedValue r3 = r3.provides(r14)
            r7 = 7
            r8[r7] = r3
            androidx.compose.runtime.ProvidableCompositionLocal r3 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalProvidableScrollCaptureInProgress()
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            androidx.compose.runtime.ProvidedValue r3 = r3.provides(r6)
            r6 = 8
            r8[r6] = r3
            androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$3 r3 = new androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$3
            r3.<init>(r0, r9, r1)
            r6 = 54
            r7 = 1471621628(0x57b729fc, float:4.027819E14)
            androidx.compose.runtime.internal.ComposableLambda r3 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r7, r5, r3, r4, r6)
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            int r5 = androidx.compose.runtime.ProvidedValue.$stable
            r5 = r5 | 48
            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(r8, r3, r4, r5)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L1da
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1da:
            androidx.compose.runtime.ScopeUpdateScope r3 = r4.endRestartGroup()
            if (r3 == 0) goto L1ea
            androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$4 r4 = new androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$4
            r4.<init>(r0, r1, r2)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r3.updateScope(r4)
        L1ea:
            return
        L1eb:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Called when the ViewTreeOwnersAvailability is not yet in Available state"
            r0.<init>(r1)
            throw r0
    }

    private static final android.content.res.Configuration ProvideAndroidCompositionLocals$lambda$1(androidx.compose.runtime.MutableState<android.content.res.Configuration> r0) {
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            android.content.res.Configuration r0 = (android.content.res.Configuration) r0
            return r0
    }

    private static final void ProvideAndroidCompositionLocals$lambda$2(androidx.compose.runtime.MutableState<android.content.res.Configuration> r0, android.content.res.Configuration r1) {
            r0.setValue(r1)
            return
    }

    public static final /* synthetic */ void access$ProvideAndroidCompositionLocals$lambda$2(androidx.compose.runtime.MutableState r0, android.content.res.Configuration r1) {
            ProvideAndroidCompositionLocals$lambda$2(r0, r1)
            return
    }

    public static final /* synthetic */ java.lang.Void access$noLocalProvidedFor(java.lang.String r0) {
            java.lang.Void r0 = noLocalProvidedFor(r0)
            return r0
    }

    public static final androidx.compose.runtime.ProvidableCompositionLocal<android.content.res.Configuration> getLocalConfiguration() {
            androidx.compose.runtime.ProvidableCompositionLocal<android.content.res.Configuration> r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.LocalConfiguration
            return r0
    }

    public static final androidx.compose.runtime.ProvidableCompositionLocal<android.content.Context> getLocalContext() {
            androidx.compose.runtime.ProvidableCompositionLocal<android.content.Context> r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.LocalContext
            return r0
    }

    public static final androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.res.ImageVectorCache> getLocalImageVectorCache() {
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.res.ImageVectorCache> r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.LocalImageVectorCache
            return r0
    }

    public static final androidx.compose.runtime.ProvidableCompositionLocal<androidx.lifecycle.LifecycleOwner> getLocalLifecycleOwner() {
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.lifecycle.compose.LocalLifecycleOwnerKt.getLocalLifecycleOwner()
            return r0
    }

    @kotlin.Deprecated(message = "Moved to lifecycle-runtime-compose library in androidx.lifecycle.compose package.", replaceWith = @kotlin.ReplaceWith(expression = "androidx.lifecycle.compose.LocalLifecycleOwner", imports = {}))
    public static /* synthetic */ void getLocalLifecycleOwner$annotations() {
            return
    }

    public static final androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.res.ResourceIdCache> getLocalResourceIdCache() {
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.res.ResourceIdCache> r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.LocalResourceIdCache
            return r0
    }

    public static final androidx.compose.runtime.ProvidableCompositionLocal<androidx.savedstate.SavedStateRegistryOwner> getLocalSavedStateRegistryOwner() {
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.savedstate.SavedStateRegistryOwner> r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.LocalSavedStateRegistryOwner
            return r0
    }

    public static final androidx.compose.runtime.ProvidableCompositionLocal<android.view.View> getLocalView() {
            androidx.compose.runtime.ProvidableCompositionLocal<android.view.View> r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.LocalView
            return r0
    }

    private static final java.lang.Void noLocalProvidedFor(java.lang.String r3) {
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "CompositionLocal "
            r1.<init>(r2)
            java.lang.StringBuilder r3 = r1.append(r3)
            java.lang.String r1 = " not present"
            java.lang.StringBuilder r3 = r3.append(r1)
            java.lang.String r3 = r3.toString()
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }

    private static final androidx.compose.ui.res.ImageVectorCache obtainImageVectorCache(android.content.Context r3, android.content.res.Configuration r4, androidx.compose.runtime.Composer r5, int r6) {
            java.lang.String r0 = "C(obtainImageVectorCache)P(1)173@5952L31,174@6030L88,177@6139L557,194@6736L189,194@6701L224:AndroidCompositionLocals.android.kt#itgzvw"
            r1 = -485908294(0xffffffffe309a0ba, float:-2.5387855E21)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.ui.platform.obtainImageVectorCache (AndroidCompositionLocals.android.kt:172)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r6, r0, r2)
        L14:
            r6 = 674256202(0x2830554a, float:9.788457E-15)
            java.lang.String r0 = "CC(remember):AndroidCompositionLocals.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r6, r0)
            java.lang.Object r6 = r5.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r6 != r1) goto L30
            androidx.compose.ui.res.ImageVectorCache r6 = new androidx.compose.ui.res.ImageVectorCache
            r6.<init>()
            r5.updateRememberedValue(r6)
        L30:
            androidx.compose.ui.res.ImageVectorCache r6 = (androidx.compose.ui.res.ImageVectorCache) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            r1 = 674258755(0x28305f43, float:9.790619E-15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r1, r0)
            java.lang.Object r1 = r5.rememberedValue()
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r1 != r2) goto L54
            android.content.res.Configuration r1 = new android.content.res.Configuration
            r1.<init>()
            if (r4 == 0) goto L51
            r1.setTo(r4)
        L51:
            r5.updateRememberedValue(r1)
        L54:
            android.content.res.Configuration r1 = (android.content.res.Configuration) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            r4 = 674262712(0x28306eb8, float:9.793971E-15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r4, r0)
            java.lang.Object r4 = r5.rememberedValue()
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r4 != r2) goto L73
            androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1 r4 = new androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1
            r4.<init>(r1, r6)
            r5.updateRememberedValue(r4)
        L73:
            androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1 r4 = (androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$obtainImageVectorCache$callbacks$1$1) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            r1 = 674281448(0x2830b7e8, float:9.809841E-15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r1, r0)
            boolean r0 = r5.changedInstance(r3)
            java.lang.Object r1 = r5.rememberedValue()
            if (r0 != 0) goto L90
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L9b
        L90:
            androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$obtainImageVectorCache$1$1 r0 = new androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$obtainImageVectorCache$1$1
            r0.<init>(r3, r4)
            r1 = r0
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r5.updateRememberedValue(r1)
        L9b:
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            r3 = 0
            androidx.compose.runtime.EffectsKt.DisposableEffect(r6, r1, r5, r3)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto Lad
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lad:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            return r6
    }

    private static final androidx.compose.ui.res.ResourceIdCache obtainResourceIdCache(android.content.Context r3, androidx.compose.runtime.Composer r4, int r5) {
            java.lang.String r0 = "C(obtainResourceIdCache)142@5083L30,143@5134L398,158@5571L189,158@5537L223:AndroidCompositionLocals.android.kt#itgzvw"
            r1 = -1348507246(0xffffffffaf9f6992, float:-2.8996944E-10)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.ui.platform.obtainResourceIdCache (AndroidCompositionLocals.android.kt:141)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            r5 = 1144662288(0x443a2910, float:744.6416)
            java.lang.String r0 = "CC(remember):AndroidCompositionLocals.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r5, r0)
            java.lang.Object r5 = r4.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r5 != r1) goto L30
            androidx.compose.ui.res.ResourceIdCache r5 = new androidx.compose.ui.res.ResourceIdCache
            r5.<init>()
            r4.updateRememberedValue(r5)
        L30:
            androidx.compose.ui.res.ResourceIdCache r5 = (androidx.compose.ui.res.ResourceIdCache) r5
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            r1 = 1144664288(0x443a30e0, float:744.7637)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            java.lang.Object r1 = r4.rememberedValue()
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r1 != r2) goto L4f
            androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$obtainResourceIdCache$callbacks$1$1 r1 = new androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$obtainResourceIdCache$callbacks$1$1
            r1.<init>(r5)
            r4.updateRememberedValue(r1)
        L4f:
            androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$obtainResourceIdCache$callbacks$1$1 r1 = (androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$obtainResourceIdCache$callbacks$1$1) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            r2 = 1144678063(0x443a66af, float:745.60443)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r2, r0)
            boolean r0 = r4.changedInstance(r3)
            java.lang.Object r2 = r4.rememberedValue()
            if (r0 != 0) goto L6c
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r2 != r0) goto L77
        L6c:
            androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$obtainResourceIdCache$1$1 r0 = new androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$obtainResourceIdCache$1$1
            r0.<init>(r3, r1)
            r2 = r0
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r4.updateRememberedValue(r2)
        L77:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            r3 = 0
            androidx.compose.runtime.EffectsKt.DisposableEffect(r5, r2, r4, r3)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L89
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L89:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }
}
