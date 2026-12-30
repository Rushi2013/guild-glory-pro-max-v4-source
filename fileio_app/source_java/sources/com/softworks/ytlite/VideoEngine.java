package com.softworks.ytlite;
/* compiled from: VideoEngine.kt */
@kotlin.Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 ª\u00012\u00020\u0001:\u0004ª\u0001«\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010a\u001a\u00020\rJ\u0010\u0010b\u001a\u0002022\u0006\u0010c\u001a\u00020\rH\u0002J\u0010\u0010d\u001a\u0002022\u0006\u0010c\u001a\u00020\rH\u0002J\u0010\u0010e\u001a\u0002022\u0006\u0010f\u001a\u00020^H\u0002J\u0010\u0010g\u001a\u0002022\u0006\u0010f\u001a\u00020^H\u0002J\b\u0010h\u001a\u000202H\u0002J\b\u0010i\u001a\u000202H\u0002J\u001a\u0010j\u001a\u0002022\u0006\u0010k\u001a\u00020\r2\b\b\u0002\u0010l\u001a\u00020\rH\u0002J\b\u0010m\u001a\u00020\u0017H\u0002J\b\u0010n\u001a\u00020\bH\u0002J\b\u0010o\u001a\u000202H\u0003J\b\u0010p\u001a\u00020\u0006H\u0002J\b\u0010q\u001a\u00020\bH\u0002J\u000e\u0010r\u001a\b\u0012\u0004\u0012\u00020\r0UH\u0002J\b\u0010s\u001a\u000202H\u0002J\u0010\u0010t\u001a\u0002022\u0006\u0010u\u001a\u00020\rH\u0002J\u0010\u0010v\u001a\u0002022\u0006\u0010w\u001a\u00020\rH\u0002J\b\u0010x\u001a\u000202H\u0002J\u001c\u0010y\u001a\b\u0012\u0004\u0012\u00020\r0U2\f\u0010z\u001a\b\u0012\u0004\u0012\u00020\r0UH\u0002J\u0010\u0010{\u001a\u0002022\u0006\u0010|\u001a\u00020\bH\u0002J\b\u0010}\u001a\u00020\bH\u0002J\b\u0010~\u001a\u00020\bH\u0002J\u0010\u0010\u007f\u001a\u0002022\u0006\u0010l\u001a\u00020\rH\u0002J\t\u0010\u0080\u0001\u001a\u000202H\u0002J\t\u0010\u0081\u0001\u001a\u000202H\u0002J\t\u0010\u0082\u0001\u001a\u000202H\u0002J\u0011\u0010\u0083\u0001\u001a\u00020\b2\u0006\u0010c\u001a\u00020\rH\u0002J\u0007\u0010\u0084\u0001\u001a\u00020\bJ\t\u0010\u0085\u0001\u001a\u00020\u0006H\u0002J\t\u0010\u0086\u0001\u001a\u000202H\u0002J\u001d\u0010\u0087\u0001\u001a\u0002022\u0007\u0010\u0088\u0001\u001a\u00020\r2\t\b\u0002\u0010\u0089\u0001\u001a\u00020\bH\u0002J\u000f\u0010\u008a\u0001\u001a\b\u0012\u0004\u0012\u00020\u001f0UH\u0002J\t\u0010\u008b\u0001\u001a\u000202H\u0002J\u0011\u0010\u008c\u0001\u001a\u0002022\u0006\u0010l\u001a\u00020\rH\u0002J\u0012\u0010\u008d\u0001\u001a\u0002022\u0007\u0010\u008e\u0001\u001a\u00020\rH\u0002J \u0010\u008f\u0001\u001a\u0002022\u0007\u0010\u008e\u0001\u001a\u00020\r2\f\b\u0002\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u0091\u0001H\u0002J\u0007\u0010\u0092\u0001\u001a\u000202J\u0012\u0010\u0093\u0001\u001a\u00020\r2\u0007\u0010\u0094\u0001\u001a\u00020\rH\u0002J\n\u0010\u0095\u0001\u001a\u00030\u0096\u0001H\u0002J\t\u0010\u0097\u0001\u001a\u00020\rH\u0002J\t\u0010\u0098\u0001\u001a\u000202H\u0002J\n\u0010\u0099\u0001\u001a\u00030\u009a\u0001H\u0002J\u0007\u0010\u009b\u0001\u001a\u000202J\t\u0010\u009c\u0001\u001a\u000202H\u0002J\u0016\u0010\u009d\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u009e\u0001H\u0002J\t\u0010\u009f\u0001\u001a\u00020\rH\u0002J\u0011\u0010 \u0001\u001a\u0002022\u0006\u0010|\u001a\u00020\bH\u0002J\u0007\u0010¡\u0001\u001a\u000202J\t\u0010¢\u0001\u001a\u000202H\u0002J\u0007\u0010£\u0001\u001a\u000202J\t\u0010¤\u0001\u001a\u00020\rH\u0002J\t\u0010¥\u0001\u001a\u00020\rH\u0002J\u0012\u0010¦\u0001\u001a\u000b §\u0001*\u0004\u0018\u00010\r0\rH\u0002J\u001d\u0010¨\u0001\u001a\u0002022\u0007\u0010\u0088\u0001\u001a\u00020\r2\t\b\u0002\u0010©\u0001\u001a\u00020\rH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\r0\u0011j\b\u0012\u0004\u0012\u00020\r`\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\r0\u0011j\b\u0012\u0004\u0012\u00020\r`\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010*\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u000b\"\u0004\b,\u0010-R\u0011\u0010.\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b/\u0010\u000bR(\u00100\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u000202\u0018\u000101X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u000e\u00107\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0004\u0018\u000109X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010A\u001a\u0004\u0018\u00010BX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010C\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\bD\u0010ER\u000e\u0010F\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020KX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010M\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010Q\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010\u000b\"\u0004\bS\u0010-R\u0014\u0010T\u001a\b\u0012\u0004\u0012\u00020\u001f0UX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010V\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\bW\u0010XR\u000e\u0010Y\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010]\u001a\u0004\u0018\u00010^X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010_\u001a\u0004\u0018\u00010`X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006¬\u0001"}, d2 = {"Lcom/softworks/ytlite/VideoEngine;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "MAX_SEARCH_STAGE", "", "<set-?>", "", "allTargetsDone", "getAllTargetsDone", "()Z", "bridgeName", "", "browseMode", "browseRound", "browseSeenVideos", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "browseTotal", "browseUsedThisSession", "browseWatchCancelled", "browseWatchMs", "", "browseWatchTask", "Ljava/lang/Runnable;", "clickWatchdogTask", "clickerInjectedUrl", "currentFresh", "currentKeyword", "currentTarget", "Lcom/softworks/ytlite/TargetStore$Target;", "descriptionCache", "expectBrowseWatch", "hadRealPlay", "Ljava/util/concurrent/atomic/AtomicBoolean;", "jsPrefix", "lastHeartbeatPaused", "lastHeartbeatSec", "loginRefused", "mainHandler", "Landroid/os/Handler;", "missionExhausted", "getMissionExhausted", "setMissionExhausted", "(Z)V", "multiTargetActive", "getMultiTargetActive", "onCycleComplete", "Lkotlin/Function1;", "", "getOnCycleComplete", "()Lkotlin/jvm/functions/Function1;", "setOnCycleComplete", "(Lkotlin/jvm/functions/Function1;)V", "organicMiss", "plan", "Lcom/softworks/ytlite/EntryPlanner$Plan;", "playedOnce", "playerInjected", "playing", "postChannelVisit", "postTargetMode", "postTargetRound", "postTargetTotal", "profile", "Lcom/softworks/ytlite/WatchProfile;", "profileWatchMsForLog", "getProfileWatchMsForLog", "()J", "retries", "runSeed", "running", "searchAttempts", "searchGen", "Ljava/util/concurrent/atomic/AtomicInteger;", "searchStage", "searchTypeTask", "skipBrowseNextCycle", "tailChannelVisit", "tailStarted", "targetPlayedFull", "getTargetPlayedFull", "setTargetPlayedFull", "targetQueue", "", "targetVideoIdForLog", "getTargetVideoIdForLog", "()Ljava/lang/String;", "typedSearchActive", "typedSearchPending", "usedRemoteTargets", "userOpen", "webView", "Landroid/webkit/WebView;", "windowManager", "Landroid/view/WindowManager;", "advanceToNextTarget", "appendPlayLog", "line", "appendToFile", "attachViaUiHolder", "wv", "attachViaWindowManager", "beginEntry", "browseNextRound", "browseStartWatch", "scheme", "url", "buildDeviceSeed", "canDrawOverlay", "createWebView", "currentProfileIndex", "currentSoundOn", "currentTargetKeywords", "destroyWebView", "dumpState", "where", "evaluate", "js", "evaluateJsKillMedia", "extractKeywordSection", "lines", "finishCycle", "success", "fromUserOpen", "gateGuard", "handlePage", "injectDescriptionScraper", "injectPlayerController", "injectResultClicker", "isGoodLine", "isPlaying", "jitter", "ladderRetrySearch", "loadSearchFor", "q", "miss", "loadTargetQueue", "loadTargetWatchDirect", "loadUrl", "log", "msg", "logErr", "t", "", "onNewAppOpen", "pickSearchLine", "desc", "playbackAlpha", "", "playbackVolumeJs", "postTargetNextRound", "resolveLogFile", "Ljava/io/File;", "resumeAfterStall", "scanRelatedForTarget", "screenProfile", "Lkotlin/Pair;", "searchFilterSuffix", "showResultToast", "start", "startPostTargetBrowse", "stop", "targetId", "targetVideoUrl", "ts", "kotlin.jvm.PlatformType", "typeSearchQuery", "filterSuffix", "Companion", "JsBridge", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app/apk_extracted/classes6.dex */
public final class VideoEngine {
    public static final com.softworks.ytlite.VideoEngine.Companion Companion = null;
    private static final java.util.regex.Pattern INTENT_VID_RE = null;
    private static final java.lang.String TAG = null;
    private static final java.lang.String YT_HOME = null;
    private static final java.lang.String YT_SEARCH = null;
    private static final java.lang.String YT_WATCH = null;
    private final int MAX_SEARCH_STAGE;
    private boolean allTargetsDone;
    private final java.lang.String bridgeName;
    private boolean browseMode;
    private int browseRound;
    private final java.util.HashSet<java.lang.String> browseSeenVideos;
    private int browseTotal;
    private final java.util.HashSet<java.lang.String> browseUsedThisSession;
    private boolean browseWatchCancelled;
    private long browseWatchMs;
    private java.lang.Runnable browseWatchTask;
    private java.lang.Runnable clickWatchdogTask;
    private java.lang.String clickerInjectedUrl;
    private final android.content.Context context;
    private boolean currentFresh;
    private java.lang.String currentKeyword;
    private com.softworks.ytlite.TargetStore.Target currentTarget;
    private java.lang.String descriptionCache;
    private boolean expectBrowseWatch;
    private final java.util.concurrent.atomic.AtomicBoolean hadRealPlay;
    private final java.lang.String jsPrefix;
    private boolean lastHeartbeatPaused;
    private long lastHeartbeatSec;
    private boolean loginRefused;
    private final android.os.Handler mainHandler;
    private volatile boolean missionExhausted;
    private kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> onCycleComplete;
    private boolean organicMiss;
    private com.softworks.ytlite.EntryPlanner.Plan plan;
    private final java.util.concurrent.atomic.AtomicBoolean playedOnce;
    private final java.util.concurrent.atomic.AtomicBoolean playerInjected;
    private final java.util.concurrent.atomic.AtomicBoolean playing;
    private boolean postChannelVisit;
    private boolean postTargetMode;
    private int postTargetRound;
    private int postTargetTotal;
    private com.softworks.ytlite.WatchProfile profile;
    private int retries;
    private long runSeed;
    private final java.util.concurrent.atomic.AtomicBoolean running;
    private int searchAttempts;
    private final java.util.concurrent.atomic.AtomicInteger searchGen;
    private int searchStage;
    private java.lang.Runnable searchTypeTask;
    private boolean skipBrowseNextCycle;
    private boolean tailChannelVisit;
    private boolean tailStarted;
    private volatile boolean targetPlayedFull;
    private java.util.List<com.softworks.ytlite.TargetStore.Target> targetQueue;
    private final java.util.concurrent.atomic.AtomicBoolean typedSearchActive;
    private volatile boolean typedSearchPending;
    private boolean usedRemoteTargets;
    private boolean userOpen;
    private android.webkit.WebView webView;
    private android.view.WindowManager windowManager;

    /* compiled from: VideoEngine.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/softworks/ytlite/VideoEngine$Companion;", "", "()V", "INTENT_VID_RE", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "TAG", "", "YT_HOME", "YT_SEARCH", "YT_WATCH", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app/apk_extracted/classes6.dex */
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
    }

    /* compiled from: VideoEngine.kt */
    @kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000e\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bH\u0007J0\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J \u0010\u0013\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\bH\u0007J\u0010\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u000bH\u0007J\u0010\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u000bH\u0007J\b\u0010\u0019\u001a\u00020\u0004H\u0007J\b\u0010\u001a\u001a\u00020\u0004H\u0007J\b\u0010\u001b\u001a\u00020\u0004H\u0007J\b\u0010\u001c\u001a\u00020\u0004H\u0007J\u0010\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0012H\u0007J\b\u0010\u001f\u001a\u00020\u0004H\u0007¨\u0006 "}, d2 = {"Lcom/softworks/ytlite/VideoEngine$JsBridge;", "", "(Lcom/softworks/ytlite/VideoEngine;)V", "heartbeat", "", "paused", "", "currentSec", "", "log", "msg", "", "nativeMove", "x", "y", "x2", "y2", "steps", "", "nativeTap", "durMs", "onBrowseVideoSeen", "vid", "onDescription", "json", "onPlayFinished", "onPlayStarted", "onRelatedTargetFound", "onSearchMissed", "onTypedSearchDone", "gen", "onVideoClicked", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app/apk_extracted/classes6.dex */
    private final class JsBridge {
        final /* synthetic */ com.softworks.ytlite.VideoEngine this$0;

        public static /* synthetic */ void $r8$lambda$1XcsGsBgVAjJTexR6P_aorSOhxQ(com.softworks.ytlite.VideoEngine r0) {
                onPlayFinished$lambda$9(r0)
                return
        }

        public static /* synthetic */ void $r8$lambda$7dpShhE44ID3tbGBu_ZwXeEnjfY(com.softworks.ytlite.VideoEngine r0, int r1, double r2, double r4, double r6, double r8) {
                nativeMove$lambda$16(r0, r1, r2, r4, r6, r8)
                return
        }

        /* renamed from: $r8$lambda$A2DBptHKMucsxG-rzANexy-UTBs  reason: not valid java name */
        public static /* synthetic */ void m12$r8$lambda$A2DBptHKMucsxGrzANexyUTBs(com.softworks.ytlite.VideoEngine r0, com.softworks.ytlite.VideoEngine.JsBridge r1) {
                onVideoClicked$lambda$2(r0, r1)
                return
        }

        public static /* synthetic */ void $r8$lambda$D6gPx7K9NEZ9G2pBoSJVomTVM2M(com.softworks.ytlite.VideoEngine r0, com.softworks.ytlite.VideoEngine.JsBridge r1) {
                onRelatedTargetFound$lambda$12$lambda$11(r0, r1)
                return
        }

        public static /* synthetic */ void $r8$lambda$HcD5R7_IkuJeR4XULXz57mMYosg(com.softworks.ytlite.VideoEngine r0, kotlin.Pair r1) {
                onSearchMissed$lambda$7$lambda$6(r0, r1)
                return
        }

        public static /* synthetic */ void $r8$lambda$ODUWD06NGzduirhA3JOfSH5AgPM(com.softworks.ytlite.VideoEngine r0, java.lang.String r1, com.softworks.ytlite.VideoEngine.JsBridge r2) {
                onBrowseVideoSeen$lambda$3(r0, r1, r2)
                return
        }

        public static /* synthetic */ void $r8$lambda$hCcNV54BJO8gLFpnesCcLofTEr0(com.softworks.ytlite.VideoEngine r0, com.softworks.ytlite.VideoEngine.JsBridge r1) {
                onRelatedTargetFound$lambda$12(r0, r1)
                return
        }

        public static /* synthetic */ void $r8$lambda$lYBLxmO0Tj8sBWhz2Ed823O2khI(com.softworks.ytlite.VideoEngine r0, com.softworks.ytlite.VideoEngine.JsBridge r1, java.lang.String r2) {
                onDescription$lambda$0(r0, r1, r2)
                return
        }

        public static /* synthetic */ void $r8$lambda$mLxqmTYFAIFjRlxbAoXYtTmZZZ8(com.softworks.ytlite.VideoEngine r0, double r1, double r3, double r5) {
                nativeTap$lambda$14(r0, r1, r3, r5)
                return
        }

        public static /* synthetic */ void $r8$lambda$wHogJMYNTiJdGnKIVSAAJLQhMRQ(com.softworks.ytlite.VideoEngine r0, com.softworks.ytlite.VideoEngine.JsBridge r1) {
                onSearchMissed$lambda$7(r0, r1)
                return
        }

        public JsBridge(com.softworks.ytlite.VideoEngine r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        private static final void nativeMove$lambda$16(com.softworks.ytlite.VideoEngine r23, int r24, double r25, double r27, double r29, double r31) {
                r1 = r23
                r0 = 6
                byte[] r0 = new byte[r0]
                r0 = {x0108: FILL_ARRAY_DATA  , data: [5, -128, -94, 44, 124, 82} // fill-array
                r2 = 8
                byte[] r2 = new byte[r2]
                r2 = {x0110: FILL_ARRAY_DATA  , data: [113, -24, -53, 95, 88, 98, 107, -39} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                android.webkit.WebView r0 = com.softworks.ytlite.VideoEngine.access$getWebView$p(r23)     // Catch: java.lang.Throwable -> Lec
                if (r0 != 0) goto L1e
                return
            L1e:
                android.view.ViewParent r2 = r0.getParent()     // Catch: java.lang.Throwable -> Lec
                if (r2 != 0) goto L25
                return
            L25:
                android.content.Context r2 = com.softworks.ytlite.VideoEngine.access$getContext$p(r23)     // Catch: java.lang.Throwable -> Lec
                android.content.res.Resources r2 = r2.getResources()     // Catch: java.lang.Throwable -> Lec
                android.util.DisplayMetrics r2 = r2.getDisplayMetrics()     // Catch: java.lang.Throwable -> Lec
                float r2 = r2.density     // Catch: java.lang.Throwable -> Lec
                java.lang.Float r2 = java.lang.Float.valueOf(r2)     // Catch: java.lang.Throwable -> Lec
                r3 = r2
                java.lang.Number r3 = (java.lang.Number) r3     // Catch: java.lang.Throwable -> Lec
                float r3 = r3.floatValue()     // Catch: java.lang.Throwable -> Lec
                r4 = 0
                r5 = 0
                int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r5 <= 0) goto L46
                r5 = 1
                goto L47
            L46:
                r5 = 0
            L47:
                if (r5 == 0) goto L4a
                goto L4b
            L4a:
                r2 = 0
            L4b:
                if (r2 == 0) goto L52
                float r2 = r2.floatValue()     // Catch: java.lang.Throwable -> Lec
                goto L54
            L52:
                r2 = 1065353216(0x3f800000, float:1.0)
            L54:
                r3 = 2
                r4 = 12
                r5 = r24
                int r3 = kotlin.ranges.RangesKt.coerceIn(r5, r3, r4)     // Catch: java.lang.Throwable -> Lec
                long r6 = android.os.SystemClock.uptimeMillis()     // Catch: java.lang.Throwable -> Lec
                r12 = 0
                double r8 = (double) r2     // Catch: java.lang.Throwable -> Lec
                double r8 = r8 * r25
                float r13 = (float) r8     // Catch: java.lang.Throwable -> Lec
                double r8 = (double) r2     // Catch: java.lang.Throwable -> Lec
                double r8 = r8 * r27
                float r14 = (float) r8     // Catch: java.lang.Throwable -> Lec
                r15 = 0
                r8 = r6
                r10 = r6
                android.view.MotionEvent r4 = android.view.MotionEvent.obtain(r8, r10, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> Lec
                r0.dispatchTouchEvent(r4)     // Catch: java.lang.Throwable -> Lec
                r8 = 1
                r16 = 8
                if (r8 > r3) goto Lb0
                r15 = r8
            L7b:
                double r8 = r29 - r25
                double r10 = (double) r15     // Catch: java.lang.Throwable -> Lec
                double r8 = r8 * r10
                double r10 = (double) r3     // Catch: java.lang.Throwable -> Lec
                double r8 = r8 / r10
                double r18 = r25 + r8
                double r8 = r31 - r27
                double r10 = (double) r15     // Catch: java.lang.Throwable -> Lec
                double r8 = r8 * r10
                double r10 = (double) r3     // Catch: java.lang.Throwable -> Lec
                double r8 = r8 / r10
                double r20 = r27 + r8
                long r8 = (long) r15     // Catch: java.lang.Throwable -> Lec
                long r8 = r8 * r16
                long r10 = r6 + r8
                r12 = 2
                double r8 = (double) r2     // Catch: java.lang.Throwable -> Lec
                double r8 = r8 * r18
                float r13 = (float) r8     // Catch: java.lang.Throwable -> Lec
                double r8 = (double) r2     // Catch: java.lang.Throwable -> Lec
                double r8 = r8 * r20
                float r14 = (float) r8     // Catch: java.lang.Throwable -> Lec
                r22 = 0
                r8 = r6
                r5 = r15
                r15 = r22
                android.view.MotionEvent r8 = android.view.MotionEvent.obtain(r8, r10, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> Lec
                r0.dispatchTouchEvent(r8)     // Catch: java.lang.Throwable -> Lec
                r8.recycle()     // Catch: java.lang.Throwable -> Lec
                if (r5 == r3) goto Lb0
                int r15 = r5 + 1
                r5 = r24
                goto L7b
            Lb0:
                int r5 = r3 + 1
                long r8 = (long) r5     // Catch: java.lang.Throwable -> Lec
                long r8 = r8 * r16
                long r10 = r6 + r8
                r12 = 1
                double r8 = (double) r2     // Catch: java.lang.Throwable -> Lec
                double r8 = r8 * r29
                float r13 = (float) r8     // Catch: java.lang.Throwable -> Lec
                double r8 = (double) r2     // Catch: java.lang.Throwable -> Lec
                double r8 = r8 * r31
                float r14 = (float) r8     // Catch: java.lang.Throwable -> Lec
                r15 = 0
                r8 = r6
                android.view.MotionEvent r5 = android.view.MotionEvent.obtain(r8, r10, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> Lec
                r0.dispatchTouchEvent(r5)     // Catch: java.lang.Throwable -> Lec
                r5.recycle()     // Catch: java.lang.Throwable -> Lec
                r4.recycle()     // Catch: java.lang.Throwable -> Lec
                java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lec
                r8.<init>()     // Catch: java.lang.Throwable -> Lec
                java.lang.String r9 = "nativeMove ("
                java.lang.StringBuilder r8 = r8.append(r9)     // Catch: java.lang.Throwable -> Lec
                java.lang.StringBuilder r8 = r8.append(r3)     // Catch: java.lang.Throwable -> Lec
                java.lang.String r9 = " steps) trusted"
                java.lang.StringBuilder r8 = r8.append(r9)     // Catch: java.lang.Throwable -> Lec
                java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> Lec
                com.softworks.ytlite.VideoEngine.access$log(r1, r8)     // Catch: java.lang.Throwable -> Lec
                goto L107
            Lec:
                r0 = move-exception
                java.lang.String r2 = r0.getMessage()
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                java.lang.String r4 = "nativeMove failed: "
                java.lang.StringBuilder r3 = r3.append(r4)
                java.lang.StringBuilder r2 = r3.append(r2)
                java.lang.String r2 = r2.toString()
                com.softworks.ytlite.VideoEngine.access$log(r1, r2)
            L107:
                return
        }

        private static final void nativeTap$lambda$14(com.softworks.ytlite.VideoEngine r22, double r23, double r25, double r27) {
                r1 = r22
                r2 = r23
                r4 = r25
                java.lang.String r0 = ","
                r6 = 6
                byte[] r6 = new byte[r6]
                r6 = {x00ea: FILL_ARRAY_DATA  , data: [-111, 22, -102, -93, 106, 28} // fill-array
                r7 = 8
                byte[] r7 = new byte[r7]
                r7 = {x00f2: FILL_ARRAY_DATA  , data: [-27, 126, -13, -48, 78, 44, 79, -110} // fill-array
                java.lang.String r6 = com.softworks.ytlite.StringFog.decrypt(r6, r7)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r6)
                android.webkit.WebView r6 = com.softworks.ytlite.VideoEngine.access$getWebView$p(r22)     // Catch: java.lang.Throwable -> Lce
                if (r6 != 0) goto L24
                return
            L24:
                android.view.ViewParent r7 = r6.getParent()     // Catch: java.lang.Throwable -> Lce
                if (r7 != 0) goto L2b
                return
            L2b:
                android.content.Context r7 = com.softworks.ytlite.VideoEngine.access$getContext$p(r22)     // Catch: java.lang.Throwable -> Lce
                android.content.res.Resources r7 = r7.getResources()     // Catch: java.lang.Throwable -> Lce
                android.util.DisplayMetrics r7 = r7.getDisplayMetrics()     // Catch: java.lang.Throwable -> Lce
                float r7 = r7.density     // Catch: java.lang.Throwable -> Lce
                java.lang.Float r7 = java.lang.Float.valueOf(r7)     // Catch: java.lang.Throwable -> Lce
                r8 = r7
                java.lang.Number r8 = (java.lang.Number) r8     // Catch: java.lang.Throwable -> Lce
                float r8 = r8.floatValue()     // Catch: java.lang.Throwable -> Lce
                r9 = 0
                r10 = 0
                int r10 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
                if (r10 <= 0) goto L4c
                r10 = 1
                goto L4d
            L4c:
                r10 = 0
            L4d:
                if (r10 == 0) goto L50
                goto L51
            L50:
                r7 = 0
            L51:
                if (r7 == 0) goto L58
                float r7 = r7.floatValue()     // Catch: java.lang.Throwable -> Lce
                goto L5a
            L58:
                r7 = 1065353216(0x3f800000, float:1.0)
            L5a:
                double r8 = (double) r7     // Catch: java.lang.Throwable -> Lce
                double r8 = r8 * r2
                float r8 = (float) r8     // Catch: java.lang.Throwable -> Lce
                double r9 = (double) r7     // Catch: java.lang.Throwable -> Lce
                double r9 = r9 * r4
                float r9 = (float) r9     // Catch: java.lang.Throwable -> Lce
                long r10 = android.os.SystemClock.uptimeMillis()     // Catch: java.lang.Throwable -> Lce
                r18 = r10
                r14 = 0
                r17 = 0
                r12 = r18
                r15 = r8
                r16 = r9
                android.view.MotionEvent r10 = android.view.MotionEvent.obtain(r10, r12, r14, r15, r16, r17)     // Catch: java.lang.Throwable -> Lce
                r15 = r10
                r6.dispatchTouchEvent(r15)     // Catch: java.lang.Throwable -> Lce
                r15.recycle()     // Catch: java.lang.Throwable -> Lce
                r12 = r27
                long r10 = (long) r12     // Catch: java.lang.Throwable -> Lce
                long r16 = r18 + r10
                r14 = 1
                r20 = 0
                r10 = r18
                r12 = r16
                r21 = r15
                r15 = r8
                r16 = r9
                r17 = r20
                android.view.MotionEvent r10 = android.view.MotionEvent.obtain(r10, r12, r14, r15, r16, r17)     // Catch: java.lang.Throwable -> Lce
                r6.dispatchTouchEvent(r10)     // Catch: java.lang.Throwable -> Lce
                r10.recycle()     // Catch: java.lang.Throwable -> Lce
                java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lce
                r11.<init>()     // Catch: java.lang.Throwable -> Lce
                java.lang.String r12 = "nativeTap(css="
                java.lang.StringBuilder r11 = r11.append(r12)     // Catch: java.lang.Throwable -> Lce
                java.lang.StringBuilder r11 = r11.append(r2)     // Catch: java.lang.Throwable -> Lce
                java.lang.StringBuilder r11 = r11.append(r0)     // Catch: java.lang.Throwable -> Lce
                java.lang.StringBuilder r11 = r11.append(r4)     // Catch: java.lang.Throwable -> Lce
                java.lang.String r12 = " → px="
                java.lang.StringBuilder r11 = r11.append(r12)     // Catch: java.lang.Throwable -> Lce
                java.lang.StringBuilder r11 = r11.append(r8)     // Catch: java.lang.Throwable -> Lce
                java.lang.StringBuilder r0 = r11.append(r0)     // Catch: java.lang.Throwable -> Lce
                java.lang.StringBuilder r0 = r0.append(r9)     // Catch: java.lang.Throwable -> Lce
                java.lang.String r11 = ") trusted"
                java.lang.StringBuilder r0 = r0.append(r11)     // Catch: java.lang.Throwable -> Lce
                java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> Lce
                com.softworks.ytlite.VideoEngine.access$log(r1, r0)     // Catch: java.lang.Throwable -> Lce
                goto Le9
            Lce:
                r0 = move-exception
                java.lang.String r6 = r0.getMessage()
                java.lang.StringBuilder r7 = new java.lang.StringBuilder
                r7.<init>()
                java.lang.String r8 = "nativeTap failed: "
                java.lang.StringBuilder r7 = r7.append(r8)
                java.lang.StringBuilder r6 = r7.append(r6)
                java.lang.String r6 = r6.toString()
                com.softworks.ytlite.VideoEngine.access$log(r1, r6)
            Le9:
                return
        }

        private static final void onBrowseVideoSeen$lambda$3(com.softworks.ytlite.VideoEngine r4, java.lang.String r5, com.softworks.ytlite.VideoEngine.JsBridge r6) {
                r0 = 6
                byte[] r1 = new byte[r0]
                r1 = {x0088: FILL_ARRAY_DATA  , data: [-80, 41, 45, 53, 46, -121} // fill-array
                r2 = 8
                byte[] r3 = new byte[r2]
                r3 = {x0090: FILL_ARRAY_DATA  , data: [-60, 65, 68, 70, 10, -73, -36, -77} // fill-array
                java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r3)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
                r1 = 4
                byte[] r1 = new byte[r1]
                r1 = {x0098: FILL_ARRAY_DATA  , data: [-71, 35, 107, 115} // fill-array
                byte[] r3 = new byte[r2]
                r3 = {x009e: FILL_ARRAY_DATA  , data: [-99, 85, 2, 23, -47, 23, -97, -70} // fill-array
                java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r3)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
                byte[] r0 = new byte[r0]
                r0 = {x00a6: FILL_ARRAY_DATA  , data: [115, -122, -34, -74, 109, 41} // fill-array
                byte[] r1 = new byte[r2]
                r1 = {x00ae: FILL_ARRAY_DATA  , data: [7, -18, -73, -59, 73, 24, -88, -11} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                boolean r0 = com.softworks.ytlite.VideoEngine.access$getBrowseMode$p(r4)
                if (r0 != 0) goto L3e
                return
            L3e:
                r0 = r5
                java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                boolean r0 = kotlin.text.StringsKt.isBlank(r0)
                r0 = r0 ^ 1
                if (r0 == 0) goto L86
                int r0 = r5.length()
                r1 = 20
                if (r0 > r1) goto L86
                java.util.HashSet r0 = com.softworks.ytlite.VideoEngine.access$getBrowseSeenVideos$p(r4)
                r0.add(r5)
                java.util.HashSet r0 = com.softworks.ytlite.VideoEngine.access$getBrowseSeenVideos$p(r4)
                int r0 = r0.size()
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = "browse seen video "
                java.lang.StringBuilder r1 = r1.append(r2)
                java.lang.StringBuilder r1 = r1.append(r5)
                java.lang.String r2 = " ("
                java.lang.StringBuilder r1 = r1.append(r2)
                java.lang.StringBuilder r0 = r1.append(r0)
                java.lang.String r1 = " unique so far)"
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                r6.log(r0)
            L86:
                return
        }

        private static final void onDescription$lambda$0(com.softworks.ytlite.VideoEngine r19, com.softworks.ytlite.VideoEngine.JsBridge r20, java.lang.String r21) {
                r1 = r19
                r2 = r20
                r3 = r21
                r0 = 6
                byte[] r4 = new byte[r0]
                r4 = {x0230: FILL_ARRAY_DATA  , data: [-83, -22, -116, -34, 82, -34} // fill-array
                r5 = 8
                byte[] r6 = new byte[r5]
                r6 = {x0238: FILL_ARRAY_DATA  , data: [-39, -126, -27, -83, 118, -18, 31, 107} // fill-array
                java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r6)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r4)
                byte[] r0 = new byte[r0]
                r0 = {x0240: FILL_ARRAY_DATA  , data: [-64, -32, -4, 72, 100, -69} // fill-array
                byte[] r4 = new byte[r5]
                r4 = {x0248: FILL_ARRAY_DATA  , data: [-76, -120, -107, 59, 64, -118, -31, 108} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r4)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                r0 = 5
                byte[] r0 = new byte[r0]
                r0 = {x0250: FILL_ARRAY_DATA  , data: [-85, 42, -36, 1, 40} // fill-array
                byte[] r4 = new byte[r5]
                r4 = {x0258: FILL_ARRAY_DATA  , data: [-113, 64, -81, 110, 70, -58, -89, -9} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r4)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                r4 = 0
                r6 = 2
                r7 = 0
                com.softworks.ytlite.SearchKeywords r8 = com.softworks.ytlite.SearchKeywords.INSTANCE     // Catch: java.lang.Throwable -> L211
                java.util.List r9 = com.softworks.ytlite.VideoEngine.access$currentTargetKeywords(r19)     // Catch: java.lang.Throwable -> L211
                long r10 = com.softworks.ytlite.VideoEngine.access$buildDeviceSeed(r19)     // Catch: java.lang.Throwable -> L211
                com.softworks.ytlite.Heartbeat r0 = com.softworks.ytlite.Heartbeat.INSTANCE     // Catch: java.lang.Throwable -> L211
                android.content.Context r12 = com.softworks.ytlite.VideoEngine.access$getContext$p(r19)     // Catch: java.lang.Throwable -> L211
                int r12 = r0.keywordIndex(r12)     // Catch: java.lang.Throwable -> L211
                com.softworks.ytlite.Heartbeat r0 = com.softworks.ytlite.Heartbeat.INSTANCE     // Catch: java.lang.Throwable -> L211
                android.content.Context r13 = com.softworks.ytlite.VideoEngine.access$getContext$p(r19)     // Catch: java.lang.Throwable -> L211
                java.util.Set r13 = r0.usedKeywords(r13)     // Catch: java.lang.Throwable -> L211
                android.content.Context r14 = com.softworks.ytlite.VideoEngine.access$getContext$p(r19)     // Catch: java.lang.Throwable -> L211
                kotlin.Pair r0 = r8.nextTargetKeyword(r9, r10, r12, r13, r14)     // Catch: java.lang.Throwable -> L211
                java.lang.Object r8 = r0.getFirst()     // Catch: java.lang.Throwable -> L211
                java.lang.CharSequence r8 = (java.lang.CharSequence) r8     // Catch: java.lang.Throwable -> L211
                boolean r8 = kotlin.text.StringsKt.isBlank(r8)     // Catch: java.lang.Throwable -> L211
                r9 = 1
                r8 = r8 ^ r9
                java.lang.String r10 = "\""
                java.lang.String r11 = ": \""
                if (r8 == 0) goto Lc5
                com.softworks.ytlite.Heartbeat r8 = com.softworks.ytlite.Heartbeat.INSTANCE     // Catch: java.lang.Throwable -> L211
                android.content.Context r9 = com.softworks.ytlite.VideoEngine.access$getContext$p(r19)     // Catch: java.lang.Throwable -> L211
                r8.advanceKeywordIndex(r9)     // Catch: java.lang.Throwable -> L211
                com.softworks.ytlite.Heartbeat r8 = com.softworks.ytlite.Heartbeat.INSTANCE     // Catch: java.lang.Throwable -> L211
                android.content.Context r9 = com.softworks.ytlite.VideoEngine.access$getContext$p(r19)     // Catch: java.lang.Throwable -> L211
                java.lang.Object r12 = r0.getFirst()     // Catch: java.lang.Throwable -> L211
                java.lang.String r12 = (java.lang.String) r12     // Catch: java.lang.Throwable -> L211
                r8.markKeywordUsed(r9, r12)     // Catch: java.lang.Throwable -> L211
                java.lang.Object r8 = r0.getSecond()     // Catch: java.lang.Throwable -> L211
                java.lang.Object r9 = r0.getFirst()     // Catch: java.lang.Throwable -> L211
                java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L211
                r12.<init>()     // Catch: java.lang.Throwable -> L211
                java.lang.String r13 = "search line source=keyword_pool #"
                java.lang.StringBuilder r12 = r12.append(r13)     // Catch: java.lang.Throwable -> L211
                java.lang.StringBuilder r8 = r12.append(r8)     // Catch: java.lang.Throwable -> L211
                java.lang.StringBuilder r8 = r8.append(r11)     // Catch: java.lang.Throwable -> L211
                java.lang.StringBuilder r8 = r8.append(r9)     // Catch: java.lang.Throwable -> L211
                java.lang.StringBuilder r8 = r8.append(r10)     // Catch: java.lang.Throwable -> L211
                java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L211
                r2.log(r8)     // Catch: java.lang.Throwable -> L211
                java.lang.Object r8 = r0.getFirst()     // Catch: java.lang.Throwable -> L211
                java.lang.String r8 = (java.lang.String) r8     // Catch: java.lang.Throwable -> L211
                com.softworks.ytlite.VideoEngine.loadSearchFor$default(r1, r8, r7, r6, r4)     // Catch: java.lang.Throwable -> L211
                return
            Lc5:
                com.softworks.ytlite.SearchKeywords r12 = com.softworks.ytlite.SearchKeywords.INSTANCE     // Catch: java.lang.Throwable -> L211
                java.util.List r13 = com.softworks.ytlite.VideoEngine.access$currentTargetKeywords(r19)     // Catch: java.lang.Throwable -> L211
                long r14 = com.softworks.ytlite.VideoEngine.access$buildDeviceSeed(r19)     // Catch: java.lang.Throwable -> L211
                com.softworks.ytlite.Heartbeat r8 = com.softworks.ytlite.Heartbeat.INSTANCE     // Catch: java.lang.Throwable -> L211
                android.content.Context r5 = com.softworks.ytlite.VideoEngine.access$getContext$p(r19)     // Catch: java.lang.Throwable -> L211
                int r16 = r8.keywordIndex(r5)     // Catch: java.lang.Throwable -> L211
                java.util.Set r17 = kotlin.collections.SetsKt.emptySet()     // Catch: java.lang.Throwable -> L211
                android.content.Context r18 = com.softworks.ytlite.VideoEngine.access$getContext$p(r19)     // Catch: java.lang.Throwable -> L211
                kotlin.Pair r5 = r12.nextTargetKeyword(r13, r14, r16, r17, r18)     // Catch: java.lang.Throwable -> L211
                java.lang.Object r8 = r5.getFirst()     // Catch: java.lang.Throwable -> L211
                java.lang.CharSequence r8 = (java.lang.CharSequence) r8     // Catch: java.lang.Throwable -> L211
                boolean r8 = kotlin.text.StringsKt.isBlank(r8)     // Catch: java.lang.Throwable -> L211
                r8 = r8 ^ r9
                if (r8 == 0) goto L140
                com.softworks.ytlite.Heartbeat r8 = com.softworks.ytlite.Heartbeat.INSTANCE     // Catch: java.lang.Throwable -> L211
                android.content.Context r9 = com.softworks.ytlite.VideoEngine.access$getContext$p(r19)     // Catch: java.lang.Throwable -> L211
                r8.advanceKeywordIndex(r9)     // Catch: java.lang.Throwable -> L211
                com.softworks.ytlite.Heartbeat r8 = com.softworks.ytlite.Heartbeat.INSTANCE     // Catch: java.lang.Throwable -> L211
                android.content.Context r9 = com.softworks.ytlite.VideoEngine.access$getContext$p(r19)     // Catch: java.lang.Throwable -> L211
                java.lang.Object r10 = r5.getFirst()     // Catch: java.lang.Throwable -> L211
                java.lang.String r10 = (java.lang.String) r10     // Catch: java.lang.Throwable -> L211
                r8.markKeywordUsed(r9, r10)     // Catch: java.lang.Throwable -> L211
                java.lang.Object r8 = r5.getSecond()     // Catch: java.lang.Throwable -> L211
                java.lang.Object r9 = r5.getFirst()     // Catch: java.lang.Throwable -> L211
                java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L211
                r10.<init>()     // Catch: java.lang.Throwable -> L211
                java.lang.String r12 = "search line source=keyword_recycle #"
                java.lang.StringBuilder r10 = r10.append(r12)     // Catch: java.lang.Throwable -> L211
                java.lang.StringBuilder r8 = r10.append(r8)     // Catch: java.lang.Throwable -> L211
                java.lang.StringBuilder r8 = r8.append(r11)     // Catch: java.lang.Throwable -> L211
                java.lang.StringBuilder r8 = r8.append(r9)     // Catch: java.lang.Throwable -> L211
                java.lang.String r9 = "\" (pool refill)"
                java.lang.StringBuilder r8 = r8.append(r9)     // Catch: java.lang.Throwable -> L211
                java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L211
                r2.log(r8)     // Catch: java.lang.Throwable -> L211
                java.lang.Object r8 = r5.getFirst()     // Catch: java.lang.Throwable -> L211
                java.lang.String r8 = (java.lang.String) r8     // Catch: java.lang.Throwable -> L211
                com.softworks.ytlite.VideoEngine.loadSearchFor$default(r1, r8, r7, r6, r4)     // Catch: java.lang.Throwable -> L211
                return
            L140:
                org.json.JSONObject r8 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L211
                r8.<init>(r3)     // Catch: java.lang.Throwable -> L211
                r11 = 4
                byte[] r11 = new byte[r11]     // Catch: java.lang.Throwable -> L211
                r11 = {x0260: FILL_ARRAY_DATA  , data: [4, -83, 93, -28} // fill-array     // Catch: java.lang.Throwable -> L211
                r12 = 8
                byte[] r13 = new byte[r12]     // Catch: java.lang.Throwable -> L211
                r13 = {x0266: FILL_ARRAY_DATA  , data: [96, -56, 46, -121, -65, -60, -99, -91} // fill-array     // Catch: java.lang.Throwable -> L211
                java.lang.String r11 = com.softworks.ytlite.StringFog.decrypt(r11, r13)     // Catch: java.lang.Throwable -> L211
                java.lang.String r12 = ""
                java.lang.String r11 = r8.optString(r11, r12)     // Catch: java.lang.Throwable -> L211
                r12 = 14
                byte[] r12 = new byte[r12]     // Catch: java.lang.Throwable -> L211
                r12 = {x026e: FILL_ARRAY_DATA  , data: [-118, -116, 126, 37, 107, 109, 60, -84, -126, -44, 36, 88, 49, 54} // fill-array     // Catch: java.lang.Throwable -> L211
                r13 = 8
                byte[] r14 = new byte[r13]     // Catch: java.lang.Throwable -> L211
                r14 = {x027a: FILL_ARRAY_DATA  , data: [-27, -4, 10, 118, 31, 31, 85, -62} // fill-array     // Catch: java.lang.Throwable -> L211
                java.lang.String r12 = com.softworks.ytlite.StringFog.decrypt(r12, r14)     // Catch: java.lang.Throwable -> L211
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r12)     // Catch: java.lang.Throwable -> L211
                com.softworks.ytlite.VideoEngine.access$setDescriptionCache$p(r1, r11)     // Catch: java.lang.Throwable -> L211
                java.lang.String r11 = com.softworks.ytlite.VideoEngine.access$getDescriptionCache$p(r19)     // Catch: java.lang.Throwable -> L211
                int r11 = r11.length()     // Catch: java.lang.Throwable -> L211
                java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L211
                r12.<init>()     // Catch: java.lang.Throwable -> L211
                java.lang.String r13 = "description length="
                java.lang.StringBuilder r12 = r12.append(r13)     // Catch: java.lang.Throwable -> L211
                java.lang.StringBuilder r11 = r12.append(r11)     // Catch: java.lang.Throwable -> L211
                java.lang.String r11 = r11.toString()     // Catch: java.lang.Throwable -> L211
                r2.log(r11)     // Catch: java.lang.Throwable -> L211
                java.lang.String r11 = com.softworks.ytlite.VideoEngine.access$getDescriptionCache$p(r19)     // Catch: java.lang.Throwable -> L211
                java.lang.CharSequence r11 = (java.lang.CharSequence) r11     // Catch: java.lang.Throwable -> L211
                int r11 = r11.length()     // Catch: java.lang.Throwable -> L211
                if (r11 != 0) goto L19f
                goto L1a0
            L19f:
                r9 = r7
            L1a0:
                if (r9 == 0) goto L1bc
                r9 = 48
                byte[] r9 = new byte[r9]     // Catch: java.lang.Throwable -> L211
                r9 = {x0282: FILL_ARRAY_DATA  , data: [100, 58, 80, 49, -60, 95, -105, -85, 105, 48, 77, 114, -45, 91, -105, -85, 121, 127, -63, -46, 37, 22, -110, -84, 105, 49, 68, 114, -64, 95, -125, -70, 111, 127, 74, 54, -106, 87, -108, -1, 102, 62, 79, 62, -44, 87, -124, -76} // fill-array     // Catch: java.lang.Throwable -> L211
                r11 = 8
                byte[] r12 = new byte[r11]     // Catch: java.lang.Throwable -> L211
                r12 = {x029e: FILL_ARRAY_DATA  , data: [0, 95, 35, 82, -74, 54, -25, -33} // fill-array     // Catch: java.lang.Throwable -> L211
                java.lang.String r9 = com.softworks.ytlite.StringFog.decrypt(r9, r12)     // Catch: java.lang.Throwable -> L211
                r2.log(r9)     // Catch: java.lang.Throwable -> L211
                java.lang.String r9 = com.softworks.ytlite.VideoEngine.access$targetId(r19)     // Catch: java.lang.Throwable -> L211
                goto L1f2
            L1bc:
                java.lang.String r9 = com.softworks.ytlite.VideoEngine.access$getDescriptionCache$p(r19)     // Catch: java.lang.Throwable -> L211
                r11 = 120(0x78, float:1.68E-43)
                java.lang.String r12 = kotlin.text.StringsKt.take(r9, r11)     // Catch: java.lang.Throwable -> L211
                java.lang.String r13 = "\n"
                java.lang.String r14 = " "
                r15 = 0
                r16 = 4
                r17 = 0
                java.lang.String r9 = kotlin.text.StringsKt.replace$default(r12, r13, r14, r15, r16, r17)     // Catch: java.lang.Throwable -> L211
                java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L211
                r11.<init>()     // Catch: java.lang.Throwable -> L211
                java.lang.String r12 = "description preview: "
                java.lang.StringBuilder r11 = r11.append(r12)     // Catch: java.lang.Throwable -> L211
                java.lang.StringBuilder r11 = r11.append(r9)     // Catch: java.lang.Throwable -> L211
                java.lang.String r11 = r11.toString()     // Catch: java.lang.Throwable -> L211
                r2.log(r11)     // Catch: java.lang.Throwable -> L211
                java.lang.String r11 = com.softworks.ytlite.VideoEngine.access$getDescriptionCache$p(r19)     // Catch: java.lang.Throwable -> L211
                java.lang.String r11 = com.softworks.ytlite.VideoEngine.access$pickSearchLine(r1, r11)     // Catch: java.lang.Throwable -> L211
                r9 = r11
            L1f2:
                java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L211
                r11.<init>()     // Catch: java.lang.Throwable -> L211
                java.lang.String r12 = "search line selected: \""
                java.lang.StringBuilder r11 = r11.append(r12)     // Catch: java.lang.Throwable -> L211
                java.lang.StringBuilder r11 = r11.append(r9)     // Catch: java.lang.Throwable -> L211
                java.lang.StringBuilder r10 = r11.append(r10)     // Catch: java.lang.Throwable -> L211
                java.lang.String r10 = r10.toString()     // Catch: java.lang.Throwable -> L211
                r2.log(r10)     // Catch: java.lang.Throwable -> L211
                com.softworks.ytlite.VideoEngine.loadSearchFor$default(r1, r9, r7, r6, r4)     // Catch: java.lang.Throwable -> L211
                goto L22e
            L211:
                r0 = move-exception
                r5 = 24
                byte[] r5 = new byte[r5]
                r5 = {x02a6: FILL_ARRAY_DATA  , data: [98, 90, -14, 16, -17, 85, -13, -45, 125, 64, -33, 26, -14, 22, -15, -37, 127, 71, -45, 85, -6, 87, -24, -42} // fill-array
                r8 = 8
                byte[] r8 = new byte[r8]
                r8 = {x02b6: FILL_ARRAY_DATA  , data: [13, 52, -74, 117, -100, 54, -127, -70} // fill-array
                java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r5, r8)
                com.softworks.ytlite.VideoEngine.access$logErr(r1, r5, r0)
                java.lang.String r5 = com.softworks.ytlite.VideoEngine.access$targetId(r19)
                com.softworks.ytlite.VideoEngine.loadSearchFor$default(r1, r5, r7, r6, r4)
            L22e:
                return
        }

        private static final void onPlayFinished$lambda$9(com.softworks.ytlite.VideoEngine r10) {
                r0 = 6
                byte[] r0 = new byte[r0]
                r0 = {x011e: FILL_ARRAY_DATA  , data: [-118, 94, -88, 107, 36, -125} // fill-array
                r1 = 8
                byte[] r2 = new byte[r1]
                r2 = {x0126: FILL_ARRAY_DATA  , data: [-2, 54, -63, 24, 0, -77, 80, 121} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                r0 = 13
                byte[] r0 = new byte[r0]
                r0 = {x012e: FILL_ARRAY_DATA  , data: [-80, -45, -24, -57, -87, -30, -70, 40, -87, -52, -31, -37, -51} // fill-array
                byte[] r2 = new byte[r1]
                r2 = {x013a: FILL_ARRAY_DATA  , data: [-32, -97, -87, -98, -119, -92, -13, 102} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
                com.softworks.ytlite.VideoEngine.access$log(r10, r0)
                r0 = 12
                byte[] r0 = new byte[r0]
                r0 = {x0142: FILL_ARRAY_DATA  , data: [-54, 90, -52, 0, -88, 43, -119, 80, -55, 94, -56, 29} // fill-array
                byte[] r2 = new byte[r1]
                r2 = {x014c: FILL_ARRAY_DATA  , data: [-70, 54, -83, 121, -18, 66, -25, 57} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
                com.softworks.ytlite.VideoEngine.access$dumpState(r10, r0)
                java.util.concurrent.atomic.AtomicBoolean r0 = com.softworks.ytlite.VideoEngine.access$getPlaying$p(r10)
                r2 = 0
                r0.set(r2)
                boolean r0 = com.softworks.ytlite.VideoEngine.access$getPostTargetMode$p(r10)
                r2 = 62
                if (r0 == 0) goto L5c
                byte[] r0 = new byte[r2]
                r0 = {x0154: FILL_ARRAY_DATA  , data: [-44, 12, 89, 95, -57, -121, 66, 66, -61, 6, 94, 11, -98, -110, 74, 92, -98, 67, 89, 95, -104, -110, 90, 16, -53, 13, 122, 71, -117, -118, 101, 89, -54, 10, 89, 67, -113, -105, 3, 84, -47, 17, 67, 69, -115, -45, 87, 81, -51, 15, 10, -55, 106, 96, 3, 89, -61, 13, 69, 89, -113, -105} // fill-array
                byte[] r1 = new byte[r1]
                r1 = {x0178: FILL_ARRAY_DATA  , data: [-92, 99, 42, 43, -22, -13, 35, 48} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
                com.softworks.ytlite.VideoEngine.access$log(r10, r0)
                return
            L5c:
                java.util.concurrent.atomic.AtomicBoolean r0 = com.softworks.ytlite.VideoEngine.access$getPlayedOnce$p(r10)
                boolean r0 = r0.get()
                java.util.concurrent.atomic.AtomicBoolean r3 = com.softworks.ytlite.VideoEngine.access$getPlayedOnce$p(r10)
                r4 = 1
                r3.set(r4)
                if (r0 == 0) goto Lbb
                r3 = 54
                byte[] r3 = new byte[r3]
                r3 = {x0180: FILL_ARRAY_DATA  , data: [6, 72, 85, -105, 41, -110, 65, -76, 30, 72, 94, -107, 40, -58, 21, -85, 82, 79, 82, -100, 32, -58, 22, -91, 6, 74, 79, -48, 56, -121, 19, -93, 23, 93, 7, 18, -52, 117, 65, -95, 28, 78, 78, -98, 41, -58, 12, -91, 11, 9, 84, -124, 35, -106} // fill-array
                byte[] r5 = new byte[r1]
                r5 = {x01a0: FILL_ARRAY_DATA  , data: [114, 41, 39, -16, 76, -26, 97, -60} // fill-array
                java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r5)
                com.softworks.ytlite.VideoEngine.access$log(r10, r3)
                r10.setTargetPlayedFull(r4)
                com.softworks.ytlite.WatchProfile r3 = com.softworks.ytlite.VideoEngine.access$getProfile$p(r10)
                if (r3 == 0) goto L93
                long r5 = r3.getWatchMs()
                r3 = 0
                r7 = 1000(0x3e8, double:4.94E-321)
                long r5 = r5 / r7
                goto L95
            L93:
                r5 = 0
            L95:
                com.softworks.ytlite.UsageSync r3 = com.softworks.ytlite.UsageSync.INSTANCE     // Catch: java.lang.Throwable -> La0
                android.content.Context r7 = com.softworks.ytlite.VideoEngine.access$getContext$p(r10)     // Catch: java.lang.Throwable -> La0
                r3.reportPlay(r7, r5)     // Catch: java.lang.Throwable -> La0
                goto Lbb
            La0:
                r3 = move-exception
                java.lang.String r7 = r3.getMessage()
                java.lang.StringBuilder r8 = new java.lang.StringBuilder
                r8.<init>()
                java.lang.String r9 = "firebase reportPlay failed: "
                java.lang.StringBuilder r8 = r8.append(r9)
                java.lang.StringBuilder r7 = r8.append(r7)
                java.lang.String r7 = r7.toString()
                com.softworks.ytlite.VideoEngine.access$log(r10, r7)
            Lbb:
                if (r0 == 0) goto Le3
                boolean r3 = com.softworks.ytlite.VideoEngine.access$getCurrentFresh$p(r10)
                if (r3 == 0) goto Le3
                java.lang.String r3 = com.softworks.ytlite.VideoEngine.access$targetId(r10)
                r5 = r3
                java.lang.CharSequence r5 = (java.lang.CharSequence) r5
                boolean r5 = kotlin.text.StringsKt.isBlank(r5)
                r5 = r5 ^ r4
                if (r5 == 0) goto Lda
                com.softworks.ytlite.Heartbeat r5 = com.softworks.ytlite.Heartbeat.INSTANCE
                android.content.Context r6 = com.softworks.ytlite.VideoEngine.access$getContext$p(r10)
                r5.markVidPlayed(r6, r3)
            Lda:
                com.softworks.ytlite.Heartbeat r5 = com.softworks.ytlite.Heartbeat.INSTANCE
                android.content.Context r6 = com.softworks.ytlite.VideoEngine.access$getContext$p(r10)
                r5.markFullWatchFinished(r6)
            Le3:
                if (r0 == 0) goto L102
                boolean r3 = com.softworks.ytlite.VideoEngine.access$getPostTargetMode$p(r10)
                if (r3 != 0) goto L102
                r2 = 74
                byte[] r2 = new byte[r2]
                r2 = {x01a8: FILL_ARRAY_DATA  , data: [31, 70, -61, 114, -52, -128, 98, 13, 8, 76, -60, 38, -107, -107, 106, 19, 85, 9, -64, 106, -128, -115, 106, 17, 8, 9, -124, -28, 97, 103, 54, 95, 29, 72, -34, 98, -114, -103, 35, 9, 6, 77, -43, 105, -110, -44, 43, 20, 10, 80, -57, 105, -109, -112, 35, 12, 10, 72, -62, 101, -119, -35, 35, 29, 10, 79, -33, 116, -124, -44, 112, 11, 0, 89} // fill-array
                byte[] r1 = new byte[r1]
                r1 = {x01d2: FILL_ARRAY_DATA  , data: [111, 41, -80, 6, -31, -12, 3, 127} // fill-array
                java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r2, r1)
                com.softworks.ytlite.VideoEngine.access$log(r10, r1)
                com.softworks.ytlite.VideoEngine.access$startPostTargetBrowse(r10)
                goto L11d
            L102:
                boolean r3 = com.softworks.ytlite.VideoEngine.access$getPostTargetMode$p(r10)
                if (r3 == 0) goto L11a
                byte[] r2 = new byte[r2]
                r2 = {x01da: FILL_ARRAY_DATA  , data: [103, -38, -20, -57, -108, 15, 58, 70, 112, -48, -21, -109, -51, 26, 50, 88, 45, -107, -20, -57, -53, 26, 34, 20, 120, -37, -49, -33, -40, 2, 29, 93, 121, -36, -20, -37, -36, 31, 123, 80, 98, -57, -10, -35, -34, 91, 47, 85, 126, -39, -65, 81, 57, -24, 123, 93, 112, -37, -16, -63, -36, 31} // fill-array
                byte[] r1 = new byte[r1]
                r1 = {x01fe: FILL_ARRAY_DATA  , data: [23, -75, -97, -77, -71, 123, 91, 52} // fill-array
                java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r2, r1)
                com.softworks.ytlite.VideoEngine.access$log(r10, r1)
                goto L11d
            L11a:
                com.softworks.ytlite.VideoEngine.access$finishCycle(r10, r4)
            L11d:
                return
        }

        private static final void onRelatedTargetFound$lambda$12(com.softworks.ytlite.VideoEngine r4, com.softworks.ytlite.VideoEngine.JsBridge r5) {
                r0 = 6
                byte[] r1 = new byte[r0]
                r1 = {x0094: FILL_ARRAY_DATA  , data: [-120, 103, 74, 59, 7, 12} // fill-array
                r2 = 8
                byte[] r3 = new byte[r2]
                r3 = {x009c: FILL_ARRAY_DATA  , data: [-4, 15, 35, 72, 35, 60, 94, -119} // fill-array
                java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r3)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
                byte[] r0 = new byte[r0]
                r0 = {x00a4: FILL_ARRAY_DATA  , data: [77, -72, 80, -78, -108, 112} // fill-array
                byte[] r1 = new byte[r2]
                r1 = {x00ac: FILL_ARRAY_DATA  , data: [57, -48, 57, -63, -80, 65, 38, -99} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                boolean r0 = com.softworks.ytlite.VideoEngine.access$getBrowseMode$p(r4)
                if (r0 != 0) goto L3f
                r0 = 57
                byte[] r0 = new byte[r0]
                r0 = {x00b4: FILL_ARRAY_DATA  , data: [14, 62, 127, -11, 90, -2, -94, -101, 5, 4, 76, -30, 81, -6, -94, -72, 14, 37, 67, -12, 22, -10, -79, -112, 14, 34, 72, -12, 22, 125, 86, 109, 65, 50, 95, -1, 65, -20, -77, -77, 14, 52, 72, -80, 87, -13, -92, -101, 0, 52, 84, -80, 80, -2, -70, -115, 4} // fill-array
                byte[] r1 = new byte[r2]
                r1 = {x00d6: FILL_ARRAY_DATA  , data: [97, 80, 45, -112, 54, -97, -42, -2} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
                r5.log(r0)
                return
            L3f:
                r0 = 63
                byte[] r0 = new byte[r0]
                r0 = {x00de: FILL_ARRAY_DATA  , data: [-121, 34, 53, 41, 71, -115, -54, -28, -118, 63, 42, 100, 20, -68, -85, -38, -94, 21, 14, 126, 114, -89, -65, -58, -95, 112, 51, 48, 20, -102, -113, -28, -124, 36, 63, 58, 20, -101, -125, -20, -128, 50, 59, 44, 20, 10, 106, 27, -59, 36, 59, 46, 20, -116, -125, -5, -107, 49, 46, 61, 92, -115, -114} // fill-array
                byte[] r1 = new byte[r2]
                r1 = {x0102: FILL_ARRAY_DATA  , data: [-27, 80, 90, 94, 52, -24, -22, -120} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
                r5.log(r0)
                r0 = 18
                byte[] r0 = new byte[r0]
                r0 = {x010a: FILL_ARRAY_DATA  , data: [80, -38, -31, -14, 87, -5, 49, -100, 67, -51, -22, -10, 87, -40, 58, -67, 76, -37} // fill-array
                byte[] r1 = new byte[r2]
                r1 = {x0118: FILL_ARRAY_DATA  , data: [34, -65, -115, -109, 35, -98, 85, -56} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
                com.softworks.ytlite.VideoEngine.access$dumpState(r4, r0)
                java.lang.String r0 = ""
                com.softworks.ytlite.VideoEngine.access$setCurrentKeyword$p(r4, r0)
                r0 = 1
                com.softworks.ytlite.VideoEngine.access$setBrowseWatchCancelled$p(r4, r0)
                java.lang.Runnable r0 = com.softworks.ytlite.VideoEngine.access$getBrowseWatchTask$p(r4)
                if (r0 == 0) goto L7c
                r1 = 0
                android.os.Handler r2 = com.softworks.ytlite.VideoEngine.access$getMainHandler$p(r4)
                r2.removeCallbacks(r0)
            L7c:
                r0 = 0
                com.softworks.ytlite.VideoEngine.access$setBrowseWatchTask$p(r4, r0)
                r0 = 0
                com.softworks.ytlite.VideoEngine.access$setExpectBrowseWatch$p(r4, r0)
                android.os.Handler r0 = com.softworks.ytlite.VideoEngine.access$getMainHandler$p(r4)
                com.softworks.ytlite.VideoEngine$JsBridge$$ExternalSyntheticLambda8 r1 = new com.softworks.ytlite.VideoEngine$JsBridge$$ExternalSyntheticLambda8
                r1.<init>(r4, r5)
                r2 = 10000(0x2710, double:4.9407E-320)
                r0.postDelayed(r1, r2)
                return
        }

        private static final void onRelatedTargetFound$lambda$12$lambda$11(com.softworks.ytlite.VideoEngine r4, com.softworks.ytlite.VideoEngine.JsBridge r5) {
                r0 = 6
                byte[] r1 = new byte[r0]
                r1 = {x006e: FILL_ARRAY_DATA  , data: [-128, 49, -27, -20, -55, -122} // fill-array
                r2 = 8
                byte[] r3 = new byte[r2]
                r3 = {x0076: FILL_ARRAY_DATA  , data: [-12, 89, -116, -97, -19, -74, 49, -30} // fill-array
                java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r3)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
                byte[] r0 = new byte[r0]
                r0 = {x007e: FILL_ARRAY_DATA  , data: [-73, 71, 29, -2, -22, 91} // fill-array
                byte[] r1 = new byte[r2]
                r1 = {x0086: FILL_ARRAY_DATA  , data: [-61, 47, 116, -115, -50, 106, -125, 24} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                java.util.concurrent.atomic.AtomicBoolean r0 = com.softworks.ytlite.VideoEngine.access$getRunning$p(r4)
                boolean r0 = r0.get()
                if (r0 != 0) goto L30
                return
            L30:
                boolean r0 = com.softworks.ytlite.VideoEngine.access$getBrowseMode$p(r4)
                if (r0 == 0) goto L6d
                java.util.concurrent.atomic.AtomicBoolean r0 = com.softworks.ytlite.VideoEngine.access$getPlayerInjected$p(r4)
                boolean r0 = r0.get()
                if (r0 != 0) goto L6d
                r0 = 71
                byte[] r0 = new byte[r0]
                r0 = {x008e: FILL_ARRAY_DATA  , data: [-61, -31, -90, 61, 39, 127, -77, 46, -50, -4, -71, 112, 116, 110, -14, 48, -58, -10, -67, 106, 58, 127, -27, 39, -45, -77, -86, 37, 58, 124, -6, 48, -52, -10, -83, 106, 53, 124, -25, 39, -45, -77, -69, 47, 56, 123, -25, 39, -59, -77, -67, 43, 36, 58, 113, -62, 50, -77, -69, 47, 39, 111, -2, 43, -49, -12, -23, 38, 59, 117, -29} // fill-array
                byte[] r1 = new byte[r2]
                r1 = {x00b6: FILL_ARRAY_DATA  , data: [-95, -109, -55, 74, 84, 26, -109, 66} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
                r5.log(r0)
                r0 = 17
                byte[] r0 = new byte[r0]
                r0 = {x00be: FILL_ARRAY_DATA  , data: [-108, 77, -60, -55, 53, -28, 12, 42, -121, 88, -4, -63, 44, -28, 7, 11, -110} // fill-array
                byte[] r1 = new byte[r2]
                r1 = {x00cc: FILL_ARRAY_DATA  , data: [-26, 40, -88, -88, 65, -127, 104, 126} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
                com.softworks.ytlite.VideoEngine.access$dumpState(r4, r0)
                r0 = 0
                com.softworks.ytlite.VideoEngine.access$setBrowseWatchCancelled$p(r4, r0)
                com.softworks.ytlite.VideoEngine.access$browseNextRound(r4)
            L6d:
                return
        }

        private static final void onSearchMissed$lambda$7(com.softworks.ytlite.VideoEngine r9, com.softworks.ytlite.VideoEngine.JsBridge r10) {
                r0 = 6
                byte[] r1 = new byte[r0]
                r1 = {x01d6: FILL_ARRAY_DATA  , data: [-73, 28, -127, 82, -61, 32} // fill-array
                r2 = 8
                byte[] r3 = new byte[r2]
                r3 = {x01de: FILL_ARRAY_DATA  , data: [-61, 116, -24, 33, -25, 16, -30, 45} // fill-array
                java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r3)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r1)
                byte[] r0 = new byte[r0]
                r0 = {x01e6: FILL_ARRAY_DATA  , data: [-36, -90, 74, -16, 84, -51} // fill-array
                byte[] r1 = new byte[r2]
                r1 = {x01ee: FILL_ARRAY_DATA  , data: [-88, -50, 35, -125, 112, -4, 122, 28} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                java.util.concurrent.atomic.AtomicBoolean r0 = com.softworks.ytlite.VideoEngine.access$getRunning$p(r9)
                boolean r0 = r0.get()
                if (r0 != 0) goto L30
                return
            L30:
                boolean r0 = com.softworks.ytlite.VideoEngine.access$getBrowseMode$p(r9)
                r1 = 0
                if (r0 == 0) goto L8c
                boolean r0 = com.softworks.ytlite.VideoEngine.access$getPostTargetMode$p(r9)
                if (r0 == 0) goto L72
                int r0 = com.softworks.ytlite.VideoEngine.access$getPostTargetRound$p(r9)
                int r2 = com.softworks.ytlite.VideoEngine.access$getPostTargetTotal$p(r9)
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                java.lang.String r4 = "post-target tail round "
                java.lang.StringBuilder r3 = r3.append(r4)
                java.lang.StringBuilder r0 = r3.append(r0)
                java.lang.String r3 = "/"
                java.lang.StringBuilder r0 = r0.append(r3)
                java.lang.StringBuilder r0 = r0.append(r2)
                java.lang.String r2 = ": no clickable results – next tail round"
                java.lang.StringBuilder r0 = r0.append(r2)
                java.lang.String r0 = r0.toString()
                r10.log(r0)
                com.softworks.ytlite.VideoEngine.access$setTypedSearchPending$p(r9, r1)
                com.softworks.ytlite.VideoEngine.access$postTargetNextRound(r9)
                return
            L72:
                r0 = 49
                byte[] r0 = new byte[r0]
                r0 = {x01f6: FILL_ARRAY_DATA  , data: [-54, 46, -48, 93, -52, 17, 67, -56, -57, 41, -47, 78, -123, 84, 13, -43, -120, 63, -45, 67, -36, 31, 2, -40, -60, 57, -97, 88, -38, 7, 22, -42, -36, 47, -97, -56, 63, -25, 67, -44, -51, 36, -53, 10, -51, 27, 22, -44, -52} // fill-array
                byte[] r2 = new byte[r2]
                r2 = {x0214: FILL_ARRAY_DATA  , data: [-88, 92, -65, 42, -65, 116, 99, -70} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
                r10.log(r0)
                com.softworks.ytlite.VideoEngine.access$setTypedSearchPending$p(r9, r1)
                com.softworks.ytlite.VideoEngine.access$browseNextRound(r9)
                return
            L8c:
                int r0 = com.softworks.ytlite.VideoEngine.access$getSearchAttempts$p(r9)
                int r0 = r0 + 1
                com.softworks.ytlite.VideoEngine.access$setSearchAttempts$p(r9, r0)
                int r0 = com.softworks.ytlite.VideoEngine.access$getSearchAttempts$p(r9)
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                java.lang.String r4 = "search miss #"
                java.lang.StringBuilder r3 = r3.append(r4)
                java.lang.StringBuilder r0 = r3.append(r0)
                java.lang.String r3 = " – picking next keyword"
                java.lang.StringBuilder r0 = r0.append(r3)
                java.lang.String r0 = r0.toString()
                r10.log(r0)
                r0 = 10
                byte[] r0 = new byte[r0]
                r0 = {x021c: FILL_ARRAY_DATA  , data: [85, 123, 0, 55, 1, 39, 103, -109, 85, 109} // fill-array
                byte[] r2 = new byte[r2]
                r2 = {x0226: FILL_ARRAY_DATA  , data: [38, 30, 97, 69, 98, 79, 42, -6} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
                com.softworks.ytlite.VideoEngine.access$dumpState(r9, r0)
                com.softworks.ytlite.SearchKeywords r2 = com.softworks.ytlite.SearchKeywords.INSTANCE
                java.util.List r3 = com.softworks.ytlite.VideoEngine.access$currentTargetKeywords(r9)
                long r4 = com.softworks.ytlite.VideoEngine.access$buildDeviceSeed(r9)
                com.softworks.ytlite.Heartbeat r0 = com.softworks.ytlite.Heartbeat.INSTANCE
                android.content.Context r6 = com.softworks.ytlite.VideoEngine.access$getContext$p(r9)
                int r6 = r0.keywordIndex(r6)
                com.softworks.ytlite.Heartbeat r0 = com.softworks.ytlite.Heartbeat.INSTANCE
                android.content.Context r7 = com.softworks.ytlite.VideoEngine.access$getContext$p(r9)
                java.util.Set r7 = r0.usedKeywords(r7)
                android.content.Context r8 = com.softworks.ytlite.VideoEngine.access$getContext$p(r9)
                kotlin.Pair r0 = r2.nextTargetKeyword(r3, r4, r6, r7, r8)
                java.lang.Object r2 = r0.getFirst()
                java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                boolean r2 = kotlin.text.StringsKt.isBlank(r2)
                r2 = r2 ^ 1
                if (r2 == 0) goto L1b2
                com.softworks.ytlite.Heartbeat r2 = com.softworks.ytlite.Heartbeat.INSTANCE
                android.content.Context r3 = com.softworks.ytlite.VideoEngine.access$getContext$p(r9)
                r2.advanceKeywordIndex(r3)
                com.softworks.ytlite.Heartbeat r2 = com.softworks.ytlite.Heartbeat.INSTANCE
                android.content.Context r3 = com.softworks.ytlite.VideoEngine.access$getContext$p(r9)
                java.lang.Object r4 = r0.getFirst()
                java.lang.String r4 = (java.lang.String) r4
                r2.markKeywordUsed(r3, r4)
                java.lang.Object r2 = r0.getFirst()
                java.lang.String r2 = (java.lang.String) r2
                com.softworks.ytlite.VideoEngine.access$setCurrentKeyword$p(r9, r2)
                int r2 = com.softworks.ytlite.VideoEngine.access$getSearchAttempts$p(r9)
                java.lang.Object r3 = r0.getSecond()
                java.lang.Object r4 = r0.getFirst()
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                r5.<init>()
                java.lang.String r6 = "search retry #"
                java.lang.StringBuilder r5 = r5.append(r6)
                java.lang.StringBuilder r2 = r5.append(r2)
                java.lang.String r5 = " keyword #"
                java.lang.StringBuilder r2 = r2.append(r5)
                java.lang.StringBuilder r2 = r2.append(r3)
                java.lang.String r3 = ": \""
                java.lang.StringBuilder r2 = r2.append(r3)
                java.lang.StringBuilder r2 = r2.append(r4)
                java.lang.String r3 = "\""
                java.lang.StringBuilder r2 = r2.append(r3)
                java.lang.String r2 = r2.toString()
                r10.log(r2)
                r2 = 0
                com.softworks.ytlite.VideoEngine.access$setClickerInjectedUrl$p(r9, r2)
                java.lang.Runnable r3 = com.softworks.ytlite.VideoEngine.access$getClickWatchdogTask$p(r9)
                if (r3 == 0) goto L16e
                r4 = 0
                android.os.Handler r5 = com.softworks.ytlite.VideoEngine.access$getMainHandler$p(r9)
                r5.removeCallbacks(r3)
                com.softworks.ytlite.VideoEngine.access$setClickWatchdogTask$p(r9, r2)
            L16e:
                java.lang.Runnable r3 = com.softworks.ytlite.VideoEngine.access$getSearchTypeTask$p(r9)
                if (r3 == 0) goto L17f
                r4 = 0
                android.os.Handler r5 = com.softworks.ytlite.VideoEngine.access$getMainHandler$p(r9)
                r5.removeCallbacks(r3)
                com.softworks.ytlite.VideoEngine.access$setSearchTypeTask$p(r9, r2)
            L17f:
                java.util.concurrent.atomic.AtomicBoolean r2 = com.softworks.ytlite.VideoEngine.access$getTypedSearchActive$p(r9)
                r2.set(r1)
                com.softworks.ytlite.VideoEngine.access$setTypedSearchPending$p(r9, r1)
                java.util.concurrent.atomic.AtomicInteger r1 = com.softworks.ytlite.VideoEngine.access$getSearchGen$p(r9)
                r1.incrementAndGet()
                android.os.Handler r1 = com.softworks.ytlite.VideoEngine.access$getMainHandler$p(r9)
                com.softworks.ytlite.VideoEngine$JsBridge$$ExternalSyntheticLambda5 r2 = new com.softworks.ytlite.VideoEngine$JsBridge$$ExternalSyntheticLambda5
                r2.<init>(r9, r0)
                r3 = 4000(0xfa0, float:5.605E-42)
                long r3 = (long) r3
                java.util.Random r5 = new java.util.Random
                r5.<init>()
                long r5 = r5.nextLong()
                r7 = 5000(0x1388, float:7.006E-42)
                long r7 = (long) r7
                long r5 = r5 % r7
                long r5 = java.lang.Math.abs(r5)
                long r3 = r3 + r5
                r1.postDelayed(r2, r3)
                goto L1d5
            L1b2:
                int r1 = com.softworks.ytlite.VideoEngine.access$getSearchStage$p(r9)
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                java.lang.String r3 = "stage "
                java.lang.StringBuilder r2 = r2.append(r3)
                java.lang.StringBuilder r1 = r2.append(r1)
                java.lang.String r2 = " pool exhausted – advancing search-fallback ladder"
                java.lang.StringBuilder r1 = r1.append(r2)
                java.lang.String r1 = r1.toString()
                r10.log(r1)
                com.softworks.ytlite.VideoEngine.access$ladderRetrySearch(r9)
            L1d5:
                return
        }

        private static final void onSearchMissed$lambda$7$lambda$6(com.softworks.ytlite.VideoEngine r3, kotlin.Pair r4) {
                r0 = 6
                byte[] r0 = new byte[r0]
                r0 = {x0034: FILL_ARRAY_DATA  , data: [-46, -111, -13, 97, 109, -68} // fill-array
                r1 = 8
                byte[] r2 = new byte[r1]
                r2 = {x003c: FILL_ARRAY_DATA  , data: [-90, -7, -102, 18, 73, -116, -109, 77} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                r0 = 3
                byte[] r0 = new byte[r0]
                r0 = {x0044: FILL_ARRAY_DATA  , data: [-72, -65, 84} // fill-array
                byte[] r1 = new byte[r1]
                r1 = {x004a: FILL_ARRAY_DATA  , data: [-100, -44, 35, -39, 83, -60, -112, 58} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                java.lang.Object r0 = r4.getFirst()
                java.lang.String r0 = (java.lang.String) r0
                boolean r1 = com.softworks.ytlite.VideoEngine.access$getOrganicMiss$p(r3)
                com.softworks.ytlite.VideoEngine.access$loadSearchFor(r3, r0, r1)
                return
        }

        private static final void onVideoClicked$lambda$2(com.softworks.ytlite.VideoEngine r5, com.softworks.ytlite.VideoEngine.JsBridge r6) {
                r0 = 6
                byte[] r1 = new byte[r0]
                r1 = {x0114: FILL_ARRAY_DATA  , data: [16, 17, -14, -7, -122, -24} // fill-array
                r2 = 8
                byte[] r3 = new byte[r2]
                r3 = {x011c: FILL_ARRAY_DATA  , data: [100, 121, -101, -118, -94, -40, -86, 121} // fill-array
                java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r3)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
                byte[] r0 = new byte[r0]
                r0 = {x0124: FILL_ARRAY_DATA  , data: [-110, 118, 22, 30, 92, 24} // fill-array
                byte[] r1 = new byte[r2]
                r1 = {x012c: FILL_ARRAY_DATA  , data: [-26, 30, 127, 109, 120, 41, 11, 61} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                java.util.concurrent.atomic.AtomicBoolean r0 = com.softworks.ytlite.VideoEngine.access$getRunning$p(r5)
                boolean r0 = r0.get()
                if (r0 != 0) goto L30
                return
            L30:
                boolean r0 = com.softworks.ytlite.VideoEngine.access$getPostTargetMode$p(r5)
                if (r0 == 0) goto L99
                boolean r0 = com.softworks.ytlite.VideoEngine.access$getExpectBrowseWatch$p(r5)
                java.lang.String r1 = "/"
                java.lang.String r2 = "post-target tail round "
                if (r0 == 0) goto L6b
                int r0 = com.softworks.ytlite.VideoEngine.access$getPostTargetRound$p(r5)
                int r3 = com.softworks.ytlite.VideoEngine.access$getPostTargetTotal$p(r5)
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                java.lang.StringBuilder r2 = r4.append(r2)
                java.lang.StringBuilder r0 = r2.append(r0)
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.StringBuilder r0 = r0.append(r3)
                java.lang.String r1 = ": stale watchdog after watch arrived – ignored"
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                r6.log(r0)
                return
            L6b:
                int r0 = com.softworks.ytlite.VideoEngine.access$getPostTargetRound$p(r5)
                int r3 = com.softworks.ytlite.VideoEngine.access$getPostTargetTotal$p(r5)
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                java.lang.StringBuilder r2 = r4.append(r2)
                java.lang.StringBuilder r0 = r2.append(r0)
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.StringBuilder r0 = r0.append(r3)
                java.lang.String r1 = ": watch URL never arrived after tap – recovering (next tail round)"
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                r6.log(r0)
                com.softworks.ytlite.VideoEngine.access$postTargetNextRound(r5)
                return
            L99:
                boolean r0 = com.softworks.ytlite.VideoEngine.access$getExpectBrowseWatch$p(r5)
                if (r0 != 0) goto L113
                java.util.concurrent.atomic.AtomicBoolean r0 = com.softworks.ytlite.VideoEngine.access$getPlayerInjected$p(r5)
                boolean r0 = r0.get()
                if (r0 == 0) goto Laa
                goto L113
            Laa:
                boolean r0 = com.softworks.ytlite.VideoEngine.access$getBrowseMode$p(r5)
                r1 = 19
                if (r0 == 0) goto Le7
                int r0 = com.softworks.ytlite.VideoEngine.access$getBrowseRound$p(r5)
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                java.lang.String r4 = "browse round "
                java.lang.StringBuilder r3 = r3.append(r4)
                java.lang.StringBuilder r0 = r3.append(r0)
                java.lang.String r3 = ": watch URL never arrived after tap – recovering (next round)"
                java.lang.StringBuilder r0 = r0.append(r3)
                java.lang.String r0 = r0.toString()
                r6.log(r0)
                byte[] r0 = new byte[r1]
                r0 = {x0134: FILL_ARRAY_DATA  , data: [79, -56, -19, 107, 7, -109, 37, 20, 79, -52, -32, 103, 11, -122, 54, 15, 91, -41, -31} // fill-array
                byte[] r1 = new byte[r2]
                r1 = {x0142: FILL_ARRAY_DATA  , data: [44, -92, -124, 8, 108, -60, 68, 96} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
                com.softworks.ytlite.VideoEngine.access$dumpState(r5, r0)
                com.softworks.ytlite.VideoEngine.access$browseNextRound(r5)
                goto L112
            Le7:
                r0 = 59
                byte[] r0 = new byte[r0]
                r0 = {x014a: FILL_ARRAY_DATA  , data: [-125, -114, 79, -12, -85, -59, 119, -122, -106, -101, 94, -5, -18, -28, 5, -67, -41, -127, 88, -27, -85, -61, 119, -112, -123, -99, 84, -27, -85, -43, 119, -112, -111, -101, 88, -31, -18, -46, 59, -104, -108, -124, 29, 113, 78, 34, 119, -126, -110, -114, 79, -16, -90, -111, 37, -108, -125, -99, 68} // fill-array
                byte[] r3 = new byte[r2]
                r3 = {x016c: FILL_ARRAY_DATA  , data: [-9, -17, 61, -109, -50, -79, 87, -15} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r3)
                r6.log(r0)
                byte[] r0 = new byte[r1]
                r0 = {x0174: FILL_ARRAY_DATA  , data: [-76, -82, -36, 63, -51, 1, -61, -77, -76, -86, -47, 51, -63, 5, -57, -90, -91, -95, -35} // fill-array
                byte[] r1 = new byte[r2]
                r1 = {x0182: FILL_ARRAY_DATA  , data: [-41, -62, -75, 92, -90, 86, -94, -57} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
                com.softworks.ytlite.VideoEngine.access$dumpState(r5, r0)
                r0 = 0
                com.softworks.ytlite.VideoEngine.access$setClickerInjectedUrl$p(r5, r0)
                r6.onSearchMissed()
            L112:
                return
            L113:
                return
        }

        @android.webkit.JavascriptInterface
        public final void heartbeat(boolean r5, double r6) {
                r4 = this;
                long r0 = (long) r6
                com.softworks.ytlite.VideoEngine r2 = r4.this$0
                long r2 = com.softworks.ytlite.VideoEngine.access$getLastHeartbeatSec$p(r2)
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 != 0) goto L13
                com.softworks.ytlite.VideoEngine r2 = r4.this$0
                boolean r2 = com.softworks.ytlite.VideoEngine.access$getLastHeartbeatPaused$p(r2)
                if (r5 == r2) goto L4f
            L13:
                com.softworks.ytlite.VideoEngine r2 = r4.this$0
                com.softworks.ytlite.VideoEngine.access$setLastHeartbeatSec$p(r2, r0)
                com.softworks.ytlite.VideoEngine r2 = r4.this$0
                com.softworks.ytlite.VideoEngine.access$setLastHeartbeatPaused$p(r2, r5)
                com.softworks.ytlite.VideoEngine r2 = r4.this$0
                java.util.concurrent.atomic.AtomicBoolean r2 = com.softworks.ytlite.VideoEngine.access$getRunning$p(r2)
                boolean r2 = r2.get()
                if (r2 == 0) goto L4f
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                java.lang.String r3 = "hb: paused="
                java.lang.StringBuilder r2 = r2.append(r3)
                java.lang.StringBuilder r2 = r2.append(r5)
                java.lang.String r3 = " t="
                java.lang.StringBuilder r2 = r2.append(r3)
                java.lang.StringBuilder r2 = r2.append(r0)
                java.lang.String r3 = "s"
                java.lang.StringBuilder r2 = r2.append(r3)
                java.lang.String r2 = r2.toString()
                r4.log(r2)
            L4f:
                com.softworks.ytlite.VideoEngine r2 = r4.this$0
                java.util.concurrent.atomic.AtomicBoolean r2 = com.softworks.ytlite.VideoEngine.access$getRunning$p(r2)
                boolean r2 = r2.get()
                if (r2 == 0) goto L66
                com.softworks.ytlite.Heartbeat r2 = com.softworks.ytlite.Heartbeat.INSTANCE
                com.softworks.ytlite.VideoEngine r3 = r4.this$0
                android.content.Context r3 = com.softworks.ytlite.VideoEngine.access$getContext$p(r3)
                r2.mark(r3, r5, r6)
            L66:
                return
        }

        @android.webkit.JavascriptInterface
        public final void log(java.lang.String r4) {
                r3 = this;
                r0 = 3
                byte[] r0 = new byte[r0]
                r0 = {x002e: FILL_ARRAY_DATA  , data: [-16, -126, 51} // fill-array
                r1 = 8
                byte[] r1 = new byte[r1]
                r1 = {x0034: FILL_ARRAY_DATA  , data: [-99, -15, 84, 23, -64, 47, -63, -9} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                com.softworks.ytlite.VideoEngine r0 = r3.this$0
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = "js: "
                java.lang.StringBuilder r1 = r1.append(r2)
                java.lang.StringBuilder r1 = r1.append(r4)
                java.lang.String r1 = r1.toString()
                com.softworks.ytlite.VideoEngine.access$log(r0, r1)
                return
        }

        @android.webkit.JavascriptInterface
        public final void nativeMove(double r15, double r17, double r19, double r21, int r23) {
                r14 = this;
                r0 = r14
                com.softworks.ytlite.VideoEngine r1 = r0.this$0
                android.os.Handler r1 = com.softworks.ytlite.VideoEngine.access$getMainHandler$p(r1)
                com.softworks.ytlite.VideoEngine r3 = r0.this$0
                com.softworks.ytlite.VideoEngine$JsBridge$$ExternalSyntheticLambda4 r13 = new com.softworks.ytlite.VideoEngine$JsBridge$$ExternalSyntheticLambda4
                r2 = r13
                r4 = r23
                r5 = r15
                r7 = r17
                r9 = r19
                r11 = r21
                r2.<init>(r3, r4, r5, r7, r9, r11)
                r1.post(r13)
                return
        }

        @android.webkit.JavascriptInterface
        public final void nativeTap(double r12, double r14, double r16) {
                r11 = this;
                r0 = r11
                com.softworks.ytlite.VideoEngine r1 = r0.this$0
                android.os.Handler r1 = com.softworks.ytlite.VideoEngine.access$getMainHandler$p(r1)
                com.softworks.ytlite.VideoEngine r3 = r0.this$0
                com.softworks.ytlite.VideoEngine$JsBridge$$ExternalSyntheticLambda3 r10 = new com.softworks.ytlite.VideoEngine$JsBridge$$ExternalSyntheticLambda3
                r2 = r10
                r4 = r12
                r6 = r14
                r8 = r16
                r2.<init>(r3, r4, r6, r8)
                r1.post(r10)
                return
        }

        @android.webkit.JavascriptInterface
        public final void onBrowseVideoSeen(java.lang.String r4) {
                r3 = this;
                r0 = 3
                byte[] r0 = new byte[r0]
                r0 = {x0026: FILL_ARRAY_DATA  , data: [1, -92, 90} // fill-array
                r1 = 8
                byte[] r1 = new byte[r1]
                r1 = {x002c: FILL_ARRAY_DATA  , data: [119, -51, 62, -124, -105, -63, -97, -40} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                com.softworks.ytlite.VideoEngine r0 = r3.this$0
                android.os.Handler r0 = com.softworks.ytlite.VideoEngine.access$getMainHandler$p(r0)
                com.softworks.ytlite.VideoEngine r1 = r3.this$0
                com.softworks.ytlite.VideoEngine$JsBridge$$ExternalSyntheticLambda7 r2 = new com.softworks.ytlite.VideoEngine$JsBridge$$ExternalSyntheticLambda7
                r2.<init>(r1, r4, r3)
                r0.post(r2)
                return
        }

        @android.webkit.JavascriptInterface
        public final void onDescription(java.lang.String r4) {
                r3 = this;
                r0 = 4
                byte[] r0 = new byte[r0]
                r0 = {x0026: FILL_ARRAY_DATA  , data: [-51, 80, 15, 0} // fill-array
                r1 = 8
                byte[] r1 = new byte[r1]
                r1 = {x002c: FILL_ARRAY_DATA  , data: [-89, 35, 96, 110, 81, -82, -82, -48} // fill-array
                java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                com.softworks.ytlite.VideoEngine r0 = r3.this$0
                android.os.Handler r0 = com.softworks.ytlite.VideoEngine.access$getMainHandler$p(r0)
                com.softworks.ytlite.VideoEngine r1 = r3.this$0
                com.softworks.ytlite.VideoEngine$JsBridge$$ExternalSyntheticLambda0 r2 = new com.softworks.ytlite.VideoEngine$JsBridge$$ExternalSyntheticLambda0
                r2.<init>(r1, r3, r4)
                r0.post(r2)
                return
        }

        @android.webkit.JavascriptInterface
        public final void onPlayFinished() {
                r3 = this;
                com.softworks.ytlite.VideoEngine r0 = r3.this$0
                android.os.Handler r0 = com.softworks.ytlite.VideoEngine.access$getMainHandler$p(r0)
                com.softworks.ytlite.VideoEngine r1 = r3.this$0
                com.softworks.ytlite.VideoEngine$JsBridge$$ExternalSyntheticLambda2 r2 = new com.softworks.ytlite.VideoEngine$JsBridge$$ExternalSyntheticLambda2
                r2.<init>(r1)
                r0.post(r2)
                return
        }

        @android.webkit.JavascriptInterface
        public final void onPlayStarted() {
                r7 = this;
                com.softworks.ytlite.VideoEngine r0 = r7.this$0
                boolean r0 = com.softworks.ytlite.VideoEngine.access$getPostTargetMode$p(r0)
                r1 = 8
                if (r0 == 0) goto L20
                com.softworks.ytlite.VideoEngine r0 = r7.this$0
                r2 = 48
                byte[] r2 = new byte[r2]
                r2 = {x0114: FILL_ARRAY_DATA  , data: [113, 127, -77, 118, 52, -82, -99, 30, 102, 117, -76, 34, 109, -69, -107, 0, 59, 48, -78, 99, 119, -66, -109, 1, 33, 102, -87, 102, 124, -75, -36, 28, 109, 113, -71, 107, 119, -67, -36, 68, 104, 119, -82, 109, 107, -65, -104, 69} // fill-array
                byte[] r1 = new byte[r1]
                r1 = {x0130: FILL_ARRAY_DATA  , data: [1, 16, -64, 2, 25, -38, -4, 108} // fill-array
                java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r2, r1)
                com.softworks.ytlite.VideoEngine.access$log(r0, r1)
                return
            L20:
                com.softworks.ytlite.VideoEngine r0 = r7.this$0
                java.util.concurrent.atomic.AtomicBoolean r0 = com.softworks.ytlite.VideoEngine.access$getPlayedOnce$p(r0)
                r2 = 0
                r3 = 1
                boolean r0 = r0.compareAndSet(r2, r3)
                if (r0 != 0) goto L44
                com.softworks.ytlite.VideoEngine r0 = r7.this$0
                r2 = 52
                byte[] r2 = new byte[r2]
                r2 = {x0138: FILL_ARRAY_DATA  , data: [43, 100, 96, -16, -57, -119, 72, -41, 37, 120, 68, -7, -62, -48, 127, -42, 52, 102, 89, -1, -57, -124, 126, -125, 45, 109, 94, -13, -44, -107, 127, -125, 108, 121, 81, -15, -61, -48, 109, -54, 32, 111, 95, -68, -44, -107, 54, -45, 40, 107, 73, -75} // fill-array
                byte[] r1 = new byte[r1]
                r1 = {x0156: FILL_ARRAY_DATA  , data: [68, 10, 48, -100, -90, -16, 27, -93} // fill-array
                java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r2, r1)
                com.softworks.ytlite.VideoEngine.access$log(r0, r1)
                return
            L44:
                com.softworks.ytlite.VideoEngine r0 = r7.this$0
                java.util.concurrent.atomic.AtomicBoolean r0 = com.softworks.ytlite.VideoEngine.access$getPlaying$p(r0)
                r0.set(r3)
                com.softworks.ytlite.VideoEngine r0 = r7.this$0
                java.util.concurrent.atomic.AtomicBoolean r0 = com.softworks.ytlite.VideoEngine.access$getHadRealPlay$p(r0)
                r0.set(r3)
                com.softworks.ytlite.VideoEngine r0 = r7.this$0
                com.softworks.ytlite.VideoEngine r4 = r7.this$0
                boolean r4 = com.softworks.ytlite.VideoEngine.access$currentSoundOn(r4)
                if (r4 == 0) goto L71
                r4 = 16
                byte[] r4 = new byte[r4]
                r4 = {x015e: FILL_ARRAY_DATA  , data: [-115, 107, -17, 83, -95, -95, -11, 100, -36, 48, -65, 23, -13, -29, -87, 101} // fill-array
                byte[] r5 = new byte[r1]
                r5 = {x016a: FILL_ARRAY_DATA  , data: [-20, 30, -117, 58, -61, -51, -112, 76} // fill-array
                java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r5)
                goto L81
            L71:
                r4 = 20
                byte[] r4 = new byte[r4]
                r4 = {x0172: FILL_ARRAY_DATA  , data: [-111, 44, 17, 28, -69, -6, -110, -122, -42, 106, 72, 95, -6, -78, -48, -128, -42, 116, 76, 70} // fill-array
                byte[] r5 = new byte[r1]
                r5 = {x0180: FILL_ARRAY_DATA  , data: [-26, 68, 120, 111, -53, -97, -32, -82} // fill-array
                java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r5)
            L81:
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                r5.<init>()
                java.lang.String r6 = "PLAY STARTED (volume="
                java.lang.StringBuilder r5 = r5.append(r6)
                java.lang.StringBuilder r4 = r5.append(r4)
                java.lang.String r5 = ", muted=false)"
                java.lang.StringBuilder r4 = r4.append(r5)
                java.lang.String r4 = r4.toString()
                com.softworks.ytlite.VideoEngine.access$log(r0, r4)
                com.softworks.ytlite.VideoEngine r0 = r7.this$0
                r4 = 11
                byte[] r4 = new byte[r4]
                r4 = {x0188: FILL_ARRAY_DATA  , data: [78, -45, -54, 113, 22, -90, 26, 113, 74, -38, -49} // fill-array
                byte[] r1 = new byte[r1]
                r1 = {x0192: FILL_ARRAY_DATA  , data: [62, -65, -85, 8, 69, -46, 123, 3} // fill-array
                java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r4, r1)
                com.softworks.ytlite.VideoEngine.access$dumpState(r0, r1)
                com.softworks.ytlite.VideoEngine r0 = r7.this$0
                com.softworks.ytlite.VideoEngine.access$showResultToast(r0, r3)
                com.softworks.ytlite.Heartbeat r0 = com.softworks.ytlite.Heartbeat.INSTANCE
                com.softworks.ytlite.VideoEngine r1 = r7.this$0
                android.content.Context r1 = com.softworks.ytlite.VideoEngine.access$getContext$p(r1)
                r4 = 0
                r0.mark(r1, r2, r4)
                com.softworks.ytlite.VideoEngine r0 = r7.this$0
                java.lang.String r0 = com.softworks.ytlite.VideoEngine.access$getCurrentKeyword$p(r0)
                java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                boolean r0 = kotlin.text.StringsKt.isBlank(r0)
                r0 = r0 ^ r3
                if (r0 == 0) goto L112
                com.softworks.ytlite.Heartbeat r0 = com.softworks.ytlite.Heartbeat.INSTANCE
                com.softworks.ytlite.VideoEngine r1 = r7.this$0
                android.content.Context r1 = com.softworks.ytlite.VideoEngine.access$getContext$p(r1)
                com.softworks.ytlite.VideoEngine r2 = r7.this$0
                java.lang.String r2 = com.softworks.ytlite.VideoEngine.access$getCurrentKeyword$p(r2)
                r0.markKeywordUsed(r1, r2)
                com.softworks.ytlite.VideoEngine r0 = r7.this$0
                com.softworks.ytlite.VideoEngine r1 = r7.this$0
                java.lang.String r1 = com.softworks.ytlite.VideoEngine.access$getCurrentKeyword$p(r1)
                com.softworks.ytlite.VideoEngine r2 = r7.this$0
                java.lang.String r2 = com.softworks.ytlite.VideoEngine.access$ts(r2)
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                java.lang.String r4 = "PLAY | keyword: \""
                java.lang.StringBuilder r3 = r3.append(r4)
                java.lang.StringBuilder r1 = r3.append(r1)
                java.lang.String r3 = "\" | "
                java.lang.StringBuilder r1 = r1.append(r3)
                java.lang.StringBuilder r1 = r1.append(r2)
                java.lang.String r1 = r1.toString()
                com.softworks.ytlite.VideoEngine.access$appendPlayLog(r0, r1)
            L112:
                return
        }

        @android.webkit.JavascriptInterface
        public final void onRelatedTargetFound() {
                r3 = this;
                com.softworks.ytlite.VideoEngine r0 = r3.this$0
                android.os.Handler r0 = com.softworks.ytlite.VideoEngine.access$getMainHandler$p(r0)
                com.softworks.ytlite.VideoEngine r1 = r3.this$0
                com.softworks.ytlite.VideoEngine$JsBridge$$ExternalSyntheticLambda9 r2 = new com.softworks.ytlite.VideoEngine$JsBridge$$ExternalSyntheticLambda9
                r2.<init>(r1, r3)
                r0.post(r2)
                return
        }

        @android.webkit.JavascriptInterface
        public final void onSearchMissed() {
                r3 = this;
                com.softworks.ytlite.VideoEngine r0 = r3.this$0
                android.os.Handler r0 = com.softworks.ytlite.VideoEngine.access$getMainHandler$p(r0)
                com.softworks.ytlite.VideoEngine r1 = r3.this$0
                com.softworks.ytlite.VideoEngine$JsBridge$$ExternalSyntheticLambda1 r2 = new com.softworks.ytlite.VideoEngine$JsBridge$$ExternalSyntheticLambda1
                r2.<init>(r1, r3)
                r0.post(r2)
                return
        }

        @android.webkit.JavascriptInterface
        public final void onTypedSearchDone(int r4) {
                r3 = this;
                com.softworks.ytlite.VideoEngine r0 = r3.this$0
                java.util.concurrent.atomic.AtomicInteger r0 = com.softworks.ytlite.VideoEngine.access$getSearchGen$p(r0)
                int r0 = r0.get()
                if (r0 == r4) goto L2b
                com.softworks.ytlite.VideoEngine r0 = r3.this$0
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = "stale typed-search submit (gen "
                java.lang.StringBuilder r1 = r1.append(r2)
                java.lang.StringBuilder r1 = r1.append(r4)
                java.lang.String r2 = ") ignored – Bug 1 fix"
                java.lang.StringBuilder r1 = r1.append(r2)
                java.lang.String r1 = r1.toString()
                com.softworks.ytlite.VideoEngine.access$log(r0, r1)
                return
            L2b:
                com.softworks.ytlite.VideoEngine r0 = r3.this$0
                r1 = 0
                com.softworks.ytlite.VideoEngine.access$setTypedSearchPending$p(r0, r1)
                com.softworks.ytlite.VideoEngine r0 = r3.this$0
                java.util.concurrent.atomic.AtomicBoolean r0 = com.softworks.ytlite.VideoEngine.access$getTypedSearchActive$p(r0)
                r0.set(r1)
                com.softworks.ytlite.VideoEngine r0 = r3.this$0
                r1 = 0
                com.softworks.ytlite.VideoEngine.access$setSearchTypeTask$p(r0, r1)
                return
        }

        @android.webkit.JavascriptInterface
        public final void onVideoClicked() {
                r4 = this;
                com.softworks.ytlite.VideoEngine r0 = r4.this$0
                r1 = 55
                byte[] r1 = new byte[r1]
                r1 = {x004a: FILL_ARRAY_DATA  , data: [-6, -119, -19, -43, 56, -13, -35, -108, -28, -123, -3, -53, 49, -29, -35, 21, 8, 127, -66, -50, 53, -15, -108, -112, -23, -104, -9, -50, 51, -89, -119, -104, -88, -101, -1, -44, 55, -17, -35, -33, -1, -115, -22, -61, 60, -29, -110, -112, -88, -115, -20, -51, 49, -29, -44} // fill-array
                r2 = 8
                byte[] r2 = new byte[r2]
                r2 = {x006a: FILL_ARRAY_DATA  , data: [-120, -20, -98, -96, 84, -121, -3, -9} // fill-array
                java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
                com.softworks.ytlite.VideoEngine.access$log(r0, r1)
                com.softworks.ytlite.VideoEngine r0 = r4.this$0
                java.lang.Runnable r0 = com.softworks.ytlite.VideoEngine.access$getClickWatchdogTask$p(r0)
                if (r0 == 0) goto L29
                com.softworks.ytlite.VideoEngine r1 = r4.this$0
                r2 = 0
                android.os.Handler r1 = com.softworks.ytlite.VideoEngine.access$getMainHandler$p(r1)
                r1.removeCallbacks(r0)
            L29:
                com.softworks.ytlite.VideoEngine r0 = r4.this$0
                com.softworks.ytlite.VideoEngine r1 = r4.this$0
                com.softworks.ytlite.VideoEngine$JsBridge$$ExternalSyntheticLambda6 r2 = new com.softworks.ytlite.VideoEngine$JsBridge$$ExternalSyntheticLambda6
                r2.<init>(r1, r4)
                com.softworks.ytlite.VideoEngine.access$setClickWatchdogTask$p(r0, r2)
                com.softworks.ytlite.VideoEngine r0 = r4.this$0
                android.os.Handler r0 = com.softworks.ytlite.VideoEngine.access$getMainHandler$p(r0)
                com.softworks.ytlite.VideoEngine r1 = r4.this$0
                java.lang.Runnable r1 = com.softworks.ytlite.VideoEngine.access$getClickWatchdogTask$p(r1)
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                r2 = 6000(0x1770, double:2.9644E-320)
                r0.postDelayed(r1, r2)
                return
        }
    }

    public static /* synthetic */ void $r8$lambda$8rEsI4y4Gbnq3WxHcuGhp6qaDQI(com.softworks.ytlite.VideoEngine r0) {
            stop$lambda$9(r0)
            return
    }

    public static /* synthetic */ void $r8$lambda$AEFWtJU5myiZiv0Cdd5vwNpzqg8(com.softworks.ytlite.VideoEngine r0, java.lang.String r1) {
            injectResultClicker$lambda$52(r0, r1)
            return
    }

    public static /* synthetic */ void $r8$lambda$LBBQWCBKPgNUoSw3GOMxMnf23Pk(com.softworks.ytlite.VideoEngine r0, java.lang.String r1) {
            loadSearchFor$lambda$33(r0, r1)
            return
    }

    public static /* synthetic */ void $r8$lambda$P3w9CYa7QZ7r_LrPGF1KpCglgBw(com.softworks.ytlite.VideoEngine r0) {
            browseStartWatch$lambda$26(r0)
            return
    }

    public static /* synthetic */ void $r8$lambda$Xd_ONXOW_zSlyYR4cgu2L5GrQ44(com.softworks.ytlite.VideoEngine r0, java.lang.String r1) {
            injectPlayerController$lambda$53(r0, r1)
            return
    }

    /* renamed from: $r8$lambda$YT-CuDNrRzo0-L3CJY7nVN0t7sQ  reason: not valid java name */
    public static /* synthetic */ void m6$r8$lambda$YTCuDNrRzo0L3CJY7nVN0t7sQ(com.softworks.ytlite.VideoEngine r0) {
            loadSearchFor$lambda$31(r0)
            return
    }

    /* renamed from: $r8$lambda$ZP_10bAdnAIUmzd2JDr-3IGeLek  reason: not valid java name */
    public static /* synthetic */ void m7$r8$lambda$ZP_10bAdnAIUmzd2JDr3IGeLek(com.softworks.ytlite.VideoEngine r0) {
            browseStartWatch$lambda$28(r0)
            return
    }

    /* renamed from: $r8$lambda$e-KhYFANUQN5uOQ7Fg0NC3-i5v0  reason: not valid java name */
    public static /* synthetic */ void m8$r8$lambda$eKhYFANUQN5uOQ7Fg0NC3i5v0(com.softworks.ytlite.VideoEngine r0) {
            browseStartWatch$lambda$27(r0)
            return
    }

    public static /* synthetic */ void $r8$lambda$en4Sv1W3grKIajBkWZwBDJIom3U(com.softworks.ytlite.VideoEngine r0, int r1, java.lang.String r2, java.lang.String r3) {
            typeSearchQuery$lambda$37(r0, r1, r2, r3)
            return
    }

    /* renamed from: $r8$lambda$loem-JA8_DxcCHhJV7IKdyWmSpE  reason: not valid java name */
    public static /* synthetic */ void m9$r8$lambda$loemJA8_DxcCHhJV7IKdyWmSpE(com.softworks.ytlite.VideoEngine r0, long r1) {
            start$lambda$6$lambda$5(r0, r1)
            return
    }

    public static /* synthetic */ void $r8$lambda$rN9F5Ulbk_tWcRXecsPYagQZ8Ds(com.softworks.ytlite.VideoEngine r0) {
            loadSearchFor$lambda$29(r0)
            return
    }

    /* renamed from: $r8$lambda$spgnbbI3Hg_oM1hyH-AWMXFqP_Q  reason: not valid java name */
    public static /* synthetic */ void m10$r8$lambda$spgnbbI3Hg_oM1hyHAWMXFqP_Q(com.softworks.ytlite.VideoEngine r0) {
            start$lambda$6(r0)
            return
    }

    /* renamed from: $r8$lambda$wTZUiVbcJM00ABrfVuxuRg-6UQc  reason: not valid java name */
    public static /* synthetic */ void m11$r8$lambda$wTZUiVbcJM00ABrfVuxuRg6UQc(com.softworks.ytlite.VideoEngine r0) {
            loadSearchFor$lambda$34(r0)
            return
    }

    static {
            r0 = 11
            byte[] r0 = new byte[r0]
            r0 = {x006a: FILL_ARRAY_DATA  , data: [-127, 115, 72, 81, 104, 0, -27, -46, -66, 116, 73} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0074: FILL_ARRAY_DATA  , data: [-41, 26, 44, 52, 7, 69, -117, -75} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            com.softworks.ytlite.VideoEngine.TAG = r0
            r0 = 22
            byte[] r0 = new byte[r0]
            r0 = {x007c: FILL_ARRAY_DATA  , data: [-95, 44, -35, -93, 92, -42, -15, -128, -92, 118, -48, -68, 90, -104, -85, -51, -84, 118, -54, -68, 66, -61} // fill-array
            byte[] r2 = new byte[r1]
            r2 = {x008c: FILL_ARRAY_DATA  , data: [-55, 88, -87, -45, 47, -20, -34, -81} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            com.softworks.ytlite.VideoEngine.YT_HOME = r0
            r0 = 43
            byte[] r0 = new byte[r0]
            r0 = {x0094: FILL_ARRAY_DATA  , data: [59, 110, 41, -44, -78, -46, 38, 17, 62, 52, 36, -53, -76, -100, 124, 92, 54, 52, 62, -53, -84, -57, 123, 91, 32, 111, 49, -48, -78, -41, 122, 91, 50, 104, 62, -52, -98, -103, 124, 91, 33, 99, 96} // fill-array
            byte[] r2 = new byte[r1]
            r2 = {x00ae: FILL_ARRAY_DATA  , data: [83, 26, 93, -92, -63, -24, 9, 62} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            com.softworks.ytlite.VideoEngine.YT_SEARCH = r0
            r0 = 30
            byte[] r0 = new byte[r0]
            r0 = {x00b6: FILL_ARRAY_DATA  , data: [-21, -3, -64, -94, 94, 43, -78, 113, -18, -89, -51, -67, 88, 101, -24, 60, -26, -89, -41, -67, 64, 62, -22, 63, -9, -22, -36, -19, 91, 44} // fill-array
            byte[] r2 = new byte[r1]
            r2 = {x00ca: FILL_ARRAY_DATA  , data: [-125, -119, -76, -46, 45, 17, -99, 94} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            com.softworks.ytlite.VideoEngine.YT_WATCH = r0
            com.softworks.ytlite.VideoEngine$Companion r0 = new com.softworks.ytlite.VideoEngine$Companion
            r2 = 0
            r0.<init>(r2)
            com.softworks.ytlite.VideoEngine.Companion = r0
            r0 = 25
            byte[] r0 = new byte[r0]
            r0 = {x00d2: FILL_ARRAY_DATA  , data: [108, -18, 127, -62, 116, 34, 11, 116, 118, -4, 3, -2, 47, 101, 19, 2, 14, -114, 116, -62, 121, 41, 15, 82, 30} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x00e4: FILL_ARRAY_DATA  , data: [55, -47, 89, -97, 2, 31, 35, 47} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.softworks.ytlite.VideoEngine.INTENT_VID_RE = r0
            return
    }

    public VideoEngine(android.content.Context r5) {
            r4 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x0092: FILL_ARRAY_DATA  , data: [-47, 11, 25, -107, -121, 73, -51} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x009a: FILL_ARRAY_DATA  , data: [-78, 100, 119, -31, -30, 49, -71, 111} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r4.<init>()
            r4.context = r5
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            r4.mainHandler = r0
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r1 = 0
            r0.<init>(r1)
            r4.running = r0
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r0.<init>(r1)
            r4.playing = r0
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r0.<init>(r1)
            r4.playerInjected = r0
            java.lang.String r0 = ""
            r4.descriptionCache = r0
            com.softworks.ytlite.BridgeNames r2 = com.softworks.ytlite.BridgeNames.INSTANCE
            android.content.Context r3 = r4.context
            java.lang.String r2 = r2.engine(r3)
            r4.bridgeName = r2
            com.softworks.ytlite.BridgeNames r2 = com.softworks.ytlite.BridgeNames.INSTANCE
            android.content.Context r3 = r4.context
            java.lang.String r2 = r2.flagPrefix(r3)
            r4.jsPrefix = r2
            r4.currentKeyword = r0
            r2 = -1
            r4.lastHeartbeatSec = r2
            r0 = 1
            r4.lastHeartbeatPaused = r0
            java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()
            r4.targetQueue = r2
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            r4.browseUsedThisSession = r2
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            r4.browseSeenVideos = r2
            r4.searchStage = r0
            r0 = 5
            r4.MAX_SEARCH_STAGE = r0
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r0.<init>(r1)
            r4.playedOnce = r0
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r0.<init>(r1)
            r4.hadRealPlay = r0
            java.util.concurrent.atomic.AtomicInteger r0 = new java.util.concurrent.atomic.AtomicInteger
            r0.<init>(r1)
            r4.searchGen = r0
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r0.<init>(r1)
            r4.typedSearchActive = r0
            return
    }

    public static final /* synthetic */ void access$appendPlayLog(com.softworks.ytlite.VideoEngine r0, java.lang.String r1) {
            r0.appendPlayLog(r1)
            return
    }

    public static final /* synthetic */ void access$browseNextRound(com.softworks.ytlite.VideoEngine r0) {
            r0.browseNextRound()
            return
    }

    public static final /* synthetic */ void access$browseStartWatch(com.softworks.ytlite.VideoEngine r0, java.lang.String r1, java.lang.String r2) {
            r0.browseStartWatch(r1, r2)
            return
    }

    public static final /* synthetic */ long access$buildDeviceSeed(com.softworks.ytlite.VideoEngine r2) {
            long r0 = r2.buildDeviceSeed()
            return r0
    }

    public static final /* synthetic */ boolean access$currentSoundOn(com.softworks.ytlite.VideoEngine r1) {
            boolean r0 = r1.currentSoundOn()
            return r0
    }

    public static final /* synthetic */ java.util.List access$currentTargetKeywords(com.softworks.ytlite.VideoEngine r1) {
            java.util.List r0 = r1.currentTargetKeywords()
            return r0
    }

    public static final /* synthetic */ void access$dumpState(com.softworks.ytlite.VideoEngine r0, java.lang.String r1) {
            r0.dumpState(r1)
            return
    }

    public static final /* synthetic */ void access$evaluateJsKillMedia(com.softworks.ytlite.VideoEngine r0) {
            r0.evaluateJsKillMedia()
            return
    }

    public static final /* synthetic */ void access$finishCycle(com.softworks.ytlite.VideoEngine r0, boolean r1) {
            r0.finishCycle(r1)
            return
    }

    public static final /* synthetic */ boolean access$fromUserOpen(com.softworks.ytlite.VideoEngine r1) {
            boolean r0 = r1.fromUserOpen()
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getBridgeName$p(com.softworks.ytlite.VideoEngine r1) {
            java.lang.String r0 = r1.bridgeName
            return r0
    }

    public static final /* synthetic */ boolean access$getBrowseMode$p(com.softworks.ytlite.VideoEngine r1) {
            boolean r0 = r1.browseMode
            return r0
    }

    public static final /* synthetic */ int access$getBrowseRound$p(com.softworks.ytlite.VideoEngine r1) {
            int r0 = r1.browseRound
            return r0
    }

    public static final /* synthetic */ java.util.HashSet access$getBrowseSeenVideos$p(com.softworks.ytlite.VideoEngine r1) {
            java.util.HashSet<java.lang.String> r0 = r1.browseSeenVideos
            return r0
    }

    public static final /* synthetic */ java.lang.Runnable access$getBrowseWatchTask$p(com.softworks.ytlite.VideoEngine r1) {
            java.lang.Runnable r0 = r1.browseWatchTask
            return r0
    }

    public static final /* synthetic */ java.lang.Runnable access$getClickWatchdogTask$p(com.softworks.ytlite.VideoEngine r1) {
            java.lang.Runnable r0 = r1.clickWatchdogTask
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getClickerInjectedUrl$p(com.softworks.ytlite.VideoEngine r1) {
            java.lang.String r0 = r1.clickerInjectedUrl
            return r0
    }

    public static final /* synthetic */ android.content.Context access$getContext$p(com.softworks.ytlite.VideoEngine r1) {
            android.content.Context r0 = r1.context
            return r0
    }

    public static final /* synthetic */ boolean access$getCurrentFresh$p(com.softworks.ytlite.VideoEngine r1) {
            boolean r0 = r1.currentFresh
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getCurrentKeyword$p(com.softworks.ytlite.VideoEngine r1) {
            java.lang.String r0 = r1.currentKeyword
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getDescriptionCache$p(com.softworks.ytlite.VideoEngine r1) {
            java.lang.String r0 = r1.descriptionCache
            return r0
    }

    public static final /* synthetic */ boolean access$getExpectBrowseWatch$p(com.softworks.ytlite.VideoEngine r1) {
            boolean r0 = r1.expectBrowseWatch
            return r0
    }

    public static final /* synthetic */ java.util.concurrent.atomic.AtomicBoolean access$getHadRealPlay$p(com.softworks.ytlite.VideoEngine r1) {
            java.util.concurrent.atomic.AtomicBoolean r0 = r1.hadRealPlay
            return r0
    }

    public static final /* synthetic */ java.util.regex.Pattern access$getINTENT_VID_RE$cp() {
            java.util.regex.Pattern r0 = com.softworks.ytlite.VideoEngine.INTENT_VID_RE
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getJsPrefix$p(com.softworks.ytlite.VideoEngine r1) {
            java.lang.String r0 = r1.jsPrefix
            return r0
    }

    public static final /* synthetic */ boolean access$getLastHeartbeatPaused$p(com.softworks.ytlite.VideoEngine r1) {
            boolean r0 = r1.lastHeartbeatPaused
            return r0
    }

    public static final /* synthetic */ long access$getLastHeartbeatSec$p(com.softworks.ytlite.VideoEngine r2) {
            long r0 = r2.lastHeartbeatSec
            return r0
    }

    public static final /* synthetic */ boolean access$getLoginRefused$p(com.softworks.ytlite.VideoEngine r1) {
            boolean r0 = r1.loginRefused
            return r0
    }

    public static final /* synthetic */ android.os.Handler access$getMainHandler$p(com.softworks.ytlite.VideoEngine r1) {
            android.os.Handler r0 = r1.mainHandler
            return r0
    }

    public static final /* synthetic */ boolean access$getOrganicMiss$p(com.softworks.ytlite.VideoEngine r1) {
            boolean r0 = r1.organicMiss
            return r0
    }

    public static final /* synthetic */ java.util.concurrent.atomic.AtomicBoolean access$getPlayedOnce$p(com.softworks.ytlite.VideoEngine r1) {
            java.util.concurrent.atomic.AtomicBoolean r0 = r1.playedOnce
            return r0
    }

    public static final /* synthetic */ java.util.concurrent.atomic.AtomicBoolean access$getPlayerInjected$p(com.softworks.ytlite.VideoEngine r1) {
            java.util.concurrent.atomic.AtomicBoolean r0 = r1.playerInjected
            return r0
    }

    public static final /* synthetic */ java.util.concurrent.atomic.AtomicBoolean access$getPlaying$p(com.softworks.ytlite.VideoEngine r1) {
            java.util.concurrent.atomic.AtomicBoolean r0 = r1.playing
            return r0
    }

    public static final /* synthetic */ boolean access$getPostTargetMode$p(com.softworks.ytlite.VideoEngine r1) {
            boolean r0 = r1.postTargetMode
            return r0
    }

    public static final /* synthetic */ int access$getPostTargetRound$p(com.softworks.ytlite.VideoEngine r1) {
            int r0 = r1.postTargetRound
            return r0
    }

    public static final /* synthetic */ int access$getPostTargetTotal$p(com.softworks.ytlite.VideoEngine r1) {
            int r0 = r1.postTargetTotal
            return r0
    }

    public static final /* synthetic */ com.softworks.ytlite.WatchProfile access$getProfile$p(com.softworks.ytlite.VideoEngine r1) {
            com.softworks.ytlite.WatchProfile r0 = r1.profile
            return r0
    }

    public static final /* synthetic */ int access$getRetries$p(com.softworks.ytlite.VideoEngine r1) {
            int r0 = r1.retries
            return r0
    }

    public static final /* synthetic */ java.util.concurrent.atomic.AtomicBoolean access$getRunning$p(com.softworks.ytlite.VideoEngine r1) {
            java.util.concurrent.atomic.AtomicBoolean r0 = r1.running
            return r0
    }

    public static final /* synthetic */ int access$getSearchAttempts$p(com.softworks.ytlite.VideoEngine r1) {
            int r0 = r1.searchAttempts
            return r0
    }

    public static final /* synthetic */ java.util.concurrent.atomic.AtomicInteger access$getSearchGen$p(com.softworks.ytlite.VideoEngine r1) {
            java.util.concurrent.atomic.AtomicInteger r0 = r1.searchGen
            return r0
    }

    public static final /* synthetic */ int access$getSearchStage$p(com.softworks.ytlite.VideoEngine r1) {
            int r0 = r1.searchStage
            return r0
    }

    public static final /* synthetic */ java.lang.Runnable access$getSearchTypeTask$p(com.softworks.ytlite.VideoEngine r1) {
            java.lang.Runnable r0 = r1.searchTypeTask
            return r0
    }

    public static final /* synthetic */ java.util.concurrent.atomic.AtomicBoolean access$getTypedSearchActive$p(com.softworks.ytlite.VideoEngine r1) {
            java.util.concurrent.atomic.AtomicBoolean r0 = r1.typedSearchActive
            return r0
    }

    public static final /* synthetic */ android.webkit.WebView access$getWebView$p(com.softworks.ytlite.VideoEngine r1) {
            android.webkit.WebView r0 = r1.webView
            return r0
    }

    public static final /* synthetic */ void access$handlePage(com.softworks.ytlite.VideoEngine r0, java.lang.String r1) {
            r0.handlePage(r1)
            return
    }

    public static final /* synthetic */ void access$injectPlayerController(com.softworks.ytlite.VideoEngine r0) {
            r0.injectPlayerController()
            return
    }

    public static final /* synthetic */ void access$injectResultClicker(com.softworks.ytlite.VideoEngine r0) {
            r0.injectResultClicker()
            return
    }

    public static final /* synthetic */ int access$jitter(com.softworks.ytlite.VideoEngine r1) {
            int r0 = r1.jitter()
            return r0
    }

    public static final /* synthetic */ void access$ladderRetrySearch(com.softworks.ytlite.VideoEngine r0) {
            r0.ladderRetrySearch()
            return
    }

    public static final /* synthetic */ void access$loadSearchFor(com.softworks.ytlite.VideoEngine r0, java.lang.String r1, boolean r2) {
            r0.loadSearchFor(r1, r2)
            return
    }

    public static final /* synthetic */ void access$loadUrl(com.softworks.ytlite.VideoEngine r0, java.lang.String r1) {
            r0.loadUrl(r1)
            return
    }

    public static final /* synthetic */ void access$log(com.softworks.ytlite.VideoEngine r0, java.lang.String r1) {
            r0.log(r1)
            return
    }

    public static final /* synthetic */ void access$logErr(com.softworks.ytlite.VideoEngine r0, java.lang.String r1, java.lang.Throwable r2) {
            r0.logErr(r1, r2)
            return
    }

    public static final /* synthetic */ java.lang.String access$pickSearchLine(com.softworks.ytlite.VideoEngine r1, java.lang.String r2) {
            java.lang.String r0 = r1.pickSearchLine(r2)
            return r0
    }

    public static final /* synthetic */ void access$postTargetNextRound(com.softworks.ytlite.VideoEngine r0) {
            r0.postTargetNextRound()
            return
    }

    public static final /* synthetic */ kotlin.Pair access$screenProfile(com.softworks.ytlite.VideoEngine r1) {
            kotlin.Pair r0 = r1.screenProfile()
            return r0
    }

    public static final /* synthetic */ void access$setBrowseMode$p(com.softworks.ytlite.VideoEngine r0, boolean r1) {
            r0.browseMode = r1
            return
    }

    public static final /* synthetic */ void access$setBrowseWatchCancelled$p(com.softworks.ytlite.VideoEngine r0, boolean r1) {
            r0.browseWatchCancelled = r1
            return
    }

    public static final /* synthetic */ void access$setBrowseWatchTask$p(com.softworks.ytlite.VideoEngine r0, java.lang.Runnable r1) {
            r0.browseWatchTask = r1
            return
    }

    public static final /* synthetic */ void access$setClickWatchdogTask$p(com.softworks.ytlite.VideoEngine r0, java.lang.Runnable r1) {
            r0.clickWatchdogTask = r1
            return
    }

    public static final /* synthetic */ void access$setClickerInjectedUrl$p(com.softworks.ytlite.VideoEngine r0, java.lang.String r1) {
            r0.clickerInjectedUrl = r1
            return
    }

    public static final /* synthetic */ void access$setCurrentKeyword$p(com.softworks.ytlite.VideoEngine r0, java.lang.String r1) {
            r0.currentKeyword = r1
            return
    }

    public static final /* synthetic */ void access$setDescriptionCache$p(com.softworks.ytlite.VideoEngine r0, java.lang.String r1) {
            r0.descriptionCache = r1
            return
    }

    public static final /* synthetic */ void access$setExpectBrowseWatch$p(com.softworks.ytlite.VideoEngine r0, boolean r1) {
            r0.expectBrowseWatch = r1
            return
    }

    public static final /* synthetic */ void access$setLastHeartbeatPaused$p(com.softworks.ytlite.VideoEngine r0, boolean r1) {
            r0.lastHeartbeatPaused = r1
            return
    }

    public static final /* synthetic */ void access$setLastHeartbeatSec$p(com.softworks.ytlite.VideoEngine r0, long r1) {
            r0.lastHeartbeatSec = r1
            return
    }

    public static final /* synthetic */ void access$setLoginRefused$p(com.softworks.ytlite.VideoEngine r0, boolean r1) {
            r0.loginRefused = r1
            return
    }

    public static final /* synthetic */ void access$setRetries$p(com.softworks.ytlite.VideoEngine r0, int r1) {
            r0.retries = r1
            return
    }

    public static final /* synthetic */ void access$setSearchAttempts$p(com.softworks.ytlite.VideoEngine r0, int r1) {
            r0.searchAttempts = r1
            return
    }

    public static final /* synthetic */ void access$setSearchTypeTask$p(com.softworks.ytlite.VideoEngine r0, java.lang.Runnable r1) {
            r0.searchTypeTask = r1
            return
    }

    public static final /* synthetic */ void access$setTypedSearchPending$p(com.softworks.ytlite.VideoEngine r0, boolean r1) {
            r0.typedSearchPending = r1
            return
    }

    public static final /* synthetic */ void access$showResultToast(com.softworks.ytlite.VideoEngine r0, boolean r1) {
            r0.showResultToast(r1)
            return
    }

    public static final /* synthetic */ void access$startPostTargetBrowse(com.softworks.ytlite.VideoEngine r0) {
            r0.startPostTargetBrowse()
            return
    }

    public static final /* synthetic */ java.lang.String access$targetId(com.softworks.ytlite.VideoEngine r1) {
            java.lang.String r0 = r1.targetId()
            return r0
    }

    public static final /* synthetic */ java.lang.String access$ts(com.softworks.ytlite.VideoEngine r1) {
            java.lang.String r0 = r1.ts()
            return r0
    }

    private final void appendPlayLog(java.lang.String r7) {
            r6 = this;
            java.io.File r0 = new java.io.File     // Catch: java.lang.Throwable -> L4e
            android.content.Context r1 = r6.context     // Catch: java.lang.Throwable -> L4e
            java.io.File r1 = r1.getFilesDir()     // Catch: java.lang.Throwable -> L4e
            r2 = 8
            byte[] r3 = new byte[r2]     // Catch: java.lang.Throwable -> L4e
            r3 = {x006c: FILL_ARRAY_DATA  , data: [85, -2, -112, -26, -60, -66, 12, 0} // fill-array     // Catch: java.lang.Throwable -> L4e
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L4e
            r2 = {x0074: FILL_ARRAY_DATA  , data: [37, -110, -15, -97, -22, -54, 116, 116} // fill-array     // Catch: java.lang.Throwable -> L4e
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r3, r2)     // Catch: java.lang.Throwable -> L4e
            r0.<init>(r1, r2)     // Catch: java.lang.Throwable -> L4e
            long r1 = r0.length()     // Catch: java.lang.Throwable -> L4e
            r3 = 500000(0x7a120, double:2.47033E-318)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L2a
            r0.delete()     // Catch: java.lang.Throwable -> L4e
        L2a:
            java.io.FileWriter r1 = new java.io.FileWriter     // Catch: java.lang.Throwable -> L4e
            r2 = 1
            r1.<init>(r0, r2)     // Catch: java.lang.Throwable -> L4e
            java.io.Closeable r1 = (java.io.Closeable) r1     // Catch: java.lang.Throwable -> L4e
            r2 = r1
            java.io.FileWriter r2 = (java.io.FileWriter) r2     // Catch: java.lang.Throwable -> L47
            r3 = 0
            r4 = r7
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4     // Catch: java.lang.Throwable -> L47
            java.io.Writer r4 = r2.append(r4)     // Catch: java.lang.Throwable -> L47
            r5 = 10
            r4.append(r5)     // Catch: java.lang.Throwable -> L47
            r2 = 0
            kotlin.io.CloseableKt.closeFinally(r1, r2)     // Catch: java.lang.Throwable -> L4e
            goto L6b
        L47:
            r2 = move-exception
            throw r2     // Catch: java.lang.Throwable -> L49
        L49:
            r3 = move-exception
            kotlin.io.CloseableKt.closeFinally(r1, r2)     // Catch: java.lang.Throwable -> L4e
            throw r3     // Catch: java.lang.Throwable -> L4e
        L4e:
            r0 = move-exception
            java.lang.String r1 = com.softworks.ytlite.VideoEngine.TAG
            java.lang.String r2 = r0.getMessage()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "play log write fail: "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r2 = r3.append(r2)
            java.lang.String r2 = r2.toString()
            android.util.Log.e(r1, r2)
        L6b:
            return
    }

    private final void appendToFile(java.lang.String r7) {
            r6 = this;
            java.io.File r0 = r6.resolveLogFile()     // Catch: java.lang.Throwable -> L37
            long r1 = r0.length()     // Catch: java.lang.Throwable -> L37
            r3 = 500000(0x7a120, double:2.47033E-318)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L13
            r0.delete()     // Catch: java.lang.Throwable -> L37
        L13:
            java.io.FileWriter r1 = new java.io.FileWriter     // Catch: java.lang.Throwable -> L37
            r2 = 1
            r1.<init>(r0, r2)     // Catch: java.lang.Throwable -> L37
            java.io.Closeable r1 = (java.io.Closeable) r1     // Catch: java.lang.Throwable -> L37
            r2 = r1
            java.io.FileWriter r2 = (java.io.FileWriter) r2     // Catch: java.lang.Throwable -> L30
            r3 = 0
            r4 = r7
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4     // Catch: java.lang.Throwable -> L30
            java.io.Writer r4 = r2.append(r4)     // Catch: java.lang.Throwable -> L30
            r5 = 10
            r4.append(r5)     // Catch: java.lang.Throwable -> L30
            r2 = 0
            kotlin.io.CloseableKt.closeFinally(r1, r2)     // Catch: java.lang.Throwable -> L37
            goto L54
        L30:
            r2 = move-exception
            throw r2     // Catch: java.lang.Throwable -> L32
        L32:
            r3 = move-exception
            kotlin.io.CloseableKt.closeFinally(r1, r2)     // Catch: java.lang.Throwable -> L37
            throw r3     // Catch: java.lang.Throwable -> L37
        L37:
            r0 = move-exception
            java.lang.String r1 = com.softworks.ytlite.VideoEngine.TAG
            java.lang.String r2 = r0.getMessage()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "log write fail: "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r2 = r3.append(r2)
            java.lang.String r2 = r2.toString()
            android.util.Log.e(r1, r2)
        L54:
            return
    }

    private final void attachViaUiHolder(android.webkit.WebView r6) {
            r5 = this;
            com.softworks.ytlite.UiHolder r0 = com.softworks.ytlite.UiHolder.INSTANCE
            android.widget.FrameLayout r0 = r0.getRoot()
            if (r0 != 0) goto L13
            android.widget.FrameLayout r0 = new android.widget.FrameLayout
            android.content.Context r1 = r5.context
            android.content.Context r1 = r1.getApplicationContext()
            r0.<init>(r1)
        L13:
            android.widget.FrameLayout$LayoutParams r1 = new android.widget.FrameLayout$LayoutParams
            r2 = 360(0x168, float:5.04E-43)
            r3 = 640(0x280, float:8.97E-43)
            r1.<init>(r2, r3)
            android.view.ViewGroup$LayoutParams r1 = (android.view.ViewGroup.LayoutParams) r1
            r6.setLayoutParams(r1)
            float r1 = r5.playbackAlpha()
            r6.setAlpha(r1)
            r1 = r6
            android.view.View r1 = (android.view.View) r1
            r0.addView(r1)
            android.content.Context r1 = r5.context
            android.content.res.Resources r1 = r1.getResources()
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            boolean r2 = r5.currentSoundOn()
            if (r2 == 0) goto L46
            r2 = 0
            r6.setTranslationX(r2)
            r6.setTranslationY(r2)
            goto L56
        L46:
            int r2 = r1.widthPixels
            int r2 = r2 + (-6)
            float r2 = (float) r2
            r6.setTranslationX(r2)
            int r2 = r1.heightPixels
            int r2 = r2 + (-6)
            float r2 = (float) r2
            r6.setTranslationY(r2)
        L56:
            boolean r2 = r5.currentSoundOn()
            r3 = 8
            if (r2 == 0) goto L70
            r2 = 17
            byte[] r2 = new byte[r2]
            r2 = {x009e: FILL_ARRAY_DATA  , data: [103, -78, -61, 79, -112, -109, 48, 109, 102, -4, -104, 85, -128, -120, 55, 100, 109} // fill-array
            byte[] r3 = new byte[r3]
            r3 = {x00ac: FILL_ARRAY_DATA  , data: [8, -36, -18, 60, -13, -31, 85, 8} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r3)
            goto L80
        L70:
            r2 = 21
            byte[] r2 = new byte[r2]
            r2 = {x00b4: FILL_ARRAY_DATA  , data: [108, 65, 88, -111, -35, -38, -52, 3, 109, 7, 74, -112, -33, -53, -52, 75, 98, 75, 78, -118, -33} // fill-array
            byte[] r3 = new byte[r3]
            r3 = {x00c4: FILL_ARRAY_DATA  , data: [3, 39, 62, -30, -66, -88, -87, 102} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r3)
        L80:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "WebView → UiHolder fallback (360x640 viewport "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r2 = r3.append(r2)
            java.lang.String r3 = ", no overlay permission)"
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            r5.log(r2)
            return
    }

    private final void attachViaWindowManager(android.webkit.WebView r10) {
            r9 = this;
            android.content.Context r0 = r9.context
            r1 = 6
            byte[] r1 = new byte[r1]
            r1 = {x00b0: FILL_ARRAY_DATA  , data: [-46, -123, 38, 76, 39, -118} // fill-array
            r2 = 8
            byte[] r3 = new byte[r2]
            r3 = {x00b8: FILL_ARRAY_DATA  , data: [-91, -20, 72, 40, 72, -3, 41, 7} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r3)
            java.lang.Object r0 = r0.getSystemService(r1)
            r1 = 63
            byte[] r1 = new byte[r1]
            r1 = {x00c0: FILL_ARRAY_DATA  , data: [-127, 42, -82, -100, -53, 50, 90, -88, -127, 48, -74, -48, -119, 52, 27, -91, -114, 44, -74, -48, -97, 62, 27, -88, -128, 49, -17, -98, -98, 61, 87, -26, -101, 38, -78, -107, -53, 48, 85, -94, -99, 48, -85, -108, -59, 39, 82, -93, -104, 113, -107, -103, -123, 53, 84, -79, -94, 62, -84, -111, -116, 52, 73} // fill-array
            byte[] r3 = new byte[r2]
            r3 = {x00e4: FILL_ARRAY_DATA  , data: [-17, 95, -62, -16, -21, 81, 59, -58} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            android.view.WindowManager r0 = (android.view.WindowManager) r0
            r6 = 2038(0x7f6, float:2.856E-42)
            android.view.WindowManager$LayoutParams r1 = new android.view.WindowManager$LayoutParams
            r4 = 360(0x168, float:5.04E-43)
            r5 = 640(0x280, float:8.97E-43)
            r7 = 568(0x238, float:7.96E-43)
            r8 = -3
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8)
            r4 = 0
            float r5 = r9.playbackAlpha()
            r3.alpha = r5
            r5 = 8388659(0x800033, float:1.1755015E-38)
            r3.gravity = r5
            boolean r5 = r9.currentSoundOn()
            if (r5 == 0) goto L56
            r5 = 0
            r3.x = r5
            r3.y = r5
            goto L5e
        L56:
            r5 = -354(0xfffffffffffffe9e, float:NaN)
            r3.x = r5
            r5 = -634(0xfffffffffffffd86, float:NaN)
            r3.y = r5
        L5e:
            r3 = r10
            android.view.View r3 = (android.view.View) r3
            r4 = r1
            android.view.ViewGroup$LayoutParams r4 = (android.view.ViewGroup.LayoutParams) r4
            r0.addView(r3, r4)
            r9.windowManager = r0
            boolean r3 = r9.currentSoundOn()
            if (r3 == 0) goto L83
            r3 = 7
            byte[] r3 = new byte[r3]
            r3 = {x00ec: FILL_ARRAY_DATA  , data: [106, 41, 76, -39, -20, 56, -12} // fill-array
            byte[] r2 = new byte[r2]
            r2 = {x00f4: FILL_ARRAY_DATA  , data: [28, 64, 63, -80, -114, 84, -111, 28} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r3, r2)
            goto L93
        L83:
            r3 = 21
            byte[] r3 = new byte[r3]
            r3 = {x00fc: FILL_ARRAY_DATA  , data: [-117, 7, -72, -36, -41, -75, -116, 112, -113, 29, -72, -97, -37, -10, -101, 117, -116, 28, -69, -45, -41} // fill-array
            byte[] r2 = new byte[r2]
            r2 = {x010c: FILL_ARRAY_DATA  , data: [-1, 117, -39, -65, -78, -104, -19, 28} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r3, r2)
        L93:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "WebView → WindowManager overlay (360x640 viewport, "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r2 = r3.append(r2)
            java.lang.String r3 = ")"
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            r9.log(r2)
            return
    }

    private final void beginEntry() {
            r11 = this;
            boolean r0 = r11.browseMode
            r1 = 0
            if (r0 == 0) goto L29
            int r0 = r11.browseTotal
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "entry: BROWSE loop round 1/"
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.String r2 = " – loading search for b3"
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r0 = r0.toString()
            r11.log(r0)
            r11.browseRound = r1
            r11.browseNextRound()
            return
        L29:
            com.softworks.ytlite.Heartbeat r0 = com.softworks.ytlite.Heartbeat.INSTANCE
            android.content.Context r2 = r11.context
            int r0 = r0.keywordIndex(r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "entry: SEARCH path – loading results for keyword #"
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.String r0 = r0.toString()
            r11.log(r0)
            java.lang.Runnable r0 = r11.clickWatchdogTask
            r2 = 0
            if (r0 == 0) goto L54
            r3 = 0
            android.os.Handler r4 = r11.mainHandler
            r4.removeCallbacks(r0)
            r11.clickWatchdogTask = r2
        L54:
            java.lang.Runnable r0 = r11.searchTypeTask
            if (r0 == 0) goto L60
            r3 = 0
            android.os.Handler r4 = r11.mainHandler
            r4.removeCallbacks(r0)
            r11.searchTypeTask = r2
        L60:
            java.util.concurrent.atomic.AtomicBoolean r0 = r11.typedSearchActive
            r0.set(r1)
            r11.typedSearchPending = r1
            java.util.concurrent.atomic.AtomicInteger r0 = r11.searchGen
            r0.incrementAndGet()
            com.softworks.ytlite.TargetStore$Target r0 = r11.currentTarget
            if (r0 == 0) goto L80
            java.lang.String r0 = r0.getTitle()
            if (r0 == 0) goto L80
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            java.lang.CharSequence r0 = kotlin.text.StringsKt.trim(r0)
            java.lang.String r2 = r0.toString()
        L80:
            if (r2 != 0) goto L84
            java.lang.String r2 = ""
        L84:
            r0 = r2
            r2 = r0
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            boolean r2 = kotlin.text.StringsKt.isBlank(r2)
            r3 = 1
            r2 = r2 ^ r3
            if (r2 == 0) goto La5
            long r4 = r11.runSeed
            r2 = 3
            long r6 = (long) r2
            long r4 = r4 / r6
            long r4 = java.lang.Math.abs(r4)
            r2 = 100
            long r6 = (long) r2
            long r4 = r4 % r6
            r6 = 10
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 >= 0) goto La5
            r1 = r3
            goto La6
        La5:
        La6:
            if (r1 == 0) goto Le2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "entry: EXACT-TITLE search session – \""
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r4 = "\""
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.String r2 = r2.toString()
            r11.log(r2)
            com.softworks.ytlite.Heartbeat r2 = com.softworks.ytlite.Heartbeat.INSTANCE
            android.content.Context r4 = r11.context
            r2.advanceKeywordIndex(r4)
            com.softworks.ytlite.Heartbeat r2 = com.softworks.ytlite.Heartbeat.INSTANCE
            android.content.Context r4 = r11.context
            r2.markKeywordUsed(r4, r0)
            java.util.HashSet<java.lang.String> r2 = r11.browseUsedThisSession
            r2.add(r0)
            r11.searchAttempts = r3
            r11.currentKeyword = r0
            boolean r2 = r11.organicMiss
            r11.loadSearchFor(r0, r2)
            return
        Le2:
            com.softworks.ytlite.SearchKeywords r4 = com.softworks.ytlite.SearchKeywords.INSTANCE
            java.util.List r5 = r11.currentTargetKeywords()
            long r6 = r11.buildDeviceSeed()
            com.softworks.ytlite.Heartbeat r2 = com.softworks.ytlite.Heartbeat.INSTANCE
            android.content.Context r8 = r11.context
            int r8 = r2.keywordIndex(r8)
            com.softworks.ytlite.Heartbeat r2 = com.softworks.ytlite.Heartbeat.INSTANCE
            android.content.Context r9 = r11.context
            java.util.Set r2 = r2.usedKeywords(r9)
            java.util.HashSet<java.lang.String> r9 = r11.browseUsedThisSession
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.Set r9 = kotlin.collections.SetsKt.plus(r2, r9)
            android.content.Context r10 = r11.context
            kotlin.Pair r2 = r4.nextTargetKeyword(r5, r6, r8, r9, r10)
            java.lang.Object r4 = r2.getFirst()
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            boolean r4 = kotlin.text.StringsKt.isBlank(r4)
            r4 = r4 ^ r3
            if (r4 == 0) goto L14a
            com.softworks.ytlite.Heartbeat r4 = com.softworks.ytlite.Heartbeat.INSTANCE
            android.content.Context r5 = r11.context
            r4.advanceKeywordIndex(r5)
            com.softworks.ytlite.Heartbeat r4 = com.softworks.ytlite.Heartbeat.INSTANCE
            android.content.Context r5 = r11.context
            java.lang.Object r6 = r2.getFirst()
            java.lang.String r6 = (java.lang.String) r6
            r4.markKeywordUsed(r5, r6)
            java.util.HashSet<java.lang.String> r4 = r11.browseUsedThisSession
            java.lang.Object r5 = r2.getFirst()
            r4.add(r5)
            r11.searchAttempts = r3
            java.lang.Object r3 = r2.getFirst()
            java.lang.String r3 = (java.lang.String) r3
            r11.currentKeyword = r3
            java.lang.Object r3 = r2.getFirst()
            java.lang.String r3 = (java.lang.String) r3
            boolean r4 = r11.organicMiss
            r11.loadSearchFor(r3, r4)
            goto L162
        L14a:
            r3 = 65
            byte[] r3 = new byte[r3]
            r3 = {x0164: FILL_ARRAY_DATA  , data: [-68, -15, -46, -93, -113, 96, -59, 42, -72, -19, -59, -71, -52, 96, -58, 32, -74, -13, -122, -76, -114, 40, -41, 58, -86, -21, -61, -75, -42, -94, 54, -36, -7, -2, -62, -89, -105, 46, -43, 38, -73, -8, -122, -94, -109, 33, -60, 44, -79, -78, -64, -80, -102, 44, -44, 46, -70, -12, -122, -67, -105, 36, -46, 42, -85} // fill-array
            r4 = 8
            byte[] r4 = new byte[r4]
            r4 = {x018a: FILL_ARRAY_DATA  , data: [-39, -97, -90, -47, -10, 64, -74, 79} // fill-array
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r4)
            r11.log(r3)
            r11.ladderRetrySearch()
        L162:
            return
    }

    private final void browseNextRound() {
            r14 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r14.running
            boolean r0 = r0.get()
            if (r0 == 0) goto L20a
            boolean r0 = r14.browseMode
            if (r0 != 0) goto Le
            goto L20a
        Le:
            java.lang.Runnable r0 = r14.clickWatchdogTask
            r1 = 0
            if (r0 == 0) goto L1b
            r2 = 0
            android.os.Handler r3 = r14.mainHandler
            r3.removeCallbacks(r0)
            r14.clickWatchdogTask = r1
        L1b:
            java.lang.Runnable r0 = r14.searchTypeTask
            if (r0 == 0) goto L27
            r2 = 0
            android.os.Handler r3 = r14.mainHandler
            r3.removeCallbacks(r0)
            r14.searchTypeTask = r1
        L27:
            java.util.concurrent.atomic.AtomicBoolean r0 = r14.typedSearchActive
            r1 = 0
            r0.set(r1)
            r14.typedSearchPending = r1
            java.util.concurrent.atomic.AtomicInteger r0 = r14.searchGen
            r0.incrementAndGet()
            int r0 = r14.browseRound
            int r0 = r0 + 1
            r14.browseRound = r0
            int r0 = r14.browseRound
            int r2 = r14.browseTotal
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "browse round "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r0 = r3.append(r0)
            java.lang.String r3 = "/"
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r0 = r0.toString()
            r14.log(r0)
            int r0 = r14.browseRound
            int r2 = r14.browseTotal
            if (r0 <= r2) goto L88
            int r0 = r14.browseTotal
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "browse loop exhausted ("
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.String r2 = " rounds) – falling through to search→target"
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r0 = r0.toString()
            r14.log(r0)
            r14.browseMode = r1
            r14.beginEntry()
            return
        L88:
            int r0 = r14.currentProfileIndex()
            java.util.Random r2 = new java.util.Random
            r2.<init>()
            r3 = 100
            int r2 = r2.nextInt(r3)
            int r2 = java.lang.Math.abs(r2)
            r3 = 20
            if (r2 >= r3) goto Lb5
            java.util.Random r2 = new java.util.Random
            r2.<init>()
            r3 = 1200(0x4b0, float:1.682E-42)
            int r2 = r2.nextInt(r3)
            long r2 = (long) r2
            long r2 = java.lang.Math.abs(r2)
            r5 = 800(0x320, double:3.953E-321)
            long r2 = r2 + r5
            r14.browseWatchMs = r2
            goto Lf4
        Lb5:
            com.softworks.ytlite.DeviceProfile r2 = com.softworks.ytlite.DeviceProfile.INSTANCE
            android.content.Context r3 = r14.context
            long r2 = r2.bandOffsetMs(r3)
            com.softworks.ytlite.Config r5 = com.softworks.ytlite.Config.INSTANCE
            long[] r5 = r5.getPROFILE_BROWSE_MIN_MS()
            r6 = r5[r0]
            long r6 = r6 + r2
            long r8 = r14.runSeed
            int r5 = r14.browseRound
            long r10 = (long) r5
            long r8 = r8 * r10
            r10 = 2654435761(0x9e3779b1, double:1.3114655186E-314)
            long r8 = r8 * r10
            long r8 = java.lang.Math.abs(r8)
            com.softworks.ytlite.Config r5 = com.softworks.ytlite.Config.INSTANCE
            long[] r5 = r5.getPROFILE_BROWSE_MAX_MS()
            r10 = r5[r0]
            com.softworks.ytlite.Config r5 = com.softworks.ytlite.Config.INSTANCE
            long[] r5 = r5.getPROFILE_BROWSE_MIN_MS()
            r12 = r5[r0]
            long r10 = r10 - r12
            r12 = 1
            long r10 = r10 + r12
            long r8 = r8 % r10
            r10 = 1500(0x5dc, double:7.41E-321)
            long r8 = kotlin.ranges.RangesKt.coerceAtLeast(r8, r10)
            long r6 = r6 + r8
            r14.browseWatchMs = r6
        Lf4:
            int r2 = r14.browseRound
            r3 = 3
            byte[] r3 = new byte[r3]
            r3 = {x020c: FILL_ARRAY_DATA  , data: [-91, -31, -48} // fill-array
            r5 = 8
            byte[] r6 = new byte[r5]
            r6 = {x0212: FILL_ARRAY_DATA  , data: [-10, -84, -100, 87, -128, 94, 9, -62} // fill-array
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r6)
            char r3 = r3.charAt(r0)
            long r6 = r14.browseWatchMs
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.StringBuilder r8 = r8.append(r4)
            java.lang.StringBuilder r2 = r8.append(r2)
            java.lang.String r8 = " (profile "
            java.lang.StringBuilder r2 = r2.append(r8)
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r3 = "): short watch "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r6)
            java.lang.String r3 = "ms"
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            r14.log(r2)
            com.softworks.ytlite.Heartbeat r2 = com.softworks.ytlite.Heartbeat.INSTANCE
            android.content.Context r3 = r14.context
            java.util.Set r2 = r2.usedKeywords(r3)
            java.util.HashSet<java.lang.String> r3 = r14.browseUsedThisSession
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Set r2 = kotlin.collections.SetsKt.plus(r2, r3)
            com.softworks.ytlite.Heartbeat r3 = com.softworks.ytlite.Heartbeat.INSTANCE
            android.content.Context r6 = r14.context
            java.util.Set r3 = r3.usedBrowseKeywords(r6)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Set r2 = kotlin.collections.SetsKt.plus(r2, r3)
            com.softworks.ytlite.SearchKeywords r6 = com.softworks.ytlite.SearchKeywords.INSTANCE
            java.util.List r7 = r14.currentTargetKeywords()
            long r8 = r14.buildDeviceSeed()
            com.softworks.ytlite.Heartbeat r3 = com.softworks.ytlite.Heartbeat.INSTANCE
            android.content.Context r10 = r14.context
            int r10 = r3.keywordIndex(r10)
            android.content.Context r12 = r14.context
            r11 = r2
            kotlin.Pair r3 = r6.nextTargetKeyword(r7, r8, r10, r11, r12)
            java.lang.Object r6 = r3.getFirst()
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            boolean r6 = kotlin.text.StringsKt.isBlank(r6)
            r6 = r6 ^ 1
            if (r6 == 0) goto L1f1
            com.softworks.ytlite.Heartbeat r5 = com.softworks.ytlite.Heartbeat.INSTANCE
            android.content.Context r6 = r14.context
            r5.advanceKeywordIndex(r6)
            com.softworks.ytlite.Heartbeat r5 = com.softworks.ytlite.Heartbeat.INSTANCE
            android.content.Context r6 = r14.context
            java.lang.Object r7 = r3.getFirst()
            java.lang.String r7 = (java.lang.String) r7
            r5.markBrowseKeywordUsed(r6, r7)
            java.util.HashSet<java.lang.String> r5 = r14.browseUsedThisSession
            java.lang.Object r6 = r3.getFirst()
            r5.add(r6)
            java.lang.Object r5 = r3.getFirst()
            java.lang.String r5 = (java.lang.String) r5
            r14.currentKeyword = r5
            int r5 = r14.browseRound
            int r5 = r5 + 1
            r14.searchAttempts = r5
            r14.expectBrowseWatch = r1
            java.lang.Object r1 = r3.getFirst()
            java.lang.String r1 = (java.lang.String) r1
            boolean r5 = r14.organicMiss
            r14.loadSearchFor(r1, r5)
            int r1 = r14.browseRound
            java.lang.Object r5 = r3.getFirst()
            java.lang.Object r6 = r3.getSecond()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.StringBuilder r4 = r7.append(r4)
            java.lang.StringBuilder r1 = r4.append(r1)
            java.lang.String r4 = ": searching \""
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.StringBuilder r1 = r1.append(r5)
            java.lang.String r4 = "\" (kw #"
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.StringBuilder r1 = r1.append(r6)
            java.lang.String r4 = ")"
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.String r1 = r1.toString()
            r14.log(r1)
            goto L209
        L1f1:
            r4 = 69
            byte[] r4 = new byte[r4]
            r4 = {x021a: FILL_ARRAY_DATA  , data: [-20, 14, -38, -99, -127, 94, 93, 124, -31, 9, -37, -114, -56, 27, 19, 97, -82, 26, -57, -113, -127, 83, 93, 108, -67, 92, -39, -113, -108, 79, 93, -20, 14, -17, -107, -116, -109, 87, 17, 103, -32, 27, -107, -98, -102, 73, 18, 123, -23, 20, -107, -98, -99, 27, 14, 107, -17, 14, -42, -126, 16, -67, -17, 122, -17, 14, -46, -113, -122} // fill-array
            byte[] r5 = new byte[r5]
            r5 = {x0242: FILL_ARRAY_DATA  , data: [-114, 124, -75, -22, -14, 59, 125, 14} // fill-array
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r5)
            r14.log(r4)
            r14.browseMode = r1
            r14.beginEntry()
        L209:
            return
        L20a:
            return
    }

    private final void browseStartWatch(java.lang.String r9, java.lang.String r10) {
            r8 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r8.running
            boolean r0 = r0.get()
            if (r0 == 0) goto L16e
            boolean r0 = r8.browseMode
            if (r0 == 0) goto L16e
            boolean r0 = r8.expectBrowseWatch
            if (r0 == 0) goto L12
            goto L16e
        L12:
            r0 = 1
            r8.expectBrowseWatch = r0
            r1 = 0
            r8.browseWatchCancelled = r1
            java.lang.Runnable r2 = r8.clickWatchdogTask
            r3 = 0
            if (r2 == 0) goto L25
            r4 = 0
            android.os.Handler r5 = r8.mainHandler
            r5.removeCallbacks(r2)
            r8.clickWatchdogTask = r3
        L25:
            r2 = 2
            r4 = r10
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4     // Catch: java.lang.Throwable -> La6
            r5 = 6
            byte[] r5 = new byte[r5]     // Catch: java.lang.Throwable -> La6
            r5 = {x0170: FILL_ARRAY_DATA  , data: [66, 123, 22, 110, 74, 52} // fill-array     // Catch: java.lang.Throwable -> La6
            r6 = 8
            byte[] r7 = new byte[r6]     // Catch: java.lang.Throwable -> La6
            r7 = {x0178: FILL_ARRAY_DATA  , data: [109, 12, 119, 26, 41, 92, -49, -40} // fill-array     // Catch: java.lang.Throwable -> La6
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r5, r7)     // Catch: java.lang.Throwable -> La6
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5     // Catch: java.lang.Throwable -> La6
            boolean r4 = kotlin.text.StringsKt.contains$default(r4, r5, r1, r2, r3)     // Catch: java.lang.Throwable -> La6
            if (r4 == 0) goto La7
            byte[] r4 = new byte[r2]     // Catch: java.lang.Throwable -> La6
            r4 = {x0180: FILL_ARRAY_DATA  , data: [-71, -8} // fill-array     // Catch: java.lang.Throwable -> La6
            byte[] r5 = new byte[r6]     // Catch: java.lang.Throwable -> La6
            r5 = {x0186: FILL_ARRAY_DATA  , data: [-49, -59, 114, -4, -84, 42, 48, 123} // fill-array     // Catch: java.lang.Throwable -> La6
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r5)     // Catch: java.lang.Throwable -> La6
            java.lang.String r5 = ""
            java.lang.String r4 = kotlin.text.StringsKt.substringAfter(r10, r4, r5)     // Catch: java.lang.Throwable -> La6
            byte[] r5 = new byte[r0]     // Catch: java.lang.Throwable -> La6
            r7 = -110(0xffffffffffffff92, float:NaN)
            r5[r1] = r7     // Catch: java.lang.Throwable -> La6
            byte[] r1 = new byte[r6]     // Catch: java.lang.Throwable -> La6
            r1 = {x018e: FILL_ARRAY_DATA  , data: [-76, 83, 100, 87, 58, -31, -87, 33} // fill-array     // Catch: java.lang.Throwable -> La6
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r5, r1)     // Catch: java.lang.Throwable -> La6
            java.lang.String r1 = kotlin.text.StringsKt.substringBefore$default(r4, r1, r3, r2, r3)     // Catch: java.lang.Throwable -> La6
            r3 = r1
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3     // Catch: java.lang.Throwable -> La6
            boolean r3 = kotlin.text.StringsKt.isBlank(r3)     // Catch: java.lang.Throwable -> La6
            r0 = r0 ^ r3
            if (r0 == 0) goto La7
            java.util.HashSet<java.lang.String> r0 = r8.browseSeenVideos     // Catch: java.lang.Throwable -> La6
            r0.add(r1)     // Catch: java.lang.Throwable -> La6
            java.util.HashSet<java.lang.String> r0 = r8.browseSeenVideos     // Catch: java.lang.Throwable -> La6
            int r0 = r0.size()     // Catch: java.lang.Throwable -> La6
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La6
            r3.<init>()     // Catch: java.lang.Throwable -> La6
            java.lang.String r4 = "browse seen video "
            java.lang.StringBuilder r3 = r3.append(r4)     // Catch: java.lang.Throwable -> La6
            java.lang.StringBuilder r3 = r3.append(r1)     // Catch: java.lang.Throwable -> La6
            java.lang.String r4 = " via watch page ("
            java.lang.StringBuilder r3 = r3.append(r4)     // Catch: java.lang.Throwable -> La6
            java.lang.StringBuilder r0 = r3.append(r0)     // Catch: java.lang.Throwable -> La6
            java.lang.String r3 = " unique)"
            java.lang.StringBuilder r0 = r0.append(r3)     // Catch: java.lang.Throwable -> La6
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> La6
            r8.log(r0)     // Catch: java.lang.Throwable -> La6
            goto La7
        La6:
            r0 = move-exception
        La7:
            boolean r0 = r8.postTargetMode
            java.lang.String r1 = "ms"
            java.lang.String r3 = ") – watching "
            if (r0 == 0) goto L116
        Lb0:
            java.util.Random r0 = new java.util.Random
            r0.<init>()
            long r4 = r0.nextLong()
            r6 = 6001(0x1771, double:2.965E-320)
            long r4 = r4 % r6
            long r4 = java.lang.Math.abs(r4)
            r6 = 4000(0xfa0, double:1.9763E-320)
            long r4 = r4 + r6
            r8.browseWatchMs = r4
            int r0 = r8.postTargetRound
            int r2 = r8.postTargetTotal
            long r4 = r8.browseWatchMs
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "post-target tail round "
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.StringBuilder r0 = r6.append(r0)
            java.lang.String r6 = "/"
            java.lang.StringBuilder r0 = r0.append(r6)
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r2 = ": tail video watch page loaded ("
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.StringBuilder r0 = r0.append(r9)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.StringBuilder r0 = r0.append(r4)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r8.log(r0)
            com.softworks.ytlite.VideoEngine$$ExternalSyntheticLambda6 r0 = new com.softworks.ytlite.VideoEngine$$ExternalSyntheticLambda6
            r0.<init>(r8)
            r8.browseWatchTask = r0
            android.os.Handler r0 = r8.mainHandler
            java.lang.Runnable r1 = r8.browseWatchTask
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            long r2 = r8.browseWatchMs
            r0.postDelayed(r1, r2)
            return
        L116:
            int r0 = r8.browseRound
            long r4 = r8.browseWatchMs
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "browse round "
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.StringBuilder r0 = r6.append(r0)
            java.lang.String r6 = ": short video watch page loaded ("
            java.lang.StringBuilder r0 = r0.append(r6)
            java.lang.StringBuilder r0 = r0.append(r9)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.StringBuilder r0 = r0.append(r4)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r8.log(r0)
            com.softworks.ytlite.VideoEngine$$ExternalSyntheticLambda7 r0 = new com.softworks.ytlite.VideoEngine$$ExternalSyntheticLambda7
            r0.<init>(r8)
            r8.browseWatchTask = r0
            android.os.Handler r0 = r8.mainHandler
            java.lang.Runnable r1 = r8.browseWatchTask
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            long r3 = r8.browseWatchMs
            r0.postDelayed(r1, r3)
            android.os.Handler r0 = r8.mainHandler
            com.softworks.ytlite.VideoEngine$$ExternalSyntheticLambda8 r1 = new com.softworks.ytlite.VideoEngine$$ExternalSyntheticLambda8
            r1.<init>(r8)
            long r3 = r8.browseWatchMs
            long r5 = (long) r2
            long r3 = r3 / r5
            r5 = 2500(0x9c4, double:1.235E-320)
            long r2 = kotlin.ranges.RangesKt.coerceAtLeast(r3, r5)
            r0.postDelayed(r1, r2)
            return
        L16e:
            return
    }

    static /* synthetic */ void browseStartWatch$default(com.softworks.ytlite.VideoEngine r0, java.lang.String r1, java.lang.String r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L6
            java.lang.String r2 = ""
        L6:
            r0.browseStartWatch(r1, r2)
            return
    }

    private static final void browseStartWatch$lambda$26(com.softworks.ytlite.VideoEngine r5) {
            r0 = 6
            byte[] r0 = new byte[r0]
            r0 = {x0092: FILL_ARRAY_DATA  , data: [22, -43, -105, -34, -91, 87} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x009a: FILL_ARRAY_DATA  , data: [98, -67, -2, -83, -127, 103, -32, -77} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.util.concurrent.atomic.AtomicBoolean r0 = r5.running
            boolean r0 = r0.get()
            if (r0 == 0) goto L56
            boolean r0 = r5.postTargetMode
            if (r0 == 0) goto L56
            boolean r0 = r5.browseWatchCancelled
            if (r0 == 0) goto L25
            goto L56
        L25:
            r0 = 0
            r5.expectBrowseWatch = r0
            int r0 = r5.postTargetRound
            int r1 = r5.postTargetTotal
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "post-target tail round "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.String r2 = "/"
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ": tail video watch done – next tail round"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r5.log(r0)
            r5.postTargetNextRound()
            return
        L56:
            java.util.concurrent.atomic.AtomicBoolean r0 = r5.running
            boolean r0 = r0.get()
            boolean r1 = r5.postTargetMode
            boolean r2 = r5.browseWatchCancelled
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "post-target tail watch timer skipped (running="
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r0 = r3.append(r0)
            java.lang.String r3 = " postTargetMode="
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = " cancelled="
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r1 = ")"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r5.log(r0)
            return
    }

    private static final void browseStartWatch$lambda$27(com.softworks.ytlite.VideoEngine r5) {
            r0 = 6
            byte[] r0 = new byte[r0]
            r0 = {x0086: FILL_ARRAY_DATA  , data: [-9, 103, -12, 27, -118, 107} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x008e: FILL_ARRAY_DATA  , data: [-125, 15, -99, 104, -82, 91, -51, 7} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.util.concurrent.atomic.AtomicBoolean r0 = r5.running
            boolean r0 = r0.get()
            if (r0 == 0) goto L4a
            boolean r0 = r5.browseMode
            if (r0 == 0) goto L4a
            boolean r0 = r5.browseWatchCancelled
            if (r0 == 0) goto L25
            goto L4a
        L25:
            r0 = 0
            r5.expectBrowseWatch = r0
            int r0 = r5.browseRound
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "browse round "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r1 = ": short watch done – next round"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r5.log(r0)
            r5.browseNextRound()
            return
        L4a:
            java.util.concurrent.atomic.AtomicBoolean r0 = r5.running
            boolean r0 = r0.get()
            boolean r1 = r5.browseMode
            boolean r2 = r5.browseWatchCancelled
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "browse short-watch timer skipped (running="
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r0 = r3.append(r0)
            java.lang.String r3 = " browseMode="
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = " cancelled="
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r1 = ")"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r5.log(r0)
            return
    }

    private static final void browseStartWatch$lambda$28(com.softworks.ytlite.VideoEngine r2) {
            r0 = 6
            byte[] r0 = new byte[r0]
            r0 = {x002a: FILL_ARRAY_DATA  , data: [57, -23, -83, 27, -56, 74} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x0032: FILL_ARRAY_DATA  , data: [77, -127, -60, 104, -20, 122, -122, 10} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.util.concurrent.atomic.AtomicBoolean r0 = r2.running
            boolean r0 = r0.get()
            if (r0 == 0) goto L29
            boolean r0 = r2.browseMode
            if (r0 == 0) goto L29
            boolean r0 = r2.browseWatchCancelled
            if (r0 == 0) goto L25
            goto L29
        L25:
            r2.scanRelatedForTarget()
            return
        L29:
            return
    }

    private final long buildDeviceSeed() {
            r5 = this;
            com.softworks.ytlite.n r0 = com.softworks.ytlite.n.INSTANCE     // Catch: java.lang.Throwable -> La
            android.content.Context r1 = r5.context     // Catch: java.lang.Throwable -> La
            long r0 = r0.b0(r1)     // Catch: java.lang.Throwable -> La
            goto L41
        La:
            r0 = move-exception
            r1 = 32
            byte[] r1 = new byte[r1]
            r1 = {x0042: FILL_ARRAY_DATA  , data: [-101, 25, -32, -82, -83, 119, 102, -102, -103, 82, -26, -78, -83, 100, 116, -102, -101, 80, -94, -10, -20, 98, 111, -45, -109, 86, -18, -14, -17, 112, 100, -104} // fill-array
            r2 = 8
            byte[] r2 = new byte[r2]
            r2 = {x0056: FILL_ARRAY_DATA  , data: [-11, 55, -126, -98, -115, 17, 7, -13} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
            r5.logErr(r1, r0)
            java.lang.String r1 = android.os.Build.MODEL
            java.lang.String r2 = android.os.Build.BRAND
            int r3 = android.os.Build.VERSION.SDK_INT
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.StringBuilder r1 = r4.append(r1)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r1 = r1.toString()
            int r1 = r1.hashCode()
            long r1 = (long) r1
            r0 = r1
        L41:
            return r0
    }

    private final boolean canDrawOverlay() {
            r1 = this;
            android.content.Context r0 = r1.context
            boolean r0 = android.provider.Settings.canDrawOverlays(r0)
            return r0
    }

    private final void createWebView() {
            r8 = this;
            android.webkit.WebView r0 = r8.webView
            r1 = 8
            if (r0 == 0) goto L38
            r0 = 70
            byte[] r0 = new byte[r0]
            r0 = {x0104: FILL_ARRAY_DATA  , data: [-95, -97, -125, 10, -49, 55, 116, -2, -124, -97, -108, 47, -49, 60, 100, -2, -5, -106, -103, 23, -63, 116, 127, -73, -91, -97, -110, 89, -46, 56, 113, -9, -13, 24, 118, -22, -122, 55, 114, -88, -70, -99, -105, 13, -49, 55, 116, -2, -89, -107, -42, 17, -55, 52, 118, -2, -75, -107, -124, 89, -56, 60, 107, -86, -13, -103, -113, 26, -54, 60} // fill-array
            byte[] r2 = new byte[r1]
            r2 = {x012c: FILL_ARRAY_DATA  , data: [-45, -6, -10, 121, -90, 89, 19, -34} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            r8.log(r0)
            android.webkit.WebView r0 = r8.webView     // Catch: java.lang.Throwable -> L23
            if (r0 == 0) goto L37
            java.lang.String r2 = com.softworks.ytlite.VideoEngine.YT_HOME     // Catch: java.lang.Throwable -> L23
            r0.loadUrl(r2)     // Catch: java.lang.Throwable -> L23
            goto L37
        L23:
            r0 = move-exception
            r2 = 14
            byte[] r2 = new byte[r2]
            r2 = {x0134: FILL_ARRAY_DATA  , data: [89, 115, 22, 97, 57, 37, 55, -77, 93, 127, 4, 115, 40, 96} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x0140: FILL_ARRAY_DATA  , data: [43, 22, 99, 18, 92, 5, 89, -46} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r2, r1)
            r8.logErr(r1, r0)
        L37:
            return
        L38:
            r8.destroyWebView()
            android.webkit.WebView r0 = new android.webkit.WebView
            android.content.Context r2 = r8.context
            android.content.Context r2 = r2.getApplicationContext()
            r0.<init>(r2)
            r2 = 0
            r0.setBackgroundColor(r2)
            r3 = 0
            r0.setLayerType(r2, r3)
            float r3 = r8.playbackAlpha()
            r0.setAlpha(r3)
            android.webkit.WebSettings r3 = r0.getSettings()
            r4 = 16
            byte[] r4 = new byte[r4]
            r4 = {x0148: FILL_ARRAY_DATA  , data: [124, -28, 93, -3, 87, -76, 86, -119, 117, -26, 90, -122, 28, -18, 12, -55} // fill-array
            byte[] r5 = new byte[r1]
            r5 = {x0154: FILL_ARRAY_DATA  , data: [27, -127, 41, -82, 50, -64, 34, -32} // fill-array
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
            r4 = 1
            r3.setJavaScriptEnabled(r4)
            r3.setDomStorageEnabled(r4)
            r3.setMediaPlaybackRequiresUserGesture(r2)
            r3.setCacheMode(r4)
            r3.setMixedContentMode(r2)
            r3.setSafeBrowsingEnabled(r2)
            android.webkit.CookieManager r5 = android.webkit.CookieManager.getInstance()     // Catch: java.lang.Throwable -> L89
            r5.setAcceptCookie(r4)     // Catch: java.lang.Throwable -> L89
            goto La4
        L89:
            r4 = move-exception
            java.lang.String r5 = r4.getMessage()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "CookieManager init failed: "
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.StringBuilder r5 = r6.append(r5)
            java.lang.String r5 = r5.toString()
            r8.log(r5)
        La4:
            com.softworks.ytlite.VideoEngine$createWebView$1 r4 = new com.softworks.ytlite.VideoEngine$createWebView$1
            r4.<init>(r8)
            android.webkit.WebViewClient r4 = (android.webkit.WebViewClient) r4
            r0.setWebViewClient(r4)
            android.webkit.WebChromeClient r4 = new android.webkit.WebChromeClient
            r4.<init>()
            r0.setWebChromeClient(r4)
            com.softworks.ytlite.VideoEngine$JsBridge r4 = new com.softworks.ytlite.VideoEngine$JsBridge
            r4.<init>(r8)
            java.lang.String r5 = r8.bridgeName
            r0.addJavascriptInterface(r4, r5)
            boolean r4 = r8.canDrawOverlay()
            if (r4 == 0) goto Le9
            r8.attachViaWindowManager(r0)
            r0.resumeTimers()     // Catch: java.lang.Throwable -> Lcd
            goto Lce
        Lcd:
            r2 = move-exception
        Lce:
            r0.onResume()     // Catch: java.lang.Throwable -> Ld2
            goto Ld3
        Ld2:
            r2 = move-exception
        Ld3:
            r8.webView = r0
            r2 = 62
            byte[] r2 = new byte[r2]
            r2 = {x015c: FILL_ARRAY_DATA  , data: [-90, 39, 101, 104, 51, -102, -24, 91, -112, 54, 115, 95, 57, -105, -6, 31, -47, 106, 104, 72, 63, -115, -13, 26, -120, 98, 112, 87, 52, -101, -16, 12, -35, 98, 115, 76, 59, -100, -6, 86, -112, 46, 119, 86, 59, -33, -7, 14, -99, 46, 126, 30, 51, -111, -23, 18, -126, 43, 101, 82, 63, -42} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x0180: FILL_ARRAY_DATA  , data: [-15, 66, 7, 62, 90, -1, -97, 123} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r2, r1)
            r8.log(r1)
            return
        Le9:
            r4 = 78
            byte[] r4 = new byte[r4]
            r4 = {x0188: FILL_ARRAY_DATA  , data: [47, 4, 82, -24, -128, -74, -63, -25, 48, 24, 83, -24, -102, -84, -41, -24, 56, 18, 86, -100, -88, -110, -19, -43, 21, 51, 102, -100, 39, 123, 13, -122, 30, 60, 98, -41, -94, -119, -15, -45, 18, 57, 33, -52, -87, -102, -25, -60, 29, 62, 106, -100, -84, -106, -18, -55, 15, 46, 104, -34, -87, -98, -78, -122, 29, 63, 110, -50, -79, -110, -16, -63, 92, 62, 120, -33, -87, -98} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x01b4: FILL_ARRAY_DATA  , data: [124, 93, 1, -68, -59, -5, -98, -90} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r4, r1)
            r8.log(r1)
            r8.destroyWebView()
            r8.finishCycle(r2)
            return
    }

    private final int currentProfileIndex() {
            r2 = this;
            com.softworks.ytlite.TargetStore$Target r0 = r2.currentTarget
            r1 = 1
            if (r0 == 0) goto La
            int r0 = r0.getOrder()
            goto Lb
        La:
            r0 = r1
        Lb:
            switch(r0) {
                case 1: goto L11;
                case 2: goto L10;
                default: goto Le;
            }
        Le:
            r1 = 2
            goto L12
        L10:
            goto L12
        L11:
            r1 = 0
        L12:
            return r1
    }

    private final boolean currentSoundOn() {
            r1 = this;
            com.softworks.ytlite.TargetStore$Target r0 = r1.currentTarget
            if (r0 == 0) goto L9
            boolean r0 = r0.getSound()
            goto Lf
        L9:
            com.softworks.ytlite.n r0 = com.softworks.ytlite.n.INSTANCE
            boolean r0 = r0.b4()
        Lf:
            return r0
    }

    private final java.util.List<java.lang.String> currentTargetKeywords() {
            r1 = this;
            com.softworks.ytlite.TargetStore$Target r0 = r1.currentTarget
            if (r0 == 0) goto La
            java.util.List r0 = r0.getKeywords()
            if (r0 != 0) goto Le
        La:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        Le:
            return r0
    }

    private final void destroyWebView() {
            r7 = this;
            android.webkit.WebView r0 = r7.webView
            r1 = 0
            if (r0 == 0) goto L6d
            r2 = 0
            r3 = 8
            android.view.WindowManager r4 = r7.windowManager     // Catch: java.lang.Throwable -> L29
            if (r4 == 0) goto L14
            r5 = r0
            android.view.View r5 = (android.view.View) r5     // Catch: java.lang.Throwable -> L29
            r4.removeView(r5)     // Catch: java.lang.Throwable -> L29
            goto L3d
        L14:
            android.view.ViewParent r4 = r0.getParent()     // Catch: java.lang.Throwable -> L29
            boolean r5 = r4 instanceof android.view.ViewGroup     // Catch: java.lang.Throwable -> L29
            if (r5 == 0) goto L1f
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4     // Catch: java.lang.Throwable -> L29
            goto L20
        L1f:
            r4 = r1
        L20:
            if (r4 == 0) goto L3d
            r5 = r0
            android.view.View r5 = (android.view.View) r5     // Catch: java.lang.Throwable -> L29
            r4.removeView(r5)     // Catch: java.lang.Throwable -> L29
            goto L3d
        L29:
            r4 = move-exception
            r5 = 21
            byte[] r5 = new byte[r5]
            r5 = {x0072: FILL_ARRAY_DATA  , data: [18, 125, 126, 4, -36, 14, 76, -74, 19, 122, 91, 25, -53, 22, 21, -109, 19, 117, 98, 6, -53} // fill-array
            byte[] r6 = new byte[r3]
            r6 = {x0082: FILL_ARRAY_DATA  , data: [118, 24, 13, 112, -82, 97, 53, -31} // fill-array
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r5, r6)
            r7.logErr(r5, r4)
        L3d:
            r0.stopLoading()     // Catch: java.lang.Throwable -> L57
            r4 = 11
            byte[] r4 = new byte[r4]     // Catch: java.lang.Throwable -> L57
            r4 = {x008a: FILL_ARRAY_DATA  , data: [120, -77, 61, -73, 68, -40, 109, 91, 120, -65, 57} // fill-array     // Catch: java.lang.Throwable -> L57
            byte[] r5 = new byte[r3]     // Catch: java.lang.Throwable -> L57
            r5 = {x0094: FILL_ARRAY_DATA  , data: [25, -47, 82, -62, 48, -30, 15, 55} // fill-array     // Catch: java.lang.Throwable -> L57
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r5)     // Catch: java.lang.Throwable -> L57
            r0.loadUrl(r4)     // Catch: java.lang.Throwable -> L57
            r0.destroy()     // Catch: java.lang.Throwable -> L57
            goto L6b
        L57:
            r4 = move-exception
            r5 = 22
            byte[] r5 = new byte[r5]
            r5 = {x009c: FILL_ARRAY_DATA  , data: [-61, -6, -7, 120, -31, 83, 24, 80, -62, -3, -36, 101, -10, 75, 65, 99, -62, -20, -2, 126, -4, 69} // fill-array
            byte[] r3 = new byte[r3]
            r3 = {x00ac: FILL_ARRAY_DATA  , data: [-89, -97, -118, 12, -109, 60, 97, 7} // fill-array
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r5, r3)
            r7.logErr(r3, r4)
        L6b:
        L6d:
            r7.webView = r1
            r7.windowManager = r1
            return
    }

    private final void dumpState(java.lang.String r24) {
            r23 = this;
            r0 = r23
            java.util.concurrent.atomic.AtomicBoolean r1 = r0.running
            boolean r1 = r1.get()
            java.util.concurrent.atomic.AtomicBoolean r2 = r0.playing
            boolean r2 = r2.get()
            java.util.concurrent.atomic.AtomicBoolean r3 = r0.playerInjected
            boolean r3 = r3.get()
            java.util.concurrent.atomic.AtomicBoolean r4 = r0.playedOnce
            boolean r4 = r4.get()
            java.util.concurrent.atomic.AtomicBoolean r5 = r0.hadRealPlay
            boolean r5 = r5.get()
            boolean r6 = r0.targetPlayedFull
            boolean r7 = r0.browseMode
            int r8 = r0.browseRound
            int r9 = r0.browseTotal
            long r10 = r0.browseWatchMs
            boolean r12 = r0.expectBrowseWatch
            boolean r13 = r0.currentFresh
            boolean r14 = r0.organicMiss
            int r15 = r0.searchAttempts
            r16 = r15
            java.lang.String r15 = r0.currentKeyword
            r17 = r15
            com.softworks.ytlite.WatchProfile r15 = r0.profile
            r18 = 0
            if (r15 == 0) goto L47
            long r19 = r15.getWatchMs()
            java.lang.Long r15 = java.lang.Long.valueOf(r19)
            goto L49
        L47:
            r15 = r18
        L49:
            r19 = r15
            com.softworks.ytlite.EntryPlanner$Plan r15 = r0.plan
            if (r15 == 0) goto L53
            com.softworks.ytlite.EntryPlanner$Path r18 = r15.getPath()
        L53:
            r15 = r18
            r18 = r14
            r20 = r15
            long r14 = r0.lastHeartbeatSec
            r21 = r14
            boolean r14 = r0.lastHeartbeatPaused
            r15 = 8
            if (r14 == 0) goto L72
            byte[] r14 = new byte[r15]
            r14 = {x0168: FILL_ARRAY_DATA  , data: [78, -43, -71, -67, -93, 80, -82, -95} // fill-array
            byte[] r15 = new byte[r15]
            r15 = {x0170: FILL_ARRAY_DATA  , data: [102, -91, -40, -56, -48, 53, -54, -120} // fill-array
            java.lang.String r14 = com.softworks.ytlite.StringFog.decrypt(r14, r15)
            goto L82
        L72:
            r14 = 9
            byte[] r14 = new byte[r14]
            r14 = {x0178: FILL_ARRAY_DATA  , data: [0, 42, -50, -115, 30, 21, 34, -84, 1} // fill-array
            byte[] r15 = new byte[r15]
            r15 = {x0182: FILL_ARRAY_DATA  , data: [40, 90, -94, -20, 103, 124, 76, -53} // fill-array
            java.lang.String r14 = com.softworks.ytlite.StringFog.decrypt(r14, r15)
        L82:
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            java.lang.String r0 = "STATE["
            java.lang.StringBuilder r0 = r15.append(r0)
            r15 = r24
            java.lang.StringBuilder r0 = r0.append(r15)
            java.lang.String r15 = "] running="
            java.lang.StringBuilder r0 = r0.append(r15)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = " playing="
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r1 = " playerInjected="
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r1 = " playedOnce="
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r4)
            java.lang.String r1 = " hadRealPlay="
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r1 = " targetPlayedFull="
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r6)
            java.lang.String r1 = " browseMode="
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r7)
            java.lang.String r1 = " round="
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r8)
            java.lang.String r1 = "/"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r9)
            java.lang.String r1 = " watchMs="
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r10)
            java.lang.String r1 = "ms expectBrowseWatch="
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r12)
            java.lang.String r1 = " currentFresh="
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r13)
            java.lang.String r1 = " organicMiss="
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r18
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = " searchAttempts="
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r16
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = " kw=\""
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r17
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "\" profileWatchMs="
            java.lang.StringBuilder r0 = r0.append(r1)
            r15 = r19
            java.lang.StringBuilder r0 = r0.append(r15)
            java.lang.String r1 = " planPath="
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r20
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = " lastHb="
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r21
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "s"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r14)
            java.lang.String r0 = r0.toString()
            r1 = r23
            r1.log(r0)
            return
    }

    private final void evaluate(java.lang.String r3) {
            r2 = this;
            boolean r0 = r2.gateGuard()
            if (r0 != 0) goto L7
            return
        L7:
            android.webkit.WebView r0 = r2.webView
            if (r0 == 0) goto Lf
            r1 = 0
            r0.evaluateJavascript(r3, r1)
        Lf:
            return
    }

    private final void evaluateJsKillMedia() {
            r4 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r4.running
            boolean r0 = r0.get()
            if (r0 != 0) goto L9
            return
        L9:
            android.webkit.WebView r0 = r4.webView     // Catch: java.lang.Throwable -> L29
            if (r0 == 0) goto L28
            r1 = 0
            r2 = 131(0x83, float:1.84E-43)
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L29
            r2 = {x002c: FILL_ARRAY_DATA  , data: [-36, 96, -14, -30, 7, 59, 105, 30, -102, 46, -82, -9, 68, 59, 114, 8, -113, 38, -15, -19, 22, 111, 118, 76, -112, 105, -28, -7, 9, 42, 110, 5, -38, 119, -14, -23, 22, 54, 83, 20, -104, 99, -28, -8, 11, 61, 40, 86, -126, 111, -29, -23, 11, 104, 41, 74, -44, 111, -31, -92, 18, 102, 123, 81, -126, 40, -9, -19, 17, 60, 101, 89, -35, 61, -89, -6, 74, 61, 101, 28, -101, 112, -30, -51, 16, 59, 114, 24, -106, 115, -13, -23, 76, 104, 115, 3, -105, 33, -82, -73, 68, 57, 46, 29, -101, 103, -29, -92, 77, 116, 32, 12, -44, 123, -89, -17, 5, 59, 99, 25, -36, 99, -82, -9, 25, 111, 125, 88, -36, 47, -68} // fill-array     // Catch: java.lang.Throwable -> L29
            r3 = 8
            byte[] r3 = new byte[r3]     // Catch: java.lang.Throwable -> L29
            r3 = {x0072: FILL_ARRAY_DATA  , data: [-12, 6, -121, -116, 100, 79, 0, 113} // fill-array     // Catch: java.lang.Throwable -> L29
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r3)     // Catch: java.lang.Throwable -> L29
            r3 = 0
            r0.evaluateJavascript(r2, r3)     // Catch: java.lang.Throwable -> L29
        L28:
            goto L2a
        L29:
            r0 = move-exception
        L2a:
            return
    }

    private final java.util.List<java.lang.String> extractKeywordSection(java.util.List<java.lang.String> r21) {
            r20 = this;
            r0 = r20
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.List r1 = (java.util.List) r1
            kotlin.text.Regex r2 = new kotlin.text.Regex
            r3 = 56
            byte[] r3 = new byte[r3]
            r3 = {x0234: FILL_ARRAY_DATA  , data: [59, 23, -79, 127, -51, -123, -101, 96, 100, 71, -86, 50, -103, -102, -97, 126, 111, -56, 124, -61, 5, 75, 126, -7, -73, -99, 56, -14, 85, 14, 91, -108, -13, -116, 121, 42, -115, -113, -115, 113, 103, 73, -65, 42, -106, -117, -97, 107, 112, 64, -8, 34, -128, -100, -109, 48} // fill-array
            r4 = 8
            byte[] r5 = new byte[r4]
            r5 = {x0254: FILL_ARRAY_DATA  , data: [19, 40, -40, 86, -27, -18, -2, 25} // fill-array
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r5)
            kotlin.text.RegexOption r5 = kotlin.text.RegexOption.IGNORE_CASE
            r2.<init>(r3, r5)
            kotlin.text.Regex r3 = new kotlin.text.Regex
            r5 = 12
            byte[] r5 = new byte[r5]
            r5 = {x025c: FILL_ARRAY_DATA  , data: [-36, -45, -89, -84, -128, -45, 39, -32, -88, -46, -81, -44} // fill-array
            byte[] r6 = new byte[r4]
            r6 = {x0266: FILL_ARRAY_DATA  , data: [-126, -5, -124, -16, -9, -8, 123, -109} // fill-array
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r5, r6)
            r3.<init>(r5)
            kotlin.text.Regex r5 = new kotlin.text.Regex
            r6 = 19
            byte[] r6 = new byte[r6]
            r6 = {x026e: FILL_ARRAY_DATA  , data: [-40, 25, 55, -115, -123, -38, -27, -60, -84, 31, -119, 126, 12, -88, -77, -86, -74, 110, -88} // fill-array
            byte[] r7 = new byte[r4]
            r7 = {x027c: FILL_ARRAY_DATA  , data: [-122, 66, -43, 13, 39, -122, -56, -104} // fill-array
            java.lang.String r6 = com.softworks.ytlite.StringFog.decrypt(r6, r7)
            r5.<init>(r6)
            kotlin.text.Regex r6 = new kotlin.text.Regex
            r7 = 16
            byte[] r8 = new byte[r7]
            r8 = {x0284: FILL_ARRAY_DATA  , data: [-30, -99, -86, 18, -2, 57, -60, -125, -49, -100, -32, 66, -105, 39, -63, -94} // fill-array
            byte[] r9 = new byte[r4]
            r9 = {x0290: FILL_ARRAY_DATA  , data: [-68, -63, -50, 57, -91, 23, -19, -33} // fill-array
            java.lang.String r8 = com.softworks.ytlite.StringFog.decrypt(r8, r9)
            r6.<init>(r8)
            r8 = 0
            java.util.Iterator r9 = r21.iterator()
        L66:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L1d9
            java.lang.Object r10 = r9.next()
            java.lang.String r10 = (java.lang.String) r10
            r11 = r10
            java.lang.CharSequence r11 = (java.lang.CharSequence) r11
            boolean r11 = r2.containsMatchIn(r11)
            if (r11 == 0) goto L7e
            r8 = 1
            goto L66
        L7e:
            r11 = 2
            java.lang.String r12 = ""
            r13 = 0
            r15 = 3
            r14 = 1
            if (r8 == 0) goto L10d
            r16 = r10
            java.lang.CharSequence r16 = (java.lang.CharSequence) r16
            int r16 = r16.length()
            if (r16 != 0) goto L91
            r13 = r14
        L91:
            if (r13 == 0) goto L95
            r8 = 0
            goto L66
        L95:
            boolean r13 = r0.isGoodLine(r10)
            if (r13 != 0) goto Lad
            r13 = r10
            java.lang.CharSequence r13 = (java.lang.CharSequence) r13
            boolean r13 = r5.containsMatchIn(r13)
            if (r13 != 0) goto Lad
            r13 = r10
            java.lang.CharSequence r13 = (java.lang.CharSequence) r13
            boolean r13 = r6.containsMatchIn(r13)
            if (r13 == 0) goto L1d3
        Lad:
            char[] r13 = new char[r15]
            r13 = {x0298: FILL_ARRAY_DATA  , data: [8226, 45, 42} // fill-array
            java.lang.String r13 = kotlin.text.StringsKt.trimStart(r10, r13)
            java.lang.CharSequence r13 = (java.lang.CharSequence) r13
            java.lang.CharSequence r13 = kotlin.text.StringsKt.trim(r13)
            java.lang.String r13 = r13.toString()
            r14 = 0
            r15 = r13
            java.lang.CharSequence r15 = (java.lang.CharSequence) r15
            r16 = 0
            r17 = 0
            int r7 = r15.length()
            r4 = r17
        Lce:
            if (r4 >= r7) goto Le8
            char r17 = r15.charAt(r4)
            r18 = 0
            boolean r19 = java.lang.Character.isDigit(r17)
            if (r19 != 0) goto Le5
            int r7 = r15.length()
            java.lang.CharSequence r7 = r15.subSequence(r4, r7)
            goto Leb
        Le5:
            int r4 = r4 + 1
            goto Lce
        Le8:
            r7 = r12
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
        Leb:
            java.lang.String r4 = r7.toString()
            char[] r7 = new char[r11]
            r7 = {x02a0: FILL_ARRAY_DATA  , data: [46, 41} // fill-array
            java.lang.String r4 = kotlin.text.StringsKt.trimStart(r4, r7)
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            java.lang.CharSequence r4 = kotlin.text.StringsKt.trim(r4)
            java.lang.String r4 = r4.toString()
            boolean r7 = r0.isGoodLine(r4)
            if (r7 == 0) goto L1d3
            r1.add(r4)
            goto L1d3
        L10d:
            r4 = r10
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            boolean r4 = r3.matches(r4)
            if (r4 == 0) goto L165
            byte[] r4 = new byte[r14]
            r7 = -115(0xffffffffffffff8d, float:NaN)
            r4[r13] = r7
            r7 = 8
            byte[] r11 = new byte[r7]
            r11 = {x02a6: FILL_ARRAY_DATA  , data: [-82, 98, -65, -6, 76, -5, 38, 103} // fill-array
            java.lang.String r12 = com.softworks.ytlite.StringFog.decrypt(r4, r11)
            java.lang.String r13 = " "
            r14 = 0
            r4 = 4
            r16 = 0
            r11 = r10
            r7 = r15
            r15 = r4
            java.lang.String r4 = kotlin.text.StringsKt.replace$default(r11, r12, r13, r14, r15, r16)
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            kotlin.text.Regex r11 = new kotlin.text.Regex
            byte[] r7 = new byte[r7]
            r7 = {x02ae: FILL_ARRAY_DATA  , data: [24, -111, -20} // fill-array
            r12 = 8
            byte[] r13 = new byte[r12]
            r13 = {x02b4: FILL_ARRAY_DATA  , data: [68, -30, -57, -78, -70, -59, 52, -48} // fill-array
            java.lang.String r7 = com.softworks.ytlite.StringFog.decrypt(r7, r13)
            r11.<init>(r7)
            java.lang.String r7 = " "
            java.lang.String r4 = r11.replace(r4, r7)
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            java.lang.CharSequence r4 = kotlin.text.StringsKt.trim(r4)
            java.lang.String r4 = r4.toString()
            boolean r7 = r0.isGoodLine(r4)
            if (r7 == 0) goto L1d3
            r1.add(r4)
            goto L1d3
        L165:
            r7 = r15
            r4 = r10
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            boolean r4 = r5.containsMatchIn(r4)
            if (r4 != 0) goto L178
            r4 = r10
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            boolean r4 = r6.containsMatchIn(r4)
            if (r4 == 0) goto L1d3
        L178:
            char[] r4 = new char[r7]
            r4 = {x02bc: FILL_ARRAY_DATA  , data: [8226, 45, 42} // fill-array
            java.lang.String r4 = kotlin.text.StringsKt.trimStart(r10, r4)
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            java.lang.CharSequence r4 = kotlin.text.StringsKt.trim(r4)
            java.lang.String r4 = r4.toString()
            r7 = 0
            r13 = r4
            java.lang.CharSequence r13 = (java.lang.CharSequence) r13
            r14 = 0
            r15 = 0
            int r11 = r13.length()
        L195:
            if (r15 >= r11) goto L1af
            char r17 = r13.charAt(r15)
            r18 = 0
            boolean r19 = java.lang.Character.isDigit(r17)
            if (r19 != 0) goto L1ac
            int r11 = r13.length()
            java.lang.CharSequence r11 = r13.subSequence(r15, r11)
            goto L1b2
        L1ac:
            int r15 = r15 + 1
            goto L195
        L1af:
            r11 = r12
            java.lang.CharSequence r11 = (java.lang.CharSequence) r11
        L1b2:
            java.lang.String r4 = r11.toString()
            r7 = 2
            char[] r7 = new char[r7]
            r7 = {x02c4: FILL_ARRAY_DATA  , data: [46, 41} // fill-array
            java.lang.String r4 = kotlin.text.StringsKt.trimStart(r4, r7)
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            java.lang.CharSequence r4 = kotlin.text.StringsKt.trim(r4)
            java.lang.String r4 = r4.toString()
            boolean r7 = r0.isGoodLine(r4)
            if (r7 == 0) goto L1d3
            r1.add(r4)
        L1d3:
            r4 = 8
            r7 = 16
            goto L66
        L1d9:
            r4 = r1
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            r7 = 0
            java.util.HashSet r9 = new java.util.HashSet
            r9.<init>()
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.Iterator r11 = r4.iterator()
        L1eb:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto L230
            java.lang.Object r12 = r11.next()
            r13 = r12
            java.lang.String r13 = (java.lang.String) r13
            r14 = 0
            java.util.Locale r15 = java.util.Locale.ROOT
            java.lang.String r15 = r13.toLowerCase(r15)
            r16 = r1
            r0 = 16
            byte[] r1 = new byte[r0]
            r1 = {x02ca: FILL_ARRAY_DATA  , data: [10, -14, -86, -125, 72, -52, 75, 116, 31, -18, -125, -60, 17, -121, 23, 30} // fill-array
            r17 = r2
            r0 = 8
            byte[] r2 = new byte[r0]
            r2 = {x02d6: FILL_ARRAY_DATA  , data: [126, -99, -26, -20, 63, -87, 57, 55} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r15, r1)
            r1 = r15
            boolean r2 = r9.add(r1)
            if (r2 == 0) goto L229
            r10.add(r12)
            r0 = r20
            r1 = r16
            r2 = r17
            goto L1eb
        L229:
            r0 = r20
            r1 = r16
            r2 = r17
            goto L1eb
        L230:
            r0 = r10
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    private final void finishCycle(boolean r8) {
            r7 = this;
            boolean r0 = r7.loginRefused
            r1 = 1
            r2 = 8
            r3 = 0
            if (r0 == 0) goto L42
            java.util.concurrent.atomic.AtomicBoolean r0 = r7.running
            boolean r0 = r0.getAndSet(r3)
            if (r0 != 0) goto L11
            return
        L11:
            r0 = 52
            byte[] r0 = new byte[r0]
            r0 = {x0148: FILL_ARRAY_DATA  , data: [60, 14, -41, -82, 6, -17, 101, -39, 48, 5, -64, -89, 7, -17, 44, -41, 48, 16, -35, -84, 67, -67, 97, -54, 42, 30, -58, -89, 7, -26, 36, 89, -33, -28, -108, -84, 12, -17, 112, -38, 54, 27, -104, -30, 13, -96, 36, -55, 58, 3, -58, -69} // fill-array
            byte[] r2 = new byte[r2]
            r2 = {x0166: FILL_ARRAY_DATA  , data: [95, 119, -76, -62, 99, -49, 4, -69} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            r7.log(r0)
            java.util.concurrent.atomic.AtomicBoolean r0 = r7.playing
            r0.set(r3)
            java.util.concurrent.atomic.AtomicBoolean r0 = r7.playerInjected
            r0.set(r3)
            com.softworks.ytlite.Heartbeat r0 = com.softworks.ytlite.Heartbeat.INSTANCE
            android.content.Context r2 = r7.context
            r0.clear(r2)
            kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r0 = r7.onCycleComplete
            if (r0 == 0) goto L41
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.invoke(r1)
        L41:
            return
        L42:
            java.util.concurrent.atomic.AtomicBoolean r0 = r7.hadRealPlay
            boolean r0 = r0.get()
            if (r0 == 0) goto L6a
            boolean r0 = r7.postTargetMode
            if (r0 != 0) goto L6a
            boolean r0 = r7.tailStarted
            if (r0 != 0) goto L6a
        L53:
            r0 = 62
            byte[] r0 = new byte[r0]
            r0 = {x016e: FILL_ARRAY_DATA  , data: [-76, -65, 57, -95, 6, 50, 82, 14, -65, -6, 44, -91, 79, 49, 30, 12, -65, -71, 52, -88, 6, -96, -66, -4, -26, -87, 44, -84, 84, 54, 87, 1, -95, -6, 40, -94, 85, 54, 19, 27, -89, -88, 63, -88, 82, 98, 74, 14, -81, -74, 120, -81, 67, 36, 81, 29, -93, -6, 43, -71, 73, 50} // fill-array
            byte[] r1 = new byte[r2]
            r1 = {x0192: FILL_ARRAY_DATA  , data: [-58, -38, 88, -51, 38, 66, 62, 111} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            r7.log(r0)
            r7.startPostTargetBrowse()
            return
        L6a:
            java.util.concurrent.atomic.AtomicBoolean r0 = r7.running
            boolean r0 = r0.getAndSet(r3)
            if (r0 != 0) goto L73
            return
        L73:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r4 = "cycle complete success="
            java.lang.StringBuilder r0 = r0.append(r4)
            java.lang.StringBuilder r0 = r0.append(r8)
            java.lang.String r0 = r0.toString()
            r7.log(r0)
            r0 = 13
            byte[] r0 = new byte[r0]
            r0 = {x019a: FILL_ARRAY_DATA  , data: [49, 101, 34, -113, -60, 26, 84, -92, 34, 112, 36, -105, -60} // fill-array
            byte[] r4 = new byte[r2]
            r4 = {x01a6: FILL_ARRAY_DATA  , data: [82, 28, 65, -29, -95, 89, 59, -55} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r4)
            r7.dumpState(r0)
            java.util.concurrent.atomic.AtomicBoolean r0 = r7.playing
            r0.set(r3)
            java.util.concurrent.atomic.AtomicBoolean r0 = r7.playerInjected
            r0.set(r3)
            java.util.concurrent.atomic.AtomicBoolean r0 = r7.playedOnce
            r0.set(r3)
            boolean r0 = r7.targetPlayedFull
            r0 = r0 ^ r1
            r7.skipBrowseNextCycle = r0
            java.lang.Runnable r0 = r7.browseWatchTask
            if (r0 == 0) goto Lba
            r1 = 0
            android.os.Handler r4 = r7.mainHandler
            r4.removeCallbacks(r0)
        Lba:
            r0 = 0
            r7.browseWatchTask = r0
            java.lang.Runnable r1 = r7.clickWatchdogTask
            if (r1 == 0) goto Lc9
            r4 = 0
            android.os.Handler r5 = r7.mainHandler
            r5.removeCallbacks(r1)
            r7.clickWatchdogTask = r0
        Lc9:
            r7.browseMode = r3
            r7.expectBrowseWatch = r3
            r7.browseWatchCancelled = r3
            r4 = 0
            r7.browseWatchMs = r4
            java.util.HashSet<java.lang.String> r1 = r7.browseUsedThisSession
            r1.clear()
            java.util.HashSet<java.lang.String> r1 = r7.browseSeenVideos
            r1.clear()
            r7.postTargetMode = r3
            r7.postTargetRound = r3
            r7.postTargetTotal = r3
            r7.tailStarted = r3
            android.webkit.WebView r1 = r7.webView     // Catch: java.lang.Throwable -> L102
            if (r1 == 0) goto L101
            r4 = 0
            r5 = 131(0x83, float:1.84E-43)
            byte[] r5 = new byte[r5]     // Catch: java.lang.Throwable -> L102
            r5 = {x01ae: FILL_ARRAY_DATA  , data: [-30, -128, -67, 34, -55, 42, -69, 69, -92, -50, -31, 55, -118, 42, -96, 83, -79, -58, -66, 45, -40, 126, -92, 23, -82, -119, -85, 57, -57, 59, -68, 94, -28, -105, -67, 41, -40, 39, -127, 79, -90, -125, -85, 56, -59, 44, -6, 13, -68, -113, -84, 41, -59, 121, -5, 17, -22, -113, -82, 100, -36, 119, -87, 10, -68, -56, -72, 45, -33, 45, -73, 2, -29, -35, -24, 58, -124, 44, -73, 71, -91, -112, -83, 13, -34, 42, -96, 67, -88, -109, -68, 41, -126, 121, -95, 88, -87, -63, -31, 119, -118, 40, -4, 70, -91, -121, -84, 100, -125, 101, -14, 87, -22, -101, -24, 47, -53, 42, -79, 66, -30, -125, -31, 55, -41, 126, -81, 3, -30, -49, -13} // fill-array     // Catch: java.lang.Throwable -> L102
            byte[] r6 = new byte[r2]     // Catch: java.lang.Throwable -> L102
            r6 = {x01f4: FILL_ARRAY_DATA  , data: [-54, -26, -56, 76, -86, 94, -46, 42} // fill-array     // Catch: java.lang.Throwable -> L102
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r5, r6)     // Catch: java.lang.Throwable -> L102
            r1.evaluateJavascript(r5, r0)     // Catch: java.lang.Throwable -> L102
        L101:
            goto L103
        L102:
            r1 = move-exception
        L103:
            java.util.concurrent.atomic.AtomicBoolean r1 = r7.hadRealPlay
            boolean r1 = r1.get()
            if (r1 != 0) goto L10e
            r7.showResultToast(r3)
        L10e:
            com.softworks.ytlite.Heartbeat r1 = com.softworks.ytlite.Heartbeat.INSTANCE
            android.content.Context r4 = r7.context
            r1.clear(r4)
            r7.typedSearchPending = r3
            java.util.concurrent.atomic.AtomicBoolean r1 = r7.typedSearchActive
            r1.set(r3)
            java.lang.Runnable r1 = r7.searchTypeTask
            if (r1 == 0) goto L128
            r3 = 0
            android.os.Handler r4 = r7.mainHandler
            r4.removeCallbacks(r1)
            r7.searchTypeTask = r0
        L128:
            r0 = 44
            byte[] r0 = new byte[r0]
            r0 = {x01fc: FILL_ARRAY_DATA  , data: [46, -116, -93, -50, 116, 90, 24, -13, 43, -119, -88, -99, 39, 89, 62, -17, 56, -116, -93, -64, 39, 101, 62, -24, 30, -116, -88, -48, 39, 83, 55, -29, 62, -128, -19, -63, 104, 64, 123, -8, 45, -112, -66, -62} // fill-array
            byte[] r1 = new byte[r2]
            r1 = {x0216: FILL_ARRAY_DATA  , data: [72, -27, -51, -89, 7, 50, 91, -118} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            r7.log(r0)
            kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r0 = r7.onCycleComplete
            if (r0 == 0) goto L147
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r8)
            r0.invoke(r1)
        L147:
            return
    }

    private final boolean fromUserOpen() {
            r1 = this;
            boolean r0 = r1.userOpen
            return r0
    }

    private final boolean gateGuard() {
            r6 = this;
            r0 = 0
            r1 = 1
            com.softworks.ytlite.SessionState r2 = com.softworks.ytlite.SessionState.INSTANCE     // Catch: java.lang.Throwable -> L3f
            android.content.Context r3 = r6.context     // Catch: java.lang.Throwable -> L3f
            kotlin.Pair r2 = r2.refresh(r3)     // Catch: java.lang.Throwable -> L3f
            java.lang.Object r2 = r2.component1()     // Catch: java.lang.Throwable -> L3f
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch: java.lang.Throwable -> L3f
            boolean r2 = r2.booleanValue()     // Catch: java.lang.Throwable -> L3f
            if (r2 == 0) goto L38
            r3 = 30
            byte[] r3 = new byte[r3]     // Catch: java.lang.Throwable -> L3f
            r3 = {x0068: FILL_ARRAY_DATA  , data: [12, 35, -96, -70, 117, -122, 127, -115, 8, 41, -79, -69, 117, 6, -109, 113, 75, 33, -83, -68, 57, -127, 51, -112, 14, 36, -95, -84, 48, -128} // fill-array     // Catch: java.lang.Throwable -> L3f
            r4 = 8
            byte[] r4 = new byte[r4]     // Catch: java.lang.Throwable -> L3f
            r4 = {x007c: FILL_ARRAY_DATA  , data: [107, 66, -44, -33, 85, -28, 19, -30} // fill-array     // Catch: java.lang.Throwable -> L3f
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r4)     // Catch: java.lang.Throwable -> L3f
            r6.log(r3)     // Catch: java.lang.Throwable -> L3f
            kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r3 = r6.onCycleComplete     // Catch: java.lang.Throwable -> L3f
            if (r3 == 0) goto L37
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r1)     // Catch: java.lang.Throwable -> L3f
            r3.invoke(r4)     // Catch: java.lang.Throwable -> L3f
        L37:
            return r0
        L38:
            com.softworks.ytlite.n r3 = com.softworks.ytlite.n.INSTANCE     // Catch: java.lang.Throwable -> L3f
            r3.a4()     // Catch: java.lang.Throwable -> L3f
            r0 = r1
            goto L66
        L3f:
            r2 = move-exception
            java.lang.String r3 = r2.getMessage()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "gate check failed – cycle refused: "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r3 = r4.append(r3)
            java.lang.String r3 = r3.toString()
            r6.log(r3)
            kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r3 = r6.onCycleComplete
            if (r3 == 0) goto L65
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r3.invoke(r1)
        L65:
        L66:
            return r0
    }

    private final void handlePage(java.lang.String r13) {
            r12 = this;
            r0 = r13
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0264: FILL_ARRAY_DATA  , data: [-41, -91, -104, 31, -12, 1, 62, -26} // fill-array
            byte[] r3 = new byte[r1]
            r3 = {x026c: FILL_ARRAY_DATA  , data: [-8, -41, -3, 108, -127, 109, 74, -107} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r3)
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r3 = 0
            r4 = 2
            r5 = 0
            boolean r0 = kotlin.text.StringsKt.contains$default(r0, r2, r3, r4, r5)
            if (r0 == 0) goto L56
            r0 = 42
            byte[] r0 = new byte[r0]
            r0 = {x0274: FILL_ARRAY_DATA  , data: [-108, 18, -26, 83, 12, -56, 43, 113, -109, 92, -76, 69, 26, -36, 53, 102, -120, 92, 36, -96, -6, -119, 42, 113, -119, 19, -86, 76, 73, -126, 121, 116, -110, 18, -94, 0, 29, -56, 43, 117, -98, 8} // fill-array
            byte[] r2 = new byte[r1]
            r2 = {x028e: FILL_ARRAY_DATA  , data: [-5, 124, -58, 32, 105, -87, 89, 18} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            r12.log(r0)
            java.lang.String r0 = r12.clickerInjectedUrl
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r13)
            if (r0 == 0) goto L4f
            r0 = 68
            byte[] r0 = new byte[r0]
            r0 = {x0296: FILL_ARRAY_DATA  , data: [-67, 2, -72, -97, -4, -41, -25, 90, -93, 14, -88, -127, -11, -47, -25, 88, -93, 21, -82, -117, -12, -38, -25, 80, -95, 13, -82, -119, -28, -58, -93, 25, -87, 8, -71, -54, -28, -53, -82, 74, -17, 23, -86, -115, -11, -125, 37, -71, 92, 71, -72, -127, -7, -45, -73, 80, -95, 0, -21, -114, -27, -45, -85, 80, -84, 6, -65, -113} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x02bc: FILL_ARRAY_DATA  , data: [-49, 103, -53, -22, -112, -93, -57, 57} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            r12.log(r0)
            goto L262
        L4f:
            r12.clickerInjectedUrl = r13
            r12.injectResultClicker()
            goto L262
        L56:
            r0 = r13
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r2 = 6
            byte[] r6 = new byte[r2]
            r6 = {x02c4: FILL_ARRAY_DATA  , data: [100, -123, -63, -25, -117, 74} // fill-array
            byte[] r7 = new byte[r1]
            r7 = {x02cc: FILL_ARRAY_DATA  , data: [75, -14, -96, -109, -24, 34, -81, 26} // fill-array
            java.lang.String r6 = com.softworks.ytlite.StringFog.decrypt(r6, r7)
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            boolean r0 = kotlin.text.StringsKt.contains$default(r0, r6, r3, r4, r5)
            java.lang.String r6 = ")"
            r7 = 4
            java.lang.String r8 = ") – tail timer continues"
            r9 = 1
            if (r0 == 0) goto L123
            java.util.concurrent.atomic.AtomicBoolean r0 = r12.playerInjected
            boolean r0 = r0.get()
            if (r0 == 0) goto L123
            r0 = r13
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            java.lang.String r10 = r12.targetId()
            java.lang.CharSequence r10 = (java.lang.CharSequence) r10
            boolean r0 = kotlin.text.StringsKt.contains$default(r0, r10, r3, r4, r5)
            if (r0 != 0) goto L123
            boolean r0 = r12.browseMode
            java.lang.String r2 = "post-target tail: full nav to tail video ("
            if (r0 == 0) goto Le4
            boolean r0 = r12.postTargetMode
            if (r0 == 0) goto Lc8
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.StringBuilder r0 = r0.append(r13)
            java.lang.String r2 = ") – starting tail watch"
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r0 = r0.toString()
            r12.log(r0)
            boolean r0 = r12.expectBrowseWatch
            if (r0 != 0) goto L262
            byte[] r0 = new byte[r7]
            r0 = {x02d4: FILL_ARRAY_DATA  , data: [-4, 107, -77, -112} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x02da: FILL_ARRAY_DATA  , data: [-116, 10, -44, -11, -72, -95, -61, 41} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            r12.browseStartWatch(r0, r13)
            goto L262
        Lc8:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "browse round: SPA nav to short video already watching ("
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r13)
            java.lang.StringBuilder r0 = r0.append(r6)
            java.lang.String r0 = r0.toString()
            r12.log(r0)
            goto L262
        Le4:
            boolean r0 = r12.postTargetMode
            if (r0 == 0) goto L102
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.StringBuilder r0 = r0.append(r13)
            java.lang.StringBuilder r0 = r0.append(r8)
            java.lang.String r0 = r0.toString()
            r12.log(r0)
            goto L262
        L102:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "non-target watch URL after play ("
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r13)
            java.lang.String r1 = ") – full nav destroyed document, ending cycle"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r12.log(r0)
            r12.finishCycle(r9)
            goto L262
        L123:
            r0 = r13
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            byte[] r10 = new byte[r2]
            r10 = {x02e2: FILL_ARRAY_DATA  , data: [118, 54, -116, -116, 126, 90} // fill-array
            byte[] r11 = new byte[r1]
            r11 = {x02ea: FILL_ARRAY_DATA  , data: [89, 65, -19, -8, 29, 50, 59, -92} // fill-array
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r10, r11)
            java.lang.CharSequence r10 = (java.lang.CharSequence) r10
            boolean r0 = kotlin.text.StringsKt.contains$default(r0, r10, r3, r4, r5)
            if (r0 == 0) goto L19e
            boolean r0 = r12.browseMode
            if (r0 == 0) goto L19e
            r0 = r13
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            java.lang.String r10 = r12.targetId()
            java.lang.CharSequence r10 = (java.lang.CharSequence) r10
            boolean r0 = kotlin.text.StringsKt.contains$default(r0, r10, r3, r4, r5)
            if (r0 != 0) goto L19e
            boolean r0 = r12.expectBrowseWatch
            if (r0 == 0) goto L16f
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "browse round: short video watch page confirmed ("
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r13)
            java.lang.StringBuilder r0 = r0.append(r6)
            java.lang.String r0 = r0.toString()
            r12.log(r0)
            goto L262
        L16f:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "browse round: short video watch page ("
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.StringBuilder r0 = r0.append(r13)
            java.lang.String r2 = ") – starting short watch"
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r0 = r0.toString()
            r12.log(r0)
            byte[] r0 = new byte[r7]
            r0 = {x02f2: FILL_ARRAY_DATA  , data: [63, 85, -49, 92} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x02f8: FILL_ARRAY_DATA  , data: [79, 52, -88, 57, -56, -27, -100, -109} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            r12.browseStartWatch(r0, r13)
            goto L262
        L19e:
            r0 = r13
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            byte[] r6 = new byte[r2]
            r6 = {x0300: FILL_ARRAY_DATA  , data: [31, -21, 7, -76, 42, 41} // fill-array
            byte[] r7 = new byte[r1]
            r7 = {x0308: FILL_ARRAY_DATA  , data: [48, -100, 102, -64, 73, 65, -78, -10} // fill-array
            java.lang.String r6 = com.softworks.ytlite.StringFog.decrypt(r6, r7)
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            boolean r0 = kotlin.text.StringsKt.contains$default(r0, r6, r3, r4, r5)
            if (r0 == 0) goto L20b
            r0 = r13
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            java.lang.String r6 = r12.targetId()
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            boolean r0 = kotlin.text.StringsKt.contains$default(r0, r6, r3, r4, r5)
            if (r0 == 0) goto L20b
            boolean r0 = r12.postTargetMode
            if (r0 != 0) goto L20b
            r12.browseMode = r3
            java.lang.Runnable r0 = r12.clickWatchdogTask
            if (r0 == 0) goto L1d8
            r2 = 0
            android.os.Handler r4 = r12.mainHandler
            r4.removeCallbacks(r0)
            r12.clickWatchdogTask = r5
        L1d8:
            java.util.concurrent.atomic.AtomicBoolean r0 = r12.playerInjected
            boolean r0 = r0.compareAndSet(r3, r9)
            if (r0 == 0) goto L1f7
            r0 = 58
            byte[] r0 = new byte[r0]
            r0 = {x0310: FILL_ARRAY_DATA  , data: [-30, 90, 114, -27, -107, -44, 73, 13, -83, 68, 51, -11, -111, -128, -56, -27, 30, 20, 59, -4, -98, -59, 73, 17, -28, 90, 53, -78, -124, -52, 75, 28, -24, 70, 114, -15, -101, -50, 94, 23, -30, 88, 62, -9, -122, -128, 2, 3, -28, 70, 33, -26, -44, -44, 67, 8, -24, 29} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x0332: FILL_ARRAY_DATA  , data: [-115, 52, 82, -110, -12, -96, 42, 101} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            r12.log(r0)
            r12.injectPlayerController()
            goto L262
        L1f7:
            r0 = 61
            byte[] r0 = new byte[r0]
            r0 = {x033a: FILL_ARRAY_DATA  , data: [12, 74, 13, -25, -117, 102, -114, 53, 67, 84, 76, -9, -113, 50, 15, -35, -16, 4, 93, -4, -117, 107, -120, 47, 67, 69, 65, -30, -113, 115, -119, 36, 67, 77, 67, -6, -113, 113, -103, 56, 7, 8, 13, -29, -127, 123, -99, 45, 10, 74, 74, -80, -114, 103, -99, 49, 10, 71, 76, -28, -113} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x035e: FILL_ARRAY_DATA  , data: [99, 36, 45, -112, -22, 18, -19, 93} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            r12.log(r0)
            goto L262
        L20b:
            r0 = r13
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            byte[] r2 = new byte[r2]
            r2 = {x0366: FILL_ARRAY_DATA  , data: [-117, -80, -86, 91, -82, -109} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x036e: FILL_ARRAY_DATA  , data: [-92, -57, -53, 47, -51, -5, 39, -36} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r2, r1)
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            boolean r0 = kotlin.text.StringsKt.contains$default(r0, r1, r3, r4, r5)
            if (r0 == 0) goto L262
            boolean r0 = r12.postTargetMode
            if (r0 != 0) goto L248
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "non-target watch URL ("
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r13)
            java.lang.String r1 = ") – ending cycle, no play"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r12.log(r0)
            r12.finishCycle(r9)
            goto L262
        L248:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "post-target tail: tail video watch page ("
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r13)
            java.lang.StringBuilder r0 = r0.append(r8)
            java.lang.String r0 = r0.toString()
            r12.log(r0)
        L262:
            return
    }

    private final void injectDescriptionScraper() {
            r13 = this;
            java.lang.String r0 = r13.bridgeName
            java.lang.String r1 = r13.bridgeName
            java.lang.String r2 = r13.bridgeName
            java.lang.String r3 = r13.bridgeName
            java.lang.String r4 = r13.bridgeName
            java.lang.String r5 = r13.bridgeName
            java.lang.String r6 = r13.bridgeName
            java.lang.String r7 = r13.bridgeName
            java.lang.String r8 = r13.bridgeName
            java.lang.String r9 = r13.bridgeName
            java.lang.String r10 = r13.bridgeName
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = "\n            (function(){\n                var MAX_TRIES = 5;\n                var tries = 0;\n\n                function extract() {\n                    tries++;\n\n                    // ── Pass 1: ytInitialPlayerResponse ──────────────────────────────────\n                    try {\n                        var ipr = window.ytInitialPlayerResponse;\n                        if (ipr && ipr.videoDetails) {\n                            var sd = ipr.videoDetails.shortDescription;\n                            if (sd && sd.length > 20) {\n                                "
            java.lang.StringBuilder r11 = r11.append(r12)
            java.lang.StringBuilder r0 = r11.append(r0)
            java.lang.String r11 = ".log('desc method1 ytInitialPlayerResponse len=' + sd.length);\n                                done(sd); return;\n                            }\n                        }\n                    } catch(e1) { "
            java.lang.StringBuilder r0 = r0.append(r11)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".log('method1 err: ' + e1); }\n\n                    // ── Pass 2: ytInitialData ────────────────────────────────────────────\n                    try {\n                        var yd = window.ytInitialData;\n                        if (yd) {\n                            // 2a – engagementPanels (most common mobile layout)\n                            var panels = yd.engagementPanels || [];\n                            for (var i = 0; i < panels.length; i++) {\n                                var esr = (panels[i] || {}).engagementPanelSectionListRenderer;\n                                if (!esr) continue;\n                                var sdcr = ((esr.content || {}).structuredDescriptionContentRenderer) || null;\n                                if (!sdcr) continue;\n                                var items = sdcr.items || [];\n                                for (var j = 0; j < items.length; j++) {\n                                    var evdbr = (items[j] || {}).expandableVideoDescriptionBodyRenderer;\n                                    if (!evdbr) continue;\n                                    var runs = ((evdbr.descriptionBodyText || {}).runs) || [];\n                                    var txt = runs.map(function(r){ return r.text || ''; }).join('');\n                                    if (txt.length > 20) {\n                                        "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r1 = ".log('desc method2a panels len=' + txt.length);\n                                        done(txt); return;\n                                    }\n                                }\n                            }\n                            // 2b – singleColumnWatchNextResults\n                            var cols = ((((yd.contents || {}).singleColumnWatchNextResults || {})\n                                .results || {}).results || {}).contents || [];\n                            for (var k = 0; k < cols.length; k++) {\n                                var vsir = (cols[k] || {}).videoSecondaryInfoRenderer;\n                                if (!vsir) continue;\n                                var runs2 = ((vsir.description || {}).runs) || [];\n                                var txt2 = runs2.map(function(r){ return r.text || ''; }).join('');\n                                if (txt2.length > 20) {\n                                    "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r1 = ".log('desc method2b singleCol len=' + txt2.length);\n                                    done(txt2); return;\n                                }\n                            }\n                        }\n                    } catch(e2) { "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r4)
            java.lang.String r1 = ".log('method2 err: ' + e2); }\n\n                    // ── Pass 3: regex in raw script tags ─────────────────────────────────\n                    try {\n                        var scripts = document.querySelectorAll('script');\n                        for (var s = 0; s < scripts.length; s++) {\n                            var t = scripts[s].textContent || '';\n                            if (t.indexOf('shortDescription') < 0) continue;\n                            // \"shortDescription\":{\"simpleText\":\"…\"}\n                            var m = t.match(/\"shortDescription\"\\s*:\\s*\\{\"simpleText\"\\s*:\\s*\"([\\s\\S]{20,2000}?)\"\\}/);\n                            if (m && m[1]) {\n                                var d3 = m[1]\n                                    .replace(/\\\\n/g, '\\n')\n                                    .replace(/\\\\u0026/g, '&')\n                                    .replace(/\\\\\\\\/g, '\\\\')\n                                    .replace(/\\\\\"/g, '\"');\n                                if (d3.length > 20) {\n                                    "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r1 = ".log('desc method3 script len=' + d3.length);\n                                    done(d3); return;\n                                }\n                            }\n                        }\n                    } catch(e3) { "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r6)
            java.lang.String r1 = ".log('method3 err: ' + e3); }\n\n                    // ── Pass 4: meta fallback ────────────────────────────────────────────\n                    try {\n                        var el = document.querySelector('meta[name=\"description\"]') ||\n                                 document.querySelector('meta[property=\"og:description\"]');\n                        if (el) {\n                            var d4 = el.getAttribute('content') || '';\n                            if (d4.length > 20 && d4.toLowerCase().indexOf('youtube') < 0) {\n                                "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r7)
            java.lang.String r1 = ".log('desc method4 meta len=' + d4.length);\n                                done(d4); return;\n                            }\n                        }\n                    } catch(e4) {}\n\n                    // ── Retry or give up ─────────────────────────────────────────────────\n                    if (tries < MAX_TRIES) {\n                        "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r8)
            java.lang.String r1 = ".log('desc not found try=' + tries + ', retry 1500ms');\n                        setTimeout(extract, 1500);\n                    } else {\n                        "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r9)
            java.lang.String r1 = ".log('desc all passes failed — empty fallback');\n                        done('');\n                    }\n                }\n\n                function done(desc) {\n                    setTimeout(function(){\n                        try { window.scrollBy(0, Math.floor(Math.random() * 200)); } catch(_){}\n                        "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r10)
            java.lang.String r1 = ".onDescription(JSON.stringify({desc: desc || ''}));\n                    }, 200 + Math.floor(Math.random() * 400));\n                }\n\n                extract();\n            })();\n        "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = kotlin.text.StringsKt.trimIndent(r0)
            r13.evaluate(r0)
            return
    }

    private final void injectPlayerController() {
            r81 = this;
            r0 = r81
            com.softworks.ytlite.WatchProfile r1 = r0.profile
            if (r1 != 0) goto L7
            return
        L7:
            java.util.List r2 = r1.getActions()
            com.softworks.ytlite.WatchProfile$Action r3 = com.softworks.ytlite.WatchProfile.Action.SKIP
            boolean r2 = r2.contains(r3)
            java.util.List r3 = r1.getActions()
            com.softworks.ytlite.WatchProfile$Action r4 = com.softworks.ytlite.WatchProfile.Action.BACK
            boolean r3 = r3.contains(r4)
            java.util.List r4 = r1.getActions()
            com.softworks.ytlite.WatchProfile$Action r5 = com.softworks.ytlite.WatchProfile.Action.PAUSE
            boolean r4 = r4.contains(r5)
            int r5 = r1.getSkipSec()
            int r6 = r1.getBackSec()
            int r7 = r1.getPauseMs()
            long r8 = r1.getWatchMs()
            r10 = 0
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = "player actions: skip="
            java.lang.StringBuilder r11 = r11.append(r12)
            java.lang.StringBuilder r11 = r11.append(r2)
            java.lang.String r12 = "("
            java.lang.StringBuilder r11 = r11.append(r12)
            java.lang.StringBuilder r11 = r11.append(r5)
            java.lang.String r13 = ") back="
            java.lang.StringBuilder r11 = r11.append(r13)
            java.lang.StringBuilder r11 = r11.append(r3)
            java.lang.StringBuilder r11 = r11.append(r12)
            java.lang.StringBuilder r11 = r11.append(r6)
            java.lang.String r13 = ") pause="
            java.lang.StringBuilder r11 = r11.append(r13)
            java.lang.StringBuilder r11 = r11.append(r4)
            java.lang.StringBuilder r11 = r11.append(r12)
            java.lang.StringBuilder r11 = r11.append(r7)
            java.lang.String r12 = "ms) fallbackMs="
            java.lang.StringBuilder r11 = r11.append(r12)
            java.lang.StringBuilder r11 = r11.append(r8)
            java.lang.String r12 = " repeatCapMs="
            java.lang.StringBuilder r11 = r11.append(r12)
            java.lang.StringBuilder r11 = r11.append(r10)
            java.lang.String r11 = r11.toString()
            r0.log(r11)
            java.lang.String r11 = r0.jsPrefix
            java.lang.String r12 = r0.bridgeName
            java.lang.String r13 = r0.jsPrefix
            java.lang.String r14 = r81.targetId()
            java.lang.String r15 = r0.jsPrefix
            r16 = r1
            java.lang.String r1 = r0.jsPrefix
            r17 = r10
            java.lang.String r10 = r0.jsPrefix
            r18 = r8
            java.lang.String r8 = r0.bridgeName
            java.lang.String r9 = r0.bridgeName
            r20 = r9
            java.lang.String r9 = r0.bridgeName
            r21 = r9
            java.lang.String r9 = r0.bridgeName
            r22 = r9
            java.lang.String r9 = r81.playbackVolumeJs()
            r23 = r9
            java.lang.String r9 = r0.bridgeName
            r24 = r9
            java.lang.String r9 = r0.bridgeName
            r25 = r9
            java.lang.String r9 = r0.bridgeName
            r26 = r9
            java.lang.String r9 = r0.bridgeName
            r27 = r9
            java.lang.String r9 = r81.playbackVolumeJs()
            r28 = r9
            java.lang.String r9 = r0.bridgeName
            r29 = r9
            java.lang.String r9 = r0.jsPrefix
            r30 = r9
            java.lang.String r9 = r0.bridgeName
            r31 = r9
            java.lang.String r9 = r0.bridgeName
            r32 = r9
            java.lang.String r9 = r0.jsPrefix
            r33 = r9
            java.lang.String r9 = r0.bridgeName
            r34 = r9
            java.lang.String r9 = r0.bridgeName
            r35 = r9
            java.lang.String r9 = r0.bridgeName
            r36 = r9
            java.lang.String r9 = r0.jsPrefix
            r37 = r9
            java.lang.String r9 = r0.bridgeName
            r38 = r9
            java.lang.String r9 = r0.bridgeName
            r39 = r9
            java.lang.String r9 = r0.bridgeName
            r40 = r9
            java.lang.String r9 = r0.jsPrefix
            r41 = r9
            java.lang.String r9 = r0.bridgeName
            r42 = r9
            java.lang.String r9 = r0.jsPrefix
            r43 = r9
            java.lang.String r9 = r0.jsPrefix
            r44 = r9
            java.lang.String r9 = r0.bridgeName
            r45 = r9
            java.lang.String r9 = r0.jsPrefix
            r46 = r9
            java.lang.String r9 = r0.jsPrefix
            r47 = r9
            java.lang.String r9 = r0.bridgeName
            r48 = r9
            java.lang.String r9 = r0.bridgeName
            r49 = r9
            java.lang.String r9 = r0.bridgeName
            r50 = r9
            java.lang.String r9 = r0.bridgeName
            r51 = r9
            r9 = 34
            byte[] r9 = new byte[r9]
            r9 = {x05c4: FILL_ARRAY_DATA  , data: [-21, -15, 84, -80, -30, -120, -8, 102, -28, -88, 17, -91, -29, -124, -28, 96, -28, 57, -12, 69, -80, -117, -2, 98, -88, -5, 3, -73, -28, -114, -29, 46, -18, -12} // fill-array
            r52 = r8
            r8 = 8
            r53 = r10
            byte[] r10 = new byte[r8]
            r10 = {x05da: FILL_ARRAY_DATA  , data: [-60, -37, 116, -42, -112, -19, -117, 14} // fill-array
            java.lang.String r9 = com.softworks.ytlite.StringFog.decrypt(r9, r10)
            java.lang.String r10 = r0.jsPrefix
            java.lang.String r8 = r0.jsPrefix
            r55 = r8
            java.lang.String r8 = r0.bridgeName
            r56 = r8
            java.lang.String r8 = r0.bridgeName
            r57 = r8
            java.lang.String r8 = r0.bridgeName
            r58 = r8
            java.lang.String r8 = r0.bridgeName
            r59 = r8
            java.lang.String r8 = r0.bridgeName
            r60 = r8
            java.lang.String r8 = r0.bridgeName
            r61 = r8
            java.lang.String r8 = r0.bridgeName
            r62 = r8
            java.lang.String r8 = r0.bridgeName
            r63 = r8
            java.lang.String r8 = r0.bridgeName
            r64 = r8
            com.softworks.ytlite.DeviceProfile r8 = com.softworks.ytlite.DeviceProfile.INSTANCE
            r65 = r10
            android.content.Context r10 = r0.context
            r66 = r9
            long r8 = r8.hbOffset(r10)
            r10 = 5
            byte[] r10 = new byte[r10]
            r10 = {x05e2: FILL_ARRAY_DATA  , data: [101, -94, -87, -71, 33} // fill-array
            r67 = r8
            r8 = 8
            byte[] r8 = new byte[r8]
            r8 = {x05ea: FILL_ARRAY_DATA  , data: [3, -61, -59, -54, 68, -18, -119, 23} // fill-array
            java.lang.String r8 = com.softworks.ytlite.StringFog.decrypt(r10, r8)
            java.lang.String r9 = r0.bridgeName
            java.lang.String r10 = r0.bridgeName
            r54 = r10
            java.lang.String r10 = r0.bridgeName
            r69 = r10
            java.lang.String r10 = r0.bridgeName
            r70 = r10
            java.lang.String r10 = r0.bridgeName
            r71 = r10
            java.lang.String r10 = ");\n                                "
            java.lang.String r72 = ""
            if (r2 == 0) goto L1dd
        L1a5:
            r73 = r2
            java.lang.String r2 = r0.bridgeName
            r74 = r9
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r75 = r8
            java.lang.String r8 = "\n                        setTimeout(function(){\n                            try{\n                                vv.currentTime = Math.min((vv.duration||60), vv.currentTime+"
            java.lang.StringBuilder r8 = r9.append(r8)
            java.lang.StringBuilder r8 = r8.append(r5)
            java.lang.StringBuilder r8 = r8.append(r10)
            java.lang.StringBuilder r2 = r8.append(r2)
            java.lang.String r8 = ".log('skip +"
            java.lang.StringBuilder r2 = r2.append(r8)
            java.lang.StringBuilder r2 = r2.append(r5)
            java.lang.String r8 = "s');\n                            }catch(e){}\n                        }, 800 + Math.floor(Math.random()*2200));\n                        "
            java.lang.StringBuilder r2 = r2.append(r8)
            java.lang.String r2 = r2.toString()
            java.lang.String r2 = kotlin.text.StringsKt.trimIndent(r2)
            goto L1e5
        L1dd:
            r73 = r2
            r75 = r8
            r74 = r9
            r2 = r72
        L1e5:
            if (r3 == 0) goto L21c
        L1e8:
            java.lang.String r8 = r0.bridgeName
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r76 = r3
            java.lang.String r3 = "\n                        setTimeout(function(){\n                            try{\n                                vv.currentTime = Math.max(0, vv.currentTime-"
            java.lang.StringBuilder r3 = r9.append(r3)
            java.lang.StringBuilder r3 = r3.append(r6)
            java.lang.StringBuilder r3 = r3.append(r10)
            java.lang.StringBuilder r3 = r3.append(r8)
            java.lang.String r8 = ".log('back -"
            java.lang.StringBuilder r3 = r3.append(r8)
            java.lang.StringBuilder r3 = r3.append(r6)
            java.lang.String r8 = "s');\n                            }catch(e){}\n                        }, 2200 + Math.floor(Math.random()*2800));\n                        "
            java.lang.StringBuilder r3 = r3.append(r8)
            java.lang.String r3 = r3.toString()
            java.lang.String r3 = kotlin.text.StringsKt.trimIndent(r3)
            goto L220
        L21c:
            r76 = r3
            r3 = r72
        L220:
            if (r4 == 0) goto L25a
            java.lang.String r8 = r0.bridgeName
            java.lang.String r9 = r0.bridgeName
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r77 = r4
            java.lang.String r4 = "\n                        setTimeout(function(){\n                            try{\n                                vv.pause();\n                                "
            java.lang.StringBuilder r4 = r10.append(r4)
            java.lang.StringBuilder r4 = r4.append(r8)
            java.lang.String r8 = ".log('pause');\n                                setTimeout(function(){\n                                    vv.play().catch(function(){});\n                                    "
            java.lang.StringBuilder r4 = r4.append(r8)
            java.lang.StringBuilder r4 = r4.append(r9)
            java.lang.String r8 = ".log('resume');\n                                }, "
            java.lang.StringBuilder r4 = r4.append(r8)
            java.lang.StringBuilder r4 = r4.append(r7)
            java.lang.String r8 = ");\n                            }catch(e){}\n                        }, 1200 + Math.floor(Math.random()*2500));\n                        "
            java.lang.StringBuilder r4 = r4.append(r8)
            java.lang.String r4 = r4.toString()
            java.lang.String r72 = kotlin.text.StringsKt.trimIndent(r4)
            goto L25c
        L25a:
            r77 = r4
        L25c:
            r4 = r72
            java.lang.String r8 = r0.bridgeName
            java.lang.String r9 = r0.bridgeName
            java.lang.String r10 = r0.jsPrefix
            r72 = r5
            java.lang.String r5 = r0.bridgeName
            r78 = r6
            java.lang.String r6 = r0.bridgeName
            r79 = r7
            java.lang.String r7 = r0.bridgeName
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r80 = r7
            java.lang.String r7 = "\n            (function(){\n                // Guard: abort if another instance of this controller already ran.\n                if (window."
            java.lang.StringBuilder r0 = r0.append(r7)
            java.lang.StringBuilder r0 = r0.append(r11)
            java.lang.String r7 = "playerControllerActive) {\n                    "
            java.lang.StringBuilder r0 = r0.append(r7)
            java.lang.StringBuilder r0 = r0.append(r12)
            java.lang.String r7 = ".log('player controller already active – aborting duplicate');\n                    return;\n                }\n                window."
            java.lang.StringBuilder r0 = r0.append(r7)
            java.lang.StringBuilder r0 = r0.append(r13)
            java.lang.String r7 = "playerControllerActive = true;\n\n                var T = '"
            java.lang.StringBuilder r0 = r0.append(r7)
            java.lang.StringBuilder r0 = r0.append(r14)
            java.lang.String r7 = "';\n                var MAX_TRIES = 15;\n                var tries = 0;\n\n                // ── FIX (full-target watch): up-next pushState blocker ──────\n                // m.youtube pushes the NEXT recommended video with\n                // history.pushState while the target is still playing (observed:\n                // target URL gains &list=, then fully swaps to a new v= id). The\n                // old Kotlin guard saw that non-target /watch URL and ended the\n                // cycle instantly — the target never reached its 60–90 %.\n                // Patch history.pushState/replaceState: as long as the target\n                // play is not finished (__realPlayConfirmed false / watchMs timer\n                // still pending), any URL that isn't the target's own watch page\n                // is reverted to the target URL. Up-next can push all it wants —\n                // the address bar (and the engine's URL guards) stay on target.\n                var __upNextHijack = false;\n                try {\n                    (function(){\n                        if (window."
            java.lang.StringBuilder r0 = r0.append(r7)
            java.lang.StringBuilder r0 = r0.append(r15)
            java.lang.String r7 = "upNextPatched) return;\n                        window."
            java.lang.StringBuilder r0 = r0.append(r7)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "upNextPatched = true;\n                        var h = window.history;\n                        if (!h) return;\n                        function guard(newUrl){\n                            if (window."
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r53
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "realPlayConfirmed) return newUrl;\n                            var s = String(newUrl || '');\n                            if (s.indexOf('/watch') >= 0 && s.indexOf('v=' + T) < 0){\n                                "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r52
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".log('up-next push to non-target url blocked – staying on target ('+s.slice(0,80)+')');\n                                return 'https://m.youtube.com/watch?v=' + T;\n                            }\n                            return newUrl;\n                        }\n                        if (h.pushState){\n                            var __ps = h.pushState;\n                            h.pushState = function(st, t, u){ return __ps.call(this, st, t, guard(u)); };\n                        }\n                        if (h.replaceState){\n                            var __rs = h.replaceState;\n                            h.replaceState = function(st, t, u){ return __rs.call(this, st, t, guard(u)); };\n                        }\n                    })();\n                } catch(e){}\n\n                // ── FIX: kill every media element (up-next / ad / recommended\n                // video swap) so a non-target video can never keep playing.\n                function killAllVideos(){\n                    try {\n                        var vs = document.querySelectorAll('video');\n                        for (var i=0;i<vs.length;i++){\n                            try { vs[i].pause(); vs[i].removeAttribute('src'); vs[i].load(); } catch(e){}\n                        }\n                    } catch(e){}\n                }\n\n                function tryStart(){\n                    var v = document.querySelector('video');\n                    if (!v){\n                        tries++;\n                        if (tries < MAX_TRIES){\n                            "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r20
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".log('no video element, retry '+tries);\n                            setTimeout(tryStart, 900);\n                        } else {\n                            "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r21
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".log('video element never appeared – cycle done');\n                            "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r22
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".onPlayFinished();\n                        }\n                        return;\n                    }\n                    // #6 human pre-play pause: 400–900 ms \"reading the title /\n                    // looking at the thumbnail\" before touching play — mirrors\n                    // the load → read → tap cadence of a real user.\n                    setTimeout(function(){\n                        actuallyStart(v);\n                    }, 400 + Math.floor(Math.random()*500));\n                }\n\n                function actuallyStart(v){\n\n                    // Volume from the baked sound preference: ON → audible\n                    // 0.4–0.9 (user hears it), OFF → sub-audible whisper\n                    // 0.001–0.004 (never 0, so the media flags read \"audio\n                    // active, not muted\"). Never muted=true: muted videos are\n                    // excluded from view counting.\n                    v.volume = "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r23
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ";\n                    v.muted  = false;\n\n                    // ── #1 trusted play tap ─────────────────────────────────\n                    // v.play() is fine (media APIs are not interaction-gated),\n                    // but m.youtube sometimes requires a user gesture on the\n                    // player (autoplay-block / \"tap to resume\"). Deliver a\n                    // TRUSTED tap at the video's centre first — this both\n                    // unblocks the player and registers real input telemetry.\n                    // Falls back to programmatic play() if no video geometry.\n                    var vr = v.getBoundingClientRect();\n                    if (vr && vr.width > 0 && vr.height > 0){\n                        "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r24
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".nativeTap(\n                            vr.left + vr.width/2,\n                            vr.top + Math.min(vr.height/2, 60),\n                            60 + Math.floor(Math.random()*120)\n                        );\n                    }\n                    v.play().then(function(){\n                        "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r25
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".log('play() resolved (may be preroll ad) – awaiting real video evidence');\n                    }).catch(function(e){\n                        "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r26
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".log('play() rejected: '+e+' (awaiting real video evidence)');\n                    });\n\n                    // ── Ad-aware confirmation ────────────────────────────────\n                    // m.youtube swaps the <video> element for preroll ads\n                    // (observed: up to 60 s). A 60 s ad has duration > 40 s so a\n                    // pure-duration filter would CONFIRM THE AD as the real video\n                    // (that was the AVD≈1min bug). Instead the real target video\n                    // is identified by:\n                    //   • media URL markers — YouTube ad streams contain\n                    //     \"ait=ad\" / \"ad_\" / \"adbreak\" / \"adtype\"; the real\n                    //     video (googlevideo.com videoplayback) does NOT.\n                    //   • a 'playing' that follows an 'ended' within 5 s\n                    //     (ad→real transition).\n                    //   • playhead > 60 s (long real videos).\n                    // Only THAT video earns the ✅ toast + watch-cap. The cycle\n                    // is NEVER killed by element swaps — the preroll ad plays\n                    // out, then the real target video starts.\n                    var __pendingAfterEnd = false;\n                    var __lastAdSrc = '';\n\n                    function isAdElement(el){\n                        try {\n                            if (!el) return true;\n                            var src = (el.currentSrc || el.src || '') || '';\n                            if (src){\n                                if (src.indexOf('ait=ad') >= 0 ||\n                                    src.indexOf('adbreak') >= 0 ||\n                                    src.indexOf('/ad_') >= 0 ||\n                                    src.indexOf('adtype') >= 0 ||\n                                    src.indexOf('ad_') >= 0 ||\n                                    src.indexOf('doubleclick') >= 0 ||\n                                    src.indexOf('googleads') >= 0 ||\n                                    src.indexOf('googlesyndication') >= 0){\n                                    __lastAdSrc = src;\n                                    return true;\n                                }\n                                // ── FIX (play-not-counted bug): blob: is the REAL\n                                // video on m.youtube (Media Source Extensions). The\n                                // OLD fallback treated ANY non-googlevideo src as an\n                                // ad, so a blob: target stream was NEVER recognised\n                                // as the real video → the video played (user heard\n                                // it) but the engine logged \"no real play\" → FAIL.\n                                // blob: / googlevideo videoplayback / unknown are\n                                // all the REAL video unless they carry an ad marker.\n                                return false;\n                            }\n                            // No src yet → unknown. Old code said \"ad until proven\",\n                            // which also reset the playhead watchdog for a real\n                            // video whose src hadn't loaded. Non-ad: the target-URL\n                            // guard + playhead advance still gate confirmation.\n                            return false;\n                        } catch(e){ return false; }\n                    }\n\n                    document.addEventListener('playing', function(e){\n                        try {\n                            var el = e.target;\n                            if (el && el.tagName === 'VIDEO'){\n                                // ── FIX: hard target-URL guard. The `playing`\n                                // event fires for ANY video element — including\n                                // a preroll ad swap, a recommended-video swap,\n                                // or m.youtube's up-next transition. If the page\n                                // URL no longer points at the target video, this\n                                // is NOT the target play: kill it before it can\n                                // count (this was the \"another video is playing\"\n                                // bug — an ad or up-next video got confirmed as\n                                // the real play).\n                                var h = location.href || '';\n                                if (h.indexOf('/watch') >= 0 && h.indexOf('v=' + T) < 0){\n                                    "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r27
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".log('playing: non-target watch url '+h+' – killing');\n                                    killAllVideos();\n                                    return;\n                                }\n                                // Re-apply the baked sound preference: the\n                                // swapped-in element resets volume/muted.\n                                // OFF → whisper 0.001–0.004.\n                                el.volume = "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r28
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ";\n                                el.muted  = false;\n                                if (isAdElement(el)){\n                                    "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r29
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".log('playing: preroll ad (src marker) – ignoring');\n                                    return;\n                                }\n                                if (__pendingAfterEnd){\n                                    // A real (non-ad) video started right after an\n                                    // 'ended' → that was the ad, THIS is the target.\n                                    __pendingAfterEnd = false;\n                                    confirmReal(el);\n                                } else {\n                                    maybeConfirmReal(el);\n                                }\n                            }\n                        } catch(err){}\n                    }, true);\n                    // ── FIX (Bug 2): playhead-advance confirm ──────────────\n                    // m.youtube swaps the SAME <video> element from ad → real\n                    // WITHOUT a second 'playing' event (observed 13:17:35 ad\n                    // played ~54s, ended at 13:18:29, real video started on the\n                    // same element silently). The old code waited for a 'playing'\n                    // after 'ended' that never came → __pendingAfterEnd stayed\n                    // true → \"ended with no playback evidence\" → cycle FAIL.\n                    // Now: if the page is still the target AND the playhead keeps\n                    // advancing (≥3 consecutive ticks), the real video IS\n                    // playing — confirm regardless of which element it is.\n                    var __phState = null;   // {el, lastT, count}\n                    document.addEventListener('timeupdate', function(){\n                        try {\n                            if (window."
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r30
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "realPlayConfirmed) return;\n                            var cv = document.querySelector('video');\n                            if (!cv) return;\n                            var h = location.href || '';\n                            if (h.indexOf('/watch') >= 0 && h.indexOf('v=' + T) < 0){\n                                "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r31
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".log('timeupdate: non-target watch url '+h+' – killing');\n                                killAllVideos();\n                                return;\n                            }\n                            if ((cv.currentTime || 0) > 60) { confirmReal(cv); return; }\n                            if (isAdElement(cv)) { __phState = null; return; }\n                            var at = cv.currentTime || 0;\n                            if (__phState && __phState.el === cv && at > __phState.lastT + 0.2){\n                                __phState.lastT = at;\n                                __phState.count++;\n                                if (__phState.count >= 3){\n                                    "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r32
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".log('playhead advancing on real target (t='+Math.round(at)+'s) – confirming (Bug 2 fix)');\n                                    confirmReal(cv);\n                                    return;\n                                }\n                            } else if (at > 0.5){\n                                __phState = {el: cv, lastT: at, count: 1};\n                            }\n                        } catch(err){}\n                    }, true);\n                    // 'ended' → ad boundary OR real end. Open a short window:\n                    // a new real 'playing' inside it means the target followed\n                    // the ad; if the ended element was already a real-length\n                    // video (d > 40 AND not an ad marker), it ended naturally.\n                    // Never kill on 'ended'.\n                    document.addEventListener('ended', function(){\n                        if (window."
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r33
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "realPlayConfirmed) return;\n                        var cv = document.querySelector('video');\n                        var d = cv ? cv.duration : NaN;\n                        // ── FIX: URL guard on 'ended' too. If YouTube moved to a\n                        // non-target watch page (up-next), never confirm it.\n                        var h = location.href || '';\n                        if (h.indexOf('/watch') >= 0 && h.indexOf('v=' + T) < 0){\n                            "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r34
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".log('ended: non-target watch url '+h+' – killing');\n                            killAllVideos();\n                            return;\n                        }\n                        if (cv && !isAdElement(cv) && d && isFinite(d) && d > 40){\n                            // Real-length video finished before confirmation\n                            // (duration arrived late) — it was fully watched.\n                            "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r35
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".log('ended on real-length video – finishing cycle');\n                            confirmReal(cv);\n                            return;\n                        }\n                        "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r36
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".log('ended (likely preroll ad or short video) – waiting for real video');\n                        __pendingAfterEnd = true;\n                        var __endedEl = cv;\n                        setTimeout(function(){\n                            if (window."
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r37
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "realPlayConfirmed) return;\n                            __pendingAfterEnd = false;\n                            // ── FIX (Bug 2): ad→real same-element transition ──\n                            // 5 s after an ad 'ended', the SAME <video> element\n                            // may already be playing the REAL target (no new\n                            // 'playing' event). If it is non-ad and its playhead\n                            // has advanced, the real video started — confirm now\n                            // instead of declaring \"no playback evidence\".\n                            var __e = document.querySelector('video');\n                            if (__e && !isAdElement(__e) && (__e.currentTime || 0) > 3){\n                                "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r38
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".log('no follow-up video but playhead advanced on real element – confirming (Bug 2 fix)');\n                                confirmReal(__e);\n                                return;\n                            }\n                            // No second video started within 5 s → the ended\n                            // element WAS the real (short) video, already fully\n                            // watched. Confirm so the cycle counts + ends.\n                            if (__endedEl && !isAdElement(__endedEl) && (__endedEl.currentTime || 0) > 3){\n                                "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r39
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".log('no follow-up video – ended element was the real short video');\n                                confirmReal(__endedEl);\n                            } else {\n                                "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r40
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".log('ended with no playback evidence – fallback timer decides');\n                            }\n                        }, 5000);\n                    }, true);\n\n                    function maybeConfirmReal(cv){\n                        if (window."
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "realPlayConfirmed) return;\n                        if (!cv) return;\n                        if (isAdElement(cv)){\n                            "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r42
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".log('element looks like preroll ad – waiting for real video');\n                            return;\n                        }\n                        var d = cv.duration;\n                        var at = cv.currentTime || 0;\n                        if ((d && isFinite(d) && d > 40) || at > 60){\n                            confirmReal(cv);\n                        } else if (Math.abs(Math.round(at) - (window."
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r43
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "lastAdLogT || 0)) >= 5){\n                            window."
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r44
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "lastAdLogT = Math.round(at);\n                            "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r45
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".log('real element pending (dur='+\n                                (d && isFinite(d) ? Math.round(d) : '?')+'s, t='+Math.round(at)+'s) – waiting for evidence');\n                        }\n                    }\n\n                    function confirmReal(cv){\n                        if (window."
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r46
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "realPlayConfirmed) return;\n                        window."
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r47
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "realPlayConfirmed = true;\n                        "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r48
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".onPlayStarted();   // ✅ fires ONLY for real content\n                        scheduleHumanActions();\n                        // ── Watch fraction: duration-aware organic mix (Tip 1) ──\n                        // Organic completion INVERTS with video length: a 3-min\n                        // clip is watched nearly to the end, an hour-long video\n                        // rarely past two-thirds. Short (<5 min) and long\n                        // (≥25 min) videos roll their own bands so the completion\n                        // always reads like the video's length dictated it. MEDIUM\n                        // videos keep the organic three-band mix (aggregate ~67 %).\n                        var watchMs;\n                        var d = cv ? cv.duration : NaN;\n                        var at = cv ? (cv.currentTime || 0) : 0;\n                        var __fr = Math.random() * 100;\n                        var fraction;\n                        if (d && isFinite(d) && d > 0 && d <= 300){\n                            fraction = 0.65 +\n                                Math.random() * (0.9 - 0.65);\n                        } else if (d && isFinite(d) && d >= 1500){\n                            fraction = 0.35 +\n                                Math.random() * (0.65 - 0.35);\n                        } else if (__fr < 40){\n                            fraction = 0.25 +\n                                Math.random() * (0.45 - 0.25);\n                        } else if (__fr < (40 + 35)){\n                            fraction = 0.5 +\n                                Math.random() * (0.62 - 0.5);\n                        } else {\n                            fraction = 0.75 +\n                                Math.random() * (0.95 - 0.75);\n                        }\n                        // ── FIX (full-target watch): every play's watch PLAN is\n                        // logged in full — duration, position, fraction, computed\n                        // watchMs. A mismatch between the log's \"60–90 % complete\"\n                        // and the actual video runtime is then visible line-by-line\n                        // (e.g. dur=480 at=3 fraction=0.67 → watchMs=318910, and a\n                        // later PLAY FINISHED at t=59s instantly shows something\n                        // cut it short).\n                        if (d && isFinite(d)){\n                            var remaining = Math.max(0, d - at);\n                            // ── Tip 6 (2026-12-13): +0–4000 ms natural jitter.\n                            // A millisecond-exact timer end is a bot clock: same\n                            // fraction plays ended at near-identical ms. Real users\n                            // stop at random points, so the end is nudged late by\n                            // 0–4 s — no two plays finish on the same ms.\n                            watchMs = Math.floor(remaining * fraction * 1000) +\n                                Math.floor(Math.random() * 4000);\n                            "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r49
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".log('WATCH PLAN: dur='+Math.round(d)+'s at='+Math.round(at)+'s '+\n                                'remaining='+Math.round(remaining)+'s fraction='+(fraction*100).toFixed(0)+\n                                '% watchMs='+watchMs+'ms ('+(watchMs/1000).toFixed(1)+'s of '+Math.round(d)+'s)');\n                            "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r50
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".log('REAL play confirmed – dur='+Math.round(d)+\n                                's at='+Math.round(at)+'s fraction='+(fraction*100).toFixed(0)+\n                                '% watchMs='+watchMs);\n                        } else {\n                            watchMs = "
            java.lang.StringBuilder r0 = r0.append(r1)
            r11 = r18
            java.lang.StringBuilder r0 = r0.append(r11)
            java.lang.String r1 = ";\n                            "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r51
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".log('REAL play confirmed (live/unknown duration) – fallback watchMs='+watchMs);\n                        }\n                        // Repeat session (same device, same video, inside the\n                        // fresh-view window): cap the watch at 45–90s so it reads\n                        // as a quick organic revisit, never a full re-watch.\n                        "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r66
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "\n\n                        // ── Watch-END variance (Tip 3 + Tip 5) ──────────────────\n                        // Real users rarely stop exactly at the timer boundary.\n                        // Before firing onPlayFinished, roll a per-play exit style:\n                        //   35 % → small scroll + play/pause a few seconds before end\n                        //   10 % → overrun the timer by 3–8 s (lingering)\n                        //   25 % → let the video run to natural 'ended' (full view)\n                        //   10 % → rewind 3–8 s and replay the tail\n                        //    8 % → like the video (real engagement)\n                        //   12 % → navigate back to results/home right after finish\n                        // The base watch still ends on the 60–90 % boundary; the\n                        // exit just makes the END look human too.\n                        var __style = Math.random() * 100;\n                        var __end = function(){\n                            if (window."
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r65
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "realPlayFinished) return;\n                            window."
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r55
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "realPlayFinished = true;\n                            if (8 > 0 && __style < 8){\n                                try {\n                                    var like = document.querySelector('button[aria-label*=\"ike this video\"], ytd-like-button-renderer button');\n                                    if (like) { like.click(); "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r56
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".log('like tapped (rare engagement)'); }\n                                } catch(e){}\n                            }\n                            if (12 > 0 && __style >= 8 &&\n                                __style < (8 + 12)){\n                                try { history.back(); "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r57
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".log('navigate back after finish (organic exit)'); } catch(e){}\n                            }\n                            "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r58
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".onPlayFinished();\n                        };\n                        // Pre-end fidget (~35 %): scroll + pause/resume 2–5 s early.\n                        if (35 > 0 &&\n                            __style >= (8 + 12) &&\n                            __style < (8 + 12 + 35) &&\n                            watchMs > 6000){\n                            setTimeout(function(){\n                                try {\n                                    window.scrollBy(0, 150 + Math.floor(Math.random()*150));\n                                    var __e = document.querySelector('video');\n                                    if (__e && !__e.paused){ __e.pause(); setTimeout(function(){ __e.play().catch(function(){}); }, 1200 + Math.floor(Math.random()*1800)); }\n                                    "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r59
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".log('end-fidget scroll+pause before finish');\n                                } catch(e){}\n                                setTimeout(__end, 2000 + Math.floor(Math.random()*3000));\n                            }, Math.max(0, watchMs - 6000));\n                        } else if (10 > 0 &&\n                            __style >= (8 + 12 + 35) &&\n                            __style < (8 + 12 + 35 + 10)){\n                            setTimeout(function(){\n                                "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r60
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".log('overrun finish (lingered past the cap)');\n                                __end();\n                            }, watchMs + 3000 +\n                                Math.floor(Math.random() * (8000 - 3000)));\n                        } else if (25 > 0 &&\n                            __style >= (8 + 12 + 35 + 10) &&\n                            __style < (8 + 12 + 35 + 10 + 25)){\n                            setTimeout(function(){\n                                try {\n                                    var __e = document.querySelector('video');\n                                    if (__e && !__e.paused){\n                                        __e.addEventListener('ended', function(){\n                                            "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r61
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".log('natural full completion (video ended on its own)');\n                                            __end();\n                                        }, true);\n                                    }\n                                } catch(e){}\n                                // Safety: if 'ended' never fires, end at the cap anyway.\n                                setTimeout(__end, watchMs + 15000);\n                            }, watchMs);\n                        } else if (10 > 0 &&\n                            __style >= (8 + 12 + 35 + 10 + 25) &&\n                            __style < (8 + 12 + 35 + 10 + 25 + 10)){\n                            // ── Tip 5: end-rewind ─────────────────────────────\n                            // A real user occasionally scrubs back a few seconds\n                            // to rewatch a moment before finishing. Seek 3–8 s\n                            // back, let it replay the tail, THEN finish — the\n                            // playhead going backwards near the end is a genuine\n                            // \"human rewatching\" signal.\n                            setTimeout(function(){\n                                try {\n                                    var __e = document.querySelector('video');\n                                    if (__e && !__e.paused){\n                                        __e.currentTime = Math.max(0, __e.currentTime - (3000/1000) -\n                                            Math.floor(Math.random() * (8000 - 3000)/1000));\n                                        "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r62
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".log('end-rewind: scrubbed back and replaying the tail');\n                                    }\n                                } catch(e){}\n                                setTimeout(__end, 2500 + Math.floor(Math.random()*2500));\n                            }, watchMs - 3000);\n                        } else {\n                            setTimeout(__end, watchMs);\n                        }\n                    }\n\n                    // ── #11 Ad-skip automation ──────────────────────────────\n                    // The instant YouTube shows a \"Skip ad\" button (preroll),\n                    // tap it — a real user skipping an unskippable wait taps\n                    // the moment it appears. Watched via MutationObserver +\n                    // polling: the button can be re-added after element swaps.\n                    function clickSkipButton(){\n                        try {\n                            var btns = document.querySelectorAll('button');\n                            for (var i=0;i<btns.length;i++){\n                                var b = btns[i];\n                                var txt = (b.textContent || '').trim();\n                                var aria = (b.getAttribute('aria-label') || '');\n                                if (/skip\\s*ad/i.test(txt) || /skip\\s*ad/i.test(aria)){\n                                    if (!b.__skipClicked){\n                                        b.__skipClicked = true;\n                                        try { b.click(); } catch(e){}\n                                        "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r63
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".log('ad skip button tapped');\n                                    }\n                                    return;\n                                }\n                            }\n                        } catch(e){}\n                    }\n                    document.addEventListener('click', function(){\n                        // small delay lets the next ad's button mount\n                        setTimeout(clickSkipButton, 400);\n                    }, true);\n                    // ── Tip 12 (2026-12-13): ad-skip polling was a FIXED\n                    // setInterval(clickSkipButton, 1200) — identical 1.2 s cadence\n                    // on every device = ad-telemetry clockwork. Now it's a\n                    // recursive setTimeout with a fresh 0.8–2.3 s random gap each\n                    // poll, so no two skips share a cadence.\n                    (function pollSkip(){\n                        try { clickSkipButton(); } catch(e){}\n                        setTimeout(pollSkip, 800 + Math.floor(Math.random()*1500));\n                    })();\n                    setTimeout(clickSkipButton, 1500);\n\n                    // Heartbeat from whichever element is currently playing,\n                    // with randomised 8–13 s interval (#6 + Tip 8) so the server\n                    // never sees a perfect 10 s clockwork ping pattern. The\n                    // interval is drawn fresh from Config.HEARTBEAT_MIN/MAX_MS\n                    // per ping.\n                    // ── Tip 11 (2026-12-13): ~5% of pings are DROPPED (a short\n                    // 3–5 s gap). Real devices occasionally skip a beat (renderer\n                    // lag, focus flicker); a zero-miss perfect ping train is the\n                    // machine signature this break removes.\n                    // ── Tip 2 (2026-12-13): per-device heartbeat sub-window. The\n                    // fleet-wide 8–13 s uniform band is split per install (+0–\n                    // 1500 ms stable offset), so device A pings 9–11.5 s and\n                    // device B 10.5–13 s — no two devices share one histogram.\n                    (function hb(){\n                        try {\n                            if (Math.random() < 0.05){\n                                setTimeout(hb, 3000 + Math.floor(Math.random()*2000));\n                                return;\n                            }\n                            var cv = document.querySelector('video');\n                            "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r64
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".heartbeat(cv ? cv.paused : true, cv ? (cv.currentTime||0) : 0);\n                        } catch(err){}\n                        setTimeout(hb, 8000 + "
            java.lang.StringBuilder r0 = r0.append(r1)
            r13 = r67
            java.lang.StringBuilder r0 = r0.append(r13)
            java.lang.String r1 = " + Math.floor(Math.random()*(13000 - 8000)));\n                    })();\n\n                    // Human player actions — only after REAL play confirmed,\n                    // against the CURRENT (real) video element, so the\n                    // preroll ad is never paused/seeks by our scripts.\n                    function scheduleHumanActions(){\n                        var vv = document.querySelector('video');\n                        if (!vv) return;\n                        // ── #3 Watch-page engagement ─────────────────────────\n                        // A real watcher scrolls down the watch page (comments\n                        // become visible) and often hovers the like button.\n                        // Fresh sessions (~70 %): 1–2 scrolls + like-hover 5–20 s in.\n                        // REPEAT sessions: light — one small scroll only, no\n                        // like-hover (a 45–90 s revisit doesn't deep-dive).\n                        var isRepeat = "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r75
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ";\n                        if (isRepeat){\n                            setTimeout(function(){\n                                try {\n                                    window.scrollBy(0, 120 + Math.floor(Math.random()*180));\n                                    "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r74
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".log('repeat watch-page scroll');\n                                }catch(e){}\n                            }, 3000 + Math.floor(Math.random()*2000));\n                        } else if (Math.random() < 0.60){\n                            setTimeout(function(){\n                                try {\n                                    window.scrollBy(0, 200 + Math.floor(Math.random()*300));\n                                    "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r54
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".log('watch-page scroll 1');\n                                    if (Math.random() < 0.5){\n                                        setTimeout(function(){\n                                            try {\n                                                window.scrollBy(0, 250 + Math.floor(Math.random()*300));\n                                                "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r69
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".log('watch-page scroll 2');\n                                            }catch(e){}\n                                        }, 4000 + Math.floor(Math.random()*4000));\n                                    }\n                                    // like-button: real tap ~5 % of the time\n                                    // (rare engagement = ranking signal), hover\n                                    // otherwise. A device that likes every video\n                                    // it watches is an obvious bot.\n                                    // ── Tip 20 (2026-12-13): tap kept rare at ~4 %,\n                                    // scroll rate eased 70 % → 60 % — engagement\n                                    // exists but never looks uniform across the fleet.\n                                    setTimeout(function(){\n                                        try {\n                                            var like = document.querySelector('button[aria-label*=\"ike this video\"], ytd-like-button-renderer button, button[aria-pressed*=\"false\"][aria-label*=\"ike\"]');\n                                            if (like) {\n                                                if (Math.random() < 0.04){\n                                                    like.click();\n                                                    "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r70
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".log('like tapped (rare, organic)');\n                                                } else {\n                                                    like.focus();\n                                                    "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r71
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".log('like hover');\n                                                }\n                                            }\n                                        }catch(e){}\n                                    }, 2000 + Math.floor(Math.random()*3000));\n                                }catch(e){}\n                            }, 5000 + Math.floor(Math.random()*15000));\n                        }\n                        "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r1 = "\n\n                        "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r4)
            java.lang.String r1 = "\n\n                        \n                        // ── Long spontaneous pause (#5) ────────────────────────\n                        // ~35 % of sessions: one 5–15 s natural pause (real\n                        // user glancing at notifications). Breaks the\n                        // clockwork \"play without interruption\" pattern.\n                        if (Math.random() < 0.35){\n                            var __longPauseAt = 6000 + Math.floor(Math.random()*9000);\n                            setTimeout(function(){\n                                try{\n                                    var __cv = document.querySelector('video');\n                                    if (__cv && !__cv.paused){\n                                        __cv.pause();\n                                        "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r8)
            java.lang.String r1 = ".log('long pause start');\n                                        var __lp = 5000 + Math.floor(Math.random()*10000);\n                                        setTimeout(function(){\n                                            try{\n                                                __cv.play().catch(function(){});\n                                                "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r9)
            java.lang.String r1 = ".log('long pause resume');\n                                            }catch(e){}\n                                        }, __lp);\n                                    }\n                                }catch(e){}\n                            }, __longPauseAt);\n                        }\n                    }\n\n                    // Hard safety rail: if NO real play was ever confirmed\n                    // (e.g. no video played, only the preroll ad stalled),\n                    // end the cycle after the profile fallback window instead\n                    // of hanging forever. Once the real video confirms, the\n                    // watch-cap timer below drives the end and this is ignored.\n                    setTimeout(function(){\n                        if (!window."
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r10)
            java.lang.String r1 = "realPlayConfirmed){\n                            "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r1 = ".log('no real play confirmed within fallback – ending cycle');\n                            "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r6)
            java.lang.String r1 = ".onPlayFinished();\n                        }\n                    }, "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r11)
            java.lang.String r1 = ");\n\n                    "
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r80
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".log('player controller ready');\n                }\n\n                setTimeout(tryStart, 900);\n            })();\n        "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = kotlin.text.StringsKt.trimIndent(r0)
            r1 = r81
            android.os.Handler r2 = r1.mainHandler
            com.softworks.ytlite.VideoEngine$$ExternalSyntheticLambda0 r3 = new com.softworks.ytlite.VideoEngine$$ExternalSyntheticLambda0
            r3.<init>(r1, r0)
            int r4 = r81.jitter()
            int r4 = r4 + 900
            long r4 = (long) r4
            r2.postDelayed(r3, r4)
            return
    }

    private static final void injectPlayerController$lambda$53(com.softworks.ytlite.VideoEngine r3, java.lang.String r4) {
            r0 = 6
            byte[] r0 = new byte[r0]
            r0 = {x002a: FILL_ARRAY_DATA  , data: [-60, -25, 127, -59, -31, -123} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0032: FILL_ARRAY_DATA  , data: [-80, -113, 22, -74, -59, -75, 106, 54} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r0 = 3
            byte[] r0 = new byte[r0]
            r0 = {x003a: FILL_ARRAY_DATA  , data: [7, 124, 109} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x0040: FILL_ARRAY_DATA  , data: [35, 22, 30, 62, -21, 113, 126, 30} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r3.evaluate(r4)
            return
    }

    private final void injectResultClicker() {
            r33 = this;
            r0 = r33
            java.lang.String r1 = r33.targetId()
            boolean r2 = r0.organicMiss
            boolean r3 = r0.browseMode
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r5 = r4
            r6 = 0
            r7 = 1
            byte[] r8 = new byte[r7]
            r9 = 76
            r10 = 0
            r8[r10] = r9
            r9 = 8
            byte[] r11 = new byte[r9]
            r11 = {x0282: FILL_ARRAY_DATA  , data: [55, 85, -11, 3, 31, -50, 65, 78} // fill-array
            java.lang.String r8 = com.softworks.ytlite.StringFog.decrypt(r8, r11)
            r5.append(r8)
            java.util.HashSet<java.lang.String> r8 = r0.browseSeenVideos
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.List r8 = kotlin.collections.CollectionsKt.toList(r8)
            r11 = 0
            int r12 = r8.size()
        L34:
            if (r11 >= r12) goto L7c
            if (r11 <= 0) goto L4a
            byte[] r13 = new byte[r7]
            r14 = 101(0x65, float:1.42E-43)
            r13[r10] = r14
            byte[] r14 = new byte[r9]
            r14 = {x028a: FILL_ARRAY_DATA  , data: [73, -125, 18, 77, -4, 94, 20, 39} // fill-array
            java.lang.String r13 = com.softworks.ytlite.StringFog.decrypt(r13, r14)
            r5.append(r13)
        L4a:
            byte[] r13 = new byte[r7]
            r14 = 73
            r13[r10] = r14
            byte[] r14 = new byte[r9]
            r14 = {x0292: FILL_ARRAY_DATA  , data: [107, 78, -10, -95, 43, -26, 104, 29} // fill-array
            java.lang.String r13 = com.softworks.ytlite.StringFog.decrypt(r13, r14)
            java.lang.StringBuilder r13 = r5.append(r13)
            java.lang.Object r14 = r8.get(r11)
            java.lang.String r14 = (java.lang.String) r14
            java.lang.StringBuilder r13 = r13.append(r14)
            r14 = 6
            byte[] r14 = new byte[r14]
            r14 = {x029a: FILL_ARRAY_DATA  , data: [-43, -97, 59, 115, -15, 112} // fill-array
            byte[] r15 = new byte[r9]
            r15 = {x02a2: FILL_ARRAY_DATA  , data: [-9, -91, 79, 1, -124, 21, 12, -114} // fill-array
            java.lang.String r14 = com.softworks.ytlite.StringFog.decrypt(r14, r15)
            r13.append(r14)
            int r11 = r11 + 1
            goto L34
        L7c:
            byte[] r7 = new byte[r7]
            r11 = -105(0xffffffffffffff97, float:NaN)
            r7[r10] = r11
            byte[] r10 = new byte[r9]
            r10 = {x02aa: FILL_ARRAY_DATA  , data: [-22, 24, -107, 96, -11, -128, 127, -9} // fill-array
            java.lang.String r7 = com.softworks.ytlite.StringFog.decrypt(r7, r10)
            r5.append(r7)
            java.lang.String r4 = r4.toString()
            r5 = 13
            byte[] r5 = new byte[r5]
            r5 = {x02b2: FILL_ARRAY_DATA  , data: [-118, -44, 11, -51, 34, -50, -108, 63, -42, -107, 118, -105, 121} // fill-array
            byte[] r6 = new byte[r9]
            r6 = {x02be: FILL_ARRAY_DATA  , data: [-2, -69, 88, -71, 80, -89, -6, 88} // fill-array
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r5, r6)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            java.lang.String r5 = r0.jsPrefix
            java.lang.String r6 = r0.bridgeName
            java.lang.String r7 = r0.jsPrefix
            java.lang.String r8 = r0.bridgeName
            java.lang.String r9 = r0.bridgeName
            java.lang.String r10 = r0.bridgeName
            java.lang.String r11 = r0.bridgeName
            java.lang.String r12 = r0.bridgeName
            java.lang.String r13 = r0.bridgeName
            java.lang.String r14 = r0.bridgeName
            java.lang.String r15 = r0.bridgeName
            r16 = r15
            java.lang.String r15 = r0.bridgeName
            r17 = r15
            java.lang.String r15 = r0.bridgeName
            r18 = r15
            java.lang.String r15 = r0.bridgeName
            r19 = r15
            java.lang.String r15 = r0.bridgeName
            r20 = r15
            java.lang.String r15 = r0.bridgeName
            r21 = r15
            java.lang.String r15 = r0.bridgeName
            r22 = r15
            java.lang.String r15 = r0.bridgeName
            r23 = r15
            java.lang.String r15 = r0.bridgeName
            r24 = r15
            java.lang.String r15 = r0.bridgeName
            r25 = r15
            java.lang.String r15 = r0.bridgeName
            r26 = r15
            java.lang.String r15 = r0.bridgeName
            r27 = r15
            java.lang.String r15 = r0.bridgeName
            r28 = r15
            java.lang.String r15 = r0.bridgeName
            r29 = r15
            java.lang.String r15 = r0.bridgeName
            r30 = r15
            java.lang.String r15 = r0.bridgeName
            r31 = r15
            java.lang.String r15 = r0.bridgeName
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r32 = r15
            java.lang.String r15 = "\n            (function(){\n                try {\n                    // ── FIX (Bug 4): per-document clicker sentry ───────────\n                    // Two parallel injections (from the Bug-1 double typing /\n                    // double submit) used to spawn two findAndClick loops that\n                    // BOTH found the target and dispatched two nativeTaps\n                    // (logs: \"found target at result #3\" + \"#1\" at 13:17:28,\n                    // two taps at 13:17:31). Only the FIRST clicker on a\n                    // document may act; later ones log + exit immediately.\n                    if (window."
            java.lang.StringBuilder r0 = r0.append(r15)
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r5 = "resultClickerArmed) {\n                        "
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.StringBuilder r0 = r0.append(r6)
            java.lang.String r5 = ".log('result clicker already armed on this document – skipping duplicate (Bug 4 fix)');\n                        return;\n                    }\n                    window."
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.StringBuilder r0 = r0.append(r7)
            java.lang.String r5 = "resultClickerArmed = true;\n                    var target = '"
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r5 = "';\n                    var miss = "
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r5 = ";\n                    var BROWSE = "
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r5 = ";\n                    var step = 0;\n                    var found = false;\n                    var clicked = false;\n                    // Fix D: video ids already opened by the browse loop this run.\n                    // The random pool excludes them so no round re-opens the same\n                    // video (log evidence: aM2lx80WJOc / tD8iQ5H7pdM repeated 4×).\n                    var SEEN_VIDS = "
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.StringBuilder r0 = r0.append(r4)
            java.lang.String r5 = ";\n                    // Result cap: top 20–50 results (scroll \"the whole first\n                    // page\" like a human), then if the target wasn't there the\n                    // Kotlin side retries with the NEXT keyword. One search,\n                    // one pass, one click — no double searches.\n                    var maxResults = 20 + Math.floor(Math.random() * 31);\n\n                    function resultLinks(){\n                        var links = document.querySelectorAll('a[href*=\"watch\"]');\n                        var seen = {};\n                        var out = [];\n                        for (var i=0;i<links.length;i++){\n                            var href = links[i].getAttribute('href')||'';\n                            var v = href.split('v=')[1];\n                            if (v) v = v.split('&')[0];\n                            if (v && !seen[v]){ seen[v] = true; out.push(links[i]); }\n                        }\n                        return out;\n                    }\n\n                    // BROWSE mode: the point of this search is NOT to land the\n                    // target — it's to open ONE random long-form video, watch\n                    // 5–15 s, and scan ITS related sidebar for the target. So\n                    // pick a random non-shorts result (never a Shorts URL) and\n                    // tap it with the trusted-tap pipeline.\n                    function isVisible(el){\n                        var r = el.getBoundingClientRect();\n                        return r && r.width > 2 && r.height > 2 &&\n                               r.bottom > 0 && r.top < (window.innerHeight || 640) &&\n                               r.right > 0 && r.left < (window.innerWidth || 360);\n                    }\n                    function safeTap(el, cb){\n                        var r = el.getBoundingClientRect();\n                        if (r && r.width > 0 && r.height > 0){\n                            // clamp so the tap never lands outside the viewport\n                            var cx = Math.min(Math.max(r.left + r.width/2, 5), 355);\n                            var cy = Math.min(Math.max(r.top + r.height/2, 5), 635);\n                            // ── Tip 22/24 (2026-12-13): humanized tap timing.\n                            // durMs widened 60–360 ms (real finger presses vary,\n                            // never one fixed band), and ~10 % of taps are a real\n                            // double-tap (two quick DOWN/UP ~100 ms apart — mobile\n                            // users double-tap to wake/refresh). ~12 % of taps first\n                            // land 4–10 px OFF the tile then settle on it (finger\n                            // settling) — still trusted, but not a perfect centre-\n                            // pixel hit every time.\n                            var dur = 60 + Math.floor(Math.random()*300);\n                            "
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.StringBuilder r0 = r0.append(r8)
            java.lang.String r5 = ".nativeTap(cx, cy, dur);\n                            if (Math.random() < 0.12){\n                                setTimeout(function(){\n                                    "
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.StringBuilder r0 = r0.append(r9)
            java.lang.String r5 = ".nativeTap(cx + (Math.random()*10-5), cy + (Math.random()*10-5), 60 + Math.floor(Math.random()*200));\n                                }, 40 + Math.floor(Math.random()*80));\n                            }\n                            if (Math.random() < 0.10){\n                                setTimeout(function(){\n                                    "
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.StringBuilder r0 = r0.append(r10)
            java.lang.String r5 = ".nativeTap(cx, cy, 70 + Math.floor(Math.random()*150));\n                                }, 100 + Math.floor(Math.random()*120));\n                            }\n                        } else {\n                            try { el.click(); } catch(e){}\n                        }\n                        if (cb) setTimeout(cb, 300 + Math.floor(Math.random()*300));\n                    }\n                    function browseClickRandom(tries){\n                        tries = tries || 0;\n                        var links = resultLinks();\n                        var pool = [];\n                        for (var i=0;i<links.length;i++){\n                            var h = links[i].getAttribute('href')||'';\n                            if (/shorts/.test(h)) continue;\n                            // Browse rounds: the target NEVER comes from search\n                            // results — it only enters via the related sidebar\n                            // scan. Exclude it so the random pool can't pick it\n                            // (that would skip the co-watch signal entirely).\n                            if (h.indexOf(target) >= 0) continue;\n                            // ── Fix D: same-video-repeat guard ──────────────\n                            // Each keyword family returns the SAME top results, so\n                            // a visible-first pick kept re-tapping the same #1\n                            // video across rounds (logs: aM2lx80WJOc ×4, tD8iQ5H7pdM\n                            // ×4). Track every video id already opened this run\n                            // and exclude it from the pool — no round re-opens the\n                            // same video twice. A pool with only seen videos falls\n                            // through to the search fallback instead of looping.\n                            var v = h.split('v=')[1];\n                            if (v) v = v.split('&')[0];\n                            if (v && SEEN_VIDS[v]) continue;\n                            pool.push(links[i]);\n                        }\n                        // ── FIX (Fix A): SPA render retry ──────────────────\n                        // The results page's tiles can take 3–8 s to mount after\n                        // the /results URL arrives (first_paint errors in logcat\n                        // prove it). Checking once at ~3.3 s found ZERO links and\n                        // threw away the round even though the page was fine —\n                        // that was the round 2–3 \"no result links\" bug. Now: if\n                        // the page has no result links YET, wait 2–3 s and re-scan\n                        // (up to 3 retries). Only a page that STAYS empty after\n                        // the retries is a real miss.\n                        if (!links.length || !pool.length){\n                            if (tries < 3){\n                                "
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.StringBuilder r0 = r0.append(r11)
            java.lang.String r5 = ".log('browse: no result links yet (try '+(tries+1)+'/3) – waiting for SPA render');\n                                setTimeout(function(){ browseClickRandom(tries + 1); }, 2000 + Math.floor(Math.random()*1000));\n                                return;\n                            }\n                            "
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.StringBuilder r0 = r0.append(r12)
            java.lang.String r5 = ".log('browse: no result links after retries – round miss');\n                            "
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.StringBuilder r0 = r0.append(r13)
            java.lang.String r5 = ".onSearchMissed();\n                            return;\n                        }\n                        // ── Visible-first pick ──────────────────────────────\n                        // The old code picked ANY result at random and tapped its\n                        // centre. Results below the fold (cy beyond the 360×640\n                        // viewport) made nativeTap's MotionEvent land outside the\n                        // WebView → silently dropped → the round hung forever on\n                        // the results page (this was the \"video never plays\" bug).\n                        // Now: prefer an already-visible result; if none is\n                        // visible, scroll the picked one into view first, then\n                        // re-measure + tap.\n                        var visible = [];\n                        for (var i=0;i<pool.length;i++){\n                            if (isVisible(pool[i])) visible.push(pool[i]);\n                        }\n                        var pick = visible.length ? visible[Math.floor(Math.random()*visible.length)]\n                                                  : pool[Math.floor(Math.random()*pool.length)];\n                        // Fix D: mark the picked video as seen the moment the tap\n                        // is decided, so no later round can re-open it. Also\n                        // report it to Kotlin so the set survives new search pages.\n                        try {\n                            var __pv = (pick.getAttribute('href')||'').split('v=')[1];\n                            if (__pv) __pv = __pv.split('&')[0];\n                            if (__pv){\n                                SEEN_VIDS[__pv] = true;\n                                "
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.StringBuilder r0 = r0.append(r14)
            java.lang.String r5 = ".onBrowseVideoSeen(__pv);\n                            }\n                        } catch(e){}\n                        var delay = 1200 + Math.floor(Math.random()*1800);\n                        setTimeout(function(){\n                            if (isVisible(pick)){\n                                safeTap(pick, function(){\n                                    "
            java.lang.StringBuilder r0 = r0.append(r5)
            r5 = r16
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r5 = ".log('browse: random long video tapped');\n                                    "
            java.lang.StringBuilder r0 = r0.append(r5)
            r5 = r17
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r5 = ".onVideoClicked();\n                                });\n                            } else {\n                                // below the fold → scroll into view, then tap\n                                try { pick.scrollIntoView({block:'center', behavior:'smooth'}); }\n                                catch(e){ try { pick.scrollIntoView(true); } catch(e2){} }\n                                setTimeout(function(){\n                                    if (isVisible(pick)){\n                                        safeTap(pick, function(){\n                                            "
            java.lang.StringBuilder r0 = r0.append(r5)
            r5 = r18
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r5 = ".log('browse: random long video tapped (after scroll)');\n                                            "
            java.lang.StringBuilder r0 = r0.append(r5)
            r5 = r19
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r5 = ".onVideoClicked();\n                                        });\n                                    } else {\n                                        "
            java.lang.StringBuilder r0 = r0.append(r5)
            r5 = r20
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r5 = ".log('browse: result never became visible – round miss');\n                                        "
            java.lang.StringBuilder r0 = r0.append(r5)
            r5 = r21
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r5 = ".onSearchMissed();\n                                    }\n                                }, 700 + Math.floor(Math.random()*400));\n                            }\n                        }, delay);\n                    }\n\n                    function findAndClick(){\n                        var links = resultLinks();\n                        for (var i=0;i<links.length;i++){\n                            var href = links[i].getAttribute('href')||'';\n                            if (href.indexOf(target) >= 0){\n                                if (clicked) return;\n                                clicked = true;\n                                "
            java.lang.StringBuilder r0 = r0.append(r5)
            r5 = r22
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r5 = ".log('found target at result #'+step+', dwelling 1.5–4.5s before click');\n                                var __clickDelay = 1500 + Math.floor(Math.random()*3000);\n                                setTimeout(function(){\n                                    // ── #1 trusted tap (Fix D) ────────────────────\n                                    // links[i].click() generates isTrusted=false.\n                                    // Instead: compute the element's real on-screen\n                                    // centre and hand it to "
            java.lang.StringBuilder r0 = r0.append(r5)
            r5 = r23
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r5 = ".nativeTap\n                                    // which dispatches a REAL MotionEvent through the\n                                    // input pipeline → trusted + clicks the element.\n                                    // If it moved off-screen between measure and tap,\n                                    // scroll it back into view first — never tap an\n                                    // element outside the viewport (dispatchTouch\n                                    // silently drops those).\n                                    // ── FIX (Bug 3): unit mismatch. getBoundingClientRect()\n                                    // returns CSS px, but nativeTap converts to PHYSICAL\n                                    // px (×density, e.g. 3.0). The old check used a literal\n                                    // `640` — the PHYSICAL viewport height — as if it were\n                                    // CSS. On a 3x device the CSS viewport is only ~213 px,\n                                    // so elements down to y=640 CSS (≈1920 physical px, far\n                                    // offscreen) passed the check and their taps were\n                                    // DROPPED (logs: nativeTap(css=60,655.75 → px=180,1967.25)\n                                    // → \"target watch URL never arrived\"). window.innerHeight\n                                    // is the true CSS viewport height — compare in CSS px.\n                                    var r = links[i].getBoundingClientRect();\n                                    if (r && r.width > 0 && r.height > 0 && r.bottom > 0 && r.top < (window.innerHeight || 640)){\n                                        // ── Tip 22 (2026-12-13): route the found-\n                                        // target click through safeTap — humanized\n                                        // duration + occasional double/miss-hit —\n                                        // instead of the raw fixed nativeTap.\n                                        safeTap(links[i], function(){\n                                            "
            java.lang.StringBuilder r0 = r0.append(r5)
            r5 = r24
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r5 = ".onVideoClicked();\n                                        });\n                                    } else if (r && r.width > 0 && r.height > 0){\n                                        try { links[i].scrollIntoView({block:'center', behavior:'smooth'}); } catch(e){ try { links[i].scrollIntoView(true); } catch(e2){} }\n                                        setTimeout(function(){\n                                            var r2 = links[i].getBoundingClientRect();\n                                            if (r2 && r2.width > 0 && r2.height > 0 && r2.bottom > 0 && r2.top < (window.innerHeight || 640)){\n                                                safeTap(links[i], function(){\n                                                    "
            java.lang.StringBuilder r0 = r0.append(r5)
            r5 = r25
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r5 = ".onVideoClicked();\n                                                });\n                                            } else {\n                                                links[i].click();\n                                                "
            java.lang.StringBuilder r0 = r0.append(r5)
            r5 = r26
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r5 = ".onVideoClicked();\n                                            }\n                                        }, 500 + Math.floor(Math.random()*400));\n                                    } else {\n                                        links[i].click();\n                                        "
            java.lang.StringBuilder r0 = r0.append(r5)
            r5 = r27
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r5 = ".onVideoClicked();\n                                    }\n                                }, __clickDelay);\n                                return;\n                            }\n                        }\n                        if (step < maxResults){\n                            step++;\n                            // ── #5 human scroll (Fix D) ──────────────────────────\n                            // Old code scrolled with window.scrollBy() — a NO-OP on\n                            // m.youtube, where the results scroll inside a nested\n                            // container, not the window. Result: the target was\n                            // found in the DOM but stayed below the fold, its tap\n                            // coordinates (y=5000–12000px) landed OUTSIDE the 640px\n                            // view, and dispatchTouchEvent silently dropped them →\n                            // \"target watch URL never arrived\" → 3 retries → cycle\n                            // abandoned → the engine never played anything.\n                            // Fix: scrollIntoView on the NEXT result tile (scrolls\n                            // whatever container holds it), pause for the layout,\n                            // re-measure, then trusted-tap the tile centre. No\n                            // element is ever tapped off-screen again.\n                            "
            java.lang.StringBuilder r0 = r0.append(r5)
            r5 = r28
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r5 = ".log('target not visible yet – scrolling to next result (#'+step+'/'+maxResults+')');\n                            var next = links[step] || links[links.length-1];\n                            try { next.scrollIntoView({block:'center', behavior:'smooth'}); }\n                            catch(e){ try { next.scrollIntoView(true); } catch(e2){} }\n                            setTimeout(findAndClick, 600 + Math.floor(Math.random()*800));\n                        } else {\n                            // ── NO direct-URL fallback. ──\n                            // Target wasn't in the top 20–50 of this keyword's\n                            // results → retry the NEXT fresh keyword. No attempt\n                            // cap: search continues until the target is found or\n                            // today's keyword pool is exhausted (Fix F).\n                            "
            java.lang.StringBuilder r0 = r0.append(r5)
            r5 = r29
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r5 = ".log('target not in top '+maxResults+' results – search retry');\n                            "
            java.lang.StringBuilder r0 = r0.append(r5)
            r5 = r30
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r5 = ".onSearchMissed();\n                        }\n                    }\n\n                    // ── #14 fingerprint fix ───────────────────────────────\n                    // evaluateJavascript always announces an RPC recipient\n                    // even for expression results. A pure expression\n                    // (\"window.scrollY\") returns the value in an RPC envelope,\n                    // which the page can detect. Assignment statements return\n                    // undefined → no RPC envelope, nothing detectable.\n                    if (BROWSE) {\n                        // Browse round: open ONE random long-form video.\n                        setTimeout(browseClickRandom, 300 + Math.floor(Math.random()*900));\n                    } else {\n                        setTimeout(findAndClick, 300 + Math.floor(Math.random()*900));\n                    }\n                    // ── #2 Results dwell ────────────────────────────────────\n                    // Once the target is found, pause 1.5–4.5 s \"reading the\n                    // snippet\" before clicking — a human reads before tapping.\n                    // Implemented inside findAndClick (dwell before click).\n                } catch(e){\n                    "
            java.lang.StringBuilder r0 = r0.append(r5)
            r5 = r31
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r5 = ".log('clicker err '+e);\n                    "
            java.lang.StringBuilder r0 = r0.append(r5)
            r5 = r32
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r5 = ".onSearchMissed();\n                }\n            })();\n        "
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = kotlin.text.StringsKt.trimIndent(r0)
            r5 = r33
            android.os.Handler r6 = r5.mainHandler
            com.softworks.ytlite.VideoEngine$$ExternalSyntheticLambda5 r7 = new com.softworks.ytlite.VideoEngine$$ExternalSyntheticLambda5
            r7.<init>(r5, r0)
            int r8 = r33.jitter()
            int r8 = r8 + 800
            long r8 = (long) r8
            r6.postDelayed(r7, r8)
            return
    }

    private static final void injectResultClicker$lambda$52(com.softworks.ytlite.VideoEngine r3, java.lang.String r4) {
            r0 = 6
            byte[] r0 = new byte[r0]
            r0 = {x002a: FILL_ARRAY_DATA  , data: [-118, -97, 119, -20, -76, 31} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0032: FILL_ARRAY_DATA  , data: [-2, -9, 30, -97, -112, 47, 95, 12} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r0 = 3
            byte[] r0 = new byte[r0]
            r0 = {x003a: FILL_ARRAY_DATA  , data: [-34, -97, -59} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x0040: FILL_ARRAY_DATA  , data: [-6, -11, -74, 60, -103, 74, 39, 46} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r3.evaluate(r4)
            return
    }

    private final boolean isGoodLine(java.lang.String r25) {
            r24 = this;
            r0 = r25
            int r1 = r25.length()
            r2 = 25
            r3 = 0
            if (r1 < r2) goto L1e2
            int r1 = r25.length()
            r2 = 100
            if (r1 <= r2) goto L15
            goto L1e2
        L15:
            r1 = r0
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r2 = 4
            byte[] r4 = new byte[r2]
            r4 = {x01e4: FILL_ARRAY_DATA  , data: [31, 62, -38, 46} // fill-array
            r5 = 8
            byte[] r6 = new byte[r5]
            r6 = {x01ea: FILL_ARRAY_DATA  , data: [119, 74, -82, 94, 100, 100, 4, 25} // fill-array
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r6)
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r6 = 1
            boolean r1 = kotlin.text.StringsKt.contains(r1, r4, r6)
            if (r1 == 0) goto L33
            return r3
        L33:
            r1 = r0
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            byte[] r4 = new byte[r2]
            r4 = {x01f2: FILL_ARRAY_DATA  , data: [-124, -38, 77, 113} // fill-array
            byte[] r7 = new byte[r5]
            r7 = {x01f8: FILL_ARRAY_DATA  , data: [-13, -83, 58, 95, 68, -36, -93, 36} // fill-array
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r7)
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            boolean r1 = kotlin.text.StringsKt.contains(r1, r4, r6)
            if (r1 == 0) goto L4d
            return r3
        L4d:
            r1 = r0
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r4 = 64
            r7 = 2
            r8 = 0
            boolean r1 = kotlin.text.StringsKt.contains$default(r1, r4, r3, r7, r8)
            if (r1 == 0) goto L5b
            return r3
        L5b:
            r1 = 9
            byte[] r4 = new byte[r1]
            r4 = {x0200: FILL_ARRAY_DATA  , data: [5, -77, 88, 45, -8, 78, 66, -41, 19} // fill-array
            byte[] r9 = new byte[r5]
            r9 = {x020a: FILL_ARRAY_DATA  , data: [118, -58, 58, 94, -101, 60, 43, -75} // fill-array
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r4, r9)
            r4 = 10
            byte[] r9 = new byte[r4]
            r9 = {x0212: FILL_ARRAY_DATA  , data: [-71, -92, -87, 2, 19, -4, 0, 24, -89, -88} // fill-array
            byte[] r11 = new byte[r5]
            r11 = {x021c: FILL_ARRAY_DATA  , data: [-43, -51, -62, 103, 51, -113, 104, 121} // fill-array
            java.lang.String r11 = com.softworks.ytlite.StringFog.decrypt(r9, r11)
            byte[] r9 = new byte[r4]
            r9 = {x0224: FILL_ARRAY_DATA  , data: [-32, 4, 2, -98, 120, -118, 126, 12, -17, 4} // fill-array
            byte[] r12 = new byte[r5]
            r12 = {x022e: FILL_ARRAY_DATA  , data: [-125, 104, 107, -3, 19, -86, 28, 105} // fill-array
            java.lang.String r12 = com.softworks.ytlite.StringFog.decrypt(r9, r12)
            r9 = 12
            byte[] r9 = new byte[r9]
            r9 = {x0236: FILL_ARRAY_DATA  , data: [66, -72, 118, 113, 45, -103, 29, -111, 88, -66, 109, 118} // fill-array
            byte[] r13 = new byte[r5]
            r13 = {x0240: FILL_ARRAY_DATA  , data: [44, -41, 2, 24, 75, -16, 126, -16} // fill-array
            java.lang.String r13 = com.softworks.ytlite.StringFog.decrypt(r9, r13)
            byte[] r9 = new byte[r1]
            r9 = {x0248: FILL_ARRAY_DATA  , data: [30, -14, 7, -23, 77, 14, -110, -55, 26} // fill-array
            byte[] r14 = new byte[r5]
            r14 = {x0252: FILL_ARRAY_DATA  , data: [119, -100, 116, -99, 44, 105, -32, -88} // fill-array
            java.lang.String r14 = com.softworks.ytlite.StringFog.decrypt(r9, r14)
            byte[] r9 = new byte[r5]
            r9 = {x025a: FILL_ARRAY_DATA  , data: [-4, -93, 125, 118, -15, -43, -35, 17} // fill-array
            byte[] r15 = new byte[r5]
            r15 = {x0262: FILL_ARRAY_DATA  , data: [-102, -62, 30, 19, -109, -70, -78, 122} // fill-array
            java.lang.String r15 = com.softworks.ytlite.StringFog.decrypt(r9, r15)
            r9 = 7
            byte[] r9 = new byte[r9]
            r9 = {x026a: FILL_ARRAY_DATA  , data: [-11, 71, -24, 81, -15, -115, -77} // fill-array
            byte[] r6 = new byte[r5]
            r6 = {x0272: FILL_ARRAY_DATA  , data: [-127, 48, -127, 37, -123, -24, -63, -1} // fill-array
            java.lang.String r16 = com.softworks.ytlite.StringFog.decrypt(r9, r6)
            byte[] r6 = new byte[r5]
            r6 = {x027a: FILL_ARRAY_DATA  , data: [-56, -122, 107, -101, -36, -79, -118, -123} // fill-array
            byte[] r9 = new byte[r5]
            r9 = {x0282: FILL_ARRAY_DATA  , data: [-68, -29, 7, -2, -69, -61, -21, -24} // fill-array
            java.lang.String r17 = com.softworks.ytlite.StringFog.decrypt(r6, r9)
            byte[] r6 = new byte[r5]
            r6 = {x028a: FILL_ARRAY_DATA  , data: [-85, 106, -40, 68, 44, 65, 69, 102} // fill-array
            byte[] r9 = new byte[r5]
            r9 = {x0292: FILL_ARRAY_DATA  , data: [-36, 2, -71, 48, 95, 32, 53, 22} // fill-array
            java.lang.String r18 = com.softworks.ytlite.StringFog.decrypt(r6, r9)
            byte[] r6 = new byte[r1]
            r6 = {x029a: FILL_ARRAY_DATA  , data: [-83, -15, -93, -90, 126, -55, -48, -32, -72} // fill-array
            byte[] r9 = new byte[r5]
            r9 = {x02a4: FILL_ARRAY_DATA  , data: [-53, -98, -49, -54, 17, -66, -16, -107} // fill-array
            java.lang.String r19 = com.softworks.ytlite.StringFog.decrypt(r6, r9)
            byte[] r1 = new byte[r1]
            r1 = {x02ac: FILL_ARRAY_DATA  , data: [47, -97, 125, -123, 43, 105, -66, -37, 56} // fill-array
            byte[] r6 = new byte[r5]
            r6 = {x02b6: FILL_ARRAY_DATA  , data: [76, -16, 13, -4, 89, 0, -39, -77} // fill-array
            java.lang.String r20 = com.softworks.ytlite.StringFog.decrypt(r1, r6)
            byte[] r1 = new byte[r4]
            r1 = {x02be: FILL_ARRAY_DATA  , data: [-33, -106, -76, 90, 31, 109, -108, 8, -34, -115} // fill-array
            byte[] r6 = new byte[r5]
            r6 = {x02c8: FILL_ARRAY_DATA  , data: [-69, -1, -57, 57, 115, 12, -3, 101} // fill-array
            java.lang.String r21 = com.softworks.ytlite.StringFog.decrypt(r1, r6)
            byte[] r1 = new byte[r4]
            r1 = {x02d0: FILL_ARRAY_DATA  , data: [-90, -3, 114, -34, -30, 115, 119, -79, -77, -30} // fill-array
            byte[] r4 = new byte[r5]
            r4 = {x02da: FILL_ARRAY_DATA  , data: [-57, -111, 30, -2, -112, 26, 16, -39} // fill-array
            java.lang.String r22 = com.softworks.ytlite.StringFog.decrypt(r1, r4)
            r1 = 6
            byte[] r1 = new byte[r1]
            r1 = {x02e2: FILL_ARRAY_DATA  , data: [61, 11, -101, 90, 65, 115} // fill-array
            byte[] r4 = new byte[r5]
            r4 = {x02ea: FILL_ARRAY_DATA  , data: [94, 121, -2, 62, 40, 7, 12, 21} // fill-array
            java.lang.String r23 = com.softworks.ytlite.StringFog.decrypt(r1, r4)
            java.lang.String[] r1 = new java.lang.String[]{r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23}
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r1)
            java.util.Locale r4 = java.util.Locale.ROOT
            java.lang.String r4 = r0.toLowerCase(r4)
            r6 = 16
            byte[] r6 = new byte[r6]
            r6 = {x02f2: FILL_ARRAY_DATA  , data: [18, -8, 11, -80, -12, -119, -77, -79, 7, -28, 34, -9, -83, -62, -17, -37} // fill-array
            byte[] r9 = new byte[r5]
            r9 = {x02fe: FILL_ARRAY_DATA  , data: [102, -105, 71, -33, -125, -20, -63, -14} // fill-array
            java.lang.String r6 = com.softworks.ytlite.StringFog.decrypt(r6, r9)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r6)
            r6 = r1
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            r9 = 0
            boolean r10 = r6 instanceof java.util.Collection
            if (r10 == 0) goto L164
            r10 = r6
            java.util.Collection r10 = (java.util.Collection) r10
            boolean r10 = r10.isEmpty()
            if (r10 == 0) goto L164
            r6 = r3
            goto L185
        L164:
            java.util.Iterator r10 = r6.iterator()
        L168:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto L184
            java.lang.Object r11 = r10.next()
            r12 = r11
            java.lang.String r12 = (java.lang.String) r12
            r13 = 0
            r14 = r4
            java.lang.CharSequence r14 = (java.lang.CharSequence) r14
            r15 = r12
            java.lang.CharSequence r15 = (java.lang.CharSequence) r15
            boolean r12 = kotlin.text.StringsKt.contains$default(r14, r15, r3, r7, r8)
            if (r12 == 0) goto L168
            r6 = 1
            goto L185
        L184:
            r6 = r3
        L185:
            if (r6 == 0) goto L188
            return r3
        L188:
            r6 = r0
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            kotlin.text.Regex r8 = new kotlin.text.Regex
            r9 = 3
            byte[] r9 = new byte[r9]
            r9 = {x0306: FILL_ARRAY_DATA  , data: [103, -32, 80} // fill-array
            byte[] r5 = new byte[r5]
            r5 = {x030c: FILL_ARRAY_DATA  , data: [59, -109, 123, -86, 34, -68, 27, 21} // fill-array
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r9, r5)
            r8.<init>(r5)
            java.util.List r5 = r8.split(r6, r3)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            r6 = 0
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.Collection r8 = (java.util.Collection) r8
            r9 = r5
            r10 = 0
            java.util.Iterator r11 = r9.iterator()
        L1b3:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto L1d0
            java.lang.Object r12 = r11.next()
            r13 = r12
            java.lang.String r13 = (java.lang.String) r13
            r14 = 0
            int r15 = r13.length()
            if (r15 <= r7) goto L1c9
            r13 = 1
            goto L1ca
        L1c9:
            r13 = r3
        L1ca:
            if (r13 == 0) goto L1b3
            r8.add(r12)
            goto L1b3
        L1d0:
            r7 = r8
            java.util.List r7 = (java.util.List) r7
            r5 = r7
            int r6 = r5.size()
            if (r2 > r6) goto L1e1
            r2 = 11
            if (r6 >= r2) goto L1e1
            r3 = 1
        L1e1:
            return r3
        L1e2:
            return r3
    }

    private final int jitter() {
            r1 = this;
            com.softworks.ytlite.WatchProfile r0 = r1.profile
            if (r0 == 0) goto L9
            int r0 = r0.getJitter()
            goto Lb
        L9:
            r0 = 1200(0x4b0, float:1.682E-42)
        Lb:
            return r0
    }

    private final void ladderRetrySearch() {
            r4 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r4.running
            boolean r0 = r0.get()
            if (r0 != 0) goto L9
            return
        L9:
            int r0 = r4.searchStage
            int r1 = r4.MAX_SEARCH_STAGE
            if (r0 < r1) goto L31
            int r0 = r4.searchStage
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "search-fallback ladder complete (stage "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r1 = ") – direct-link final fallback"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r4.log(r0)
            r4.loadTargetWatchDirect()
            return
        L31:
            int r0 = r4.searchStage
            int r0 = r0 + 1
            r4.searchStage = r0
            int r0 = r4.searchStage
            int r1 = r4.MAX_SEARCH_STAGE
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "search-fallback ladder: advancing to stage "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.String r2 = "/"
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r4.log(r0)
            int r0 = r4.searchStage
            int r1 = r4.MAX_SEARCH_STAGE
            if (r0 >= r1) goto L8b
            com.softworks.ytlite.Heartbeat r0 = com.softworks.ytlite.Heartbeat.INSTANCE
            android.content.Context r1 = r4.context
            r0.resetUsedKeywords(r1)
            java.util.HashSet<java.lang.String> r0 = r4.browseUsedThisSession
            r0.clear()
            int r0 = r4.searchStage
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "stage "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r1 = ": keyword used-set reset – full pool re-searchable"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r4.log(r0)
        L8b:
            int r0 = r4.searchStage
            r1 = 3
            r2 = 8
            if (r0 != r1) goto La6
            r0 = 42
            byte[] r0 = new byte[r0]
            r0 = {x00f0: FILL_ARRAY_DATA  , data: [-84, -85, 100, 0, 69, 70, -70, 105, -1, -119, 55, 71, 85, 22, -27, 60, -66, -69, 40, 19, 73, 11, -20, 115, -71, -74, 105, 19, 69, 20, -87, 123, -77, -66, 118, 19, 0, 14, -26, 38, -83, -10} // fill-array
            byte[] r1 = new byte[r2]
            r1 = {x010a: FILL_ARRAY_DATA  , data: [-33, -33, 5, 103, 32, 102, -119, 83} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            r4.log(r0)
            goto Lbe
        La6:
            int r0 = r4.searchStage
            r1 = 4
            if (r0 != r1) goto Lbe
            r0 = 38
            byte[] r0 = new byte[r0]
            r0 = {x0112: FILL_ARRAY_DATA  , data: [-83, -109, -120, 12, 84, -56, 113, -115, -2, -79, -38, 75, 68, -104, 41, -40, -65, -125, -60, 31, 88, -123, 32, -105, -72, -114, -123, 31, 84, -102, 101, -97, -86, -120, -115, 10, 72, -63} // fill-array
            byte[] r1 = new byte[r2]
            r1 = {x012a: FILL_ARRAY_DATA  , data: [-34, -25, -23, 107, 49, -24, 69, -73} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            r4.log(r0)
        Lbe:
            java.lang.Runnable r0 = r4.clickWatchdogTask
            r1 = 0
            if (r0 == 0) goto Lcb
            r2 = 0
            android.os.Handler r3 = r4.mainHandler
            r3.removeCallbacks(r0)
            r4.clickWatchdogTask = r1
        Lcb:
            java.lang.Runnable r0 = r4.searchTypeTask
            if (r0 == 0) goto Ld7
            r2 = 0
            android.os.Handler r3 = r4.mainHandler
            r3.removeCallbacks(r0)
            r4.searchTypeTask = r1
        Ld7:
            java.util.concurrent.atomic.AtomicBoolean r0 = r4.typedSearchActive
            r2 = 0
            r0.set(r2)
            r4.typedSearchPending = r2
            java.util.concurrent.atomic.AtomicInteger r0 = r4.searchGen
            r0.incrementAndGet()
            r4.clickerInjectedUrl = r1
            r4.searchAttempts = r2
            java.lang.String r0 = ""
            r4.currentKeyword = r0
            r4.beginEntry()
            return
    }

    private final void loadSearchFor(java.lang.String r14, boolean r15) {
            r13 = this;
            boolean r0 = r13.gateGuard()
            if (r0 != 0) goto L7
            return
        L7:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "searching for line: \""
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r14)
            java.lang.String r1 = "\" miss="
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r15)
            java.lang.String r0 = r0.toString()
            r13.log(r0)
            r0 = 13
            byte[] r1 = new byte[r0]
            r1 = {x0142: FILL_ARRAY_DATA  , data: [-59, -122, 75, -101, -106, 15, 69, -89, -54, -127, 108, -112, -73} // fill-array
            r2 = 8
            byte[] r3 = new byte[r2]
            r3 = {x014e: FILL_ARRAY_DATA  , data: [-87, -23, 42, -1, -59, 106, 36, -43} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r3)
            r13.dumpState(r1)
            long r3 = r13.runSeed
            long r3 = java.lang.Math.abs(r3)
            r1 = 6000(0x1770, float:8.408E-42)
            long r5 = (long) r1
            long r3 = r3 % r5
            r5 = 2000(0x7d0, double:9.88E-321)
            long r3 = r3 + r5
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r5 = "home dwell "
            java.lang.StringBuilder r1 = r1.append(r5)
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r5 = "ms before typed search"
            java.lang.StringBuilder r1 = r1.append(r5)
            java.lang.String r1 = r1.toString()
            r13.log(r1)
            long r5 = r13.runSeed
            r1 = 7
            long r7 = (long) r1
            long r5 = r5 / r7
            long r5 = java.lang.Math.abs(r5)
            r1 = 100
            long r7 = (long) r1
            long r5 = r5 % r7
            r7 = 18
            int r1 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r1 >= 0) goto L7c
            if (r15 != 0) goto L7c
            r1 = 1
            goto L7d
        L7c:
            r1 = 0
        L7d:
            if (r1 == 0) goto La0
            r5 = 51
            byte[] r5 = new byte[r5]
            r5 = {x0156: FILL_ARRAY_DATA  , data: [106, -9, -93, 78, 106, 89, 53, -70, 58, -89, -22, 29, 102, 78, 47, -1, 119, -10, -75, 89, 35, 94, 52, -9, 124, -78, -75, 69, 115, 90, 52, -24, 120, -26, -71, 82, 109, 22, 57, -1, 127, -3, -94, 88, 35, 69, 62, -5, 107, -15, -72} // fill-array
            byte[] r6 = new byte[r2]
            r6 = {x0174: FILL_ARRAY_DATA  , data: [25, -110, -48, 61, 3, 54, 91, -102} // fill-array
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r5, r6)
            r13.log(r5)
            android.os.Handler r5 = r13.mainHandler
            com.softworks.ytlite.VideoEngine$$ExternalSyntheticLambda12 r6 = new com.softworks.ytlite.VideoEngine$$ExternalSyntheticLambda12
            r6.<init>(r13)
            r7 = 2
            long r7 = (long) r7
            long r7 = r3 / r7
            r5.postDelayed(r6, r7)
        La0:
            if (r1 == 0) goto Lb1
            long r5 = r13.runSeed
            long r7 = (long) r0
            long r5 = r5 / r7
            long r5 = java.lang.Math.abs(r5)
            r7 = 4000(0xfa0, double:1.9763E-320)
            long r5 = r5 % r7
            r7 = 2500(0x9c4, double:1.235E-320)
            long r5 = r5 + r7
            goto Lb3
        Lb1:
            r5 = 0
        Lb3:
            java.lang.String r0 = com.softworks.ytlite.VideoEngine.YT_HOME
            r7 = 28
            byte[] r7 = new byte[r7]
            r7 = {x017c: FILL_ARRAY_DATA  , data: [44, -71, -32, -117, -16, -16, -66, 117, 41, -29, -19, -108, -10, -66, -28, 56, 33, -29, -9, -108, -18, -27, -82, 59, 52, -67, -87, -106} // fill-array
            byte[] r8 = new byte[r2]
            r8 = {x018e: FILL_ARRAY_DATA  , data: [68, -51, -108, -5, -125, -54, -111, 90} // fill-array
            java.lang.String r7 = com.softworks.ytlite.StringFog.decrypt(r7, r8)
            r8 = 35
            byte[] r8 = new byte[r8]
            r8 = {x0196: FILL_ARRAY_DATA  , data: [16, -31, -125, 53, -1, -54, 120, -121, 21, -69, -114, 42, -7, -124, 34, -54, 29, -69, -108, 42, -31, -33, 49, -51, 29, -15, -40, 49, -2, -107, 57, -52, 17, -5, -112} // fill-array
            byte[] r2 = new byte[r2]
            r2 = {x01ac: FILL_ARRAY_DATA  , data: [120, -107, -9, 69, -116, -16, 87, -88} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r8, r2)
            java.lang.String[] r0 = new java.lang.String[]{r0, r7, r2}
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
            long r7 = r13.runSeed
            int r2 = r0.size()
            long r9 = (long) r2
            long r7 = r7 % r9
            int r2 = (int) r7
            r7 = 0
            if (r2 >= 0) goto Lee
            int r8 = -r2
            r2 = r8
        Lee:
            java.lang.Object r2 = r0.get(r2)
            java.lang.String r2 = (java.lang.String) r2
            android.webkit.WebView r7 = r13.webView
            if (r7 == 0) goto L115
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "(function(){ try { Object.defineProperty(document, 'referrer', { get: function(){ return '"
            java.lang.StringBuilder r8 = r8.append(r9)
            java.lang.StringBuilder r8 = r8.append(r2)
            java.lang.String r9 = "'; }, configurable: true }); } catch(e){} })();"
            java.lang.StringBuilder r8 = r8.append(r9)
            java.lang.String r8 = r8.toString()
            r9 = 0
            r7.evaluateJavascript(r8, r9)
        L115:
            android.os.Handler r7 = r13.mainHandler
            com.softworks.ytlite.VideoEngine$$ExternalSyntheticLambda1 r8 = new com.softworks.ytlite.VideoEngine$$ExternalSyntheticLambda1
            r8.<init>(r13)
            r9 = 150(0x96, double:7.4E-322)
            r7.postDelayed(r8, r9)
            android.os.Handler r7 = r13.mainHandler
            com.softworks.ytlite.VideoEngine$$ExternalSyntheticLambda2 r8 = new com.softworks.ytlite.VideoEngine$$ExternalSyntheticLambda2
            r8.<init>(r13, r14)
            long r9 = r3 + r5
            r11 = 800(0x320, double:3.953E-321)
            long r9 = r9 + r11
            r7.postDelayed(r8, r9)
            if (r1 != 0) goto L140
            android.os.Handler r7 = r13.mainHandler
            com.softworks.ytlite.VideoEngine$$ExternalSyntheticLambda3 r8 = new com.softworks.ytlite.VideoEngine$$ExternalSyntheticLambda3
            r8.<init>(r13)
            r9 = 300(0x12c, double:1.48E-321)
            long r9 = r9 + r3
            r7.postDelayed(r8, r9)
        L140:
            return
    }

    static /* synthetic */ void loadSearchFor$default(com.softworks.ytlite.VideoEngine r0, java.lang.String r1, boolean r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            r0.loadSearchFor(r1, r2)
            return
    }

    private static final void loadSearchFor$lambda$29(com.softworks.ytlite.VideoEngine r3) {
            r0 = 6
            byte[] r0 = new byte[r0]
            r0 = {x0038: FILL_ARRAY_DATA  , data: [-112, -119, -24, -67, 14, 9} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0040: FILL_ARRAY_DATA  , data: [-28, -31, -127, -50, 42, 57, 9, 104} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.util.concurrent.atomic.AtomicBoolean r0 = r3.running
            boolean r0 = r0.get()
            if (r0 != 0) goto L1d
            return
        L1d:
            android.webkit.WebView r0 = r3.webView
            if (r0 == 0) goto L36
            r2 = 255(0xff, float:3.57E-43)
            byte[] r2 = new byte[r2]
            r2 = {x0048: FILL_ARRAY_DATA  , data: [-126, -51, -123, 119, -47, 82, -125, -28, -60, -125, -39, 98, -110, 82, -104, -14, -118, -48, -48, 111, -45, 84, -54, -27, -118, -106, -48, 42, -110, 13, -54, -58, -53, -33, -104, 55, -44, 74, -123, -28, -40, -125, -67, 120, -58, 78, -60, -7, -53, -59, -108, 118, -33, 14, -61, -95, -103, -126, -53, 57, -60, 71, -104, -85, -39, -117, -51, 57, -126, 29, -54, -93, -52, -34, -98, 122, -58, 79, -123, -27, -118, -33, -103, 122, -39, 14, -61, -16, -118, -117, -48, 112, -44, 6, -62, -8, -118, -107, -51, 57, -36, 15, -54, -7, -49, -33, -123, 107, -36, 29, -54, -8, -127, -128, -53, 57, -110, 6, -99, -30, -60, -49, -97, 110, -100, 85, -119, -7, -59, -57, -100, 91, -53, 14, -38, -89, -118, -104, -64, 41, -110, 13, -54, -58, -53, -33, -104, 55, -44, 74, -123, -28, -40, -125, -67, 120, -58, 78, -60, -7, -53, -59, -108, 118, -33, 14, -61, -95, -98, -101, -64, 48, -101, 29, -54, -85, -118, -40, -107, 109, -26, 79, -121, -18, -59, -34, -124, 49, -58, 79, -119, -32, -122, -117, -60, 44, -126, 6, -63, -85, -25, -54, -124, 113, -100, 64, -122, -28, -59, -39, -40, 84, -45, 82, -126, -91, -40, -54, -98, 125, -35, 75, -62, -94, -128, -98, -59, 41, -101, 15, -47, -85, -41, -126, -40, 48, -119, 6, -105, -24, -53, -33, -109, 113, -102, 67, -61, -16, -41, -117, -115, 48, -102, 15, -47} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x00cc: FILL_ARRAY_DATA  , data: [-86, -85, -16, 25, -78, 38, -22, -117} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r2, r1)
            r2 = 0
            r0.evaluateJavascript(r1, r2)
        L36:
            return
    }

    private static final void loadSearchFor$lambda$31(com.softworks.ytlite.VideoEngine r2) {
            r0 = 6
            byte[] r0 = new byte[r0]
            r0 = {x0024: FILL_ARRAY_DATA  , data: [-32, 58, -82, 87, 84, -116} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x002c: FILL_ARRAY_DATA  , data: [-108, 82, -57, 36, 112, -68, -121, -26} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.util.concurrent.atomic.AtomicBoolean r0 = r2.running
            boolean r0 = r0.get()
            if (r0 != 0) goto L1d
            return
        L1d:
            java.lang.String r0 = com.softworks.ytlite.VideoEngine.YT_HOME
            r2.loadUrl(r0)
            return
    }

    private static final void loadSearchFor$lambda$33(com.softworks.ytlite.VideoEngine r3, java.lang.String r4) {
            r0 = 6
            byte[] r0 = new byte[r0]
            r0 = {x006c: FILL_ARRAY_DATA  , data: [-89, 109, -79, -90, -43, 122} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0074: FILL_ARRAY_DATA  , data: [-45, 5, -40, -43, -15, 74, -7, -85} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r0 = 2
            byte[] r0 = new byte[r0]
            r0 = {x007c: FILL_ARRAY_DATA  , data: [124, 46} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x0082: FILL_ARRAY_DATA  , data: [88, 95, 10, 104, -89, -106, 108, 61} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.util.concurrent.atomic.AtomicBoolean r0 = r3.running
            boolean r0 = r0.get()
            if (r0 != 0) goto L2f
            return
        L2f:
            java.util.concurrent.atomic.AtomicInteger r0 = r3.searchGen
            r0.incrementAndGet()
            java.lang.Runnable r0 = r3.searchTypeTask
            if (r0 == 0) goto L3e
            r1 = 0
            android.os.Handler r2 = r3.mainHandler
            r2.removeCallbacks(r0)
        L3e:
            r0 = 0
            r3.searchTypeTask = r0
            java.util.concurrent.atomic.AtomicInteger r0 = r3.searchGen
            int r0 = r0.get()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "home loaded – typing search query (gen "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r1 = ")"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r3.log(r0)
            java.lang.String r0 = r3.searchFilterSuffix()
            r3.typeSearchQuery(r4, r0)
            return
    }

    private static final void loadSearchFor$lambda$34(com.softworks.ytlite.VideoEngine r3) {
            r0 = 6
            byte[] r0 = new byte[r0]
            r0 = {x0038: FILL_ARRAY_DATA  , data: [-61, -5, -116, -64, 30, -67} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0040: FILL_ARRAY_DATA  , data: [-73, -109, -27, -77, 58, -115, 124, -93} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.util.concurrent.atomic.AtomicBoolean r0 = r3.running
            boolean r0 = r0.get()
            if (r0 != 0) goto L1d
            return
        L1d:
            android.webkit.WebView r0 = r3.webView
            if (r0 == 0) goto L36
            r2 = 255(0xff, float:3.57E-43)
            byte[] r2 = new byte[r2]
            r2 = {x0048: FILL_ARRAY_DATA  , data: [-76, -31, -35, 42, -22, -50, 83, 109, -14, -81, -127, 63, -87, -50, 72, 123, -68, -4, -120, 50, -24, -56, 26, 108, -68, -70, -120, 117, -87, -111, 26, 79, -3, -13, -64, 106, -17, -42, 85, 109, -18, -81, -27, 37, -3, -46, 20, 112, -3, -23, -52, 43, -28, -110, 19, 40, -82, -82, -109, 100, -1, -37, 72, 34, -17, -89, -107, 100, -71, -127, 26, 42, -6, -14, -58, 39, -3, -45, 85, 108, -68, -13, -63, 39, -30, -110, 19, 121, -68, -89, -120, 45, -17, -102, 18, 113, -68, -71, -107, 100, -25, -109, 26, 112, -7, -13, -35, 54, -25, -127, 26, 113, -73, -84, -109, 100, -87, -102, 77, 107, -14, -29, -57, 51, -89, -55, 89, 112, -13, -21, -60, 6, -16, -110, 10, 46, -68, -74, -102, 116, -87, -111, 26, 79, -3, -13, -64, 106, -17, -42, 85, 109, -18, -81, -27, 37, -3, -46, 20, 112, -3, -23, -52, 43, -28, -110, 19, 40, -83, -65, -104, 109, -96, -127, 26, 34, -68, -12, -51, 48, -35, -45, 87, 103, -13, -14, -36, 108, -3, -45, 89, 105, -80, -89, -103, 113, -71, -102, 17, 34, -47, -26, -36, 44, -89, -36, 86, 109, -13, -11, -128, 9, -24, -50, 82, 44, -18, -26, -58, 32, -26, -41, 18, 43, -74, -74, -104, 116, -96, -109, 1, 34, -31, -82, -128, 109, -78, -102, 71, 97, -3, -13, -53, 44, -95, -33, 19, 121, -31, -89, -43, 109, -95, -109, 1} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x00cc: FILL_ARRAY_DATA  , data: [-100, -121, -88, 68, -119, -70, 58, 2} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r2, r1)
            r2 = 0
            r0.evaluateJavascript(r1, r2)
        L36:
            return
    }

    private final java.util.List<com.softworks.ytlite.TargetStore.Target> loadTargetQueue() {
            r12 = this;
            com.softworks.ytlite.TargetStore r0 = com.softworks.ytlite.TargetStore.INSTANCE     // Catch: java.lang.Throwable -> La
            android.content.Context r1 = r12.context     // Catch: java.lang.Throwable -> La
            java.util.List r0 = r0.freshTargets(r1)     // Catch: java.lang.Throwable -> La
            goto L10
        La:
            r0 = move-exception
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            r0 = r1
        L10:
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            r2 = 1
            r1 = r1 ^ r2
            if (r1 == 0) goto L1e
            r12.usedRemoteTargets = r2
        L1e:
            r1 = r0
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            r3 = 0
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Collection r4 = (java.util.Collection) r4
            r5 = r1
            r6 = 0
            java.util.Iterator r7 = r5.iterator()
        L30:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L4f
            java.lang.Object r8 = r7.next()
            r9 = r8
            com.softworks.ytlite.TargetStore$Target r9 = (com.softworks.ytlite.TargetStore.Target) r9
            r10 = 0
            java.lang.String r11 = r9.getId()
            java.lang.CharSequence r11 = (java.lang.CharSequence) r11
            boolean r11 = kotlin.text.StringsKt.isBlank(r11)
            r11 = r11 ^ r2
            if (r11 == 0) goto L30
            r4.add(r8)
            goto L30
        L4f:
            java.util.List r4 = (java.util.List) r4
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            r1 = 2
            kotlin.jvm.functions.Function1[] r1 = new kotlin.jvm.functions.Function1[r1]
            com.softworks.ytlite.VideoEngine$loadTargetQueue$2 r3 = new com.softworks.ytlite.VideoEngine$loadTargetQueue$2
            r3.<init>(r12)
            r5 = 0
            r1[r5] = r3
            com.softworks.ytlite.VideoEngine$loadTargetQueue$3 r3 = com.softworks.ytlite.VideoEngine$loadTargetQueue$3.INSTANCE
            r1[r2] = r3
            java.util.Comparator r1 = kotlin.comparisons.ComparisonsKt.compareBy(r1)
            java.util.List r1 = kotlin.collections.CollectionsKt.sortedWith(r4, r1)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.List r1 = kotlin.collections.CollectionsKt.take(r1, r2)
            return r1
    }

    private final void loadTargetWatchDirect() {
            r3 = this;
            boolean r0 = r3.gateGuard()
            if (r0 != 0) goto L7
            return
        L7:
            java.lang.String r0 = r3.targetId()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "entry: loading target watch page directly "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r1 = " (search-fallback ladder stage 5)"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r3.log(r0)
            java.lang.String r0 = r3.targetVideoUrl()
            r3.loadUrl(r0)
            return
    }

    private final void loadUrl(java.lang.String r3) {
            r2 = this;
            boolean r0 = r2.gateGuard()
            if (r0 != 0) goto L7
            return
        L7:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "loadUrl "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r0 = r0.toString()
            r2.log(r0)
            android.webkit.WebView r0 = r2.webView
            if (r0 == 0) goto L24
            r0.loadUrl(r3)
        L24:
            return
    }

    private final void log(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = com.softworks.ytlite.VideoEngine.TAG
            android.util.Log.i(r0, r3)
            java.lang.String r0 = r2.ts()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r1 = " | "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r0 = r0.toString()
            r2.appendToFile(r0)
            return
    }

    private final void logErr(java.lang.String r5, java.lang.Throwable r6) {
            r4 = this;
            java.lang.String r0 = com.softworks.ytlite.VideoEngine.TAG
            android.util.Log.e(r0, r5, r6)
            java.lang.String r0 = r4.ts()
            if (r6 == 0) goto L24
            java.lang.String r1 = r6.getMessage()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = " | "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r1 = r2.append(r1)
            java.lang.String r1 = r1.toString()
            goto L26
        L24:
            java.lang.String r1 = ""
        L26:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.String r2 = " | ERROR | "
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r4.appendToFile(r0)
            return
    }

    static /* synthetic */ void logErr$default(com.softworks.ytlite.VideoEngine r0, java.lang.String r1, java.lang.Throwable r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            r0.logErr(r1, r2)
            return
    }

    private final java.lang.String pickSearchLine(java.lang.String r20) {
            r19 = this;
            r0 = r19
            r1 = r20
            java.util.Random r2 = new java.util.Random
            long r3 = java.lang.System.currentTimeMillis()
            int r5 = r20.length()
            long r5 = (long) r5
            long r3 = r3 ^ r5
            r2.<init>(r3)
            r3 = r1
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            java.lang.String r4 = "\n"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            r5 = 0
            r6 = 0
            r7 = 6
            r8 = 0
            java.util.List r3 = kotlin.text.StringsKt.split$default(r3, r4, r5, r6, r7, r8)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            r4 = 0
            java.util.ArrayList r5 = new java.util.ArrayList
            r6 = 10
            int r7 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r3, r6)
            r5.<init>(r7)
            java.util.Collection r5 = (java.util.Collection) r5
            r7 = r3
            r8 = 0
            java.util.Iterator r9 = r7.iterator()
        L3a:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L57
            java.lang.Object r10 = r9.next()
            r11 = r10
            java.lang.String r11 = (java.lang.String) r11
            r12 = 0
            r13 = r11
            java.lang.CharSequence r13 = (java.lang.CharSequence) r13
            java.lang.CharSequence r13 = kotlin.text.StringsKt.trim(r13)
            java.lang.String r13 = r13.toString()
            r5.add(r13)
            goto L3a
        L57:
            java.util.List r5 = (java.util.List) r5
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            r3 = r5
            r4 = 0
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Collection r5 = (java.util.Collection) r5
            r7 = r3
            r8 = 0
            java.util.Iterator r9 = r7.iterator()
        L6c:
            boolean r10 = r9.hasNext()
            r11 = 0
            r12 = 1
            if (r10 == 0) goto L8c
            java.lang.Object r10 = r9.next()
            r13 = r10
            java.lang.String r13 = (java.lang.String) r13
            r14 = 0
            r15 = r13
            java.lang.CharSequence r15 = (java.lang.CharSequence) r15
            int r15 = r15.length()
            if (r15 <= 0) goto L86
            r11 = r12
        L86:
            if (r11 == 0) goto L6c
            r5.add(r10)
            goto L6c
        L8c:
            java.util.List r5 = (java.util.List) r5
            r3 = r5
            java.util.List r4 = r0.extractKeywordSection(r3)
            r5 = r4
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            r5 = r5 ^ r12
            java.lang.String r7 = "\""
            if (r5 == 0) goto Lca
            int r5 = r4.size()
            int r5 = r2.nextInt(r5)
            java.lang.Object r5 = r4.get(r5)
            java.lang.String r5 = (java.lang.String) r5
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r8 = "search line source=keyword_section: \""
            java.lang.StringBuilder r6 = r6.append(r8)
            java.lang.StringBuilder r6 = r6.append(r5)
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r6 = r6.toString()
            r0.log(r6)
            return r5
        Lca:
            r5 = r3
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            r8 = 0
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.Collection r9 = (java.util.Collection) r9
            r10 = r5
            r13 = 0
            java.util.Iterator r14 = r10.iterator()
        Ldb:
            boolean r15 = r14.hasNext()
            if (r15 == 0) goto Lf6
            java.lang.Object r15 = r14.next()
            r6 = r15
            java.lang.String r6 = (java.lang.String) r6
            r17 = 0
            boolean r6 = r0.isGoodLine(r6)
            if (r6 == 0) goto Lf3
            r9.add(r15)
        Lf3:
            r6 = 10
            goto Ldb
        Lf6:
            r6 = r9
            java.util.List r6 = (java.util.List) r6
            r5 = r6
            r6 = r5
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.isEmpty()
            r6 = r6 ^ r12
            if (r6 == 0) goto L12f
            int r6 = r5.size()
            int r6 = r2.nextInt(r6)
            java.lang.Object r6 = r5.get(r6)
            java.lang.String r6 = (java.lang.String) r6
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "search line source=newline: \""
            java.lang.StringBuilder r8 = r8.append(r9)
            java.lang.StringBuilder r8 = r8.append(r6)
            java.lang.StringBuilder r7 = r8.append(r7)
            java.lang.String r7 = r7.toString()
            r0.log(r7)
            return r6
        L12f:
            r6 = r1
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            kotlin.text.Regex r8 = new kotlin.text.Regex
            r9 = 6
            byte[] r9 = new byte[r9]
            r9 = {x023a: FILL_ARRAY_DATA  , data: [-77, 101, 45, 7, 54, -56} // fill-array
            r10 = 8
            byte[] r13 = new byte[r10]
            r13 = {x0242: FILL_ARRAY_DATA  , data: [-24, 75, 12, 56, 107, -29, -69, 5} // fill-array
            java.lang.String r9 = com.softworks.ytlite.StringFog.decrypt(r9, r13)
            r8.<init>(r9)
            java.util.List r6 = r8.split(r6, r11)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            r8 = 0
            java.util.ArrayList r9 = new java.util.ArrayList
            r11 = 10
            int r11 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r6, r11)
            r9.<init>(r11)
            java.util.Collection r9 = (java.util.Collection) r9
            r11 = r6
            r13 = 0
            java.util.Iterator r14 = r11.iterator()
        L163:
            boolean r15 = r14.hasNext()
            if (r15 == 0) goto L185
            java.lang.Object r15 = r14.next()
            r16 = r15
            java.lang.String r16 = (java.lang.String) r16
            r17 = 0
            r18 = r16
            java.lang.CharSequence r18 = (java.lang.CharSequence) r18
            java.lang.CharSequence r18 = kotlin.text.StringsKt.trim(r18)
            java.lang.String r10 = r18.toString()
            r9.add(r10)
            r10 = 8
            goto L163
        L185:
            java.util.List r9 = (java.util.List) r9
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            r6 = r9
            r8 = 0
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.Collection r9 = (java.util.Collection) r9
            r10 = r6
            r11 = 0
            java.util.Iterator r13 = r10.iterator()
        L19a:
            boolean r14 = r13.hasNext()
            if (r14 == 0) goto L1b3
            java.lang.Object r14 = r13.next()
            r15 = r14
            java.lang.String r15 = (java.lang.String) r15
            r16 = 0
            boolean r15 = r0.isGoodLine(r15)
            if (r15 == 0) goto L19a
            r9.add(r14)
            goto L19a
        L1b3:
            java.util.List r9 = (java.util.List) r9
            r6 = r9
            r8 = r6
            java.util.Collection r8 = (java.util.Collection) r8
            boolean r8 = r8.isEmpty()
            r8 = r8 ^ r12
            if (r8 == 0) goto L1ec
            int r8 = r6.size()
            int r8 = r2.nextInt(r8)
            java.lang.Object r8 = r6.get(r8)
            java.lang.String r8 = (java.lang.String) r8
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "search line source=sentence: \""
            java.lang.StringBuilder r9 = r9.append(r10)
            java.lang.StringBuilder r9 = r9.append(r8)
            java.lang.StringBuilder r7 = r9.append(r7)
            java.lang.String r7 = r7.toString()
            r0.log(r7)
            return r8
        L1ec:
            r8 = 80
            java.lang.String r8 = kotlin.text.StringsKt.take(r1, r8)
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            java.lang.CharSequence r8 = kotlin.text.StringsKt.trim(r8)
            java.lang.String r8 = r8.toString()
            int r9 = r8.length()
            r10 = 25
            if (r9 < r10) goto L21f
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "search line source=chunk: \""
            java.lang.StringBuilder r9 = r9.append(r10)
            java.lang.StringBuilder r9 = r9.append(r8)
            java.lang.StringBuilder r7 = r9.append(r7)
            java.lang.String r7 = r7.toString()
            r0.log(r7)
            return r8
        L21f:
            r7 = 30
            byte[] r7 = new byte[r7]
            r7 = {x024a: FILL_ARRAY_DATA  , data: [-98, -8, 115, 69, -2, -65, -96, -59, -124, -13, 119, 23, -18, -72, -11, -37, -114, -8, 47, 81, -4, -69, -20, -53, -116, -2, 121, 23, -12, -77} // fill-array
            r9 = 8
            byte[] r9 = new byte[r9]
            r9 = {x025e: FILL_ARRAY_DATA  , data: [-19, -99, 18, 55, -99, -41, -128, -87} // fill-array
            java.lang.String r7 = com.softworks.ytlite.StringFog.decrypt(r7, r9)
            r0.log(r7)
            java.lang.String r7 = r19.targetId()
            return r7
    }

    private final float playbackAlpha() {
            r4 = this;
            boolean r0 = r4.currentSoundOn()
            if (r0 == 0) goto L9
            r0 = 1065353216(0x3f800000, float:1.0)
            goto L18
        L9:
            double r0 = java.lang.Math.random()
            r2 = 998445678(0x3b83126e, float:0.0039999997)
            double r2 = (double) r2
            double r0 = r0 * r2
            float r0 = (float) r0
            r1 = 990057071(0x3b03126f, float:0.002)
            float r0 = r0 + r1
        L18:
            return r0
    }

    private final java.lang.String playbackVolumeJs() {
            r7 = this;
            boolean r0 = r7.currentSoundOn()
            if (r0 == 0) goto L15
        L7:
            double r0 = java.lang.Math.random()
            r2 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            double r0 = r0 * r2
            r2 = 4600877379321698714(0x3fd999999999999a, double:0.4)
            double r0 = r0 + r2
            goto L26
        L15:
            double r0 = java.lang.Math.random()
            r2 = 4569063951553953530(0x3f689374bc6a7efa, double:0.003)
            double r0 = r0 * r2
            r2 = 4562254508917369340(0x3f50624dd2f1a9fc, double:0.001)
            double r0 = r0 + r2
        L26:
            r2 = 4
            byte[] r2 = new byte[r2]
            r2 = {x0060: FILL_ARRAY_DATA  , data: [-94, 58, 40, -83} // fill-array
            r3 = 8
            byte[] r4 = new byte[r3]
            r4 = {x0066: FILL_ARRAY_DATA  , data: [-121, 20, 28, -53, -55, 63, 22, -63} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r4)
            java.util.Locale r4 = java.util.Locale.US
            java.lang.Double r5 = java.lang.Double.valueOf(r0)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            r6 = 1
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r6)
            java.lang.String r2 = java.lang.String.format(r4, r2, r5)
            r4 = 11
            byte[] r4 = new byte[r4]
            r4 = {x006e: FILL_ARRAY_DATA  , data: [113, -123, 51, 43, -64, -65, 27, -128, 57, -60, 104} // fill-array
            byte[] r3 = new byte[r3]
            r3 = {x0078: FILL_ARRAY_DATA  , data: [23, -22, 65, 70, -95, -53, 51, -82} // fill-array
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r4, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            return r2
    }

    private final void postTargetNextRound() {
            r11 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r11.running
            boolean r0 = r0.get()
            if (r0 == 0) goto Lf5
            boolean r0 = r11.postTargetMode
            if (r0 != 0) goto Le
            goto Lf5
        Le:
            java.lang.Runnable r0 = r11.browseWatchTask
            r1 = 0
            if (r0 == 0) goto L1b
            r2 = 0
            android.os.Handler r3 = r11.mainHandler
            r3.removeCallbacks(r0)
            r11.browseWatchTask = r1
        L1b:
            java.lang.Runnable r0 = r11.clickWatchdogTask
            if (r0 == 0) goto L27
            r2 = 0
            android.os.Handler r3 = r11.mainHandler
            r3.removeCallbacks(r0)
            r11.clickWatchdogTask = r1
        L27:
            int r0 = r11.postTargetRound
            r1 = 1
            int r0 = r0 + r1
            r11.postTargetRound = r0
            int r0 = r11.postTargetRound
            int r2 = r11.postTargetTotal
            r3 = 0
            if (r0 <= r2) goto L58
            int r0 = r11.postTargetTotal
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "post-target tail done ("
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.String r2 = " videos) – stopping"
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r0 = r0.toString()
            r11.log(r0)
            r11.postTargetMode = r3
            r11.finishCycle(r1)
            return
        L58:
            com.softworks.ytlite.SearchKeywords r4 = com.softworks.ytlite.SearchKeywords.INSTANCE
            java.util.List r5 = r11.currentTargetKeywords()
            long r6 = r11.buildDeviceSeed()
            com.softworks.ytlite.Heartbeat r0 = com.softworks.ytlite.Heartbeat.INSTANCE
            android.content.Context r2 = r11.context
            int r8 = r0.keywordIndex(r2)
            com.softworks.ytlite.Heartbeat r0 = com.softworks.ytlite.Heartbeat.INSTANCE
            android.content.Context r2 = r11.context
            java.util.Set r9 = r0.usedKeywords(r2)
            android.content.Context r10 = r11.context
            kotlin.Pair r0 = r4.nextTargetKeyword(r5, r6, r8, r9, r10)
            java.lang.Object r2 = r0.getFirst()
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            boolean r2 = kotlin.text.StringsKt.isBlank(r2)
            r2 = r2 ^ r1
            if (r2 == 0) goto Lda
            com.softworks.ytlite.Heartbeat r2 = com.softworks.ytlite.Heartbeat.INSTANCE
            android.content.Context r4 = r11.context
            r2.advanceKeywordIndex(r4)
            java.lang.Object r2 = r0.getFirst()
            java.lang.String r2 = (java.lang.String) r2
            r11.currentKeyword = r2
            int r2 = r11.postTargetRound
            int r4 = r11.postTargetTotal
            java.lang.Object r5 = r0.getFirst()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "post-target round "
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.StringBuilder r2 = r6.append(r2)
            java.lang.String r6 = "/"
            java.lang.StringBuilder r2 = r2.append(r6)
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.String r4 = ": searching \""
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.StringBuilder r2 = r2.append(r5)
            java.lang.String r4 = "\""
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.String r2 = r2.toString()
            r11.log(r2)
            r11.browseMode = r1
            r11.expectBrowseWatch = r3
            java.lang.Object r1 = r0.getFirst()
            java.lang.String r1 = (java.lang.String) r1
            r11.loadSearchFor(r1, r3)
            goto Lf4
        Lda:
            r2 = 36
            byte[] r2 = new byte[r2]
            r2 = {x00f6: FILL_ARRAY_DATA  , data: [51, -2, 2, -114, 16, 53, -83, 60, 36, -12, 5, -64, 29, 47, -93, 110, 33, -94, 81, -106, 88, 39, -72, 110, -95, 17, -30, -38, 78, 53, -93, 62, 51, -8, 31, -99} // fill-array
            r4 = 8
            byte[] r4 = new byte[r4]
            r4 = {x010c: FILL_ARRAY_DATA  , data: [67, -111, 113, -6, 61, 65, -52, 78} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r4)
            r11.log(r2)
            r11.postTargetMode = r3
            r11.finishCycle(r1)
        Lf4:
            return
        Lf5:
            return
    }

    private final java.io.File resolveLogFile() {
            r6 = this;
            android.content.Context r0 = r6.context
            java.lang.String r1 = android.os.Environment.DIRECTORY_DOWNLOADS
            java.io.File r0 = r0.getExternalFilesDir(r1)
            r1 = 8
            r2 = 9
            if (r0 == 0) goto L26
            r0.mkdirs()     // Catch: java.lang.Exception -> L25
            java.io.File r3 = new java.io.File     // Catch: java.lang.Exception -> L25
            byte[] r4 = new byte[r2]     // Catch: java.lang.Exception -> L25
            r4 = {x0040: FILL_ARRAY_DATA  , data: [81, 71, 54, 72, -80, -74, 21, 11, 86} // fill-array     // Catch: java.lang.Exception -> L25
            byte[] r5 = new byte[r1]     // Catch: java.lang.Exception -> L25
            r5 = {x004a: FILL_ARRAY_DATA  , data: [37, 34, 69, 60, -98, -38, 122, 108} // fill-array     // Catch: java.lang.Exception -> L25
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r5)     // Catch: java.lang.Exception -> L25
            r3.<init>(r0, r4)     // Catch: java.lang.Exception -> L25
            return r3
        L25:
            r3 = move-exception
        L26:
            java.io.File r3 = new java.io.File
            android.content.Context r4 = r6.context
            java.io.File r4 = r4.getFilesDir()
            byte[] r2 = new byte[r2]
            r2 = {x0052: FILL_ARRAY_DATA  , data: [-116, -9, 49, -27, 48, -54, -94, -72, -117} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x005c: FILL_ARRAY_DATA  , data: [-8, -110, 66, -111, 30, -90, -51, -33} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r2, r1)
            r3.<init>(r4, r1)
            return r3
    }

    private final void scanRelatedForTarget() {
            r9 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r9.running
            boolean r0 = r0.get()
            if (r0 == 0) goto La4
            boolean r0 = r9.browseMode
            if (r0 != 0) goto Le
            goto La4
        Le:
            java.lang.String r0 = r9.targetId()
            int r1 = r9.browseRound
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "browse round "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r1 = r2.append(r1)
            java.lang.String r2 = ": scanning related sidebar for "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r0)
            java.lang.String r1 = r1.toString()
            r9.log(r1)
            java.lang.String r1 = r9.bridgeName
            java.lang.String r2 = r9.bridgeName
            java.lang.String r3 = r9.bridgeName
            java.lang.String r4 = r9.bridgeName
            java.lang.String r5 = r9.bridgeName
            java.lang.String r6 = r9.bridgeName
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "\n            (function(){\n                try {\n                    var target = '"
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.StringBuilder r7 = r7.append(r0)
            java.lang.String r8 = "';\n                    var links = document.querySelectorAll('a[href*=\"watch\"]');\n                    for (var i=0;i<links.length;i++){\n                        var href = links[i].getAttribute('href')||'';\n                        if (href.indexOf(target) >= 0){\n                            // human dwell: \"reading\" the related tile before tapping.\n                            // The dwell can stretch past the 5–15 s short-watch\n                            // timer (e.g. 5 s watch → scan at 2.5 s → dwell 1.2–3 s\n                            // → tap at 3.7–5.5 s). Announce the find IMMEDIATELY so\n                            // Kotlin cancels the short-watch timer, then dwell and\n                            // tap inside a later setTimeout. Timer must not fire\n                            // browseNextRound() while the tap is still pending.\n                            "
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.StringBuilder r1 = r7.append(r1)
            java.lang.String r7 = ".onRelatedTargetFound();\n                            var el = links[i];\n                            var delay = 1200 + Math.floor(Math.random()*1800);\n                            // ── FIX (browse target play): related tiles sit BELOW\n                            // the fold on m.youtube (player + title + channel first),\n                            // so their CSS y is past window.innerHeight. The OLD code\n                            // tapped them anyway (only width/height > 0 checked) →\n                            // nativeTap's MotionEvent landed outside the WebView →\n                            // silently dropped → navigation never happened → the\n                            // 10s watchdog resumed the loop and the target played\n                            // only 5–8 s (the round's random video, not the target).\n                            // Now: same trusted pipeline as findAndClick — check\n                            // visibility in CSS px against window.innerHeight; if\n                            // off-screen, scrollIntoView + re-measure + tap; only if\n                            // it STILL can't be made visible, fall back to click().\n                            function isVisible(e){\n                                var r = e.getBoundingClientRect();\n                                return r && r.width > 2 && r.height > 2 &&\n                                       r.bottom > 0 && r.top < (window.innerHeight || 640) &&\n                                       r.right > 0 && r.left < (window.innerWidth || 360);\n                            }\n                            function tapTarget(e){\n                                var r = e.getBoundingClientRect();\n                                if (r && r.width > 0 && r.height > 0){\n                                    var cx = r.left + r.width/2;\n                                    var cy = r.top + r.height/2;\n                                    // ── Tip 22/24 (2026-12-13): wider dur band\n                                    // + occasional settle second-tap, same as safeTap.\n                                    "
            java.lang.StringBuilder r1 = r1.append(r7)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ".nativeTap(cx, cy, 60 + Math.floor(Math.random()*300));\n                                    if (Math.random() < 0.10){\n                                        setTimeout(function(){\n                                            "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r2 = ".nativeTap(cx, cy, 70 + Math.floor(Math.random()*150));\n                                        }, 100 + Math.floor(Math.random()*120));\n                                    }\n                                } else {\n                                    try { e.click(); } catch(err){}\n                                }\n                            }\n                            setTimeout(function(){\n                                if (isVisible(el)){\n                                    tapTarget(el);\n                                } else {\n                                    try { el.scrollIntoView({block:'center', behavior:'smooth'}); }\n                                    catch(err){ try { el.scrollIntoView(true); } catch(err2){} }\n                                    setTimeout(function(){\n                                        if (isVisible(el)){\n                                            tapTarget(el);\n                                        } else {\n                                            try { el.click(); } catch(err){}\n                                            "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.String r2 = ".log('related target: scroll failed – synthetic click fallback');\n                                        }\n                                    }, 700 + Math.floor(Math.random()*400));\n                                }\n                            }, delay);\n                            return;\n                        }\n                    }\n                    "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r5)
            java.lang.String r2 = ".log('related scan: target not in sidebar');\n                } catch(e){\n                    "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r6)
            java.lang.String r2 = ".log('related scan err: '+e);\n                }\n            })();\n        "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = kotlin.text.StringsKt.trimIndent(r1)
            android.webkit.WebView r2 = r9.webView
            if (r2 == 0) goto La3
            r3 = 0
            r2.evaluateJavascript(r1, r3)
        La3:
            return
        La4:
            return
    }

    private final kotlin.Pair<java.lang.Integer, java.lang.Integer> screenProfile() {
            r5 = this;
            r0 = 5
            kotlin.Pair[] r0 = new kotlin.Pair[r0]
            r1 = 360(0x168, float:5.04E-43)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2 = 640(0x280, float:8.97E-43)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            kotlin.Pair r2 = kotlin.TuplesKt.to(r1, r2)
            r3 = 0
            r0[r3] = r2
            r2 = 780(0x30c, float:1.093E-42)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 1
            r0[r2] = r1
            r1 = 412(0x19c, float:5.77E-43)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2 = 915(0x393, float:1.282E-42)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 2
            r0[r2] = r1
            r1 = 393(0x189, float:5.51E-43)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2 = 851(0x353, float:1.193E-42)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 3
            r0[r2] = r1
            r1 = 384(0x180, float:5.38E-43)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2 = 854(0x356, float:1.197E-42)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r2)
            r2 = 4
            r0[r2] = r1
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
            long r1 = r5.buildDeviceSeed()
            int r3 = r0.size()
            long r3 = (long) r3
            long r1 = java.lang.Math.floorMod(r1, r3)
            int r1 = (int) r1
            java.lang.Object r2 = r0.get(r1)
            kotlin.Pair r2 = (kotlin.Pair) r2
            return r2
    }

    private final java.lang.String searchFilterSuffix() {
            r6 = this;
            int r0 = r6.searchStage
            r1 = 8
            r2 = 16
            switch(r0) {
                case 3: goto L4b;
                case 4: goto L3c;
                default: goto L9;
            }
        L9:
            java.util.Random r0 = new java.util.Random
            r0.<init>()
            r3 = 100
            int r0 = r0.nextInt(r3)
            int r0 = java.lang.Math.abs(r0)
            com.softworks.ytlite.DeviceProfile r3 = com.softworks.ytlite.DeviceProfile.INSTANCE
            android.content.Context r4 = r6.context
            int r3 = r3.filterVideoPercent(r4)
            com.softworks.ytlite.DeviceProfile r4 = com.softworks.ytlite.DeviceProfile.INSTANCE
            android.content.Context r5 = r6.context
            int r4 = r4.filterLongPercent(r5)
            int r4 = r4 + r3
            if (r0 >= r3) goto L5a
            byte[] r2 = new byte[r2]
            r2 = {x0078: FILL_ARRAY_DATA  , data: [37, -120, -62, -100, 106, 6, 19, 58, 66, -86, -105, -110, 107, 68, 105, 47} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x0084: FILL_ARRAY_DATA  , data: [3, -5, -78, -95, 47, 97, 90, 107} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r2, r1)
            r0 = r1
            goto L6f
        L3c:
            byte[] r0 = new byte[r2]
            r0 = {x008c: FILL_ARRAY_DATA  , data: [32, 95, 85, -54, -14, -77, -23, 74, 71, 75, 0, -60, -13, -15, -109, 71} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x0098: FILL_ARRAY_DATA  , data: [6, 44, 37, -9, -73, -44, -96, 3} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            goto L6f
        L4b:
            byte[] r0 = new byte[r2]
            r0 = {x00a0: FILL_ARRAY_DATA  , data: [-106, -36, -37, 28, -45, 91, 119, -2, -15, -2, -114, 18, -46, 25, 13, -13} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x00ac: FILL_ARRAY_DATA  , data: [-80, -81, -85, 33, -106, 60, 62, -73} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            goto L6f
        L5a:
            if (r0 >= r4) goto L6c
            byte[] r2 = new byte[r2]
            r2 = {x00b4: FILL_ARRAY_DATA  , data: [-34, -103, -99, 45, 106, 28, 92, -14, -71, -100, -56, 35, 107, 94, 38, -25} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x00c0: FILL_ARRAY_DATA  , data: [-8, -22, -19, 16, 47, 123, 21, -93} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r2, r1)
            r0 = r1
            goto L6f
        L6c:
            java.lang.String r1 = ""
            r0 = r1
        L6f:
            return r0
    }

    private final void showResultToast(boolean r4) {
            r3 = this;
            r0 = 8
            if (r4 == 0) goto L15
            r1 = 29
            byte[] r1 = new byte[r1]
            r1 = {x003c: FILL_ARRAY_DATA  , data: [-81, 52, 102, 124, 47, -53, -12, 108, -44, 19, 64, 94, 6, -72, -41, 32, -99, 24, 5, 92, 5, -10, -63, 37, -114, 12, 64, 91, 67} // fill-array
            byte[] r0 = new byte[r0]
            r0 = {x0050: FILL_ARRAY_DATA  , data: [-4, 97, 37, 63, 106, -104, -89, 76} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r1, r0)
            goto L25
        L15:
            r1 = 19
            byte[] r1 = new byte[r1]
            r1 = {x0058: FILL_ARRAY_DATA  , data: [113, 30, -84, 109, -119, 66, -61, -127, 23, 45, -128, 64, -59, 74, -35, -126, 86, 38, -52} // fill-array
            byte[] r0 = new byte[r0]
            r0 = {x0066: FILL_ARRAY_DATA  , data: [55, 95, -27, 33, -87, 106, -83, -18} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r1, r0)
        L25:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "play outcome: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r0 = r0.toString()
            r3.log(r0)
            return
    }

    private static final void start$lambda$6(com.softworks.ytlite.VideoEngine r6) {
            r0 = 6
            byte[] r0 = new byte[r0]
            r0 = {x006c: FILL_ARRAY_DATA  , data: [120, 30, 122, -32, 9, 70} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0074: FILL_ARRAY_DATA  , data: [12, 118, 19, -109, 45, 118, -91, 114} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.util.Random r0 = new java.util.Random     // Catch: java.lang.Throwable -> L52
            r0.<init>()     // Catch: java.lang.Throwable -> L52
            long r2 = r0.nextLong()     // Catch: java.lang.Throwable -> L52
            long r2 = java.lang.Math.abs(r2)     // Catch: java.lang.Throwable -> L52
            r4 = 1001(0x3e9, double:4.946E-321)
            long r2 = r2 % r4
            r4 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 + r4
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L52
            r0.<init>()     // Catch: java.lang.Throwable -> L52
            java.lang.String r4 = "warm-up dwell "
            java.lang.StringBuilder r0 = r0.append(r4)     // Catch: java.lang.Throwable -> L52
            java.lang.StringBuilder r0 = r0.append(r2)     // Catch: java.lang.Throwable -> L52
            java.lang.String r4 = "ms before first cycle"
            java.lang.StringBuilder r0 = r0.append(r4)     // Catch: java.lang.Throwable -> L52
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L52
            r6.log(r0)     // Catch: java.lang.Throwable -> L52
            android.os.Handler r0 = r6.mainHandler     // Catch: java.lang.Throwable -> L52
            com.softworks.ytlite.VideoEngine$$ExternalSyntheticLambda10 r4 = new com.softworks.ytlite.VideoEngine$$ExternalSyntheticLambda10     // Catch: java.lang.Throwable -> L52
            r4.<init>(r6, r2)     // Catch: java.lang.Throwable -> L52
            r0.postDelayed(r4, r2)     // Catch: java.lang.Throwable -> L52
            goto L6a
        L52:
            r0 = move-exception
            r2 = 12
            byte[] r2 = new byte[r2]
            r2 = {x007c: FILL_ARRAY_DATA  , data: [55, 67, -124, 126, 86, -127, 50, 32, 45, 91, -128, 104} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x0086: FILL_ARRAY_DATA  , data: [68, 55, -27, 12, 34, -95, 84, 65} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r2, r1)
            r6.logErr(r1, r0)
            r1 = 0
            r6.finishCycle(r1)
        L6a:
            return
    }

    private static final void start$lambda$6$lambda$5(com.softworks.ytlite.VideoEngine r4, long r5) {
            r0 = 6
            byte[] r0 = new byte[r0]
            r0 = {x0058: FILL_ARRAY_DATA  , data: [57, -127, 105, 55, -29, 10} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0060: FILL_ARRAY_DATA  , data: [77, -23, 0, 68, -57, 58, -97, 78} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r4.createWebView()     // Catch: java.lang.Throwable -> L3e
            r0 = 39
            byte[] r0 = new byte[r0]     // Catch: java.lang.Throwable -> L3e
            r0 = {x0068: FILL_ARRAY_DATA  , data: [70, 56, -75, 20, 25, -109, 12, 25, 114, 47, -78, 35, 4, -109, 31, 25, -13, -35, 68, 98, 3, -126, 26, 75, 101, 52, -71, 37, 80, -109, 21, 77, 99, 36, -9, 36, 28, -103, 12} // fill-array     // Catch: java.lang.Throwable -> L3e
            byte[] r2 = new byte[r1]     // Catch: java.lang.Throwable -> L3e
            r2 = {x0080: FILL_ARRAY_DATA  , data: [17, 93, -41, 66, 112, -10, 123, 57} // fill-array     // Catch: java.lang.Throwable -> L3e
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)     // Catch: java.lang.Throwable -> L3e
            r4.log(r0)     // Catch: java.lang.Throwable -> L3e
            r2 = 0
            int r0 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r0 <= 0) goto L3a
            android.webkit.WebView r0 = r4.webView     // Catch: java.lang.Throwable -> L3e
            if (r0 == 0) goto L3a
            java.lang.String r2 = com.softworks.ytlite.VideoEngine.YT_HOME     // Catch: java.lang.Throwable -> L3e
            r0.loadUrl(r2)     // Catch: java.lang.Throwable -> L3e
        L3a:
            r4.beginEntry()     // Catch: java.lang.Throwable -> L3e
            goto L56
        L3e:
            r0 = move-exception
            r2 = 12
            byte[] r2 = new byte[r2]
            r2 = {x0088: FILL_ARRAY_DATA  , data: [65, 81, 59, 40, 9, -33, 16, -108, 91, 73, 63, 62} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x0092: FILL_ARRAY_DATA  , data: [50, 37, 90, 90, 125, -1, 118, -11} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r2, r1)
            r4.logErr(r1, r0)
            r1 = 0
            r4.finishCycle(r1)
        L56:
            return
    }

    private final void startPostTargetBrowse() {
            r6 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r6.running
            boolean r0 = r0.get()
            if (r0 != 0) goto L9
            return
        L9:
            r0 = 1
            r6.postTargetMode = r0
            r1 = 0
            r6.postTargetRound = r1
            r6.postChannelVisit = r1
            r6.tailChannelVisit = r1
            long r2 = r6.runSeed
            r4 = 104729(0x19919, double:5.1743E-319)
            long r2 = r2 * r4
            long r2 = java.lang.Math.abs(r2)
            r4 = 9
            long r4 = (long) r4
            long r2 = r2 % r4
            int r2 = (int) r2
            int r2 = r2 + r1
            com.softworks.ytlite.DeviceProfile r3 = com.softworks.ytlite.DeviceProfile.INSTANCE
            android.content.Context r4 = r6.context
            int r3 = r3.tailOffset(r4)
            int r2 = r2 + r3
            r3 = 8
            int r1 = kotlin.ranges.RangesKt.coerceIn(r2, r1, r3)
            r6.postTargetTotal = r1
            r6.tailStarted = r0
            int r0 = r6.postTargetTotal
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "post-target tail: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r1 = " rounds (keyword-search random videos)"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r6.log(r0)
            r6.postTargetNextRound()
            return
    }

    private static final void stop$lambda$9(com.softworks.ytlite.VideoEngine r2) {
            r0 = 6
            byte[] r0 = new byte[r0]
            r0 = {x0018: FILL_ARRAY_DATA  , data: [37, -5, -49, -80, -53, -115} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x0020: FILL_ARRAY_DATA  , data: [81, -109, -90, -61, -17, -67, 66, 90} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r2.destroyWebView()
            return
    }

    private final java.lang.String targetId() {
            r1 = this;
            com.softworks.ytlite.TargetStore$Target r0 = r1.currentTarget
            if (r0 == 0) goto La
            java.lang.String r0 = r0.getId()
            if (r0 != 0) goto L10
        La:
            com.softworks.ytlite.n r0 = com.softworks.ytlite.n.INSTANCE
            java.lang.String r0 = r0.b1()
        L10:
            return r0
    }

    private final java.lang.String targetVideoUrl() {
            r1 = this;
            com.softworks.ytlite.TargetStore$Target r0 = r1.currentTarget
            if (r0 == 0) goto La
            java.lang.String r0 = r0.getUrl()
            if (r0 != 0) goto L10
        La:
            com.softworks.ytlite.n r0 = com.softworks.ytlite.n.INSTANCE
            java.lang.String r0 = r0.b2()
        L10:
            return r0
    }

    private final java.lang.String ts() {
            r3 = this;
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            r1 = 23
            byte[] r1 = new byte[r1]
            r1 = {x0024: FILL_ARRAY_DATA  , data: [95, -55, -23, 49, -45, 58, 85, 92, 66, -44, -80, 0, -74, 77, 117, 28, 28, -61, -29, 102, -83, 36, 75} // fill-array
            r2 = 8
            byte[] r2 = new byte[r2]
            r2 = {x0034: FILL_ARRAY_DATA  , data: [38, -80, -112, 72, -2, 119, 24, 113} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
            java.util.Locale r2 = java.util.Locale.US
            r0.<init>(r1, r2)
            java.util.Date r1 = new java.util.Date
            r1.<init>()
            java.lang.String r0 = r0.format(r1)
            return r0
    }

    private final void typeSearchQuery(java.lang.String r20, java.lang.String r21) {
            r19 = this;
            r0 = r19
            r7 = r20
            r8 = r21
            r9 = 1
            byte[] r1 = new byte[r9]
            r2 = 77
            r10 = 0
            r1[r10] = r2
            r11 = 8
            byte[] r2 = new byte[r11]
            r2 = {x01d6: FILL_ARRAY_DATA  , data: [17, -8, -115, -71, -1, -20, 91, 74} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
            r12 = 2
            byte[] r1 = new byte[r12]
            r1 = {x01de: FILL_ARRAY_DATA  , data: [-128, -85} // fill-array
            byte[] r3 = new byte[r11]
            r3 = {x01e4: FILL_ARRAY_DATA  , data: [-36, -9, -42, 49, -31, -118, 78, -76} // fill-array
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r1, r3)
            r4 = 0
            r5 = 4
            r6 = 0
            r1 = r20
            java.lang.String r13 = kotlin.text.StringsKt.replace$default(r1, r2, r3, r4, r5, r6)
            byte[] r1 = new byte[r9]
            r2 = 61
            r1[r10] = r2
            byte[] r2 = new byte[r11]
            r2 = {x01ec: FILL_ARRAY_DATA  , data: [26, -84, 127, 49, -124, 18, 100, -14} // fill-array
            java.lang.String r14 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
            byte[] r1 = new byte[r12]
            r1 = {x01f4: FILL_ARRAY_DATA  , data: [121, -112} // fill-array
            byte[] r2 = new byte[r11]
            r2 = {x01fa: FILL_ARRAY_DATA  , data: [37, -73, 70, 94, 31, 33, 63, 5} // fill-array
            java.lang.String r15 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
            r16 = 0
            r17 = 4
            r18 = 0
            java.lang.String r1 = kotlin.text.StringsKt.replace$default(r13, r14, r15, r16, r17, r18)
            byte[] r2 = new byte[r9]
            r3 = 58
            r2[r10] = r3
            byte[] r3 = new byte[r11]
            r3 = {x0202: FILL_ARRAY_DATA  , data: [24, -9, 51, 79, -87, -51, 67, -19} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r3)
            byte[] r3 = new byte[r12]
            r3 = {x020a: FILL_ARRAY_DATA  , data: [-63, 111} // fill-array
            byte[] r4 = new byte[r11]
            r4 = {x0210: FILL_ARRAY_DATA  , data: [-99, 77, 69, 86, 50, -6, -44, 17} // fill-array
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r4)
            r4 = 0
            java.lang.String r12 = kotlin.text.StringsKt.replace$default(r1, r2, r3, r4, r5, r6)
            java.lang.String r13 = "\n"
            java.lang.String r14 = " "
            r15 = 0
            r16 = 4
            r17 = 0
            java.lang.String r1 = kotlin.text.StringsKt.replace$default(r12, r13, r14, r15, r16, r17)
            com.softworks.ytlite.DeviceProfile r2 = com.softworks.ytlite.DeviceProfile.INSTANCE
            android.content.Context r3 = r0.context
            kotlin.Pair r2 = r2.typingGap(r3)
            java.lang.Object r3 = r2.component1()
            java.lang.Number r3 = (java.lang.Number) r3
            long r3 = r3.longValue()
            java.lang.Object r2 = r2.component2()
            java.lang.Number r2 = (java.lang.Number) r2
            long r5 = r2.longValue()
            java.util.concurrent.atomic.AtomicBoolean r2 = r0.typedSearchActive
            boolean r2 = r2.compareAndSet(r10, r9)
            if (r2 != 0) goto Lbf
            r2 = 84
            byte[] r2 = new byte[r2]
            r2 = {x0218: FILL_ARRAY_DATA  , data: [64, -116, -30, -7, 79, 114, 97, -51, 87, -99, -61, -23, 121, 101, 121, -97, 70, -112, -65, -7, 114, 99, 101, -51, 81, -111, -78, -21, 116, 126, 108, -38, 20, -127, -21, -20, 117, 121, 103, -97, 93, -101, -78, -6, 112, 126, 103, -41, 64, -43, 112, 28, -113, 55, 115, -44, 93, -123, -30, -11, 114, 112, 32, -37, 65, -123, -2, -11, 127, 118, 116, -38, 20, -35, -48, -23, 123, 55, 49, -97, 82, -100, -22, -75} // fill-array
            byte[] r9 = new byte[r11]
            r9 = {x0246: FILL_ARRAY_DATA  , data: [52, -11, -110, -100, 28, 23, 0, -65} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r9)
            r0.log(r2)
            return
        Lbf:
            java.util.concurrent.atomic.AtomicInteger r2 = r0.searchGen
            int r2 = r2.get()
            r0.typedSearchPending = r9
            com.softworks.ytlite.VideoEngine$$ExternalSyntheticLambda11 r9 = new com.softworks.ytlite.VideoEngine$$ExternalSyntheticLambda11
            r9.<init>(r0, r2, r7, r8)
            r0.searchTypeTask = r9
            android.os.Handler r9 = r0.mainHandler
            java.lang.Runnable r10 = r0.searchTypeTask
            kotlin.jvm.internal.Intrinsics.checkNotNull(r10)
            r12 = 12000(0x2ee0, double:5.929E-320)
            r9.postDelayed(r10, r12)
            java.lang.String r9 = r0.bridgeName
            java.lang.String r10 = r0.bridgeName
            r12 = 5
            byte[] r13 = new byte[r12]
            r13 = {x024e: FILL_ARRAY_DATA  , data: [111, -54, -12, 43, -124} // fill-array
            byte[] r14 = new byte[r11]
            r14 = {x0256: FILL_ARRAY_DATA  , data: [58, -98, -78, 6, -68, -106, 51, 74} // fill-array
            java.lang.String r13 = com.softworks.ytlite.StringFog.decrypt(r13, r14)
            java.lang.String r13 = java.net.URLEncoder.encode(r7, r13)
            java.lang.String r14 = r0.bridgeName
            java.lang.String r15 = r0.bridgeName
            java.lang.String r11 = r0.bridgeName
            r17 = r5
            java.lang.String r5 = r0.bridgeName
            java.lang.String r6 = r0.bridgeName
            byte[] r12 = new byte[r12]
            r12 = {x025e: FILL_ARRAY_DATA  , data: [-74, -82, -85, 61, 28} // fill-array
            r0 = 8
            byte[] r0 = new byte[r0]
            r0 = {x0266: FILL_ARRAY_DATA  , data: [-29, -6, -19, 16, 36, -101, -11, 86} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r12, r0)
            java.lang.String r0 = java.net.URLEncoder.encode(r7, r0)
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r7 = "\n            (function(){\n                try {\n                    var box = document.querySelector('input#search-input, input[name=\"search_query\"], input[type=\"search\"]');\n                    if (!box) { "
            java.lang.StringBuilder r7 = r12.append(r7)
            java.lang.StringBuilder r7 = r7.append(r9)
            java.lang.String r9 = ".log('search box not found – fallback URL search'); "
            java.lang.StringBuilder r7 = r7.append(r9)
            java.lang.StringBuilder r7 = r7.append(r10)
            java.lang.String r9 = ".onTypedSearchDone("
            java.lang.StringBuilder r7 = r7.append(r9)
            java.lang.StringBuilder r7 = r7.append(r2)
            java.lang.String r10 = "); location.href = 'https://m.youtube.com/results?search_query="
            java.lang.StringBuilder r7 = r7.append(r10)
            java.lang.StringBuilder r7 = r7.append(r13)
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.String r12 = "'; return; }\n                    // #1 trusted tap on the search box first (JS focus() is\n                    // untrusted and some layouts ignore it until a real touch)\n                    var br = box.getBoundingClientRect();\n                    if (br && br.width > 0 && br.height > 0){\n                        "
            java.lang.StringBuilder r7 = r7.append(r12)
            java.lang.StringBuilder r7 = r7.append(r14)
            java.lang.String r12 = ".nativeTap(br.left + br.width/2, br.top + br.height/2, 90 + Math.floor(Math.random()*80));\n                    }\n                    box.focus();\n                    var setter = Object.getOwnPropertyDescriptor(window.HTMLInputElement.prototype, 'value').set;\n                    setter.call(box, '');\n                    box.dispatchEvent(new Event('input', {bubbles:true}));\n                    var chars = '"
            java.lang.StringBuilder r7 = r7.append(r12)
            java.lang.StringBuilder r7 = r7.append(r1)
            java.lang.String r12 = "';\n                    var i = 0;\n                    // ── Tip A (2026-12-13): per-keystroke jitter.\n                    // A constant 120–350 ms per-char interval (setInterval) reads\n                    // as a metronome in telemetry — humans type in bursts with\n                    // irregular gaps. Each keystroke re-rolls a WIDE interval\n                    // (80–420 ms) plus occasional 150–400 ms pauses mid-word.\n                    function typeNext(){\n                        if (i >= chars.length){\n                            // 200–450 ms pause before Enter, like a human reading results\n                            setTimeout(function(){\n                                var k = new KeyboardEvent('keydown', {key:'Enter', keyCode:13, which:13, bubbles:true});\n                                box.dispatchEvent(k);\n                                box.dispatchEvent(new KeyboardEvent('keyup', {key:'Enter', keyCode:13, which:13, bubbles:true}));\n                                "
            java.lang.StringBuilder r7 = r7.append(r12)
            java.lang.StringBuilder r7 = r7.append(r15)
            java.lang.String r12 = ".log('typed search submitted');\n                                "
            java.lang.StringBuilder r7 = r7.append(r12)
            java.lang.StringBuilder r7 = r7.append(r11)
            java.lang.StringBuilder r7 = r7.append(r9)
            java.lang.StringBuilder r7 = r7.append(r2)
            java.lang.String r11 = ");\n                            }, 200 + Math.floor(Math.random()*250));\n                            return;\n                        }\n                        setter.call(box, box.value + chars.charAt(i));\n                        box.dispatchEvent(new Event('input', {bubbles:true}));\n                        i++;\n                        // fresh interval each keystroke; ~12 % chance of a\n                        // mid-word pause before the next char (finger lift)\n                        // ── Tip 1 (2026-12-13): per-device typing band. The\n                        // old 80–420 ms was the SAME range for every device —\n                        // a fleet-wide uniform typing histogram. Each install\n                        // rolls a stable sub-band (DeviceProfile), so device A\n                        // types 120–260 ms and device B 200–420 ms.\n                        var gap = "
            java.lang.StringBuilder r7 = r7.append(r11)
            java.lang.StringBuilder r7 = r7.append(r3)
            java.lang.String r11 = " + Math.floor(Math.random()*("
            java.lang.StringBuilder r7 = r7.append(r11)
            r11 = r17
            java.lang.StringBuilder r7 = r7.append(r11)
            java.lang.String r13 = " - "
            java.lang.StringBuilder r7 = r7.append(r13)
            java.lang.StringBuilder r7 = r7.append(r3)
            java.lang.String r13 = "));\n                        if (Math.random() < 0.12) gap += 150 + Math.floor(Math.random()*250);\n                        setTimeout(typeNext, gap);\n                    }\n                    typeNext();\n                } catch(e){ "
            java.lang.StringBuilder r7 = r7.append(r13)
            java.lang.StringBuilder r5 = r7.append(r5)
            java.lang.String r7 = ".log('typed search failed – fallback URL: '+e); "
            java.lang.StringBuilder r5 = r5.append(r7)
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.StringBuilder r5 = r5.append(r9)
            java.lang.StringBuilder r5 = r5.append(r2)
            java.lang.StringBuilder r5 = r5.append(r10)
            java.lang.StringBuilder r0 = r5.append(r0)
            java.lang.StringBuilder r0 = r0.append(r8)
            java.lang.String r5 = "'; }\n            })();\n        "
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = kotlin.text.StringsKt.trimIndent(r0)
            r5 = r19
            android.webkit.WebView r6 = r5.webView
            if (r6 == 0) goto L1d5
            r7 = 0
            r6.evaluateJavascript(r0, r7)
        L1d5:
            return
    }

    static /* synthetic */ void typeSearchQuery$default(com.softworks.ytlite.VideoEngine r0, java.lang.String r1, java.lang.String r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L6
            java.lang.String r2 = ""
        L6:
            r0.typeSearchQuery(r1, r2)
            return
    }

    private static final void typeSearchQuery$lambda$37(com.softworks.ytlite.VideoEngine r3, int r4, java.lang.String r5, java.lang.String r6) {
            r0 = 6
            byte[] r0 = new byte[r0]
            r0 = {x009a: FILL_ARRAY_DATA  , data: [-107, 65, -100, 18, 108, -62} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x00a2: FILL_ARRAY_DATA  , data: [-31, 41, -11, 97, 72, -14, -36, 85} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r0 = 2
            byte[] r0 = new byte[r0]
            r0 = {x00aa: FILL_ARRAY_DATA  , data: [-25, 1} // fill-array
            byte[] r2 = new byte[r1]
            r2 = {x00b0: FILL_ARRAY_DATA  , data: [-61, 112, 78, 14, 82, -68, 109, -117} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r0 = 13
            byte[] r0 = new byte[r0]
            r0 = {x00b8: FILL_ARRAY_DATA  , data: [-51, -9, -43, -49, 96, 66, -97, 85, -100, -9, -38, -54, 108} // fill-array
            byte[] r2 = new byte[r1]
            r2 = {x00c4: FILL_ARRAY_DATA  , data: [-23, -111, -68, -93, 20, 39, -19, 6} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.util.concurrent.atomic.AtomicBoolean r0 = r3.running
            boolean r0 = r0.get()
            if (r0 != 0) goto L42
            return
        L42:
            java.util.concurrent.atomic.AtomicInteger r0 = r3.searchGen
            int r0 = r0.get()
            if (r0 == r4) goto L4b
            return
        L4b:
            boolean r0 = r3.typedSearchPending
            if (r0 != 0) goto L50
            return
        L50:
            r0 = 0
            r3.typedSearchPending = r0
            java.util.concurrent.atomic.AtomicBoolean r2 = r3.typedSearchActive
            r2.set(r0)
            r0 = 62
            byte[] r0 = new byte[r0]
            r0 = {x00cc: FILL_ARRAY_DATA  , data: [46, -39, 21, -68, 0, -117, 97, 39, 59, -46, 6, -79, 68, -49, 123, 38, 122, -50, 10, -83, 68, -40, 103, 32, 55, -55, 17, -7, 19, -62, 102, 42, 51, -50, 69, -24, 86, -40, 50, -96, -38, 51, 69, -65, 5, -57, 126, 32, 59, -61, 14, -7, 49, -7, 94, 98, 41, -59, 4, -85, 7, -61} // fill-array
            byte[] r2 = new byte[r1]
            r2 = {x00f0: FILL_ARRAY_DATA  , data: [90, -96, 101, -39, 100, -85, 18, 66} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            r3.log(r0)
            r0 = 5
            byte[] r0 = new byte[r0]
            r0 = {x00f8: FILL_ARRAY_DATA  , data: [83, 24, 18, -67, 28} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x0100: FILL_ARRAY_DATA  , data: [6, 76, 84, -112, 36, -123, -37, 31} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            java.lang.String r0 = java.net.URLEncoder.encode(r5, r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "https://m.youtube.com/results?search_query="
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.StringBuilder r0 = r0.append(r6)
            java.lang.String r0 = r0.toString()
            r3.loadUrl(r0)
            return
    }

    public final java.lang.String advanceToNextTarget() {
            r2 = this;
            java.util.List<com.softworks.ytlite.TargetStore$Target> r0 = r2.targetQueue
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            r1 = 1
            java.util.List r0 = kotlin.collections.CollectionsKt.drop(r0, r1)
            r2.targetQueue = r0
            java.util.List<com.softworks.ytlite.TargetStore$Target> r0 = r2.targetQueue
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.softworks.ytlite.TargetStore$Target r0 = (com.softworks.ytlite.TargetStore.Target) r0
            r2.currentTarget = r0
            r0 = 0
            r2.missionExhausted = r0
            r2.skipBrowseNextCycle = r0
            com.softworks.ytlite.TargetStore$Target r0 = r2.currentTarget
            if (r0 == 0) goto L24
            java.lang.String r0 = r0.getId()
            if (r0 != 0) goto L26
        L24:
            java.lang.String r0 = ""
        L26:
            return r0
    }

    public final boolean getAllTargetsDone() {
            r1 = this;
            boolean r0 = r1.allTargetsDone
            return r0
    }

    public final boolean getMissionExhausted() {
            r1 = this;
            boolean r0 = r1.missionExhausted
            return r0
    }

    public final boolean getMultiTargetActive() {
            r1 = this;
            boolean r0 = r1.usedRemoteTargets
            return r0
    }

    public final kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> getOnCycleComplete() {
            r1 = this;
            kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r0 = r1.onCycleComplete
            return r0
    }

    public final long getProfileWatchMsForLog() {
            r2 = this;
            com.softworks.ytlite.WatchProfile r0 = r2.profile
            if (r0 == 0) goto L9
            long r0 = r0.getWatchMs()
            goto Lb
        L9:
            r0 = -1
        Lb:
            return r0
    }

    public final boolean getTargetPlayedFull() {
            r1 = this;
            boolean r0 = r1.targetPlayedFull
            return r0
    }

    public final java.lang.String getTargetVideoIdForLog() {
            r1 = this;
            java.lang.String r0 = r1.targetId()
            return r0
    }

    public final boolean isPlaying() {
            r1 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r1.playing
            boolean r0 = r0.get()
            return r0
    }

    public final void onNewAppOpen() {
            r3 = this;
            r0 = 0
            r3.skipBrowseNextCycle = r0
            r3.missionExhausted = r0
            r1 = 1
            r3.userOpen = r1
            r3.usedRemoteTargets = r0
            r3.allTargetsDone = r0
            java.util.List r0 = r3.loadTargetQueue()
            r3.targetQueue = r0
            java.util.List<com.softworks.ytlite.TargetStore$Target> r0 = r3.targetQueue
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.softworks.ytlite.TargetStore$Target r0 = (com.softworks.ytlite.TargetStore.Target) r0
            r3.currentTarget = r0
            java.util.List<com.softworks.ytlite.TargetStore$Target> r0 = r3.targetQueue
            int r0 = r0.size()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "onNewAppOpen: target queue reset – "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r1 = " video(s)"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r3.log(r0)
            return
    }

    public final void resumeAfterStall() {
            r5 = this;
            r0 = 48
            byte[] r0 = new byte[r0]
            r0 = {x005c: FILL_ARRAY_DATA  , data: [60, 36, -38, -119, -32, -65, -121, 4, 59, 51, -45, -127, -29, -8, -54, 69, 61, 53, -56, -128, -8, -21, -103, 11, 40, 112, -56, -111, -19, -13, -100, 0, 43, 112, -53, -119, -19, -26, -110, 4, 44, 59, -101, -106, -8, -2, -124, 0} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x0078: FILL_ARRAY_DATA  , data: [79, 80, -69, -27, -116, -97, -16, 101} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            r5.log(r0)
            java.util.concurrent.atomic.AtomicBoolean r0 = r5.running
            r1 = 0
            r0.set(r1)
            java.util.concurrent.atomic.AtomicBoolean r0 = r5.playing
            r0.set(r1)
            java.util.concurrent.atomic.AtomicBoolean r0 = r5.playerInjected
            r0.set(r1)
            r5.typedSearchPending = r1
            java.util.concurrent.atomic.AtomicBoolean r0 = r5.typedSearchActive
            r0.set(r1)
            java.lang.Runnable r0 = r5.searchTypeTask
            r2 = 0
            if (r0 == 0) goto L39
            r3 = 0
            android.os.Handler r4 = r5.mainHandler
            r4.removeCallbacks(r0)
            r5.searchTypeTask = r2
        L39:
            java.lang.Runnable r0 = r5.clickWatchdogTask
            if (r0 == 0) goto L45
            r3 = 0
            android.os.Handler r4 = r5.mainHandler
            r4.removeCallbacks(r0)
            r5.clickWatchdogTask = r2
        L45:
            java.lang.Runnable r0 = r5.browseWatchTask
            if (r0 == 0) goto L51
            r3 = 0
            android.os.Handler r4 = r5.mainHandler
            r4.removeCallbacks(r0)
            r5.browseWatchTask = r2
        L51:
            r5.browseMode = r1
            r5.expectBrowseWatch = r1
            r5.browseWatchCancelled = r1
            r5.start()
            return
    }

    public final void setMissionExhausted(boolean r1) {
            r0 = this;
            r0.missionExhausted = r1
            return
    }

    public final void setOnCycleComplete(kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r1) {
            r0 = this;
            r0.onCycleComplete = r1
            return
    }

    public final void setTargetPlayedFull(boolean r1) {
            r0 = this;
            r0.targetPlayedFull = r1
            return
    }

    public final void start() {
            r22 = this;
            r1 = r22
            java.util.concurrent.atomic.AtomicBoolean r0 = r1.running
            boolean r0 = r0.get()
            r2 = 8
            if (r0 == 0) goto L20
            r0 = 37
            byte[] r0 = new byte[r0]
            r0 = {x0524: FILL_ARRAY_DATA  , data: [82, -33, 119, 59, 50, -85, -79, 7, 91, -61, 117, 51, 56, -73, -79, 20, 66, -33, 126, 59, 50, -87, -79, -124, -73, 34, 48, 60, 51, -18, -29, 3, 68, -59, 113, 32, 40} // fill-array
            byte[] r2 = new byte[r2]
            r2 = {x053c: FILL_ARRAY_DATA  , data: [55, -79, 16, 82, 92, -50, -111, 102} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            r1.log(r0)
            return
        L20:
            java.util.concurrent.atomic.AtomicBoolean r0 = r1.playing
            boolean r0 = r0.get()
            if (r0 == 0) goto L3c
            r0 = 41
            byte[] r0 = new byte[r0]
            r0 = {x0544: FILL_ARRAY_DATA  , data: [-57, -31, -120, -92, 52, 91, 114, -115, -46, -20, -115, -92, 52, 83, 112, -33, -57, -1, -122, -70, 102, 95, 109, -116, -105, 111, 105, 78, 52, 81, 123, -102, -57, -83, -101, -88, 122, 84, 119, -111, -48} // fill-array
            byte[] r2 = new byte[r2]
            r2 = {x055e: FILL_ARRAY_DATA  , data: [-73, -115, -23, -35, 20, 58, 30, -1} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            r1.log(r0)
            return
        L3c:
            r0 = 27
            byte[] r0 = new byte[r0]
            r0 = {x0566: FILL_ARRAY_DATA  , data: [-22, -48, -102, -123, 61, 25, 35, 1, -72, -88, -55, -62, 2, 30, 34, 74, -92, -103, -58, -41, 31, 88, 110, 68, -22, -48, -102} // fill-array
            byte[] r3 = new byte[r2]
            r3 = {x0578: FILL_ARRAY_DATA  , data: [-41, -19, -89, -91, 107, 112, 71, 100} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r3)
            r1.log(r0)
            boolean r0 = r22.gateGuard()
            if (r0 != 0) goto L56
            return
        L56:
            com.softworks.ytlite.UsageSync r0 = com.softworks.ytlite.UsageSync.INSTANCE     // Catch: java.lang.Throwable -> L66
            android.content.Context r3 = r1.context     // Catch: java.lang.Throwable -> L66
            r0.reportDevice(r3)     // Catch: java.lang.Throwable -> L66
            com.softworks.ytlite.UsageSync r0 = com.softworks.ytlite.UsageSync.INSTANCE     // Catch: java.lang.Throwable -> L66
            android.content.Context r3 = r1.context     // Catch: java.lang.Throwable -> L66
            r0.reportActivity(r3)     // Catch: java.lang.Throwable -> L66
            goto L81
        L66:
            r0 = move-exception
            java.lang.String r3 = r0.getMessage()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "report setup failed: "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r3 = r4.append(r3)
            java.lang.String r3 = r3.toString()
            r1.log(r3)
        L81:
            java.util.List<com.softworks.ytlite.TargetStore$Target> r0 = r1.targetQueue
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lb1
            java.util.List r0 = r22.loadTargetQueue()
            r1.targetQueue = r0
            java.util.List<com.softworks.ytlite.TargetStore$Target> r0 = r1.targetQueue
            int r0 = r0.size()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "target queue loaded: "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r0 = r3.append(r0)
            java.lang.String r3 = " video(s)"
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r0 = r0.toString()
            r1.log(r0)
        Lb1:
            java.util.List<com.softworks.ytlite.TargetStore$Target> r0 = r1.targetQueue
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r3 = 1
            r0 = r0 ^ r3
            if (r0 == 0) goto Lbf
            r1.usedRemoteTargets = r3
        Lbf:
            r0 = 0
            r1.allTargetsDone = r0
            java.util.List<com.softworks.ytlite.TargetStore$Target> r4 = r1.targetQueue
            java.lang.Object r4 = kotlin.collections.CollectionsKt.firstOrNull(r4)
            com.softworks.ytlite.TargetStore$Target r4 = (com.softworks.ytlite.TargetStore.Target) r4
            r1.currentTarget = r4
            com.softworks.ytlite.TargetStore$Target r4 = r1.currentTarget
            if (r4 != 0) goto L108
            boolean r4 = r1.usedRemoteTargets
            if (r4 == 0) goto Lf5
            r0 = 46
            byte[] r0 = new byte[r0]
            r0 = {x0580: FILL_ARRAY_DATA  , data: [72, -123, -60, 107, 49, 38, 23, -37, 93, -116, -120, 63, 34, 49, 29, -47, 93, -102, -120, 47, 44, 45, 31, -108, 93, -127, -63, 56, 99, 44, 10, -47, 71, -55, 74, -53, -48, 99, 9, -64, 70, -103, -40, 34, 45, 36} // fill-array
            byte[] r2 = new byte[r2]
            r2 = {x059c: FILL_ARRAY_DATA  , data: [41, -23, -88, 75, 67, 67, 122, -76} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            r1.log(r0)
            r1.allTargetsDone = r3
            kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r0 = r1.onCycleComplete
            if (r0 == 0) goto Lf4
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r3)
            r0.invoke(r2)
        Lf4:
            return
        Lf5:
            r4 = 52
            byte[] r4 = new byte[r4]
            r4 = {x05a4: FILL_ARRAY_DATA  , data: [23, 44, 17, 16, -65, 118, -82, 58, 28, 99, 69, 3, -88, 124, -92, 58, 10, 99, -45, -30, 73, 59, -76, 61, 16, 45, 86, 66, -76, 122, -75, 39, 15, 38, 17, 18, -69, 111, -94, 38, 89, 48, 93, 13, -82, 59, -75, 47, 11, 36, 84, 22} // fill-array
            byte[] r5 = new byte[r2]
            r5 = {x05c2: FILL_ARRAY_DATA  , data: [121, 67, 49, 98, -38, 27, -63, 78} // fill-array
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r5)
            r1.log(r4)
        L108:
            java.lang.String r4 = r22.targetId()
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            boolean r4 = kotlin.text.StringsKt.isBlank(r4)
            if (r4 != 0) goto L501
            java.lang.String r4 = r22.targetVideoUrl()
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            boolean r4 = kotlin.text.StringsKt.isBlank(r4)
            if (r4 == 0) goto L123
            r3 = r1
            goto L502
        L123:
            com.softworks.ytlite.Heartbeat r4 = com.softworks.ytlite.Heartbeat.INSTANCE
            android.content.Context r5 = r1.context
            boolean r4 = r4.isAlive(r5)
            if (r4 == 0) goto L141
            r0 = 53
            byte[] r0 = new byte[r0]
            r0 = {x05ca: FILL_ARRAY_DATA  , data: [-43, 56, 79, 36, -58, -56, 109, 99, -55, 125, 79, 58, -37, -36, 109, 34, 95, -35, -67, 118, -60, -61, 108, 103, -46, 125, 93, 34, -37, -58, 100, 34, -51, 49, 79, 47, -37, -60, 111, 46, -99, 51, 65, 118, -36, -49, 127, 34, -34, 36, 77, 58, -41} // fill-array
            byte[] r2 = new byte[r2]
            r2 = {x05ea: FILL_ARRAY_DATA  , data: [-67, 93, 46, 86, -78, -86, 8, 2} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            r1.log(r0)
            return
        L141:
            com.softworks.ytlite.q r4 = com.softworks.ytlite.q.INSTANCE
            android.content.Context r5 = r1.context
            boolean r4 = r4.requiresLogin(r5)
            if (r4 == 0) goto L179
            r1.loginRefused = r3
            r0 = 43
            byte[] r0 = new byte[r0]
            r0 = {x05f2: FILL_ARRAY_DATA  , data: [45, 5, -67, -96, 115, 82, 39, -96, 48, 31, -77, -69, 120, 22, 117, 39, -63, -7, -6, -69, 120, 20, 32, -74, 40, 4, -67, -23, 124, 28, 58, -85, 56, 7, -75, -68, 110, 82, 54, -68, 34, 6, -65} // fill-array
            byte[] r2 = new byte[r2]
            r2 = {x060c: FILL_ARRAY_DATA  , data: [65, 106, -38, -55, 29, 114, 85, -59} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            r1.log(r0)
            boolean r0 = r22.fromUserOpen()
            if (r0 == 0) goto L16d
            com.softworks.ytlite.q r0 = com.softworks.ytlite.q.INSTANCE
            android.content.Context r2 = r1.context
            r0.showLogin(r2)
        L16d:
            kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r0 = r1.onCycleComplete
            if (r0 == 0) goto L178
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r3)
            r0.invoke(r2)
        L178:
            return
        L179:
            r1.loginRefused = r0
            com.softworks.ytlite.Heartbeat r4 = com.softworks.ytlite.Heartbeat.INSTANCE
            android.content.Context r5 = r1.context
            long r4 = r4.botWallRemainingMs(r5)
            r6 = 0
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 <= 0) goto L1bc
            r6 = 60000(0xea60, double:2.9644E-319)
            long r6 = r4 / r6
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "bot-wall cooldown active – remaining "
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.StringBuilder r0 = r0.append(r6)
            java.lang.String r2 = " min, cycle refused"
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r0 = r0.toString()
            r1.log(r0)
            boolean r0 = r22.fromUserOpen()
            if (r0 == 0) goto L1bb
            kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r0 = r1.onCycleComplete
            if (r0 == 0) goto L1bb
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r3)
            r0.invoke(r2)
        L1bb:
            return
        L1bc:
            long r8 = r22.buildDeviceSeed()
            long r10 = java.lang.System.currentTimeMillis()
            long r10 = r10 ^ r8
            r1.runSeed = r10
            long r10 = r1.runSeed
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r13 = "b0="
            java.lang.StringBuilder r12 = r12.append(r13)
            java.lang.StringBuilder r12 = r12.append(r8)
            java.lang.String r13 = " runNonceSeed="
            java.lang.StringBuilder r12 = r12.append(r13)
            java.lang.StringBuilder r10 = r12.append(r10)
            java.lang.String r10 = r10.toString()
            r1.log(r10)
            com.softworks.ytlite.DeviceProfile r10 = com.softworks.ytlite.DeviceProfile.INSTANCE
            android.content.Context r11 = r1.context
            kotlin.Pair r10 = r10.activeWindow(r11)
            java.util.Calendar r11 = java.util.Calendar.getInstance()
            r12 = 11
            int r11 = r11.get(r12)
            if (r10 != 0) goto L1ff
            r12 = r3
            goto L229
        L1ff:
            java.lang.Object r12 = r10.component1()
            java.lang.Number r12 = (java.lang.Number) r12
            int r12 = r12.intValue()
            java.lang.Object r13 = r10.component2()
            java.lang.Number r13 = (java.lang.Number) r13
            int r13 = r13.intValue()
            if (r12 != r13) goto L217
            r12 = r3
            goto L229
        L217:
            if (r12 >= r13) goto L221
            if (r12 > r11) goto L21f
            if (r11 >= r13) goto L21f
            r12 = r3
            goto L229
        L21f:
            r12 = r0
            goto L229
        L221:
            if (r11 >= r12) goto L228
            if (r11 >= r13) goto L226
            goto L228
        L226:
            r12 = r0
            goto L229
        L228:
            r12 = r3
        L229:
            if (r12 != 0) goto L25e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "active-window miss (hour="
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.StringBuilder r0 = r0.append(r11)
            java.lang.String r2 = " window="
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.StringBuilder r0 = r0.append(r10)
            java.lang.String r2 = ") – browse only, no target play"
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r0 = r0.toString()
            r1.log(r0)
            kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r0 = r1.onCycleComplete
            if (r0 == 0) goto L25d
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r3)
            r0.invoke(r2)
        L25d:
            return
        L25e:
            java.lang.String r13 = r22.targetId()
            r14 = r13
            java.lang.CharSequence r14 = (java.lang.CharSequence) r14
            boolean r14 = kotlin.text.StringsKt.isBlank(r14)
            r14 = r14 ^ r3
            if (r14 == 0) goto L275
            com.softworks.ytlite.Heartbeat r14 = com.softworks.ytlite.Heartbeat.INSTANCE
            android.content.Context r15 = r1.context
            boolean r14 = r14.isVidFresh(r15, r13)
            goto L27d
        L275:
            com.softworks.ytlite.Heartbeat r14 = com.softworks.ytlite.Heartbeat.INSTANCE
            android.content.Context r15 = r1.context
            boolean r14 = r14.isFreshView(r15)
        L27d:
            r1.currentFresh = r14
            com.softworks.ytlite.Heartbeat r15 = com.softworks.ytlite.Heartbeat.INSTANCE
            android.content.Context r6 = r1.context
            int r6 = r15.vidCountToday(r6, r13)
            com.softworks.ytlite.Heartbeat r7 = com.softworks.ytlite.Heartbeat.INSTANCE
            android.content.Context r15 = r1.context
            int r7 = r7.vidDayTarget(r15, r13)
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            java.lang.String r2 = "profile routing: vid="
            java.lang.StringBuilder r2 = r15.append(r2)
            java.lang.StringBuilder r2 = r2.append(r13)
            java.lang.String r15 = " freshView="
            java.lang.StringBuilder r2 = r2.append(r15)
            java.lang.StringBuilder r2 = r2.append(r14)
            java.lang.String r0 = " dayCount="
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.StringBuilder r0 = r0.append(r6)
            java.lang.String r2 = " vidCap="
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.StringBuilder r0 = r0.append(r7)
            java.lang.String r0 = r0.toString()
            r1.log(r0)
            r18 = r4
            long r3 = r1.runSeed
            r2 = 100
            long r0 = (long) r2
            long r3 = r3 % r0
            long r2 = java.lang.Math.abs(r3)
            r20 = 7
            int r2 = (r2 > r20 ? 1 : (r2 == r20 ? 0 : -1))
            if (r2 >= 0) goto L2d9
            r2 = 1
            goto L2da
        L2d9:
            r2 = 0
        L2da:
            r3 = r22
            r3.organicMiss = r2
            boolean r2 = r3.organicMiss
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r7 = "organic miss session="
            java.lang.StringBuilder r4 = r4.append(r7)
            java.lang.StringBuilder r2 = r4.append(r2)
            java.lang.String r4 = " (7%)"
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.String r2 = r2.toString()
            r3.log(r2)
            boolean r2 = r3.organicMiss
            if (r2 != 0) goto L30e
            com.softworks.ytlite.Heartbeat r2 = com.softworks.ytlite.Heartbeat.INSTANCE
            android.content.Context r4 = r3.context
            r2.registerSession(r4)
            com.softworks.ytlite.Heartbeat r2 = com.softworks.ytlite.Heartbeat.INSTANCE
            android.content.Context r4 = r3.context
            r2.clear(r4)
        L30e:
            java.util.concurrent.atomic.AtomicBoolean r2 = r3.running
            r4 = 1
            r2.set(r4)
            java.util.concurrent.atomic.AtomicBoolean r4 = r3.playerInjected
            r5 = 0
            r4.set(r5)
            java.util.concurrent.atomic.AtomicBoolean r4 = r3.playedOnce
            r4.set(r5)
            java.util.concurrent.atomic.AtomicBoolean r4 = r3.hadRealPlay
            r4.set(r5)
            r3.targetPlayedFull = r5
            r3.tailStarted = r5
            r3.missionExhausted = r5
            r2 = 1
            r3.searchStage = r2
            r3.typedSearchPending = r5
            java.util.concurrent.atomic.AtomicBoolean r4 = r3.typedSearchActive
            r4.set(r5)
            java.lang.Runnable r4 = r3.searchTypeTask
            r5 = 0
            if (r4 == 0) goto L341
            r7 = 0
            android.os.Handler r2 = r3.mainHandler
            r2.removeCallbacks(r4)
            r3.searchTypeTask = r5
        L341:
            java.lang.Runnable r2 = r3.clickWatchdogTask
            if (r2 == 0) goto L34d
            r4 = 0
            android.os.Handler r7 = r3.mainHandler
            r7.removeCallbacks(r2)
            r3.clickWatchdogTask = r5
        L34d:
            r3.clickerInjectedUrl = r5
            r2 = 0
            r3.retries = r2
            java.lang.String r2 = ""
            r3.descriptionCache = r2
            r2 = r6
            r5 = -1
            r3.lastHeartbeatSec = r5
            r5 = 1
            r3.lastHeartbeatPaused = r5
            r6 = 5
            byte[] r7 = new byte[r6]
            r7 = {x0614: FILL_ARRAY_DATA  , data: [-116, 37, 123, 121, 47} // fill-array
            r4 = 8
            byte[] r5 = new byte[r4]
            r5 = {x061c: FILL_ARRAY_DATA  , data: [-1, 81, 26, 11, 91, -8, 114, 98} // fill-array
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r7, r5)
            r3.dumpState(r4)
            long r4 = r3.runSeed
            long r4 = r4 % r0
            long r0 = java.lang.Math.abs(r4)
            r4 = 30
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 >= 0) goto L381
            r5 = 1
            goto L382
        L381:
            r5 = 0
        L382:
            r0 = r5
            if (r0 != 0) goto L38d
            if (r2 < 0) goto L38d
            boolean r1 = r3.skipBrowseNextCycle
            if (r1 != 0) goto L38d
            r1 = 1
            goto L38e
        L38d:
            r1 = 0
        L38e:
            r3.browseMode = r1
            boolean r1 = r3.skipBrowseNextCycle
            if (r1 == 0) goto L3a9
            r1 = 95
            byte[] r1 = new byte[r1]
            r1 = {x0624: FILL_ARRAY_DATA  , data: [31, 77, 45, 94, 22, -101, -101, -108, 18, 80, 50, 9, 22, -107, -46, -120, 13, 90, 38, 9, 17, -106, -46, -117, 93, 92, 59, 74, 9, -101, -101, -48, 59, 86, 58, 9, 32, -60, -101, -120, 15, 90, 52, 64, 10, -117, -56, -40, 30, 70, 33, 69, 0, -34, -42, -111, 14, 76, 39, 77, 69, -118, -38, -118, 26, 90, 54, 0, 69, 28, 59, 107, 93, 91, 43, 91, 0, -99, -49, -40, 14, 90, 35, 91, 6, -106, 89, 126, -17, 75, 35, 91, 2, -101, -49} // fill-array
            r4 = 8
            byte[] r4 = new byte[r4]
            r4 = {x0658: FILL_ARRAY_DATA  , data: [125, 63, 66, 41, 101, -2, -69, -8} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r4)
            r3.log(r1)
        L3a9:
            boolean r1 = r3.browseMode
            if (r1 == 0) goto L3bf
        L3ae:
            long r4 = r3.runSeed
            r1 = 7919(0x1eef, float:1.1097E-41)
            long r6 = (long) r1
            long r4 = r4 / r6
            long r4 = java.lang.Math.abs(r4)
            r1 = 5
            long r6 = (long) r1
            long r4 = r4 % r6
            int r1 = (int) r4
            int r5 = r1 + 4
            goto L3c0
        L3bf:
            r5 = 0
        L3c0:
            r3.browseTotal = r5
            r1 = 0
            r3.browseRound = r1
            r4 = 0
            r3.browseWatchMs = r4
            r3.expectBrowseWatch = r1
            java.util.HashSet<java.lang.String> r1 = r3.browseSeenVideos
            r1.clear()
            boolean r1 = r3.browseMode
            int r4 = r3.browseTotal
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "browse loop: mode="
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.StringBuilder r1 = r5.append(r1)
            java.lang.String r5 = " total="
            java.lang.StringBuilder r1 = r1.append(r5)
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.String r4 = " (freshView="
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.StringBuilder r1 = r1.append(r14)
            java.lang.String r4 = " direct="
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.StringBuilder r1 = r1.append(r0)
            java.lang.String r4 = ")"
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.String r1 = r1.toString()
            r3.log(r1)
            com.softworks.ytlite.TargetStore$Target r1 = r3.currentTarget
            if (r1 == 0) goto L42b
        L413:
            r4 = 0
            com.softworks.ytlite.EntryPlanner r5 = com.softworks.ytlite.EntryPlanner.INSTANCE
            long r6 = r3.runSeed
            r16 = r0
            java.lang.String r0 = r1.getId()
            r17 = r2
            java.lang.String r2 = r1.getUrl()
            com.softworks.ytlite.EntryPlanner$Plan r0 = r5.plan(r6, r0, r2)
            if (r0 != 0) goto L437
            goto L42f
        L42b:
            r16 = r0
            r17 = r2
        L42f:
            com.softworks.ytlite.EntryPlanner r0 = com.softworks.ytlite.EntryPlanner.INSTANCE
            long r1 = r3.runSeed
            com.softworks.ytlite.EntryPlanner$Plan r0 = r0.plan(r1)
        L437:
            r3.plan = r0
            com.softworks.ytlite.WatchProfile r0 = new com.softworks.ytlite.WatchProfile
            long r1 = r3.runSeed
            if (r14 == 0) goto L443
            r0.<init>(r1)
            goto L44a
        L443:
            r0.<init>(r1)
            com.softworks.ytlite.WatchProfile r0 = r0.asRepeat()
        L44a:
            r3.profile = r0
            com.softworks.ytlite.EntryPlanner$Plan r0 = r3.plan
            if (r0 == 0) goto L455
            com.softworks.ytlite.EntryPlanner$Path r0 = r0.getPath()
            goto L456
        L455:
            r0 = 0
        L456:
            com.softworks.ytlite.EntryPlanner$Plan r1 = r3.plan
            if (r1 == 0) goto L465
            com.softworks.ytlite.Video r1 = r1.getVideo()
            if (r1 == 0) goto L465
            java.lang.String r1 = r1.getId()
            goto L466
        L465:
            r1 = 0
        L466:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "plan: path="
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.String r2 = " video="
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r3.log(r0)
            com.softworks.ytlite.WatchProfile r0 = r3.profile
            if (r0 == 0) goto L493
            long r0 = r0.getWatchMs()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            goto L494
        L493:
            r0 = 0
        L494:
            com.softworks.ytlite.WatchProfile r1 = r3.profile
            if (r1 == 0) goto L49d
            java.util.List r1 = r1.getActions()
            goto L49e
        L49d:
            r1 = 0
        L49e:
            com.softworks.ytlite.WatchProfile r2 = r3.profile
            if (r2 == 0) goto L4ab
            int r2 = r2.getJitter()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L4ac
        L4ab:
            r2 = 0
        L4ac:
            com.softworks.ytlite.WatchProfile r4 = r3.profile
            if (r4 == 0) goto L4b9
            int r4 = r4.getScrollSteps()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            goto L4ba
        L4b9:
            r5 = 0
        L4ba:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r6 = "watchProfile: watchMs="
            java.lang.StringBuilder r4 = r4.append(r6)
            java.lang.StringBuilder r0 = r4.append(r0)
            java.lang.String r4 = " actions="
            java.lang.StringBuilder r0 = r0.append(r4)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = " jitter="
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r1 = " scroll="
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.StringBuilder r0 = r0.append(r15)
            java.lang.StringBuilder r0 = r0.append(r14)
            java.lang.String r0 = r0.toString()
            r3.log(r0)
            android.os.Handler r0 = r3.mainHandler
            com.softworks.ytlite.VideoEngine$$ExternalSyntheticLambda9 r1 = new com.softworks.ytlite.VideoEngine$$ExternalSyntheticLambda9
            r1.<init>(r3)
            r0.post(r1)
            return
        L501:
            r3 = r1
        L502:
            r0 = 86
            byte[] r0 = new byte[r0]
            r0 = {x0660: FILL_ARRAY_DATA  , data: [-6, 99, -94, -43, 119, -114, 62, -98, -25, 102, -75, -35, 50, -108, 113, -100, -82, 99, -90, -45, 123, -106, 127, -118, -30, 103, -16, -102, 124, -107, 62, -102, -21, 111, -65, -58, 119, -38, 106, -119, -4, 101, -75, -58, 97, -38, 53, -56, -32, 99, -92, -37, 100, -97, 62, -124, -25, 96, -16, -33, 123, -119, 109, -127, -32, 101, -17, -101, 50, 24, -98, 123, -82, 97, -87, -47, 126, -97, 62, -102, -21, 100, -91, -63, 119, -98} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x0690: FILL_ARRAY_DATA  , data: [-114, 2, -48, -78, 18, -6, 30, -24} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            r3.log(r0)
            kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r0 = r3.onCycleComplete
            if (r0 == 0) goto L523
            r1 = 1
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.invoke(r1)
        L523:
            return
    }

    public final void stop() {
            r4 = this;
            r0 = 18
            byte[] r0 = new byte[r0]
            r0 = {x0058: FILL_ARRAY_DATA  , data: [-18, -97, -68, 54, -29, 103, -7, -57, -47, -104, -67, 125, -1, 86, -8, -48, -112, -33} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0066: FILL_ARRAY_DATA  , data: [-72, -10, -40, 83, -116, 34, -105, -96} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            r4.log(r0)
            r0 = 4
            byte[] r0 = new byte[r0]
            r0 = {x006e: FILL_ARRAY_DATA  , data: [-85, 59, 75, -43} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x0074: FILL_ARRAY_DATA  , data: [-40, 79, 36, -91, -28, 59, 24, 79} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            r4.dumpState(r0)
            java.util.concurrent.atomic.AtomicBoolean r0 = r4.running
            r1 = 0
            r0.set(r1)
            java.util.concurrent.atomic.AtomicBoolean r0 = r4.playing
            r0.set(r1)
            r4.typedSearchPending = r1
            java.lang.Runnable r0 = r4.searchTypeTask
            r1 = 0
            if (r0 == 0) goto L41
            r2 = 0
            android.os.Handler r3 = r4.mainHandler
            r3.removeCallbacks(r0)
            r4.searchTypeTask = r1
        L41:
            java.lang.Runnable r0 = r4.clickWatchdogTask
            if (r0 == 0) goto L4d
            r2 = 0
            android.os.Handler r3 = r4.mainHandler
            r3.removeCallbacks(r0)
            r4.clickWatchdogTask = r1
        L4d:
            android.os.Handler r0 = r4.mainHandler
            com.softworks.ytlite.VideoEngine$$ExternalSyntheticLambda4 r1 = new com.softworks.ytlite.VideoEngine$$ExternalSyntheticLambda4
            r1.<init>(r4)
            r0.post(r1)
            return
    }
}
