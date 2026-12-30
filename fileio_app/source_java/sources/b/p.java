package b;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class p extends Q0.b implements androidx.lifecycle.U, androidx.lifecycle.InterfaceC0250j, k1.InterfaceC0413g, b.H, e.l {
    private static final java.lang.String ACTIVITY_RESULT_TAG = "android:support:activity-result";
    private static final b.C0269h Companion = null;
    private androidx.lifecycle.T _viewModelStore;
    private final e.AbstractC0316k activityResultRegistry;
    private int contentLayoutId;
    private final d.C0299a contextAwareHelper;
    private final r1.InterfaceC0862d defaultViewModelProviderFactory$delegate;
    private boolean dispatchingOnMultiWindowModeChanged;
    private boolean dispatchingOnPictureInPictureModeChanged;
    private final r1.InterfaceC0862d fullyDrawnReporter$delegate;
    private final Y0.C0185h menuHostHelper;
    private final java.util.concurrent.atomic.AtomicInteger nextLocalRequestCode;
    private final r1.InterfaceC0862d onBackPressedDispatcher$delegate;
    private final java.util.concurrent.CopyOnWriteArrayList<X0.a> onConfigurationChangedListeners;
    private final java.util.concurrent.CopyOnWriteArrayList<X0.a> onMultiWindowModeChangedListeners;
    private final java.util.concurrent.CopyOnWriteArrayList<X0.a> onNewIntentListeners;
    private final java.util.concurrent.CopyOnWriteArrayList<X0.a> onPictureInPictureModeChangedListeners;
    private final java.util.concurrent.CopyOnWriteArrayList<X0.a> onTrimMemoryListeners;
    private final java.util.concurrent.CopyOnWriteArrayList<java.lang.Runnable> onUserLeaveHintListeners;
    private final b.InterfaceExecutorC0271j reportFullyDrawnExecutor;
    private final k1.C0412f savedStateRegistryController;

    static {
            b.h r0 = new b.h
            r0.<init>()
            b.p.Companion = r0
            return
    }

    public p() {
            r5 = this;
            r5.<init>()
            d.a r0 = new d.a
            r0.<init>()
            r5.contextAwareHelper = r0
            Y0.h r0 = new Y0.h
            b.d r1 = new b.d
            r2 = r5
            com.guild.glory.updated.dbs3.MainActivity r2 = (com.guild.glory.updated.dbs3.MainActivity) r2
            r3 = 0
            r1.<init>(r2, r3)
            r0.<init>(r1)
            r5.menuHostHelper = r0
            k1.f r0 = new k1.f
            r0.<init>(r5)
            r5.savedStateRegistryController = r0
            b.k r1 = new b.k
            r1.<init>(r2)
            r5.reportFullyDrawnExecutor = r1
            b.o r1 = new b.o
            r3 = 2
            r1.<init>(r2, r3)
            r1.k r1 = Y.h.z(r1)
            r5.fullyDrawnReporter$delegate = r1
            java.util.concurrent.atomic.AtomicInteger r1 = new java.util.concurrent.atomic.AtomicInteger
            r1.<init>()
            r5.nextLocalRequestCode = r1
            b.n r1 = new b.n
            r1.<init>(r2)
            r5.activityResultRegistry = r1
            java.util.concurrent.CopyOnWriteArrayList r1 = new java.util.concurrent.CopyOnWriteArrayList
            r1.<init>()
            r5.onConfigurationChangedListeners = r1
            java.util.concurrent.CopyOnWriteArrayList r1 = new java.util.concurrent.CopyOnWriteArrayList
            r1.<init>()
            r5.onTrimMemoryListeners = r1
            java.util.concurrent.CopyOnWriteArrayList r1 = new java.util.concurrent.CopyOnWriteArrayList
            r1.<init>()
            r5.onNewIntentListeners = r1
            java.util.concurrent.CopyOnWriteArrayList r1 = new java.util.concurrent.CopyOnWriteArrayList
            r1.<init>()
            r5.onMultiWindowModeChangedListeners = r1
            java.util.concurrent.CopyOnWriteArrayList r1 = new java.util.concurrent.CopyOnWriteArrayList
            r1.<init>()
            r5.onPictureInPictureModeChangedListeners = r1
            java.util.concurrent.CopyOnWriteArrayList r1 = new java.util.concurrent.CopyOnWriteArrayList
            r1.<init>()
            r5.onUserLeaveHintListeners = r1
            androidx.lifecycle.p r1 = r5.getLifecycle()
            if (r1 == 0) goto L10e
            androidx.lifecycle.p r1 = r5.getLifecycle()
            b.e r3 = new b.e
            r4 = 0
            r3.<init>(r2, r4)
            r1.a(r3)
            androidx.lifecycle.p r1 = r5.getLifecycle()
            b.e r3 = new b.e
            r4 = 1
            r3.<init>(r2, r4)
            r1.a(r3)
            androidx.lifecycle.p r1 = r5.getLifecycle()
            k1.b r3 = new k1.b
            r4 = 3
            r3.<init>(r4, r2)
            r1.a(r3)
            r0.a()
            androidx.lifecycle.p r0 = r5.getLifecycle()
            androidx.lifecycle.w r0 = (androidx.lifecycle.w) r0
            androidx.lifecycle.o r0 = r0.f3678c
            androidx.lifecycle.o r1 = androidx.lifecycle.EnumC0255o.f3668e
            if (r0 == r1) goto Lb5
            androidx.lifecycle.o r1 = androidx.lifecycle.EnumC0255o.f3669f
            if (r0 != r1) goto Lad
            goto Lb5
        Lad:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Failed requirement."
            r0.<init>(r1)
            throw r0
        Lb5:
            k1.e r0 = r5.getSavedStateRegistry()
            k1.d r0 = r0.b()
            if (r0 != 0) goto Lde
            androidx.lifecycle.K r0 = new androidx.lifecycle.K
            k1.e r1 = r5.getSavedStateRegistry()
            r0.<init>(r1, r5)
            k1.e r1 = r5.getSavedStateRegistry()
            java.lang.String r3 = "androidx.lifecycle.internal.SavedStateHandlesProvider"
            r1.c(r3, r0)
            androidx.lifecycle.p r1 = r5.getLifecycle()
            k1.b r3 = new k1.b
            r4 = 2
            r3.<init>(r4, r0)
            r1.a(r3)
        Lde:
            k1.e r0 = r5.getSavedStateRegistry()
            androidx.lifecycle.F r1 = new androidx.lifecycle.F
            r3 = 1
            r1.<init>(r3, r2)
            java.lang.String r3 = "android:support:activity-result"
            r0.c(r3, r1)
            b.f r0 = new b.f
            r0.<init>(r2)
            r5.addOnContextAvailableListener(r0)
            b.o r0 = new b.o
            r1 = 0
            r0.<init>(r2, r1)
            r1.k r0 = Y.h.z(r0)
            r5.defaultViewModelProviderFactory$delegate = r0
            b.o r0 = new b.o
            r1 = 3
            r0.<init>(r2, r1)
            r1.k r0 = Y.h.z(r0)
            r5.onBackPressedDispatcher$delegate = r0
            return
        L10e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization."
            r0.<init>(r1)
            throw r0
    }

    public static void a(com.guild.glory.updated.dbs3.MainActivity r9, b.p r10) {
            java.lang.String r0 = "it"
            D1.i.e(r10, r0)
            k1.e r10 = r9.getSavedStateRegistry()
            java.lang.String r0 = "android:support:activity-result"
            android.os.Bundle r10 = r10.a(r0)
            if (r10 == 0) goto L96
            e.k r9 = r9.activityResultRegistry
            r9.getClass()
            java.lang.String r0 = "KEY_COMPONENT_ACTIVITY_REGISTERED_RCS"
            java.util.ArrayList r0 = r10.getIntegerArrayList(r0)
            java.lang.String r1 = "KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS"
            java.util.ArrayList r1 = r10.getStringArrayList(r1)
            if (r1 == 0) goto L96
            if (r0 != 0) goto L27
            goto L96
        L27:
            java.lang.String r2 = "KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS"
            java.util.ArrayList r2 = r10.getStringArrayList(r2)
            if (r2 == 0) goto L34
            java.util.ArrayList r3 = r9.f3993d
            r3.addAll(r2)
        L34:
            java.lang.String r2 = "KEY_COMPONENT_ACTIVITY_PENDING_RESULT"
            android.os.Bundle r10 = r10.getBundle(r2)
            android.os.Bundle r2 = r9.f3996g
            if (r10 == 0) goto L41
            r2.putAll(r10)
        L41:
            int r10 = r1.size()
            r3 = 0
        L46:
            if (r3 >= r10) goto L96
            java.lang.Object r4 = r1.get(r3)
            java.lang.String r4 = (java.lang.String) r4
            java.util.LinkedHashMap r5 = r9.f3991b
            boolean r6 = r5.containsKey(r4)
            java.util.LinkedHashMap r7 = r9.f3990a
            if (r6 == 0) goto L6b
            java.lang.Object r6 = r5.remove(r4)
            java.lang.Integer r6 = (java.lang.Integer) r6
            boolean r4 = r2.containsKey(r4)
            if (r4 != 0) goto L6b
            java.util.Map r4 = D1.w.c(r7)
            r4.remove(r6)
        L6b:
            java.lang.Object r4 = r0.get(r3)
            java.lang.String r6 = "rcs[i]"
            D1.i.d(r4, r6)
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            java.lang.Object r6 = r1.get(r3)
            java.lang.String r8 = "keys[i]"
            D1.i.d(r6, r8)
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Integer r8 = java.lang.Integer.valueOf(r4)
            r7.put(r8, r6)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r5.put(r6, r4)
            int r3 = r3 + 1
            goto L46
        L96:
            return
    }

    public static final void access$addObserverForBackInvoker(b.p r3, b.F r4) {
            androidx.lifecycle.p r0 = r3.getLifecycle()
            Y0.e r1 = new Y0.e
            r2 = 1
            r1.<init>(r4, r2, r3)
            r0.a(r1)
            return
    }

    public static final void access$ensureViewModelStore(b.p r1) {
            androidx.lifecycle.T r0 = r1._viewModelStore
            if (r0 != 0) goto L1b
            java.lang.Object r0 = r1.getLastNonConfigurationInstance()
            b.i r0 = (b.C0270i) r0
            if (r0 == 0) goto L10
            androidx.lifecycle.T r0 = r0.f3723b
            r1._viewModelStore = r0
        L10:
            androidx.lifecycle.T r0 = r1._viewModelStore
            if (r0 != 0) goto L1b
            androidx.lifecycle.T r0 = new androidx.lifecycle.T
            r0.<init>()
            r1._viewModelStore = r0
        L1b:
            return
    }

    public static final /* synthetic */ b.InterfaceExecutorC0271j access$getReportFullyDrawnExecutor$p(b.p r0) {
            b.j r0 = r0.reportFullyDrawnExecutor
            return r0
    }

    public static final /* synthetic */ void access$onBackPressed$s1027565324(b.p r0) {
            super.onBackPressed()
            return
    }

    public static void b(com.guild.glory.updated.dbs3.MainActivity r1, androidx.lifecycle.InterfaceC0260u r2, androidx.lifecycle.EnumC0254n r3) {
            androidx.lifecycle.n r2 = androidx.lifecycle.EnumC0254n.ON_DESTROY
            if (r3 != r2) goto L50
            d.a r2 = r1.contextAwareHelper
            r3 = 0
            r2.f3970b = r3
            boolean r2 = r1.isChangingConfigurations()
            if (r2 != 0) goto L30
            androidx.lifecycle.T r2 = r1.getViewModelStore()
            java.util.LinkedHashMap r2 = r2.f3648a
            java.util.Collection r3 = r2.values()
            java.util.Iterator r3 = r3.iterator()
        L1d:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L2d
            java.lang.Object r0 = r3.next()
            androidx.lifecycle.O r0 = (androidx.lifecycle.O) r0
            r0.b()
            goto L1d
        L2d:
            r2.clear()
        L30:
            b.j r1 = r1.reportFullyDrawnExecutor
            b.k r1 = (b.k) r1
            com.guild.glory.updated.dbs3.MainActivity r2 = r1.f3727g
            android.view.Window r3 = r2.getWindow()
            android.view.View r3 = r3.getDecorView()
            r3.removeCallbacks(r1)
            android.view.Window r2 = r2.getWindow()
            android.view.View r2 = r2.getDecorView()
            android.view.ViewTreeObserver r2 = r2.getViewTreeObserver()
            r2.removeOnDrawListener(r1)
        L50:
            return
    }

    public static android.os.Bundle c(com.guild.glory.updated.dbs3.MainActivity r4) {
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            e.k r4 = r4.activityResultRegistry
            r4.getClass()
            java.util.ArrayList r1 = new java.util.ArrayList
            java.util.LinkedHashMap r2 = r4.f3991b
            java.util.Collection r3 = r2.values()
            r1.<init>(r3)
            java.lang.String r3 = "KEY_COMPONENT_ACTIVITY_REGISTERED_RCS"
            r0.putIntegerArrayList(r3, r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            java.util.Set r2 = r2.keySet()
            java.util.Collection r2 = (java.util.Collection) r2
            r1.<init>(r2)
            java.lang.String r2 = "KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS"
            r0.putStringArrayList(r2, r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            java.util.ArrayList r2 = r4.f3993d
            r1.<init>(r2)
            java.lang.String r2 = "KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS"
            r0.putStringArrayList(r2, r1)
            android.os.Bundle r1 = new android.os.Bundle
            android.os.Bundle r4 = r4.f3996g
            r1.<init>(r4)
            java.lang.String r4 = "KEY_COMPONENT_ACTIVITY_PENDING_RESULT"
            r0.putBundle(r4, r1)
            return r0
    }

    public static /* synthetic */ void getOnBackPressedDispatcher$annotations() {
            return
    }

    @Override // android.app.Activity
    public void addContentView(android.view.View r4, android.view.ViewGroup.LayoutParams r5) {
            r3 = this;
            r3.initializeViewTreeOwners()
            b.j r0 = r3.reportFullyDrawnExecutor
            android.view.Window r1 = r3.getWindow()
            android.view.View r1 = r1.getDecorView()
            java.lang.String r2 = "window.decorView"
            D1.i.d(r1, r2)
            b.k r0 = (b.k) r0
            r0.a(r1)
            super.addContentView(r4, r5)
            return
    }

    public void addMenuProvider(Y0.InterfaceC0186i r3) {
            r2 = this;
            java.lang.String r0 = "provider"
            D1.i.e(r3, r0)
            Y0.h r3 = r2.menuHostHelper
            java.util.concurrent.CopyOnWriteArrayList r0 = r3.f3166b
            r1 = 0
            r0.add(r1)
            b.d r3 = r3.f3165a
            r3.run()
            return
    }

    public void addMenuProvider(Y0.InterfaceC0186i r7, androidx.lifecycle.InterfaceC0260u r8) {
            r6 = this;
            java.lang.String r0 = "provider"
            D1.i.e(r7, r0)
            java.lang.String r0 = "owner"
            D1.i.e(r8, r0)
            Y0.h r0 = r6.menuHostHelper
            java.util.concurrent.CopyOnWriteArrayList r1 = r0.f3166b
            r2 = 0
            r1.add(r2)
            b.d r1 = r0.f3165a
            r1.run()
            androidx.lifecycle.p r8 = r8.getLifecycle()
            java.util.HashMap r1 = r0.f3167c
            java.lang.Object r3 = r1.remove(r7)
            Y0.g r3 = (Y0.C0184g) r3
            if (r3 == 0) goto L2e
            androidx.lifecycle.p r4 = r3.f3163a
            androidx.lifecycle.s r5 = r3.f3164b
            r4.b(r5)
            r3.f3164b = r2
        L2e:
            Y0.f r2 = new Y0.f
            r3 = 0
            r2.<init>(r3, r0)
            Y0.g r0 = new Y0.g
            r0.<init>(r8, r2)
            r1.put(r7, r0)
            return
    }

    public void addMenuProvider(Y0.InterfaceC0186i r6, androidx.lifecycle.InterfaceC0260u r7, androidx.lifecycle.EnumC0255o r8) {
            r5 = this;
            java.lang.String r0 = "provider"
            D1.i.e(r6, r0)
            java.lang.String r0 = "owner"
            D1.i.e(r7, r0)
            java.lang.String r0 = "state"
            D1.i.e(r8, r0)
            Y0.h r0 = r5.menuHostHelper
            r0.getClass()
            androidx.lifecycle.p r7 = r7.getLifecycle()
            java.util.HashMap r1 = r0.f3167c
            java.lang.Object r2 = r1.remove(r6)
            Y0.g r2 = (Y0.C0184g) r2
            if (r2 == 0) goto L2c
            androidx.lifecycle.p r3 = r2.f3163a
            androidx.lifecycle.s r4 = r2.f3164b
            r3.b(r4)
            r3 = 0
            r2.f3164b = r3
        L2c:
            Y0.e r2 = new Y0.e
            r3 = 0
            r2.<init>(r0, r3, r8)
            Y0.g r8 = new Y0.g
            r8.<init>(r7, r2)
            r1.put(r6, r8)
            return
    }

    public final void addOnConfigurationChangedListener(X0.a r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            D1.i.e(r2, r0)
            java.util.concurrent.CopyOnWriteArrayList<X0.a> r0 = r1.onConfigurationChangedListeners
            r0.add(r2)
            return
    }

    public final void addOnContextAvailableListener(d.InterfaceC0300b r4) {
            r3 = this;
            java.lang.String r0 = "listener"
            D1.i.e(r4, r0)
            d.a r0 = r3.contextAwareHelper
            r0.getClass()
            b.p r1 = r0.f3970b
            if (r1 == 0) goto L16
            r2 = r4
            b.f r2 = (b.C0267f) r2
            com.guild.glory.updated.dbs3.MainActivity r2 = r2.f3720a
            a(r2, r1)
        L16:
            java.util.concurrent.CopyOnWriteArraySet r0 = r0.f3969a
            r0.add(r4)
            return
    }

    public final void addOnMultiWindowModeChangedListener(X0.a r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            D1.i.e(r2, r0)
            java.util.concurrent.CopyOnWriteArrayList<X0.a> r0 = r1.onMultiWindowModeChangedListeners
            r0.add(r2)
            return
    }

    public final void addOnNewIntentListener(X0.a r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            D1.i.e(r2, r0)
            java.util.concurrent.CopyOnWriteArrayList<X0.a> r0 = r1.onNewIntentListeners
            r0.add(r2)
            return
    }

    public final void addOnPictureInPictureModeChangedListener(X0.a r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            D1.i.e(r2, r0)
            java.util.concurrent.CopyOnWriteArrayList<X0.a> r0 = r1.onPictureInPictureModeChangedListeners
            r0.add(r2)
            return
    }

    public final void addOnTrimMemoryListener(X0.a r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            D1.i.e(r2, r0)
            java.util.concurrent.CopyOnWriteArrayList<X0.a> r0 = r1.onTrimMemoryListeners
            r0.add(r2)
            return
    }

    public final void addOnUserLeaveHintListener(java.lang.Runnable r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            D1.i.e(r2, r0)
            java.util.concurrent.CopyOnWriteArrayList<java.lang.Runnable> r0 = r1.onUserLeaveHintListeners
            r0.add(r2)
            return
    }

    @Override // e.l
    public final e.AbstractC0316k getActivityResultRegistry() {
            r1 = this;
            e.k r0 = r1.activityResultRegistry
            return r0
    }

    @Override // androidx.lifecycle.InterfaceC0250j
    public g1.AbstractC0353b getDefaultViewModelCreationExtras() {
            r5 = this;
            g1.c r0 = new g1.c
            g1.a r1 = g1.C0352a.f4168b
            r0.<init>(r1)
            android.app.Application r1 = r5.getApplication()
            java.util.LinkedHashMap r2 = r0.f4169a
            if (r1 == 0) goto L1d
            E0.a r1 = androidx.lifecycle.P.f3645d
            android.app.Application r3 = r5.getApplication()
            java.lang.String r4 = "application"
            D1.i.d(r3, r4)
            r2.put(r1, r3)
        L1d:
            E0.a r1 = androidx.lifecycle.J.f3627a
            r2.put(r1, r5)
            E0.a r1 = androidx.lifecycle.J.f3628b
            r2.put(r1, r5)
            android.content.Intent r1 = r5.getIntent()
            if (r1 == 0) goto L32
            android.os.Bundle r1 = r1.getExtras()
            goto L33
        L32:
            r1 = 0
        L33:
            if (r1 == 0) goto L3a
            E0.a r3 = androidx.lifecycle.J.f3629c
            r2.put(r3, r1)
        L3a:
            return r0
    }

    @Override // androidx.lifecycle.InterfaceC0250j
    public androidx.lifecycle.Q getDefaultViewModelProviderFactory() {
            r1 = this;
            r1.d r0 = r1.defaultViewModelProviderFactory$delegate
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.Q r0 = (androidx.lifecycle.Q) r0
            return r0
    }

    public b.w getFullyDrawnReporter() {
            r1 = this;
            r1.d r0 = r1.fullyDrawnReporter$delegate
            java.lang.Object r0 = r0.getValue()
            b.w r0 = (b.w) r0
            return r0
    }

    @r1.InterfaceC0859a
    public java.lang.Object getLastCustomNonConfigurationInstance() {
            r1 = this;
            java.lang.Object r0 = r1.getLastNonConfigurationInstance()
            b.i r0 = (b.C0270i) r0
            if (r0 == 0) goto Lb
            java.lang.Object r0 = r0.f3722a
            goto Lc
        Lb:
            r0 = 0
        Lc:
            return r0
    }

    @Override // Q0.b, androidx.lifecycle.InterfaceC0260u
    public androidx.lifecycle.AbstractC0256p getLifecycle() {
            r1 = this;
            androidx.lifecycle.p r0 = super.getLifecycle()
            return r0
    }

    @Override // b.H
    public final b.F getOnBackPressedDispatcher() {
            r1 = this;
            r1.d r0 = r1.onBackPressedDispatcher$delegate
            java.lang.Object r0 = r0.getValue()
            b.F r0 = (b.F) r0
            return r0
    }

    @Override // k1.InterfaceC0413g
    public final k1.C0411e getSavedStateRegistry() {
            r1 = this;
            k1.f r0 = r1.savedStateRegistryController
            k1.e r0 = r0.f4508b
            return r0
    }

    @Override // androidx.lifecycle.U
    public androidx.lifecycle.T getViewModelStore() {
            r2 = this;
            android.app.Application r0 = r2.getApplication()
            if (r0 == 0) goto L27
            androidx.lifecycle.T r0 = r2._viewModelStore
            if (r0 != 0) goto L21
            java.lang.Object r0 = r2.getLastNonConfigurationInstance()
            b.i r0 = (b.C0270i) r0
            if (r0 == 0) goto L16
            androidx.lifecycle.T r0 = r0.f3723b
            r2._viewModelStore = r0
        L16:
            androidx.lifecycle.T r0 = r2._viewModelStore
            if (r0 != 0) goto L21
            androidx.lifecycle.T r0 = new androidx.lifecycle.T
            r0.<init>()
            r2._viewModelStore = r0
        L21:
            androidx.lifecycle.T r0 = r2._viewModelStore
            D1.i.b(r0)
            return r0
        L27:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call."
            r0.<init>(r1)
            throw r0
    }

    public void initializeViewTreeOwners() {
            r3 = this;
            android.view.Window r0 = r3.getWindow()
            android.view.View r0 = r0.getDecorView()
            java.lang.String r1 = "window.decorView"
            D1.i.d(r0, r1)
            androidx.lifecycle.J.h(r0, r3)
            android.view.Window r0 = r3.getWindow()
            android.view.View r0 = r0.getDecorView()
            D1.i.d(r0, r1)
            r2 = 2131034198(0x7f050056, float:1.7678907E38)
            r0.setTag(r2, r3)
            android.view.Window r0 = r3.getWindow()
            android.view.View r0 = r0.getDecorView()
            D1.i.d(r0, r1)
            r2 = 2131034197(0x7f050055, float:1.7678905E38)
            r0.setTag(r2, r3)
            android.view.Window r0 = r3.getWindow()
            android.view.View r0 = r0.getDecorView()
            D1.i.d(r0, r1)
            r2 = 2131034196(0x7f050054, float:1.7678903E38)
            r0.setTag(r2, r3)
            android.view.Window r0 = r3.getWindow()
            android.view.View r0 = r0.getDecorView()
            D1.i.d(r0, r1)
            r1 = 2131034175(0x7f05003f, float:1.767886E38)
            r0.setTag(r1, r3)
            return
    }

    public void invalidateMenu() {
            r0 = this;
            r0.invalidateOptionsMenu()
            return
    }

    @Override // android.app.Activity
    @r1.InterfaceC0859a
    public void onActivityResult(int r2, int r3, android.content.Intent r4) {
            r1 = this;
            e.k r0 = r1.activityResultRegistry
            boolean r0 = r0.a(r2, r3, r4)
            if (r0 != 0) goto Lb
            super.onActivityResult(r2, r3, r4)
        Lb:
            return
    }

    @Override // android.app.Activity
    @r1.InterfaceC0859a
    public void onBackPressed() {
            r1 = this;
            b.F r0 = r1.getOnBackPressedDispatcher()
            r0.c()
            return
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(android.content.res.Configuration r3) {
            r2 = this;
            java.lang.String r0 = "newConfig"
            D1.i.e(r3, r0)
            super.onConfigurationChanged(r3)
            java.util.concurrent.CopyOnWriteArrayList<X0.a> r0 = r2.onConfigurationChangedListeners
            java.util.Iterator r0 = r0.iterator()
        Le:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1e
            java.lang.Object r1 = r0.next()
            X0.a r1 = (X0.a) r1
            r1.a(r3)
            goto Le
        L1e:
            return
    }

    @Override // Q0.b, android.app.Activity
    public void onCreate(android.os.Bundle r3) {
            r2 = this;
            k1.f r0 = r2.savedStateRegistryController
            r0.b(r3)
            d.a r0 = r2.contextAwareHelper
            r0.getClass()
            r0.f3970b = r2
            java.util.concurrent.CopyOnWriteArraySet r0 = r0.f3969a
            java.util.Iterator r0 = r0.iterator()
        L12:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L26
            java.lang.Object r1 = r0.next()
            d.b r1 = (d.InterfaceC0300b) r1
            b.f r1 = (b.C0267f) r1
            com.guild.glory.updated.dbs3.MainActivity r1 = r1.f3720a
            a(r1, r2)
            goto L12
        L26:
            super.onCreate(r3)
            int r3 = androidx.lifecycle.E.f3614e
            androidx.lifecycle.C.b(r2)
            int r3 = r2.contentLayoutId
            if (r3 == 0) goto L35
            r2.setContentView(r3)
        L35:
            return
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int r2, android.view.Menu r3) {
            r1 = this;
            java.lang.String r0 = "menu"
            D1.i.e(r3, r0)
            if (r2 != 0) goto L29
            super.onCreatePanelMenu(r2, r3)
            Y0.h r2 = r1.menuHostHelper
            r1.getMenuInflater()
            java.util.concurrent.CopyOnWriteArrayList r2 = r2.f3166b
            java.util.Iterator r2 = r2.iterator()
            boolean r3 = r2.hasNext()
            if (r3 != 0) goto L1c
            goto L29
        L1c:
            java.lang.Object r2 = r2.next()
            r2.getClass()
            java.lang.ClassCastException r2 = new java.lang.ClassCastException
            r2.<init>()
            throw r2
        L29:
            r2 = 1
            return r2
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int r2, android.view.MenuItem r3) {
            r1 = this;
            java.lang.String r0 = "item"
            D1.i.e(r3, r0)
            boolean r3 = super.onMenuItemSelected(r2, r3)
            if (r3 == 0) goto Ld
            r2 = 1
            return r2
        Ld:
            if (r2 != 0) goto L2b
            Y0.h r2 = r1.menuHostHelper
            java.util.concurrent.CopyOnWriteArrayList r2 = r2.f3166b
            java.util.Iterator r2 = r2.iterator()
            boolean r3 = r2.hasNext()
            if (r3 != 0) goto L1e
            goto L2b
        L1e:
            java.lang.Object r2 = r2.next()
            r2.getClass()
            java.lang.ClassCastException r2 = new java.lang.ClassCastException
            r2.<init>()
            throw r2
        L2b:
            r2 = 0
            return r2
    }

    @Override // android.app.Activity
    @r1.InterfaceC0859a
    public void onMultiWindowModeChanged(boolean r4) {
            r3 = this;
            boolean r4 = r3.dispatchingOnMultiWindowModeChanged
            if (r4 == 0) goto L5
            return
        L5:
            java.util.concurrent.CopyOnWriteArrayList<X0.a> r4 = r3.onMultiWindowModeChangedListeners
            java.util.Iterator r4 = r4.iterator()
        Lb:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L21
            java.lang.Object r0 = r4.next()
            X0.a r0 = (X0.a) r0
            E0.a r1 = new E0.a
            r2 = 6
            r1.<init>(r2)
            r0.a(r1)
            goto Lb
        L21:
            return
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean r3, android.content.res.Configuration r4) {
            r2 = this;
            java.lang.String r0 = "newConfig"
            D1.i.e(r4, r0)
            r0 = 1
            r2.dispatchingOnMultiWindowModeChanged = r0
            r0 = 0
            super.onMultiWindowModeChanged(r3, r4)     // Catch: java.lang.Throwable -> L2b
            r2.dispatchingOnMultiWindowModeChanged = r0
            java.util.concurrent.CopyOnWriteArrayList<X0.a> r3 = r2.onMultiWindowModeChangedListeners
            java.util.Iterator r3 = r3.iterator()
        L14:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L2a
            java.lang.Object r4 = r3.next()
            X0.a r4 = (X0.a) r4
            E0.a r0 = new E0.a
            r1 = 6
            r0.<init>(r1)
            r4.a(r0)
            goto L14
        L2a:
            return
        L2b:
            r3 = move-exception
            r2.dispatchingOnMultiWindowModeChanged = r0
            throw r3
    }

    @Override // android.app.Activity
    public void onNewIntent(android.content.Intent r3) {
            r2 = this;
            java.lang.String r0 = "intent"
            D1.i.e(r3, r0)
            super.onNewIntent(r3)
            java.util.concurrent.CopyOnWriteArrayList<X0.a> r0 = r2.onNewIntentListeners
            java.util.Iterator r0 = r0.iterator()
        Le:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1e
            java.lang.Object r1 = r0.next()
            X0.a r1 = (X0.a) r1
            r1.a(r3)
            goto Le
        L1e:
            return
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int r3, android.view.Menu r4) {
            r2 = this;
            java.lang.String r0 = "menu"
            D1.i.e(r4, r0)
            Y0.h r0 = r2.menuHostHelper
            java.util.concurrent.CopyOnWriteArrayList r0 = r0.f3166b
            java.util.Iterator r0 = r0.iterator()
            boolean r1 = r0.hasNext()
            if (r1 != 0) goto L17
            super.onPanelClosed(r3, r4)
            return
        L17:
            java.lang.Object r3 = r0.next()
            r3.getClass()
            java.lang.ClassCastException r3 = new java.lang.ClassCastException
            r3.<init>()
            throw r3
    }

    @Override // android.app.Activity
    @r1.InterfaceC0859a
    public void onPictureInPictureModeChanged(boolean r4) {
            r3 = this;
            boolean r4 = r3.dispatchingOnPictureInPictureModeChanged
            if (r4 == 0) goto L5
            return
        L5:
            java.util.concurrent.CopyOnWriteArrayList<X0.a> r4 = r3.onPictureInPictureModeChangedListeners
            java.util.Iterator r4 = r4.iterator()
        Lb:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L21
            java.lang.Object r0 = r4.next()
            X0.a r0 = (X0.a) r0
            E0.a r1 = new E0.a
            r2 = 7
            r1.<init>(r2)
            r0.a(r1)
            goto Lb
        L21:
            return
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean r3, android.content.res.Configuration r4) {
            r2 = this;
            java.lang.String r0 = "newConfig"
            D1.i.e(r4, r0)
            r0 = 1
            r2.dispatchingOnPictureInPictureModeChanged = r0
            r0 = 0
            super.onPictureInPictureModeChanged(r3, r4)     // Catch: java.lang.Throwable -> L2b
            r2.dispatchingOnPictureInPictureModeChanged = r0
            java.util.concurrent.CopyOnWriteArrayList<X0.a> r3 = r2.onPictureInPictureModeChangedListeners
            java.util.Iterator r3 = r3.iterator()
        L14:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L2a
            java.lang.Object r4 = r3.next()
            X0.a r4 = (X0.a) r4
            E0.a r0 = new E0.a
            r1 = 7
            r0.<init>(r1)
            r4.a(r0)
            goto L14
        L2a:
            return
        L2b:
            r3 = move-exception
            r2.dispatchingOnPictureInPictureModeChanged = r0
            throw r3
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int r2, android.view.View r3, android.view.Menu r4) {
            r1 = this;
            java.lang.String r0 = "menu"
            D1.i.e(r4, r0)
            if (r2 != 0) goto L26
            super.onPreparePanel(r2, r3, r4)
            Y0.h r2 = r1.menuHostHelper
            java.util.concurrent.CopyOnWriteArrayList r2 = r2.f3166b
            java.util.Iterator r2 = r2.iterator()
            boolean r3 = r2.hasNext()
            if (r3 != 0) goto L19
            goto L26
        L19:
            java.lang.Object r2 = r2.next()
            r2.getClass()
            java.lang.ClassCastException r2 = new java.lang.ClassCastException
            r2.<init>()
            throw r2
        L26:
            r2 = 1
            return r2
    }

    @Override // android.app.Activity
    @r1.InterfaceC0859a
    public void onRequestPermissionsResult(int r4, java.lang.String[] r5, int[] r6) {
            r3 = this;
            java.lang.String r0 = "permissions"
            D1.i.e(r5, r0)
            java.lang.String r0 = "grantResults"
            D1.i.e(r6, r0)
            e.k r0 = r3.activityResultRegistry
            android.content.Intent r1 = new android.content.Intent
            r1.<init>()
            java.lang.String r2 = "androidx.activity.result.contract.extra.PERMISSIONS"
            android.content.Intent r1 = r1.putExtra(r2, r5)
            java.lang.String r2 = "androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS"
            android.content.Intent r1 = r1.putExtra(r2, r6)
            r2 = -1
            boolean r0 = r0.a(r4, r2, r1)
            if (r0 != 0) goto L27
            super.onRequestPermissionsResult(r4, r5, r6)
        L27:
            return
    }

    @r1.InterfaceC0859a
    public java.lang.Object onRetainCustomNonConfigurationInstance() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // android.app.Activity
    public final java.lang.Object onRetainNonConfigurationInstance() {
            r3 = this;
            java.lang.Object r0 = r3.onRetainCustomNonConfigurationInstance()
            androidx.lifecycle.T r1 = r3._viewModelStore
            if (r1 != 0) goto L12
            java.lang.Object r2 = r3.getLastNonConfigurationInstance()
            b.i r2 = (b.C0270i) r2
            if (r2 == 0) goto L12
            androidx.lifecycle.T r1 = r2.f3723b
        L12:
            if (r1 != 0) goto L18
            if (r0 != 0) goto L18
            r0 = 0
            return r0
        L18:
            b.i r2 = new b.i
            r2.<init>()
            r2.f3722a = r0
            r2.f3723b = r1
            return r2
    }

    @Override // Q0.b, android.app.Activity
    public void onSaveInstanceState(android.os.Bundle r4) {
            r3 = this;
            java.lang.String r0 = "outState"
            D1.i.e(r4, r0)
            androidx.lifecycle.p r0 = r3.getLifecycle()
            boolean r0 = r0 instanceof androidx.lifecycle.w
            if (r0 == 0) goto L22
            androidx.lifecycle.p r0 = r3.getLifecycle()
            java.lang.String r1 = "null cannot be cast to non-null type androidx.lifecycle.LifecycleRegistry"
            D1.i.c(r0, r1)
            androidx.lifecycle.w r0 = (androidx.lifecycle.w) r0
            androidx.lifecycle.o r1 = androidx.lifecycle.EnumC0255o.f3669f
            java.lang.String r2 = "setCurrentState"
            r0.d(r2)
            r0.f(r1)
        L22:
            super.onSaveInstanceState(r4)
            k1.f r0 = r3.savedStateRegistryController
            r0.c(r4)
            return
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int r4) {
            r3 = this;
            super.onTrimMemory(r4)
            java.util.concurrent.CopyOnWriteArrayList<X0.a> r0 = r3.onTrimMemoryListeners
            java.util.Iterator r0 = r0.iterator()
        L9:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1d
            java.lang.Object r1 = r0.next()
            X0.a r1 = (X0.a) r1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            r1.a(r2)
            goto L9
        L1d:
            return
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() {
            r2 = this;
            super.onUserLeaveHint()
            java.util.concurrent.CopyOnWriteArrayList<java.lang.Runnable> r0 = r2.onUserLeaveHintListeners
            java.util.Iterator r0 = r0.iterator()
        L9:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L19
            java.lang.Object r1 = r0.next()
            java.lang.Runnable r1 = (java.lang.Runnable) r1
            r1.run()
            goto L9
        L19:
            return
    }

    public android.content.Context peekAvailableContext() {
            r1 = this;
            d.a r0 = r1.contextAwareHelper
            b.p r0 = r0.f3970b
            return r0
    }

    public final <I, O> e.AbstractC0309d registerForActivityResult(f.AbstractC0318a r2, e.InterfaceC0308c r3) {
            r1 = this;
            java.lang.String r0 = "contract"
            D1.i.e(r2, r0)
            java.lang.String r0 = "callback"
            D1.i.e(r3, r0)
            e.k r0 = r1.activityResultRegistry
            e.d r2 = r1.registerForActivityResult(r2, r0, r3)
            return r2
    }

    public final <I, O> e.AbstractC0309d registerForActivityResult(f.AbstractC0318a r6, e.AbstractC0316k r7, e.InterfaceC0308c r8) {
            r5 = this;
            java.lang.String r0 = "contract"
            D1.i.e(r6, r0)
            java.lang.String r0 = "registry"
            D1.i.e(r7, r0)
            java.lang.String r0 = "callback"
            D1.i.e(r8, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "activity_rq#"
            r0.<init>(r1)
            java.util.concurrent.atomic.AtomicInteger r1 = r5.nextLocalRequestCode
            int r1 = r1.getAndIncrement()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "key"
            D1.i.e(r0, r1)
            androidx.lifecycle.p r1 = r5.getLifecycle()
            r2 = r1
            androidx.lifecycle.w r2 = (androidx.lifecycle.w) r2
            androidx.lifecycle.o r3 = r2.f3678c
            androidx.lifecycle.o r4 = androidx.lifecycle.EnumC0255o.f3670g
            int r3 = r3.compareTo(r4)
            if (r3 >= 0) goto L63
            r7.c(r0)
            java.util.LinkedHashMap r2 = r7.f3992c
            java.lang.Object r3 = r2.get(r0)
            e.g r3 = (e.C0312g) r3
            if (r3 != 0) goto L4b
            e.g r3 = new e.g
            r3.<init>(r1)
        L4b:
            e.e r1 = new e.e
            r1.<init>(r7, r0, r8, r6)
            androidx.lifecycle.p r6 = r3.f3984a
            r6.a(r1)
            java.util.ArrayList r6 = r3.f3985b
            r6.add(r1)
            r2.put(r0, r3)
            e.i r6 = new e.i
            r6.<init>()
            return r6
        L63:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "LifecycleOwner "
            r6.<init>(r7)
            r6.append(r5)
            java.lang.String r7 = " is attempting to register while current state is "
            r6.append(r7)
            androidx.lifecycle.o r7 = r2.f3678c
            r6.append(r7)
            java.lang.String r7 = ". LifecycleOwners must call register before they are STARTED."
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
    }

    public void removeMenuProvider(Y0.InterfaceC0186i r2) {
            r1 = this;
            java.lang.String r0 = "provider"
            D1.i.e(r2, r0)
            Y0.h r2 = r1.menuHostHelper
            r2.a()
            return
    }

    public final void removeOnConfigurationChangedListener(X0.a r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            D1.i.e(r2, r0)
            java.util.concurrent.CopyOnWriteArrayList<X0.a> r0 = r1.onConfigurationChangedListeners
            r0.remove(r2)
            return
    }

    public final void removeOnContextAvailableListener(d.InterfaceC0300b r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            D1.i.e(r2, r0)
            d.a r0 = r1.contextAwareHelper
            r0.getClass()
            java.util.concurrent.CopyOnWriteArraySet r0 = r0.f3969a
            r0.remove(r2)
            return
    }

    public final void removeOnMultiWindowModeChangedListener(X0.a r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            D1.i.e(r2, r0)
            java.util.concurrent.CopyOnWriteArrayList<X0.a> r0 = r1.onMultiWindowModeChangedListeners
            r0.remove(r2)
            return
    }

    public final void removeOnNewIntentListener(X0.a r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            D1.i.e(r2, r0)
            java.util.concurrent.CopyOnWriteArrayList<X0.a> r0 = r1.onNewIntentListeners
            r0.remove(r2)
            return
    }

    public final void removeOnPictureInPictureModeChangedListener(X0.a r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            D1.i.e(r2, r0)
            java.util.concurrent.CopyOnWriteArrayList<X0.a> r0 = r1.onPictureInPictureModeChangedListeners
            r0.remove(r2)
            return
    }

    public final void removeOnTrimMemoryListener(X0.a r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            D1.i.e(r2, r0)
            java.util.concurrent.CopyOnWriteArrayList<X0.a> r0 = r1.onTrimMemoryListeners
            r0.remove(r2)
            return
    }

    public final void removeOnUserLeaveHintListener(java.lang.Runnable r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            D1.i.e(r2, r0)
            java.util.concurrent.CopyOnWriteArrayList<java.lang.Runnable> r0 = r1.onUserLeaveHintListeners
            r0.remove(r2)
            return
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
            r4 = this;
            boolean r0 = Y.d.Y()     // Catch: java.lang.Throwable -> Lc
            if (r0 == 0) goto Le
            java.lang.String r0 = "reportFullyDrawn() for ComponentActivity"
            Y.d.M(r0)     // Catch: java.lang.Throwable -> Lc
            goto Le
        Lc:
            r0 = move-exception
            goto L3f
        Le:
            super.reportFullyDrawn()     // Catch: java.lang.Throwable -> Lc
            b.w r0 = r4.getFullyDrawnReporter()     // Catch: java.lang.Throwable -> Lc
            java.lang.Object r1 = r0.f3739a     // Catch: java.lang.Throwable -> Lc
            monitor-enter(r1)     // Catch: java.lang.Throwable -> Lc
            r2 = 1
            r0.f3740b = r2     // Catch: java.lang.Throwable -> L31
            java.util.ArrayList r2 = r0.f3741c     // Catch: java.lang.Throwable -> L31
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L31
        L21:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L31
            if (r3 == 0) goto L33
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L31
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3     // Catch: java.lang.Throwable -> L31
            r3.invoke()     // Catch: java.lang.Throwable -> L31
            goto L21
        L31:
            r0 = move-exception
            goto L3d
        L33:
            java.util.ArrayList r0 = r0.f3741c     // Catch: java.lang.Throwable -> L31
            r0.clear()     // Catch: java.lang.Throwable -> L31
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc
            android.os.Trace.endSection()
            return
        L3d:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc
            throw r0     // Catch: java.lang.Throwable -> Lc
        L3f:
            android.os.Trace.endSection()
            throw r0
    }

    @Override // android.app.Activity
    public void setContentView(int r4) {
            r3 = this;
            r3.initializeViewTreeOwners()
            b.j r0 = r3.reportFullyDrawnExecutor
            android.view.Window r1 = r3.getWindow()
            android.view.View r1 = r1.getDecorView()
            java.lang.String r2 = "window.decorView"
            D1.i.d(r1, r2)
            b.k r0 = (b.k) r0
            r0.a(r1)
            super.setContentView(r4)
            return
    }

    @Override // android.app.Activity
    public void setContentView(android.view.View r4) {
            r3 = this;
            r3.initializeViewTreeOwners()
            b.j r0 = r3.reportFullyDrawnExecutor
            android.view.Window r1 = r3.getWindow()
            android.view.View r1 = r1.getDecorView()
            java.lang.String r2 = "window.decorView"
            D1.i.d(r1, r2)
            b.k r0 = (b.k) r0
            r0.a(r1)
            super.setContentView(r4)
            return
    }

    @Override // android.app.Activity
    public void setContentView(android.view.View r4, android.view.ViewGroup.LayoutParams r5) {
            r3 = this;
            r3.initializeViewTreeOwners()
            b.j r0 = r3.reportFullyDrawnExecutor
            android.view.Window r1 = r3.getWindow()
            android.view.View r1 = r1.getDecorView()
            java.lang.String r2 = "window.decorView"
            D1.i.d(r1, r2)
            b.k r0 = (b.k) r0
            r0.a(r1)
            super.setContentView(r4, r5)
            return
    }

    @Override // android.app.Activity
    @r1.InterfaceC0859a
    public void startActivityForResult(android.content.Intent r2, int r3) {
            r1 = this;
            java.lang.String r0 = "intent"
            D1.i.e(r2, r0)
            super.startActivityForResult(r2, r3)
            return
    }

    @Override // android.app.Activity
    @r1.InterfaceC0859a
    public void startActivityForResult(android.content.Intent r2, int r3, android.os.Bundle r4) {
            r1 = this;
            java.lang.String r0 = "intent"
            D1.i.e(r2, r0)
            super.startActivityForResult(r2, r3, r4)
            return
    }

    @Override // android.app.Activity
    @r1.InterfaceC0859a
    public void startIntentSenderForResult(android.content.IntentSender r2, int r3, android.content.Intent r4, int r5, int r6, int r7) {
            r1 = this;
            java.lang.String r0 = "intent"
            D1.i.e(r2, r0)
            super.startIntentSenderForResult(r2, r3, r4, r5, r6, r7)
            return
    }

    @Override // android.app.Activity
    @r1.InterfaceC0859a
    public void startIntentSenderForResult(android.content.IntentSender r2, int r3, android.content.Intent r4, int r5, int r6, int r7, android.os.Bundle r8) {
            r1 = this;
            java.lang.String r0 = "intent"
            D1.i.e(r2, r0)
            super.startIntentSenderForResult(r2, r3, r4, r5, r6, r7, r8)
            return
    }
}
