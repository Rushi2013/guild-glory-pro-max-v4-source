package androidx.compose.ui.contentcapture;
/* compiled from: AndroidContentCaptureManager.android.kt */
@kotlin.Metadata(d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0002~\u007fB\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007¢\u0006\u0002\u0010\tJ\u0010\u0010>\u001a\u00020\u000eH\u0080@¢\u0006\u0004\b?\u0010@J\u001a\u0010A\u001a\u00020\u000e2\u0006\u0010B\u001a\u00020C2\b\u0010D\u001a\u0004\u0018\u00010\u0011H\u0002J\u0010\u0010E\u001a\u00020\u000e2\u0006\u0010B\u001a\u00020CH\u0002J\u0016\u0010F\u001a\u00020\u000e2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002J\b\u0010H\u001a\u00020\u000eH\u0002J\b\u0010I\u001a\u00020\u000eH\u0002J\b\u0010J\u001a\u00020\u000eH\u0002J\u0010\u0010K\u001a\u00020\u000e2\u0006\u0010L\u001a\u000209H\u0002J\r\u0010M\u001a\u00020\u000eH\u0000¢\u0006\u0002\bNJ-\u0010O\u001a\u00020\u000e2\u0006\u0010P\u001a\u00020Q2\u0006\u0010R\u001a\u00020S2\u000e\u0010T\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010V0UH\u0001¢\u0006\u0002\bWJ\r\u0010X\u001a\u00020\u000eH\u0000¢\u0006\u0002\bYJ\u0015\u0010Z\u001a\u00020\u000e2\u0006\u0010L\u001a\u000209H\u0000¢\u0006\u0002\b[J\r\u0010\\\u001a\u00020\u000eH\u0000¢\u0006\u0002\b]J\r\u0010^\u001a\u00020\u000eH\u0000¢\u0006\u0002\b_J\u0010\u0010`\u001a\u00020\u000e2\u0006\u0010a\u001a\u00020bH\u0016J\u0010\u0010c\u001a\u00020\u000e2\u0006\u0010a\u001a\u00020bH\u0016J\u0010\u0010d\u001a\u00020\u000e2\u0006\u0010e\u001a\u00020fH\u0016J\u0010\u0010g\u001a\u00020\u000e2\u0006\u0010e\u001a\u00020fH\u0016J%\u0010h\u001a\u00020\u000e2\u0006\u0010i\u001a\u00020\u00002\u000e\u0010j\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010l0kH\u0001¢\u0006\u0002\bmJ\u0018\u0010n\u001a\u00020\u000e2\u0006\u0010o\u001a\u00020p2\u0006\u0010q\u001a\u000205H\u0002J\u0018\u0010r\u001a\u00020\u000e2\u0006\u0010s\u001a\u00020C2\u0006\u0010t\u001a\u00020uH\u0002J\u0018\u0010v\u001a\u00020\u000e2\u0006\u0010o\u001a\u00020p2\u0006\u0010q\u001a\u000205H\u0002J\b\u0010w\u001a\u00020\u000eH\u0002J\u0010\u0010x\u001a\u00020\u000e2\u0006\u0010y\u001a\u00020pH\u0002J\u0010\u0010z\u001a\u00020\u000e2\u0006\u0010y\u001a\u00020pH\u0002J\b\u0010{\u001a\u00020\u000eH\u0002J\u0010\u0010|\u001a\u00020\u000e2\u0006\u0010y\u001a\u00020pH\u0002J\u000e\u0010}\u001a\u0004\u0018\u00010\u0011*\u00020pH\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0018\u001a\u0004\u0018\u00010\b8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 8@X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u000e\u0010&\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010(\u001a\u00020)X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u001a\u0010,\u001a\u00020\u00158@X\u0080\u0004¢\u0006\f\u0012\u0004\b-\u0010\u001a\u001a\u0004\b.\u0010/R\"\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0014\u00104\u001a\b\u0012\u0004\u0012\u0002050\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000205X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00107\u001a\b\u0012\u0004\u0012\u00020908X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020;X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=¨\u0006\u0080\u0001"}, d2 = {"Landroidx/compose/ui/contentcapture/AndroidContentCaptureManager;", "Landroidx/compose/ui/contentcapture/ContentCaptureManager;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Landroid/view/View$OnAttachStateChangeListener;", "view", "Landroidx/compose/ui/platform/AndroidComposeView;", "onContentCaptureSession", "Lkotlin/Function0;", "Landroidx/compose/ui/platform/coreshims/ContentCaptureSessionCompat;", "(Landroidx/compose/ui/platform/AndroidComposeView;Lkotlin/jvm/functions/Function0;)V", "SendRecurringContentCaptureEventsIntervalMillis", "", "boundsUpdateChannel", "Lkotlinx/coroutines/channels/Channel;", "", "bufferedAppearedNodes", "Landroidx/collection/MutableIntObjectMap;", "Landroidx/compose/ui/platform/coreshims/ViewStructureCompat;", "bufferedDisappearedNodes", "Landroidx/collection/MutableIntSet;", "checkingForSemanticsChanges", "", "contentCaptureChangeChecker", "Ljava/lang/Runnable;", "contentCaptureSession", "getContentCaptureSession$ui_release$annotations", "()V", "getContentCaptureSession$ui_release", "()Landroidx/compose/ui/platform/coreshims/ContentCaptureSessionCompat;", "setContentCaptureSession$ui_release", "(Landroidx/compose/ui/platform/coreshims/ContentCaptureSessionCompat;)V", "currentSemanticsNodes", "Landroidx/collection/IntObjectMap;", "Landroidx/compose/ui/platform/SemanticsNodeWithAdjustedBounds;", "getCurrentSemanticsNodes$ui_release", "()Landroidx/collection/IntObjectMap;", "setCurrentSemanticsNodes$ui_release", "(Landroidx/collection/IntObjectMap;)V", "currentSemanticsNodesInvalidated", "currentSemanticsNodesSnapshotTimestampMillis", "handler", "Landroid/os/Handler;", "getHandler$ui_release", "()Landroid/os/Handler;", "isEnabled", "isEnabled$ui_release$annotations", "isEnabled$ui_release", "()Z", "getOnContentCaptureSession", "()Lkotlin/jvm/functions/Function0;", "setOnContentCaptureSession", "(Lkotlin/jvm/functions/Function0;)V", "previousSemanticsNodes", "Landroidx/compose/ui/platform/SemanticsNodeCopy;", "previousSemanticsRoot", "subtreeChangedLayoutNodes", "Landroidx/collection/ArraySet;", "Landroidx/compose/ui/node/LayoutNode;", "translateStatus", "Landroidx/compose/ui/contentcapture/AndroidContentCaptureManager$TranslateStatus;", "getView", "()Landroidx/compose/ui/platform/AndroidComposeView;", "boundsUpdatesEventLoop", "boundsUpdatesEventLoop$ui_release", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bufferContentCaptureViewAppeared", "virtualId", "", "viewStructure", "bufferContentCaptureViewDisappeared", "checkForContentCapturePropertyChanges", "newSemanticsNodes", "clearTranslatedText", "hideTranslatedText", "notifyContentCaptureChanges", "notifySubtreeStateChangeIfNeeded", "layoutNode", "onClearTranslation", "onClearTranslation$ui_release", "onCreateVirtualViewTranslationRequests", "virtualIds", "", "supportedFormats", "", "requestsCollector", "Ljava/util/function/Consumer;", "Landroid/view/translation/ViewTranslationRequest;", "onCreateVirtualViewTranslationRequests$ui_release", "onHideTranslation", "onHideTranslation$ui_release", "onLayoutChange", "onLayoutChange$ui_release", "onSemanticsChange", "onSemanticsChange$ui_release", "onShowTranslation", "onShowTranslation$ui_release", "onStart", "owner", "Landroidx/lifecycle/LifecycleOwner;", "onStop", "onViewAttachedToWindow", "v", "Landroid/view/View;", "onViewDetachedFromWindow", "onVirtualViewTranslationResponses", "contentCaptureManager", "response", "Landroid/util/LongSparseArray;", "Landroid/view/translation/ViewTranslationResponse;", "onVirtualViewTranslationResponses$ui_release", "sendContentCaptureStructureChangeEvents", "newNode", "Landroidx/compose/ui/semantics/SemanticsNode;", "oldNode", "sendContentCaptureTextUpdateEvent", "id", "newText", "", "sendSemanticsStructureChangeEvents", "showTranslatedText", "updateBuffersOnAppeared", "node", "updateBuffersOnDisappeared", "updateSemanticsCopy", "updateTranslationOnAppeared", "toViewStructure", "TranslateStatus", "ViewTranslationHelperMethods", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidContentCaptureManager implements androidx.compose.ui.contentcapture.ContentCaptureManager, androidx.lifecycle.DefaultLifecycleObserver, android.view.View.OnAttachStateChangeListener {
    public static final int $stable = 8;
    private long SendRecurringContentCaptureEventsIntervalMillis;
    private final kotlinx.coroutines.channels.Channel<kotlin.Unit> boundsUpdateChannel;
    private final androidx.collection.MutableIntObjectMap<androidx.compose.ui.platform.coreshims.ViewStructureCompat> bufferedAppearedNodes;
    private final androidx.collection.MutableIntSet bufferedDisappearedNodes;
    private boolean checkingForSemanticsChanges;
    private final java.lang.Runnable contentCaptureChangeChecker;
    private androidx.compose.ui.platform.coreshims.ContentCaptureSessionCompat contentCaptureSession;
    private androidx.collection.IntObjectMap<androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds> currentSemanticsNodes;
    private boolean currentSemanticsNodesInvalidated;
    private long currentSemanticsNodesSnapshotTimestampMillis;
    private final android.os.Handler handler;
    private kotlin.jvm.functions.Function0<? extends androidx.compose.ui.platform.coreshims.ContentCaptureSessionCompat> onContentCaptureSession;
    private androidx.collection.MutableIntObjectMap<androidx.compose.ui.platform.SemanticsNodeCopy> previousSemanticsNodes;
    private androidx.compose.ui.platform.SemanticsNodeCopy previousSemanticsRoot;
    private final androidx.collection.ArraySet<androidx.compose.ui.node.LayoutNode> subtreeChangedLayoutNodes;
    private androidx.compose.ui.contentcapture.AndroidContentCaptureManager.TranslateStatus translateStatus;
    private final androidx.compose.ui.platform.AndroidComposeView view;

    /* compiled from: AndroidContentCaptureManager.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/contentcapture/AndroidContentCaptureManager$TranslateStatus;", "", "(Ljava/lang/String;I)V", "SHOW_ORIGINAL", "SHOW_TRANSLATED", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private enum TranslateStatus extends java.lang.Enum<androidx.compose.ui.contentcapture.AndroidContentCaptureManager.TranslateStatus> {
        private static final /* synthetic */ androidx.compose.ui.contentcapture.AndroidContentCaptureManager.TranslateStatus[] $VALUES = null;
        public static final androidx.compose.ui.contentcapture.AndroidContentCaptureManager.TranslateStatus SHOW_ORIGINAL = null;
        public static final androidx.compose.ui.contentcapture.AndroidContentCaptureManager.TranslateStatus SHOW_TRANSLATED = null;

        private static final /* synthetic */ androidx.compose.ui.contentcapture.AndroidContentCaptureManager.TranslateStatus[] $values() {
                androidx.compose.ui.contentcapture.AndroidContentCaptureManager$TranslateStatus r0 = androidx.compose.ui.contentcapture.AndroidContentCaptureManager.TranslateStatus.SHOW_ORIGINAL
                androidx.compose.ui.contentcapture.AndroidContentCaptureManager$TranslateStatus r1 = androidx.compose.ui.contentcapture.AndroidContentCaptureManager.TranslateStatus.SHOW_TRANSLATED
                androidx.compose.ui.contentcapture.AndroidContentCaptureManager$TranslateStatus[] r0 = new androidx.compose.ui.contentcapture.AndroidContentCaptureManager.TranslateStatus[]{r0, r1}
                return r0
        }

        static {
                androidx.compose.ui.contentcapture.AndroidContentCaptureManager$TranslateStatus r0 = new androidx.compose.ui.contentcapture.AndroidContentCaptureManager$TranslateStatus
                java.lang.String r1 = "SHOW_ORIGINAL"
                r2 = 0
                r0.<init>(r1, r2)
                androidx.compose.ui.contentcapture.AndroidContentCaptureManager.TranslateStatus.SHOW_ORIGINAL = r0
                androidx.compose.ui.contentcapture.AndroidContentCaptureManager$TranslateStatus r0 = new androidx.compose.ui.contentcapture.AndroidContentCaptureManager$TranslateStatus
                java.lang.String r1 = "SHOW_TRANSLATED"
                r2 = 1
                r0.<init>(r1, r2)
                androidx.compose.ui.contentcapture.AndroidContentCaptureManager.TranslateStatus.SHOW_TRANSLATED = r0
                androidx.compose.ui.contentcapture.AndroidContentCaptureManager$TranslateStatus[] r0 = $values()
                androidx.compose.ui.contentcapture.AndroidContentCaptureManager.TranslateStatus.$VALUES = r0
                return
        }

        TranslateStatus(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static androidx.compose.ui.contentcapture.AndroidContentCaptureManager.TranslateStatus valueOf(java.lang.String r1) {
                java.lang.Class<androidx.compose.ui.contentcapture.AndroidContentCaptureManager$TranslateStatus> r0 = androidx.compose.ui.contentcapture.AndroidContentCaptureManager.TranslateStatus.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                androidx.compose.ui.contentcapture.AndroidContentCaptureManager$TranslateStatus r1 = (androidx.compose.ui.contentcapture.AndroidContentCaptureManager.TranslateStatus) r1
                return r1
        }

        public static androidx.compose.ui.contentcapture.AndroidContentCaptureManager.TranslateStatus[] values() {
                androidx.compose.ui.contentcapture.AndroidContentCaptureManager$TranslateStatus[] r0 = androidx.compose.ui.contentcapture.AndroidContentCaptureManager.TranslateStatus.$VALUES
                java.lang.Object r0 = r0.clone()
                androidx.compose.ui.contentcapture.AndroidContentCaptureManager$TranslateStatus[] r0 = (androidx.compose.ui.contentcapture.AndroidContentCaptureManager.TranslateStatus[]) r0
                return r0
        }
    }

    /* compiled from: AndroidContentCaptureManager.android.kt */
    @kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bH\u0002J0\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010H\u0007J \u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bH\u0007¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/contentcapture/AndroidContentCaptureManager$ViewTranslationHelperMethods;", "", "()V", "doTranslation", "", "contentCaptureManager", "Landroidx/compose/ui/contentcapture/AndroidContentCaptureManager;", "response", "Landroid/util/LongSparseArray;", "Landroid/view/translation/ViewTranslationResponse;", "onCreateVirtualViewTranslationRequests", "virtualIds", "", "supportedFormats", "", "requestsCollector", "Ljava/util/function/Consumer;", "Landroid/view/translation/ViewTranslationRequest;", "onVirtualViewTranslationResponses", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class ViewTranslationHelperMethods {
        public static final androidx.compose.ui.contentcapture.AndroidContentCaptureManager.ViewTranslationHelperMethods INSTANCE = null;

        public static /* synthetic */ void $r8$lambda$BtF4kanuJXIh7KaAYegAz0_J5nU(androidx.compose.ui.contentcapture.AndroidContentCaptureManager r0, android.util.LongSparseArray r1) {
                onVirtualViewTranslationResponses$lambda$1(r0, r1)
                return
        }

        static {
                androidx.compose.ui.contentcapture.AndroidContentCaptureManager$ViewTranslationHelperMethods r0 = new androidx.compose.ui.contentcapture.AndroidContentCaptureManager$ViewTranslationHelperMethods
                r0.<init>()
                androidx.compose.ui.contentcapture.AndroidContentCaptureManager.ViewTranslationHelperMethods.INSTANCE = r0
                return
        }

        private ViewTranslationHelperMethods() {
                r0 = this;
                r0.<init>()
                return
        }

        private final void doTranslation(androidx.compose.ui.contentcapture.AndroidContentCaptureManager r11, android.util.LongSparseArray<android.view.translation.ViewTranslationResponse> r12) {
                r10 = this;
                kotlin.collections.LongIterator r0 = androidx.core.util.LongSparseArrayKt.keyIterator(r12)
            L4:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L66
                long r1 = r0.nextLong()
                java.lang.Object r3 = r12.get(r1)
                android.view.translation.ViewTranslationResponse r3 = (android.view.translation.ViewTranslationResponse) r3
                if (r3 == 0) goto L4
                java.lang.String r4 = "android:text"
                android.view.translation.TranslationResponseValue r3 = r3.getValue(r4)
                if (r3 == 0) goto L4
                java.lang.CharSequence r3 = r3.getText()
                if (r3 == 0) goto L4
                androidx.collection.IntObjectMap r4 = r11.getCurrentSemanticsNodes$ui_release()
                int r1 = (int) r1
                java.lang.Object r1 = r4.get(r1)
                androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds r1 = (androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds) r1
                if (r1 == 0) goto L4
                androidx.compose.ui.semantics.SemanticsNode r1 = r1.getSemanticsNode()
                if (r1 == 0) goto L4
                androidx.compose.ui.semantics.SemanticsConfiguration r1 = r1.getUnmergedConfig$ui_release()
                androidx.compose.ui.semantics.SemanticsActions r2 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
                androidx.compose.ui.semantics.SemanticsPropertyKey r2 = r2.getSetTextSubstitution()
                java.lang.Object r1 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r1, r2)
                androidx.compose.ui.semantics.AccessibilityAction r1 = (androidx.compose.ui.semantics.AccessibilityAction) r1
                if (r1 == 0) goto L4
                kotlin.Function r1 = r1.getAction()
                kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
                if (r1 == 0) goto L4
                androidx.compose.ui.text.AnnotatedString r2 = new androidx.compose.ui.text.AnnotatedString
                java.lang.String r5 = r3.toString()
                r8 = 6
                r9 = 0
                r6 = 0
                r7 = 0
                r4 = r2
                r4.<init>(r5, r6, r7, r8, r9)
                java.lang.Object r1 = r1.invoke(r2)
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                goto L4
            L66:
                return
        }

        private static final void onVirtualViewTranslationResponses$lambda$1(androidx.compose.ui.contentcapture.AndroidContentCaptureManager r1, android.util.LongSparseArray r2) {
                androidx.compose.ui.contentcapture.AndroidContentCaptureManager$ViewTranslationHelperMethods r0 = androidx.compose.ui.contentcapture.AndroidContentCaptureManager.ViewTranslationHelperMethods.INSTANCE
                r0.doTranslation(r1, r2)
                return
        }

        public final void onCreateVirtualViewTranslationRequests(androidx.compose.ui.contentcapture.AndroidContentCaptureManager r21, long[] r22, int[] r23, java.util.function.Consumer<android.view.translation.ViewTranslationRequest> r24) {
                r20 = this;
                r0 = r22
                int r1 = r0.length
                r2 = 0
            L4:
                if (r2 >= r1) goto L7b
                r3 = r0[r2]
                androidx.collection.IntObjectMap r5 = r21.getCurrentSemanticsNodes$ui_release()
                int r3 = (int) r3
                java.lang.Object r3 = r5.get(r3)
                androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds r3 = (androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds) r3
                if (r3 == 0) goto L76
                androidx.compose.ui.semantics.SemanticsNode r3 = r3.getSemanticsNode()
                if (r3 == 0) goto L76
                android.view.translation.ViewTranslationRequest$Builder r4 = new android.view.translation.ViewTranslationRequest$Builder
                androidx.compose.ui.platform.AndroidComposeView r5 = r21.getView()
                android.view.autofill.AutofillId r5 = r5.getAutofillId()
                int r6 = r3.getId()
                long r6 = (long) r6
                r4.<init>(r5, r6)
                androidx.compose.ui.semantics.SemanticsConfiguration r3 = r3.getUnmergedConfig$ui_release()
                androidx.compose.ui.semantics.SemanticsProperties r5 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
                androidx.compose.ui.semantics.SemanticsPropertyKey r5 = r5.getText()
                java.lang.Object r3 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r3, r5)
                r5 = r3
                java.util.List r5 = (java.util.List) r5
                if (r5 == 0) goto L76
                java.lang.String r3 = "\n"
                r6 = r3
                java.lang.CharSequence r6 = (java.lang.CharSequence) r6
                r12 = 62
                r13 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                r10 = 0
                r11 = 0
                java.lang.String r15 = androidx.compose.ui.util.ListUtilsKt.fastJoinToString$default(r5, r6, r7, r8, r9, r10, r11, r12, r13)
                if (r15 == 0) goto L76
                androidx.compose.ui.text.AnnotatedString r3 = new androidx.compose.ui.text.AnnotatedString
                r16 = 0
                r17 = 0
                r18 = 6
                r19 = 0
                r14 = r3
                r14.<init>(r15, r16, r17, r18, r19)
                java.lang.CharSequence r3 = (java.lang.CharSequence) r3
                android.view.translation.TranslationRequestValue r3 = android.view.translation.TranslationRequestValue.forText(r3)
                java.lang.String r5 = "android:text"
                r4.setValue(r5, r3)
                android.view.translation.ViewTranslationRequest r3 = r4.build()
                r4 = r24
                r4.accept(r3)
                goto L78
            L76:
                r4 = r24
            L78:
                int r2 = r2 + 1
                goto L4
            L7b:
                return
        }

        public final void onVirtualViewTranslationResponses(androidx.compose.ui.contentcapture.AndroidContentCaptureManager r3, android.util.LongSparseArray<android.view.translation.ViewTranslationResponse> r4) {
                r2 = this;
                int r0 = android.os.Build.VERSION.SDK_INT
                r1 = 31
                if (r0 >= r1) goto L7
                return
            L7:
                android.os.Looper r0 = android.os.Looper.getMainLooper()
                java.lang.Thread r0 = r0.getThread()
                java.lang.Thread r1 = java.lang.Thread.currentThread()
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                if (r0 == 0) goto L1d
                r2.doTranslation(r3, r4)
                goto L29
            L1d:
                androidx.compose.ui.platform.AndroidComposeView r0 = r3.getView()
                androidx.compose.ui.contentcapture.AndroidContentCaptureManager$ViewTranslationHelperMethods$$ExternalSyntheticLambda0 r1 = new androidx.compose.ui.contentcapture.AndroidContentCaptureManager$ViewTranslationHelperMethods$$ExternalSyntheticLambda0
                r1.<init>(r3, r4)
                r0.post(r1)
            L29:
                return
        }
    }

    public static /* synthetic */ void $r8$lambda$1XDFQ87DMU0Pr1CSBqiV4PdF6bM(androidx.compose.ui.contentcapture.AndroidContentCaptureManager r0) {
            contentCaptureChangeChecker$lambda$0(r0)
            return
    }

    static {
            return
    }

    public AndroidContentCaptureManager(androidx.compose.ui.platform.AndroidComposeView r6, kotlin.jvm.functions.Function0<? extends androidx.compose.ui.platform.coreshims.ContentCaptureSessionCompat> r7) {
            r5 = this;
            r5.<init>()
            r5.view = r6
            r5.onContentCaptureSession = r7
            androidx.collection.MutableIntObjectMap r7 = new androidx.collection.MutableIntObjectMap
            r0 = 0
            r1 = 1
            r2 = 0
            r7.<init>(r0, r1, r2)
            r5.bufferedAppearedNodes = r7
            androidx.collection.MutableIntSet r7 = new androidx.collection.MutableIntSet
            r7.<init>(r0, r1, r2)
            r5.bufferedDisappearedNodes = r7
            r3 = 100
            r5.SendRecurringContentCaptureEventsIntervalMillis = r3
            androidx.compose.ui.contentcapture.AndroidContentCaptureManager$TranslateStatus r7 = androidx.compose.ui.contentcapture.AndroidContentCaptureManager.TranslateStatus.SHOW_ORIGINAL
            r5.translateStatus = r7
            r5.currentSemanticsNodesInvalidated = r1
            androidx.collection.ArraySet r7 = new androidx.collection.ArraySet
            r7.<init>(r0, r1, r2)
            r5.subtreeChangedLayoutNodes = r7
            r7 = 6
            kotlinx.coroutines.channels.Channel r7 = kotlinx.coroutines.channels.ChannelKt.Channel$default(r1, r2, r2, r7, r2)
            r5.boundsUpdateChannel = r7
            android.os.Handler r7 = new android.os.Handler
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            r7.<init>(r0)
            r5.handler = r7
            androidx.collection.IntObjectMap r7 = androidx.collection.IntObjectMapKt.intObjectMapOf()
            r5.currentSemanticsNodes = r7
            androidx.collection.MutableIntObjectMap r7 = androidx.collection.IntObjectMapKt.mutableIntObjectMapOf()
            r5.previousSemanticsNodes = r7
            androidx.compose.ui.platform.SemanticsNodeCopy r7 = new androidx.compose.ui.platform.SemanticsNodeCopy
            androidx.compose.ui.semantics.SemanticsOwner r6 = r6.getSemanticsOwner()
            androidx.compose.ui.semantics.SemanticsNode r6 = r6.getUnmergedRootSemanticsNode()
            androidx.collection.IntObjectMap r0 = androidx.collection.IntObjectMapKt.intObjectMapOf()
            r7.<init>(r6, r0)
            r5.previousSemanticsRoot = r7
            androidx.compose.ui.contentcapture.AndroidContentCaptureManager$$ExternalSyntheticLambda0 r6 = new androidx.compose.ui.contentcapture.AndroidContentCaptureManager$$ExternalSyntheticLambda0
            r6.<init>(r5)
            r5.contentCaptureChangeChecker = r6
            return
    }

    private final void bufferContentCaptureViewAppeared(int r2, androidx.compose.ui.platform.coreshims.ViewStructureCompat r3) {
            r1 = this;
            if (r3 != 0) goto L3
            return
        L3:
            androidx.collection.MutableIntSet r0 = r1.bufferedDisappearedNodes
            boolean r0 = r0.contains(r2)
            if (r0 == 0) goto L11
            androidx.collection.MutableIntSet r3 = r1.bufferedDisappearedNodes
            r3.remove(r2)
            goto L16
        L11:
            androidx.collection.MutableIntObjectMap<androidx.compose.ui.platform.coreshims.ViewStructureCompat> r0 = r1.bufferedAppearedNodes
            r0.set(r2, r3)
        L16:
            return
    }

    private final void bufferContentCaptureViewDisappeared(int r2) {
            r1 = this;
            androidx.collection.MutableIntObjectMap<androidx.compose.ui.platform.coreshims.ViewStructureCompat> r0 = r1.bufferedAppearedNodes
            boolean r0 = r0.containsKey(r2)
            if (r0 == 0) goto Le
            androidx.collection.MutableIntObjectMap<androidx.compose.ui.platform.coreshims.ViewStructureCompat> r0 = r1.bufferedAppearedNodes
            r0.remove(r2)
            goto L13
        Le:
            androidx.collection.MutableIntSet r0 = r1.bufferedDisappearedNodes
            r0.add(r2)
        L13:
            return
    }

    private final void checkForContentCapturePropertyChanges(androidx.collection.IntObjectMap<androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds> r18) {
            r17 = this;
            r0 = r17
            r1 = r18
            int[] r2 = r1.keys
            long[] r3 = r1.metadata
            int r4 = r3.length
            int r4 = r4 + (-2)
            if (r4 < 0) goto L128
            r6 = 0
        Le:
            r7 = r3[r6]
            long r9 = ~r7
            r11 = 7
            long r9 = r9 << r11
            long r9 = r9 & r7
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r11
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 == 0) goto L122
            int r9 = r6 - r4
            int r9 = ~r9
            int r9 = r9 >>> 31
            r10 = 8
            int r9 = 8 - r9
            r11 = 0
        L28:
            if (r11 >= r9) goto L11f
            r12 = 255(0xff, double:1.26E-321)
            long r12 = r12 & r7
            r14 = 128(0x80, double:6.3E-322)
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 >= 0) goto L118
            int r12 = r6 << 3
            int r12 = r12 + r11
            r12 = r2[r12]
            androidx.collection.MutableIntObjectMap<androidx.compose.ui.platform.SemanticsNodeCopy> r13 = r0.previousSemanticsNodes
            java.lang.Object r13 = r13.get(r12)
            androidx.compose.ui.platform.SemanticsNodeCopy r13 = (androidx.compose.ui.platform.SemanticsNodeCopy) r13
            java.lang.Object r12 = r1.get(r12)
            androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds r12 = (androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds) r12
            if (r12 == 0) goto L4d
            androidx.compose.ui.semantics.SemanticsNode r12 = r12.getSemanticsNode()
            goto L4e
        L4d:
            r12 = 0
        L4e:
            if (r12 == 0) goto L10d
            if (r13 != 0) goto L9c
            androidx.compose.ui.semantics.SemanticsConfiguration r13 = r12.getUnmergedConfig$ui_release()
            java.util.Iterator r13 = r13.iterator()
        L5a:
            boolean r15 = r13.hasNext()
            if (r15 == 0) goto L10a
            java.lang.Object r15 = r13.next()
            java.util.Map$Entry r15 = (java.util.Map.Entry) r15
            java.lang.Object r15 = r15.getKey()
            androidx.compose.ui.semantics.SemanticsProperties r16 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r5 = r16.getText()
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r15, r5)
            if (r5 == 0) goto L5a
            androidx.compose.ui.semantics.SemanticsConfiguration r5 = r12.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r15 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r15 = r15.getText()
            java.lang.Object r5 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r5, r15)
            java.util.List r5 = (java.util.List) r5
            if (r5 == 0) goto L8f
            java.lang.Object r5 = kotlin.collections.CollectionsKt.firstOrNull(r5)
            androidx.compose.ui.text.AnnotatedString r5 = (androidx.compose.ui.text.AnnotatedString) r5
            goto L90
        L8f:
            r5 = 0
        L90:
            int r15 = r12.getId()
            java.lang.String r5 = java.lang.String.valueOf(r5)
            r0.sendContentCaptureTextUpdateEvent(r15, r5)
            goto L5a
        L9c:
            androidx.compose.ui.semantics.SemanticsConfiguration r5 = r12.getUnmergedConfig$ui_release()
            java.util.Iterator r5 = r5.iterator()
        La4:
            boolean r15 = r5.hasNext()
            if (r15 == 0) goto L10a
            java.lang.Object r15 = r5.next()
            java.util.Map$Entry r15 = (java.util.Map.Entry) r15
            java.lang.Object r15 = r15.getKey()
            androidx.compose.ui.semantics.SemanticsPropertyKey r15 = (androidx.compose.ui.semantics.SemanticsPropertyKey) r15
            androidx.compose.ui.semantics.SemanticsProperties r16 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r14 = r16.getText()
            boolean r14 = kotlin.jvm.internal.Intrinsics.areEqual(r15, r14)
            if (r14 == 0) goto La4
            androidx.compose.ui.semantics.SemanticsConfiguration r14 = r13.getUnmergedConfig()
            androidx.compose.ui.semantics.SemanticsProperties r15 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r15 = r15.getText()
            java.lang.Object r14 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r14, r15)
            java.util.List r14 = (java.util.List) r14
            if (r14 == 0) goto Ldb
            java.lang.Object r14 = kotlin.collections.CollectionsKt.firstOrNull(r14)
            androidx.compose.ui.text.AnnotatedString r14 = (androidx.compose.ui.text.AnnotatedString) r14
            goto Ldc
        Ldb:
            r14 = 0
        Ldc:
            androidx.compose.ui.semantics.SemanticsConfiguration r15 = r12.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r16 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r10 = r16.getText()
            java.lang.Object r10 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r15, r10)
            java.util.List r10 = (java.util.List) r10
            if (r10 == 0) goto Lf5
            java.lang.Object r10 = kotlin.collections.CollectionsKt.firstOrNull(r10)
            androidx.compose.ui.text.AnnotatedString r10 = (androidx.compose.ui.text.AnnotatedString) r10
            goto Lf6
        Lf5:
            r10 = 0
        Lf6:
            boolean r14 = kotlin.jvm.internal.Intrinsics.areEqual(r14, r10)
            if (r14 != 0) goto L107
            int r14 = r12.getId()
            java.lang.String r10 = java.lang.String.valueOf(r10)
            r0.sendContentCaptureTextUpdateEvent(r14, r10)
        L107:
            r10 = 8
            goto La4
        L10a:
            r5 = 8
            goto L119
        L10d:
            java.lang.String r1 = "no value for specified key"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateExceptionForNullCheck(r1)
            kotlin.KotlinNothingValueException r1 = new kotlin.KotlinNothingValueException
            r1.<init>()
            throw r1
        L118:
            r5 = r10
        L119:
            long r7 = r7 >> r5
            int r11 = r11 + 1
            r10 = r5
            goto L28
        L11f:
            r5 = r10
            if (r9 != r5) goto L128
        L122:
            if (r6 == r4) goto L128
            int r6 = r6 + 1
            goto Le
        L128:
            return
    }

    private final void clearTranslatedText() {
            r14 = this;
            androidx.collection.IntObjectMap r0 = r14.getCurrentSemanticsNodes$ui_release()
            java.lang.Object[] r1 = r0.values
            long[] r0 = r0.metadata
            int r2 = r0.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L76
            r3 = 0
            r4 = r3
        Lf:
            r5 = r0[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L71
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L29:
            if (r9 >= r7) goto L6f
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L6b
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds r10 = (androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds) r10
            androidx.compose.ui.semantics.SemanticsNode r10 = r10.getSemanticsNode()
            androidx.compose.ui.semantics.SemanticsConfiguration r10 = r10.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r11 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r11 = r11.getIsShowingTextSubstitution()
            java.lang.Object r11 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r10, r11)
            if (r11 == 0) goto L6b
            androidx.compose.ui.semantics.SemanticsActions r11 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r11 = r11.getClearTextSubstitution()
            java.lang.Object r10 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r10, r11)
            androidx.compose.ui.semantics.AccessibilityAction r10 = (androidx.compose.ui.semantics.AccessibilityAction) r10
            if (r10 == 0) goto L6b
            kotlin.Function r10 = r10.getAction()
            kotlin.jvm.functions.Function0 r10 = (kotlin.jvm.functions.Function0) r10
            if (r10 == 0) goto L6b
            java.lang.Object r10 = r10.invoke()
            java.lang.Boolean r10 = (java.lang.Boolean) r10
        L6b:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L29
        L6f:
            if (r7 != r8) goto L76
        L71:
            if (r4 == r2) goto L76
            int r4 = r4 + 1
            goto Lf
        L76:
            return
    }

    private static final void contentCaptureChangeChecker$lambda$0(androidx.compose.ui.contentcapture.AndroidContentCaptureManager r4) {
            boolean r0 = r4.isEnabled$ui_release()
            if (r0 != 0) goto L7
            return
        L7:
            androidx.compose.ui.platform.AndroidComposeView r0 = r4.view
            androidx.compose.ui.node.Owner r0 = (androidx.compose.ui.node.Owner) r0
            r1 = 1
            r2 = 0
            r3 = 0
            androidx.compose.ui.node.Owner.measureAndLayout$default(r0, r3, r1, r2)
            androidx.compose.ui.platform.AndroidComposeView r0 = r4.view
            androidx.compose.ui.semantics.SemanticsOwner r0 = r0.getSemanticsOwner()
            androidx.compose.ui.semantics.SemanticsNode r0 = r0.getUnmergedRootSemanticsNode()
            androidx.compose.ui.platform.SemanticsNodeCopy r1 = r4.previousSemanticsRoot
            r4.sendSemanticsStructureChangeEvents(r0, r1)
            androidx.compose.ui.platform.AndroidComposeView r0 = r4.view
            androidx.compose.ui.semantics.SemanticsOwner r0 = r0.getSemanticsOwner()
            androidx.compose.ui.semantics.SemanticsNode r0 = r0.getUnmergedRootSemanticsNode()
            androidx.compose.ui.platform.SemanticsNodeCopy r1 = r4.previousSemanticsRoot
            r4.sendContentCaptureStructureChangeEvents(r0, r1)
            androidx.collection.IntObjectMap r0 = r4.getCurrentSemanticsNodes$ui_release()
            r4.checkForContentCapturePropertyChanges(r0)
            r4.updateSemanticsCopy()
            r4.checkingForSemanticsChanges = r3
            return
    }

    public static /* synthetic */ void getContentCaptureSession$ui_release$annotations() {
            return
    }

    private final void hideTranslatedText() {
            r14 = this;
            androidx.collection.IntObjectMap r0 = r14.getCurrentSemanticsNodes$ui_release()
            java.lang.Object[] r1 = r0.values
            long[] r0 = r0.metadata
            int r2 = r0.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L83
            r3 = 0
            r4 = r3
        Lf:
            r5 = r0[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L7e
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L29:
            if (r9 >= r7) goto L7c
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L78
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds r10 = (androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds) r10
            androidx.compose.ui.semantics.SemanticsNode r10 = r10.getSemanticsNode()
            androidx.compose.ui.semantics.SemanticsConfiguration r10 = r10.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r11 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r11 = r11.getIsShowingTextSubstitution()
            java.lang.Object r11 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r10, r11)
            r12 = 1
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r12)
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r12)
            if (r11 == 0) goto L78
            androidx.compose.ui.semantics.SemanticsActions r11 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r11 = r11.getShowTextSubstitution()
            java.lang.Object r10 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r10, r11)
            androidx.compose.ui.semantics.AccessibilityAction r10 = (androidx.compose.ui.semantics.AccessibilityAction) r10
            if (r10 == 0) goto L78
            kotlin.Function r10 = r10.getAction()
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            if (r10 == 0) goto L78
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r3)
            java.lang.Object r10 = r10.invoke(r11)
            java.lang.Boolean r10 = (java.lang.Boolean) r10
        L78:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L29
        L7c:
            if (r7 != r8) goto L83
        L7e:
            if (r4 == r2) goto L83
            int r4 = r4 + 1
            goto Lf
        L83:
            return
    }

    public static /* synthetic */ void isEnabled$ui_release$annotations() {
            return
    }

    private final void notifyContentCaptureChanges() {
            r22 = this;
            r0 = r22
            androidx.compose.ui.platform.coreshims.ContentCaptureSessionCompat r1 = r0.contentCaptureSession
            if (r1 != 0) goto L7
            return
        L7:
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 29
            if (r2 >= r3) goto Le
            return
        Le:
            androidx.collection.MutableIntObjectMap<androidx.compose.ui.platform.coreshims.ViewStructureCompat> r2 = r0.bufferedAppearedNodes
            boolean r2 = r2.isNotEmpty()
            r5 = 255(0xff, double:1.26E-321)
            r7 = 7
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r10 = 8
            if (r2 == 0) goto L9e
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.List r2 = (java.util.List) r2
            androidx.collection.MutableIntObjectMap<androidx.compose.ui.platform.coreshims.ViewStructureCompat> r12 = r0.bufferedAppearedNodes
            androidx.collection.IntObjectMap r12 = (androidx.collection.IntObjectMap) r12
            java.lang.Object[] r13 = r12.values
            long[] r12 = r12.metadata
            int r14 = r12.length
            int r14 = r14 + (-2)
            if (r14 < 0) goto L71
            r15 = 0
        L35:
            r3 = r12[r15]
            r18 = r12
            long r11 = ~r3
            long r11 = r11 << r7
            long r11 = r11 & r3
            long r11 = r11 & r8
            int r11 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
            if (r11 == 0) goto L68
            int r11 = r15 - r14
            int r11 = ~r11
            int r11 = r11 >>> 31
            int r11 = 8 - r11
            r12 = 0
        L49:
            if (r12 >= r11) goto L66
            long r19 = r3 & r5
            r16 = 128(0x80, double:6.3E-322)
            int r19 = (r19 > r16 ? 1 : (r19 == r16 ? 0 : -1))
            if (r19 >= 0) goto L60
            int r19 = r15 << 3
            int r19 = r19 + r12
            r19 = r13[r19]
            r5 = r19
            androidx.compose.ui.platform.coreshims.ViewStructureCompat r5 = (androidx.compose.ui.platform.coreshims.ViewStructureCompat) r5
            r2.add(r5)
        L60:
            long r3 = r3 >> r10
            int r12 = r12 + 1
            r5 = 255(0xff, double:1.26E-321)
            goto L49
        L66:
            if (r11 != r10) goto L71
        L68:
            if (r15 == r14) goto L71
            int r15 = r15 + 1
            r12 = r18
            r5 = 255(0xff, double:1.26E-321)
            goto L35
        L71:
            java.util.ArrayList r3 = new java.util.ArrayList
            int r4 = r2.size()
            r3.<init>(r4)
            int r4 = r2.size()
            r5 = 0
        L7f:
            if (r5 >= r4) goto L94
            java.lang.Object r6 = r2.get(r5)
            r11 = r3
            java.util.Collection r11 = (java.util.Collection) r11
            androidx.compose.ui.platform.coreshims.ViewStructureCompat r6 = (androidx.compose.ui.platform.coreshims.ViewStructureCompat) r6
            android.view.ViewStructure r6 = r6.toViewStructure()
            r11.add(r6)
            int r5 = r5 + 1
            goto L7f
        L94:
            java.util.List r3 = (java.util.List) r3
            r1.notifyViewsAppeared(r3)
            androidx.collection.MutableIntObjectMap<androidx.compose.ui.platform.coreshims.ViewStructureCompat> r2 = r0.bufferedAppearedNodes
            r2.clear()
        L9e:
            androidx.collection.MutableIntSet r2 = r0.bufferedDisappearedNodes
            boolean r2 = r2.isNotEmpty()
            if (r2 == 0) goto L134
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.List r2 = (java.util.List) r2
            androidx.collection.MutableIntSet r3 = r0.bufferedDisappearedNodes
            androidx.collection.IntSet r3 = (androidx.collection.IntSet) r3
            int[] r4 = r3.elements
            long[] r3 = r3.metadata
            int r5 = r3.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto Lfc
            r6 = 0
        Lbb:
            r11 = r3[r6]
            long r13 = ~r11
            long r13 = r13 << r7
            long r13 = r13 & r11
            long r13 = r13 & r8
            int r13 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
            if (r13 == 0) goto Lf2
            int r13 = r6 - r5
            int r13 = ~r13
            int r13 = r13 >>> 31
            int r13 = 8 - r13
            r14 = 0
        Lcd:
            if (r14 >= r13) goto Leb
            r18 = 255(0xff, double:1.26E-321)
            long r20 = r11 & r18
            r15 = 128(0x80, double:6.3E-322)
            int r17 = (r20 > r15 ? 1 : (r20 == r15 ? 0 : -1))
            if (r17 >= 0) goto Le6
            int r17 = r6 << 3
            int r17 = r17 + r14
            r17 = r4[r17]
            java.lang.Integer r7 = java.lang.Integer.valueOf(r17)
            r2.add(r7)
        Le6:
            long r11 = r11 >> r10
            int r14 = r14 + 1
            r7 = 7
            goto Lcd
        Leb:
            r15 = 128(0x80, double:6.3E-322)
            r18 = 255(0xff, double:1.26E-321)
            if (r13 != r10) goto Lfc
            goto Lf6
        Lf2:
            r15 = 128(0x80, double:6.3E-322)
            r18 = 255(0xff, double:1.26E-321)
        Lf6:
            if (r6 == r5) goto Lfc
            int r6 = r6 + 1
            r7 = 7
            goto Lbb
        Lfc:
            java.util.ArrayList r3 = new java.util.ArrayList
            int r4 = r2.size()
            r3.<init>(r4)
            int r4 = r2.size()
            r11 = 0
        L10a:
            if (r11 >= r4) goto L124
            java.lang.Object r5 = r2.get(r11)
            r6 = r3
            java.util.Collection r6 = (java.util.Collection) r6
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            long r7 = (long) r5
            java.lang.Long r5 = java.lang.Long.valueOf(r7)
            r6.add(r5)
            int r11 = r11 + 1
            goto L10a
        L124:
            java.util.List r3 = (java.util.List) r3
            java.util.Collection r3 = (java.util.Collection) r3
            long[] r2 = kotlin.collections.CollectionsKt.toLongArray(r3)
            r1.notifyViewsDisappeared(r2)
            androidx.collection.MutableIntSet r1 = r0.bufferedDisappearedNodes
            r1.clear()
        L134:
            return
    }

    private final void notifySubtreeStateChangeIfNeeded(androidx.compose.ui.node.LayoutNode r2) {
            r1 = this;
            androidx.collection.ArraySet<androidx.compose.ui.node.LayoutNode> r0 = r1.subtreeChangedLayoutNodes
            boolean r2 = r0.add(r2)
            if (r2 == 0) goto Lf
            kotlinx.coroutines.channels.Channel<kotlin.Unit> r2 = r1.boundsUpdateChannel
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r2.mo8126trySendJP2dKIU(r0)
        Lf:
            return
    }

    private final void sendContentCaptureStructureChangeEvents(androidx.compose.ui.semantics.SemanticsNode r14, androidx.compose.ui.platform.SemanticsNodeCopy r15) {
            r13 = this;
            java.util.List r0 = r14.getReplacedChildren$ui_release()
            int r1 = r0.size()
            r2 = 0
            r3 = r2
        La:
            if (r3 >= r1) goto L34
            java.lang.Object r4 = r0.get(r3)
            androidx.compose.ui.semantics.SemanticsNode r4 = (androidx.compose.ui.semantics.SemanticsNode) r4
            androidx.collection.IntObjectMap r5 = r13.getCurrentSemanticsNodes$ui_release()
            int r6 = r4.getId()
            boolean r5 = r5.contains(r6)
            if (r5 == 0) goto L31
            androidx.collection.MutableIntSet r5 = r15.getChildren()
            int r6 = r4.getId()
            boolean r5 = r5.contains(r6)
            if (r5 != 0) goto L31
            r13.updateBuffersOnAppeared(r4)
        L31:
            int r3 = r3 + 1
            goto La
        L34:
            androidx.collection.MutableIntObjectMap<androidx.compose.ui.platform.SemanticsNodeCopy> r15 = r13.previousSemanticsNodes
            androidx.collection.IntObjectMap r15 = (androidx.collection.IntObjectMap) r15
            int[] r0 = r15.keys
            long[] r15 = r15.metadata
            int r1 = r15.length
            int r1 = r1 + (-2)
            if (r1 < 0) goto L84
            r3 = r2
        L42:
            r4 = r15[r3]
            long r6 = ~r4
            r8 = 7
            long r6 = r6 << r8
            long r6 = r6 & r4
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 == 0) goto L7f
            int r6 = r3 - r1
            int r6 = ~r6
            int r6 = r6 >>> 31
            r7 = 8
            int r6 = 8 - r6
            r8 = r2
        L5c:
            if (r8 >= r6) goto L7d
            r9 = 255(0xff, double:1.26E-321)
            long r9 = r9 & r4
            r11 = 128(0x80, double:6.3E-322)
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 >= 0) goto L79
            int r9 = r3 << 3
            int r9 = r9 + r8
            r9 = r0[r9]
            androidx.collection.IntObjectMap r10 = r13.getCurrentSemanticsNodes$ui_release()
            boolean r10 = r10.contains(r9)
            if (r10 != 0) goto L79
            r13.bufferContentCaptureViewDisappeared(r9)
        L79:
            long r4 = r4 >> r7
            int r8 = r8 + 1
            goto L5c
        L7d:
            if (r6 != r7) goto L84
        L7f:
            if (r3 == r1) goto L84
            int r3 = r3 + 1
            goto L42
        L84:
            java.util.List r14 = r14.getReplacedChildren$ui_release()
            int r15 = r14.size()
        L8c:
            if (r2 >= r15) goto Lce
            java.lang.Object r0 = r14.get(r2)
            androidx.compose.ui.semantics.SemanticsNode r0 = (androidx.compose.ui.semantics.SemanticsNode) r0
            androidx.collection.IntObjectMap r1 = r13.getCurrentSemanticsNodes$ui_release()
            int r3 = r0.getId()
            boolean r1 = r1.contains(r3)
            if (r1 == 0) goto Lcb
            androidx.collection.MutableIntObjectMap<androidx.compose.ui.platform.SemanticsNodeCopy> r1 = r13.previousSemanticsNodes
            int r3 = r0.getId()
            boolean r1 = r1.contains(r3)
            if (r1 == 0) goto Lcb
            androidx.collection.MutableIntObjectMap<androidx.compose.ui.platform.SemanticsNodeCopy> r1 = r13.previousSemanticsNodes
            int r3 = r0.getId()
            java.lang.Object r1 = r1.get(r3)
            if (r1 == 0) goto Lc0
            androidx.compose.ui.platform.SemanticsNodeCopy r1 = (androidx.compose.ui.platform.SemanticsNodeCopy) r1
            r13.sendContentCaptureStructureChangeEvents(r0, r1)
            goto Lcb
        Lc0:
            java.lang.String r14 = "node not present in pruned tree before this change"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateExceptionForNullCheck(r14)
            kotlin.KotlinNothingValueException r14 = new kotlin.KotlinNothingValueException
            r14.<init>()
            throw r14
        Lcb:
            int r2 = r2 + 1
            goto L8c
        Lce:
            return
    }

    private final void sendContentCaptureTextUpdateEvent(int r4, java.lang.String r5) {
            r3 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 >= r1) goto L7
            return
        L7:
            androidx.compose.ui.platform.coreshims.ContentCaptureSessionCompat r0 = r3.contentCaptureSession
            if (r0 != 0) goto Lc
            return
        Lc:
            long r1 = (long) r4
            android.view.autofill.AutofillId r4 = r0.newAutofillId(r1)
            if (r4 == 0) goto L19
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            r0.notifyViewTextChanged(r4, r5)
            return
        L19:
            java.lang.String r4 = "Invalid content capture ID"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateExceptionForNullCheck(r4)
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
    }

    private final void sendSemanticsStructureChangeEvents(androidx.compose.ui.semantics.SemanticsNode r17, androidx.compose.ui.platform.SemanticsNodeCopy r18) {
            r16 = this;
            r0 = r16
            androidx.collection.MutableIntSet r1 = new androidx.collection.MutableIntSet
            r2 = 1
            r3 = 0
            r4 = 0
            r1.<init>(r4, r2, r3)
            java.util.List r2 = r17.getReplacedChildren$ui_release()
            int r3 = r2.size()
            r5 = r4
        L13:
            if (r5 >= r3) goto L49
            java.lang.Object r6 = r2.get(r5)
            androidx.compose.ui.semantics.SemanticsNode r6 = (androidx.compose.ui.semantics.SemanticsNode) r6
            androidx.collection.IntObjectMap r7 = r16.getCurrentSemanticsNodes$ui_release()
            int r8 = r6.getId()
            boolean r7 = r7.contains(r8)
            if (r7 == 0) goto L46
            androidx.collection.MutableIntSet r7 = r18.getChildren()
            int r8 = r6.getId()
            boolean r7 = r7.contains(r8)
            if (r7 != 0) goto L3f
            androidx.compose.ui.node.LayoutNode r1 = r17.getLayoutNode$ui_release()
            r0.notifySubtreeStateChangeIfNeeded(r1)
            return
        L3f:
            int r6 = r6.getId()
            r1.add(r6)
        L46:
            int r5 = r5 + 1
            goto L13
        L49:
            androidx.collection.MutableIntSet r2 = r18.getChildren()
            androidx.collection.IntSet r2 = (androidx.collection.IntSet) r2
            int[] r3 = r2.elements
            long[] r2 = r2.metadata
            int r5 = r2.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto L9c
            r6 = r4
        L59:
            r7 = r2[r6]
            long r9 = ~r7
            r11 = 7
            long r9 = r9 << r11
            long r9 = r9 & r7
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r11
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 == 0) goto L97
            int r9 = r6 - r5
            int r9 = ~r9
            int r9 = r9 >>> 31
            r10 = 8
            int r9 = 8 - r9
            r11 = r4
        L73:
            if (r11 >= r9) goto L95
            r12 = 255(0xff, double:1.26E-321)
            long r12 = r12 & r7
            r14 = 128(0x80, double:6.3E-322)
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 >= 0) goto L91
            int r12 = r6 << 3
            int r12 = r12 + r11
            r12 = r3[r12]
            boolean r12 = r1.contains(r12)
            if (r12 != 0) goto L91
            androidx.compose.ui.node.LayoutNode r1 = r17.getLayoutNode$ui_release()
            r0.notifySubtreeStateChangeIfNeeded(r1)
            return
        L91:
            long r7 = r7 >> r10
            int r11 = r11 + 1
            goto L73
        L95:
            if (r9 != r10) goto L9c
        L97:
            if (r6 == r5) goto L9c
            int r6 = r6 + 1
            goto L59
        L9c:
            java.util.List r1 = r17.getReplacedChildren$ui_release()
            int r2 = r1.size()
        La4:
            if (r4 >= r2) goto Lda
            java.lang.Object r3 = r1.get(r4)
            androidx.compose.ui.semantics.SemanticsNode r3 = (androidx.compose.ui.semantics.SemanticsNode) r3
            androidx.collection.IntObjectMap r5 = r16.getCurrentSemanticsNodes$ui_release()
            int r6 = r3.getId()
            boolean r5 = r5.contains(r6)
            if (r5 == 0) goto Ld7
            androidx.collection.MutableIntObjectMap<androidx.compose.ui.platform.SemanticsNodeCopy> r5 = r0.previousSemanticsNodes
            int r6 = r3.getId()
            java.lang.Object r5 = r5.get(r6)
            if (r5 == 0) goto Lcc
            androidx.compose.ui.platform.SemanticsNodeCopy r5 = (androidx.compose.ui.platform.SemanticsNodeCopy) r5
            r0.sendSemanticsStructureChangeEvents(r3, r5)
            goto Ld7
        Lcc:
            java.lang.String r1 = "node not present in pruned tree before this change"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateExceptionForNullCheck(r1)
            kotlin.KotlinNothingValueException r1 = new kotlin.KotlinNothingValueException
            r1.<init>()
            throw r1
        Ld7:
            int r4 = r4 + 1
            goto La4
        Lda:
            return
    }

    private final void showTranslatedText() {
            r14 = this;
            androidx.collection.IntObjectMap r0 = r14.getCurrentSemanticsNodes$ui_release()
            java.lang.Object[] r1 = r0.values
            long[] r0 = r0.metadata
            int r2 = r0.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L83
            r3 = 0
            r4 = r3
        Lf:
            r5 = r0[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L7e
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L29:
            if (r9 >= r7) goto L7c
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L78
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds r10 = (androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds) r10
            androidx.compose.ui.semantics.SemanticsNode r10 = r10.getSemanticsNode()
            androidx.compose.ui.semantics.SemanticsConfiguration r10 = r10.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r11 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r11 = r11.getIsShowingTextSubstitution()
            java.lang.Object r11 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r10, r11)
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r3)
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r12)
            if (r11 == 0) goto L78
            androidx.compose.ui.semantics.SemanticsActions r11 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r11 = r11.getShowTextSubstitution()
            java.lang.Object r10 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r10, r11)
            androidx.compose.ui.semantics.AccessibilityAction r10 = (androidx.compose.ui.semantics.AccessibilityAction) r10
            if (r10 == 0) goto L78
            kotlin.Function r10 = r10.getAction()
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            if (r10 == 0) goto L78
            r11 = 1
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r11)
            java.lang.Object r10 = r10.invoke(r11)
            java.lang.Boolean r10 = (java.lang.Boolean) r10
        L78:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L29
        L7c:
            if (r7 != r8) goto L83
        L7e:
            if (r4 == r2) goto L83
            int r4 = r4 + 1
            goto Lf
        L83:
            return
    }

    private final androidx.compose.ui.platform.coreshims.ViewStructureCompat toViewStructure(androidx.compose.ui.semantics.SemanticsNode r14) {
            r13 = this;
            androidx.compose.ui.platform.coreshims.ContentCaptureSessionCompat r0 = r13.contentCaptureSession
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 29
            if (r2 >= r3) goto Ld
            return r1
        Ld:
            androidx.compose.ui.platform.AndroidComposeView r2 = r13.view
            android.view.View r2 = (android.view.View) r2
            androidx.compose.ui.platform.coreshims.AutofillIdCompat r2 = androidx.compose.ui.platform.coreshims.ViewCompatShims.getAutofillId(r2)
            if (r2 != 0) goto L18
            return r1
        L18:
            androidx.compose.ui.semantics.SemanticsNode r3 = r14.getParent()
            if (r3 == 0) goto L2a
            int r2 = r3.getId()
            long r2 = (long) r2
            android.view.autofill.AutofillId r2 = r0.newAutofillId(r2)
            if (r2 != 0) goto L2e
            return r1
        L2a:
            android.view.autofill.AutofillId r2 = r2.toAutofillId()
        L2e:
            int r3 = r14.getId()
            long r3 = (long) r3
            androidx.compose.ui.platform.coreshims.ViewStructureCompat r0 = r0.newVirtualViewStructure(r2, r3)
            if (r0 != 0) goto L3a
            return r1
        L3a:
            androidx.compose.ui.semantics.SemanticsConfiguration r2 = r14.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r3 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r3 = r3.getPassword()
            boolean r3 = r2.contains(r3)
            if (r3 == 0) goto L4b
            return r1
        L4b:
            android.os.Bundle r3 = r0.getExtras()
            if (r3 == 0) goto L58
            java.lang.String r4 = "android.view.contentcapture.EventTimestamp"
            long r5 = r13.currentSemanticsNodesSnapshotTimestampMillis
            r3.putLong(r4, r5)
        L58:
            androidx.compose.ui.semantics.SemanticsProperties r3 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r3 = r3.getTestTag()
            java.lang.Object r3 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r2, r3)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto L6d
            int r4 = r14.getId()
            r0.setId(r4, r1, r1, r3)
        L6d:
            androidx.compose.ui.semantics.SemanticsProperties r1 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r1 = r1.getText()
            java.lang.Object r1 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r2, r1)
            r3 = r1
            java.util.List r3 = (java.util.List) r3
            java.lang.String r1 = "\n"
            if (r3 == 0) goto L97
            java.lang.String r4 = "android.widget.TextView"
            r0.setClassName(r4)
            r4 = r1
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r10 = 62
            r11 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            java.lang.String r3 = androidx.compose.ui.util.ListUtilsKt.fastJoinToString$default(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            r0.setText(r3)
        L97:
            androidx.compose.ui.semantics.SemanticsProperties r3 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r3 = r3.getEditableText()
            java.lang.Object r3 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r2, r3)
            androidx.compose.ui.text.AnnotatedString r3 = (androidx.compose.ui.text.AnnotatedString) r3
            if (r3 == 0) goto Laf
            java.lang.String r4 = "android.widget.EditText"
            r0.setClassName(r4)
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            r0.setText(r3)
        Laf:
            androidx.compose.ui.semantics.SemanticsProperties r3 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r3 = r3.getContentDescription()
            java.lang.Object r3 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r2, r3)
            r4 = r3
            java.util.List r4 = (java.util.List) r4
            if (r4 == 0) goto Ld2
            r5 = r1
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            r11 = 62
            r12 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            java.lang.String r1 = androidx.compose.ui.util.ListUtilsKt.fastJoinToString$default(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r0.setContentDescription(r1)
        Ld2:
            androidx.compose.ui.semantics.SemanticsProperties r1 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r1 = r1.getRole()
            java.lang.Object r1 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r2, r1)
            androidx.compose.ui.semantics.Role r1 = (androidx.compose.ui.semantics.Role) r1
            if (r1 == 0) goto Led
            int r1 = r1.m5593unboximpl()
            java.lang.String r1 = androidx.compose.ui.platform.SemanticsUtils_androidKt.m5567toLegacyClassNameV4PA4sw(r1)
            if (r1 == 0) goto Led
            r0.setClassName(r1)
        Led:
            androidx.compose.ui.text.TextLayoutResult r1 = androidx.compose.ui.platform.SemanticsUtils_androidKt.getTextLayoutResult(r2)
            if (r1 == 0) goto L119
            androidx.compose.ui.text.TextLayoutInput r1 = r1.getLayoutInput()
            androidx.compose.ui.text.TextStyle r2 = r1.getStyle()
            long r2 = r2.m5815getFontSizeXSAIIZE()
            float r2 = androidx.compose.ui.unit.TextUnit.m6492getValueimpl(r2)
            androidx.compose.ui.unit.Density r3 = r1.getDensity()
            float r3 = r3.getDensity()
            float r2 = r2 * r3
            androidx.compose.ui.unit.Density r1 = r1.getDensity()
            float r1 = r1.getFontScale()
            float r2 = r2 * r1
            r1 = 0
            r0.setTextStyle(r2, r1, r1, r1)
        L119:
            androidx.compose.ui.geometry.Rect r14 = r14.getBoundsInParent$ui_release()
            float r1 = r14.getLeft()
            int r6 = (int) r1
            float r1 = r14.getTop()
            int r7 = (int) r1
            float r1 = r14.getWidth()
            int r10 = (int) r1
            float r14 = r14.getHeight()
            int r11 = (int) r14
            r8 = 0
            r9 = 0
            r5 = r0
            r5.setDimens(r6, r7, r8, r9, r10, r11)
            return r0
    }

    private final void updateBuffersOnAppeared(androidx.compose.ui.semantics.SemanticsNode r4) {
            r3 = this;
            boolean r0 = r3.isEnabled$ui_release()
            if (r0 != 0) goto L7
            return
        L7:
            r3.updateTranslationOnAppeared(r4)
            int r0 = r4.getId()
            androidx.compose.ui.platform.coreshims.ViewStructureCompat r1 = r3.toViewStructure(r4)
            r3.bufferContentCaptureViewAppeared(r0, r1)
            java.util.List r4 = r4.getReplacedChildren$ui_release()
            int r0 = r4.size()
            r1 = 0
        L1e:
            if (r1 >= r0) goto L2c
            java.lang.Object r2 = r4.get(r1)
            androidx.compose.ui.semantics.SemanticsNode r2 = (androidx.compose.ui.semantics.SemanticsNode) r2
            r3.updateBuffersOnAppeared(r2)
            int r1 = r1 + 1
            goto L1e
        L2c:
            return
    }

    private final void updateBuffersOnDisappeared(androidx.compose.ui.semantics.SemanticsNode r4) {
            r3 = this;
            boolean r0 = r3.isEnabled$ui_release()
            if (r0 != 0) goto L7
            return
        L7:
            int r0 = r4.getId()
            r3.bufferContentCaptureViewDisappeared(r0)
            java.util.List r4 = r4.getReplacedChildren$ui_release()
            int r0 = r4.size()
            r1 = 0
        L17:
            if (r1 >= r0) goto L25
            java.lang.Object r2 = r4.get(r1)
            androidx.compose.ui.semantics.SemanticsNode r2 = (androidx.compose.ui.semantics.SemanticsNode) r2
            r3.updateBuffersOnDisappeared(r2)
            int r1 = r1 + 1
            goto L17
        L25:
            return
    }

    private final void updateSemanticsCopy() {
            r16 = this;
            r0 = r16
            androidx.collection.MutableIntObjectMap<androidx.compose.ui.platform.SemanticsNodeCopy> r1 = r0.previousSemanticsNodes
            r1.clear()
            androidx.collection.IntObjectMap r1 = r16.getCurrentSemanticsNodes$ui_release()
            int[] r2 = r1.keys
            java.lang.Object[] r3 = r1.values
            long[] r1 = r1.metadata
            int r4 = r1.length
            int r4 = r4 + (-2)
            if (r4 < 0) goto L62
            r6 = 0
        L17:
            r7 = r1[r6]
            long r9 = ~r7
            r11 = 7
            long r9 = r9 << r11
            long r9 = r9 & r7
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r11
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 == 0) goto L5d
            int r9 = r6 - r4
            int r9 = ~r9
            int r9 = r9 >>> 31
            r10 = 8
            int r9 = 8 - r9
            r11 = 0
        L31:
            if (r11 >= r9) goto L5b
            r12 = 255(0xff, double:1.26E-321)
            long r12 = r12 & r7
            r14 = 128(0x80, double:6.3E-322)
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 >= 0) goto L57
            int r12 = r6 << 3
            int r12 = r12 + r11
            r13 = r2[r12]
            r12 = r3[r12]
            androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds r12 = (androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds) r12
            androidx.collection.MutableIntObjectMap<androidx.compose.ui.platform.SemanticsNodeCopy> r14 = r0.previousSemanticsNodes
            androidx.compose.ui.platform.SemanticsNodeCopy r15 = new androidx.compose.ui.platform.SemanticsNodeCopy
            androidx.compose.ui.semantics.SemanticsNode r12 = r12.getSemanticsNode()
            androidx.collection.IntObjectMap r5 = r16.getCurrentSemanticsNodes$ui_release()
            r15.<init>(r12, r5)
            r14.set(r13, r15)
        L57:
            long r7 = r7 >> r10
            int r11 = r11 + 1
            goto L31
        L5b:
            if (r9 != r10) goto L62
        L5d:
            if (r6 == r4) goto L62
            int r6 = r6 + 1
            goto L17
        L62:
            androidx.compose.ui.platform.SemanticsNodeCopy r1 = new androidx.compose.ui.platform.SemanticsNodeCopy
            androidx.compose.ui.platform.AndroidComposeView r2 = r0.view
            androidx.compose.ui.semantics.SemanticsOwner r2 = r2.getSemanticsOwner()
            androidx.compose.ui.semantics.SemanticsNode r2 = r2.getUnmergedRootSemanticsNode()
            androidx.collection.IntObjectMap r3 = r16.getCurrentSemanticsNodes$ui_release()
            r1.<init>(r2, r3)
            r0.previousSemanticsRoot = r1
            return
    }

    private final void updateTranslationOnAppeared(androidx.compose.ui.semantics.SemanticsNode r6) {
            r5 = this;
            androidx.compose.ui.semantics.SemanticsConfiguration r6 = r6.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getIsShowingTextSubstitution()
            java.lang.Object r0 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r6, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            androidx.compose.ui.contentcapture.AndroidContentCaptureManager$TranslateStatus r1 = r5.translateStatus
            androidx.compose.ui.contentcapture.AndroidContentCaptureManager$TranslateStatus r2 = androidx.compose.ui.contentcapture.AndroidContentCaptureManager.TranslateStatus.SHOW_ORIGINAL
            r3 = 0
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r4 = 1
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            if (r1 != r2) goto L43
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r1 == 0) goto L43
            androidx.compose.ui.semantics.SemanticsActions r0 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getShowTextSubstitution()
            java.lang.Object r6 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r6, r0)
            androidx.compose.ui.semantics.AccessibilityAction r6 = (androidx.compose.ui.semantics.AccessibilityAction) r6
            if (r6 == 0) goto L6b
            kotlin.Function r6 = r6.getAction()
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            if (r6 == 0) goto L6b
            java.lang.Object r6 = r6.invoke(r3)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            goto L6b
        L43:
            androidx.compose.ui.contentcapture.AndroidContentCaptureManager$TranslateStatus r1 = r5.translateStatus
            androidx.compose.ui.contentcapture.AndroidContentCaptureManager$TranslateStatus r2 = androidx.compose.ui.contentcapture.AndroidContentCaptureManager.TranslateStatus.SHOW_TRANSLATED
            if (r1 != r2) goto L6b
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto L6b
            androidx.compose.ui.semantics.SemanticsActions r0 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getShowTextSubstitution()
            java.lang.Object r6 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r6, r0)
            androidx.compose.ui.semantics.AccessibilityAction r6 = (androidx.compose.ui.semantics.AccessibilityAction) r6
            if (r6 == 0) goto L6b
            kotlin.Function r6 = r6.getAction()
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            if (r6 == 0) goto L6b
            java.lang.Object r6 = r6.invoke(r4)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
        L6b:
            return
    }

    public final java.lang.Object boundsUpdatesEventLoop$ui_release(kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
            r9 = this;
            boolean r0 = r10 instanceof androidx.compose.ui.contentcapture.AndroidContentCaptureManager$boundsUpdatesEventLoop$1
            if (r0 == 0) goto L14
            r0 = r10
            androidx.compose.ui.contentcapture.AndroidContentCaptureManager$boundsUpdatesEventLoop$1 r0 = (androidx.compose.ui.contentcapture.AndroidContentCaptureManager$boundsUpdatesEventLoop$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r10 = r0.label
            int r10 = r10 - r2
            r0.label = r10
            goto L19
        L14:
            androidx.compose.ui.contentcapture.AndroidContentCaptureManager$boundsUpdatesEventLoop$1 r0 = new androidx.compose.ui.contentcapture.AndroidContentCaptureManager$boundsUpdatesEventLoop$1
            r0.<init>(r9, r10)
        L19:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4c
            if (r2 == r4) goto L3e
            if (r2 != r3) goto L36
            java.lang.Object r2 = r0.L$1
            kotlinx.coroutines.channels.ChannelIterator r2 = (kotlinx.coroutines.channels.ChannelIterator) r2
            java.lang.Object r5 = r0.L$0
            androidx.compose.ui.contentcapture.AndroidContentCaptureManager r5 = (androidx.compose.ui.contentcapture.AndroidContentCaptureManager) r5
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L4a
        L34:
            r10 = r2
            goto L56
        L36:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L3e:
            java.lang.Object r2 = r0.L$1
            kotlinx.coroutines.channels.ChannelIterator r2 = (kotlinx.coroutines.channels.ChannelIterator) r2
            java.lang.Object r5 = r0.L$0
            androidx.compose.ui.contentcapture.AndroidContentCaptureManager r5 = (androidx.compose.ui.contentcapture.AndroidContentCaptureManager) r5
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L4a
            goto L66
        L4a:
            r10 = move-exception
            goto La5
        L4c:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlinx.coroutines.channels.Channel<kotlin.Unit> r10 = r9.boundsUpdateChannel     // Catch: java.lang.Throwable -> La3
            kotlinx.coroutines.channels.ChannelIterator r10 = r10.iterator()     // Catch: java.lang.Throwable -> La3
            r5 = r9
        L56:
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L4a
            r0.L$1 = r10     // Catch: java.lang.Throwable -> L4a
            r0.label = r4     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r2 = r10.hasNext(r0)     // Catch: java.lang.Throwable -> L4a
            if (r2 != r1) goto L63
            return r1
        L63:
            r8 = r2
            r2 = r10
            r10 = r8
        L66:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L4a
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L4a
            if (r10 == 0) goto L9b
            r2.next()     // Catch: java.lang.Throwable -> L4a
            boolean r10 = r5.isEnabled$ui_release()     // Catch: java.lang.Throwable -> L4a
            if (r10 == 0) goto L7a
            r5.notifyContentCaptureChanges()     // Catch: java.lang.Throwable -> L4a
        L7a:
            boolean r10 = r5.checkingForSemanticsChanges     // Catch: java.lang.Throwable -> L4a
            if (r10 != 0) goto L87
            r5.checkingForSemanticsChanges = r4     // Catch: java.lang.Throwable -> L4a
            android.os.Handler r10 = r5.handler     // Catch: java.lang.Throwable -> L4a
            java.lang.Runnable r6 = r5.contentCaptureChangeChecker     // Catch: java.lang.Throwable -> L4a
            r10.post(r6)     // Catch: java.lang.Throwable -> L4a
        L87:
            androidx.collection.ArraySet<androidx.compose.ui.node.LayoutNode> r10 = r5.subtreeChangedLayoutNodes     // Catch: java.lang.Throwable -> L4a
            r10.clear()     // Catch: java.lang.Throwable -> L4a
            long r6 = r5.SendRecurringContentCaptureEventsIntervalMillis     // Catch: java.lang.Throwable -> L4a
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L4a
            r0.L$1 = r2     // Catch: java.lang.Throwable -> L4a
            r0.label = r3     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r10 = kotlinx.coroutines.DelayKt.delay(r6, r0)     // Catch: java.lang.Throwable -> L4a
            if (r10 != r1) goto L34
            return r1
        L9b:
            androidx.collection.ArraySet<androidx.compose.ui.node.LayoutNode> r10 = r5.subtreeChangedLayoutNodes
            r10.clear()
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        La3:
            r10 = move-exception
            r5 = r9
        La5:
            androidx.collection.ArraySet<androidx.compose.ui.node.LayoutNode> r0 = r5.subtreeChangedLayoutNodes
            r0.clear()
            throw r10
    }

    public final androidx.compose.ui.platform.coreshims.ContentCaptureSessionCompat getContentCaptureSession$ui_release() {
            r1 = this;
            androidx.compose.ui.platform.coreshims.ContentCaptureSessionCompat r0 = r1.contentCaptureSession
            return r0
    }

    public final androidx.collection.IntObjectMap<androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds> getCurrentSemanticsNodes$ui_release() {
            r2 = this;
            boolean r0 = r2.currentSemanticsNodesInvalidated
            if (r0 == 0) goto L19
            r0 = 0
            r2.currentSemanticsNodesInvalidated = r0
            androidx.compose.ui.platform.AndroidComposeView r0 = r2.view
            androidx.compose.ui.semantics.SemanticsOwner r0 = r0.getSemanticsOwner()
            androidx.collection.IntObjectMap r0 = androidx.compose.ui.platform.SemanticsUtils_androidKt.getAllUncoveredSemanticsNodesToIntObjectMap(r0)
            r2.currentSemanticsNodes = r0
            long r0 = java.lang.System.currentTimeMillis()
            r2.currentSemanticsNodesSnapshotTimestampMillis = r0
        L19:
            androidx.collection.IntObjectMap<androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds> r0 = r2.currentSemanticsNodes
            return r0
    }

    public final android.os.Handler getHandler$ui_release() {
            r1 = this;
            android.os.Handler r0 = r1.handler
            return r0
    }

    public final kotlin.jvm.functions.Function0<androidx.compose.ui.platform.coreshims.ContentCaptureSessionCompat> getOnContentCaptureSession() {
            r1 = this;
            kotlin.jvm.functions.Function0<? extends androidx.compose.ui.platform.coreshims.ContentCaptureSessionCompat> r0 = r1.onContentCaptureSession
            return r0
    }

    public final androidx.compose.ui.platform.AndroidComposeView getView() {
            r1 = this;
            androidx.compose.ui.platform.AndroidComposeView r0 = r1.view
            return r0
    }

    public final boolean isEnabled$ui_release() {
            r1 = this;
            androidx.compose.ui.contentcapture.ContentCaptureManager$Companion r0 = androidx.compose.ui.contentcapture.ContentCaptureManager.Companion
            boolean r0 = r0.isEnabled()
            if (r0 == 0) goto Le
            androidx.compose.ui.platform.coreshims.ContentCaptureSessionCompat r0 = r1.contentCaptureSession
            if (r0 == 0) goto Le
            r0 = 1
            goto Lf
        Le:
            r0 = 0
        Lf:
            return r0
    }

    public final void onClearTranslation$ui_release() {
            r1 = this;
            androidx.compose.ui.contentcapture.AndroidContentCaptureManager$TranslateStatus r0 = androidx.compose.ui.contentcapture.AndroidContentCaptureManager.TranslateStatus.SHOW_ORIGINAL
            r1.translateStatus = r0
            r1.clearTranslatedText()
            return
    }

    public final void onCreateVirtualViewTranslationRequests$ui_release(long[] r2, int[] r3, java.util.function.Consumer<android.view.translation.ViewTranslationRequest> r4) {
            r1 = this;
            androidx.compose.ui.contentcapture.AndroidContentCaptureManager$ViewTranslationHelperMethods r0 = androidx.compose.ui.contentcapture.AndroidContentCaptureManager.ViewTranslationHelperMethods.INSTANCE
            r0.onCreateVirtualViewTranslationRequests(r1, r2, r3, r4)
            return
    }

    public final void onHideTranslation$ui_release() {
            r1 = this;
            androidx.compose.ui.contentcapture.AndroidContentCaptureManager$TranslateStatus r0 = androidx.compose.ui.contentcapture.AndroidContentCaptureManager.TranslateStatus.SHOW_ORIGINAL
            r1.translateStatus = r0
            r1.hideTranslatedText()
            return
    }

    public final void onLayoutChange$ui_release(androidx.compose.ui.node.LayoutNode r2) {
            r1 = this;
            r0 = 1
            r1.currentSemanticsNodesInvalidated = r0
            boolean r0 = r1.isEnabled$ui_release()
            if (r0 == 0) goto Lc
            r1.notifySubtreeStateChangeIfNeeded(r2)
        Lc:
            return
    }

    public final void onSemanticsChange$ui_release() {
            r2 = this;
            r0 = 1
            r2.currentSemanticsNodesInvalidated = r0
            boolean r1 = r2.isEnabled$ui_release()
            if (r1 == 0) goto L16
            boolean r1 = r2.checkingForSemanticsChanges
            if (r1 != 0) goto L16
            r2.checkingForSemanticsChanges = r0
            android.os.Handler r0 = r2.handler
            java.lang.Runnable r1 = r2.contentCaptureChangeChecker
            r0.post(r1)
        L16:
            return
    }

    public final void onShowTranslation$ui_release() {
            r1 = this;
            androidx.compose.ui.contentcapture.AndroidContentCaptureManager$TranslateStatus r0 = androidx.compose.ui.contentcapture.AndroidContentCaptureManager.TranslateStatus.SHOW_TRANSLATED
            r1.translateStatus = r0
            r1.showTranslatedText()
            return
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStart(androidx.lifecycle.LifecycleOwner r1) {
            r0 = this;
            kotlin.jvm.functions.Function0<? extends androidx.compose.ui.platform.coreshims.ContentCaptureSessionCompat> r1 = r0.onContentCaptureSession
            java.lang.Object r1 = r1.invoke()
            androidx.compose.ui.platform.coreshims.ContentCaptureSessionCompat r1 = (androidx.compose.ui.platform.coreshims.ContentCaptureSessionCompat) r1
            r0.contentCaptureSession = r1
            androidx.compose.ui.platform.AndroidComposeView r1 = r0.view
            androidx.compose.ui.semantics.SemanticsOwner r1 = r1.getSemanticsOwner()
            androidx.compose.ui.semantics.SemanticsNode r1 = r1.getUnmergedRootSemanticsNode()
            r0.updateBuffersOnAppeared(r1)
            r0.notifyContentCaptureChanges()
            return
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStop(androidx.lifecycle.LifecycleOwner r1) {
            r0 = this;
            androidx.compose.ui.platform.AndroidComposeView r1 = r0.view
            androidx.compose.ui.semantics.SemanticsOwner r1 = r1.getSemanticsOwner()
            androidx.compose.ui.semantics.SemanticsNode r1 = r1.getUnmergedRootSemanticsNode()
            r0.updateBuffersOnDisappeared(r1)
            r0.notifyContentCaptureChanges()
            r1 = 0
            r0.contentCaptureSession = r1
            return
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(android.view.View r1) {
            r0 = this;
            return
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(android.view.View r2) {
            r1 = this;
            android.os.Handler r2 = r1.handler
            java.lang.Runnable r0 = r1.contentCaptureChangeChecker
            r2.removeCallbacks(r0)
            r2 = 0
            r1.contentCaptureSession = r2
            return
    }

    public final void onVirtualViewTranslationResponses$ui_release(androidx.compose.ui.contentcapture.AndroidContentCaptureManager r2, android.util.LongSparseArray<android.view.translation.ViewTranslationResponse> r3) {
            r1 = this;
            androidx.compose.ui.contentcapture.AndroidContentCaptureManager$ViewTranslationHelperMethods r0 = androidx.compose.ui.contentcapture.AndroidContentCaptureManager.ViewTranslationHelperMethods.INSTANCE
            r0.onVirtualViewTranslationResponses(r2, r3)
            return
    }

    public final void setContentCaptureSession$ui_release(androidx.compose.ui.platform.coreshims.ContentCaptureSessionCompat r1) {
            r0 = this;
            r0.contentCaptureSession = r1
            return
    }

    public final void setCurrentSemanticsNodes$ui_release(androidx.collection.IntObjectMap<androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds> r1) {
            r0 = this;
            r0.currentSemanticsNodes = r1
            return
    }

    public final void setOnContentCaptureSession(kotlin.jvm.functions.Function0<? extends androidx.compose.ui.platform.coreshims.ContentCaptureSessionCompat> r1) {
            r0 = this;
            r0.onContentCaptureSession = r1
            return
    }
}
