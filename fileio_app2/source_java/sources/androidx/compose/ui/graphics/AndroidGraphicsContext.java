package androidx.compose.ui.graphics;
/* compiled from: AndroidGraphicsContext.android.kt */
@kotlin.Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001f B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0006\u0010\u0016\u001a\u00020\bJ\u0010\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u0011H\u0016J\u0010\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Landroidx/compose/ui/graphics/AndroidGraphicsContext;", "Landroidx/compose/ui/graphics/GraphicsContext;", "ownerView", "Landroid/view/ViewGroup;", "(Landroid/view/ViewGroup;)V", "componentCallback", "Landroid/content/ComponentCallbacks2;", "componentCallbackRegistered", "", "layerManager", "Landroidx/compose/ui/graphics/layer/LayerManager;", "lock", "", "predrawListenerRegistered", "viewLayerContainer", "Landroidx/compose/ui/graphics/layer/view/DrawChildContainer;", "createGraphicsLayer", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "getUniqueDrawingId", "", "view", "Landroid/view/View;", "isLayerManagerInitialized", "obtainViewLayerContainer", "registerComponentCallback", "", "context", "Landroid/content/Context;", "releaseGraphicsLayer", "layer", "unregisterComponentCallback", "Companion", "UniqueDrawingIdApi29", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AndroidGraphicsContext implements androidx.compose.ui.graphics.GraphicsContext {
    public static final androidx.compose.ui.graphics.AndroidGraphicsContext.Companion Companion = null;
    public static final boolean enableLayerPersistence = false;
    private static boolean isRenderNodeCompatible;
    private final android.content.ComponentCallbacks2 componentCallback;
    private boolean componentCallbackRegistered;
    private final androidx.compose.ui.graphics.layer.LayerManager layerManager;
    private final java.lang.Object lock;
    private final android.view.ViewGroup ownerView;
    private boolean predrawListenerRegistered;
    private androidx.compose.ui.graphics.layer.view.DrawChildContainer viewLayerContainer;

    /* compiled from: AndroidGraphicsContext.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"androidx/compose/ui/graphics/AndroidGraphicsContext$1", "Landroid/content/ComponentCallbacks2;", "onConfigurationChanged", "", "newConfig", "Landroid/content/res/Configuration;", "onLowMemory", "onTrimMemory", "level", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: androidx.compose.ui.graphics.AndroidGraphicsContext$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class AnonymousClass1 implements android.content.ComponentCallbacks2 {
        final /* synthetic */ androidx.compose.ui.graphics.AndroidGraphicsContext this$0;

        AnonymousClass1(androidx.compose.ui.graphics.AndroidGraphicsContext r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(android.content.res.Configuration r1) {
                r0 = this;
                return
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
                r0 = this;
                return
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int r3) {
                r2 = this;
                r0 = 40
                if (r3 < r0) goto L31
                androidx.compose.ui.graphics.AndroidGraphicsContext r3 = r2.this$0
                boolean r3 = androidx.compose.ui.graphics.AndroidGraphicsContext.access$getPredrawListenerRegistered$p(r3)
                if (r3 != 0) goto L31
                androidx.compose.ui.graphics.AndroidGraphicsContext r3 = r2.this$0
                androidx.compose.ui.graphics.layer.LayerManager r3 = androidx.compose.ui.graphics.AndroidGraphicsContext.access$getLayerManager$p(r3)
                r3.destroy()
                androidx.compose.ui.graphics.AndroidGraphicsContext r3 = r2.this$0
                android.view.ViewGroup r3 = androidx.compose.ui.graphics.AndroidGraphicsContext.access$getOwnerView$p(r3)
                android.view.ViewTreeObserver r3 = r3.getViewTreeObserver()
                androidx.compose.ui.graphics.AndroidGraphicsContext$1$onTrimMemory$1 r0 = new androidx.compose.ui.graphics.AndroidGraphicsContext$1$onTrimMemory$1
                androidx.compose.ui.graphics.AndroidGraphicsContext r1 = r2.this$0
                r0.<init>(r1)
                android.view.ViewTreeObserver$OnPreDrawListener r0 = (android.view.ViewTreeObserver.OnPreDrawListener) r0
                r3.addOnPreDrawListener(r0)
                androidx.compose.ui.graphics.AndroidGraphicsContext r3 = r2.this$0
                r0 = 1
                androidx.compose.ui.graphics.AndroidGraphicsContext.access$setPredrawListenerRegistered$p(r3, r0)
            L31:
                return
        }
    }

    /* compiled from: AndroidGraphicsContext.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"androidx/compose/ui/graphics/AndroidGraphicsContext$2", "Landroid/view/View$OnAttachStateChangeListener;", "onViewAttachedToWindow", "", "v", "Landroid/view/View;", "onViewDetachedFromWindow", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: androidx.compose.ui.graphics.AndroidGraphicsContext$2  reason: invalid class name */
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class AnonymousClass2 implements android.view.View.OnAttachStateChangeListener {
        final /* synthetic */ androidx.compose.ui.graphics.AndroidGraphicsContext this$0;

        AnonymousClass2(androidx.compose.ui.graphics.AndroidGraphicsContext r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(android.view.View r2) {
                r1 = this;
                androidx.compose.ui.graphics.AndroidGraphicsContext r0 = r1.this$0
                android.content.Context r2 = r2.getContext()
                androidx.compose.ui.graphics.AndroidGraphicsContext.access$registerComponentCallback(r0, r2)
                return
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(android.view.View r2) {
                r1 = this;
                androidx.compose.ui.graphics.AndroidGraphicsContext r0 = r1.this$0
                android.content.Context r2 = r2.getContext()
                androidx.compose.ui.graphics.AndroidGraphicsContext.access$unregisterComponentCallback(r0, r2)
                androidx.compose.ui.graphics.AndroidGraphicsContext r2 = r1.this$0
                androidx.compose.ui.graphics.layer.LayerManager r2 = androidx.compose.ui.graphics.AndroidGraphicsContext.access$getLayerManager$p(r2)
                r2.destroy()
                return
        }
    }

    /* compiled from: AndroidGraphicsContext.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/graphics/AndroidGraphicsContext$Companion;", "", "()V", "enableLayerPersistence", "", "isRenderNodeCompatible", "()Z", "setRenderNodeCompatible", "(Z)V", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final boolean isRenderNodeCompatible() {
                r1 = this;
                boolean r0 = androidx.compose.ui.graphics.AndroidGraphicsContext.access$isRenderNodeCompatible$cp()
                return r0
        }

        public final void setRenderNodeCompatible(boolean r1) {
                r0 = this;
                androidx.compose.ui.graphics.AndroidGraphicsContext.access$setRenderNodeCompatible$cp(r1)
                return
        }
    }

    /* compiled from: AndroidGraphicsContext.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/graphics/AndroidGraphicsContext$UniqueDrawingIdApi29;", "", "()V", "getUniqueDrawingId", "", "view", "Landroid/view/View;", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class UniqueDrawingIdApi29 {
        public static final androidx.compose.ui.graphics.AndroidGraphicsContext.UniqueDrawingIdApi29 INSTANCE = null;

        static {
                androidx.compose.ui.graphics.AndroidGraphicsContext$UniqueDrawingIdApi29 r0 = new androidx.compose.ui.graphics.AndroidGraphicsContext$UniqueDrawingIdApi29
                r0.<init>()
                androidx.compose.ui.graphics.AndroidGraphicsContext.UniqueDrawingIdApi29.INSTANCE = r0
                return
        }

        private UniqueDrawingIdApi29() {
                r0 = this;
                r0.<init>()
                return
        }

        @kotlin.jvm.JvmStatic
        public static final long getUniqueDrawingId(android.view.View r2) {
                long r0 = r2.getUniqueDrawingId()
                return r0
        }
    }

    static {
            androidx.compose.ui.graphics.AndroidGraphicsContext$Companion r0 = new androidx.compose.ui.graphics.AndroidGraphicsContext$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.graphics.AndroidGraphicsContext.Companion = r0
            r0 = 1
            androidx.compose.ui.graphics.AndroidGraphicsContext.isRenderNodeCompatible = r0
            return
    }

    public AndroidGraphicsContext(android.view.ViewGroup r1) {
            r0 = this;
            r0.<init>()
            r0.ownerView = r1
            java.lang.Object r1 = new java.lang.Object
            r1.<init>()
            r0.lock = r1
            r1 = 0
            r0.layerManager = r1
            r0.componentCallback = r1
            return
    }

    public static final /* synthetic */ androidx.compose.ui.graphics.layer.LayerManager access$getLayerManager$p(androidx.compose.ui.graphics.AndroidGraphicsContext r0) {
            androidx.compose.ui.graphics.layer.LayerManager r0 = r0.layerManager
            return r0
    }

    public static final /* synthetic */ android.view.ViewGroup access$getOwnerView$p(androidx.compose.ui.graphics.AndroidGraphicsContext r0) {
            android.view.ViewGroup r0 = r0.ownerView
            return r0
    }

    public static final /* synthetic */ boolean access$getPredrawListenerRegistered$p(androidx.compose.ui.graphics.AndroidGraphicsContext r0) {
            boolean r0 = r0.predrawListenerRegistered
            return r0
    }

    public static final /* synthetic */ boolean access$isRenderNodeCompatible$cp() {
            boolean r0 = androidx.compose.ui.graphics.AndroidGraphicsContext.isRenderNodeCompatible
            return r0
    }

    public static final /* synthetic */ void access$registerComponentCallback(androidx.compose.ui.graphics.AndroidGraphicsContext r0, android.content.Context r1) {
            r0.registerComponentCallback(r1)
            return
    }

    public static final /* synthetic */ void access$setPredrawListenerRegistered$p(androidx.compose.ui.graphics.AndroidGraphicsContext r0, boolean r1) {
            r0.predrawListenerRegistered = r1
            return
    }

    public static final /* synthetic */ void access$setRenderNodeCompatible$cp(boolean r0) {
            androidx.compose.ui.graphics.AndroidGraphicsContext.isRenderNodeCompatible = r0
            return
    }

    public static final /* synthetic */ void access$unregisterComponentCallback(androidx.compose.ui.graphics.AndroidGraphicsContext r0, android.content.Context r1) {
            r0.unregisterComponentCallback(r1)
            return
    }

    private final long getUniqueDrawingId(android.view.View r3) {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 < r1) goto Lb
            long r0 = androidx.compose.ui.graphics.AndroidGraphicsContext.UniqueDrawingIdApi29.getUniqueDrawingId(r3)
            goto Ld
        Lb:
            r0 = -1
        Ld:
            return r0
    }

    private final androidx.compose.ui.graphics.layer.view.DrawChildContainer obtainViewLayerContainer(android.view.ViewGroup r3) {
            r2 = this;
            androidx.compose.ui.graphics.layer.view.DrawChildContainer r0 = r2.viewLayerContainer
            if (r0 != 0) goto L18
            android.content.Context r0 = r3.getContext()
            androidx.compose.ui.graphics.layer.view.ViewLayerContainer r1 = new androidx.compose.ui.graphics.layer.view.ViewLayerContainer
            r1.<init>(r0)
            r0 = r1
            androidx.compose.ui.graphics.layer.view.DrawChildContainer r0 = (androidx.compose.ui.graphics.layer.view.DrawChildContainer) r0
            r1 = r0
            android.view.View r1 = (android.view.View) r1
            r3.addView(r1)
            r2.viewLayerContainer = r0
        L18:
            return r0
    }

    private final void registerComponentCallback(android.content.Context r2) {
            r1 = this;
            boolean r0 = r1.componentCallbackRegistered
            if (r0 != 0) goto L12
            android.content.Context r2 = r2.getApplicationContext()
            android.content.ComponentCallbacks2 r0 = r1.componentCallback
            android.content.ComponentCallbacks r0 = (android.content.ComponentCallbacks) r0
            r2.registerComponentCallbacks(r0)
            r2 = 1
            r1.componentCallbackRegistered = r2
        L12:
            return
    }

    private final void unregisterComponentCallback(android.content.Context r2) {
            r1 = this;
            boolean r0 = r1.componentCallbackRegistered
            if (r0 == 0) goto L12
            android.content.Context r2 = r2.getApplicationContext()
            android.content.ComponentCallbacks2 r0 = r1.componentCallback
            android.content.ComponentCallbacks r0 = (android.content.ComponentCallbacks) r0
            r2.unregisterComponentCallbacks(r0)
            r2 = 0
            r1.componentCallbackRegistered = r2
        L12:
            return
    }

    @Override // androidx.compose.ui.graphics.GraphicsContext
    public androidx.compose.ui.graphics.layer.GraphicsLayer createGraphicsLayer() {
            r12 = this;
            java.lang.Object r0 = r12.lock
            monitor-enter(r0)
            android.view.ViewGroup r1 = r12.ownerView     // Catch: java.lang.Throwable -> L6c
            android.view.View r1 = (android.view.View) r1     // Catch: java.lang.Throwable -> L6c
            long r10 = r12.getUniqueDrawingId(r1)     // Catch: java.lang.Throwable -> L6c
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L6c
            r2 = 29
            if (r1 < r2) goto L1f
            androidx.compose.ui.graphics.layer.GraphicsLayerV29 r1 = new androidx.compose.ui.graphics.layer.GraphicsLayerV29     // Catch: java.lang.Throwable -> L6c
            r7 = 6
            r8 = 0
            r5 = 0
            r6 = 0
            r2 = r1
            r3 = r10
            r2.<init>(r3, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L6c
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r1 = (androidx.compose.ui.graphics.layer.GraphicsLayerImpl) r1     // Catch: java.lang.Throwable -> L6c
            goto L63
        L1f:
            boolean r1 = androidx.compose.ui.graphics.AndroidGraphicsContext.isRenderNodeCompatible     // Catch: java.lang.Throwable -> L6c
            if (r1 == 0) goto L4f
            androidx.compose.ui.graphics.layer.GraphicsLayerV23 r1 = new androidx.compose.ui.graphics.layer.GraphicsLayerV23     // Catch: java.lang.Throwable -> L37
            android.view.ViewGroup r2 = r12.ownerView     // Catch: java.lang.Throwable -> L37
            r3 = r2
            android.view.View r3 = (android.view.View) r3     // Catch: java.lang.Throwable -> L37
            r8 = 12
            r9 = 0
            r6 = 0
            r7 = 0
            r2 = r1
            r4 = r10
            r2.<init>(r3, r4, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L37
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r1 = (androidx.compose.ui.graphics.layer.GraphicsLayerImpl) r1     // Catch: java.lang.Throwable -> L37
            goto L63
        L37:
            r1 = 0
            androidx.compose.ui.graphics.AndroidGraphicsContext.isRenderNodeCompatible = r1     // Catch: java.lang.Throwable -> L6c
            androidx.compose.ui.graphics.layer.GraphicsViewLayer r1 = new androidx.compose.ui.graphics.layer.GraphicsViewLayer     // Catch: java.lang.Throwable -> L6c
            android.view.ViewGroup r2 = r12.ownerView     // Catch: java.lang.Throwable -> L6c
            androidx.compose.ui.graphics.layer.view.DrawChildContainer r3 = r12.obtainViewLayerContainer(r2)     // Catch: java.lang.Throwable -> L6c
            r8 = 12
            r9 = 0
            r6 = 0
            r7 = 0
            r2 = r1
            r4 = r10
            r2.<init>(r3, r4, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L6c
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r1 = (androidx.compose.ui.graphics.layer.GraphicsLayerImpl) r1     // Catch: java.lang.Throwable -> L6c
            goto L63
        L4f:
            androidx.compose.ui.graphics.layer.GraphicsViewLayer r1 = new androidx.compose.ui.graphics.layer.GraphicsViewLayer     // Catch: java.lang.Throwable -> L6c
            android.view.ViewGroup r2 = r12.ownerView     // Catch: java.lang.Throwable -> L6c
            androidx.compose.ui.graphics.layer.view.DrawChildContainer r3 = r12.obtainViewLayerContainer(r2)     // Catch: java.lang.Throwable -> L6c
            r8 = 12
            r9 = 0
            r6 = 0
            r7 = 0
            r2 = r1
            r4 = r10
            r2.<init>(r3, r4, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L6c
            androidx.compose.ui.graphics.layer.GraphicsLayerImpl r1 = (androidx.compose.ui.graphics.layer.GraphicsLayerImpl) r1     // Catch: java.lang.Throwable -> L6c
        L63:
            androidx.compose.ui.graphics.layer.GraphicsLayer r2 = new androidx.compose.ui.graphics.layer.GraphicsLayer     // Catch: java.lang.Throwable -> L6c
            androidx.compose.ui.graphics.layer.LayerManager r3 = r12.layerManager     // Catch: java.lang.Throwable -> L6c
            r2.<init>(r1, r3)     // Catch: java.lang.Throwable -> L6c
            monitor-exit(r0)
            return r2
        L6c:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    public final boolean isLayerManagerInitialized() {
            r1 = this;
            androidx.compose.ui.graphics.layer.LayerManager r0 = r1.layerManager
            if (r0 == 0) goto L9
            boolean r0 = r0.hasImageReader()
            goto La
        L9:
            r0 = 0
        La:
            return r0
    }

    @Override // androidx.compose.ui.graphics.GraphicsContext
    public void releaseGraphicsLayer(androidx.compose.ui.graphics.layer.GraphicsLayer r2) {
            r1 = this;
            java.lang.Object r0 = r1.lock
            monitor-enter(r0)
            r2.release$ui_graphics_release()     // Catch: java.lang.Throwable -> La
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> La
            monitor-exit(r0)
            return
        La:
            r2 = move-exception
            monitor-exit(r0)
            throw r2
    }
}
