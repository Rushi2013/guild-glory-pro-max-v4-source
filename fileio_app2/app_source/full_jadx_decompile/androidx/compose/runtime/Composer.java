package androidx.compose.runtime;
/* compiled from: Composer.kt */
@kotlin.Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\u0010\f\n\u0002\u0010\u0006\n\u0002\u0010\u0007\n\u0002\u0010\t\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \u0087\u00012\u00020\u0001:\u0002\u0087\u0001J@\u00105\u001a\u000206\"\u0004\b\u0000\u00107\"\u0004\b\u0001\u001082\u0006\u00109\u001a\u0002H72\u001d\u0010:\u001a\u0019\u0012\u0004\u0012\u0002H8\u0012\u0004\u0012\u0002H7\u0012\u0004\u0012\u0002060;¢\u0006\u0002\b<H'¢\u0006\u0002\u0010=J\b\u0010>\u001a\u00020?H'J\u0012\u0010@\u001a\u00020\"2\b\u00109\u001a\u0004\u0018\u00010\u0001H'J\u0010\u0010@\u001a\u00020\"2\u0006\u00109\u001a\u00020\"H\u0017J\u0010\u0010@\u001a\u00020\"2\u0006\u00109\u001a\u00020AH\u0017J\u0010\u0010@\u001a\u00020\"2\u0006\u00109\u001a\u00020BH\u0017J\u0010\u0010@\u001a\u00020\"2\u0006\u00109\u001a\u00020CH\u0017J\u0010\u0010@\u001a\u00020\"2\u0006\u00109\u001a\u00020DH\u0017J\u0010\u0010@\u001a\u00020\"2\u0006\u00109\u001a\u00020\u0016H\u0017J\u0010\u0010@\u001a\u00020\"2\u0006\u00109\u001a\u00020EH\u0017J\u0010\u0010@\u001a\u00020\"2\u0006\u00109\u001a\u00020FH\u0017J\u0012\u0010G\u001a\u00020\"2\b\u00109\u001a\u0004\u0018\u00010\u0001H\u0017J\b\u0010H\u001a\u000206H&J!\u0010I\u001a\u0002H8\"\u0004\b\u0000\u001082\f\u0010J\u001a\b\u0012\u0004\u0012\u0002H80KH'¢\u0006\u0002\u0010LJ\u001c\u0010M\u001a\u000206\"\u0004\b\u0000\u001082\f\u0010N\u001a\b\u0012\u0004\u0012\u0002H80OH'J\u0010\u0010P\u001a\u0002062\u0006\u0010@\u001a\u00020\"H'J\b\u0010Q\u001a\u000206H'J\b\u0010R\u001a\u000206H'J\b\u0010S\u001a\u000206H'J\b\u0010T\u001a\u000206H'J\b\u0010U\u001a\u000206H'J\b\u0010V\u001a\u000206H'J\b\u0010W\u001a\u000206H'J\b\u0010X\u001a\u000206H'J\b\u0010Y\u001a\u000206H'J\b\u0010Z\u001a\u000206H'J\n\u0010[\u001a\u0004\u0018\u00010\\H'J\b\u0010]\u001a\u000206H'J\u0010\u0010^\u001a\u0002062\u0006\u0010_\u001a\u00020\u0016H'J\u001e\u0010`\u001a\u0002062\n\u00109\u001a\u0006\u0012\u0002\b\u00030a2\b\u0010b\u001a\u0004\u0018\u00010\u0001H'J$\u0010c\u001a\u0002062\u001a\u0010d\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020g\u0012\u0006\u0012\u0004\u0018\u00010g0f0eH'J\u001c\u0010h\u001a\u00020\u00012\b\u0010i\u001a\u0004\u0018\u00010\u00012\b\u0010j\u001a\u0004\u0018\u00010\u0001H'J\u0016\u0010k\u001a\u0002062\f\u0010l\u001a\b\u0012\u0004\u0012\u0002060OH'J\u0010\u0010m\u001a\u0002062\u0006\u0010n\u001a\u00020*H'J\n\u0010o\u001a\u0004\u0018\u00010\u0001H'J\b\u0010p\u001a\u000206H'J\b\u0010q\u001a\u000206H'J\u0010\u0010r\u001a\u0002062\u0006\u0010r\u001a\u00020sH&J\b\u0010t\u001a\u000206H&J\u0018\u0010u\u001a\u0002062\u0006\u0010J\u001a\u00020\u00162\u0006\u0010r\u001a\u00020sH&J\b\u0010v\u001a\u000206H'J\u001a\u0010w\u001a\u0002062\u0006\u0010J\u001a\u00020\u00162\b\u0010x\u001a\u0004\u0018\u00010\u0001H'J\b\u0010y\u001a\u000206H'J\u0014\u0010z\u001a\u0002062\n\u00109\u001a\u0006\u0012\u0002\b\u00030{H'J!\u0010|\u001a\u0002062\u0012\u0010}\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030{0~H'¢\u0006\u0002\u0010\u007fJ\u0011\u0010\u0080\u0001\u001a\u0002062\u0006\u0010J\u001a\u00020\u0016H'J\u0011\u0010\u0081\u0001\u001a\u0002062\u0006\u0010J\u001a\u00020\u0016H'J\u0011\u0010\u0082\u0001\u001a\u00020\u00002\u0006\u0010J\u001a\u00020\u0016H'J\u001b\u0010\u0083\u0001\u001a\u0002062\u0006\u0010J\u001a\u00020\u00162\b\u0010x\u001a\u0004\u0018\u00010\u0001H'J\t\u0010\u0084\u0001\u001a\u000206H'J\u0013\u0010\u0085\u0001\u001a\u0002062\b\u00109\u001a\u0004\u0018\u00010\u0001H'J\t\u0010\u0086\u0001\u001a\u000206H'R\u001e\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00038&X§\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\t8gX§\u0004¢\u0006\f\u0012\u0004\b\n\u0010\u0005\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000e8gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0012\u0010\u0011\u001a\u00020\u0012X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u00168&X§\u0004¢\u0006\f\u0012\u0004\b\u0017\u0010\u0005\u001a\u0004\b\u0018\u0010\u0019R\u0012\u0010\u001a\u001a\u00020\u001bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u00168&X§\u0004¢\u0006\f\u0012\u0004\b\u001f\u0010\u0005\u001a\u0004\b \u0010\u0019R\u001a\u0010!\u001a\u00020\"8&X§\u0004¢\u0006\f\u0012\u0004\b#\u0010\u0005\u001a\u0004\b$\u0010%R\u001a\u0010&\u001a\u00020\"8&X§\u0004¢\u0006\f\u0012\u0004\b'\u0010\u0005\u001a\u0004\b(\u0010%R\u001c\u0010)\u001a\u0004\u0018\u00010*8&X§\u0004¢\u0006\f\u0012\u0004\b+\u0010\u0005\u001a\u0004\b,\u0010-R\u001c\u0010.\u001a\u0004\u0018\u00010\u00018&X§\u0004¢\u0006\f\u0012\u0004\b/\u0010\u0005\u001a\u0004\b0\u00101R\u001a\u00102\u001a\u00020\"8&X§\u0004¢\u0006\f\u0012\u0004\b3\u0010\u0005\u001a\u0004\b4\u0010%\u0082\u0001\u0002\u0088\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0089\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/runtime/Composer;", "", "applier", "Landroidx/compose/runtime/Applier;", "getApplier$annotations", "()V", "getApplier", "()Landroidx/compose/runtime/Applier;", "applyCoroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getApplyCoroutineContext$annotations", "getApplyCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "composition", "Landroidx/compose/runtime/ControlledComposition;", "getComposition", "()Landroidx/compose/runtime/ControlledComposition;", "compositionData", "Landroidx/compose/runtime/tooling/CompositionData;", "getCompositionData", "()Landroidx/compose/runtime/tooling/CompositionData;", "compoundKeyHash", "", "getCompoundKeyHash$annotations", "getCompoundKeyHash", "()I", "currentCompositionLocalMap", "Landroidx/compose/runtime/CompositionLocalMap;", "getCurrentCompositionLocalMap", "()Landroidx/compose/runtime/CompositionLocalMap;", "currentMarker", "getCurrentMarker$annotations", "getCurrentMarker", "defaultsInvalid", "", "getDefaultsInvalid$annotations", "getDefaultsInvalid", "()Z", "inserting", "getInserting$annotations", "getInserting", "recomposeScope", "Landroidx/compose/runtime/RecomposeScope;", "getRecomposeScope$annotations", "getRecomposeScope", "()Landroidx/compose/runtime/RecomposeScope;", "recomposeScopeIdentity", "getRecomposeScopeIdentity$annotations", "getRecomposeScopeIdentity", "()Ljava/lang/Object;", "skipping", "getSkipping$annotations", "getSkipping", "apply", "", "V", "T", "value", "block", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "buildContext", "Landroidx/compose/runtime/CompositionContext;", "changed", "", "", "", "", "", "", "changedInstance", "collectParameterInformation", "consume", "key", "Landroidx/compose/runtime/CompositionLocal;", "(Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;", "createNode", "factory", "Lkotlin/Function0;", "deactivateToEndGroup", "disableReusing", "disableSourceInformation", "enableReusing", "endDefaults", "endMovableGroup", "endNode", "endProvider", "endProviders", "endReplaceGroup", "endReplaceableGroup", "endRestartGroup", "Landroidx/compose/runtime/ScopeUpdateScope;", "endReusableGroup", "endToMarker", "marker", "insertMovableContent", "Landroidx/compose/runtime/MovableContent;", "parameter", "insertMovableContentReferences", "references", "", "Lkotlin/Pair;", "Landroidx/compose/runtime/MovableContentStateReference;", "joinKey", "left", "right", "recordSideEffect", "effect", "recordUsed", "scope", "rememberedValue", "skipCurrentGroup", "skipToGroupEnd", "sourceInformation", "", "sourceInformationMarkerEnd", "sourceInformationMarkerStart", "startDefaults", "startMovableGroup", "dataKey", "startNode", "startProvider", "Landroidx/compose/runtime/ProvidedValue;", "startProviders", "values", "", "([Landroidx/compose/runtime/ProvidedValue;)V", "startReplaceGroup", "startReplaceableGroup", "startRestartGroup", "startReusableGroup", "startReusableNode", "updateRememberedValue", "useNode", "Companion", "Landroidx/compose/runtime/ComposerImpl;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface Composer {
    public static final androidx.compose.runtime.Composer.Companion Companion = null;

    /* compiled from: Composer.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u0011\u0010\u0003\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005¨\u0006\n"}, d2 = {"Landroidx/compose/runtime/Composer$Companion;", "", "()V", "Empty", "getEmpty", "()Ljava/lang/Object;", "setTracer", "", "tracer", "Landroidx/compose/runtime/CompositionTracer;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        static final /* synthetic */ androidx.compose.runtime.Composer.Companion $$INSTANCE = null;
        private static final java.lang.Object Empty = null;

        static {
                androidx.compose.runtime.Composer$Companion r0 = new androidx.compose.runtime.Composer$Companion
                r0.<init>()
                androidx.compose.runtime.Composer.Companion.$$INSTANCE = r0
                androidx.compose.runtime.Composer$Companion$Empty$1 r0 = new androidx.compose.runtime.Composer$Companion$Empty$1
                r0.<init>()
                androidx.compose.runtime.Composer.Companion.Empty = r0
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public final java.lang.Object getEmpty() {
                r1 = this;
                java.lang.Object r0 = androidx.compose.runtime.Composer.Companion.Empty
                return r0
        }

        public final void setTracer(androidx.compose.runtime.CompositionTracer r1) {
                r0 = this;
                androidx.compose.runtime.ComposerKt.access$setCompositionTracer$p(r1)
                return
        }
    }

    static {
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion.$$INSTANCE
            androidx.compose.runtime.Composer.Companion = r0
            return
    }

    @androidx.compose.runtime.ComposeCompilerApi
    static /* synthetic */ void getApplier$annotations() {
            return
    }

    static /* synthetic */ void getApplyCoroutineContext$annotations() {
            return
    }

    static /* synthetic */ void getCompoundKeyHash$annotations() {
            return
    }

    @androidx.compose.runtime.ComposeCompilerApi
    static /* synthetic */ void getCurrentMarker$annotations() {
            return
    }

    @androidx.compose.runtime.ComposeCompilerApi
    static /* synthetic */ void getDefaultsInvalid$annotations() {
            return
    }

    @androidx.compose.runtime.ComposeCompilerApi
    static /* synthetic */ void getInserting$annotations() {
            return
    }

    static /* synthetic */ void getRecomposeScope$annotations() {
            return
    }

    @androidx.compose.runtime.ComposeCompilerApi
    static /* synthetic */ void getRecomposeScopeIdentity$annotations() {
            return
    }

    @androidx.compose.runtime.ComposeCompilerApi
    static /* synthetic */ void getSkipping$annotations() {
            return
    }

    @androidx.compose.runtime.ComposeCompilerApi
    <V, T> void apply(V r1, kotlin.jvm.functions.Function2<? super T, ? super V, kotlin.Unit> r2);

    androidx.compose.runtime.CompositionContext buildContext();

    @androidx.compose.runtime.ComposeCompilerApi
    default boolean changed(byte r1) {
            r0 = this;
            boolean r1 = r0.changed(r1)
            return r1
    }

    @androidx.compose.runtime.ComposeCompilerApi
    default boolean changed(char r1) {
            r0 = this;
            boolean r1 = r0.changed(r1)
            return r1
    }

    @androidx.compose.runtime.ComposeCompilerApi
    default boolean changed(double r1) {
            r0 = this;
            boolean r1 = r0.changed(r1)
            return r1
    }

    @androidx.compose.runtime.ComposeCompilerApi
    default boolean changed(float r1) {
            r0 = this;
            boolean r1 = r0.changed(r1)
            return r1
    }

    @androidx.compose.runtime.ComposeCompilerApi
    default boolean changed(int r1) {
            r0 = this;
            boolean r1 = r0.changed(r1)
            return r1
    }

    @androidx.compose.runtime.ComposeCompilerApi
    default boolean changed(long r1) {
            r0 = this;
            boolean r1 = r0.changed(r1)
            return r1
    }

    @androidx.compose.runtime.ComposeCompilerApi
    boolean changed(java.lang.Object r1);

    @androidx.compose.runtime.ComposeCompilerApi
    default boolean changed(short r1) {
            r0 = this;
            boolean r1 = r0.changed(r1)
            return r1
    }

    @androidx.compose.runtime.ComposeCompilerApi
    default boolean changed(boolean r1) {
            r0 = this;
            boolean r1 = r0.changed(r1)
            return r1
    }

    @androidx.compose.runtime.ComposeCompilerApi
    default boolean changedInstance(java.lang.Object r1) {
            r0 = this;
            boolean r1 = r0.changed(r1)
            return r1
    }

    void collectParameterInformation();

    <T> T consume(androidx.compose.runtime.CompositionLocal<T> r1);

    @androidx.compose.runtime.ComposeCompilerApi
    <T> void createNode(kotlin.jvm.functions.Function0<? extends T> r1);

    @androidx.compose.runtime.ComposeCompilerApi
    void deactivateToEndGroup(boolean r1);

    @androidx.compose.runtime.ComposeCompilerApi
    void disableReusing();

    void disableSourceInformation();

    @androidx.compose.runtime.ComposeCompilerApi
    void enableReusing();

    @androidx.compose.runtime.ComposeCompilerApi
    void endDefaults();

    @androidx.compose.runtime.ComposeCompilerApi
    void endMovableGroup();

    @androidx.compose.runtime.ComposeCompilerApi
    void endNode();

    void endProvider();

    void endProviders();

    @androidx.compose.runtime.ComposeCompilerApi
    void endReplaceGroup();

    @androidx.compose.runtime.ComposeCompilerApi
    void endReplaceableGroup();

    @androidx.compose.runtime.ComposeCompilerApi
    androidx.compose.runtime.ScopeUpdateScope endRestartGroup();

    @androidx.compose.runtime.ComposeCompilerApi
    void endReusableGroup();

    @androidx.compose.runtime.ComposeCompilerApi
    void endToMarker(int r1);

    androidx.compose.runtime.Applier<?> getApplier();

    kotlin.coroutines.CoroutineContext getApplyCoroutineContext();

    androidx.compose.runtime.ControlledComposition getComposition();

    androidx.compose.runtime.tooling.CompositionData getCompositionData();

    int getCompoundKeyHash();

    androidx.compose.runtime.CompositionLocalMap getCurrentCompositionLocalMap();

    int getCurrentMarker();

    boolean getDefaultsInvalid();

    boolean getInserting();

    androidx.compose.runtime.RecomposeScope getRecomposeScope();

    java.lang.Object getRecomposeScopeIdentity();

    boolean getSkipping();

    void insertMovableContent(androidx.compose.runtime.MovableContent<?> r1, java.lang.Object r2);

    void insertMovableContentReferences(java.util.List<kotlin.Pair<androidx.compose.runtime.MovableContentStateReference, androidx.compose.runtime.MovableContentStateReference>> r1);

    @androidx.compose.runtime.ComposeCompilerApi
    java.lang.Object joinKey(java.lang.Object r1, java.lang.Object r2);

    void recordSideEffect(kotlin.jvm.functions.Function0<kotlin.Unit> r1);

    void recordUsed(androidx.compose.runtime.RecomposeScope r1);

    @androidx.compose.runtime.ComposeCompilerApi
    java.lang.Object rememberedValue();

    @androidx.compose.runtime.ComposeCompilerApi
    void skipCurrentGroup();

    @androidx.compose.runtime.ComposeCompilerApi
    void skipToGroupEnd();

    void sourceInformation(java.lang.String r1);

    void sourceInformationMarkerEnd();

    void sourceInformationMarkerStart(int r1, java.lang.String r2);

    @androidx.compose.runtime.ComposeCompilerApi
    void startDefaults();

    @androidx.compose.runtime.ComposeCompilerApi
    void startMovableGroup(int r1, java.lang.Object r2);

    @androidx.compose.runtime.ComposeCompilerApi
    void startNode();

    void startProvider(androidx.compose.runtime.ProvidedValue<?> r1);

    void startProviders(androidx.compose.runtime.ProvidedValue<?>[] r1);

    @androidx.compose.runtime.ComposeCompilerApi
    void startReplaceGroup(int r1);

    @androidx.compose.runtime.ComposeCompilerApi
    void startReplaceableGroup(int r1);

    @androidx.compose.runtime.ComposeCompilerApi
    androidx.compose.runtime.Composer startRestartGroup(int r1);

    @androidx.compose.runtime.ComposeCompilerApi
    void startReusableGroup(int r1, java.lang.Object r2);

    @androidx.compose.runtime.ComposeCompilerApi
    void startReusableNode();

    @androidx.compose.runtime.ComposeCompilerApi
    void updateRememberedValue(java.lang.Object r1);

    @androidx.compose.runtime.ComposeCompilerApi
    void useNode();
}
