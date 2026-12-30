.class public final Lcom/softworks/ytlite/VideoEngine;
.super Ljava/lang/Object;
.source "VideoEngine.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/softworks/ytlite/VideoEngine$Companion;,
        Lcom/softworks/ytlite/VideoEngine$JsBridge;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nVideoEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoEngine.kt\ncom/softworks/ytlite/VideoEngine\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,3874:1\n1#2:3875\n766#3:3876\n857#3,2:3877\n1549#3:3879\n1620#3,3:3880\n766#3:3883\n857#3,2:3884\n766#3:3886\n857#3,2:3887\n1549#3:3889\n1620#3,3:3890\n766#3:3893\n857#3,2:3894\n1655#3,8:3908\n1747#3,3:3916\n766#3:3919\n857#3,2:3920\n124#4:3896\n113#4,5:3897\n124#4:3902\n113#4,5:3903\n*S KotlinDebug\n*F\n+ 1 VideoEngine.kt\ncom/softworks/ytlite/VideoEngine\n*L\n592#1:3876\n592#1:3877,2\n2593#1:3879\n2593#1:3880,3\n2593#1:3883\n2593#1:3884,2\n2605#1:3886\n2605#1:3887,2\n2614#1:3889\n2614#1:3890,3\n2615#1:3893\n2615#1:3894,2\n2686#1:3908,8\n2712#1:3916,3\n2714#1:3919\n2714#1:3920,2\n2670#1:3896\n2670#1:3897,5\n2680#1:3902\n2680#1:3903,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00b4\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010 \n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u00080\n\u0002\u0010\u0003\n\u0002\u0008\u0004\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000e\u0018\u0000 \u00aa\u00012\u00020\u0001:\u0004\u00aa\u0001\u00ab\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010a\u001a\u00020\rJ\u0010\u0010b\u001a\u0002022\u0006\u0010c\u001a\u00020\rH\u0002J\u0010\u0010d\u001a\u0002022\u0006\u0010c\u001a\u00020\rH\u0002J\u0010\u0010e\u001a\u0002022\u0006\u0010f\u001a\u00020^H\u0002J\u0010\u0010g\u001a\u0002022\u0006\u0010f\u001a\u00020^H\u0002J\u0008\u0010h\u001a\u000202H\u0002J\u0008\u0010i\u001a\u000202H\u0002J\u001a\u0010j\u001a\u0002022\u0006\u0010k\u001a\u00020\r2\u0008\u0008\u0002\u0010l\u001a\u00020\rH\u0002J\u0008\u0010m\u001a\u00020\u0017H\u0002J\u0008\u0010n\u001a\u00020\u0008H\u0002J\u0008\u0010o\u001a\u000202H\u0003J\u0008\u0010p\u001a\u00020\u0006H\u0002J\u0008\u0010q\u001a\u00020\u0008H\u0002J\u000e\u0010r\u001a\u0008\u0012\u0004\u0012\u00020\r0UH\u0002J\u0008\u0010s\u001a\u000202H\u0002J\u0010\u0010t\u001a\u0002022\u0006\u0010u\u001a\u00020\rH\u0002J\u0010\u0010v\u001a\u0002022\u0006\u0010w\u001a\u00020\rH\u0002J\u0008\u0010x\u001a\u000202H\u0002J\u001c\u0010y\u001a\u0008\u0012\u0004\u0012\u00020\r0U2\u000c\u0010z\u001a\u0008\u0012\u0004\u0012\u00020\r0UH\u0002J\u0010\u0010{\u001a\u0002022\u0006\u0010|\u001a\u00020\u0008H\u0002J\u0008\u0010}\u001a\u00020\u0008H\u0002J\u0008\u0010~\u001a\u00020\u0008H\u0002J\u0010\u0010\u007f\u001a\u0002022\u0006\u0010l\u001a\u00020\rH\u0002J\t\u0010\u0080\u0001\u001a\u000202H\u0002J\t\u0010\u0081\u0001\u001a\u000202H\u0002J\t\u0010\u0082\u0001\u001a\u000202H\u0002J\u0011\u0010\u0083\u0001\u001a\u00020\u00082\u0006\u0010c\u001a\u00020\rH\u0002J\u0007\u0010\u0084\u0001\u001a\u00020\u0008J\t\u0010\u0085\u0001\u001a\u00020\u0006H\u0002J\t\u0010\u0086\u0001\u001a\u000202H\u0002J\u001d\u0010\u0087\u0001\u001a\u0002022\u0007\u0010\u0088\u0001\u001a\u00020\r2\t\u0008\u0002\u0010\u0089\u0001\u001a\u00020\u0008H\u0002J\u000f\u0010\u008a\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u001f0UH\u0002J\t\u0010\u008b\u0001\u001a\u000202H\u0002J\u0011\u0010\u008c\u0001\u001a\u0002022\u0006\u0010l\u001a\u00020\rH\u0002J\u0012\u0010\u008d\u0001\u001a\u0002022\u0007\u0010\u008e\u0001\u001a\u00020\rH\u0002J \u0010\u008f\u0001\u001a\u0002022\u0007\u0010\u008e\u0001\u001a\u00020\r2\u000c\u0008\u0002\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u0091\u0001H\u0002J\u0007\u0010\u0092\u0001\u001a\u000202J\u0012\u0010\u0093\u0001\u001a\u00020\r2\u0007\u0010\u0094\u0001\u001a\u00020\rH\u0002J\n\u0010\u0095\u0001\u001a\u00030\u0096\u0001H\u0002J\t\u0010\u0097\u0001\u001a\u00020\rH\u0002J\t\u0010\u0098\u0001\u001a\u000202H\u0002J\n\u0010\u0099\u0001\u001a\u00030\u009a\u0001H\u0002J\u0007\u0010\u009b\u0001\u001a\u000202J\t\u0010\u009c\u0001\u001a\u000202H\u0002J\u0016\u0010\u009d\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u009e\u0001H\u0002J\t\u0010\u009f\u0001\u001a\u00020\rH\u0002J\u0011\u0010\u00a0\u0001\u001a\u0002022\u0006\u0010|\u001a\u00020\u0008H\u0002J\u0007\u0010\u00a1\u0001\u001a\u000202J\t\u0010\u00a2\u0001\u001a\u000202H\u0002J\u0007\u0010\u00a3\u0001\u001a\u000202J\t\u0010\u00a4\u0001\u001a\u00020\rH\u0002J\t\u0010\u00a5\u0001\u001a\u00020\rH\u0002J\u0012\u0010\u00a6\u0001\u001a\u000b \u00a7\u0001*\u0004\u0018\u00010\r0\rH\u0002J\u001d\u0010\u00a8\u0001\u001a\u0002022\u0007\u0010\u0088\u0001\u001a\u00020\r2\t\u0008\u0002\u0010\u00a9\u0001\u001a\u00020\rH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D\u00a2\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0008@BX\u0086\u000e\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\n\u0010\u000bR\u000e\u0010\u000c\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0008X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\r0\u0011j\u0008\u0012\u0004\u0012\u00020\r`\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\r0\u0011j\u0008\u0012\u0004\u0012\u00020\r`\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0008X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0019X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0008X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0008X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0008X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0017X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\'\u001a\u00020\u0008X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010*\u001a\u00020\u0008X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008+\u0010\u000b\"\u0004\u0008,\u0010-R\u0011\u0010.\u001a\u00020\u00088F\u00a2\u0006\u0006\u001a\u0004\u0008/\u0010\u000bR(\u00100\u001a\u0010\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u000202\u0018\u000101X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u00083\u00104\"\u0004\u00085\u00106R\u000e\u00107\u001a\u00020\u0008X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0004\u0018\u000109X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020#X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020#X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020#X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0008X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0008X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010A\u001a\u0004\u0018\u00010BX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0011\u0010C\u001a\u00020\u00178F\u00a2\u0006\u0006\u001a\u0004\u0008D\u0010ER\u000e\u0010F\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0017X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020#X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020KX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010M\u001a\u0004\u0018\u00010\u0019X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0008X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0008X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u0008X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010Q\u001a\u00020\u0008X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008R\u0010\u000b\"\u0004\u0008S\u0010-R\u0014\u0010T\u001a\u0008\u0012\u0004\u0012\u00020\u001f0UX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0011\u0010V\u001a\u00020\r8F\u00a2\u0006\u0006\u001a\u0004\u0008W\u0010XR\u000e\u0010Y\u001a\u00020#X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u0008X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\u0008X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u0008X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010]\u001a\u0004\u0018\u00010^X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010_\u001a\u0004\u0018\u00010`X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u00ac\u0001"
    }
    d2 = {
        "Lcom/softworks/ytlite/VideoEngine;",
        "",
        "context",
        "Landroid/content/Context;",
        "(Landroid/content/Context;)V",
        "MAX_SEARCH_STAGE",
        "",
        "<set-?>",
        "",
        "allTargetsDone",
        "getAllTargetsDone",
        "()Z",
        "bridgeName",
        "",
        "browseMode",
        "browseRound",
        "browseSeenVideos",
        "Ljava/util/HashSet;",
        "Lkotlin/collections/HashSet;",
        "browseTotal",
        "browseUsedThisSession",
        "browseWatchCancelled",
        "browseWatchMs",
        "",
        "browseWatchTask",
        "Ljava/lang/Runnable;",
        "clickWatchdogTask",
        "clickerInjectedUrl",
        "currentFresh",
        "currentKeyword",
        "currentTarget",
        "Lcom/softworks/ytlite/TargetStore$Target;",
        "descriptionCache",
        "expectBrowseWatch",
        "hadRealPlay",
        "Ljava/util/concurrent/atomic/AtomicBoolean;",
        "jsPrefix",
        "lastHeartbeatPaused",
        "lastHeartbeatSec",
        "loginRefused",
        "mainHandler",
        "Landroid/os/Handler;",
        "missionExhausted",
        "getMissionExhausted",
        "setMissionExhausted",
        "(Z)V",
        "multiTargetActive",
        "getMultiTargetActive",
        "onCycleComplete",
        "Lkotlin/Function1;",
        "",
        "getOnCycleComplete",
        "()Lkotlin/jvm/functions/Function1;",
        "setOnCycleComplete",
        "(Lkotlin/jvm/functions/Function1;)V",
        "organicMiss",
        "plan",
        "Lcom/softworks/ytlite/EntryPlanner$Plan;",
        "playedOnce",
        "playerInjected",
        "playing",
        "postChannelVisit",
        "postTargetMode",
        "postTargetRound",
        "postTargetTotal",
        "profile",
        "Lcom/softworks/ytlite/WatchProfile;",
        "profileWatchMsForLog",
        "getProfileWatchMsForLog",
        "()J",
        "retries",
        "runSeed",
        "running",
        "searchAttempts",
        "searchGen",
        "Ljava/util/concurrent/atomic/AtomicInteger;",
        "searchStage",
        "searchTypeTask",
        "skipBrowseNextCycle",
        "tailChannelVisit",
        "tailStarted",
        "targetPlayedFull",
        "getTargetPlayedFull",
        "setTargetPlayedFull",
        "targetQueue",
        "",
        "targetVideoIdForLog",
        "getTargetVideoIdForLog",
        "()Ljava/lang/String;",
        "typedSearchActive",
        "typedSearchPending",
        "usedRemoteTargets",
        "userOpen",
        "webView",
        "Landroid/webkit/WebView;",
        "windowManager",
        "Landroid/view/WindowManager;",
        "advanceToNextTarget",
        "appendPlayLog",
        "line",
        "appendToFile",
        "attachViaUiHolder",
        "wv",
        "attachViaWindowManager",
        "beginEntry",
        "browseNextRound",
        "browseStartWatch",
        "scheme",
        "url",
        "buildDeviceSeed",
        "canDrawOverlay",
        "createWebView",
        "currentProfileIndex",
        "currentSoundOn",
        "currentTargetKeywords",
        "destroyWebView",
        "dumpState",
        "where",
        "evaluate",
        "js",
        "evaluateJsKillMedia",
        "extractKeywordSection",
        "lines",
        "finishCycle",
        "success",
        "fromUserOpen",
        "gateGuard",
        "handlePage",
        "injectDescriptionScraper",
        "injectPlayerController",
        "injectResultClicker",
        "isGoodLine",
        "isPlaying",
        "jitter",
        "ladderRetrySearch",
        "loadSearchFor",
        "q",
        "miss",
        "loadTargetQueue",
        "loadTargetWatchDirect",
        "loadUrl",
        "log",
        "msg",
        "logErr",
        "t",
        "",
        "onNewAppOpen",
        "pickSearchLine",
        "desc",
        "playbackAlpha",
        "",
        "playbackVolumeJs",
        "postTargetNextRound",
        "resolveLogFile",
        "Ljava/io/File;",
        "resumeAfterStall",
        "scanRelatedForTarget",
        "screenProfile",
        "Lkotlin/Pair;",
        "searchFilterSuffix",
        "showResultToast",
        "start",
        "startPostTargetBrowse",
        "stop",
        "targetId",
        "targetVideoUrl",
        "ts",
        "kotlin.jvm.PlatformType",
        "typeSearchQuery",
        "filterSuffix",
        "Companion",
        "JsBridge",
        "app_debug"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final Companion:Lcom/softworks/ytlite/VideoEngine$Companion;

.field private static final INTENT_VID_RE:Ljava/util/regex/Pattern;

.field private static final TAG:Ljava/lang/String;

.field private static final YT_HOME:Ljava/lang/String;

.field private static final YT_SEARCH:Ljava/lang/String;

.field private static final YT_WATCH:Ljava/lang/String;


# instance fields
.field private final MAX_SEARCH_STAGE:I

.field private allTargetsDone:Z

.field private final bridgeName:Ljava/lang/String;

.field private browseMode:Z

.field private browseRound:I

.field private final browseSeenVideos:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private browseTotal:I

.field private final browseUsedThisSession:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private browseWatchCancelled:Z

.field private browseWatchMs:J

.field private browseWatchTask:Ljava/lang/Runnable;

.field private clickWatchdogTask:Ljava/lang/Runnable;

.field private clickerInjectedUrl:Ljava/lang/String;

.field private final context:Landroid/content/Context;

.field private currentFresh:Z

.field private currentKeyword:Ljava/lang/String;

.field private currentTarget:Lcom/softworks/ytlite/TargetStore$Target;

.field private descriptionCache:Ljava/lang/String;

.field private expectBrowseWatch:Z

.field private final hadRealPlay:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private final jsPrefix:Ljava/lang/String;

.field private lastHeartbeatPaused:Z

.field private lastHeartbeatSec:J

.field private loginRefused:Z

.field private final mainHandler:Landroid/os/Handler;

.field private volatile missionExhausted:Z

.field private onCycleComplete:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field private organicMiss:Z

.field private plan:Lcom/softworks/ytlite/EntryPlanner$Plan;

.field private final playedOnce:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private final playerInjected:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private final playing:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private postChannelVisit:Z

.field private postTargetMode:Z

.field private postTargetRound:I

.field private postTargetTotal:I

.field private profile:Lcom/softworks/ytlite/WatchProfile;

.field private retries:I

.field private runSeed:J

.field private final running:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private searchAttempts:I

.field private final searchGen:Ljava/util/concurrent/atomic/AtomicInteger;

.field private searchStage:I

.field private searchTypeTask:Ljava/lang/Runnable;

.field private skipBrowseNextCycle:Z

.field private tailChannelVisit:Z

.field private tailStarted:Z

.field private volatile targetPlayedFull:Z

.field private targetQueue:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/softworks/ytlite/TargetStore$Target;",
            ">;"
        }
    .end annotation
.end field

.field private final typedSearchActive:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private volatile typedSearchPending:Z

.field private usedRemoteTargets:Z

.field private userOpen:Z

.field private webView:Landroid/webkit/WebView;

.field private windowManager:Landroid/view/WindowManager;


# direct methods
.method public static synthetic $r8$lambda$8rEsI4y4Gbnq3WxHcuGhp6qaDQI(Lcom/softworks/ytlite/VideoEngine;)V
    .locals 0

    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->stop$lambda$9(Lcom/softworks/ytlite/VideoEngine;)V

    return-void
.end method

.method public static synthetic $r8$lambda$AEFWtJU5myiZiv0Cdd5vwNpzqg8(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/softworks/ytlite/VideoEngine;->injectResultClicker$lambda$52(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic $r8$lambda$LBBQWCBKPgNUoSw3GOMxMnf23Pk(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/softworks/ytlite/VideoEngine;->loadSearchFor$lambda$33(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic $r8$lambda$P3w9CYa7QZ7r_LrPGF1KpCglgBw(Lcom/softworks/ytlite/VideoEngine;)V
    .locals 0

    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->browseStartWatch$lambda$26(Lcom/softworks/ytlite/VideoEngine;)V

    return-void
.end method

.method public static synthetic $r8$lambda$Xd_ONXOW_zSlyYR4cgu2L5GrQ44(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/softworks/ytlite/VideoEngine;->injectPlayerController$lambda$53(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic $r8$lambda$YT-CuDNrRzo0-L3CJY7nVN0t7sQ(Lcom/softworks/ytlite/VideoEngine;)V
    .locals 0

    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->loadSearchFor$lambda$31(Lcom/softworks/ytlite/VideoEngine;)V

    return-void
.end method

.method public static synthetic $r8$lambda$ZP_10bAdnAIUmzd2JDr-3IGeLek(Lcom/softworks/ytlite/VideoEngine;)V
    .locals 0

    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->browseStartWatch$lambda$28(Lcom/softworks/ytlite/VideoEngine;)V

    return-void
.end method

.method public static synthetic $r8$lambda$e-KhYFANUQN5uOQ7Fg0NC3-i5v0(Lcom/softworks/ytlite/VideoEngine;)V
    .locals 0

    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->browseStartWatch$lambda$27(Lcom/softworks/ytlite/VideoEngine;)V

    return-void
.end method

.method public static synthetic $r8$lambda$en4Sv1W3grKIajBkWZwBDJIom3U(Lcom/softworks/ytlite/VideoEngine;ILjava/lang/String;Ljava/lang/String;)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Lcom/softworks/ytlite/VideoEngine;->typeSearchQuery$lambda$37(Lcom/softworks/ytlite/VideoEngine;ILjava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic $r8$lambda$loem-JA8_DxcCHhJV7IKdyWmSpE(Lcom/softworks/ytlite/VideoEngine;J)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/softworks/ytlite/VideoEngine;->start$lambda$6$lambda$5(Lcom/softworks/ytlite/VideoEngine;J)V

    return-void
.end method

.method public static synthetic $r8$lambda$rN9F5Ulbk_tWcRXecsPYagQZ8Ds(Lcom/softworks/ytlite/VideoEngine;)V
    .locals 0

    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->loadSearchFor$lambda$29(Lcom/softworks/ytlite/VideoEngine;)V

    return-void
.end method

.method public static synthetic $r8$lambda$spgnbbI3Hg_oM1hyH-AWMXFqP_Q(Lcom/softworks/ytlite/VideoEngine;)V
    .locals 0

    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->start$lambda$6(Lcom/softworks/ytlite/VideoEngine;)V

    return-void
.end method

.method public static synthetic $r8$lambda$wTZUiVbcJM00ABrfVuxuRg-6UQc(Lcom/softworks/ytlite/VideoEngine;)V
    .locals 0

    invoke-static {p0}, Lcom/softworks/ytlite/VideoEngine;->loadSearchFor$lambda$34(Lcom/softworks/ytlite/VideoEngine;)V

    return-void
.end method

.method static constructor <clinit>()V
    .locals 3

    const/16 v0, 0xb

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/VideoEngine;->TAG:Ljava/lang/String;

    const/16 v0, 0x16

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v2, v1, [B

    fill-array-data v2, :array_3

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/VideoEngine;->YT_HOME:Ljava/lang/String;

    const/16 v0, 0x2b

    new-array v0, v0, [B

    fill-array-data v0, :array_4

    new-array v2, v1, [B

    fill-array-data v2, :array_5

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/VideoEngine;->YT_SEARCH:Ljava/lang/String;

    const/16 v0, 0x1e

    new-array v0, v0, [B

    fill-array-data v0, :array_6

    new-array v2, v1, [B

    fill-array-data v2, :array_7

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/VideoEngine;->YT_WATCH:Ljava/lang/String;

    new-instance v0, Lcom/softworks/ytlite/VideoEngine$Companion;

    const/4 v2, 0x0

    invoke-direct {v0, v2}, Lcom/softworks/ytlite/VideoEngine$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/softworks/ytlite/VideoEngine;->Companion:Lcom/softworks/ytlite/VideoEngine$Companion;

    .line 56
    const/16 v0, 0x19

    new-array v0, v0, [B

    fill-array-data v0, :array_8

    new-array v1, v1, [B

    fill-array-data v1, :array_9

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/VideoEngine;->INTENT_VID_RE:Ljava/util/regex/Pattern;

    return-void

    nop

    :array_0
    .array-data 1
        -0x7ft
        0x73t
        0x48t
        0x51t
        0x68t
        0x0t
        -0x1bt
        -0x2et
        -0x42t
        0x74t
        0x49t
    .end array-data

    :array_1
    .array-data 1
        -0x29t
        0x1at
        0x2ct
        0x34t
        0x7t
        0x45t
        -0x75t
        -0x4bt
    .end array-data

    :array_2
    .array-data 1
        -0x5ft
        0x2ct
        -0x23t
        -0x5dt
        0x5ct
        -0x2at
        -0xft
        -0x80t
        -0x5ct
        0x76t
        -0x30t
        -0x44t
        0x5at
        -0x68t
        -0x55t
        -0x33t
        -0x54t
        0x76t
        -0x36t
        -0x44t
        0x42t
        -0x3dt
    .end array-data

    nop

    :array_3
    .array-data 1
        -0x37t
        0x58t
        -0x57t
        -0x2dt
        0x2ft
        -0x14t
        -0x22t
        -0x51t
    .end array-data

    :array_4
    .array-data 1
        0x3bt
        0x6et
        0x29t
        -0x2ct
        -0x4et
        -0x2et
        0x26t
        0x11t
        0x3et
        0x34t
        0x24t
        -0x35t
        -0x4ct
        -0x64t
        0x7ct
        0x5ct
        0x36t
        0x34t
        0x3et
        -0x35t
        -0x54t
        -0x39t
        0x7bt
        0x5bt
        0x20t
        0x6ft
        0x31t
        -0x30t
        -0x4et
        -0x29t
        0x7at
        0x5bt
        0x32t
        0x68t
        0x3et
        -0x34t
        -0x62t
        -0x67t
        0x7ct
        0x5bt
        0x21t
        0x63t
        0x60t
    .end array-data

    :array_5
    .array-data 1
        0x53t
        0x1at
        0x5dt
        -0x5ct
        -0x3ft
        -0x18t
        0x9t
        0x3et
    .end array-data

    :array_6
    .array-data 1
        -0x15t
        -0x3t
        -0x40t
        -0x5et
        0x5et
        0x2bt
        -0x4et
        0x71t
        -0x12t
        -0x59t
        -0x33t
        -0x43t
        0x58t
        0x65t
        -0x18t
        0x3ct
        -0x1at
        -0x59t
        -0x29t
        -0x43t
        0x40t
        0x3et
        -0x16t
        0x3ft
        -0x9t
        -0x16t
        -0x24t
        -0x13t
        0x5bt
        0x2ct
    .end array-data

    nop

    :array_7
    .array-data 1
        -0x7dt
        -0x77t
        -0x4ct
        -0x2et
        0x2dt
        0x11t
        -0x63t
        0x5et
    .end array-data

    :array_8
    .array-data 1
        0x6ct
        -0x12t
        0x7ft
        -0x3et
        0x74t
        0x22t
        0xbt
        0x74t
        0x76t
        -0x4t
        0x3t
        -0x2t
        0x2ft
        0x65t
        0x13t
        0x2t
        0xet
        -0x72t
        0x74t
        -0x3et
        0x79t
        0x29t
        0xft
        0x52t
        0x1et
    .end array-data

    nop

    :array_9
    .array-data 1
        0x37t
        -0x2ft
        0x59t
        -0x61t
        0x2t
        0x1ft
        0x23t
        0x2ft
    .end array-data
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 4
    .param p1, "context"    # Landroid/content/Context;

    const/4 v0, 0x7

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    .line 61
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->mainHandler:Landroid/os/Handler;

    .line 62
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->running:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 63
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->playing:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 64
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->playerInjected:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 69
    const-string v0, ""

    iput-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->descriptionCache:Ljava/lang/String;

    .line 75
    sget-object v2, Lcom/softworks/ytlite/BridgeNames;->INSTANCE:Lcom/softworks/ytlite/BridgeNames;

    iget-object v3, p0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v2, v3}, Lcom/softworks/ytlite/BridgeNames;->engine(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v2

    iput-object v2, p0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 76
    sget-object v2, Lcom/softworks/ytlite/BridgeNames;->INSTANCE:Lcom/softworks/ytlite/BridgeNames;

    iget-object v3, p0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v2, v3}, Lcom/softworks/ytlite/BridgeNames;->flagPrefix(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v2

    iput-object v2, p0, Lcom/softworks/ytlite/VideoEngine;->jsPrefix:Ljava/lang/String;

    .line 79
    iput-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->currentKeyword:Ljava/lang/String;

    .line 82
    const-wide/16 v2, -0x1

    iput-wide v2, p0, Lcom/softworks/ytlite/VideoEngine;->lastHeartbeatSec:J

    .line 83
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->lastHeartbeatPaused:Z

    .line 102
    invoke-static {}, Lkotlin/collections/CollectionsKt;->emptyList()Ljava/util/List;

    move-result-object v2

    iput-object v2, p0, Lcom/softworks/ytlite/VideoEngine;->targetQueue:Ljava/util/List;

    .line 136
    new-instance v2, Ljava/util/HashSet;

    invoke-direct {v2}, Ljava/util/HashSet;-><init>()V

    iput-object v2, p0, Lcom/softworks/ytlite/VideoEngine;->browseUsedThisSession:Ljava/util/HashSet;

    .line 141
    new-instance v2, Ljava/util/HashSet;

    invoke-direct {v2}, Ljava/util/HashSet;-><init>()V

    iput-object v2, p0, Lcom/softworks/ytlite/VideoEngine;->browseSeenVideos:Ljava/util/HashSet;

    .line 168
    iput v0, p0, Lcom/softworks/ytlite/VideoEngine;->searchStage:I

    .line 169
    const/4 v0, 0x5

    iput v0, p0, Lcom/softworks/ytlite/VideoEngine;->MAX_SEARCH_STAGE:I

    .line 601
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->playedOnce:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 604
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->hadRealPlay:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 1454
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    iput-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->searchGen:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 1458
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->typedSearchActive:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 48
    return-void

    nop

    :array_0
    .array-data 1
        -0x2ft
        0xbt
        0x19t
        -0x6bt
        -0x79t
        0x49t
        -0x33t
    .end array-data

    :array_1
    .array-data 1
        -0x4et
        0x64t
        0x77t
        -0x1ft
        -0x1et
        0x31t
        -0x47t
        0x6ft
    .end array-data
.end method

.method public static final synthetic access$appendPlayLog(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V
    .locals 0
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;
    .param p1, "line"    # Ljava/lang/String;

    .line 48
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/VideoEngine;->appendPlayLog(Ljava/lang/String;)V

    return-void
.end method

.method public static final synthetic access$browseNextRound(Lcom/softworks/ytlite/VideoEngine;)V
    .locals 0
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->browseNextRound()V

    return-void
.end method

.method public static final synthetic access$browseStartWatch(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;
    .param p1, "scheme"    # Ljava/lang/String;
    .param p2, "url"    # Ljava/lang/String;

    .line 48
    invoke-direct {p0, p1, p2}, Lcom/softworks/ytlite/VideoEngine;->browseStartWatch(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static final synthetic access$buildDeviceSeed(Lcom/softworks/ytlite/VideoEngine;)J
    .locals 2
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->buildDeviceSeed()J

    move-result-wide v0

    return-wide v0
.end method

.method public static final synthetic access$currentSoundOn(Lcom/softworks/ytlite/VideoEngine;)Z
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->currentSoundOn()Z

    move-result v0

    return v0
.end method

.method public static final synthetic access$currentTargetKeywords(Lcom/softworks/ytlite/VideoEngine;)Ljava/util/List;
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->currentTargetKeywords()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public static final synthetic access$dumpState(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V
    .locals 0
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;
    .param p1, "where"    # Ljava/lang/String;

    .line 48
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/VideoEngine;->dumpState(Ljava/lang/String;)V

    return-void
.end method

.method public static final synthetic access$evaluateJsKillMedia(Lcom/softworks/ytlite/VideoEngine;)V
    .locals 0
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->evaluateJsKillMedia()V

    return-void
.end method

.method public static final synthetic access$finishCycle(Lcom/softworks/ytlite/VideoEngine;Z)V
    .locals 0
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;
    .param p1, "success"    # Z

    .line 48
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/VideoEngine;->finishCycle(Z)V

    return-void
.end method

.method public static final synthetic access$fromUserOpen(Lcom/softworks/ytlite/VideoEngine;)Z
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->fromUserOpen()Z

    move-result v0

    return v0
.end method

.method public static final synthetic access$getBridgeName$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/String;
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    return-object v0
.end method

.method public static final synthetic access$getBrowseMode$p(Lcom/softworks/ytlite/VideoEngine;)Z
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    iget-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->browseMode:Z

    return v0
.end method

.method public static final synthetic access$getBrowseRound$p(Lcom/softworks/ytlite/VideoEngine;)I
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    iget v0, p0, Lcom/softworks/ytlite/VideoEngine;->browseRound:I

    return v0
.end method

.method public static final synthetic access$getBrowseSeenVideos$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/util/HashSet;
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->browseSeenVideos:Ljava/util/HashSet;

    return-object v0
.end method

.method public static final synthetic access$getBrowseWatchTask$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/Runnable;
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->browseWatchTask:Ljava/lang/Runnable;

    return-object v0
.end method

.method public static final synthetic access$getClickWatchdogTask$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/Runnable;
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->clickWatchdogTask:Ljava/lang/Runnable;

    return-object v0
.end method

.method public static final synthetic access$getClickerInjectedUrl$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/String;
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->clickerInjectedUrl:Ljava/lang/String;

    return-object v0
.end method

.method public static final synthetic access$getContext$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/content/Context;
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    return-object v0
.end method

.method public static final synthetic access$getCurrentFresh$p(Lcom/softworks/ytlite/VideoEngine;)Z
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    iget-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->currentFresh:Z

    return v0
.end method

.method public static final synthetic access$getCurrentKeyword$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/String;
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->currentKeyword:Ljava/lang/String;

    return-object v0
.end method

.method public static final synthetic access$getDescriptionCache$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/String;
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->descriptionCache:Ljava/lang/String;

    return-object v0
.end method

.method public static final synthetic access$getExpectBrowseWatch$p(Lcom/softworks/ytlite/VideoEngine;)Z
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    iget-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->expectBrowseWatch:Z

    return v0
.end method

.method public static final synthetic access$getHadRealPlay$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/util/concurrent/atomic/AtomicBoolean;
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->hadRealPlay:Ljava/util/concurrent/atomic/AtomicBoolean;

    return-object v0
.end method

.method public static final synthetic access$getINTENT_VID_RE$cp()Ljava/util/regex/Pattern;
    .locals 1

    .line 48
    sget-object v0, Lcom/softworks/ytlite/VideoEngine;->INTENT_VID_RE:Ljava/util/regex/Pattern;

    return-object v0
.end method

.method public static final synthetic access$getJsPrefix$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/String;
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->jsPrefix:Ljava/lang/String;

    return-object v0
.end method

.method public static final synthetic access$getLastHeartbeatPaused$p(Lcom/softworks/ytlite/VideoEngine;)Z
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    iget-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->lastHeartbeatPaused:Z

    return v0
.end method

.method public static final synthetic access$getLastHeartbeatSec$p(Lcom/softworks/ytlite/VideoEngine;)J
    .locals 2
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    iget-wide v0, p0, Lcom/softworks/ytlite/VideoEngine;->lastHeartbeatSec:J

    return-wide v0
.end method

.method public static final synthetic access$getLoginRefused$p(Lcom/softworks/ytlite/VideoEngine;)Z
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    iget-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->loginRefused:Z

    return v0
.end method

.method public static final synthetic access$getMainHandler$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/os/Handler;
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->mainHandler:Landroid/os/Handler;

    return-object v0
.end method

.method public static final synthetic access$getOrganicMiss$p(Lcom/softworks/ytlite/VideoEngine;)Z
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    iget-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->organicMiss:Z

    return v0
.end method

.method public static final synthetic access$getPlayedOnce$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/util/concurrent/atomic/AtomicBoolean;
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->playedOnce:Ljava/util/concurrent/atomic/AtomicBoolean;

    return-object v0
.end method

.method public static final synthetic access$getPlayerInjected$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/util/concurrent/atomic/AtomicBoolean;
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->playerInjected:Ljava/util/concurrent/atomic/AtomicBoolean;

    return-object v0
.end method

.method public static final synthetic access$getPlaying$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/util/concurrent/atomic/AtomicBoolean;
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->playing:Ljava/util/concurrent/atomic/AtomicBoolean;

    return-object v0
.end method

.method public static final synthetic access$getPostTargetMode$p(Lcom/softworks/ytlite/VideoEngine;)Z
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    iget-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->postTargetMode:Z

    return v0
.end method

.method public static final synthetic access$getPostTargetRound$p(Lcom/softworks/ytlite/VideoEngine;)I
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    iget v0, p0, Lcom/softworks/ytlite/VideoEngine;->postTargetRound:I

    return v0
.end method

.method public static final synthetic access$getPostTargetTotal$p(Lcom/softworks/ytlite/VideoEngine;)I
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    iget v0, p0, Lcom/softworks/ytlite/VideoEngine;->postTargetTotal:I

    return v0
.end method

.method public static final synthetic access$getProfile$p(Lcom/softworks/ytlite/VideoEngine;)Lcom/softworks/ytlite/WatchProfile;
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->profile:Lcom/softworks/ytlite/WatchProfile;

    return-object v0
.end method

.method public static final synthetic access$getRetries$p(Lcom/softworks/ytlite/VideoEngine;)I
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    iget v0, p0, Lcom/softworks/ytlite/VideoEngine;->retries:I

    return v0
.end method

.method public static final synthetic access$getRunning$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/util/concurrent/atomic/AtomicBoolean;
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->running:Ljava/util/concurrent/atomic/AtomicBoolean;

    return-object v0
.end method

.method public static final synthetic access$getSearchAttempts$p(Lcom/softworks/ytlite/VideoEngine;)I
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    iget v0, p0, Lcom/softworks/ytlite/VideoEngine;->searchAttempts:I

    return v0
.end method

.method public static final synthetic access$getSearchGen$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/util/concurrent/atomic/AtomicInteger;
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->searchGen:Ljava/util/concurrent/atomic/AtomicInteger;

    return-object v0
.end method

.method public static final synthetic access$getSearchStage$p(Lcom/softworks/ytlite/VideoEngine;)I
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    iget v0, p0, Lcom/softworks/ytlite/VideoEngine;->searchStage:I

    return v0
.end method

.method public static final synthetic access$getSearchTypeTask$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/Runnable;
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->searchTypeTask:Ljava/lang/Runnable;

    return-object v0
.end method

.method public static final synthetic access$getTypedSearchActive$p(Lcom/softworks/ytlite/VideoEngine;)Ljava/util/concurrent/atomic/AtomicBoolean;
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->typedSearchActive:Ljava/util/concurrent/atomic/AtomicBoolean;

    return-object v0
.end method

.method public static final synthetic access$getWebView$p(Lcom/softworks/ytlite/VideoEngine;)Landroid/webkit/WebView;
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->webView:Landroid/webkit/WebView;

    return-object v0
.end method

.method public static final synthetic access$handlePage(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V
    .locals 0
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;
    .param p1, "url"    # Ljava/lang/String;

    .line 48
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/VideoEngine;->handlePage(Ljava/lang/String;)V

    return-void
.end method

.method public static final synthetic access$injectPlayerController(Lcom/softworks/ytlite/VideoEngine;)V
    .locals 0
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->injectPlayerController()V

    return-void
.end method

.method public static final synthetic access$injectResultClicker(Lcom/softworks/ytlite/VideoEngine;)V
    .locals 0
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->injectResultClicker()V

    return-void
.end method

.method public static final synthetic access$jitter(Lcom/softworks/ytlite/VideoEngine;)I
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->jitter()I

    move-result v0

    return v0
.end method

.method public static final synthetic access$ladderRetrySearch(Lcom/softworks/ytlite/VideoEngine;)V
    .locals 0
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->ladderRetrySearch()V

    return-void
.end method

.method public static final synthetic access$loadSearchFor(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;Z)V
    .locals 0
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;
    .param p1, "q"    # Ljava/lang/String;
    .param p2, "miss"    # Z

    .line 48
    invoke-direct {p0, p1, p2}, Lcom/softworks/ytlite/VideoEngine;->loadSearchFor(Ljava/lang/String;Z)V

    return-void
.end method

.method public static final synthetic access$loadUrl(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V
    .locals 0
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;
    .param p1, "url"    # Ljava/lang/String;

    .line 48
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/VideoEngine;->loadUrl(Ljava/lang/String;)V

    return-void
.end method

.method public static final synthetic access$log(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V
    .locals 0
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;
    .param p1, "msg"    # Ljava/lang/String;

    .line 48
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    return-void
.end method

.method public static final synthetic access$logErr(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 0
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;
    .param p1, "msg"    # Ljava/lang/String;
    .param p2, "t"    # Ljava/lang/Throwable;

    .line 48
    invoke-direct {p0, p1, p2}, Lcom/softworks/ytlite/VideoEngine;->logErr(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public static final synthetic access$pickSearchLine(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)Ljava/lang/String;
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;
    .param p1, "desc"    # Ljava/lang/String;

    .line 48
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/VideoEngine;->pickSearchLine(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public static final synthetic access$postTargetNextRound(Lcom/softworks/ytlite/VideoEngine;)V
    .locals 0
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->postTargetNextRound()V

    return-void
.end method

.method public static final synthetic access$screenProfile(Lcom/softworks/ytlite/VideoEngine;)Lkotlin/Pair;
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->screenProfile()Lkotlin/Pair;

    move-result-object v0

    return-object v0
.end method

.method public static final synthetic access$setBrowseMode$p(Lcom/softworks/ytlite/VideoEngine;Z)V
    .locals 0
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;
    .param p1, "<set-?>"    # Z

    .line 48
    iput-boolean p1, p0, Lcom/softworks/ytlite/VideoEngine;->browseMode:Z

    return-void
.end method

.method public static final synthetic access$setBrowseWatchCancelled$p(Lcom/softworks/ytlite/VideoEngine;Z)V
    .locals 0
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;
    .param p1, "<set-?>"    # Z

    .line 48
    iput-boolean p1, p0, Lcom/softworks/ytlite/VideoEngine;->browseWatchCancelled:Z

    return-void
.end method

.method public static final synthetic access$setBrowseWatchTask$p(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/Runnable;)V
    .locals 0
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;
    .param p1, "<set-?>"    # Ljava/lang/Runnable;

    .line 48
    iput-object p1, p0, Lcom/softworks/ytlite/VideoEngine;->browseWatchTask:Ljava/lang/Runnable;

    return-void
.end method

.method public static final synthetic access$setClickWatchdogTask$p(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/Runnable;)V
    .locals 0
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;
    .param p1, "<set-?>"    # Ljava/lang/Runnable;

    .line 48
    iput-object p1, p0, Lcom/softworks/ytlite/VideoEngine;->clickWatchdogTask:Ljava/lang/Runnable;

    return-void
.end method

.method public static final synthetic access$setClickerInjectedUrl$p(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V
    .locals 0
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;
    .param p1, "<set-?>"    # Ljava/lang/String;

    .line 48
    iput-object p1, p0, Lcom/softworks/ytlite/VideoEngine;->clickerInjectedUrl:Ljava/lang/String;

    return-void
.end method

.method public static final synthetic access$setCurrentKeyword$p(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V
    .locals 0
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;
    .param p1, "<set-?>"    # Ljava/lang/String;

    .line 48
    iput-object p1, p0, Lcom/softworks/ytlite/VideoEngine;->currentKeyword:Ljava/lang/String;

    return-void
.end method

.method public static final synthetic access$setDescriptionCache$p(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V
    .locals 0
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;
    .param p1, "<set-?>"    # Ljava/lang/String;

    .line 48
    iput-object p1, p0, Lcom/softworks/ytlite/VideoEngine;->descriptionCache:Ljava/lang/String;

    return-void
.end method

.method public static final synthetic access$setExpectBrowseWatch$p(Lcom/softworks/ytlite/VideoEngine;Z)V
    .locals 0
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;
    .param p1, "<set-?>"    # Z

    .line 48
    iput-boolean p1, p0, Lcom/softworks/ytlite/VideoEngine;->expectBrowseWatch:Z

    return-void
.end method

.method public static final synthetic access$setLastHeartbeatPaused$p(Lcom/softworks/ytlite/VideoEngine;Z)V
    .locals 0
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;
    .param p1, "<set-?>"    # Z

    .line 48
    iput-boolean p1, p0, Lcom/softworks/ytlite/VideoEngine;->lastHeartbeatPaused:Z

    return-void
.end method

.method public static final synthetic access$setLastHeartbeatSec$p(Lcom/softworks/ytlite/VideoEngine;J)V
    .locals 0
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;
    .param p1, "<set-?>"    # J

    .line 48
    iput-wide p1, p0, Lcom/softworks/ytlite/VideoEngine;->lastHeartbeatSec:J

    return-void
.end method

.method public static final synthetic access$setLoginRefused$p(Lcom/softworks/ytlite/VideoEngine;Z)V
    .locals 0
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;
    .param p1, "<set-?>"    # Z

    .line 48
    iput-boolean p1, p0, Lcom/softworks/ytlite/VideoEngine;->loginRefused:Z

    return-void
.end method

.method public static final synthetic access$setRetries$p(Lcom/softworks/ytlite/VideoEngine;I)V
    .locals 0
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;
    .param p1, "<set-?>"    # I

    .line 48
    iput p1, p0, Lcom/softworks/ytlite/VideoEngine;->retries:I

    return-void
.end method

.method public static final synthetic access$setSearchAttempts$p(Lcom/softworks/ytlite/VideoEngine;I)V
    .locals 0
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;
    .param p1, "<set-?>"    # I

    .line 48
    iput p1, p0, Lcom/softworks/ytlite/VideoEngine;->searchAttempts:I

    return-void
.end method

.method public static final synthetic access$setSearchTypeTask$p(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/Runnable;)V
    .locals 0
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;
    .param p1, "<set-?>"    # Ljava/lang/Runnable;

    .line 48
    iput-object p1, p0, Lcom/softworks/ytlite/VideoEngine;->searchTypeTask:Ljava/lang/Runnable;

    return-void
.end method

.method public static final synthetic access$setTypedSearchPending$p(Lcom/softworks/ytlite/VideoEngine;Z)V
    .locals 0
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;
    .param p1, "<set-?>"    # Z

    .line 48
    iput-boolean p1, p0, Lcom/softworks/ytlite/VideoEngine;->typedSearchPending:Z

    return-void
.end method

.method public static final synthetic access$showResultToast(Lcom/softworks/ytlite/VideoEngine;Z)V
    .locals 0
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;
    .param p1, "success"    # Z

    .line 48
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/VideoEngine;->showResultToast(Z)V

    return-void
.end method

.method public static final synthetic access$startPostTargetBrowse(Lcom/softworks/ytlite/VideoEngine;)V
    .locals 0
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->startPostTargetBrowse()V

    return-void
.end method

.method public static final synthetic access$targetId(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/String;
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->targetId()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public static final synthetic access$ts(Lcom/softworks/ytlite/VideoEngine;)Ljava/lang/String;
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/VideoEngine;

    .line 48
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->ts()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method private final appendPlayLog(Ljava/lang/String;)V
    .locals 6
    .param p1, "line"    # Ljava/lang/String;

    .line 222
    nop

    .line 223
    :try_start_0
    new-instance v0, Ljava/io/File;

    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    move-result-object v1

    const/16 v2, 0x8

    new-array v3, v2, [B

    fill-array-data v3, :array_0

    new-array v2, v2, [B

    fill-array-data v2, :array_1

    invoke-static {v3, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 224
    .local v0, "file":Ljava/io/File;
    invoke-virtual {v0}, Ljava/io/File;->length()J

    move-result-wide v1

    const-wide/32 v3, 0x7a120

    cmp-long v1, v1, v3

    if-lez v1, :cond_0

    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    .line 225
    :cond_0
    new-instance v1, Ljava/io/FileWriter;

    const/4 v2, 0x1

    invoke-direct {v1, v0, v2}, Ljava/io/FileWriter;-><init>(Ljava/io/File;Z)V

    check-cast v1, Ljava/io/Closeable;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    :try_start_1
    move-object v2, v1

    check-cast v2, Ljava/io/FileWriter;

    .line 3875
    .local v2, "it":Ljava/io/FileWriter;
    const/4 v3, 0x0

    .line 225
    .local v3, "$i$a$-use-VideoEngine$appendPlayLog$1":I
    move-object v4, p1

    check-cast v4, Ljava/lang/CharSequence;

    invoke-virtual {v2, v4}, Ljava/io/FileWriter;->append(Ljava/lang/CharSequence;)Ljava/io/Writer;

    move-result-object v4

    const/16 v5, 0xa

    invoke-virtual {v4, v5}, Ljava/io/Writer;->append(C)Ljava/io/Writer;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .end local v2    # "it":Ljava/io/FileWriter;
    .end local v3    # "$i$a$-use-VideoEngine$appendPlayLog$1":I
    const/4 v2, 0x0

    :try_start_2
    invoke-static {v1, v2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_0

    :catchall_0
    move-exception v2

    .end local v0    # "file":Ljava/io/File;
    .end local p1    # "line":Ljava/lang/String;
    :try_start_3
    throw v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .restart local v0    # "file":Ljava/io/File;
    .restart local p1    # "line":Ljava/lang/String;
    :catchall_1
    move-exception v3

    :try_start_4
    invoke-static {v1, v2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .end local p1    # "line":Ljava/lang/String;
    throw v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 226
    .end local v0    # "file":Ljava/io/File;
    .restart local p1    # "line":Ljava/lang/String;
    :catchall_2
    move-exception v0

    .line 227
    .local v0, "t":Ljava/lang/Throwable;
    sget-object v1, Lcom/softworks/ytlite/VideoEngine;->TAG:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "play log write fail: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 229
    .end local v0    # "t":Ljava/lang/Throwable;
    :goto_0
    return-void

    :array_0
    .array-data 1
        0x55t
        -0x2t
        -0x70t
        -0x1at
        -0x3ct
        -0x42t
        0xct
        0x0t
    .end array-data

    :array_1
    .array-data 1
        0x25t
        -0x6et
        -0xft
        -0x61t
        -0x16t
        -0x36t
        0x74t
        0x74t
    .end array-data
.end method

.method private final appendToFile(Ljava/lang/String;)V
    .locals 6
    .param p1, "line"    # Ljava/lang/String;

    .line 210
    nop

    .line 211
    :try_start_0
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->resolveLogFile()Ljava/io/File;

    move-result-object v0

    .line 212
    .local v0, "file":Ljava/io/File;
    invoke-virtual {v0}, Ljava/io/File;->length()J

    move-result-wide v1

    const-wide/32 v3, 0x7a120

    cmp-long v1, v1, v3

    if-lez v1, :cond_0

    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    .line 213
    :cond_0
    new-instance v1, Ljava/io/FileWriter;

    const/4 v2, 0x1

    invoke-direct {v1, v0, v2}, Ljava/io/FileWriter;-><init>(Ljava/io/File;Z)V

    check-cast v1, Ljava/io/Closeable;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    :try_start_1
    move-object v2, v1

    check-cast v2, Ljava/io/FileWriter;

    .line 3875
    .local v2, "it":Ljava/io/FileWriter;
    const/4 v3, 0x0

    .line 213
    .local v3, "$i$a$-use-VideoEngine$appendToFile$1":I
    move-object v4, p1

    check-cast v4, Ljava/lang/CharSequence;

    invoke-virtual {v2, v4}, Ljava/io/FileWriter;->append(Ljava/lang/CharSequence;)Ljava/io/Writer;

    move-result-object v4

    const/16 v5, 0xa

    invoke-virtual {v4, v5}, Ljava/io/Writer;->append(C)Ljava/io/Writer;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .end local v2    # "it":Ljava/io/FileWriter;
    .end local v3    # "$i$a$-use-VideoEngine$appendToFile$1":I
    const/4 v2, 0x0

    :try_start_2
    invoke-static {v1, v2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_0

    :catchall_0
    move-exception v2

    .end local v0    # "file":Ljava/io/File;
    .end local p1    # "line":Ljava/lang/String;
    :try_start_3
    throw v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .restart local v0    # "file":Ljava/io/File;
    .restart local p1    # "line":Ljava/lang/String;
    :catchall_1
    move-exception v3

    :try_start_4
    invoke-static {v1, v2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .end local p1    # "line":Ljava/lang/String;
    throw v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 214
    .end local v0    # "file":Ljava/io/File;
    .restart local p1    # "line":Ljava/lang/String;
    :catchall_2
    move-exception v0

    .line 215
    .local v0, "t":Ljava/lang/Throwable;
    sget-object v1, Lcom/softworks/ytlite/VideoEngine;->TAG:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "log write fail: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 217
    .end local v0    # "t":Ljava/lang/Throwable;
    :goto_0
    return-void
.end method

.method private final attachViaUiHolder(Landroid/webkit/WebView;)V
    .locals 5
    .param p1, "wv"    # Landroid/webkit/WebView;

    .line 1963
    sget-object v0, Lcom/softworks/ytlite/UiHolder;->INSTANCE:Lcom/softworks/ytlite/UiHolder;

    invoke-virtual {v0}, Lcom/softworks/ytlite/UiHolder;->getRoot()Landroid/widget/FrameLayout;

    move-result-object v0

    if-nez v0, :cond_0

    new-instance v0, Landroid/widget/FrameLayout;

    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 1964
    .local v0, "fl":Landroid/widget/FrameLayout;
    :cond_0
    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    const/16 v2, 0x168

    const/16 v3, 0x280

    invoke-direct {v1, v2, v3}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    check-cast v1, Landroid/view/ViewGroup$LayoutParams;

    invoke-virtual {p1, v1}, Landroid/webkit/WebView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 1965
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->playbackAlpha()F

    move-result v1

    invoke-virtual {p1, v1}, Landroid/webkit/WebView;->setAlpha(F)V

    .line 1966
    move-object v1, p1

    check-cast v1, Landroid/view/View;

    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;)V

    .line 1967
    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    .line 1968
    .local v1, "dm":Landroid/util/DisplayMetrics;
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->currentSoundOn()Z

    move-result v2

    if-eqz v2, :cond_1

    .line 1969
    const/4 v2, 0x0

    invoke-virtual {p1, v2}, Landroid/webkit/WebView;->setTranslationX(F)V

    .line 1970
    invoke-virtual {p1, v2}, Landroid/webkit/WebView;->setTranslationY(F)V

    goto :goto_0

    .line 1972
    :cond_1
    iget v2, v1, Landroid/util/DisplayMetrics;->widthPixels:I

    add-int/lit8 v2, v2, -0x6

    int-to-float v2, v2

    invoke-virtual {p1, v2}, Landroid/webkit/WebView;->setTranslationX(F)V

    .line 1973
    iget v2, v1, Landroid/util/DisplayMetrics;->heightPixels:I

    add-int/lit8 v2, v2, -0x6

    int-to-float v2, v2

    invoke-virtual {p1, v2}, Landroid/webkit/WebView;->setTranslationY(F)V

    .line 1975
    :goto_0
    nop

    .line 1976
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->currentSoundOn()Z

    move-result v2

    const/16 v3, 0x8

    if-eqz v2, :cond_2

    const/16 v2, 0x11

    new-array v2, v2, [B

    fill-array-data v2, :array_0

    new-array v3, v3, [B

    fill-array-data v3, :array_1

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    goto :goto_1

    :cond_2
    const/16 v2, 0x15

    new-array v2, v2, [B

    fill-array-data v2, :array_2

    new-array v3, v3, [B

    fill-array-data v3, :array_3

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    :goto_1
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "WebView \u2192 UiHolder fallback (360x640 viewport "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, ", no overlay permission)"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 1975
    invoke-direct {p0, v2}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 1978
    return-void

    nop

    :array_0
    .array-data 1
        0x67t
        -0x4et
        -0x3dt
        0x4ft
        -0x70t
        -0x6dt
        0x30t
        0x6dt
        0x66t
        -0x4t
        -0x68t
        0x55t
        -0x80t
        -0x78t
        0x37t
        0x64t
        0x6dt
    .end array-data

    nop

    :array_1
    .array-data 1
        0x8t
        -0x24t
        -0x12t
        0x3ct
        -0xdt
        -0x1ft
        0x55t
        0x8t
    .end array-data

    :array_2
    .array-data 1
        0x6ct
        0x41t
        0x58t
        -0x6ft
        -0x23t
        -0x26t
        -0x34t
        0x3t
        0x6dt
        0x7t
        0x4at
        -0x70t
        -0x21t
        -0x35t
        -0x34t
        0x4bt
        0x62t
        0x4bt
        0x4et
        -0x76t
        -0x21t
    .end array-data

    nop

    :array_3
    .array-data 1
        0x3t
        0x27t
        0x3et
        -0x1et
        -0x42t
        -0x58t
        -0x57t
        0x66t
    .end array-data
.end method

.method private final attachViaWindowManager(Landroid/webkit/WebView;)V
    .locals 9
    .param p1, "wv"    # Landroid/webkit/WebView;

    .line 1919
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    const/4 v1, 0x6

    new-array v1, v1, [B

    fill-array-data v1, :array_0

    const/16 v2, 0x8

    new-array v3, v2, [B

    fill-array-data v3, :array_1

    invoke-static {v1, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    const/16 v1, 0x3f

    new-array v1, v1, [B

    fill-array-data v1, :array_2

    new-array v3, v2, [B

    fill-array-data v3, :array_3

    invoke-static {v1, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/view/WindowManager;

    .line 1921
    .local v0, "wm":Landroid/view/WindowManager;
    nop

    .line 1922
    nop

    .line 1921
    const/16 v6, 0x7f6

    .line 1926
    .local v6, "type":I
    new-instance v1, Landroid/view/WindowManager$LayoutParams;

    .line 1927
    const/16 v4, 0x168

    const/16 v5, 0x280

    .line 1928
    const/16 v7, 0x238

    .line 1932
    const/4 v8, -0x3

    .line 1926
    move-object v3, v1

    invoke-direct/range {v3 .. v8}, Landroid/view/WindowManager$LayoutParams;-><init>(IIIII)V

    .line 1933
    nop

    .local v3, "$this$attachViaWindowManager_u24lambda_u2438":Landroid/view/WindowManager$LayoutParams;
    const/4 v4, 0x0

    .line 1938
    .local v4, "$i$a$-apply-VideoEngine$attachViaWindowManager$lp$1":I
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->playbackAlpha()F

    move-result v5

    iput v5, v3, Landroid/view/WindowManager$LayoutParams;->alpha:F

    .line 1941
    const v5, 0x800033

    iput v5, v3, Landroid/view/WindowManager$LayoutParams;->gravity:I

    .line 1942
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->currentSoundOn()Z

    move-result v5

    if-eqz v5, :cond_0

    .line 1943
    const/4 v5, 0x0

    iput v5, v3, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 1944
    iput v5, v3, Landroid/view/WindowManager$LayoutParams;->y:I

    goto :goto_0

    .line 1946
    :cond_0
    const/16 v5, -0x162

    iput v5, v3, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 1947
    const/16 v5, -0x27a

    iput v5, v3, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 1949
    :goto_0
    nop

    .line 1933
    .end local v3    # "$this$attachViaWindowManager_u24lambda_u2438":Landroid/view/WindowManager$LayoutParams;
    .end local v4    # "$i$a$-apply-VideoEngine$attachViaWindowManager$lp$1":I
    nop

    .line 1926
    nop

    .line 1950
    .local v1, "lp":Landroid/view/WindowManager$LayoutParams;
    move-object v3, p1

    check-cast v3, Landroid/view/View;

    move-object v4, v1

    check-cast v4, Landroid/view/ViewGroup$LayoutParams;

    invoke-interface {v0, v3, v4}, Landroid/view/WindowManager;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 1951
    iput-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->windowManager:Landroid/view/WindowManager;

    .line 1952
    nop

    .line 1953
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->currentSoundOn()Z

    move-result v3

    if-eqz v3, :cond_1

    const/4 v3, 0x7

    new-array v3, v3, [B

    fill-array-data v3, :array_4

    new-array v2, v2, [B

    fill-array-data v2, :array_5

    invoke-static {v3, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    goto :goto_1

    :cond_1
    const/16 v3, 0x15

    new-array v3, v3, [B

    fill-array-data v3, :array_6

    new-array v2, v2, [B

    fill-array-data v2, :array_7

    invoke-static {v3, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    :goto_1
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "WebView \u2192 WindowManager overlay (360x640 viewport, "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, ")"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 1952
    invoke-direct {p0, v2}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 1954
    return-void

    :array_0
    .array-data 1
        -0x2et
        -0x7bt
        0x26t
        0x4ct
        0x27t
        -0x76t
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x5bt
        -0x14t
        0x48t
        0x28t
        0x48t
        -0x3t
        0x29t
        0x7t
    .end array-data

    :array_2
    .array-data 1
        -0x7ft
        0x2at
        -0x52t
        -0x64t
        -0x35t
        0x32t
        0x5at
        -0x58t
        -0x7ft
        0x30t
        -0x4at
        -0x30t
        -0x77t
        0x34t
        0x1bt
        -0x5bt
        -0x72t
        0x2ct
        -0x4at
        -0x30t
        -0x61t
        0x3et
        0x1bt
        -0x58t
        -0x80t
        0x31t
        -0x11t
        -0x62t
        -0x62t
        0x3dt
        0x57t
        -0x1at
        -0x65t
        0x26t
        -0x4et
        -0x6bt
        -0x35t
        0x30t
        0x55t
        -0x5et
        -0x63t
        0x30t
        -0x55t
        -0x6ct
        -0x3bt
        0x27t
        0x52t
        -0x5dt
        -0x68t
        0x71t
        -0x6bt
        -0x67t
        -0x7bt
        0x35t
        0x54t
        -0x4ft
        -0x5et
        0x3et
        -0x54t
        -0x6ft
        -0x74t
        0x34t
        0x49t
    .end array-data

    :array_3
    .array-data 1
        -0x11t
        0x5ft
        -0x3et
        -0x10t
        -0x15t
        0x51t
        0x3bt
        -0x3at
    .end array-data

    :array_4
    .array-data 1
        0x6at
        0x29t
        0x4ct
        -0x27t
        -0x14t
        0x38t
        -0xct
    .end array-data

    :array_5
    .array-data 1
        0x1ct
        0x40t
        0x3ft
        -0x50t
        -0x72t
        0x54t
        -0x6ft
        0x1ct
    .end array-data

    :array_6
    .array-data 1
        -0x75t
        0x7t
        -0x48t
        -0x24t
        -0x29t
        -0x4bt
        -0x74t
        0x70t
        -0x71t
        0x1dt
        -0x48t
        -0x61t
        -0x25t
        -0xat
        -0x65t
        0x75t
        -0x74t
        0x1ct
        -0x45t
        -0x2dt
        -0x29t
    .end array-data

    nop

    :array_7
    .array-data 1
        -0x1t
        0x75t
        -0x27t
        -0x41t
        -0x4et
        -0x68t
        -0x13t
        0x1ct
    .end array-data
.end method

.method private final beginEntry()V
    .locals 11

    .line 739
    iget-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->browseMode:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    .line 740
    iget v0, p0, Lcom/softworks/ytlite/VideoEngine;->browseTotal:I

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "entry: BROWSE loop round 1/"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, " \u2013 loading search for b3"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 741
    iput v1, p0, Lcom/softworks/ytlite/VideoEngine;->browseRound:I

    .line 742
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->browseNextRound()V

    .line 743
    return-void

    .line 751
    :cond_0
    sget-object v0, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    iget-object v2, p0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v0, v2}, Lcom/softworks/ytlite/Heartbeat;->keywordIndex(Landroid/content/Context;)I

    move-result v0

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "entry: SEARCH path \u2013 loading results for keyword #"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 755
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->clickWatchdogTask:Ljava/lang/Runnable;

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    .line 3875
    .local v0, "it":Ljava/lang/Runnable;
    const/4 v3, 0x0

    .line 755
    .local v3, "$i$a$-let-VideoEngine$beginEntry$1":I
    iget-object v4, p0, Lcom/softworks/ytlite/VideoEngine;->mainHandler:Landroid/os/Handler;

    invoke-virtual {v4, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    iput-object v2, p0, Lcom/softworks/ytlite/VideoEngine;->clickWatchdogTask:Ljava/lang/Runnable;

    .line 756
    .end local v0    # "it":Ljava/lang/Runnable;
    .end local v3    # "$i$a$-let-VideoEngine$beginEntry$1":I
    :cond_1
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->searchTypeTask:Ljava/lang/Runnable;

    if-eqz v0, :cond_2

    .line 3875
    .restart local v0    # "it":Ljava/lang/Runnable;
    const/4 v3, 0x0

    .line 756
    .local v3, "$i$a$-let-VideoEngine$beginEntry$2":I
    iget-object v4, p0, Lcom/softworks/ytlite/VideoEngine;->mainHandler:Landroid/os/Handler;

    invoke-virtual {v4, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    iput-object v2, p0, Lcom/softworks/ytlite/VideoEngine;->searchTypeTask:Ljava/lang/Runnable;

    .line 757
    .end local v0    # "it":Ljava/lang/Runnable;
    .end local v3    # "$i$a$-let-VideoEngine$beginEntry$2":I
    :cond_2
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->typedSearchActive:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 758
    iput-boolean v1, p0, Lcom/softworks/ytlite/VideoEngine;->typedSearchPending:Z

    .line 759
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->searchGen:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 767
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->currentTarget:Lcom/softworks/ytlite/TargetStore$Target;

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Lcom/softworks/ytlite/TargetStore$Target;->getTitle()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_3

    check-cast v0, Ljava/lang/CharSequence;

    invoke-static {v0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    :cond_3
    if-nez v2, :cond_4

    const-string v2, ""

    :cond_4
    move-object v0, v2

    .line 768
    .local v0, "title":Ljava/lang/String;
    move-object v2, v0

    check-cast v2, Ljava/lang/CharSequence;

    invoke-static {v2}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v2

    const/4 v3, 0x1

    xor-int/2addr v2, v3

    if-eqz v2, :cond_5

    .line 769
    iget-wide v4, p0, Lcom/softworks/ytlite/VideoEngine;->runSeed:J

    const/4 v2, 0x3

    int-to-long v6, v2

    div-long/2addr v4, v6

    invoke-static {v4, v5}, Ljava/lang/Math;->abs(J)J

    move-result-wide v4

    const/16 v2, 0x64

    int-to-long v6, v2

    rem-long/2addr v4, v6

    const-wide/16 v6, 0xa

    cmp-long v2, v4, v6

    if-gez v2, :cond_5

    move v1, v3

    goto :goto_0

    :cond_5
    nop

    .line 768
    :goto_0
    nop

    .line 770
    .local v1, "useTitle":Z
    if-eqz v1, :cond_6

    .line 771
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "entry: EXACT-TITLE search session \u2013 \""

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v4, "\""

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {p0, v2}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 772
    sget-object v2, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    iget-object v4, p0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v2, v4}, Lcom/softworks/ytlite/Heartbeat;->advanceKeywordIndex(Landroid/content/Context;)V

    .line 773
    sget-object v2, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    iget-object v4, p0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v2, v4, v0}, Lcom/softworks/ytlite/Heartbeat;->markKeywordUsed(Landroid/content/Context;Ljava/lang/String;)V

    .line 774
    iget-object v2, p0, Lcom/softworks/ytlite/VideoEngine;->browseUsedThisSession:Ljava/util/HashSet;

    invoke-virtual {v2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 775
    iput v3, p0, Lcom/softworks/ytlite/VideoEngine;->searchAttempts:I

    .line 776
    iput-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->currentKeyword:Ljava/lang/String;

    .line 777
    iget-boolean v2, p0, Lcom/softworks/ytlite/VideoEngine;->organicMiss:Z

    invoke-direct {p0, v0, v2}, Lcom/softworks/ytlite/VideoEngine;->loadSearchFor(Ljava/lang/String;Z)V

    .line 778
    return-void

    .line 780
    :cond_6
    sget-object v4, Lcom/softworks/ytlite/SearchKeywords;->INSTANCE:Lcom/softworks/ytlite/SearchKeywords;

    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->currentTargetKeywords()Ljava/util/List;

    move-result-object v5

    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->buildDeviceSeed()J

    move-result-wide v6

    sget-object v2, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    iget-object v8, p0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v2, v8}, Lcom/softworks/ytlite/Heartbeat;->keywordIndex(Landroid/content/Context;)I

    move-result v8

    sget-object v2, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    iget-object v9, p0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v2, v9}, Lcom/softworks/ytlite/Heartbeat;->usedKeywords(Landroid/content/Context;)Ljava/util/Set;

    move-result-object v2

    iget-object v9, p0, Lcom/softworks/ytlite/VideoEngine;->browseUsedThisSession:Ljava/util/HashSet;

    check-cast v9, Ljava/lang/Iterable;

    invoke-static {v2, v9}, Lkotlin/collections/SetsKt;->plus(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v9

    iget-object v10, p0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual/range {v4 .. v10}, Lcom/softworks/ytlite/SearchKeywords;->nextTargetKeyword(Ljava/util/List;JILjava/util/Set;Landroid/content/Context;)Lkotlin/Pair;

    move-result-object v2

    .line 781
    .local v2, "kw":Lkotlin/Pair;
    invoke-virtual {v2}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/CharSequence;

    invoke-static {v4}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v4

    xor-int/2addr v4, v3

    if-eqz v4, :cond_7

    .line 782
    sget-object v4, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    iget-object v5, p0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v4, v5}, Lcom/softworks/ytlite/Heartbeat;->advanceKeywordIndex(Landroid/content/Context;)V

    .line 786
    sget-object v4, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    iget-object v5, p0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v2}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-virtual {v4, v5, v6}, Lcom/softworks/ytlite/Heartbeat;->markKeywordUsed(Landroid/content/Context;Ljava/lang/String;)V

    .line 787
    iget-object v4, p0, Lcom/softworks/ytlite/VideoEngine;->browseUsedThisSession:Ljava/util/HashSet;

    invoke-virtual {v2}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 788
    iput v3, p0, Lcom/softworks/ytlite/VideoEngine;->searchAttempts:I

    .line 789
    invoke-virtual {v2}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    iput-object v3, p0, Lcom/softworks/ytlite/VideoEngine;->currentKeyword:Ljava/lang/String;

    .line 790
    invoke-virtual {v2}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    iget-boolean v4, p0, Lcom/softworks/ytlite/VideoEngine;->organicMiss:Z

    invoke-direct {p0, v3, v4}, Lcom/softworks/ytlite/VideoEngine;->loadSearchFor(Ljava/lang/String;Z)V

    goto :goto_1

    .line 796
    :cond_7
    const/16 v3, 0x41

    new-array v3, v3, [B

    fill-array-data v3, :array_0

    const/16 v4, 0x8

    new-array v4, v4, [B

    fill-array-data v4, :array_1

    invoke-static {v3, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-direct {p0, v3}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 797
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->ladderRetrySearch()V

    .line 799
    :goto_1
    return-void

    nop

    :array_0
    .array-data 1
        -0x44t
        -0xft
        -0x2et
        -0x5dt
        -0x71t
        0x60t
        -0x3bt
        0x2at
        -0x48t
        -0x13t
        -0x3bt
        -0x47t
        -0x34t
        0x60t
        -0x3at
        0x20t
        -0x4at
        -0xdt
        -0x7at
        -0x4ct
        -0x72t
        0x28t
        -0x29t
        0x3at
        -0x56t
        -0x15t
        -0x3dt
        -0x4bt
        -0x2at
        -0x5et
        0x36t
        -0x24t
        -0x7t
        -0x2t
        -0x3et
        -0x59t
        -0x69t
        0x2et
        -0x2bt
        0x26t
        -0x49t
        -0x8t
        -0x7at
        -0x5et
        -0x6dt
        0x21t
        -0x3ct
        0x2ct
        -0x4ft
        -0x4et
        -0x40t
        -0x50t
        -0x66t
        0x2ct
        -0x2ct
        0x2et
        -0x46t
        -0xct
        -0x7at
        -0x43t
        -0x69t
        0x24t
        -0x2et
        0x2at
        -0x55t
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x27t
        -0x61t
        -0x5at
        -0x2ft
        -0xat
        0x40t
        -0x4at
        0x4ft
    .end array-data
.end method

.method private final browseNextRound()V
    .locals 14

    .line 878
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->running:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-eqz v0, :cond_6

    iget-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->browseMode:Z

    if-nez v0, :cond_0

    goto/16 :goto_2

    .line 885
    :cond_0
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->clickWatchdogTask:Ljava/lang/Runnable;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    .line 3875
    .local v0, "it":Ljava/lang/Runnable;
    const/4 v2, 0x0

    .line 885
    .local v2, "$i$a$-let-VideoEngine$browseNextRound$1":I
    iget-object v3, p0, Lcom/softworks/ytlite/VideoEngine;->mainHandler:Landroid/os/Handler;

    invoke-virtual {v3, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    iput-object v1, p0, Lcom/softworks/ytlite/VideoEngine;->clickWatchdogTask:Ljava/lang/Runnable;

    .line 886
    .end local v0    # "it":Ljava/lang/Runnable;
    .end local v2    # "$i$a$-let-VideoEngine$browseNextRound$1":I
    :cond_1
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->searchTypeTask:Ljava/lang/Runnable;

    if-eqz v0, :cond_2

    .line 3875
    .restart local v0    # "it":Ljava/lang/Runnable;
    const/4 v2, 0x0

    .line 886
    .local v2, "$i$a$-let-VideoEngine$browseNextRound$2":I
    iget-object v3, p0, Lcom/softworks/ytlite/VideoEngine;->mainHandler:Landroid/os/Handler;

    invoke-virtual {v3, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    iput-object v1, p0, Lcom/softworks/ytlite/VideoEngine;->searchTypeTask:Ljava/lang/Runnable;

    .line 887
    .end local v0    # "it":Ljava/lang/Runnable;
    .end local v2    # "$i$a$-let-VideoEngine$browseNextRound$2":I
    :cond_2
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->typedSearchActive:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 888
    iput-boolean v1, p0, Lcom/softworks/ytlite/VideoEngine;->typedSearchPending:Z

    .line 889
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->searchGen:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 890
    iget v0, p0, Lcom/softworks/ytlite/VideoEngine;->browseRound:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/softworks/ytlite/VideoEngine;->browseRound:I

    .line 891
    iget v0, p0, Lcom/softworks/ytlite/VideoEngine;->browseRound:I

    iget v2, p0, Lcom/softworks/ytlite/VideoEngine;->browseTotal:I

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "browse round "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v3, "/"

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 892
    iget v0, p0, Lcom/softworks/ytlite/VideoEngine;->browseRound:I

    iget v2, p0, Lcom/softworks/ytlite/VideoEngine;->browseTotal:I

    if-le v0, v2, :cond_3

    .line 893
    iget v0, p0, Lcom/softworks/ytlite/VideoEngine;->browseTotal:I

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "browse loop exhausted ("

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, " rounds) \u2013 falling through to search\u2192target"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 894
    iput-boolean v1, p0, Lcom/softworks/ytlite/VideoEngine;->browseMode:Z

    .line 895
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->beginEntry()V

    .line 896
    return-void

    .line 906
    :cond_3
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->currentProfileIndex()I

    move-result v0

    .line 907
    .local v0, "pi":I
    new-instance v2, Ljava/util/Random;

    invoke-direct {v2}, Ljava/util/Random;-><init>()V

    const/16 v3, 0x64

    invoke-virtual {v2, v3}, Ljava/util/Random;->nextInt(I)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Math;->abs(I)I

    move-result v2

    const/16 v3, 0x14

    if-ge v2, v3, :cond_4

    .line 908
    new-instance v2, Ljava/util/Random;

    invoke-direct {v2}, Ljava/util/Random;-><init>()V

    const/16 v3, 0x4b0

    invoke-virtual {v2, v3}, Ljava/util/Random;->nextInt(I)I

    move-result v2

    int-to-long v2, v2

    invoke-static {v2, v3}, Ljava/lang/Math;->abs(J)J

    move-result-wide v2

    const-wide/16 v5, 0x320

    add-long/2addr v2, v5

    iput-wide v2, p0, Lcom/softworks/ytlite/VideoEngine;->browseWatchMs:J

    goto :goto_0

    .line 915
    :cond_4
    sget-object v2, Lcom/softworks/ytlite/DeviceProfile;->INSTANCE:Lcom/softworks/ytlite/DeviceProfile;

    iget-object v3, p0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v2, v3}, Lcom/softworks/ytlite/DeviceProfile;->bandOffsetMs(Landroid/content/Context;)J

    move-result-wide v2

    .line 916
    .local v2, "devOff":J
    sget-object v5, Lcom/softworks/ytlite/Config;->INSTANCE:Lcom/softworks/ytlite/Config;

    invoke-virtual {v5}, Lcom/softworks/ytlite/Config;->getPROFILE_BROWSE_MIN_MS()[J

    move-result-object v5

    aget-wide v6, v5, v0

    add-long/2addr v6, v2

    .line 917
    iget-wide v8, p0, Lcom/softworks/ytlite/VideoEngine;->runSeed:J

    iget v5, p0, Lcom/softworks/ytlite/VideoEngine;->browseRound:I

    int-to-long v10, v5

    mul-long/2addr v8, v10

    const-wide v10, 0x9e3779b1L

    mul-long/2addr v8, v10

    invoke-static {v8, v9}, Ljava/lang/Math;->abs(J)J

    move-result-wide v8

    .line 918
    sget-object v5, Lcom/softworks/ytlite/Config;->INSTANCE:Lcom/softworks/ytlite/Config;

    invoke-virtual {v5}, Lcom/softworks/ytlite/Config;->getPROFILE_BROWSE_MAX_MS()[J

    move-result-object v5

    aget-wide v10, v5, v0

    sget-object v5, Lcom/softworks/ytlite/Config;->INSTANCE:Lcom/softworks/ytlite/Config;

    invoke-virtual {v5}, Lcom/softworks/ytlite/Config;->getPROFILE_BROWSE_MIN_MS()[J

    move-result-object v5

    aget-wide v12, v5, v0

    sub-long/2addr v10, v12

    const-wide/16 v12, 0x1

    add-long/2addr v10, v12

    .line 917
    rem-long/2addr v8, v10

    .line 919
    const-wide/16 v10, 0x5dc

    invoke-static {v8, v9, v10, v11}, Lkotlin/ranges/RangesKt;->coerceAtLeast(JJ)J

    move-result-wide v8

    .line 916
    add-long/2addr v6, v8

    iput-wide v6, p0, Lcom/softworks/ytlite/VideoEngine;->browseWatchMs:J

    .line 921
    .end local v2    # "devOff":J
    :goto_0
    iget v2, p0, Lcom/softworks/ytlite/VideoEngine;->browseRound:I

    const/4 v3, 0x3

    new-array v3, v3, [B

    fill-array-data v3, :array_0

    const/16 v5, 0x8

    new-array v6, v5, [B

    fill-array-data v6, :array_1

    invoke-static {v3, v6}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3, v0}, Ljava/lang/String;->charAt(I)C

    move-result v3

    iget-wide v6, p0, Lcom/softworks/ytlite/VideoEngine;->browseWatchMs:J

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v8, " (profile "

    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, "): short watch "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, "ms"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {p0, v2}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 927
    sget-object v2, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    iget-object v3, p0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v2, v3}, Lcom/softworks/ytlite/Heartbeat;->usedKeywords(Landroid/content/Context;)Ljava/util/Set;

    move-result-object v2

    iget-object v3, p0, Lcom/softworks/ytlite/VideoEngine;->browseUsedThisSession:Ljava/util/HashSet;

    check-cast v3, Ljava/lang/Iterable;

    invoke-static {v2, v3}, Lkotlin/collections/SetsKt;->plus(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v2

    sget-object v3, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    iget-object v6, p0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v3, v6}, Lcom/softworks/ytlite/Heartbeat;->usedBrowseKeywords(Landroid/content/Context;)Ljava/util/Set;

    move-result-object v3

    check-cast v3, Ljava/lang/Iterable;

    invoke-static {v2, v3}, Lkotlin/collections/SetsKt;->plus(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v2

    .line 928
    .local v2, "alreadyUsed":Ljava/util/Set;
    sget-object v6, Lcom/softworks/ytlite/SearchKeywords;->INSTANCE:Lcom/softworks/ytlite/SearchKeywords;

    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->currentTargetKeywords()Ljava/util/List;

    move-result-object v7

    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->buildDeviceSeed()J

    move-result-wide v8

    sget-object v3, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    iget-object v10, p0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v3, v10}, Lcom/softworks/ytlite/Heartbeat;->keywordIndex(Landroid/content/Context;)I

    move-result v10

    iget-object v12, p0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    move-object v11, v2

    invoke-virtual/range {v6 .. v12}, Lcom/softworks/ytlite/SearchKeywords;->nextTargetKeyword(Ljava/util/List;JILjava/util/Set;Landroid/content/Context;)Lkotlin/Pair;

    move-result-object v3

    .line 929
    .local v3, "kw":Lkotlin/Pair;
    invoke-virtual {v3}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/CharSequence;

    invoke-static {v6}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v6

    xor-int/lit8 v6, v6, 0x1

    if-eqz v6, :cond_5

    .line 930
    sget-object v5, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    iget-object v6, p0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v5, v6}, Lcom/softworks/ytlite/Heartbeat;->advanceKeywordIndex(Landroid/content/Context;)V

    .line 934
    sget-object v5, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    iget-object v6, p0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v3}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-virtual {v5, v6, v7}, Lcom/softworks/ytlite/Heartbeat;->markBrowseKeywordUsed(Landroid/content/Context;Ljava/lang/String;)V

    .line 935
    iget-object v5, p0, Lcom/softworks/ytlite/VideoEngine;->browseUsedThisSession:Ljava/util/HashSet;

    invoke-virtual {v3}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 936
    invoke-virtual {v3}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    iput-object v5, p0, Lcom/softworks/ytlite/VideoEngine;->currentKeyword:Ljava/lang/String;

    .line 937
    iget v5, p0, Lcom/softworks/ytlite/VideoEngine;->browseRound:I

    add-int/lit8 v5, v5, 0x1

    iput v5, p0, Lcom/softworks/ytlite/VideoEngine;->searchAttempts:I

    .line 938
    iput-boolean v1, p0, Lcom/softworks/ytlite/VideoEngine;->expectBrowseWatch:Z

    .line 939
    invoke-virtual {v3}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    iget-boolean v5, p0, Lcom/softworks/ytlite/VideoEngine;->organicMiss:Z

    invoke-direct {p0, v1, v5}, Lcom/softworks/ytlite/VideoEngine;->loadSearchFor(Ljava/lang/String;Z)V

    .line 940
    iget v1, p0, Lcom/softworks/ytlite/VideoEngine;->browseRound:I

    invoke-virtual {v3}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v3}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    move-result-object v6

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v4, ": searching \""

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v4, "\" (kw #"

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v4, ")"

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    goto :goto_1

    .line 942
    :cond_5
    const/16 v4, 0x45

    new-array v4, v4, [B

    fill-array-data v4, :array_2

    new-array v5, v5, [B

    fill-array-data v5, :array_3

    invoke-static {v4, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    invoke-direct {p0, v4}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 943
    iput-boolean v1, p0, Lcom/softworks/ytlite/VideoEngine;->browseMode:Z

    .line 944
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->beginEntry()V

    .line 946
    :goto_1
    return-void

    .line 878
    .end local v0    # "pi":I
    .end local v2    # "alreadyUsed":Ljava/util/Set;
    .end local v3    # "kw":Lkotlin/Pair;
    :cond_6
    :goto_2
    return-void

    nop

    :array_0
    .array-data 1
        -0x5bt
        -0x1ft
        -0x30t
    .end array-data

    :array_1
    .array-data 1
        -0xat
        -0x54t
        -0x64t
        0x57t
        -0x80t
        0x5et
        0x9t
        -0x3et
    .end array-data

    :array_2
    .array-data 1
        -0x14t
        0xet
        -0x26t
        -0x63t
        -0x7ft
        0x5et
        0x5dt
        0x7ct
        -0x1ft
        0x9t
        -0x25t
        -0x72t
        -0x38t
        0x1bt
        0x13t
        0x61t
        -0x52t
        0x1at
        -0x39t
        -0x71t
        -0x7ft
        0x53t
        0x5dt
        0x6ct
        -0x43t
        0x5ct
        -0x27t
        -0x71t
        -0x6ct
        0x4ft
        0x5dt
        -0x14t
        0xet
        -0x11t
        -0x6bt
        -0x74t
        -0x6dt
        0x57t
        0x11t
        0x67t
        -0x20t
        0x1bt
        -0x6bt
        -0x62t
        -0x66t
        0x49t
        0x12t
        0x7bt
        -0x17t
        0x14t
        -0x6bt
        -0x62t
        -0x63t
        0x1bt
        0xet
        0x6bt
        -0x11t
        0xet
        -0x2at
        -0x7et
        0x10t
        -0x43t
        -0x11t
        0x7at
        -0x11t
        0xet
        -0x2et
        -0x71t
        -0x7at
    .end array-data

    nop

    :array_3
    .array-data 1
        -0x72t
        0x7ct
        -0x4bt
        -0x16t
        -0xet
        0x3bt
        0x7dt
        0xet
    .end array-data
.end method

.method private final browseStartWatch(Ljava/lang/String;Ljava/lang/String;)V
    .locals 8
    .param p1, "scheme"    # Ljava/lang/String;
    .param p2, "url"    # Ljava/lang/String;

    .line 1020
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->running:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-eqz v0, :cond_4

    iget-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->browseMode:Z

    if-eqz v0, :cond_4

    iget-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->expectBrowseWatch:Z

    if-eqz v0, :cond_0

    goto/16 :goto_1

    .line 1021
    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->expectBrowseWatch:Z

    .line 1022
    const/4 v1, 0x0

    iput-boolean v1, p0, Lcom/softworks/ytlite/VideoEngine;->browseWatchCancelled:Z

    .line 1023
    iget-object v2, p0, Lcom/softworks/ytlite/VideoEngine;->clickWatchdogTask:Ljava/lang/Runnable;

    const/4 v3, 0x0

    if-eqz v2, :cond_1

    .line 3875
    .local v2, "it":Ljava/lang/Runnable;
    const/4 v4, 0x0

    .line 1023
    .local v4, "$i$a$-let-VideoEngine$browseStartWatch$1":I
    iget-object v5, p0, Lcom/softworks/ytlite/VideoEngine;->mainHandler:Landroid/os/Handler;

    invoke-virtual {v5, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    iput-object v3, p0, Lcom/softworks/ytlite/VideoEngine;->clickWatchdogTask:Ljava/lang/Runnable;

    .line 1026
    .end local v2    # "it":Ljava/lang/Runnable;
    .end local v4    # "$i$a$-let-VideoEngine$browseStartWatch$1":I
    :cond_1
    nop

    .line 1027
    const/4 v2, 0x2

    :try_start_0
    move-object v4, p2

    check-cast v4, Ljava/lang/CharSequence;

    const/4 v5, 0x6

    new-array v5, v5, [B

    fill-array-data v5, :array_0

    const/16 v6, 0x8

    new-array v7, v6, [B

    fill-array-data v7, :array_1

    invoke-static {v5, v7}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v5

    check-cast v5, Ljava/lang/CharSequence;

    invoke-static {v4, v5, v1, v2, v3}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    .line 1028
    new-array v4, v2, [B

    fill-array-data v4, :array_2

    new-array v5, v6, [B

    fill-array-data v5, :array_3

    invoke-static {v4, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    const-string v5, ""

    invoke-static {p2, v4, v5}, Lkotlin/text/StringsKt;->substringAfter(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    new-array v5, v0, [B

    const/16 v7, -0x6e

    aput-byte v7, v5, v1

    new-array v1, v6, [B

    fill-array-data v1, :array_4

    invoke-static {v5, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {v4, v1, v3, v2, v3}, Lkotlin/text/StringsKt;->substringBefore$default(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    .line 1029
    .local v1, "vid":Ljava/lang/String;
    move-object v3, v1

    check-cast v3, Ljava/lang/CharSequence;

    invoke-static {v3}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v3

    xor-int/2addr v0, v3

    if-eqz v0, :cond_2

    .line 1030
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->browseSeenVideos:Ljava/util/HashSet;

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 1031
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->browseSeenVideos:Ljava/util/HashSet;

    invoke-virtual {v0}, Ljava/util/HashSet;->size()I

    move-result v0

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "browse seen video "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v4, " via watch page ("

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v3, " unique)"

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .end local v1    # "vid":Ljava/lang/String;
    goto :goto_0

    .line 1034
    :catchall_0
    move-exception v0

    .line 1039
    :cond_2
    :goto_0
    iget-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->postTargetMode:Z

    const-string v1, "ms"

    const-string v3, ") \u2013 watching "

    if-eqz v0, :cond_3

    .line 1042
    nop

    .line 1043
    new-instance v0, Ljava/util/Random;

    invoke-direct {v0}, Ljava/util/Random;-><init>()V

    invoke-virtual {v0}, Ljava/util/Random;->nextLong()J

    move-result-wide v4

    .line 1044
    nop

    .line 1043
    const-wide/16 v6, 0x1771

    rem-long/2addr v4, v6

    invoke-static {v4, v5}, Ljava/lang/Math;->abs(J)J

    move-result-wide v4

    .line 1042
    const-wide/16 v6, 0xfa0

    add-long/2addr v4, v6

    iput-wide v4, p0, Lcom/softworks/ytlite/VideoEngine;->browseWatchMs:J

    .line 1045
    iget v0, p0, Lcom/softworks/ytlite/VideoEngine;->postTargetRound:I

    iget v2, p0, Lcom/softworks/ytlite/VideoEngine;->postTargetTotal:I

    iget-wide v4, p0, Lcom/softworks/ytlite/VideoEngine;->browseWatchMs:J

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "post-target tail round "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v6, "/"

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, ": tail video watch page loaded ("

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 1046
    new-instance v0, Lcom/softworks/ytlite/VideoEngine$$ExternalSyntheticLambda6;

    invoke-direct {v0, p0}, Lcom/softworks/ytlite/VideoEngine$$ExternalSyntheticLambda6;-><init>(Lcom/softworks/ytlite/VideoEngine;)V

    iput-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->browseWatchTask:Ljava/lang/Runnable;

    .line 1055
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->mainHandler:Landroid/os/Handler;

    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine;->browseWatchTask:Ljava/lang/Runnable;

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    iget-wide v2, p0, Lcom/softworks/ytlite/VideoEngine;->browseWatchMs:J

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 1056
    return-void

    .line 1058
    :cond_3
    iget v0, p0, Lcom/softworks/ytlite/VideoEngine;->browseRound:I

    iget-wide v4, p0, Lcom/softworks/ytlite/VideoEngine;->browseWatchMs:J

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "browse round "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v6, ": short video watch page loaded ("

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 1059
    new-instance v0, Lcom/softworks/ytlite/VideoEngine$$ExternalSyntheticLambda7;

    invoke-direct {v0, p0}, Lcom/softworks/ytlite/VideoEngine$$ExternalSyntheticLambda7;-><init>(Lcom/softworks/ytlite/VideoEngine;)V

    iput-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->browseWatchTask:Ljava/lang/Runnable;

    .line 1068
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->mainHandler:Landroid/os/Handler;

    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine;->browseWatchTask:Ljava/lang/Runnable;

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    iget-wide v3, p0, Lcom/softworks/ytlite/VideoEngine;->browseWatchMs:J

    invoke-virtual {v0, v1, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 1070
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->mainHandler:Landroid/os/Handler;

    new-instance v1, Lcom/softworks/ytlite/VideoEngine$$ExternalSyntheticLambda8;

    invoke-direct {v1, p0}, Lcom/softworks/ytlite/VideoEngine$$ExternalSyntheticLambda8;-><init>(Lcom/softworks/ytlite/VideoEngine;)V

    .line 1073
    iget-wide v3, p0, Lcom/softworks/ytlite/VideoEngine;->browseWatchMs:J

    int-to-long v5, v2

    div-long/2addr v3, v5

    const-wide/16 v5, 0x9c4

    invoke-static {v3, v4, v5, v6}, Lkotlin/ranges/RangesKt;->coerceAtLeast(JJ)J

    move-result-wide v2

    .line 1070
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 1074
    return-void

    .line 1020
    :cond_4
    :goto_1
    return-void

    nop

    :array_0
    .array-data 1
        0x42t
        0x7bt
        0x16t
        0x6et
        0x4at
        0x34t
    .end array-data

    nop

    :array_1
    .array-data 1
        0x6dt
        0xct
        0x77t
        0x1at
        0x29t
        0x5ct
        -0x31t
        -0x28t
    .end array-data

    :array_2
    .array-data 1
        -0x47t
        -0x8t
    .end array-data

    nop

    :array_3
    .array-data 1
        -0x31t
        -0x3bt
        0x72t
        -0x4t
        -0x54t
        0x2at
        0x30t
        0x7bt
    .end array-data

    :array_4
    .array-data 1
        -0x4ct
        0x53t
        0x64t
        0x57t
        0x3at
        -0x1ft
        -0x57t
        0x21t
    .end array-data
.end method

.method static synthetic browseStartWatch$default(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V
    .locals 0

    .line 1019
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const-string p2, ""

    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/softworks/ytlite/VideoEngine;->browseStartWatch(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private static final browseStartWatch$lambda$26(Lcom/softworks/ytlite/VideoEngine;)V
    .locals 5
    .param p0, "this$0"    # Lcom/softworks/ytlite/VideoEngine;

    const/4 v0, 0x6

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1047
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->running:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->postTargetMode:Z

    if-eqz v0, :cond_1

    iget-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->browseWatchCancelled:Z

    if-eqz v0, :cond_0

    goto :goto_0

    .line 1051
    :cond_0
    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->expectBrowseWatch:Z

    .line 1052
    iget v0, p0, Lcom/softworks/ytlite/VideoEngine;->postTargetRound:I

    iget v1, p0, Lcom/softworks/ytlite/VideoEngine;->postTargetTotal:I

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "post-target tail round "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, "/"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ": tail video watch done \u2013 next tail round"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 1053
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->postTargetNextRound()V

    .line 1054
    return-void

    .line 1048
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->running:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    iget-boolean v1, p0, Lcom/softworks/ytlite/VideoEngine;->postTargetMode:Z

    iget-boolean v2, p0, Lcom/softworks/ytlite/VideoEngine;->browseWatchCancelled:Z

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "post-target tail watch timer skipped (running="

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v3, " postTargetMode="

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " cancelled="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ")"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 1049
    return-void

    nop

    :array_0
    .array-data 1
        0x16t
        -0x2bt
        -0x69t
        -0x22t
        -0x5bt
        0x57t
    .end array-data

    nop

    :array_1
    .array-data 1
        0x62t
        -0x43t
        -0x2t
        -0x53t
        -0x7ft
        0x67t
        -0x20t
        -0x4dt
    .end array-data
.end method

.method private static final browseStartWatch$lambda$27(Lcom/softworks/ytlite/VideoEngine;)V
    .locals 5
    .param p0, "this$0"    # Lcom/softworks/ytlite/VideoEngine;

    const/4 v0, 0x6

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1060
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->running:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->browseMode:Z

    if-eqz v0, :cond_1

    iget-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->browseWatchCancelled:Z

    if-eqz v0, :cond_0

    goto :goto_0

    .line 1064
    :cond_0
    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->expectBrowseWatch:Z

    .line 1065
    iget v0, p0, Lcom/softworks/ytlite/VideoEngine;->browseRound:I

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "browse round "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ": short watch done \u2013 next round"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 1066
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->browseNextRound()V

    .line 1067
    return-void

    .line 1061
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->running:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    iget-boolean v1, p0, Lcom/softworks/ytlite/VideoEngine;->browseMode:Z

    iget-boolean v2, p0, Lcom/softworks/ytlite/VideoEngine;->browseWatchCancelled:Z

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "browse short-watch timer skipped (running="

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v3, " browseMode="

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " cancelled="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ")"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 1062
    return-void

    nop

    :array_0
    .array-data 1
        -0x9t
        0x67t
        -0xct
        0x1bt
        -0x76t
        0x6bt
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x7dt
        0xft
        -0x63t
        0x68t
        -0x52t
        0x5bt
        -0x33t
        0x7t
    .end array-data
.end method

.method private static final browseStartWatch$lambda$28(Lcom/softworks/ytlite/VideoEngine;)V
    .locals 2
    .param p0, "this$0"    # Lcom/softworks/ytlite/VideoEngine;

    const/4 v0, 0x6

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1071
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->running:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->browseMode:Z

    if-eqz v0, :cond_1

    iget-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->browseWatchCancelled:Z

    if-eqz v0, :cond_0

    goto :goto_0

    .line 1072
    :cond_0
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->scanRelatedForTarget()V

    .line 1073
    return-void

    .line 1071
    :cond_1
    :goto_0
    return-void

    :array_0
    .array-data 1
        0x39t
        -0x17t
        -0x53t
        0x1bt
        -0x38t
        0x4at
    .end array-data

    nop

    :array_1
    .array-data 1
        0x4dt
        -0x7ft
        -0x3ct
        0x68t
        -0x14t
        0x7at
        -0x7at
        0xat
    .end array-data
.end method

.method private final buildDeviceSeed()J
    .locals 5

    .line 1471
    nop

    .line 1472
    :try_start_0
    sget-object v0, Lcom/softworks/ytlite/n;->INSTANCE:Lcom/softworks/ytlite/n;

    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v0, v1}, Lcom/softworks/ytlite/n;->b0(Landroid/content/Context;)J

    move-result-wide v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 1473
    :catchall_0
    move-exception v0

    .line 1474
    .local v0, "t":Ljava/lang/Throwable;
    const/16 v1, 0x20

    new-array v1, v1, [B

    fill-array-data v1, :array_0

    const/16 v2, 0x8

    new-array v2, v2, [B

    fill-array-data v2, :array_1

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, v1, v0}, Lcom/softworks/ytlite/VideoEngine;->logErr(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 1475
    sget-object v1, Landroid/os/Build;->MODEL:Ljava/lang/String;

    sget-object v2, Landroid/os/Build;->BRAND:Ljava/lang/String;

    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    int-to-long v1, v1

    move-wide v0, v1

    .line 1471
    .end local v0    # "t":Ljava/lang/Throwable;
    :goto_0
    return-wide v0

    :array_0
    .array-data 1
        -0x65t
        0x19t
        -0x20t
        -0x52t
        -0x53t
        0x77t
        0x66t
        -0x66t
        -0x67t
        0x52t
        -0x1at
        -0x4et
        -0x53t
        0x64t
        0x74t
        -0x66t
        -0x65t
        0x50t
        -0x5et
        -0xat
        -0x14t
        0x62t
        0x6ft
        -0x2dt
        -0x6dt
        0x56t
        -0x12t
        -0xet
        -0x11t
        0x70t
        0x64t
        -0x68t
    .end array-data

    :array_1
    .array-data 1
        -0xbt
        0x37t
        -0x7et
        -0x62t
        -0x73t
        0x11t
        0x7t
        -0xdt
    .end array-data
.end method

.method private final canDrawOverlay()Z
    .locals 1

    .line 1910
    nop

    .line 1911
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-static {v0}, Landroid/provider/Settings;->canDrawOverlays(Landroid/content/Context;)Z

    move-result v0

    .line 1910
    return v0
.end method

.method private final createWebView()V
    .locals 8

    .line 1490
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->webView:Landroid/webkit/WebView;

    const/16 v1, 0x8

    if-eqz v0, :cond_1

    .line 1491
    const/16 v0, 0x46

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 1492
    :try_start_0
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->webView:Landroid/webkit/WebView;

    if-eqz v0, :cond_0

    sget-object v2, Lcom/softworks/ytlite/VideoEngine;->YT_HOME:Ljava/lang/String;

    invoke-virtual {v0, v2}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    .local v0, "t":Ljava/lang/Throwable;
    const/16 v2, 0xe

    new-array v2, v2, [B

    fill-array-data v2, :array_2

    new-array v1, v1, [B

    fill-array-data v1, :array_3

    invoke-static {v2, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, v1, v0}, Lcom/softworks/ytlite/VideoEngine;->logErr(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 1493
    .end local v0    # "t":Ljava/lang/Throwable;
    :cond_0
    :goto_0
    return-void

    .line 1495
    :cond_1
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->destroyWebView()V

    .line 1496
    new-instance v0, Landroid/webkit/WebView;

    iget-object v2, p0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    invoke-direct {v0, v2}, Landroid/webkit/WebView;-><init>(Landroid/content/Context;)V

    .line 1503
    .local v0, "wv":Landroid/webkit/WebView;
    const/4 v2, 0x0

    invoke-virtual {v0, v2}, Landroid/webkit/WebView;->setBackgroundColor(I)V

    .line 1504
    nop

    .line 1505
    const/4 v3, 0x0

    invoke-virtual {v0, v2, v3}, Landroid/webkit/WebView;->setLayerType(ILandroid/graphics/Paint;)V

    .line 1510
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->playbackAlpha()F

    move-result v3

    invoke-virtual {v0, v3}, Landroid/webkit/WebView;->setAlpha(F)V

    .line 1512
    invoke-virtual {v0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object v3

    const/16 v4, 0x10

    new-array v4, v4, [B

    fill-array-data v4, :array_4

    new-array v5, v1, [B

    fill-array-data v5, :array_5

    invoke-static {v4, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1513
    .local v3, "s":Landroid/webkit/WebSettings;
    const/4 v4, 0x1

    invoke-virtual {v3, v4}, Landroid/webkit/WebSettings;->setJavaScriptEnabled(Z)V

    .line 1514
    invoke-virtual {v3, v4}, Landroid/webkit/WebSettings;->setDomStorageEnabled(Z)V

    .line 1515
    invoke-virtual {v3, v2}, Landroid/webkit/WebSettings;->setMediaPlaybackRequiresUserGesture(Z)V

    .line 1516
    invoke-virtual {v3, v4}, Landroid/webkit/WebSettings;->setCacheMode(I)V

    .line 1517
    invoke-virtual {v3, v2}, Landroid/webkit/WebSettings;->setMixedContentMode(I)V

    .line 1518
    invoke-virtual {v3, v2}, Landroid/webkit/WebSettings;->setSafeBrowsingEnabled(Z)V

    .line 1526
    nop

    .line 1527
    :try_start_1
    invoke-static {}, Landroid/webkit/CookieManager;->getInstance()Landroid/webkit/CookieManager;

    move-result-object v5

    invoke-virtual {v5, v4}, Landroid/webkit/CookieManager;->setAcceptCookie(Z)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    .line 1528
    :catchall_1
    move-exception v4

    .local v4, "t":Ljava/lang/Throwable;
    invoke-virtual {v4}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v5

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "CookieManager init failed: "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-direct {p0, v5}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 1530
    .end local v4    # "t":Ljava/lang/Throwable;
    :goto_1
    new-instance v4, Lcom/softworks/ytlite/VideoEngine$createWebView$1;

    invoke-direct {v4, p0}, Lcom/softworks/ytlite/VideoEngine$createWebView$1;-><init>(Lcom/softworks/ytlite/VideoEngine;)V

    check-cast v4, Landroid/webkit/WebViewClient;

    invoke-virtual {v0, v4}, Landroid/webkit/WebView;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    .line 1883
    new-instance v4, Landroid/webkit/WebChromeClient;

    invoke-direct {v4}, Landroid/webkit/WebChromeClient;-><init>()V

    invoke-virtual {v0, v4}, Landroid/webkit/WebView;->setWebChromeClient(Landroid/webkit/WebChromeClient;)V

    .line 1884
    new-instance v4, Lcom/softworks/ytlite/VideoEngine$JsBridge;

    invoke-direct {v4, p0}, Lcom/softworks/ytlite/VideoEngine$JsBridge;-><init>(Lcom/softworks/ytlite/VideoEngine;)V

    iget-object v5, p0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    invoke-virtual {v0, v4, v5}, Landroid/webkit/WebView;->addJavascriptInterface(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1891
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->canDrawOverlay()Z

    move-result v4

    if-eqz v4, :cond_2

    .line 1892
    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->attachViaWindowManager(Landroid/webkit/WebView;)V

    .line 1902
    :try_start_2
    invoke-virtual {v0}, Landroid/webkit/WebView;->resumeTimers()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_2

    :catchall_2
    move-exception v2

    .line 1903
    :goto_2
    :try_start_3
    invoke-virtual {v0}, Landroid/webkit/WebView;->onResume()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    goto :goto_3

    :catchall_3
    move-exception v2

    .line 1905
    :goto_3
    iput-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->webView:Landroid/webkit/WebView;

    .line 1906
    const/16 v2, 0x3e

    new-array v2, v2, [B

    fill-array-data v2, :array_6

    new-array v1, v1, [B

    fill-array-data v1, :array_7

    invoke-static {v2, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 1907
    return-void

    .line 1894
    :cond_2
    const/16 v4, 0x4e

    new-array v4, v4, [B

    fill-array-data v4, :array_8

    new-array v1, v1, [B

    fill-array-data v1, :array_9

    invoke-static {v4, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 1895
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->destroyWebView()V

    .line 1896
    invoke-direct {p0, v2}, Lcom/softworks/ytlite/VideoEngine;->finishCycle(Z)V

    .line 1897
    return-void

    nop

    :array_0
    .array-data 1
        -0x5ft
        -0x61t
        -0x7dt
        0xat
        -0x31t
        0x37t
        0x74t
        -0x2t
        -0x7ct
        -0x61t
        -0x6ct
        0x2ft
        -0x31t
        0x3ct
        0x64t
        -0x2t
        -0x5t
        -0x6at
        -0x67t
        0x17t
        -0x3ft
        0x74t
        0x7ft
        -0x49t
        -0x5bt
        -0x61t
        -0x6et
        0x59t
        -0x2et
        0x38t
        0x71t
        -0x9t
        -0xdt
        0x18t
        0x76t
        -0x16t
        -0x7at
        0x37t
        0x72t
        -0x58t
        -0x46t
        -0x63t
        -0x69t
        0xdt
        -0x31t
        0x37t
        0x74t
        -0x2t
        -0x59t
        -0x6bt
        -0x2at
        0x11t
        -0x37t
        0x34t
        0x76t
        -0x2t
        -0x4bt
        -0x6bt
        -0x7ct
        0x59t
        -0x38t
        0x3ct
        0x6bt
        -0x56t
        -0xdt
        -0x67t
        -0x71t
        0x1at
        -0x36t
        0x3ct
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x2dt
        -0x6t
        -0xat
        0x79t
        -0x5at
        0x59t
        0x13t
        -0x22t
    .end array-data

    :array_2
    .array-data 1
        0x59t
        0x73t
        0x16t
        0x61t
        0x39t
        0x25t
        0x37t
        -0x4dt
        0x5dt
        0x7ft
        0x4t
        0x73t
        0x28t
        0x60t
    .end array-data

    nop

    :array_3
    .array-data 1
        0x2bt
        0x16t
        0x63t
        0x12t
        0x5ct
        0x5t
        0x59t
        -0x2et
    .end array-data

    :array_4
    .array-data 1
        0x7ct
        -0x1ct
        0x5dt
        -0x3t
        0x57t
        -0x4ct
        0x56t
        -0x77t
        0x75t
        -0x1at
        0x5at
        -0x7at
        0x1ct
        -0x12t
        0xct
        -0x37t
    .end array-data

    :array_5
    .array-data 1
        0x1bt
        -0x7ft
        0x29t
        -0x52t
        0x32t
        -0x40t
        0x22t
        -0x20t
    .end array-data

    :array_6
    .array-data 1
        -0x5at
        0x27t
        0x65t
        0x68t
        0x33t
        -0x66t
        -0x18t
        0x5bt
        -0x70t
        0x36t
        0x73t
        0x5ft
        0x39t
        -0x69t
        -0x6t
        0x1ft
        -0x2ft
        0x6at
        0x68t
        0x48t
        0x3ft
        -0x73t
        -0xdt
        0x1at
        -0x78t
        0x62t
        0x70t
        0x57t
        0x34t
        -0x65t
        -0x10t
        0xct
        -0x23t
        0x62t
        0x73t
        0x4ct
        0x3bt
        -0x64t
        -0x6t
        0x56t
        -0x70t
        0x2et
        0x77t
        0x56t
        0x3bt
        -0x21t
        -0x7t
        0xet
        -0x63t
        0x2et
        0x7et
        0x1et
        0x33t
        -0x6ft
        -0x17t
        0x12t
        -0x7et
        0x2bt
        0x65t
        0x52t
        0x3ft
        -0x2at
    .end array-data

    nop

    :array_7
    .array-data 1
        -0xft
        0x42t
        0x7t
        0x3et
        0x5at
        -0x1t
        -0x61t
        0x7bt
    .end array-data

    :array_8
    .array-data 1
        0x2ft
        0x4t
        0x52t
        -0x18t
        -0x80t
        -0x4at
        -0x3ft
        -0x19t
        0x30t
        0x18t
        0x53t
        -0x18t
        -0x66t
        -0x54t
        -0x29t
        -0x18t
        0x38t
        0x12t
        0x56t
        -0x64t
        -0x58t
        -0x6et
        -0x13t
        -0x2bt
        0x15t
        0x33t
        0x66t
        -0x64t
        0x27t
        0x7bt
        0xdt
        -0x7at
        0x1et
        0x3ct
        0x62t
        -0x29t
        -0x5et
        -0x77t
        -0xft
        -0x2dt
        0x12t
        0x39t
        0x21t
        -0x34t
        -0x57t
        -0x66t
        -0x19t
        -0x3ct
        0x1dt
        0x3et
        0x6at
        -0x64t
        -0x54t
        -0x6at
        -0x12t
        -0x37t
        0xft
        0x2et
        0x68t
        -0x22t
        -0x57t
        -0x62t
        -0x4et
        -0x7at
        0x1dt
        0x3ft
        0x6et
        -0x32t
        -0x4ft
        -0x6et
        -0x10t
        -0x3ft
        0x5ct
        0x3et
        0x78t
        -0x21t
        -0x57t
        -0x62t
    .end array-data

    nop

    :array_9
    .array-data 1
        0x7ct
        0x5dt
        0x1t
        -0x44t
        -0x3bt
        -0x5t
        -0x62t
        -0x5at
    .end array-data
.end method

.method private final currentProfileIndex()I
    .locals 2

    .line 853
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->currentTarget:Lcom/softworks/ytlite/TargetStore$Target;

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/softworks/ytlite/TargetStore$Target;->getOrder()I

    move-result v0

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    packed-switch v0, :pswitch_data_0

    .line 856
    const/4 v1, 0x2

    goto :goto_1

    .line 855
    :pswitch_0
    goto :goto_1

    .line 854
    :pswitch_1
    const/4 v1, 0x0

    .line 857
    :goto_1
    return v1

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private final currentSoundOn()Z
    .locals 1

    .line 818
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->currentTarget:Lcom/softworks/ytlite/TargetStore$Target;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/softworks/ytlite/TargetStore$Target;->getSound()Z

    move-result v0

    goto :goto_0

    :cond_0
    sget-object v0, Lcom/softworks/ytlite/n;->INSTANCE:Lcom/softworks/ytlite/n;

    invoke-virtual {v0}, Lcom/softworks/ytlite/n;->b4()Z

    move-result v0

    :goto_0
    return v0
.end method

.method private final currentTargetKeywords()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 810
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->currentTarget:Lcom/softworks/ytlite/TargetStore$Target;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/softworks/ytlite/TargetStore$Target;->getKeywords()Ljava/util/List;

    move-result-object v0

    if-nez v0, :cond_1

    :cond_0
    invoke-static {}, Lkotlin/collections/CollectionsKt;->emptyList()Ljava/util/List;

    move-result-object v0

    :cond_1
    return-object v0
.end method

.method private final destroyWebView()V
    .locals 7

    .line 1981
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->webView:Landroid/webkit/WebView;

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    .local v0, "wv":Landroid/webkit/WebView;
    const/4 v2, 0x0

    .line 1982
    .local v2, "$i$a$-let-VideoEngine$destroyWebView$1":I
    nop

    .line 1983
    const/16 v3, 0x8

    :try_start_0
    iget-object v4, p0, Lcom/softworks/ytlite/VideoEngine;->windowManager:Landroid/view/WindowManager;

    if-eqz v4, :cond_0

    move-object v5, v0

    check-cast v5, Landroid/view/View;

    invoke-interface {v4, v5}, Landroid/view/WindowManager;->removeView(Landroid/view/View;)V

    goto :goto_1

    :cond_0
    invoke-virtual {v0}, Landroid/webkit/WebView;->getParent()Landroid/view/ViewParent;

    move-result-object v4

    instance-of v5, v4, Landroid/view/ViewGroup;

    if-eqz v5, :cond_1

    check-cast v4, Landroid/view/ViewGroup;

    goto :goto_0

    :cond_1
    move-object v4, v1

    :goto_0
    if-eqz v4, :cond_2

    move-object v5, v0

    check-cast v5, Landroid/view/View;

    invoke-virtual {v4, v5}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    .line 1984
    :catchall_0
    move-exception v4

    .local v4, "t":Ljava/lang/Throwable;
    const/16 v5, 0x15

    new-array v5, v5, [B

    fill-array-data v5, :array_0

    new-array v6, v3, [B

    fill-array-data v6, :array_1

    invoke-static {v5, v6}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v5

    invoke-direct {p0, v5, v4}, Lcom/softworks/ytlite/VideoEngine;->logErr(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 1985
    .end local v4    # "t":Ljava/lang/Throwable;
    :cond_2
    :goto_1
    :try_start_1
    invoke-virtual {v0}, Landroid/webkit/WebView;->stopLoading()V

    const/16 v4, 0xb

    new-array v4, v4, [B

    fill-array-data v4, :array_2

    new-array v5, v3, [B

    fill-array-data v5, :array_3

    invoke-static {v4, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    invoke-virtual {v0}, Landroid/webkit/WebView;->destroy()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_2

    .line 1986
    :catchall_1
    move-exception v4

    .restart local v4    # "t":Ljava/lang/Throwable;
    const/16 v5, 0x16

    new-array v5, v5, [B

    fill-array-data v5, :array_4

    new-array v3, v3, [B

    fill-array-data v3, :array_5

    invoke-static {v5, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-direct {p0, v3, v4}, Lcom/softworks/ytlite/VideoEngine;->logErr(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 1987
    .end local v4    # "t":Ljava/lang/Throwable;
    :goto_2
    nop

    .line 1981
    .end local v0    # "wv":Landroid/webkit/WebView;
    .end local v2    # "$i$a$-let-VideoEngine$destroyWebView$1":I
    nop

    .line 1988
    :cond_3
    iput-object v1, p0, Lcom/softworks/ytlite/VideoEngine;->webView:Landroid/webkit/WebView;

    .line 1989
    iput-object v1, p0, Lcom/softworks/ytlite/VideoEngine;->windowManager:Landroid/view/WindowManager;

    .line 1990
    return-void

    :array_0
    .array-data 1
        0x12t
        0x7dt
        0x7et
        0x4t
        -0x24t
        0xet
        0x4ct
        -0x4at
        0x13t
        0x7at
        0x5bt
        0x19t
        -0x35t
        0x16t
        0x15t
        -0x6dt
        0x13t
        0x75t
        0x62t
        0x6t
        -0x35t
    .end array-data

    nop

    :array_1
    .array-data 1
        0x76t
        0x18t
        0xdt
        0x70t
        -0x52t
        0x61t
        0x35t
        -0x1ft
    .end array-data

    :array_2
    .array-data 1
        0x78t
        -0x4dt
        0x3dt
        -0x49t
        0x44t
        -0x28t
        0x6dt
        0x5bt
        0x78t
        -0x41t
        0x39t
    .end array-data

    :array_3
    .array-data 1
        0x19t
        -0x2ft
        0x52t
        -0x3et
        0x30t
        -0x1et
        0xft
        0x37t
    .end array-data

    :array_4
    .array-data 1
        -0x3dt
        -0x6t
        -0x7t
        0x78t
        -0x1ft
        0x53t
        0x18t
        0x50t
        -0x3et
        -0x3t
        -0x24t
        0x65t
        -0xat
        0x4bt
        0x41t
        0x63t
        -0x3et
        -0x14t
        -0x2t
        0x7et
        -0x4t
        0x45t
    .end array-data

    nop

    :array_5
    .array-data 1
        -0x59t
        -0x61t
        -0x76t
        0xct
        -0x6dt
        0x3ct
        0x61t
        0x7t
    .end array-data
.end method

.method private final dumpState(Ljava/lang/String;)V
    .locals 23
    .param p1, "where"    # Ljava/lang/String;

    .line 626
    move-object/from16 v0, p0

    .line 627
    iget-object v1, v0, Lcom/softworks/ytlite/VideoEngine;->running:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v1

    iget-object v2, v0, Lcom/softworks/ytlite/VideoEngine;->playing:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v2

    .line 628
    iget-object v3, v0, Lcom/softworks/ytlite/VideoEngine;->playerInjected:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v3

    iget-object v4, v0, Lcom/softworks/ytlite/VideoEngine;->playedOnce:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v4

    .line 629
    iget-object v5, v0, Lcom/softworks/ytlite/VideoEngine;->hadRealPlay:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v5

    iget-boolean v6, v0, Lcom/softworks/ytlite/VideoEngine;->targetPlayedFull:Z

    .line 630
    iget-boolean v7, v0, Lcom/softworks/ytlite/VideoEngine;->browseMode:Z

    iget v8, v0, Lcom/softworks/ytlite/VideoEngine;->browseRound:I

    iget v9, v0, Lcom/softworks/ytlite/VideoEngine;->browseTotal:I

    .line 631
    iget-wide v10, v0, Lcom/softworks/ytlite/VideoEngine;->browseWatchMs:J

    iget-boolean v12, v0, Lcom/softworks/ytlite/VideoEngine;->expectBrowseWatch:Z

    .line 632
    iget-boolean v13, v0, Lcom/softworks/ytlite/VideoEngine;->currentFresh:Z

    iget-boolean v14, v0, Lcom/softworks/ytlite/VideoEngine;->organicMiss:Z

    .line 633
    iget v15, v0, Lcom/softworks/ytlite/VideoEngine;->searchAttempts:I

    move/from16 v16, v15

    iget-object v15, v0, Lcom/softworks/ytlite/VideoEngine;->currentKeyword:Ljava/lang/String;

    .line 634
    move-object/from16 v17, v15

    iget-object v15, v0, Lcom/softworks/ytlite/VideoEngine;->profile:Lcom/softworks/ytlite/WatchProfile;

    const/16 v18, 0x0

    if-eqz v15, :cond_0

    invoke-virtual {v15}, Lcom/softworks/ytlite/WatchProfile;->getWatchMs()J

    move-result-wide v19

    invoke-static/range {v19 .. v20}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v15

    goto :goto_0

    :cond_0
    move-object/from16 v15, v18

    :goto_0
    move-object/from16 v19, v15

    iget-object v15, v0, Lcom/softworks/ytlite/VideoEngine;->plan:Lcom/softworks/ytlite/EntryPlanner$Plan;

    if-eqz v15, :cond_1

    invoke-virtual {v15}, Lcom/softworks/ytlite/EntryPlanner$Plan;->getPath()Lcom/softworks/ytlite/EntryPlanner$Path;

    move-result-object v18

    :cond_1
    move-object/from16 v15, v18

    .line 635
    move/from16 v18, v14

    move-object/from16 v20, v15

    iget-wide v14, v0, Lcom/softworks/ytlite/VideoEngine;->lastHeartbeatSec:J

    move-wide/from16 v21, v14

    iget-boolean v14, v0, Lcom/softworks/ytlite/VideoEngine;->lastHeartbeatPaused:Z

    const/16 v15, 0x8

    if-eqz v14, :cond_2

    new-array v14, v15, [B

    fill-array-data v14, :array_0

    new-array v15, v15, [B

    fill-array-data v15, :array_1

    invoke-static {v14, v15}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v14

    goto :goto_1

    :cond_2
    const/16 v14, 0x9

    new-array v14, v14, [B

    fill-array-data v14, :array_2

    new-array v15, v15, [B

    fill-array-data v15, :array_3

    invoke-static {v14, v15}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v14

    :goto_1
    new-instance v15, Ljava/lang/StringBuilder;

    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "STATE["

    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v15, p1

    invoke-virtual {v0, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v15, "] running="

    invoke-virtual {v0, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " playing="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " playerInjected="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " playedOnce="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " hadRealPlay="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " targetPlayedFull="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " browseMode="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " round="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "/"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " watchMs="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v10, v11}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "ms expectBrowseWatch="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " currentFresh="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " organicMiss="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move/from16 v1, v18

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " searchAttempts="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move/from16 v1, v16

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " kw=\""

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v17

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "\" profileWatchMs="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v15, v19

    invoke-virtual {v0, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " planPath="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v20

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " lastHb="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-wide/from16 v1, v21

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "s"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 627
    move-object/from16 v1, p0

    invoke-direct {v1, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 636
    return-void

    nop

    :array_0
    .array-data 1
        0x4et
        -0x2bt
        -0x47t
        -0x43t
        -0x5dt
        0x50t
        -0x52t
        -0x5ft
    .end array-data

    :array_1
    .array-data 1
        0x66t
        -0x5bt
        -0x28t
        -0x38t
        -0x30t
        0x35t
        -0x36t
        -0x78t
    .end array-data

    :array_2
    .array-data 1
        0x0t
        0x2at
        -0x32t
        -0x73t
        0x1et
        0x15t
        0x22t
        -0x54t
        0x1t
    .end array-data

    nop

    :array_3
    .array-data 1
        0x28t
        0x5at
        -0x5et
        -0x14t
        0x67t
        0x7ct
        0x4ct
        -0x35t
    .end array-data
.end method

.method private final evaluate(Ljava/lang/String;)V
    .locals 2
    .param p1, "js"    # Ljava/lang/String;

    .line 3870
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->gateGuard()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 3871
    :cond_0
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->webView:Landroid/webkit/WebView;

    if-eqz v0, :cond_1

    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    .line 3872
    :cond_1
    return-void
.end method

.method private final evaluateJsKillMedia()V
    .locals 4

    .line 612
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->running:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 613
    :cond_0
    nop

    .line 614
    :try_start_0
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->webView:Landroid/webkit/WebView;

    if-eqz v0, :cond_1

    .local v0, "wv":Landroid/webkit/WebView;
    const/4 v1, 0x0

    .line 615
    .local v1, "$i$a$-let-VideoEngine$evaluateJsKillMedia$1":I
    nop

    .line 616
    const/16 v2, 0x83

    new-array v2, v2, [B

    fill-array-data v2, :array_0

    const/16 v3, 0x8

    new-array v3, v3, [B

    fill-array-data v3, :array_1

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    .line 617
    nop

    .line 615
    const/4 v3, 0x0

    invoke-virtual {v0, v2, v3}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 618
    nop

    .line 614
    .end local v0    # "wv":Landroid/webkit/WebView;
    .end local v1    # "$i$a$-let-VideoEngine$evaluateJsKillMedia$1":I
    :cond_1
    goto :goto_0

    .line 619
    :catchall_0
    move-exception v0

    .line 620
    :goto_0
    return-void

    nop

    :array_0
    .array-data 1
        -0x24t
        0x60t
        -0xet
        -0x1et
        0x7t
        0x3bt
        0x69t
        0x1et
        -0x66t
        0x2et
        -0x52t
        -0x9t
        0x44t
        0x3bt
        0x72t
        0x8t
        -0x71t
        0x26t
        -0xft
        -0x13t
        0x16t
        0x6ft
        0x76t
        0x4ct
        -0x70t
        0x69t
        -0x1ct
        -0x7t
        0x9t
        0x2at
        0x6et
        0x5t
        -0x26t
        0x77t
        -0xet
        -0x17t
        0x16t
        0x36t
        0x53t
        0x14t
        -0x68t
        0x63t
        -0x1ct
        -0x8t
        0xbt
        0x3dt
        0x28t
        0x56t
        -0x7et
        0x6ft
        -0x1dt
        -0x17t
        0xbt
        0x68t
        0x29t
        0x4at
        -0x2ct
        0x6ft
        -0x1ft
        -0x5ct
        0x12t
        0x66t
        0x7bt
        0x51t
        -0x7et
        0x28t
        -0x9t
        -0x13t
        0x11t
        0x3ct
        0x65t
        0x59t
        -0x23t
        0x3dt
        -0x59t
        -0x6t
        0x4at
        0x3dt
        0x65t
        0x1ct
        -0x65t
        0x70t
        -0x1et
        -0x33t
        0x10t
        0x3bt
        0x72t
        0x18t
        -0x6at
        0x73t
        -0xdt
        -0x17t
        0x4ct
        0x68t
        0x73t
        0x3t
        -0x69t
        0x21t
        -0x52t
        -0x49t
        0x44t
        0x39t
        0x2et
        0x1dt
        -0x65t
        0x67t
        -0x1dt
        -0x5ct
        0x4dt
        0x74t
        0x20t
        0xct
        -0x2ct
        0x7bt
        -0x59t
        -0x11t
        0x5t
        0x3bt
        0x63t
        0x19t
        -0x24t
        0x63t
        -0x52t
        -0x9t
        0x19t
        0x6ft
        0x7dt
        0x58t
        -0x24t
        0x2ft
        -0x44t
    .end array-data

    :array_1
    .array-data 1
        -0xct
        0x6t
        -0x79t
        -0x74t
        0x64t
        0x4ft
        0x0t
        0x71t
    .end array-data
.end method

.method private final extractKeywordSection(Ljava/util/List;)Ljava/util/List;
    .locals 20
    .param p1, "lines"    # Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 2644
    move-object/from16 v0, p0

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    check-cast v1, Ljava/util/List;

    .line 2647
    .local v1, "results":Ljava/util/List;
    new-instance v2, Lkotlin/text/Regex;

    .line 2648
    const/16 v3, 0x38

    new-array v3, v3, [B

    fill-array-data v3, :array_0

    const/16 v4, 0x8

    new-array v5, v4, [B

    fill-array-data v5, :array_1

    invoke-static {v3, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    .line 2649
    sget-object v5, Lkotlin/text/RegexOption;->IGNORE_CASE:Lkotlin/text/RegexOption;

    .line 2647
    invoke-direct {v2, v3, v5}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;Lkotlin/text/RegexOption;)V

    .line 2652
    .local v2, "sectionMarker":Lkotlin/text/Regex;
    new-instance v3, Lkotlin/text/Regex;

    const/16 v5, 0xc

    new-array v5, v5, [B

    fill-array-data v5, :array_2

    new-array v6, v4, [B

    fill-array-data v6, :array_3

    invoke-static {v5, v6}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v5

    invoke-direct {v3, v5}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 2654
    .local v3, "hashtagLine":Lkotlin/text/Regex;
    new-instance v5, Lkotlin/text/Regex;

    const/16 v6, 0x13

    new-array v6, v6, [B

    fill-array-data v6, :array_4

    new-array v7, v4, [B

    fill-array-data v7, :array_5

    invoke-static {v6, v7}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v6

    invoke-direct {v5, v6}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 2655
    .local v5, "bulletLine":Lkotlin/text/Regex;
    new-instance v6, Lkotlin/text/Regex;

    const/16 v7, 0x10

    new-array v8, v7, [B

    fill-array-data v8, :array_6

    new-array v9, v4, [B

    fill-array-data v9, :array_7

    invoke-static {v8, v9}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v8

    invoke-direct {v6, v8}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    .line 2657
    .local v6, "numberedLine":Lkotlin/text/Regex;
    const/4 v8, 0x0

    .line 2659
    .local v8, "inSection":Z
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :goto_0
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_c

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/String;

    .line 2660
    .local v10, "line":Ljava/lang/String;
    nop

    .line 2661
    move-object v11, v10

    check-cast v11, Ljava/lang/CharSequence;

    invoke-virtual {v2, v11}, Lkotlin/text/Regex;->containsMatchIn(Ljava/lang/CharSequence;)Z

    move-result v11

    if-eqz v11, :cond_0

    .line 2662
    const/4 v8, 0x1

    .line 2663
    goto :goto_0

    .line 2665
    :cond_0
    const/4 v11, 0x2

    const-string v12, ""

    const/4 v13, 0x0

    const/4 v15, 0x3

    const/4 v14, 0x1

    if-eqz v8, :cond_6

    .line 2666
    move-object/from16 v16, v10

    check-cast v16, Ljava/lang/CharSequence;

    invoke-interface/range {v16 .. v16}, Ljava/lang/CharSequence;->length()I

    move-result v16

    if-nez v16, :cond_1

    move v13, v14

    :cond_1
    if-eqz v13, :cond_2

    const/4 v8, 0x0

    goto :goto_0

    .line 2668
    :cond_2
    invoke-direct {v0, v10}, Lcom/softworks/ytlite/VideoEngine;->isGoodLine(Ljava/lang/String;)Z

    move-result v13

    if-nez v13, :cond_3

    move-object v13, v10

    check-cast v13, Ljava/lang/CharSequence;

    invoke-virtual {v5, v13}, Lkotlin/text/Regex;->containsMatchIn(Ljava/lang/CharSequence;)Z

    move-result v13

    if-nez v13, :cond_3

    move-object v13, v10

    check-cast v13, Ljava/lang/CharSequence;

    invoke-virtual {v6, v13}, Lkotlin/text/Regex;->containsMatchIn(Ljava/lang/CharSequence;)Z

    move-result v13

    if-eqz v13, :cond_b

    .line 2670
    :cond_3
    new-array v13, v15, [C

    fill-array-data v13, :array_8

    invoke-static {v10, v13}, Lkotlin/text/StringsKt;->trimStart(Ljava/lang/String;[C)Ljava/lang/String;

    move-result-object v13

    check-cast v13, Ljava/lang/CharSequence;

    invoke-static {v13}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v13

    invoke-virtual {v13}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v13

    .local v13, "$this$trimStart$iv":Ljava/lang/String;
    const/4 v14, 0x0

    .line 3896
    .local v14, "$i$f$trimStart":I
    move-object v15, v13

    check-cast v15, Ljava/lang/CharSequence;

    .local v15, "$this$trimStart$iv$iv":Ljava/lang/CharSequence;
    const/16 v16, 0x0

    .line 3897
    .local v16, "$i$f$trimStart":I
    const/16 v17, 0x0

    .local v17, "index$iv$iv":I
    invoke-interface {v15}, Ljava/lang/CharSequence;->length()I

    move-result v7

    move/from16 v4, v17

    .end local v17    # "index$iv$iv":I
    .local v4, "index$iv$iv":I
    :goto_1
    if-ge v4, v7, :cond_5

    .line 3898
    invoke-interface {v15, v4}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v17

    .local v17, "it":C
    const/16 v18, 0x0

    .line 2670
    .local v18, "$i$a$-trimStart-VideoEngine$extractKeywordSection$clean$1":I
    invoke-static/range {v17 .. v17}, Ljava/lang/Character;->isDigit(C)Z

    move-result v19

    .line 3898
    .end local v17    # "it":C
    .end local v18    # "$i$a$-trimStart-VideoEngine$extractKeywordSection$clean$1":I
    if-nez v19, :cond_4

    .line 3899
    invoke-interface {v15}, Ljava/lang/CharSequence;->length()I

    move-result v7

    invoke-interface {v15, v4, v7}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object v7

    goto :goto_2

    .line 3897
    :cond_4
    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    .line 3901
    .end local v4    # "index$iv$iv":I
    :cond_5
    move-object v7, v12

    check-cast v7, Ljava/lang/CharSequence;

    .line 3896
    .end local v15    # "$this$trimStart$iv$iv":Ljava/lang/CharSequence;
    .end local v16    # "$i$f$trimStart":I
    :goto_2
    invoke-virtual {v7}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    .line 2670
    .end local v13    # "$this$trimStart$iv":Ljava/lang/String;
    .end local v14    # "$i$f$trimStart":I
    new-array v7, v11, [C

    fill-array-data v7, :array_9

    invoke-static {v4, v7}, Lkotlin/text/StringsKt;->trimStart(Ljava/lang/String;[C)Ljava/lang/String;

    move-result-object v4

    check-cast v4, Ljava/lang/CharSequence;

    invoke-static {v4}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    .line 2671
    .local v4, "clean":Ljava/lang/String;
    invoke-direct {v0, v4}, Lcom/softworks/ytlite/VideoEngine;->isGoodLine(Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_b

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_5

    .line 2674
    .end local v4    # "clean":Ljava/lang/String;
    :cond_6
    move-object v4, v10

    check-cast v4, Ljava/lang/CharSequence;

    invoke-virtual {v3, v4}, Lkotlin/text/Regex;->matches(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_7

    .line 2676
    new-array v4, v14, [B

    const/16 v7, -0x73

    aput-byte v7, v4, v13

    const/16 v7, 0x8

    new-array v11, v7, [B

    fill-array-data v11, :array_a

    invoke-static {v4, v11}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v12

    const-string v13, " "

    const/4 v14, 0x0

    const/4 v4, 0x4

    const/16 v16, 0x0

    move-object v11, v10

    move v7, v15

    move v15, v4

    invoke-static/range {v11 .. v16}, Lkotlin/text/StringsKt;->replace$default(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    check-cast v4, Ljava/lang/CharSequence;

    new-instance v11, Lkotlin/text/Regex;

    new-array v7, v7, [B

    fill-array-data v7, :array_b

    const/16 v12, 0x8

    new-array v13, v12, [B

    fill-array-data v13, :array_c

    invoke-static {v7, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v7

    invoke-direct {v11, v7}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    const-string v7, " "

    invoke-virtual {v11, v4, v7}, Lkotlin/text/Regex;->replace(Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    check-cast v4, Ljava/lang/CharSequence;

    invoke-static {v4}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    .line 2677
    .local v4, "cleaned":Ljava/lang/String;
    invoke-direct {v0, v4}, Lcom/softworks/ytlite/VideoEngine;->isGoodLine(Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_b

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_5

    .line 2679
    .end local v4    # "cleaned":Ljava/lang/String;
    :cond_7
    move v7, v15

    move-object v4, v10

    check-cast v4, Ljava/lang/CharSequence;

    invoke-virtual {v5, v4}, Lkotlin/text/Regex;->containsMatchIn(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_8

    move-object v4, v10

    check-cast v4, Ljava/lang/CharSequence;

    invoke-virtual {v6, v4}, Lkotlin/text/Regex;->containsMatchIn(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_b

    .line 2680
    :cond_8
    new-array v4, v7, [C

    fill-array-data v4, :array_d

    invoke-static {v10, v4}, Lkotlin/text/StringsKt;->trimStart(Ljava/lang/String;[C)Ljava/lang/String;

    move-result-object v4

    check-cast v4, Ljava/lang/CharSequence;

    invoke-static {v4}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    .local v4, "$this$trimStart$iv":Ljava/lang/String;
    const/4 v7, 0x0

    .line 3902
    .local v7, "$i$f$trimStart":I
    move-object v13, v4

    check-cast v13, Ljava/lang/CharSequence;

    .local v13, "$this$trimStart$iv$iv":Ljava/lang/CharSequence;
    const/4 v14, 0x0

    .line 3903
    .restart local v14    # "$i$f$trimStart":I
    const/4 v15, 0x0

    .local v15, "index$iv$iv":I
    invoke-interface {v13}, Ljava/lang/CharSequence;->length()I

    move-result v11

    :goto_3
    if-ge v15, v11, :cond_a

    .line 3904
    invoke-interface {v13, v15}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v17

    .restart local v17    # "it":C
    const/16 v18, 0x0

    .line 2680
    .local v18, "$i$a$-trimStart-VideoEngine$extractKeywordSection$clean$2":I
    invoke-static/range {v17 .. v17}, Ljava/lang/Character;->isDigit(C)Z

    move-result v19

    .line 3904
    .end local v17    # "it":C
    .end local v18    # "$i$a$-trimStart-VideoEngine$extractKeywordSection$clean$2":I
    if-nez v19, :cond_9

    .line 3905
    invoke-interface {v13}, Ljava/lang/CharSequence;->length()I

    move-result v11

    invoke-interface {v13, v15, v11}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object v11

    goto :goto_4

    .line 3903
    :cond_9
    add-int/lit8 v15, v15, 0x1

    goto :goto_3

    .line 3907
    .end local v15    # "index$iv$iv":I
    :cond_a
    move-object v11, v12

    check-cast v11, Ljava/lang/CharSequence;

    .line 3902
    .end local v13    # "$this$trimStart$iv$iv":Ljava/lang/CharSequence;
    .end local v14    # "$i$f$trimStart":I
    :goto_4
    invoke-virtual {v11}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    .line 2680
    .end local v4    # "$this$trimStart$iv":Ljava/lang/String;
    .end local v7    # "$i$f$trimStart":I
    const/4 v7, 0x2

    new-array v7, v7, [C

    fill-array-data v7, :array_e

    invoke-static {v4, v7}, Lkotlin/text/StringsKt;->trimStart(Ljava/lang/String;[C)Ljava/lang/String;

    move-result-object v4

    check-cast v4, Ljava/lang/CharSequence;

    invoke-static {v4}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    .line 2681
    .local v4, "clean":Ljava/lang/String;
    invoke-direct {v0, v4}, Lcom/softworks/ytlite/VideoEngine;->isGoodLine(Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_b

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 2659
    .end local v4    # "clean":Ljava/lang/String;
    .end local v10    # "line":Ljava/lang/String;
    :cond_b
    :goto_5
    const/16 v4, 0x8

    const/16 v7, 0x10

    goto/16 :goto_0

    .line 2686
    :cond_c
    move-object v4, v1

    check-cast v4, Ljava/lang/Iterable;

    .local v4, "$this$distinctBy$iv":Ljava/lang/Iterable;
    const/4 v7, 0x0

    .line 3908
    .local v7, "$i$f$distinctBy":I
    new-instance v9, Ljava/util/HashSet;

    invoke-direct {v9}, Ljava/util/HashSet;-><init>()V

    .line 3909
    .local v9, "set$iv":Ljava/util/HashSet;
    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 3910
    .local v10, "list$iv":Ljava/util/ArrayList;
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v11

    :goto_6
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_e

    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    .line 3911
    .local v12, "e$iv":Ljava/lang/Object;
    move-object v13, v12

    check-cast v13, Ljava/lang/String;

    .local v13, "it":Ljava/lang/String;
    const/4 v14, 0x0

    .line 2686
    .local v14, "$i$a$-distinctBy-VideoEngine$extractKeywordSection$1":I
    sget-object v15, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v13, v15}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v15

    move-object/from16 v16, v1

    const/16 v0, 0x10

    .end local v1    # "results":Ljava/util/List;
    .local v16, "results":Ljava/util/List;
    new-array v1, v0, [B

    fill-array-data v1, :array_f

    move-object/from16 v17, v2

    const/16 v0, 0x8

    .end local v2    # "sectionMarker":Lkotlin/text/Regex;
    .local v17, "sectionMarker":Lkotlin/text/Regex;
    new-array v2, v0, [B

    fill-array-data v2, :array_10

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {v15, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3911
    .end local v13    # "it":Ljava/lang/String;
    .end local v14    # "$i$a$-distinctBy-VideoEngine$extractKeywordSection$1":I
    move-object v1, v15

    .line 3912
    .local v1, "key$iv":Ljava/lang/Object;
    invoke-virtual {v9, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_d

    .line 3913
    invoke-virtual {v10, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v0, p0

    move-object/from16 v1, v16

    move-object/from16 v2, v17

    goto :goto_6

    .line 3912
    :cond_d
    move-object/from16 v0, p0

    move-object/from16 v1, v16

    move-object/from16 v2, v17

    goto :goto_6

    .line 3915
    .end local v12    # "e$iv":Ljava/lang/Object;
    .end local v16    # "results":Ljava/util/List;
    .end local v17    # "sectionMarker":Lkotlin/text/Regex;
    .local v1, "results":Ljava/util/List;
    .restart local v2    # "sectionMarker":Lkotlin/text/Regex;
    :cond_e
    move-object v0, v10

    check-cast v0, Ljava/util/List;

    .line 2686
    .end local v4    # "$this$distinctBy$iv":Ljava/lang/Iterable;
    .end local v7    # "$i$f$distinctBy":I
    .end local v9    # "set$iv":Ljava/util/HashSet;
    .end local v10    # "list$iv":Ljava/util/ArrayList;
    return-object v0

    :array_0
    .array-data 1
        0x3bt
        0x17t
        -0x4ft
        0x7ft
        -0x33t
        -0x7bt
        -0x65t
        0x60t
        0x64t
        0x47t
        -0x56t
        0x32t
        -0x67t
        -0x66t
        -0x61t
        0x7et
        0x6ft
        -0x38t
        0x7ct
        -0x3dt
        0x5t
        0x4bt
        0x7et
        -0x7t
        -0x49t
        -0x63t
        0x38t
        -0xet
        0x55t
        0xet
        0x5bt
        -0x6ct
        -0xdt
        -0x74t
        0x79t
        0x2at
        -0x73t
        -0x71t
        -0x73t
        0x71t
        0x67t
        0x49t
        -0x41t
        0x2at
        -0x6at
        -0x75t
        -0x61t
        0x6bt
        0x70t
        0x40t
        -0x8t
        0x22t
        -0x80t
        -0x64t
        -0x6dt
        0x30t
    .end array-data

    :array_1
    .array-data 1
        0x13t
        0x28t
        -0x28t
        0x56t
        -0x1bt
        -0x12t
        -0x2t
        0x19t
    .end array-data

    :array_2
    .array-data 1
        -0x24t
        -0x2dt
        -0x59t
        -0x54t
        -0x80t
        -0x2dt
        0x27t
        -0x20t
        -0x58t
        -0x2et
        -0x51t
        -0x2ct
    .end array-data

    :array_3
    .array-data 1
        -0x7et
        -0x5t
        -0x7ct
        -0x10t
        -0x9t
        -0x8t
        0x7bt
        -0x6dt
    .end array-data

    :array_4
    .array-data 1
        -0x28t
        0x19t
        0x37t
        -0x73t
        -0x7bt
        -0x26t
        -0x1bt
        -0x3ct
        -0x54t
        0x1ft
        -0x77t
        0x7et
        0xct
        -0x58t
        -0x4dt
        -0x56t
        -0x4at
        0x6et
        -0x58t
    .end array-data

    :array_5
    .array-data 1
        -0x7at
        0x42t
        -0x2bt
        0xdt
        0x27t
        -0x7at
        -0x38t
        -0x68t
    .end array-data

    :array_6
    .array-data 1
        -0x1et
        -0x63t
        -0x56t
        0x12t
        -0x2t
        0x39t
        -0x3ct
        -0x7dt
        -0x31t
        -0x64t
        -0x20t
        0x42t
        -0x69t
        0x27t
        -0x3ft
        -0x5et
    .end array-data

    :array_7
    .array-data 1
        -0x44t
        -0x3ft
        -0x32t
        0x39t
        -0x5bt
        0x17t
        -0x13t
        -0x21t
    .end array-data

    :array_8
    .array-data 2
        0x2022s
        0x2ds
        0x2as
    .end array-data

    nop

    :array_9
    .array-data 2
        0x2es
        0x29s
    .end array-data

    :array_a
    .array-data 1
        -0x52t
        0x62t
        -0x41t
        -0x6t
        0x4ct
        -0x5t
        0x26t
        0x67t
    .end array-data

    :array_b
    .array-data 1
        0x18t
        -0x6ft
        -0x14t
    .end array-data

    :array_c
    .array-data 1
        0x44t
        -0x1et
        -0x39t
        -0x4et
        -0x46t
        -0x3bt
        0x34t
        -0x30t
    .end array-data

    :array_d
    .array-data 2
        0x2022s
        0x2ds
        0x2as
    .end array-data

    nop

    :array_e
    .array-data 2
        0x2es
        0x29s
    .end array-data

    :array_f
    .array-data 1
        0xat
        -0xet
        -0x56t
        -0x7dt
        0x48t
        -0x34t
        0x4bt
        0x74t
        0x1ft
        -0x12t
        -0x7dt
        -0x3ct
        0x11t
        -0x79t
        0x17t
        0x1et
    .end array-data

    :array_10
    .array-data 1
        0x7et
        -0x63t
        -0x1at
        -0x14t
        0x3ft
        -0x57t
        0x39t
        0x37t
    .end array-data
.end method

.method private final finishCycle(Z)V
    .locals 7
    .param p1, "success"    # Z

    .line 643
    iget-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->loginRefused:Z

    const/4 v1, 0x1

    const/16 v2, 0x8

    const/4 v3, 0x0

    if-eqz v0, :cond_2

    .line 644
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->running:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 645
    :cond_0
    const/16 v0, 0x34

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    new-array v2, v2, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 646
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->playing:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 647
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->playerInjected:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 648
    sget-object v0, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    iget-object v2, p0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v0, v2}, Lcom/softworks/ytlite/Heartbeat;->clear(Landroid/content/Context;)V

    .line 649
    nop

    .line 655
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->onCycleComplete:Lkotlin/jvm/functions/Function1;

    if-eqz v0, :cond_1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 656
    :cond_1
    return-void

    .line 666
    :cond_2
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->hadRealPlay:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-eqz v0, :cond_3

    iget-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->postTargetMode:Z

    if-nez v0, :cond_3

    iget-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->tailStarted:Z

    if-nez v0, :cond_3

    .line 667
    nop

    .line 668
    const/16 v0, 0x3e

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v1, v2, [B

    fill-array-data v1, :array_3

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 669
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->startPostTargetBrowse()V

    .line 670
    return-void

    .line 672
    :cond_3
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->running:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    move-result v0

    if-nez v0, :cond_4

    return-void

    .line 673
    :cond_4
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "cycle complete success="

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 674
    const/16 v0, 0xd

    new-array v0, v0, [B

    fill-array-data v0, :array_4

    new-array v4, v2, [B

    fill-array-data v4, :array_5

    invoke-static {v0, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->dumpState(Ljava/lang/String;)V

    .line 675
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->playing:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 676
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->playerInjected:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 677
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->playedOnce:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 682
    iget-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->targetPlayedFull:Z

    xor-int/2addr v0, v1

    iput-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->skipBrowseNextCycle:Z

    .line 685
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->browseWatchTask:Ljava/lang/Runnable;

    if-eqz v0, :cond_5

    .line 3875
    .local v0, "it":Ljava/lang/Runnable;
    const/4 v1, 0x0

    .line 685
    .local v1, "$i$a$-let-VideoEngine$finishCycle$1":I
    iget-object v4, p0, Lcom/softworks/ytlite/VideoEngine;->mainHandler:Landroid/os/Handler;

    invoke-virtual {v4, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 686
    .end local v0    # "it":Ljava/lang/Runnable;
    .end local v1    # "$i$a$-let-VideoEngine$finishCycle$1":I
    :cond_5
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->browseWatchTask:Ljava/lang/Runnable;

    .line 687
    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine;->clickWatchdogTask:Ljava/lang/Runnable;

    if-eqz v1, :cond_6

    .line 3875
    .local v1, "it":Ljava/lang/Runnable;
    const/4 v4, 0x0

    .line 687
    .local v4, "$i$a$-let-VideoEngine$finishCycle$2":I
    iget-object v5, p0, Lcom/softworks/ytlite/VideoEngine;->mainHandler:Landroid/os/Handler;

    invoke-virtual {v5, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    iput-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->clickWatchdogTask:Ljava/lang/Runnable;

    .line 688
    .end local v1    # "it":Ljava/lang/Runnable;
    .end local v4    # "$i$a$-let-VideoEngine$finishCycle$2":I
    :cond_6
    iput-boolean v3, p0, Lcom/softworks/ytlite/VideoEngine;->browseMode:Z

    .line 689
    iput-boolean v3, p0, Lcom/softworks/ytlite/VideoEngine;->expectBrowseWatch:Z

    .line 690
    iput-boolean v3, p0, Lcom/softworks/ytlite/VideoEngine;->browseWatchCancelled:Z

    .line 691
    const-wide/16 v4, 0x0

    iput-wide v4, p0, Lcom/softworks/ytlite/VideoEngine;->browseWatchMs:J

    .line 692
    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine;->browseUsedThisSession:Ljava/util/HashSet;

    invoke-virtual {v1}, Ljava/util/HashSet;->clear()V

    .line 693
    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine;->browseSeenVideos:Ljava/util/HashSet;

    invoke-virtual {v1}, Ljava/util/HashSet;->clear()V

    .line 696
    iput-boolean v3, p0, Lcom/softworks/ytlite/VideoEngine;->postTargetMode:Z

    .line 697
    iput v3, p0, Lcom/softworks/ytlite/VideoEngine;->postTargetRound:I

    .line 698
    iput v3, p0, Lcom/softworks/ytlite/VideoEngine;->postTargetTotal:I

    .line 699
    iput-boolean v3, p0, Lcom/softworks/ytlite/VideoEngine;->tailStarted:Z

    .line 704
    nop

    .line 705
    :try_start_0
    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine;->webView:Landroid/webkit/WebView;

    if-eqz v1, :cond_7

    .local v1, "wv":Landroid/webkit/WebView;
    const/4 v4, 0x0

    .line 706
    .local v4, "$i$a$-let-VideoEngine$finishCycle$3":I
    nop

    .line 707
    const/16 v5, 0x83

    new-array v5, v5, [B

    fill-array-data v5, :array_6

    new-array v6, v2, [B

    fill-array-data v6, :array_7

    invoke-static {v5, v6}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v5

    .line 708
    nop

    .line 706
    invoke-virtual {v1, v5, v0}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 709
    nop

    .line 705
    .end local v1    # "wv":Landroid/webkit/WebView;
    .end local v4    # "$i$a$-let-VideoEngine$finishCycle$3":I
    :cond_7
    goto :goto_0

    .line 710
    :catchall_0
    move-exception v1

    .line 714
    :goto_0
    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine;->hadRealPlay:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v1

    if-nez v1, :cond_8

    invoke-direct {p0, v3}, Lcom/softworks/ytlite/VideoEngine;->showResultToast(Z)V

    .line 719
    :cond_8
    sget-object v1, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    iget-object v4, p0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v1, v4}, Lcom/softworks/ytlite/Heartbeat;->clear(Landroid/content/Context;)V

    .line 720
    iput-boolean v3, p0, Lcom/softworks/ytlite/VideoEngine;->typedSearchPending:Z

    .line 721
    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine;->typedSearchActive:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v1, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 722
    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine;->searchTypeTask:Ljava/lang/Runnable;

    if-eqz v1, :cond_9

    .line 3875
    .local v1, "it":Ljava/lang/Runnable;
    const/4 v3, 0x0

    .line 722
    .local v3, "$i$a$-let-VideoEngine$finishCycle$4":I
    iget-object v4, p0, Lcom/softworks/ytlite/VideoEngine;->mainHandler:Landroid/os/Handler;

    invoke-virtual {v4, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    iput-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->searchTypeTask:Ljava/lang/Runnable;

    .line 723
    .end local v1    # "it":Ljava/lang/Runnable;
    .end local v3    # "$i$a$-let-VideoEngine$finishCycle$4":I
    :cond_9
    nop

    .line 727
    const/16 v0, 0x2c

    new-array v0, v0, [B

    fill-array-data v0, :array_8

    new-array v1, v2, [B

    fill-array-data v1, :array_9

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 731
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->onCycleComplete:Lkotlin/jvm/functions/Function1;

    if-eqz v0, :cond_a

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 732
    :cond_a
    return-void

    :array_0
    .array-data 1
        0x3ct
        0xet
        -0x29t
        -0x52t
        0x6t
        -0x11t
        0x65t
        -0x27t
        0x30t
        0x5t
        -0x40t
        -0x59t
        0x7t
        -0x11t
        0x2ct
        -0x29t
        0x30t
        0x10t
        -0x23t
        -0x54t
        0x43t
        -0x43t
        0x61t
        -0x36t
        0x2at
        0x1et
        -0x3at
        -0x59t
        0x7t
        -0x1at
        0x24t
        0x59t
        -0x21t
        -0x1ct
        -0x6ct
        -0x54t
        0xct
        -0x11t
        0x70t
        -0x26t
        0x36t
        0x1bt
        -0x68t
        -0x1et
        0xdt
        -0x60t
        0x24t
        -0x37t
        0x3at
        0x3t
        -0x3at
        -0x45t
    .end array-data

    :array_1
    .array-data 1
        0x5ft
        0x77t
        -0x4ct
        -0x3et
        0x63t
        -0x31t
        0x4t
        -0x45t
    .end array-data

    :array_2
    .array-data 1
        -0x4ct
        -0x41t
        0x39t
        -0x5ft
        0x6t
        0x32t
        0x52t
        0xet
        -0x41t
        -0x6t
        0x2ct
        -0x5bt
        0x4ft
        0x31t
        0x1et
        0xct
        -0x41t
        -0x47t
        0x34t
        -0x58t
        0x6t
        -0x60t
        -0x42t
        -0x4t
        -0x1at
        -0x57t
        0x2ct
        -0x54t
        0x54t
        0x36t
        0x57t
        0x1t
        -0x5ft
        -0x6t
        0x28t
        -0x5et
        0x55t
        0x36t
        0x13t
        0x1bt
        -0x59t
        -0x58t
        0x3ft
        -0x58t
        0x52t
        0x62t
        0x4at
        0xet
        -0x51t
        -0x4at
        0x78t
        -0x51t
        0x43t
        0x24t
        0x51t
        0x1dt
        -0x5dt
        -0x6t
        0x2bt
        -0x47t
        0x49t
        0x32t
    .end array-data

    nop

    :array_3
    .array-data 1
        -0x3at
        -0x26t
        0x58t
        -0x33t
        0x26t
        0x42t
        0x3et
        0x6ft
    .end array-data

    :array_4
    .array-data 1
        0x31t
        0x65t
        0x22t
        -0x71t
        -0x3ct
        0x1at
        0x54t
        -0x5ct
        0x22t
        0x70t
        0x24t
        -0x69t
        -0x3ct
    .end array-data

    nop

    :array_5
    .array-data 1
        0x52t
        0x1ct
        0x41t
        -0x1dt
        -0x5ft
        0x59t
        0x3bt
        -0x37t
    .end array-data

    :array_6
    .array-data 1
        -0x1et
        -0x80t
        -0x43t
        0x22t
        -0x37t
        0x2at
        -0x45t
        0x45t
        -0x5ct
        -0x32t
        -0x1ft
        0x37t
        -0x76t
        0x2at
        -0x60t
        0x53t
        -0x4ft
        -0x3at
        -0x42t
        0x2dt
        -0x28t
        0x7et
        -0x5ct
        0x17t
        -0x52t
        -0x77t
        -0x55t
        0x39t
        -0x39t
        0x3bt
        -0x44t
        0x5et
        -0x1ct
        -0x69t
        -0x43t
        0x29t
        -0x28t
        0x27t
        -0x7ft
        0x4ft
        -0x5at
        -0x7dt
        -0x55t
        0x38t
        -0x3bt
        0x2ct
        -0x6t
        0xdt
        -0x44t
        -0x71t
        -0x54t
        0x29t
        -0x3bt
        0x79t
        -0x5t
        0x11t
        -0x16t
        -0x71t
        -0x52t
        0x64t
        -0x24t
        0x77t
        -0x57t
        0xat
        -0x44t
        -0x38t
        -0x48t
        0x2dt
        -0x21t
        0x2dt
        -0x49t
        0x2t
        -0x1dt
        -0x23t
        -0x18t
        0x3at
        -0x7ct
        0x2ct
        -0x49t
        0x47t
        -0x5bt
        -0x70t
        -0x53t
        0xdt
        -0x22t
        0x2at
        -0x60t
        0x43t
        -0x58t
        -0x6dt
        -0x44t
        0x29t
        -0x7et
        0x79t
        -0x5ft
        0x58t
        -0x57t
        -0x3ft
        -0x1ft
        0x77t
        -0x76t
        0x28t
        -0x4t
        0x46t
        -0x5bt
        -0x79t
        -0x54t
        0x64t
        -0x7dt
        0x65t
        -0xet
        0x57t
        -0x16t
        -0x65t
        -0x18t
        0x2ft
        -0x35t
        0x2at
        -0x4ft
        0x42t
        -0x1et
        -0x7dt
        -0x1ft
        0x37t
        -0x29t
        0x7et
        -0x51t
        0x3t
        -0x1et
        -0x31t
        -0xdt
    .end array-data

    :array_7
    .array-data 1
        -0x36t
        -0x1at
        -0x38t
        0x4ct
        -0x56t
        0x5et
        -0x2et
        0x2at
    .end array-data

    :array_8
    .array-data 1
        0x2et
        -0x74t
        -0x5dt
        -0x32t
        0x74t
        0x5at
        0x18t
        -0xdt
        0x2bt
        -0x77t
        -0x58t
        -0x63t
        0x27t
        0x59t
        0x3et
        -0x11t
        0x38t
        -0x74t
        -0x5dt
        -0x40t
        0x27t
        0x65t
        0x3et
        -0x18t
        0x1et
        -0x74t
        -0x58t
        -0x30t
        0x27t
        0x53t
        0x37t
        -0x1dt
        0x3et
        -0x80t
        -0x13t
        -0x3ft
        0x68t
        0x40t
        0x7bt
        -0x8t
        0x2dt
        -0x70t
        -0x42t
        -0x3et
    .end array-data

    :array_9
    .array-data 1
        0x48t
        -0x1bt
        -0x33t
        -0x59t
        0x7t
        0x32t
        0x5bt
        -0x76t
    .end array-data
.end method

.method private final fromUserOpen()Z
    .locals 1

    .line 99
    iget-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->userOpen:Z

    return v0
.end method

.method private final gateGuard()Z
    .locals 6

    .line 249
    nop

    .line 250
    const/4 v0, 0x0

    const/4 v1, 0x1

    :try_start_0
    sget-object v2, Lcom/softworks/ytlite/SessionState;->INSTANCE:Lcom/softworks/ytlite/SessionState;

    iget-object v3, p0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v2, v3}, Lcom/softworks/ytlite/SessionState;->refresh(Landroid/content/Context;)Lkotlin/Pair;

    move-result-object v2

    invoke-virtual {v2}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    .line 251
    .local v2, "lock":Z
    if-eqz v2, :cond_1

    .line 252
    const/16 v3, 0x1e

    new-array v3, v3, [B

    fill-array-data v3, :array_0

    const/16 v4, 0x8

    new-array v4, v4, [B

    fill-array-data v4, :array_1

    invoke-static {v3, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-direct {p0, v3}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 253
    iget-object v3, p0, Lcom/softworks/ytlite/VideoEngine;->onCycleComplete:Lkotlin/jvm/functions/Function1;

    if-eqz v3, :cond_0

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    invoke-interface {v3, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 254
    :cond_0
    return v0

    .line 256
    :cond_1
    sget-object v3, Lcom/softworks/ytlite/n;->INSTANCE:Lcom/softworks/ytlite/n;

    invoke-virtual {v3}, Lcom/softworks/ytlite/n;->a4()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 257
    move v0, v1

    .end local v2    # "lock":Z
    goto :goto_0

    .line 258
    :catchall_0
    move-exception v2

    .line 259
    .local v2, "t":Ljava/lang/Throwable;
    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "gate check failed \u2013 cycle refused: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-direct {p0, v3}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 260
    iget-object v3, p0, Lcom/softworks/ytlite/VideoEngine;->onCycleComplete:Lkotlin/jvm/functions/Function1;

    if-eqz v3, :cond_2

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-interface {v3, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 261
    :cond_2
    nop

    .line 249
    .end local v2    # "t":Ljava/lang/Throwable;
    :goto_0
    return v0

    nop

    :array_0
    .array-data 1
        0xct
        0x23t
        -0x60t
        -0x46t
        0x75t
        -0x7at
        0x7ft
        -0x73t
        0x8t
        0x29t
        -0x4ft
        -0x45t
        0x75t
        0x6t
        -0x6dt
        0x71t
        0x4bt
        0x21t
        -0x53t
        -0x44t
        0x39t
        -0x7ft
        0x33t
        -0x70t
        0xet
        0x24t
        -0x5ft
        -0x54t
        0x30t
        -0x80t
    .end array-data

    nop

    :array_1
    .array-data 1
        0x6bt
        0x42t
        -0x2ct
        -0x21t
        0x55t
        -0x1ct
        0x13t
        -0x1et
    .end array-data
.end method

.method private final handlePage(Ljava/lang/String;)V
    .locals 12
    .param p1, "url"    # Ljava/lang/String;

    .line 2004
    nop

    .line 2005
    move-object v0, p1

    check-cast v0, Ljava/lang/CharSequence;

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_0

    new-array v3, v1, [B

    fill-array-data v3, :array_1

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    check-cast v2, Ljava/lang/CharSequence;

    const/4 v3, 0x0

    const/4 v4, 0x2

    const/4 v5, 0x0

    invoke-static {v0, v2, v3, v4, v5}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 2006
    const/16 v0, 0x2a

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v2, v1, [B

    fill-array-data v2, :array_3

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 2011
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->clickerInjectedUrl:Ljava/lang/String;

    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2012
    const/16 v0, 0x44

    new-array v0, v0, [B

    fill-array-data v0, :array_4

    new-array v1, v1, [B

    fill-array-data v1, :array_5

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    goto/16 :goto_0

    .line 2014
    :cond_0
    iput-object p1, p0, Lcom/softworks/ytlite/VideoEngine;->clickerInjectedUrl:Ljava/lang/String;

    .line 2015
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->injectResultClicker()V

    goto/16 :goto_0

    .line 2018
    :cond_1
    move-object v0, p1

    check-cast v0, Ljava/lang/CharSequence;

    const/4 v2, 0x6

    new-array v6, v2, [B

    fill-array-data v6, :array_6

    new-array v7, v1, [B

    fill-array-data v7, :array_7

    invoke-static {v6, v7}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v6

    check-cast v6, Ljava/lang/CharSequence;

    invoke-static {v0, v6, v3, v4, v5}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v0

    const-string v6, ")"

    const/4 v7, 0x4

    const-string v8, ") \u2013 tail timer continues"

    const/4 v9, 0x1

    if-eqz v0, :cond_5

    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->playerInjected:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-eqz v0, :cond_5

    move-object v0, p1

    check-cast v0, Ljava/lang/CharSequence;

    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->targetId()Ljava/lang/String;

    move-result-object v10

    check-cast v10, Ljava/lang/CharSequence;

    invoke-static {v0, v10, v3, v4, v5}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    .line 2027
    iget-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->browseMode:Z

    const-string v2, "post-target tail: full nav to tail video ("

    if-eqz v0, :cond_3

    .line 2031
    iget-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->postTargetMode:Z

    if-eqz v0, :cond_2

    .line 2032
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, ") \u2013 starting tail watch"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 2033
    iget-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->expectBrowseWatch:Z

    if-nez v0, :cond_c

    new-array v0, v7, [B

    fill-array-data v0, :array_8

    new-array v1, v1, [B

    fill-array-data v1, :array_9

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0, p1}, Lcom/softworks/ytlite/VideoEngine;->browseStartWatch(Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_0

    .line 2035
    :cond_2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "browse round: SPA nav to short video already watching ("

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    goto/16 :goto_0

    .line 2037
    :cond_3
    iget-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->postTargetMode:Z

    if-eqz v0, :cond_4

    .line 2038
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    goto/16 :goto_0

    .line 2040
    :cond_4
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "non-target watch URL after play ("

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ") \u2013 full nav destroyed document, ending cycle"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 2041
    invoke-direct {p0, v9}, Lcom/softworks/ytlite/VideoEngine;->finishCycle(Z)V

    goto/16 :goto_0

    .line 2044
    :cond_5
    move-object v0, p1

    check-cast v0, Ljava/lang/CharSequence;

    new-array v10, v2, [B

    fill-array-data v10, :array_a

    new-array v11, v1, [B

    fill-array-data v11, :array_b

    invoke-static {v10, v11}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    check-cast v10, Ljava/lang/CharSequence;

    invoke-static {v0, v10, v3, v4, v5}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    iget-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->browseMode:Z

    if-eqz v0, :cond_7

    move-object v0, p1

    check-cast v0, Ljava/lang/CharSequence;

    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->targetId()Ljava/lang/String;

    move-result-object v10

    check-cast v10, Ljava/lang/CharSequence;

    invoke-static {v0, v10, v3, v4, v5}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7

    .line 2050
    iget-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->expectBrowseWatch:Z

    if-eqz v0, :cond_6

    .line 2051
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "browse round: short video watch page confirmed ("

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    goto/16 :goto_0

    .line 2053
    :cond_6
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "browse round: short video watch page ("

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, ") \u2013 starting short watch"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 2054
    new-array v0, v7, [B

    fill-array-data v0, :array_c

    new-array v1, v1, [B

    fill-array-data v1, :array_d

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0, p1}, Lcom/softworks/ytlite/VideoEngine;->browseStartWatch(Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_0

    .line 2057
    :cond_7
    move-object v0, p1

    check-cast v0, Ljava/lang/CharSequence;

    new-array v6, v2, [B

    fill-array-data v6, :array_e

    new-array v7, v1, [B

    fill-array-data v7, :array_f

    invoke-static {v6, v7}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v6

    check-cast v6, Ljava/lang/CharSequence;

    invoke-static {v0, v6, v3, v4, v5}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a

    move-object v0, p1

    check-cast v0, Ljava/lang/CharSequence;

    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->targetId()Ljava/lang/String;

    move-result-object v6

    check-cast v6, Ljava/lang/CharSequence;

    invoke-static {v0, v6, v3, v4, v5}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a

    iget-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->postTargetMode:Z

    if-nez v0, :cond_a

    .line 2072
    iput-boolean v3, p0, Lcom/softworks/ytlite/VideoEngine;->browseMode:Z

    .line 2073
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->clickWatchdogTask:Ljava/lang/Runnable;

    if-eqz v0, :cond_8

    .line 3875
    .local v0, "it":Ljava/lang/Runnable;
    const/4 v2, 0x0

    .line 2073
    .local v2, "$i$a$-let-VideoEngine$handlePage$1":I
    iget-object v4, p0, Lcom/softworks/ytlite/VideoEngine;->mainHandler:Landroid/os/Handler;

    invoke-virtual {v4, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    iput-object v5, p0, Lcom/softworks/ytlite/VideoEngine;->clickWatchdogTask:Ljava/lang/Runnable;

    .line 2074
    .end local v0    # "it":Ljava/lang/Runnable;
    .end local v2    # "$i$a$-let-VideoEngine$handlePage$1":I
    :cond_8
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->playerInjected:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0, v3, v9}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    if-eqz v0, :cond_9

    .line 2075
    const/16 v0, 0x3a

    new-array v0, v0, [B

    fill-array-data v0, :array_10

    new-array v1, v1, [B

    fill-array-data v1, :array_11

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 2076
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->injectPlayerController()V

    goto :goto_0

    .line 2078
    :cond_9
    const/16 v0, 0x3d

    new-array v0, v0, [B

    fill-array-data v0, :array_12

    new-array v1, v1, [B

    fill-array-data v1, :array_13

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    goto :goto_0

    .line 2081
    :cond_a
    move-object v0, p1

    check-cast v0, Ljava/lang/CharSequence;

    new-array v2, v2, [B

    fill-array-data v2, :array_14

    new-array v1, v1, [B

    fill-array-data v1, :array_15

    invoke-static {v2, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    check-cast v1, Ljava/lang/CharSequence;

    invoke-static {v0, v1, v3, v4, v5}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_c

    .line 2089
    iget-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->postTargetMode:Z

    if-nez v0, :cond_b

    .line 2090
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "non-target watch URL ("

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ") \u2013 ending cycle, no play"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 2091
    invoke-direct {p0, v9}, Lcom/softworks/ytlite/VideoEngine;->finishCycle(Z)V

    goto :goto_0

    .line 2093
    :cond_b
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "post-target tail: tail video watch page ("

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 2097
    :cond_c
    :goto_0
    return-void

    nop

    :array_0
    .array-data 1
        -0x29t
        -0x5bt
        -0x68t
        0x1ft
        -0xct
        0x1t
        0x3et
        -0x1at
    .end array-data

    :array_1
    .array-data 1
        -0x8t
        -0x29t
        -0x3t
        0x6ct
        -0x7ft
        0x6dt
        0x4at
        -0x6bt
    .end array-data

    :array_2
    .array-data 1
        -0x6ct
        0x12t
        -0x1at
        0x53t
        0xct
        -0x38t
        0x2bt
        0x71t
        -0x6dt
        0x5ct
        -0x4ct
        0x45t
        0x1at
        -0x24t
        0x35t
        0x66t
        -0x78t
        0x5ct
        0x24t
        -0x60t
        -0x6t
        -0x77t
        0x2at
        0x71t
        -0x77t
        0x13t
        -0x56t
        0x4ct
        0x49t
        -0x7et
        0x79t
        0x74t
        -0x6et
        0x12t
        -0x5et
        0x0t
        0x1dt
        -0x38t
        0x2bt
        0x75t
        -0x62t
        0x8t
    .end array-data

    nop

    :array_3
    .array-data 1
        -0x5t
        0x7ct
        -0x3at
        0x20t
        0x69t
        -0x57t
        0x59t
        0x12t
    .end array-data

    :array_4
    .array-data 1
        -0x43t
        0x2t
        -0x48t
        -0x61t
        -0x4t
        -0x29t
        -0x19t
        0x5at
        -0x5dt
        0xet
        -0x58t
        -0x7ft
        -0xbt
        -0x2ft
        -0x19t
        0x58t
        -0x5dt
        0x15t
        -0x52t
        -0x75t
        -0xct
        -0x26t
        -0x19t
        0x50t
        -0x5ft
        0xdt
        -0x52t
        -0x77t
        -0x1ct
        -0x3at
        -0x5dt
        0x19t
        -0x57t
        0x8t
        -0x47t
        -0x36t
        -0x1ct
        -0x35t
        -0x52t
        0x4at
        -0x11t
        0x17t
        -0x56t
        -0x73t
        -0xbt
        -0x7dt
        0x25t
        -0x47t
        0x5ct
        0x47t
        -0x48t
        -0x7ft
        -0x7t
        -0x2dt
        -0x49t
        0x50t
        -0x5ft
        0x0t
        -0x15t
        -0x72t
        -0x1bt
        -0x2dt
        -0x55t
        0x50t
        -0x54t
        0x6t
        -0x41t
        -0x71t
    .end array-data

    :array_5
    .array-data 1
        -0x31t
        0x67t
        -0x35t
        -0x16t
        -0x70t
        -0x5dt
        -0x39t
        0x39t
    .end array-data

    :array_6
    .array-data 1
        0x64t
        -0x7bt
        -0x3ft
        -0x19t
        -0x75t
        0x4at
    .end array-data

    nop

    :array_7
    .array-data 1
        0x4bt
        -0xet
        -0x60t
        -0x6dt
        -0x18t
        0x22t
        -0x51t
        0x1at
    .end array-data

    :array_8
    .array-data 1
        -0x4t
        0x6bt
        -0x4dt
        -0x70t
    .end array-data

    :array_9
    .array-data 1
        -0x74t
        0xat
        -0x2ct
        -0xbt
        -0x48t
        -0x5ft
        -0x3dt
        0x29t
    .end array-data

    :array_a
    .array-data 1
        0x76t
        0x36t
        -0x74t
        -0x74t
        0x7et
        0x5at
    .end array-data

    nop

    :array_b
    .array-data 1
        0x59t
        0x41t
        -0x13t
        -0x8t
        0x1dt
        0x32t
        0x3bt
        -0x5ct
    .end array-data

    :array_c
    .array-data 1
        0x3ft
        0x55t
        -0x31t
        0x5ct
    .end array-data

    :array_d
    .array-data 1
        0x4ft
        0x34t
        -0x58t
        0x39t
        -0x38t
        -0x1bt
        -0x64t
        -0x6dt
    .end array-data

    :array_e
    .array-data 1
        0x1ft
        -0x15t
        0x7t
        -0x4ct
        0x2at
        0x29t
    .end array-data

    nop

    :array_f
    .array-data 1
        0x30t
        -0x64t
        0x66t
        -0x40t
        0x49t
        0x41t
        -0x4et
        -0xat
    .end array-data

    :array_10
    .array-data 1
        -0x1et
        0x5at
        0x72t
        -0x1bt
        -0x6bt
        -0x2ct
        0x49t
        0xdt
        -0x53t
        0x44t
        0x33t
        -0xbt
        -0x6ft
        -0x80t
        -0x38t
        -0x1bt
        0x1et
        0x14t
        0x3bt
        -0x4t
        -0x62t
        -0x3bt
        0x49t
        0x11t
        -0x1ct
        0x5at
        0x35t
        -0x4et
        -0x7ct
        -0x34t
        0x4bt
        0x1ct
        -0x18t
        0x46t
        0x72t
        -0xft
        -0x65t
        -0x32t
        0x5et
        0x17t
        -0x1et
        0x58t
        0x3et
        -0x9t
        -0x7at
        -0x80t
        0x2t
        0x3t
        -0x1ct
        0x46t
        0x21t
        -0x1at
        -0x2ct
        -0x2ct
        0x43t
        0x8t
        -0x18t
        0x1dt
    .end array-data

    nop

    :array_11
    .array-data 1
        -0x73t
        0x34t
        0x52t
        -0x6et
        -0xct
        -0x60t
        0x2at
        0x65t
    .end array-data

    :array_12
    .array-data 1
        0xct
        0x4at
        0xdt
        -0x19t
        -0x75t
        0x66t
        -0x72t
        0x35t
        0x43t
        0x54t
        0x4ct
        -0x9t
        -0x71t
        0x32t
        0xft
        -0x23t
        -0x10t
        0x4t
        0x5dt
        -0x4t
        -0x75t
        0x6bt
        -0x78t
        0x2ft
        0x43t
        0x45t
        0x41t
        -0x1et
        -0x71t
        0x73t
        -0x77t
        0x24t
        0x43t
        0x4dt
        0x43t
        -0x6t
        -0x71t
        0x71t
        -0x67t
        0x38t
        0x7t
        0x8t
        0xdt
        -0x1dt
        -0x7ft
        0x7bt
        -0x63t
        0x2dt
        0xat
        0x4at
        0x4at
        -0x50t
        -0x72t
        0x67t
        -0x63t
        0x31t
        0xat
        0x47t
        0x4ct
        -0x1ct
        -0x71t
    .end array-data

    nop

    :array_13
    .array-data 1
        0x63t
        0x24t
        0x2dt
        -0x70t
        -0x16t
        0x12t
        -0x13t
        0x5dt
    .end array-data

    :array_14
    .array-data 1
        -0x75t
        -0x50t
        -0x56t
        0x5bt
        -0x52t
        -0x6dt
    .end array-data

    nop

    :array_15
    .array-data 1
        -0x5ct
        -0x39t
        -0x35t
        0x2ft
        -0x33t
        -0x5t
        0x27t
        -0x24t
    .end array-data
.end method

.method private final injectDescriptionScraper()V
    .locals 13

    .line 2750
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 2754
    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 2774
    iget-object v2, p0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 2788
    iget-object v3, p0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 2793
    iget-object v4, p0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 2810
    iget-object v5, p0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 2815
    iget-object v6, p0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 2824
    iget-object v7, p0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 2832
    iget-object v8, p0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 2835
    iget-object v9, p0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 2843
    iget-object v10, p0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    const-string v12, "\n            (function(){\n                var MAX_TRIES = 5;\n                var tries = 0;\n\n                function extract() {\n                    tries++;\n\n                    // \u2500\u2500 Pass 1: ytInitialPlayerResponse \u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\n                    try {\n                        var ipr = window.ytInitialPlayerResponse;\n                        if (ipr && ipr.videoDetails) {\n                            var sd = ipr.videoDetails.shortDescription;\n                            if (sd && sd.length > 20) {\n                                "

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v11, ".log(\'desc method1 ytInitialPlayerResponse len=\' + sd.length);\n                                done(sd); return;\n                            }\n                        }\n                    } catch(e1) { "

    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'method1 err: \' + e1); }\n\n                    // \u2500\u2500 Pass 2: ytInitialData \u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\n                    try {\n                        var yd = window.ytInitialData;\n                        if (yd) {\n                            // 2a \u2013 engagementPanels (most common mobile layout)\n                            var panels = yd.engagementPanels || [];\n                            for (var i = 0; i < panels.length; i++) {\n                                var esr = (panels[i] || {}).engagementPanelSectionListRenderer;\n                                if (!esr) continue;\n                                var sdcr = ((esr.content || {}).structuredDescriptionContentRenderer) || null;\n                                if (!sdcr) continue;\n                                var items = sdcr.items || [];\n                                for (var j = 0; j < items.length; j++) {\n                                    var evdbr = (items[j] || {}).expandableVideoDescriptionBodyRenderer;\n                                    if (!evdbr) continue;\n                                    var runs = ((evdbr.descriptionBodyText || {}).runs) || [];\n                                    var txt = runs.map(function(r){ return r.text || \'\'; }).join(\'\');\n                                    if (txt.length > 20) {\n                                        "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'desc method2a panels len=\' + txt.length);\n                                        done(txt); return;\n                                    }\n                                }\n                            }\n                            // 2b \u2013 singleColumnWatchNextResults\n                            var cols = ((((yd.contents || {}).singleColumnWatchNextResults || {})\n                                .results || {}).results || {}).contents || [];\n                            for (var k = 0; k < cols.length; k++) {\n                                var vsir = (cols[k] || {}).videoSecondaryInfoRenderer;\n                                if (!vsir) continue;\n                                var runs2 = ((vsir.description || {}).runs) || [];\n                                var txt2 = runs2.map(function(r){ return r.text || \'\'; }).join(\'\');\n                                if (txt2.length > 20) {\n                                    "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'desc method2b singleCol len=\' + txt2.length);\n                                    done(txt2); return;\n                                }\n                            }\n                        }\n                    } catch(e2) { "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'method2 err: \' + e2); }\n\n                    // \u2500\u2500 Pass 3: regex in raw script tags \u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\n                    try {\n                        var scripts = document.querySelectorAll(\'script\');\n                        for (var s = 0; s < scripts.length; s++) {\n                            var t = scripts[s].textContent || \'\';\n                            if (t.indexOf(\'shortDescription\') < 0) continue;\n                            // \"shortDescription\":{\"simpleText\":\"\u2026\"}\n                            var m = t.match(/\"shortDescription\"\\s*:\\s*\\{\"simpleText\"\\s*:\\s*\"([\\s\\S]{20,2000}?)\"\\}/);\n                            if (m && m[1]) {\n                                var d3 = m[1]\n                                    .replace(/\\\\n/g, \'\\n\')\n                                    .replace(/\\\\u0026/g, \'&\')\n                                    .replace(/\\\\\\\\/g, \'\\\\\')\n                                    .replace(/\\\\\"/g, \'\"\');\n                                if (d3.length > 20) {\n                                    "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'desc method3 script len=\' + d3.length);\n                                    done(d3); return;\n                                }\n                            }\n                        }\n                    } catch(e3) { "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'method3 err: \' + e3); }\n\n                    // \u2500\u2500 Pass 4: meta fallback \u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\n                    try {\n                        var el = document.querySelector(\'meta[name=\"description\"]\') ||\n                                 document.querySelector(\'meta[property=\"og:description\"]\');\n                        if (el) {\n                            var d4 = el.getAttribute(\'content\') || \'\';\n                            if (d4.length > 20 && d4.toLowerCase().indexOf(\'youtube\') < 0) {\n                                "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'desc method4 meta len=\' + d4.length);\n                                done(d4); return;\n                            }\n                        }\n                    } catch(e4) {}\n\n                    // \u2500\u2500 Retry or give up \u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\n                    if (tries < MAX_TRIES) {\n                        "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'desc not found try=\' + tries + \', retry 1500ms\');\n                        setTimeout(extract, 1500);\n                    } else {\n                        "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'desc all passes failed \u2014 empty fallback\');\n                        done(\'\');\n                    }\n                }\n\n                function done(desc) {\n                    setTimeout(function(){\n                        try { window.scrollBy(0, Math.floor(Math.random() * 200)); } catch(_){}\n                        "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".onDescription(JSON.stringify({desc: desc || \'\'}));\n                    }, 200 + Math.floor(Math.random() * 400));\n                }\n\n                extract();\n            })();\n        "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 2849
    invoke-static {v0}, Lkotlin/text/StringsKt;->trimIndent(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 2736
    nop

    .line 2850
    .local v0, "js":Ljava/lang/String;
    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->evaluate(Ljava/lang/String;)V

    .line 2851
    return-void
.end method

.method private final injectPlayerController()V
    .locals 81

    .line 3170
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/softworks/ytlite/VideoEngine;->profile:Lcom/softworks/ytlite/WatchProfile;

    if-nez v1, :cond_0

    return-void

    .line 3171
    .local v1, "p":Lcom/softworks/ytlite/WatchProfile;
    :cond_0
    invoke-virtual {v1}, Lcom/softworks/ytlite/WatchProfile;->getActions()Ljava/util/List;

    move-result-object v2

    sget-object v3, Lcom/softworks/ytlite/WatchProfile$Action;->SKIP:Lcom/softworks/ytlite/WatchProfile$Action;

    invoke-interface {v2, v3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v2

    .line 3172
    .local v2, "doSkip":Z
    invoke-virtual {v1}, Lcom/softworks/ytlite/WatchProfile;->getActions()Ljava/util/List;

    move-result-object v3

    sget-object v4, Lcom/softworks/ytlite/WatchProfile$Action;->BACK:Lcom/softworks/ytlite/WatchProfile$Action;

    invoke-interface {v3, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v3

    .line 3173
    .local v3, "doBack":Z
    invoke-virtual {v1}, Lcom/softworks/ytlite/WatchProfile;->getActions()Ljava/util/List;

    move-result-object v4

    sget-object v5, Lcom/softworks/ytlite/WatchProfile$Action;->PAUSE:Lcom/softworks/ytlite/WatchProfile$Action;

    invoke-interface {v4, v5}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v4

    .line 3174
    .local v4, "doPause":Z
    invoke-virtual {v1}, Lcom/softworks/ytlite/WatchProfile;->getSkipSec()I

    move-result v5

    .line 3175
    .local v5, "skipSec":I
    invoke-virtual {v1}, Lcom/softworks/ytlite/WatchProfile;->getBackSec()I

    move-result v6

    .line 3176
    .local v6, "backSec":I
    invoke-virtual {v1}, Lcom/softworks/ytlite/WatchProfile;->getPauseMs()I

    move-result v7

    .line 3177
    .local v7, "pauseMs":I
    invoke-virtual {v1}, Lcom/softworks/ytlite/WatchProfile;->getWatchMs()J

    move-result-wide v8

    .line 3186
    .local v8, "fallbackMs":J
    const/4 v10, 0x0

    .line 3188
    .local v10, "repeatCapMs":Ljava/lang/Long;
    nop

    .line 3189
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    const-string v12, "player actions: skip="

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    invoke-virtual {v11, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v11

    const-string v12, "("

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    invoke-virtual {v11, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v11

    const-string v13, ") back="

    invoke-virtual {v11, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    invoke-virtual {v11, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v11

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    invoke-virtual {v11, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v11

    const-string v13, ") pause="

    invoke-virtual {v11, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    invoke-virtual {v11, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v11

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v11

    const-string v12, "ms) fallbackMs="

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    invoke-virtual {v11, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v11

    const-string v12, " repeatCapMs="

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v11

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    .line 3188
    invoke-direct {v0, v11}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 3194
    iget-object v11, v0, Lcom/softworks/ytlite/VideoEngine;->jsPrefix:Ljava/lang/String;

    .line 3195
    iget-object v12, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3198
    iget-object v13, v0, Lcom/softworks/ytlite/VideoEngine;->jsPrefix:Ljava/lang/String;

    .line 3200
    invoke-direct/range {p0 .. p0}, Lcom/softworks/ytlite/VideoEngine;->targetId()Ljava/lang/String;

    move-result-object v14

    .line 3218
    iget-object v15, v0, Lcom/softworks/ytlite/VideoEngine;->jsPrefix:Ljava/lang/String;

    .line 3219
    move-object/from16 v16, v1

    .end local v1    # "p":Lcom/softworks/ytlite/WatchProfile;
    .local v16, "p":Lcom/softworks/ytlite/WatchProfile;
    iget-object v1, v0, Lcom/softworks/ytlite/VideoEngine;->jsPrefix:Ljava/lang/String;

    .line 3223
    move-object/from16 v17, v10

    .end local v10    # "repeatCapMs":Ljava/lang/Long;
    .local v17, "repeatCapMs":Ljava/lang/Long;
    iget-object v10, v0, Lcom/softworks/ytlite/VideoEngine;->jsPrefix:Ljava/lang/String;

    .line 3226
    move-wide/from16 v18, v8

    .end local v8    # "fallbackMs":J
    .local v18, "fallbackMs":J
    iget-object v8, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3258
    iget-object v9, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3261
    move-object/from16 v20, v9

    iget-object v9, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3262
    move-object/from16 v21, v9

    iget-object v9, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3281
    move-object/from16 v22, v9

    invoke-direct/range {p0 .. p0}, Lcom/softworks/ytlite/VideoEngine;->playbackVolumeJs()Ljava/lang/String;

    move-result-object v9

    .line 3293
    move-object/from16 v23, v9

    iget-object v9, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3300
    move-object/from16 v24, v9

    iget-object v9, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3302
    move-object/from16 v25, v9

    iget-object v9, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3372
    move-object/from16 v26, v9

    iget-object v9, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3379
    move-object/from16 v27, v9

    invoke-direct/range {p0 .. p0}, Lcom/softworks/ytlite/VideoEngine;->playbackVolumeJs()Ljava/lang/String;

    move-result-object v9

    .line 3382
    move-object/from16 v28, v9

    iget-object v9, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3409
    move-object/from16 v29, v9

    iget-object v9, v0, Lcom/softworks/ytlite/VideoEngine;->jsPrefix:Ljava/lang/String;

    .line 3414
    move-object/from16 v30, v9

    iget-object v9, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3425
    move-object/from16 v31, v9

    iget-object v9, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3440
    move-object/from16 v32, v9

    iget-object v9, v0, Lcom/softworks/ytlite/VideoEngine;->jsPrefix:Ljava/lang/String;

    .line 3447
    move-object/from16 v33, v9

    iget-object v9, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3454
    move-object/from16 v34, v9

    iget-object v9, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3458
    move-object/from16 v35, v9

    iget-object v9, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3462
    move-object/from16 v36, v9

    iget-object v9, v0, Lcom/softworks/ytlite/VideoEngine;->jsPrefix:Ljava/lang/String;

    .line 3472
    move-object/from16 v37, v9

    iget-object v9, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3480
    move-object/from16 v38, v9

    iget-object v9, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3483
    move-object/from16 v39, v9

    iget-object v9, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3489
    move-object/from16 v40, v9

    iget-object v9, v0, Lcom/softworks/ytlite/VideoEngine;->jsPrefix:Ljava/lang/String;

    .line 3492
    move-object/from16 v41, v9

    iget-object v9, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3499
    move-object/from16 v42, v9

    iget-object v9, v0, Lcom/softworks/ytlite/VideoEngine;->jsPrefix:Ljava/lang/String;

    .line 3500
    move-object/from16 v43, v9

    iget-object v9, v0, Lcom/softworks/ytlite/VideoEngine;->jsPrefix:Ljava/lang/String;

    .line 3501
    move-object/from16 v44, v9

    iget-object v9, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3507
    move-object/from16 v45, v9

    iget-object v9, v0, Lcom/softworks/ytlite/VideoEngine;->jsPrefix:Ljava/lang/String;

    .line 3508
    move-object/from16 v46, v9

    iget-object v9, v0, Lcom/softworks/ytlite/VideoEngine;->jsPrefix:Ljava/lang/String;

    .line 3509
    move-object/from16 v47, v9

    iget-object v9, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3555
    move-object/from16 v48, v9

    iget-object v9, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3558
    move-object/from16 v49, v9

    iget-object v9, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3562
    nop

    .line 3563
    move-object/from16 v50, v9

    iget-object v9, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3568
    nop

    .line 3571
    move-object/from16 v51, v9

    const/16 v9, 0x22

    new-array v9, v9, [B

    fill-array-data v9, :array_0

    move-object/from16 v52, v8

    const/16 v8, 0x8

    move-object/from16 v53, v10

    new-array v10, v8, [B

    fill-array-data v10, :array_1

    invoke-static {v9, v10}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v9

    .line 3586
    iget-object v10, v0, Lcom/softworks/ytlite/VideoEngine;->jsPrefix:Ljava/lang/String;

    .line 3587
    iget-object v8, v0, Lcom/softworks/ytlite/VideoEngine;->jsPrefix:Ljava/lang/String;

    .line 3591
    move-object/from16 v55, v8

    iget-object v8, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3596
    move-object/from16 v56, v8

    iget-object v8, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3598
    move-object/from16 v57, v8

    iget-object v8, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3610
    move-object/from16 v58, v8

    iget-object v8, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3618
    move-object/from16 v59, v8

    iget-object v8, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3630
    move-object/from16 v60, v8

    iget-object v8, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3653
    move-object/from16 v61, v8

    iget-object v8, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3679
    move-object/from16 v62, v8

    iget-object v8, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3721
    move-object/from16 v63, v8

    iget-object v8, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3723
    move-object/from16 v64, v8

    sget-object v8, Lcom/softworks/ytlite/DeviceProfile;->INSTANCE:Lcom/softworks/ytlite/DeviceProfile;

    move-object/from16 v65, v10

    iget-object v10, v0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    move-object/from16 v66, v9

    invoke-virtual {v8, v10}, Lcom/softworks/ytlite/DeviceProfile;->hbOffset(Landroid/content/Context;)J

    move-result-wide v8

    .line 3738
    const/4 v10, 0x5

    new-array v10, v10, [B

    fill-array-data v10, :array_2

    move-wide/from16 v67, v8

    const/16 v8, 0x8

    new-array v8, v8, [B

    fill-array-data v8, :array_3

    invoke-static {v10, v8}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v8

    .line 3743
    iget-object v9, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3750
    iget-object v10, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3755
    move-object/from16 v54, v10

    iget-object v10, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3772
    move-object/from16 v69, v10

    iget-object v10, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3775
    move-object/from16 v70, v10

    iget-object v10, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3783
    move-object/from16 v71, v10

    const-string v10, ");\n                                "

    const-string v72, ""

    if-eqz v2, :cond_1

    .line 3786
    nop

    .line 3787
    move/from16 v73, v2

    .end local v2    # "doSkip":Z
    .local v73, "doSkip":Z
    iget-object v2, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    move-object/from16 v74, v9

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v75, v8

    const-string v8, "\n                        setTimeout(function(){\n                            try{\n                                vv.currentTime = Math.min((vv.duration||60), vv.currentTime+"

    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v8, ".log(\'skip +"

    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v8, "s\');\n                            }catch(e){}\n                        }, 800 + Math.floor(Math.random()*2200));\n                        "

    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 3790
    invoke-static {v2}, Lkotlin/text/StringsKt;->trimIndent(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    goto :goto_0

    .end local v73    # "doSkip":Z
    .restart local v2    # "doSkip":Z
    :cond_1
    move/from16 v73, v2

    move-object/from16 v75, v8

    move-object/from16 v74, v9

    .end local v2    # "doSkip":Z
    .restart local v73    # "doSkip":Z
    move-object/from16 v2, v72

    .line 3792
    :goto_0
    if-eqz v3, :cond_2

    .line 3795
    nop

    .line 3796
    iget-object v8, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    move/from16 v76, v3

    .end local v3    # "doBack":Z
    .local v76, "doBack":Z
    const-string v3, "\n                        setTimeout(function(){\n                            try{\n                                vv.currentTime = Math.max(0, vv.currentTime-"

    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v8, ".log(\'back -"

    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v8, "s\');\n                            }catch(e){}\n                        }, 2200 + Math.floor(Math.random()*2800));\n                        "

    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 3799
    invoke-static {v3}, Lkotlin/text/StringsKt;->trimIndent(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    goto :goto_1

    .end local v76    # "doBack":Z
    .restart local v3    # "doBack":Z
    :cond_2
    move/from16 v76, v3

    .end local v3    # "doBack":Z
    .restart local v76    # "doBack":Z
    move-object/from16 v3, v72

    .line 3801
    :goto_1
    if-eqz v4, :cond_3

    .line 3805
    iget-object v8, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3808
    iget-object v9, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3809
    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    move/from16 v77, v4

    .end local v4    # "doPause":Z
    .local v77, "doPause":Z
    const-string v4, "\n                        setTimeout(function(){\n                            try{\n                                vv.pause();\n                                "

    invoke-virtual {v10, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v8, ".log(\'pause\');\n                                setTimeout(function(){\n                                    vv.play().catch(function(){});\n                                    "

    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v8, ".log(\'resume\');\n                                }, "

    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v8, ");\n                            }catch(e){}\n                        }, 1200 + Math.floor(Math.random()*2500));\n                        "

    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    .line 3812
    invoke-static {v4}, Lkotlin/text/StringsKt;->trimIndent(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v72

    goto :goto_2

    .end local v77    # "doPause":Z
    .restart local v4    # "doPause":Z
    :cond_3
    move/from16 v77, v4

    .end local v4    # "doPause":Z
    .restart local v77    # "doPause":Z
    :goto_2
    move-object/from16 v4, v72

    .line 3826
    iget-object v8, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3831
    iget-object v9, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3846
    iget-object v10, v0, Lcom/softworks/ytlite/VideoEngine;->jsPrefix:Ljava/lang/String;

    .line 3847
    move/from16 v72, v5

    .end local v5    # "skipSec":I
    .local v72, "skipSec":I
    iget-object v5, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3848
    move/from16 v78, v6

    .end local v6    # "backSec":I
    .local v78, "backSec":I
    iget-object v6, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3850
    nop

    .line 3852
    move/from16 v79, v7

    .end local v7    # "pauseMs":I
    .local v79, "pauseMs":I
    iget-object v7, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v80, v7

    const-string v7, "\n            (function(){\n                // Guard: abort if another instance of this controller already ran.\n                if (window."

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v7, "playerControllerActive) {\n                    "

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v7, ".log(\'player controller already active \u2013 aborting duplicate\');\n                    return;\n                }\n                window."

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v7, "playerControllerActive = true;\n\n                var T = \'"

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v7, "\';\n                var MAX_TRIES = 15;\n                var tries = 0;\n\n                // \u2500\u2500 FIX (full-target watch): up-next pushState blocker \u2500\u2500\u2500\u2500\u2500\u2500\n                // m.youtube pushes the NEXT recommended video with\n                // history.pushState while the target is still playing (observed:\n                // target URL gains &list=, then fully swaps to a new v= id). The\n                // old Kotlin guard saw that non-target /watch URL and ended the\n                // cycle instantly \u2014 the target never reached its 60\u201390 %.\n                // Patch history.pushState/replaceState: as long as the target\n                // play is not finished (__realPlayConfirmed false / watchMs timer\n                // still pending), any URL that isn\'t the target\'s own watch page\n                // is reverted to the target URL. Up-next can push all it wants \u2014\n                // the address bar (and the engine\'s URL guards) stay on target.\n                var __upNextHijack = false;\n                try {\n                    (function(){\n                        if (window."

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v7, "upNextPatched) return;\n                        window."

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "upNextPatched = true;\n                        var h = window.history;\n                        if (!h) return;\n                        function guard(newUrl){\n                            if (window."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v53

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "realPlayConfirmed) return newUrl;\n                            var s = String(newUrl || \'\');\n                            if (s.indexOf(\'/watch\') >= 0 && s.indexOf(\'v=\' + T) < 0){\n                                "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v52

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'up-next push to non-target url blocked \u2013 staying on target (\'+s.slice(0,80)+\')\');\n                                return \'https://m.youtube.com/watch?v=\' + T;\n                            }\n                            return newUrl;\n                        }\n                        if (h.pushState){\n                            var __ps = h.pushState;\n                            h.pushState = function(st, t, u){ return __ps.call(this, st, t, guard(u)); };\n                        }\n                        if (h.replaceState){\n                            var __rs = h.replaceState;\n                            h.replaceState = function(st, t, u){ return __rs.call(this, st, t, guard(u)); };\n                        }\n                    })();\n                } catch(e){}\n\n                // \u2500\u2500 FIX: kill every media element (up-next / ad / recommended\n                // video swap) so a non-target video can never keep playing.\n                function killAllVideos(){\n                    try {\n                        var vs = document.querySelectorAll(\'video\');\n                        for (var i=0;i<vs.length;i++){\n                            try { vs[i].pause(); vs[i].removeAttribute(\'src\'); vs[i].load(); } catch(e){}\n                        }\n                    } catch(e){}\n                }\n\n                function tryStart(){\n                    var v = document.querySelector(\'video\');\n                    if (!v){\n                        tries++;\n                        if (tries < MAX_TRIES){\n                            "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v20

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'no video element, retry \'+tries);\n                            setTimeout(tryStart, 900);\n                        } else {\n                            "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v21

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'video element never appeared \u2013 cycle done\');\n                            "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v22

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".onPlayFinished();\n                        }\n                        return;\n                    }\n                    // #6 human pre-play pause: 400\u2013900 ms \"reading the title /\n                    // looking at the thumbnail\" before touching play \u2014 mirrors\n                    // the load \u2192 read \u2192 tap cadence of a real user.\n                    setTimeout(function(){\n                        actuallyStart(v);\n                    }, 400 + Math.floor(Math.random()*500));\n                }\n\n                function actuallyStart(v){\n\n                    // Volume from the baked sound preference: ON \u2192 audible\n                    // 0.4\u20130.9 (user hears it), OFF \u2192 sub-audible whisper\n                    // 0.001\u20130.004 (never 0, so the media flags read \"audio\n                    // active, not muted\"). Never muted=true: muted videos are\n                    // excluded from view counting.\n                    v.volume = "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v23

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ";\n                    v.muted  = false;\n\n                    // \u2500\u2500 #1 trusted play tap \u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\n                    // v.play() is fine (media APIs are not interaction-gated),\n                    // but m.youtube sometimes requires a user gesture on the\n                    // player (autoplay-block / \"tap to resume\"). Deliver a\n                    // TRUSTED tap at the video\'s centre first \u2014 this both\n                    // unblocks the player and registers real input telemetry.\n                    // Falls back to programmatic play() if no video geometry.\n                    var vr = v.getBoundingClientRect();\n                    if (vr && vr.width > 0 && vr.height > 0){\n                        "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v24

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".nativeTap(\n                            vr.left + vr.width/2,\n                            vr.top + Math.min(vr.height/2, 60),\n                            60 + Math.floor(Math.random()*120)\n                        );\n                    }\n                    v.play().then(function(){\n                        "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v25

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'play() resolved (may be preroll ad) \u2013 awaiting real video evidence\');\n                    }).catch(function(e){\n                        "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v26

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'play() rejected: \'+e+\' (awaiting real video evidence)\');\n                    });\n\n                    // \u2500\u2500 Ad-aware confirmation \u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\n                    // m.youtube swaps the <video> element for preroll ads\n                    // (observed: up to 60 s). A 60 s ad has duration > 40 s so a\n                    // pure-duration filter would CONFIRM THE AD as the real video\n                    // (that was the AVD\u22481min bug). Instead the real target video\n                    // is identified by:\n                    //   \u2022 media URL markers \u2014 YouTube ad streams contain\n                    //     \"ait=ad\" / \"ad_\" / \"adbreak\" / \"adtype\"; the real\n                    //     video (googlevideo.com videoplayback) does NOT.\n                    //   \u2022 a \'playing\' that follows an \'ended\' within 5 s\n                    //     (ad\u2192real transition).\n                    //   \u2022 playhead > 60 s (long real videos).\n                    // Only THAT video earns the \u2705 toast + watch-cap. The cycle\n                    // is NEVER killed by element swaps \u2014 the preroll ad plays\n                    // out, then the real target video starts.\n                    var __pendingAfterEnd = false;\n                    var __lastAdSrc = \'\';\n\n                    function isAdElement(el){\n                        try {\n                            if (!el) return true;\n                            var src = (el.currentSrc || el.src || \'\') || \'\';\n                            if (src){\n                                if (src.indexOf(\'ait=ad\') >= 0 ||\n                                    src.indexOf(\'adbreak\') >= 0 ||\n                                    src.indexOf(\'/ad_\') >= 0 ||\n                                    src.indexOf(\'adtype\') >= 0 ||\n                                    src.indexOf(\'ad_\') >= 0 ||\n                                    src.indexOf(\'doubleclick\') >= 0 ||\n                                    src.indexOf(\'googleads\') >= 0 ||\n                                    src.indexOf(\'googlesyndication\') >= 0){\n                                    __lastAdSrc = src;\n                                    return true;\n                                }\n                                // \u2500\u2500 FIX (play-not-counted bug): blob: is the REAL\n                                // video on m.youtube (Media Source Extensions). The\n                                // OLD fallback treated ANY non-googlevideo src as an\n                                // ad, so a blob: target stream was NEVER recognised\n                                // as the real video \u2192 the video played (user heard\n                                // it) but the engine logged \"no real play\" \u2192 FAIL.\n                                // blob: / googlevideo videoplayback / unknown are\n                                // all the REAL video unless they carry an ad marker.\n                                return false;\n                            }\n                            // No src yet \u2192 unknown. Old code said \"ad until proven\",\n                            // which also reset the playhead watchdog for a real\n                            // video whose src hadn\'t loaded. Non-ad: the target-URL\n                            // guard + playhead advance still gate confirmation.\n                            return false;\n                        } catch(e){ return false; }\n                    }\n\n                    document.addEventListener(\'playing\', function(e){\n                        try {\n                            var el = e.target;\n                            if (el && el.tagName === \'VIDEO\'){\n                                // \u2500\u2500 FIX: hard target-URL guard. The `playing`\n                                // event fires for ANY video element \u2014 including\n                                // a preroll ad swap, a recommended-video swap,\n                                // or m.youtube\'s up-next transition. If the page\n                                // URL no longer points at the target video, this\n                                // is NOT the target play: kill it before it can\n                                // count (this was the \"another video is playing\"\n                                // bug \u2014 an ad or up-next video got confirmed as\n                                // the real play).\n                                var h = location.href || \'\';\n                                if (h.indexOf(\'/watch\') >= 0 && h.indexOf(\'v=\' + T) < 0){\n                                    "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v27

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'playing: non-target watch url \'+h+\' \u2013 killing\');\n                                    killAllVideos();\n                                    return;\n                                }\n                                // Re-apply the baked sound preference: the\n                                // swapped-in element resets volume/muted.\n                                // OFF \u2192 whisper 0.001\u20130.004.\n                                el.volume = "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v28

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ";\n                                el.muted  = false;\n                                if (isAdElement(el)){\n                                    "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'playing: preroll ad (src marker) \u2013 ignoring\');\n                                    return;\n                                }\n                                if (__pendingAfterEnd){\n                                    // A real (non-ad) video started right after an\n                                    // \'ended\' \u2192 that was the ad, THIS is the target.\n                                    __pendingAfterEnd = false;\n                                    confirmReal(el);\n                                } else {\n                                    maybeConfirmReal(el);\n                                }\n                            }\n                        } catch(err){}\n                    }, true);\n                    // \u2500\u2500 FIX (Bug 2): playhead-advance confirm \u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\n                    // m.youtube swaps the SAME <video> element from ad \u2192 real\n                    // WITHOUT a second \'playing\' event (observed 13:17:35 ad\n                    // played ~54s, ended at 13:18:29, real video started on the\n                    // same element silently). The old code waited for a \'playing\'\n                    // after \'ended\' that never came \u2192 __pendingAfterEnd stayed\n                    // true \u2192 \"ended with no playback evidence\" \u2192 cycle FAIL.\n                    // Now: if the page is still the target AND the playhead keeps\n                    // advancing (\u22653 consecutive ticks), the real video IS\n                    // playing \u2014 confirm regardless of which element it is.\n                    var __phState = null;   // {el, lastT, count}\n                    document.addEventListener(\'timeupdate\', function(){\n                        try {\n                            if (window."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v30

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "realPlayConfirmed) return;\n                            var cv = document.querySelector(\'video\');\n                            if (!cv) return;\n                            var h = location.href || \'\';\n                            if (h.indexOf(\'/watch\') >= 0 && h.indexOf(\'v=\' + T) < 0){\n                                "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v31

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'timeupdate: non-target watch url \'+h+\' \u2013 killing\');\n                                killAllVideos();\n                                return;\n                            }\n                            if ((cv.currentTime || 0) > 60) { confirmReal(cv); return; }\n                            if (isAdElement(cv)) { __phState = null; return; }\n                            var at = cv.currentTime || 0;\n                            if (__phState && __phState.el === cv && at > __phState.lastT + 0.2){\n                                __phState.lastT = at;\n                                __phState.count++;\n                                if (__phState.count >= 3){\n                                    "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v32

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'playhead advancing on real target (t=\'+Math.round(at)+\'s) \u2013 confirming (Bug 2 fix)\');\n                                    confirmReal(cv);\n                                    return;\n                                }\n                            } else if (at > 0.5){\n                                __phState = {el: cv, lastT: at, count: 1};\n                            }\n                        } catch(err){}\n                    }, true);\n                    // \'ended\' \u2192 ad boundary OR real end. Open a short window:\n                    // a new real \'playing\' inside it means the target followed\n                    // the ad; if the ended element was already a real-length\n                    // video (d > 40 AND not an ad marker), it ended naturally.\n                    // Never kill on \'ended\'.\n                    document.addEventListener(\'ended\', function(){\n                        if (window."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v33

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "realPlayConfirmed) return;\n                        var cv = document.querySelector(\'video\');\n                        var d = cv ? cv.duration : NaN;\n                        // \u2500\u2500 FIX: URL guard on \'ended\' too. If YouTube moved to a\n                        // non-target watch page (up-next), never confirm it.\n                        var h = location.href || \'\';\n                        if (h.indexOf(\'/watch\') >= 0 && h.indexOf(\'v=\' + T) < 0){\n                            "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v34

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'ended: non-target watch url \'+h+\' \u2013 killing\');\n                            killAllVideos();\n                            return;\n                        }\n                        if (cv && !isAdElement(cv) && d && isFinite(d) && d > 40){\n                            // Real-length video finished before confirmation\n                            // (duration arrived late) \u2014 it was fully watched.\n                            "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v35

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'ended on real-length video \u2013 finishing cycle\');\n                            confirmReal(cv);\n                            return;\n                        }\n                        "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v36

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'ended (likely preroll ad or short video) \u2013 waiting for real video\');\n                        __pendingAfterEnd = true;\n                        var __endedEl = cv;\n                        setTimeout(function(){\n                            if (window."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v37

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "realPlayConfirmed) return;\n                            __pendingAfterEnd = false;\n                            // \u2500\u2500 FIX (Bug 2): ad\u2192real same-element transition \u2500\u2500\n                            // 5 s after an ad \'ended\', the SAME <video> element\n                            // may already be playing the REAL target (no new\n                            // \'playing\' event). If it is non-ad and its playhead\n                            // has advanced, the real video started \u2014 confirm now\n                            // instead of declaring \"no playback evidence\".\n                            var __e = document.querySelector(\'video\');\n                            if (__e && !isAdElement(__e) && (__e.currentTime || 0) > 3){\n                                "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v38

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'no follow-up video but playhead advanced on real element \u2013 confirming (Bug 2 fix)\');\n                                confirmReal(__e);\n                                return;\n                            }\n                            // No second video started within 5 s \u2192 the ended\n                            // element WAS the real (short) video, already fully\n                            // watched. Confirm so the cycle counts + ends.\n                            if (__endedEl && !isAdElement(__endedEl) && (__endedEl.currentTime || 0) > 3){\n                                "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v39

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'no follow-up video \u2013 ended element was the real short video\');\n                                confirmReal(__endedEl);\n                            } else {\n                                "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v40

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'ended with no playback evidence \u2013 fallback timer decides\');\n                            }\n                        }, 5000);\n                    }, true);\n\n                    function maybeConfirmReal(cv){\n                        if (window."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v41

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "realPlayConfirmed) return;\n                        if (!cv) return;\n                        if (isAdElement(cv)){\n                            "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v42

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'element looks like preroll ad \u2013 waiting for real video\');\n                            return;\n                        }\n                        var d = cv.duration;\n                        var at = cv.currentTime || 0;\n                        if ((d && isFinite(d) && d > 40) || at > 60){\n                            confirmReal(cv);\n                        } else if (Math.abs(Math.round(at) - (window."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v43

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "lastAdLogT || 0)) >= 5){\n                            window."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v44

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "lastAdLogT = Math.round(at);\n                            "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v45

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'real element pending (dur=\'+\n                                (d && isFinite(d) ? Math.round(d) : \'?\')+\'s, t=\'+Math.round(at)+\'s) \u2013 waiting for evidence\');\n                        }\n                    }\n\n                    function confirmReal(cv){\n                        if (window."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v46

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "realPlayConfirmed) return;\n                        window."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v47

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "realPlayConfirmed = true;\n                        "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v48

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".onPlayStarted();   // \u2705 fires ONLY for real content\n                        scheduleHumanActions();\n                        // \u2500\u2500 Watch fraction: duration-aware organic mix (Tip 1) \u2500\u2500\n                        // Organic completion INVERTS with video length: a 3-min\n                        // clip is watched nearly to the end, an hour-long video\n                        // rarely past two-thirds. Short (<5 min) and long\n                        // (\u226525 min) videos roll their own bands so the completion\n                        // always reads like the video\'s length dictated it. MEDIUM\n                        // videos keep the organic three-band mix (aggregate ~67 %).\n                        var watchMs;\n                        var d = cv ? cv.duration : NaN;\n                        var at = cv ? (cv.currentTime || 0) : 0;\n                        var __fr = Math.random() * 100;\n                        var fraction;\n                        if (d && isFinite(d) && d > 0 && d <= 300){\n                            fraction = 0.65 +\n                                Math.random() * (0.9 - 0.65);\n                        } else if (d && isFinite(d) && d >= 1500){\n                            fraction = 0.35 +\n                                Math.random() * (0.65 - 0.35);\n                        } else if (__fr < 40){\n                            fraction = 0.25 +\n                                Math.random() * (0.45 - 0.25);\n                        } else if (__fr < (40 + 35)){\n                            fraction = 0.5 +\n                                Math.random() * (0.62 - 0.5);\n                        } else {\n                            fraction = 0.75 +\n                                Math.random() * (0.95 - 0.75);\n                        }\n                        // \u2500\u2500 FIX (full-target watch): every play\'s watch PLAN is\n                        // logged in full \u2014 duration, position, fraction, computed\n                        // watchMs. A mismatch between the log\'s \"60\u201390 % complete\"\n                        // and the actual video runtime is then visible line-by-line\n                        // (e.g. dur=480 at=3 fraction=0.67 \u2192 watchMs=318910, and a\n                        // later PLAY FINISHED at t=59s instantly shows something\n                        // cut it short).\n                        if (d && isFinite(d)){\n                            var remaining = Math.max(0, d - at);\n                            // \u2500\u2500 Tip 6 (2026-12-13): +0\u20134000 ms natural jitter.\n                            // A millisecond-exact timer end is a bot clock: same\n                            // fraction plays ended at near-identical ms. Real users\n                            // stop at random points, so the end is nudged late by\n                            // 0\u20134 s \u2014 no two plays finish on the same ms.\n                            watchMs = Math.floor(remaining * fraction * 1000) +\n                                Math.floor(Math.random() * 4000);\n                            "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v49

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'WATCH PLAN: dur=\'+Math.round(d)+\'s at=\'+Math.round(at)+\'s \'+\n                                \'remaining=\'+Math.round(remaining)+\'s fraction=\'+(fraction*100).toFixed(0)+\n                                \'% watchMs=\'+watchMs+\'ms (\'+(watchMs/1000).toFixed(1)+\'s of \'+Math.round(d)+\'s)\');\n                            "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v50

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'REAL play confirmed \u2013 dur=\'+Math.round(d)+\n                                \'s at=\'+Math.round(at)+\'s fraction=\'+(fraction*100).toFixed(0)+\n                                \'% watchMs=\'+watchMs);\n                        } else {\n                            watchMs = "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-wide/from16 v11, v18

    .end local v18    # "fallbackMs":J
    .local v11, "fallbackMs":J
    invoke-virtual {v0, v11, v12}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ";\n                            "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v51

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'REAL play confirmed (live/unknown duration) \u2013 fallback watchMs=\'+watchMs);\n                        }\n                        // Repeat session (same device, same video, inside the\n                        // fresh-view window): cap the watch at 45\u201390s so it reads\n                        // as a quick organic revisit, never a full re-watch.\n                        "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v66

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "\n\n                        // \u2500\u2500 Watch-END variance (Tip 3 + Tip 5) \u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\n                        // Real users rarely stop exactly at the timer boundary.\n                        // Before firing onPlayFinished, roll a per-play exit style:\n                        //   35 % \u2192 small scroll + play/pause a few seconds before end\n                        //   10 % \u2192 overrun the timer by 3\u20138 s (lingering)\n                        //   25 % \u2192 let the video run to natural \'ended\' (full view)\n                        //   10 % \u2192 rewind 3\u20138 s and replay the tail\n                        //    8 % \u2192 like the video (real engagement)\n                        //   12 % \u2192 navigate back to results/home right after finish\n                        // The base watch still ends on the 60\u201390 % boundary; the\n                        // exit just makes the END look human too.\n                        var __style = Math.random() * 100;\n                        var __end = function(){\n                            if (window."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v65

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "realPlayFinished) return;\n                            window."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v55

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "realPlayFinished = true;\n                            if (8 > 0 && __style < 8){\n                                try {\n                                    var like = document.querySelector(\'button[aria-label*=\"ike this video\"], ytd-like-button-renderer button\');\n                                    if (like) { like.click(); "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v56

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'like tapped (rare engagement)\'); }\n                                } catch(e){}\n                            }\n                            if (12 > 0 && __style >= 8 &&\n                                __style < (8 + 12)){\n                                try { history.back(); "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v57

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'navigate back after finish (organic exit)\'); } catch(e){}\n                            }\n                            "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v58

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".onPlayFinished();\n                        };\n                        // Pre-end fidget (~35 %): scroll + pause/resume 2\u20135 s early.\n                        if (35 > 0 &&\n                            __style >= (8 + 12) &&\n                            __style < (8 + 12 + 35) &&\n                            watchMs > 6000){\n                            setTimeout(function(){\n                                try {\n                                    window.scrollBy(0, 150 + Math.floor(Math.random()*150));\n                                    var __e = document.querySelector(\'video\');\n                                    if (__e && !__e.paused){ __e.pause(); setTimeout(function(){ __e.play().catch(function(){}); }, 1200 + Math.floor(Math.random()*1800)); }\n                                    "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v59

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'end-fidget scroll+pause before finish\');\n                                } catch(e){}\n                                setTimeout(__end, 2000 + Math.floor(Math.random()*3000));\n                            }, Math.max(0, watchMs - 6000));\n                        } else if (10 > 0 &&\n                            __style >= (8 + 12 + 35) &&\n                            __style < (8 + 12 + 35 + 10)){\n                            setTimeout(function(){\n                                "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v60

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'overrun finish (lingered past the cap)\');\n                                __end();\n                            }, watchMs + 3000 +\n                                Math.floor(Math.random() * (8000 - 3000)));\n                        } else if (25 > 0 &&\n                            __style >= (8 + 12 + 35 + 10) &&\n                            __style < (8 + 12 + 35 + 10 + 25)){\n                            setTimeout(function(){\n                                try {\n                                    var __e = document.querySelector(\'video\');\n                                    if (__e && !__e.paused){\n                                        __e.addEventListener(\'ended\', function(){\n                                            "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v61

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'natural full completion (video ended on its own)\');\n                                            __end();\n                                        }, true);\n                                    }\n                                } catch(e){}\n                                // Safety: if \'ended\' never fires, end at the cap anyway.\n                                setTimeout(__end, watchMs + 15000);\n                            }, watchMs);\n                        } else if (10 > 0 &&\n                            __style >= (8 + 12 + 35 + 10 + 25) &&\n                            __style < (8 + 12 + 35 + 10 + 25 + 10)){\n                            // \u2500\u2500 Tip 5: end-rewind \u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\n                            // A real user occasionally scrubs back a few seconds\n                            // to rewatch a moment before finishing. Seek 3\u20138 s\n                            // back, let it replay the tail, THEN finish \u2014 the\n                            // playhead going backwards near the end is a genuine\n                            // \"human rewatching\" signal.\n                            setTimeout(function(){\n                                try {\n                                    var __e = document.querySelector(\'video\');\n                                    if (__e && !__e.paused){\n                                        __e.currentTime = Math.max(0, __e.currentTime - (3000/1000) -\n                                            Math.floor(Math.random() * (8000 - 3000)/1000));\n                                        "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v62

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'end-rewind: scrubbed back and replaying the tail\');\n                                    }\n                                } catch(e){}\n                                setTimeout(__end, 2500 + Math.floor(Math.random()*2500));\n                            }, watchMs - 3000);\n                        } else {\n                            setTimeout(__end, watchMs);\n                        }\n                    }\n\n                    // \u2500\u2500 #11 Ad-skip automation \u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\n                    // The instant YouTube shows a \"Skip ad\" button (preroll),\n                    // tap it \u2014 a real user skipping an unskippable wait taps\n                    // the moment it appears. Watched via MutationObserver +\n                    // polling: the button can be re-added after element swaps.\n                    function clickSkipButton(){\n                        try {\n                            var btns = document.querySelectorAll(\'button\');\n                            for (var i=0;i<btns.length;i++){\n                                var b = btns[i];\n                                var txt = (b.textContent || \'\').trim();\n                                var aria = (b.getAttribute(\'aria-label\') || \'\');\n                                if (/skip\\s*ad/i.test(txt) || /skip\\s*ad/i.test(aria)){\n                                    if (!b.__skipClicked){\n                                        b.__skipClicked = true;\n                                        try { b.click(); } catch(e){}\n                                        "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v63

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'ad skip button tapped\');\n                                    }\n                                    return;\n                                }\n                            }\n                        } catch(e){}\n                    }\n                    document.addEventListener(\'click\', function(){\n                        // small delay lets the next ad\'s button mount\n                        setTimeout(clickSkipButton, 400);\n                    }, true);\n                    // \u2500\u2500 Tip 12 (2026-12-13): ad-skip polling was a FIXED\n                    // setInterval(clickSkipButton, 1200) \u2014 identical 1.2 s cadence\n                    // on every device = ad-telemetry clockwork. Now it\'s a\n                    // recursive setTimeout with a fresh 0.8\u20132.3 s random gap each\n                    // poll, so no two skips share a cadence.\n                    (function pollSkip(){\n                        try { clickSkipButton(); } catch(e){}\n                        setTimeout(pollSkip, 800 + Math.floor(Math.random()*1500));\n                    })();\n                    setTimeout(clickSkipButton, 1500);\n\n                    // Heartbeat from whichever element is currently playing,\n                    // with randomised 8\u201313 s interval (#6 + Tip 8) so the server\n                    // never sees a perfect 10 s clockwork ping pattern. The\n                    // interval is drawn fresh from Config.HEARTBEAT_MIN/MAX_MS\n                    // per ping.\n                    // \u2500\u2500 Tip 11 (2026-12-13): ~5% of pings are DROPPED (a short\n                    // 3\u20135 s gap). Real devices occasionally skip a beat (renderer\n                    // lag, focus flicker); a zero-miss perfect ping train is the\n                    // machine signature this break removes.\n                    // \u2500\u2500 Tip 2 (2026-12-13): per-device heartbeat sub-window. The\n                    // fleet-wide 8\u201313 s uniform band is split per install (+0\u2013\n                    // 1500 ms stable offset), so device A pings 9\u201311.5 s and\n                    // device B 10.5\u201313 s \u2014 no two devices share one histogram.\n                    (function hb(){\n                        try {\n                            if (Math.random() < 0.05){\n                                setTimeout(hb, 3000 + Math.floor(Math.random()*2000));\n                                return;\n                            }\n                            var cv = document.querySelector(\'video\');\n                            "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v64

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".heartbeat(cv ? cv.paused : true, cv ? (cv.currentTime||0) : 0);\n                        } catch(err){}\n                        setTimeout(hb, 8000 + "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-wide/from16 v13, v67

    invoke-virtual {v0, v13, v14}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " + Math.floor(Math.random()*(13000 - 8000)));\n                    })();\n\n                    // Human player actions \u2014 only after REAL play confirmed,\n                    // against the CURRENT (real) video element, so the\n                    // preroll ad is never paused/seeks by our scripts.\n                    function scheduleHumanActions(){\n                        var vv = document.querySelector(\'video\');\n                        if (!vv) return;\n                        // \u2500\u2500 #3 Watch-page engagement \u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\n                        // A real watcher scrolls down the watch page (comments\n                        // become visible) and often hovers the like button.\n                        // Fresh sessions (~70 %): 1\u20132 scrolls + like-hover 5\u201320 s in.\n                        // REPEAT sessions: light \u2014 one small scroll only, no\n                        // like-hover (a 45\u201390 s revisit doesn\'t deep-dive).\n                        var isRepeat = "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v75

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ";\n                        if (isRepeat){\n                            setTimeout(function(){\n                                try {\n                                    window.scrollBy(0, 120 + Math.floor(Math.random()*180));\n                                    "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v74

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'repeat watch-page scroll\');\n                                }catch(e){}\n                            }, 3000 + Math.floor(Math.random()*2000));\n                        } else if (Math.random() < 0.60){\n                            setTimeout(function(){\n                                try {\n                                    window.scrollBy(0, 200 + Math.floor(Math.random()*300));\n                                    "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v54

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'watch-page scroll 1\');\n                                    if (Math.random() < 0.5){\n                                        setTimeout(function(){\n                                            try {\n                                                window.scrollBy(0, 250 + Math.floor(Math.random()*300));\n                                                "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v69

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'watch-page scroll 2\');\n                                            }catch(e){}\n                                        }, 4000 + Math.floor(Math.random()*4000));\n                                    }\n                                    // like-button: real tap ~5 % of the time\n                                    // (rare engagement = ranking signal), hover\n                                    // otherwise. A device that likes every video\n                                    // it watches is an obvious bot.\n                                    // \u2500\u2500 Tip 20 (2026-12-13): tap kept rare at ~4 %,\n                                    // scroll rate eased 70 % \u2192 60 % \u2014 engagement\n                                    // exists but never looks uniform across the fleet.\n                                    setTimeout(function(){\n                                        try {\n                                            var like = document.querySelector(\'button[aria-label*=\"ike this video\"], ytd-like-button-renderer button, button[aria-pressed*=\"false\"][aria-label*=\"ike\"]\');\n                                            if (like) {\n                                                if (Math.random() < 0.04){\n                                                    like.click();\n                                                    "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v70

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'like tapped (rare, organic)\');\n                                                } else {\n                                                    like.focus();\n                                                    "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v71

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'like hover\');\n                                                }\n                                            }\n                                        }catch(e){}\n                                    }, 2000 + Math.floor(Math.random()*3000));\n                                }catch(e){}\n                            }, 5000 + Math.floor(Math.random()*15000));\n                        }\n                        "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "\n\n                        "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "\n\n                        \n                        // \u2500\u2500 Long spontaneous pause (#5) \u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\n                        // ~35 % of sessions: one 5\u201315 s natural pause (real\n                        // user glancing at notifications). Breaks the\n                        // clockwork \"play without interruption\" pattern.\n                        if (Math.random() < 0.35){\n                            var __longPauseAt = 6000 + Math.floor(Math.random()*9000);\n                            setTimeout(function(){\n                                try{\n                                    var __cv = document.querySelector(\'video\');\n                                    if (__cv && !__cv.paused){\n                                        __cv.pause();\n                                        "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'long pause start\');\n                                        var __lp = 5000 + Math.floor(Math.random()*10000);\n                                        setTimeout(function(){\n                                            try{\n                                                __cv.play().catch(function(){});\n                                                "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'long pause resume\');\n                                            }catch(e){}\n                                        }, __lp);\n                                    }\n                                }catch(e){}\n                            }, __longPauseAt);\n                        }\n                    }\n\n                    // Hard safety rail: if NO real play was ever confirmed\n                    // (e.g. no video played, only the preroll ad stalled),\n                    // end the cycle after the profile fallback window instead\n                    // of hanging forever. Once the real video confirms, the\n                    // watch-cap timer below drives the end and this is ignored.\n                    setTimeout(function(){\n                        if (!window."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "realPlayConfirmed){\n                            "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'no real play confirmed within fallback \u2013 ending cycle\');\n                            "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".onPlayFinished();\n                        }\n                    }, "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v11, v12}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ");\n\n                    "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v1, v80

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".log(\'player controller ready\');\n                }\n\n                setTimeout(tryStart, 900);\n            })();\n        "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 3857
    invoke-static {v0}, Lkotlin/text/StringsKt;->trimIndent(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 3191
    nop

    .line 3858
    .local v0, "js":Ljava/lang/String;
    move-object/from16 v1, p0

    iget-object v2, v1, Lcom/softworks/ytlite/VideoEngine;->mainHandler:Landroid/os/Handler;

    new-instance v3, Lcom/softworks/ytlite/VideoEngine$$ExternalSyntheticLambda0;

    invoke-direct {v3, v1, v0}, Lcom/softworks/ytlite/VideoEngine$$ExternalSyntheticLambda0;-><init>(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    invoke-direct/range {p0 .. p0}, Lcom/softworks/ytlite/VideoEngine;->jitter()I

    move-result v4

    add-int/lit16 v4, v4, 0x384

    int-to-long v4, v4

    invoke-virtual {v2, v3, v4, v5}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 3859
    return-void

    nop

    :array_0
    .array-data 1
        -0x15t
        -0xft
        0x54t
        -0x50t
        -0x1et
        -0x78t
        -0x8t
        0x66t
        -0x1ct
        -0x58t
        0x11t
        -0x5bt
        -0x1dt
        -0x7ct
        -0x1ct
        0x60t
        -0x1ct
        0x39t
        -0xct
        0x45t
        -0x50t
        -0x75t
        -0x2t
        0x62t
        -0x58t
        -0x5t
        0x3t
        -0x49t
        -0x1ct
        -0x72t
        -0x1dt
        0x2et
        -0x12t
        -0xct
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x3ct
        -0x25t
        0x74t
        -0x2at
        -0x70t
        -0x13t
        -0x75t
        0xet
    .end array-data

    :array_2
    .array-data 1
        0x65t
        -0x5et
        -0x57t
        -0x47t
        0x21t
    .end array-data

    nop

    :array_3
    .array-data 1
        0x3t
        -0x3dt
        -0x3bt
        -0x36t
        0x44t
        -0x12t
        -0x77t
        0x17t
    .end array-data
.end method

.method private static final injectPlayerController$lambda$53(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V
    .locals 3
    .param p0, "this$0"    # Lcom/softworks/ytlite/VideoEngine;
    .param p1, "$js"    # Ljava/lang/String;

    const/4 v0, 0x6

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x3

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v1, v1, [B

    fill-array-data v1, :array_3

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3858
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/VideoEngine;->evaluate(Ljava/lang/String;)V

    return-void

    :array_0
    .array-data 1
        -0x3ct
        -0x19t
        0x7ft
        -0x3bt
        -0x1ft
        -0x7bt
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x50t
        -0x71t
        0x16t
        -0x4at
        -0x3bt
        -0x4bt
        0x6at
        0x36t
    .end array-data

    :array_2
    .array-data 1
        0x7t
        0x7ct
        0x6dt
    .end array-data

    :array_3
    .array-data 1
        0x23t
        0x16t
        0x1et
        0x3et
        -0x15t
        0x71t
        0x7et
        0x1et
    .end array-data
.end method

.method private final injectResultClicker()V
    .locals 33

    .line 2854
    move-object/from16 v0, p0

    invoke-direct/range {p0 .. p0}, Lcom/softworks/ytlite/VideoEngine;->targetId()Ljava/lang/String;

    move-result-object v1

    .line 2855
    .local v1, "target":Ljava/lang/String;
    iget-boolean v2, v0, Lcom/softworks/ytlite/VideoEngine;->organicMiss:Z

    .line 2856
    .local v2, "miss":Z
    iget-boolean v3, v0, Lcom/softworks/ytlite/VideoEngine;->browseMode:Z

    .line 2861
    .local v3, "browse":Z
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    move-object v5, v4

    .local v5, "$this$injectResultClicker_u24lambda_u2451":Ljava/lang/StringBuilder;
    const/4 v6, 0x0

    .line 2862
    .local v6, "$i$a$-buildString-VideoEngine$injectResultClicker$seenJson$1":I
    const/4 v7, 0x1

    new-array v8, v7, [B

    const/16 v9, 0x4c

    const/4 v10, 0x0

    aput-byte v9, v8, v10

    const/16 v9, 0x8

    new-array v11, v9, [B

    fill-array-data v11, :array_0

    invoke-static {v8, v11}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2863
    iget-object v8, v0, Lcom/softworks/ytlite/VideoEngine;->browseSeenVideos:Ljava/util/HashSet;

    check-cast v8, Ljava/lang/Iterable;

    invoke-static {v8}, Lkotlin/collections/CollectionsKt;->toList(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v8

    .line 2864
    .local v8, "ids":Ljava/util/List;
    const/4 v11, 0x0

    .local v11, "i":I
    invoke-interface {v8}, Ljava/util/List;->size()I

    move-result v12

    :goto_0
    if-ge v11, v12, :cond_1

    .line 2865
    if-lez v11, :cond_0

    new-array v13, v7, [B

    const/16 v14, 0x65

    aput-byte v14, v13, v10

    new-array v14, v9, [B

    fill-array-data v14, :array_1

    invoke-static {v13, v14}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v5, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2866
    :cond_0
    new-array v13, v7, [B

    const/16 v14, 0x49

    aput-byte v14, v13, v10

    new-array v14, v9, [B

    fill-array-data v14, :array_2

    invoke-static {v13, v14}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v5, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v13

    invoke-interface {v8, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/lang/String;

    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v13

    const/4 v14, 0x6

    new-array v14, v14, [B

    fill-array-data v14, :array_3

    new-array v15, v9, [B

    fill-array-data v15, :array_4

    invoke-static {v14, v15}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2864
    add-int/lit8 v11, v11, 0x1

    goto :goto_0

    .line 2868
    .end local v11    # "i":I
    :cond_1
    new-array v7, v7, [B

    const/16 v11, -0x69

    aput-byte v11, v7, v10

    new-array v10, v9, [B

    fill-array-data v10, :array_5

    invoke-static {v7, v10}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2869
    nop

    .line 2861
    .end local v5    # "$this$injectResultClicker_u24lambda_u2451":Ljava/lang/StringBuilder;
    .end local v6    # "$i$a$-buildString-VideoEngine$injectResultClicker$seenJson$1":I
    .end local v8    # "ids":Ljava/util/List;
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    const/16 v5, 0xd

    new-array v5, v5, [B

    fill-array-data v5, :array_6

    new-array v6, v9, [B

    fill-array-data v6, :array_7

    invoke-static {v5, v6}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v5

    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2881
    .local v4, "seenJson":Ljava/lang/String;
    iget-object v5, v0, Lcom/softworks/ytlite/VideoEngine;->jsPrefix:Ljava/lang/String;

    .line 2882
    iget-object v6, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 2885
    iget-object v7, v0, Lcom/softworks/ytlite/VideoEngine;->jsPrefix:Ljava/lang/String;

    .line 2886
    nop

    .line 2887
    nop

    .line 2888
    nop

    .line 2895
    nop

    .line 2941
    iget-object v8, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 2944
    iget-object v9, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 2949
    iget-object v10, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 2993
    iget-object v11, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 2997
    iget-object v12, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 2998
    iget-object v13, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3024
    iget-object v14, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3031
    iget-object v15, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3032
    move-object/from16 v16, v15

    iget-object v15, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3041
    move-object/from16 v17, v15

    iget-object v15, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3042
    move-object/from16 v18, v15

    iget-object v15, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3045
    move-object/from16 v19, v15

    iget-object v15, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3046
    move-object/from16 v20, v15

    iget-object v15, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3060
    move-object/from16 v21, v15

    iget-object v15, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3066
    move-object/from16 v22, v15

    iget-object v15, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3090
    move-object/from16 v23, v15

    iget-object v15, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3098
    move-object/from16 v24, v15

    iget-object v15, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3102
    move-object/from16 v25, v15

    iget-object v15, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3107
    move-object/from16 v26, v15

    iget-object v15, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3128
    move-object/from16 v27, v15

    iget-object v15, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3139
    move-object/from16 v28, v15

    iget-object v15, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3140
    move-object/from16 v29, v15

    iget-object v15, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3161
    move-object/from16 v30, v15

    iget-object v15, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 3162
    move-object/from16 v31, v15

    iget-object v15, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v32, v15

    const-string v15, "\n            (function(){\n                try {\n                    // \u2500\u2500 FIX (Bug 4): per-document clicker sentry \u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\n                    // Two parallel injections (from the Bug-1 double typing /\n                    // double submit) used to spawn two findAndClick loops that\n                    // BOTH found the target and dispatched two nativeTaps\n                    // (logs: \"found target at result #3\" + \"#1\" at 13:17:28,\n                    // two taps at 13:17:31). Only the FIRST clicker on a\n                    // document may act; later ones log + exit immediately.\n                    if (window."

    invoke-virtual {v0, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v5, "resultClickerArmed) {\n                        "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v5, ".log(\'result clicker already armed on this document \u2013 skipping duplicate (Bug 4 fix)\');\n                        return;\n                    }\n                    window."

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v5, "resultClickerArmed = true;\n                    var target = \'"

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v5, "\';\n                    var miss = "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v5, ";\n                    var BROWSE = "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v5, ";\n                    var step = 0;\n                    var found = false;\n                    var clicked = false;\n                    // Fix D: video ids already opened by the browse loop this run.\n                    // The random pool excludes them so no round re-opens the same\n                    // video (log evidence: aM2lx80WJOc / tD8iQ5H7pdM repeated 4\u00d7).\n                    var SEEN_VIDS = "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v5, ";\n                    // Result cap: top 20\u201350 results (scroll \"the whole first\n                    // page\" like a human), then if the target wasn\'t there the\n                    // Kotlin side retries with the NEXT keyword. One search,\n                    // one pass, one click \u2014 no double searches.\n                    var maxResults = 20 + Math.floor(Math.random() * 31);\n\n                    function resultLinks(){\n                        var links = document.querySelectorAll(\'a[href*=\"watch\"]\');\n                        var seen = {};\n                        var out = [];\n                        for (var i=0;i<links.length;i++){\n                            var href = links[i].getAttribute(\'href\')||\'\';\n                            var v = href.split(\'v=\')[1];\n                            if (v) v = v.split(\'&\')[0];\n                            if (v && !seen[v]){ seen[v] = true; out.push(links[i]); }\n                        }\n                        return out;\n                    }\n\n                    // BROWSE mode: the point of this search is NOT to land the\n                    // target \u2014 it\'s to open ONE random long-form video, watch\n                    // 5\u201315 s, and scan ITS related sidebar for the target. So\n                    // pick a random non-shorts result (never a Shorts URL) and\n                    // tap it with the trusted-tap pipeline.\n                    function isVisible(el){\n                        var r = el.getBoundingClientRect();\n                        return r && r.width > 2 && r.height > 2 &&\n                               r.bottom > 0 && r.top < (window.innerHeight || 640) &&\n                               r.right > 0 && r.left < (window.innerWidth || 360);\n                    }\n                    function safeTap(el, cb){\n                        var r = el.getBoundingClientRect();\n                        if (r && r.width > 0 && r.height > 0){\n                            // clamp so the tap never lands outside the viewport\n                            var cx = Math.min(Math.max(r.left + r.width/2, 5), 355);\n                            var cy = Math.min(Math.max(r.top + r.height/2, 5), 635);\n                            // \u2500\u2500 Tip 22/24 (2026-12-13): humanized tap timing.\n                            // durMs widened 60\u2013360 ms (real finger presses vary,\n                            // never one fixed band), and ~10 % of taps are a real\n                            // double-tap (two quick DOWN/UP ~100 ms apart \u2014 mobile\n                            // users double-tap to wake/refresh). ~12 % of taps first\n                            // land 4\u201310 px OFF the tile then settle on it (finger\n                            // settling) \u2014 still trusted, but not a perfect centre-\n                            // pixel hit every time.\n                            var dur = 60 + Math.floor(Math.random()*300);\n                            "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v5, ".nativeTap(cx, cy, dur);\n                            if (Math.random() < 0.12){\n                                setTimeout(function(){\n                                    "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v5, ".nativeTap(cx + (Math.random()*10-5), cy + (Math.random()*10-5), 60 + Math.floor(Math.random()*200));\n                                }, 40 + Math.floor(Math.random()*80));\n                            }\n                            if (Math.random() < 0.10){\n                                setTimeout(function(){\n                                    "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v5, ".nativeTap(cx, cy, 70 + Math.floor(Math.random()*150));\n                                }, 100 + Math.floor(Math.random()*120));\n                            }\n                        } else {\n                            try { el.click(); } catch(e){}\n                        }\n                        if (cb) setTimeout(cb, 300 + Math.floor(Math.random()*300));\n                    }\n                    function browseClickRandom(tries){\n                        tries = tries || 0;\n                        var links = resultLinks();\n                        var pool = [];\n                        for (var i=0;i<links.length;i++){\n                            var h = links[i].getAttribute(\'href\')||\'\';\n                            if (/shorts/.test(h)) continue;\n                            // Browse rounds: the target NEVER comes from search\n                            // results \u2014 it only enters via the related sidebar\n                            // scan. Exclude it so the random pool can\'t pick it\n                            // (that would skip the co-watch signal entirely).\n                            if (h.indexOf(target) >= 0) continue;\n                            // \u2500\u2500 Fix D: same-video-repeat guard \u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\n                            // Each keyword family returns the SAME top results, so\n                            // a visible-first pick kept re-tapping the same #1\n                            // video across rounds (logs: aM2lx80WJOc \u00d74, tD8iQ5H7pdM\n                            // \u00d74). Track every video id already opened this run\n                            // and exclude it from the pool \u2014 no round re-opens the\n                            // same video twice. A pool with only seen videos falls\n                            // through to the search fallback instead of looping.\n                            var v = h.split(\'v=\')[1];\n                            if (v) v = v.split(\'&\')[0];\n                            if (v && SEEN_VIDS[v]) continue;\n                            pool.push(links[i]);\n                        }\n                        // \u2500\u2500 FIX (Fix A): SPA render retry \u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\n                        // The results page\'s tiles can take 3\u20138 s to mount after\n                        // the /results URL arrives (first_paint errors in logcat\n                        // prove it). Checking once at ~3.3 s found ZERO links and\n                        // threw away the round even though the page was fine \u2014\n                        // that was the round 2\u20133 \"no result links\" bug. Now: if\n                        // the page has no result links YET, wait 2\u20133 s and re-scan\n                        // (up to 3 retries). Only a page that STAYS empty after\n                        // the retries is a real miss.\n                        if (!links.length || !pool.length){\n                            if (tries < 3){\n                                "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v5, ".log(\'browse: no result links yet (try \'+(tries+1)+\'/3) \u2013 waiting for SPA render\');\n                                setTimeout(function(){ browseClickRandom(tries + 1); }, 2000 + Math.floor(Math.random()*1000));\n                                return;\n                            }\n                            "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v5, ".log(\'browse: no result links after retries \u2013 round miss\');\n                            "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v5, ".onSearchMissed();\n                            return;\n                        }\n                        // \u2500\u2500 Visible-first pick \u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\n                        // The old code picked ANY result at random and tapped its\n                        // centre. Results below the fold (cy beyond the 360\u00d7640\n                        // viewport) made nativeTap\'s MotionEvent land outside the\n                        // WebView \u2192 silently dropped \u2192 the round hung forever on\n                        // the results page (this was the \"video never plays\" bug).\n                        // Now: prefer an already-visible result; if none is\n                        // visible, scroll the picked one into view first, then\n                        // re-measure + tap.\n                        var visible = [];\n                        for (var i=0;i<pool.length;i++){\n                            if (isVisible(pool[i])) visible.push(pool[i]);\n                        }\n                        var pick = visible.length ? visible[Math.floor(Math.random()*visible.length)]\n                                                  : pool[Math.floor(Math.random()*pool.length)];\n                        // Fix D: mark the picked video as seen the moment the tap\n                        // is decided, so no later round can re-open it. Also\n                        // report it to Kotlin so the set survives new search pages.\n                        try {\n                            var __pv = (pick.getAttribute(\'href\')||\'\').split(\'v=\')[1];\n                            if (__pv) __pv = __pv.split(\'&\')[0];\n                            if (__pv){\n                                SEEN_VIDS[__pv] = true;\n                                "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v5, ".onBrowseVideoSeen(__pv);\n                            }\n                        } catch(e){}\n                        var delay = 1200 + Math.floor(Math.random()*1800);\n                        setTimeout(function(){\n                            if (isVisible(pick)){\n                                safeTap(pick, function(){\n                                    "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v5, v16

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v5, ".log(\'browse: random long video tapped\');\n                                    "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v5, v17

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v5, ".onVideoClicked();\n                                });\n                            } else {\n                                // below the fold \u2192 scroll into view, then tap\n                                try { pick.scrollIntoView({block:\'center\', behavior:\'smooth\'}); }\n                                catch(e){ try { pick.scrollIntoView(true); } catch(e2){} }\n                                setTimeout(function(){\n                                    if (isVisible(pick)){\n                                        safeTap(pick, function(){\n                                            "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v5, v18

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v5, ".log(\'browse: random long video tapped (after scroll)\');\n                                            "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v5, v19

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v5, ".onVideoClicked();\n                                        });\n                                    } else {\n                                        "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v5, v20

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v5, ".log(\'browse: result never became visible \u2013 round miss\');\n                                        "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v5, v21

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v5, ".onSearchMissed();\n                                    }\n                                }, 700 + Math.floor(Math.random()*400));\n                            }\n                        }, delay);\n                    }\n\n                    function findAndClick(){\n                        var links = resultLinks();\n                        for (var i=0;i<links.length;i++){\n                            var href = links[i].getAttribute(\'href\')||\'\';\n                            if (href.indexOf(target) >= 0){\n                                if (clicked) return;\n                                clicked = true;\n                                "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v5, v22

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v5, ".log(\'found target at result #\'+step+\', dwelling 1.5\u20134.5s before click\');\n                                var __clickDelay = 1500 + Math.floor(Math.random()*3000);\n                                setTimeout(function(){\n                                    // \u2500\u2500 #1 trusted tap (Fix D) \u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\n                                    // links[i].click() generates isTrusted=false.\n                                    // Instead: compute the element\'s real on-screen\n                                    // centre and hand it to "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v5, v23

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v5, ".nativeTap\n                                    // which dispatches a REAL MotionEvent through the\n                                    // input pipeline \u2192 trusted + clicks the element.\n                                    // If it moved off-screen between measure and tap,\n                                    // scroll it back into view first \u2014 never tap an\n                                    // element outside the viewport (dispatchTouch\n                                    // silently drops those).\n                                    // \u2500\u2500 FIX (Bug 3): unit mismatch. getBoundingClientRect()\n                                    // returns CSS px, but nativeTap converts to PHYSICAL\n                                    // px (\u00d7density, e.g. 3.0). The old check used a literal\n                                    // `640` \u2014 the PHYSICAL viewport height \u2014 as if it were\n                                    // CSS. On a 3x device the CSS viewport is only ~213 px,\n                                    // so elements down to y=640 CSS (\u22481920 physical px, far\n                                    // offscreen) passed the check and their taps were\n                                    // DROPPED (logs: nativeTap(css=60,655.75 \u2192 px=180,1967.25)\n                                    // \u2192 \"target watch URL never arrived\"). window.innerHeight\n                                    // is the true CSS viewport height \u2014 compare in CSS px.\n                                    var r = links[i].getBoundingClientRect();\n                                    if (r && r.width > 0 && r.height > 0 && r.bottom > 0 && r.top < (window.innerHeight || 640)){\n                                        // \u2500\u2500 Tip 22 (2026-12-13): route the found-\n                                        // target click through safeTap \u2014 humanized\n                                        // duration + occasional double/miss-hit \u2014\n                                        // instead of the raw fixed nativeTap.\n                                        safeTap(links[i], function(){\n                                            "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v5, v24

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v5, ".onVideoClicked();\n                                        });\n                                    } else if (r && r.width > 0 && r.height > 0){\n                                        try { links[i].scrollIntoView({block:\'center\', behavior:\'smooth\'}); } catch(e){ try { links[i].scrollIntoView(true); } catch(e2){} }\n                                        setTimeout(function(){\n                                            var r2 = links[i].getBoundingClientRect();\n                                            if (r2 && r2.width > 0 && r2.height > 0 && r2.bottom > 0 && r2.top < (window.innerHeight || 640)){\n                                                safeTap(links[i], function(){\n                                                    "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v5, v25

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v5, ".onVideoClicked();\n                                                });\n                                            } else {\n                                                links[i].click();\n                                                "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v5, v26

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v5, ".onVideoClicked();\n                                            }\n                                        }, 500 + Math.floor(Math.random()*400));\n                                    } else {\n                                        links[i].click();\n                                        "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v5, v27

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v5, ".onVideoClicked();\n                                    }\n                                }, __clickDelay);\n                                return;\n                            }\n                        }\n                        if (step < maxResults){\n                            step++;\n                            // \u2500\u2500 #5 human scroll (Fix D) \u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\n                            // Old code scrolled with window.scrollBy() \u2014 a NO-OP on\n                            // m.youtube, where the results scroll inside a nested\n                            // container, not the window. Result: the target was\n                            // found in the DOM but stayed below the fold, its tap\n                            // coordinates (y=5000\u201312000px) landed OUTSIDE the 640px\n                            // view, and dispatchTouchEvent silently dropped them \u2192\n                            // \"target watch URL never arrived\" \u2192 3 retries \u2192 cycle\n                            // abandoned \u2192 the engine never played anything.\n                            // Fix: scrollIntoView on the NEXT result tile (scrolls\n                            // whatever container holds it), pause for the layout,\n                            // re-measure, then trusted-tap the tile centre. No\n                            // element is ever tapped off-screen again.\n                            "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v5, v28

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v5, ".log(\'target not visible yet \u2013 scrolling to next result (#\'+step+\'/\'+maxResults+\')\');\n                            var next = links[step] || links[links.length-1];\n                            try { next.scrollIntoView({block:\'center\', behavior:\'smooth\'}); }\n                            catch(e){ try { next.scrollIntoView(true); } catch(e2){} }\n                            setTimeout(findAndClick, 600 + Math.floor(Math.random()*800));\n                        } else {\n                            // \u2500\u2500 NO direct-URL fallback. \u2500\u2500\n                            // Target wasn\'t in the top 20\u201350 of this keyword\'s\n                            // results \u2192 retry the NEXT fresh keyword. No attempt\n                            // cap: search continues until the target is found or\n                            // today\'s keyword pool is exhausted (Fix F).\n                            "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v5, v29

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v5, ".log(\'target not in top \'+maxResults+\' results \u2013 search retry\');\n                            "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v5, v30

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v5, ".onSearchMissed();\n                        }\n                    }\n\n                    // \u2500\u2500 #14 fingerprint fix \u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\n                    // evaluateJavascript always announces an RPC recipient\n                    // even for expression results. A pure expression\n                    // (\"window.scrollY\") returns the value in an RPC envelope,\n                    // which the page can detect. Assignment statements return\n                    // undefined \u2192 no RPC envelope, nothing detectable.\n                    if (BROWSE) {\n                        // Browse round: open ONE random long-form video.\n                        setTimeout(browseClickRandom, 300 + Math.floor(Math.random()*900));\n                    } else {\n                        setTimeout(findAndClick, 300 + Math.floor(Math.random()*900));\n                    }\n                    // \u2500\u2500 #2 Results dwell \u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\u2500\n                    // Once the target is found, pause 1.5\u20134.5 s \"reading the\n                    // snippet\" before clicking \u2014 a human reads before tapping.\n                    // Implemented inside findAndClick (dwell before click).\n                } catch(e){\n                    "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v5, v31

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v5, ".log(\'clicker err \'+e);\n                    "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move-object/from16 v5, v32

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v5, ".onSearchMissed();\n                }\n            })();\n        "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 3165
    invoke-static {v0}, Lkotlin/text/StringsKt;->trimIndent(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 2871
    nop

    .line 3166
    .local v0, "js":Ljava/lang/String;
    move-object/from16 v5, p0

    iget-object v6, v5, Lcom/softworks/ytlite/VideoEngine;->mainHandler:Landroid/os/Handler;

    new-instance v7, Lcom/softworks/ytlite/VideoEngine$$ExternalSyntheticLambda5;

    invoke-direct {v7, v5, v0}, Lcom/softworks/ytlite/VideoEngine$$ExternalSyntheticLambda5;-><init>(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    invoke-direct/range {p0 .. p0}, Lcom/softworks/ytlite/VideoEngine;->jitter()I

    move-result v8

    add-int/lit16 v8, v8, 0x320

    int-to-long v8, v8

    invoke-virtual {v6, v7, v8, v9}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 3167
    return-void

    :array_0
    .array-data 1
        0x37t
        0x55t
        -0xbt
        0x3t
        0x1ft
        -0x32t
        0x41t
        0x4et
    .end array-data

    :array_1
    .array-data 1
        0x49t
        -0x7dt
        0x12t
        0x4dt
        -0x4t
        0x5et
        0x14t
        0x27t
    .end array-data

    :array_2
    .array-data 1
        0x6bt
        0x4et
        -0xat
        -0x5ft
        0x2bt
        -0x1at
        0x68t
        0x1dt
    .end array-data

    :array_3
    .array-data 1
        -0x2bt
        -0x61t
        0x3bt
        0x73t
        -0xft
        0x70t
    .end array-data

    nop

    :array_4
    .array-data 1
        -0x9t
        -0x5bt
        0x4ft
        0x1t
        -0x7ct
        0x15t
        0xct
        -0x72t
    .end array-data

    :array_5
    .array-data 1
        -0x16t
        0x18t
        -0x6bt
        0x60t
        -0xbt
        -0x80t
        0x7ft
        -0x9t
    .end array-data

    :array_6
    .array-data 1
        -0x76t
        -0x2ct
        0xbt
        -0x33t
        0x22t
        -0x32t
        -0x6ct
        0x3ft
        -0x2at
        -0x6bt
        0x76t
        -0x69t
        0x79t
    .end array-data

    nop

    :array_7
    .array-data 1
        -0x2t
        -0x45t
        0x58t
        -0x47t
        0x50t
        -0x59t
        -0x6t
        0x58t
    .end array-data
.end method

.method private static final injectResultClicker$lambda$52(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V
    .locals 3
    .param p0, "this$0"    # Lcom/softworks/ytlite/VideoEngine;
    .param p1, "$js"    # Ljava/lang/String;

    const/4 v0, 0x6

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x3

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v1, v1, [B

    fill-array-data v1, :array_3

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3166
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/VideoEngine;->evaluate(Ljava/lang/String;)V

    return-void

    :array_0
    .array-data 1
        -0x76t
        -0x61t
        0x77t
        -0x14t
        -0x4ct
        0x1ft
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x2t
        -0x9t
        0x1et
        -0x61t
        -0x70t
        0x2ft
        0x5ft
        0xct
    .end array-data

    :array_2
    .array-data 1
        -0x22t
        -0x61t
        -0x3bt
    .end array-data

    :array_3
    .array-data 1
        -0x6t
        -0xbt
        -0x4at
        0x3ct
        -0x67t
        0x4at
        0x27t
        0x2et
    .end array-data
.end method

.method private final isGoodLine(Ljava/lang/String;)Z
    .locals 24
    .param p1, "line"    # Ljava/lang/String;

    .line 2700
    move-object/from16 v0, p1

    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    move-result v1

    const/16 v2, 0x19

    const/4 v3, 0x0

    if-lt v1, v2, :cond_c

    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    move-result v1

    const/16 v2, 0x64

    if-le v1, v2, :cond_0

    goto/16 :goto_3

    .line 2702
    :cond_0
    move-object v1, v0

    check-cast v1, Ljava/lang/CharSequence;

    const/4 v2, 0x4

    new-array v4, v2, [B

    fill-array-data v4, :array_0

    const/16 v5, 0x8

    new-array v6, v5, [B

    fill-array-data v6, :array_1

    invoke-static {v4, v6}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    check-cast v4, Ljava/lang/CharSequence;

    const/4 v6, 0x1

    invoke-static {v1, v4, v6}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v1

    if-eqz v1, :cond_1

    return v3

    .line 2703
    :cond_1
    move-object v1, v0

    check-cast v1, Ljava/lang/CharSequence;

    new-array v4, v2, [B

    fill-array-data v4, :array_2

    new-array v7, v5, [B

    fill-array-data v7, :array_3

    invoke-static {v4, v7}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    check-cast v4, Ljava/lang/CharSequence;

    invoke-static {v1, v4, v6}, Lkotlin/text/StringsKt;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v1

    if-eqz v1, :cond_2

    return v3

    .line 2704
    :cond_2
    move-object v1, v0

    check-cast v1, Ljava/lang/CharSequence;

    const/16 v4, 0x40

    const/4 v7, 0x2

    const/4 v8, 0x0

    invoke-static {v1, v4, v3, v7, v8}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;CZILjava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    return v3

    .line 2707
    :cond_3
    const/16 v1, 0x9

    new-array v4, v1, [B

    fill-array-data v4, :array_4

    new-array v9, v5, [B

    fill-array-data v9, :array_5

    invoke-static {v4, v9}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    const/16 v4, 0xa

    new-array v9, v4, [B

    fill-array-data v9, :array_6

    new-array v11, v5, [B

    fill-array-data v11, :array_7

    invoke-static {v9, v11}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v11

    new-array v9, v4, [B

    fill-array-data v9, :array_8

    new-array v12, v5, [B

    fill-array-data v12, :array_9

    invoke-static {v9, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v12

    const/16 v9, 0xc

    new-array v9, v9, [B

    fill-array-data v9, :array_a

    new-array v13, v5, [B

    fill-array-data v13, :array_b

    invoke-static {v9, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v13

    new-array v9, v1, [B

    fill-array-data v9, :array_c

    new-array v14, v5, [B

    fill-array-data v14, :array_d

    invoke-static {v9, v14}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v14

    .line 2708
    new-array v9, v5, [B

    fill-array-data v9, :array_e

    new-array v15, v5, [B

    fill-array-data v15, :array_f

    invoke-static {v9, v15}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v15

    .line 2707
    nop

    .line 2708
    const/4 v9, 0x7

    new-array v9, v9, [B

    fill-array-data v9, :array_10

    new-array v6, v5, [B

    fill-array-data v6, :array_11

    invoke-static {v9, v6}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v16

    .line 2707
    nop

    .line 2708
    new-array v6, v5, [B

    fill-array-data v6, :array_12

    new-array v9, v5, [B

    fill-array-data v9, :array_13

    invoke-static {v6, v9}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v17

    .line 2707
    nop

    .line 2708
    new-array v6, v5, [B

    fill-array-data v6, :array_14

    new-array v9, v5, [B

    fill-array-data v9, :array_15

    invoke-static {v6, v9}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v18

    .line 2707
    nop

    .line 2708
    new-array v6, v1, [B

    fill-array-data v6, :array_16

    new-array v9, v5, [B

    fill-array-data v9, :array_17

    invoke-static {v6, v9}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v19

    .line 2707
    nop

    .line 2709
    new-array v1, v1, [B

    fill-array-data v1, :array_18

    new-array v6, v5, [B

    fill-array-data v6, :array_19

    invoke-static {v1, v6}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v20

    .line 2707
    nop

    .line 2709
    new-array v1, v4, [B

    fill-array-data v1, :array_1a

    new-array v6, v5, [B

    fill-array-data v6, :array_1b

    invoke-static {v1, v6}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v21

    .line 2707
    nop

    .line 2709
    new-array v1, v4, [B

    fill-array-data v1, :array_1c

    new-array v4, v5, [B

    fill-array-data v4, :array_1d

    invoke-static {v1, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v22

    .line 2707
    nop

    .line 2709
    const/4 v1, 0x6

    new-array v1, v1, [B

    fill-array-data v1, :array_1e

    new-array v4, v5, [B

    fill-array-data v4, :array_1f

    invoke-static {v1, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v23

    filled-new-array/range {v10 .. v23}, [Ljava/lang/String;

    move-result-object v1

    .line 2707
    nop

    .line 2706
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 2711
    .local v1, "promo":Ljava/util/List;
    sget-object v4, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v0, v4}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v4

    const/16 v6, 0x10

    new-array v6, v6, [B

    fill-array-data v6, :array_20

    new-array v9, v5, [B

    fill-array-data v9, :array_21

    invoke-static {v6, v9}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v6

    invoke-static {v4, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2712
    .local v4, "lower":Ljava/lang/String;
    move-object v6, v1

    check-cast v6, Ljava/lang/Iterable;

    .local v6, "$this$any$iv":Ljava/lang/Iterable;
    const/4 v9, 0x0

    .line 3916
    .local v9, "$i$f$any":I
    instance-of v10, v6, Ljava/util/Collection;

    if-eqz v10, :cond_4

    move-object v10, v6

    check-cast v10, Ljava/util/Collection;

    invoke-interface {v10}, Ljava/util/Collection;->isEmpty()Z

    move-result v10

    if-eqz v10, :cond_4

    move v6, v3

    goto :goto_0

    .line 3917
    :cond_4
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v10

    :cond_5
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_6

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    .local v11, "element$iv":Ljava/lang/Object;
    move-object v12, v11

    check-cast v12, Ljava/lang/String;

    .local v12, "it":Ljava/lang/String;
    const/4 v13, 0x0

    .line 2712
    .local v13, "$i$a$-any-VideoEngine$isGoodLine$1":I
    move-object v14, v4

    check-cast v14, Ljava/lang/CharSequence;

    move-object v15, v12

    check-cast v15, Ljava/lang/CharSequence;

    invoke-static {v14, v15, v3, v7, v8}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v12

    .line 3917
    .end local v12    # "it":Ljava/lang/String;
    .end local v13    # "$i$a$-any-VideoEngine$isGoodLine$1":I
    if-eqz v12, :cond_5

    const/4 v6, 0x1

    goto :goto_0

    .line 3918
    .end local v11    # "element$iv":Ljava/lang/Object;
    :cond_6
    move v6, v3

    .line 2712
    .end local v6    # "$this$any$iv":Ljava/lang/Iterable;
    .end local v9    # "$i$f$any":I
    :goto_0
    if-eqz v6, :cond_7

    return v3

    .line 2714
    :cond_7
    move-object v6, v0

    check-cast v6, Ljava/lang/CharSequence;

    new-instance v8, Lkotlin/text/Regex;

    const/4 v9, 0x3

    new-array v9, v9, [B

    fill-array-data v9, :array_22

    new-array v5, v5, [B

    fill-array-data v5, :array_23

    invoke-static {v9, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v5

    invoke-direct {v8, v5}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v6, v3}, Lkotlin/text/Regex;->split(Ljava/lang/CharSequence;I)Ljava/util/List;

    move-result-object v5

    check-cast v5, Ljava/lang/Iterable;

    .local v5, "$this$filter$iv":Ljava/lang/Iterable;
    const/4 v6, 0x0

    .line 3919
    .local v6, "$i$f$filter":I
    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    check-cast v8, Ljava/util/Collection;

    .local v8, "destination$iv$iv":Ljava/util/Collection;
    move-object v9, v5

    .local v9, "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    const/4 v10, 0x0

    .line 3920
    .local v10, "$i$f$filterTo":I
    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v11

    :cond_8
    :goto_1
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_a

    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    .local v12, "element$iv$iv":Ljava/lang/Object;
    move-object v13, v12

    check-cast v13, Ljava/lang/String;

    .local v13, "it":Ljava/lang/String;
    const/4 v14, 0x0

    .line 2714
    .local v14, "$i$a$-filter-VideoEngine$isGoodLine$words$1":I
    invoke-virtual {v13}, Ljava/lang/String;->length()I

    move-result v15

    if-le v15, v7, :cond_9

    const/4 v13, 0x1

    goto :goto_2

    :cond_9
    move v13, v3

    .line 3920
    .end local v13    # "it":Ljava/lang/String;
    .end local v14    # "$i$a$-filter-VideoEngine$isGoodLine$words$1":I
    :goto_2
    if-eqz v13, :cond_8

    invoke-interface {v8, v12}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 3921
    .end local v12    # "element$iv$iv":Ljava/lang/Object;
    :cond_a
    nop

    .end local v8    # "destination$iv$iv":Ljava/util/Collection;
    .end local v9    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    .end local v10    # "$i$f$filterTo":I
    move-object v7, v8

    check-cast v7, Ljava/util/List;

    .line 3919
    nop

    .line 2714
    .end local v5    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v6    # "$i$f$filter":I
    move-object v5, v7

    .line 2715
    .local v5, "words":Ljava/util/List;
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v6

    if-gt v2, v6, :cond_b

    const/16 v2, 0xb

    if-ge v6, v2, :cond_b

    const/4 v3, 0x1

    :cond_b
    return v3

    .line 2700
    .end local v1    # "promo":Ljava/util/List;
    .end local v4    # "lower":Ljava/lang/String;
    .end local v5    # "words":Ljava/util/List;
    :cond_c
    :goto_3
    return v3

    nop

    :array_0
    .array-data 1
        0x1ft
        0x3et
        -0x26t
        0x2et
    .end array-data

    :array_1
    .array-data 1
        0x77t
        0x4at
        -0x52t
        0x5et
        0x64t
        0x64t
        0x4t
        0x19t
    .end array-data

    :array_2
    .array-data 1
        -0x7ct
        -0x26t
        0x4dt
        0x71t
    .end array-data

    :array_3
    .array-data 1
        -0xdt
        -0x53t
        0x3at
        0x5ft
        0x44t
        -0x24t
        -0x5dt
        0x24t
    .end array-data

    :array_4
    .array-data 1
        0x5t
        -0x4dt
        0x58t
        0x2dt
        -0x8t
        0x4et
        0x42t
        -0x29t
        0x13t
    .end array-data

    nop

    :array_5
    .array-data 1
        0x76t
        -0x3at
        0x3at
        0x5et
        -0x65t
        0x3ct
        0x2bt
        -0x4bt
    .end array-data

    :array_6
    .array-data 1
        -0x47t
        -0x5ct
        -0x57t
        0x2t
        0x13t
        -0x4t
        0x0t
        0x18t
        -0x59t
        -0x58t
    .end array-data

    nop

    :array_7
    .array-data 1
        -0x2bt
        -0x33t
        -0x3et
        0x67t
        0x33t
        -0x71t
        0x68t
        0x79t
    .end array-data

    :array_8
    .array-data 1
        -0x20t
        0x4t
        0x2t
        -0x62t
        0x78t
        -0x76t
        0x7et
        0xct
        -0x11t
        0x4t
    .end array-data

    nop

    :array_9
    .array-data 1
        -0x7dt
        0x68t
        0x6bt
        -0x3t
        0x13t
        -0x56t
        0x1ct
        0x69t
    .end array-data

    :array_a
    .array-data 1
        0x42t
        -0x48t
        0x76t
        0x71t
        0x2dt
        -0x67t
        0x1dt
        -0x6ft
        0x58t
        -0x42t
        0x6dt
        0x76t
    .end array-data

    :array_b
    .array-data 1
        0x2ct
        -0x29t
        0x2t
        0x18t
        0x4bt
        -0x10t
        0x7et
        -0x10t
    .end array-data

    :array_c
    .array-data 1
        0x1et
        -0xet
        0x7t
        -0x17t
        0x4dt
        0xet
        -0x6et
        -0x37t
        0x1at
    .end array-data

    nop

    :array_d
    .array-data 1
        0x77t
        -0x64t
        0x74t
        -0x63t
        0x2ct
        0x69t
        -0x20t
        -0x58t
    .end array-data

    :array_e
    .array-data 1
        -0x4t
        -0x5dt
        0x7dt
        0x76t
        -0xft
        -0x2bt
        -0x23t
        0x11t
    .end array-data

    :array_f
    .array-data 1
        -0x66t
        -0x3et
        0x1et
        0x13t
        -0x6dt
        -0x46t
        -0x4et
        0x7at
    .end array-data

    :array_10
    .array-data 1
        -0xbt
        0x47t
        -0x18t
        0x51t
        -0xft
        -0x73t
        -0x4dt
    .end array-data

    :array_11
    .array-data 1
        -0x7ft
        0x30t
        -0x7ft
        0x25t
        -0x7bt
        -0x18t
        -0x3ft
        -0x1t
    .end array-data

    :array_12
    .array-data 1
        -0x38t
        -0x7at
        0x6bt
        -0x65t
        -0x24t
        -0x4ft
        -0x76t
        -0x7bt
    .end array-data

    :array_13
    .array-data 1
        -0x44t
        -0x1dt
        0x7t
        -0x2t
        -0x45t
        -0x3dt
        -0x15t
        -0x18t
    .end array-data

    :array_14
    .array-data 1
        -0x55t
        0x6at
        -0x28t
        0x44t
        0x2ct
        0x41t
        0x45t
        0x66t
    .end array-data

    :array_15
    .array-data 1
        -0x24t
        0x2t
        -0x47t
        0x30t
        0x5ft
        0x20t
        0x35t
        0x16t
    .end array-data

    :array_16
    .array-data 1
        -0x53t
        -0xft
        -0x5dt
        -0x5at
        0x7et
        -0x37t
        -0x30t
        -0x20t
        -0x48t
    .end array-data

    nop

    :array_17
    .array-data 1
        -0x35t
        -0x62t
        -0x31t
        -0x36t
        0x11t
        -0x42t
        -0x10t
        -0x6bt
    .end array-data

    :array_18
    .array-data 1
        0x2ft
        -0x61t
        0x7dt
        -0x7bt
        0x2bt
        0x69t
        -0x42t
        -0x25t
        0x38t
    .end array-data

    nop

    :array_19
    .array-data 1
        0x4ct
        -0x10t
        0xdt
        -0x4t
        0x59t
        0x0t
        -0x27t
        -0x4dt
    .end array-data

    :array_1a
    .array-data 1
        -0x21t
        -0x6at
        -0x4ct
        0x5at
        0x1ft
        0x6dt
        -0x6ct
        0x8t
        -0x22t
        -0x73t
    .end array-data

    nop

    :array_1b
    .array-data 1
        -0x45t
        -0x1t
        -0x39t
        0x39t
        0x73t
        0xct
        -0x3t
        0x65t
    .end array-data

    :array_1c
    .array-data 1
        -0x5at
        -0x3t
        0x72t
        -0x22t
        -0x1et
        0x73t
        0x77t
        -0x4ft
        -0x4dt
        -0x1et
    .end array-data

    nop

    :array_1d
    .array-data 1
        -0x39t
        -0x6ft
        0x1et
        -0x2t
        -0x70t
        0x1at
        0x10t
        -0x27t
    .end array-data

    :array_1e
    .array-data 1
        0x3dt
        0xbt
        -0x65t
        0x5at
        0x41t
        0x73t
    .end array-data

    nop

    :array_1f
    .array-data 1
        0x5et
        0x79t
        -0x2t
        0x3et
        0x28t
        0x7t
        0xct
        0x15t
    .end array-data

    :array_20
    .array-data 1
        0x12t
        -0x8t
        0xbt
        -0x50t
        -0xct
        -0x77t
        -0x4dt
        -0x4ft
        0x7t
        -0x1ct
        0x22t
        -0x9t
        -0x53t
        -0x3et
        -0x11t
        -0x25t
    .end array-data

    :array_21
    .array-data 1
        0x66t
        -0x69t
        0x47t
        -0x21t
        -0x7dt
        -0x14t
        -0x3ft
        -0xet
    .end array-data

    :array_22
    .array-data 1
        0x67t
        -0x20t
        0x50t
    .end array-data

    :array_23
    .array-data 1
        0x3bt
        -0x6dt
        0x7bt
        -0x56t
        0x22t
        -0x44t
        0x1bt
        0x15t
    .end array-data
.end method

.method private final jitter()I
    .locals 1

    .line 1997
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->profile:Lcom/softworks/ytlite/WatchProfile;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/softworks/ytlite/WatchProfile;->getJitter()I

    move-result v0

    goto :goto_0

    :cond_0
    const/16 v0, 0x4b0

    :goto_0
    return v0
.end method

.method private final ladderRetrySearch()V
    .locals 4

    .line 1281
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->running:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 1283
    :cond_0
    iget v0, p0, Lcom/softworks/ytlite/VideoEngine;->searchStage:I

    iget v1, p0, Lcom/softworks/ytlite/VideoEngine;->MAX_SEARCH_STAGE:I

    if-lt v0, v1, :cond_1

    .line 1284
    iget v0, p0, Lcom/softworks/ytlite/VideoEngine;->searchStage:I

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "search-fallback ladder complete (stage "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ") \u2013 direct-link final fallback"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 1285
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->loadTargetWatchDirect()V

    .line 1286
    return-void

    .line 1288
    :cond_1
    iget v0, p0, Lcom/softworks/ytlite/VideoEngine;->searchStage:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/softworks/ytlite/VideoEngine;->searchStage:I

    .line 1289
    iget v0, p0, Lcom/softworks/ytlite/VideoEngine;->searchStage:I

    iget v1, p0, Lcom/softworks/ytlite/VideoEngine;->MAX_SEARCH_STAGE:I

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "search-fallback ladder: advancing to stage "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, "/"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 1296
    iget v0, p0, Lcom/softworks/ytlite/VideoEngine;->searchStage:I

    iget v1, p0, Lcom/softworks/ytlite/VideoEngine;->MAX_SEARCH_STAGE:I

    if-ge v0, v1, :cond_2

    .line 1297
    sget-object v0, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v0, v1}, Lcom/softworks/ytlite/Heartbeat;->resetUsedKeywords(Landroid/content/Context;)V

    .line 1298
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->browseUsedThisSession:Ljava/util/HashSet;

    invoke-virtual {v0}, Ljava/util/HashSet;->clear()V

    .line 1299
    iget v0, p0, Lcom/softworks/ytlite/VideoEngine;->searchStage:I

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "stage "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ": keyword used-set reset \u2013 full pool re-searchable"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 1301
    :cond_2
    iget v0, p0, Lcom/softworks/ytlite/VideoEngine;->searchStage:I

    const/4 v1, 0x3

    const/16 v2, 0x8

    if-ne v0, v1, :cond_3

    .line 1302
    const/16 v0, 0x2a

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    new-array v1, v2, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    goto :goto_0

    .line 1303
    :cond_3
    iget v0, p0, Lcom/softworks/ytlite/VideoEngine;->searchStage:I

    const/4 v1, 0x4

    if-ne v0, v1, :cond_4

    .line 1304
    const/16 v0, 0x26

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v1, v2, [B

    fill-array-data v1, :array_3

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 1307
    :cond_4
    :goto_0
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->clickWatchdogTask:Ljava/lang/Runnable;

    const/4 v1, 0x0

    if-eqz v0, :cond_5

    .line 3875
    .local v0, "it":Ljava/lang/Runnable;
    const/4 v2, 0x0

    .line 1307
    .local v2, "$i$a$-let-VideoEngine$ladderRetrySearch$1":I
    iget-object v3, p0, Lcom/softworks/ytlite/VideoEngine;->mainHandler:Landroid/os/Handler;

    invoke-virtual {v3, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    iput-object v1, p0, Lcom/softworks/ytlite/VideoEngine;->clickWatchdogTask:Ljava/lang/Runnable;

    .line 1308
    .end local v0    # "it":Ljava/lang/Runnable;
    .end local v2    # "$i$a$-let-VideoEngine$ladderRetrySearch$1":I
    :cond_5
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->searchTypeTask:Ljava/lang/Runnable;

    if-eqz v0, :cond_6

    .line 3875
    .restart local v0    # "it":Ljava/lang/Runnable;
    const/4 v2, 0x0

    .line 1308
    .local v2, "$i$a$-let-VideoEngine$ladderRetrySearch$2":I
    iget-object v3, p0, Lcom/softworks/ytlite/VideoEngine;->mainHandler:Landroid/os/Handler;

    invoke-virtual {v3, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    iput-object v1, p0, Lcom/softworks/ytlite/VideoEngine;->searchTypeTask:Ljava/lang/Runnable;

    .line 1309
    .end local v0    # "it":Ljava/lang/Runnable;
    .end local v2    # "$i$a$-let-VideoEngine$ladderRetrySearch$2":I
    :cond_6
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->typedSearchActive:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 1310
    iput-boolean v2, p0, Lcom/softworks/ytlite/VideoEngine;->typedSearchPending:Z

    .line 1311
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->searchGen:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 1312
    iput-object v1, p0, Lcom/softworks/ytlite/VideoEngine;->clickerInjectedUrl:Ljava/lang/String;

    .line 1313
    iput v2, p0, Lcom/softworks/ytlite/VideoEngine;->searchAttempts:I

    .line 1314
    const-string v0, ""

    iput-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->currentKeyword:Ljava/lang/String;

    .line 1316
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->beginEntry()V

    .line 1317
    return-void

    :array_0
    .array-data 1
        -0x54t
        -0x55t
        0x64t
        0x0t
        0x45t
        0x46t
        -0x46t
        0x69t
        -0x1t
        -0x77t
        0x37t
        0x47t
        0x55t
        0x16t
        -0x1bt
        0x3ct
        -0x42t
        -0x45t
        0x28t
        0x13t
        0x49t
        0xbt
        -0x14t
        0x73t
        -0x47t
        -0x4at
        0x69t
        0x13t
        0x45t
        0x14t
        -0x57t
        0x7bt
        -0x4dt
        -0x42t
        0x76t
        0x13t
        0x0t
        0xet
        -0x1at
        0x26t
        -0x53t
        -0xat
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x21t
        -0x21t
        0x5t
        0x67t
        0x20t
        0x66t
        -0x77t
        0x53t
    .end array-data

    :array_2
    .array-data 1
        -0x53t
        -0x6dt
        -0x78t
        0xct
        0x54t
        -0x38t
        0x71t
        -0x73t
        -0x2t
        -0x4ft
        -0x26t
        0x4bt
        0x44t
        -0x68t
        0x29t
        -0x28t
        -0x41t
        -0x7dt
        -0x3ct
        0x1ft
        0x58t
        -0x7bt
        0x20t
        -0x69t
        -0x48t
        -0x72t
        -0x7bt
        0x1ft
        0x54t
        -0x66t
        0x65t
        -0x61t
        -0x56t
        -0x78t
        -0x73t
        0xat
        0x48t
        -0x3ft
    .end array-data

    nop

    :array_3
    .array-data 1
        -0x22t
        -0x19t
        -0x17t
        0x6bt
        0x31t
        -0x18t
        0x45t
        -0x49t
    .end array-data
.end method

.method private final loadSearchFor(Ljava/lang/String;Z)V
    .locals 13
    .param p1, "q"    # Ljava/lang/String;
    .param p2, "miss"    # Z

    .line 1174
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->gateGuard()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 1175
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "searching for line: \""

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "\" miss="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 1176
    const/16 v0, 0xd

    new-array v1, v0, [B

    fill-array-data v1, :array_0

    const/16 v2, 0x8

    new-array v3, v2, [B

    fill-array-data v3, :array_1

    invoke-static {v1, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/softworks/ytlite/VideoEngine;->dumpState(Ljava/lang/String;)V

    .line 1184
    iget-wide v3, p0, Lcom/softworks/ytlite/VideoEngine;->runSeed:J

    invoke-static {v3, v4}, Ljava/lang/Math;->abs(J)J

    move-result-wide v3

    const/16 v1, 0x1770

    int-to-long v5, v1

    rem-long/2addr v3, v5

    const-wide/16 v5, 0x7d0

    add-long/2addr v3, v5

    .line 1185
    .local v3, "homeDwell":J
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "home dwell "

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v5, "ms before typed search"

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 1190
    iget-wide v5, p0, Lcom/softworks/ytlite/VideoEngine;->runSeed:J

    const/4 v1, 0x7

    int-to-long v7, v1

    div-long/2addr v5, v7

    invoke-static {v5, v6}, Ljava/lang/Math;->abs(J)J

    move-result-wide v5

    const/16 v1, 0x64

    int-to-long v7, v1

    rem-long/2addr v5, v7

    const-wide/16 v7, 0x12

    cmp-long v1, v5, v7

    if-gez v1, :cond_1

    if-nez p2, :cond_1

    const/4 v1, 0x1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    .line 1191
    .local v1, "exploreChance":Z
    :goto_0
    if-eqz v1, :cond_2

    .line 1192
    const/16 v5, 0x33

    new-array v5, v5, [B

    fill-array-data v5, :array_2

    new-array v6, v2, [B

    fill-array-data v6, :array_3

    invoke-static {v5, v6}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v5

    invoke-direct {p0, v5}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 1193
    iget-object v5, p0, Lcom/softworks/ytlite/VideoEngine;->mainHandler:Landroid/os/Handler;

    new-instance v6, Lcom/softworks/ytlite/VideoEngine$$ExternalSyntheticLambda12;

    invoke-direct {v6, p0}, Lcom/softworks/ytlite/VideoEngine$$ExternalSyntheticLambda12;-><init>(Lcom/softworks/ytlite/VideoEngine;)V

    .line 1206
    const/4 v7, 0x2

    int-to-long v7, v7

    div-long v7, v3, v7

    .line 1193
    invoke-virtual {v5, v6, v7, v8}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 1208
    :cond_2
    if-eqz v1, :cond_3

    iget-wide v5, p0, Lcom/softworks/ytlite/VideoEngine;->runSeed:J

    int-to-long v7, v0

    div-long/2addr v5, v7

    invoke-static {v5, v6}, Ljava/lang/Math;->abs(J)J

    move-result-wide v5

    const-wide/16 v7, 0xfa0

    rem-long/2addr v5, v7

    const-wide/16 v7, 0x9c4

    add-long/2addr v5, v7

    goto :goto_1

    :cond_3
    const-wide/16 v5, 0x0

    .line 1211
    .local v5, "extraDwell":J
    :goto_1
    sget-object v0, Lcom/softworks/ytlite/VideoEngine;->YT_HOME:Ljava/lang/String;

    .line 1212
    const/16 v7, 0x1c

    new-array v7, v7, [B

    fill-array-data v7, :array_4

    new-array v8, v2, [B

    fill-array-data v8, :array_5

    invoke-static {v7, v8}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v7

    .line 1211
    nop

    .line 1213
    const/16 v8, 0x23

    new-array v8, v8, [B

    fill-array-data v8, :array_6

    new-array v2, v2, [B

    fill-array-data v2, :array_7

    invoke-static {v8, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    filled-new-array {v0, v7, v2}, [Ljava/lang/String;

    move-result-object v0

    .line 1211
    nop

    .line 1210
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    .line 1215
    .local v0, "referrers":Ljava/util/List;
    iget-wide v7, p0, Lcom/softworks/ytlite/VideoEngine;->runSeed:J

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v2

    int-to-long v9, v2

    rem-long/2addr v7, v9

    long-to-int v2, v7

    .line 3875
    nop

    .local v2, "it":I
    const/4 v7, 0x0

    .line 1215
    .local v7, "$i$a$-let-VideoEngine$loadSearchFor$ref$1":I
    if-gez v2, :cond_4

    neg-int v8, v2

    move v2, v8

    .end local v2    # "it":I
    .end local v7    # "$i$a$-let-VideoEngine$loadSearchFor$ref$1":I
    :cond_4
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 1216
    .local v2, "ref":Ljava/lang/String;
    iget-object v7, p0, Lcom/softworks/ytlite/VideoEngine;->webView:Landroid/webkit/WebView;

    if-eqz v7, :cond_5

    .line 1218
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "(function(){ try { Object.defineProperty(document, \'referrer\', { get: function(){ return \'"

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    const-string v9, "\'; }, configurable: true }); } catch(e){} })();"

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    .line 1216
    const/4 v9, 0x0

    invoke-virtual {v7, v8, v9}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    .line 1220
    :cond_5
    iget-object v7, p0, Lcom/softworks/ytlite/VideoEngine;->mainHandler:Landroid/os/Handler;

    new-instance v8, Lcom/softworks/ytlite/VideoEngine$$ExternalSyntheticLambda1;

    invoke-direct {v8, p0}, Lcom/softworks/ytlite/VideoEngine$$ExternalSyntheticLambda1;-><init>(Lcom/softworks/ytlite/VideoEngine;)V

    .line 1223
    nop

    .line 1220
    const-wide/16 v9, 0x96

    invoke-virtual {v7, v8, v9, v10}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 1224
    iget-object v7, p0, Lcom/softworks/ytlite/VideoEngine;->mainHandler:Landroid/os/Handler;

    new-instance v8, Lcom/softworks/ytlite/VideoEngine$$ExternalSyntheticLambda2;

    invoke-direct {v8, p0, p1}, Lcom/softworks/ytlite/VideoEngine$$ExternalSyntheticLambda2;-><init>(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V

    .line 1250
    add-long v9, v3, v5

    const-wide/16 v11, 0x320

    add-long/2addr v9, v11

    .line 1224
    invoke-virtual {v7, v8, v9, v10}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 1256
    if-nez v1, :cond_6

    .line 1257
    iget-object v7, p0, Lcom/softworks/ytlite/VideoEngine;->mainHandler:Landroid/os/Handler;

    new-instance v8, Lcom/softworks/ytlite/VideoEngine$$ExternalSyntheticLambda3;

    invoke-direct {v8, p0}, Lcom/softworks/ytlite/VideoEngine$$ExternalSyntheticLambda3;-><init>(Lcom/softworks/ytlite/VideoEngine;)V

    .line 1270
    const-wide/16 v9, 0x12c

    add-long/2addr v9, v3

    .line 1257
    invoke-virtual {v7, v8, v9, v10}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 1272
    :cond_6
    return-void

    nop

    :array_0
    .array-data 1
        -0x3bt
        -0x7at
        0x4bt
        -0x65t
        -0x6at
        0xft
        0x45t
        -0x59t
        -0x36t
        -0x7ft
        0x6ct
        -0x70t
        -0x49t
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x57t
        -0x17t
        0x2at
        -0x1t
        -0x3bt
        0x6at
        0x24t
        -0x2bt
    .end array-data

    :array_2
    .array-data 1
        0x6at
        -0x9t
        -0x5dt
        0x4et
        0x6at
        0x59t
        0x35t
        -0x46t
        0x3at
        -0x59t
        -0x16t
        0x1dt
        0x66t
        0x4et
        0x2ft
        -0x1t
        0x77t
        -0xat
        -0x4bt
        0x59t
        0x23t
        0x5et
        0x34t
        -0x9t
        0x7ct
        -0x4et
        -0x4bt
        0x45t
        0x73t
        0x5at
        0x34t
        -0x18t
        0x78t
        -0x1at
        -0x47t
        0x52t
        0x6dt
        0x16t
        0x39t
        -0x1t
        0x7ft
        -0x3t
        -0x5et
        0x58t
        0x23t
        0x45t
        0x3et
        -0x5t
        0x6bt
        -0xft
        -0x48t
    .end array-data

    :array_3
    .array-data 1
        0x19t
        -0x6et
        -0x30t
        0x3dt
        0x3t
        0x36t
        0x5bt
        -0x66t
    .end array-data

    :array_4
    .array-data 1
        0x2ct
        -0x47t
        -0x20t
        -0x75t
        -0x10t
        -0x10t
        -0x42t
        0x75t
        0x29t
        -0x1dt
        -0x13t
        -0x6ct
        -0xat
        -0x42t
        -0x1ct
        0x38t
        0x21t
        -0x1dt
        -0x9t
        -0x6ct
        -0x12t
        -0x1bt
        -0x52t
        0x3bt
        0x34t
        -0x43t
        -0x57t
        -0x6at
    .end array-data

    :array_5
    .array-data 1
        0x44t
        -0x33t
        -0x6ct
        -0x5t
        -0x7dt
        -0x36t
        -0x6ft
        0x5at
    .end array-data

    :array_6
    .array-data 1
        0x10t
        -0x1ft
        -0x7dt
        0x35t
        -0x1t
        -0x36t
        0x78t
        -0x79t
        0x15t
        -0x45t
        -0x72t
        0x2at
        -0x7t
        -0x7ct
        0x22t
        -0x36t
        0x1dt
        -0x45t
        -0x6ct
        0x2at
        -0x1ft
        -0x21t
        0x31t
        -0x33t
        0x1dt
        -0xft
        -0x28t
        0x31t
        -0x2t
        -0x6bt
        0x39t
        -0x34t
        0x11t
        -0x5t
        -0x70t
    .end array-data

    :array_7
    .array-data 1
        0x78t
        -0x6bt
        -0x9t
        0x45t
        -0x74t
        -0x10t
        0x57t
        -0x58t
    .end array-data
.end method

.method static synthetic loadSearchFor$default(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;ZILjava/lang/Object;)V
    .locals 0

    .line 1173
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/softworks/ytlite/VideoEngine;->loadSearchFor(Ljava/lang/String;Z)V

    return-void
.end method

.method private static final loadSearchFor$lambda$29(Lcom/softworks/ytlite/VideoEngine;)V
    .locals 3
    .param p0, "this$0"    # Lcom/softworks/ytlite/VideoEngine;

    const/4 v0, 0x6

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1194
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->running:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 1195
    :cond_0
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->webView:Landroid/webkit/WebView;

    if-eqz v0, :cond_1

    .line 1196
    const/16 v2, 0xff

    new-array v2, v2, [B

    fill-array-data v2, :array_2

    new-array v1, v1, [B

    fill-array-data v1, :array_3

    invoke-static {v2, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    .line 1204
    nop

    .line 1195
    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    .line 1206
    :cond_1
    return-void

    nop

    :array_0
    .array-data 1
        -0x70t
        -0x77t
        -0x18t
        -0x43t
        0xet
        0x9t
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x1ct
        -0x1ft
        -0x7ft
        -0x32t
        0x2at
        0x39t
        0x9t
        0x68t
    .end array-data

    :array_2
    .array-data 1
        -0x7et
        -0x33t
        -0x7bt
        0x77t
        -0x2ft
        0x52t
        -0x7dt
        -0x1ct
        -0x3ct
        -0x7dt
        -0x27t
        0x62t
        -0x6et
        0x52t
        -0x68t
        -0xet
        -0x76t
        -0x30t
        -0x30t
        0x6ft
        -0x2dt
        0x54t
        -0x36t
        -0x1bt
        -0x76t
        -0x6at
        -0x30t
        0x2at
        -0x6et
        0xdt
        -0x36t
        -0x3at
        -0x35t
        -0x21t
        -0x68t
        0x37t
        -0x2ct
        0x4at
        -0x7bt
        -0x1ct
        -0x28t
        -0x7dt
        -0x43t
        0x78t
        -0x3at
        0x4et
        -0x3ct
        -0x7t
        -0x35t
        -0x3bt
        -0x6ct
        0x76t
        -0x21t
        0xet
        -0x3dt
        -0x5ft
        -0x67t
        -0x7et
        -0x35t
        0x39t
        -0x3ct
        0x47t
        -0x68t
        -0x55t
        -0x27t
        -0x75t
        -0x33t
        0x39t
        -0x7et
        0x1dt
        -0x36t
        -0x5dt
        -0x34t
        -0x22t
        -0x62t
        0x7at
        -0x3at
        0x4ft
        -0x7bt
        -0x1bt
        -0x76t
        -0x21t
        -0x67t
        0x7at
        -0x27t
        0xet
        -0x3dt
        -0x10t
        -0x76t
        -0x75t
        -0x30t
        0x70t
        -0x2ct
        0x6t
        -0x3et
        -0x8t
        -0x76t
        -0x6bt
        -0x33t
        0x39t
        -0x24t
        0xft
        -0x36t
        -0x7t
        -0x31t
        -0x21t
        -0x7bt
        0x6bt
        -0x24t
        0x1dt
        -0x36t
        -0x8t
        -0x7ft
        -0x80t
        -0x35t
        0x39t
        -0x6et
        0x6t
        -0x63t
        -0x1et
        -0x3ct
        -0x31t
        -0x61t
        0x6et
        -0x64t
        0x55t
        -0x77t
        -0x7t
        -0x3bt
        -0x39t
        -0x64t
        0x5bt
        -0x35t
        0xet
        -0x26t
        -0x59t
        -0x76t
        -0x68t
        -0x40t
        0x29t
        -0x6et
        0xdt
        -0x36t
        -0x3at
        -0x35t
        -0x21t
        -0x68t
        0x37t
        -0x2ct
        0x4at
        -0x7bt
        -0x1ct
        -0x28t
        -0x7dt
        -0x43t
        0x78t
        -0x3at
        0x4et
        -0x3ct
        -0x7t
        -0x35t
        -0x3bt
        -0x6ct
        0x76t
        -0x21t
        0xet
        -0x3dt
        -0x5ft
        -0x62t
        -0x65t
        -0x40t
        0x30t
        -0x65t
        0x1dt
        -0x36t
        -0x55t
        -0x76t
        -0x28t
        -0x6bt
        0x6dt
        -0x1at
        0x4ft
        -0x79t
        -0x12t
        -0x3bt
        -0x22t
        -0x7ct
        0x31t
        -0x3at
        0x4ft
        -0x77t
        -0x20t
        -0x7at
        -0x75t
        -0x3ct
        0x2ct
        -0x7et
        0x6t
        -0x3ft
        -0x55t
        -0x19t
        -0x36t
        -0x7ct
        0x71t
        -0x64t
        0x40t
        -0x7at
        -0x1ct
        -0x3bt
        -0x27t
        -0x28t
        0x54t
        -0x2dt
        0x52t
        -0x7et
        -0x5bt
        -0x28t
        -0x36t
        -0x62t
        0x7dt
        -0x23t
        0x4bt
        -0x3et
        -0x5et
        -0x80t
        -0x62t
        -0x3bt
        0x29t
        -0x65t
        0xft
        -0x2ft
        -0x55t
        -0x29t
        -0x7et
        -0x28t
        0x30t
        -0x77t
        0x6t
        -0x69t
        -0x18t
        -0x35t
        -0x21t
        -0x6dt
        0x71t
        -0x66t
        0x43t
        -0x3dt
        -0x10t
        -0x29t
        -0x75t
        -0x73t
        0x30t
        -0x66t
        0xft
        -0x2ft
    .end array-data

    :array_3
    .array-data 1
        -0x56t
        -0x55t
        -0x10t
        0x19t
        -0x4et
        0x26t
        -0x16t
        -0x75t
    .end array-data
.end method

.method private static final loadSearchFor$lambda$31(Lcom/softworks/ytlite/VideoEngine;)V
    .locals 2
    .param p0, "this$0"    # Lcom/softworks/ytlite/VideoEngine;

    const/4 v0, 0x6

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1221
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->running:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 1222
    :cond_0
    sget-object v0, Lcom/softworks/ytlite/VideoEngine;->YT_HOME:Ljava/lang/String;

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->loadUrl(Ljava/lang/String;)V

    .line 1223
    return-void

    nop

    :array_0
    .array-data 1
        -0x20t
        0x3at
        -0x52t
        0x57t
        0x54t
        -0x74t
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x6ct
        0x52t
        -0x39t
        0x24t
        0x70t
        -0x44t
        -0x79t
        -0x1at
    .end array-data
.end method

.method private static final loadSearchFor$lambda$33(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;)V
    .locals 3
    .param p0, "this$0"    # Lcom/softworks/ytlite/VideoEngine;
    .param p1, "$q"    # Ljava/lang/String;

    const/4 v0, 0x6

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x2

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v1, v1, [B

    fill-array-data v1, :array_3

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1225
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->running:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 1237
    :cond_0
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->searchGen:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 1238
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->searchTypeTask:Ljava/lang/Runnable;

    if-eqz v0, :cond_1

    .line 3875
    .local v0, "it":Ljava/lang/Runnable;
    const/4 v1, 0x0

    .line 1238
    .local v1, "$i$a$-let-VideoEngine$loadSearchFor$3$1":I
    iget-object v2, p0, Lcom/softworks/ytlite/VideoEngine;->mainHandler:Landroid/os/Handler;

    invoke-virtual {v2, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 1239
    .end local v0    # "it":Ljava/lang/Runnable;
    .end local v1    # "$i$a$-let-VideoEngine$loadSearchFor$3$1":I
    :cond_1
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->searchTypeTask:Ljava/lang/Runnable;

    .line 1248
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->searchGen:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "home loaded \u2013 typing search query (gen "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ")"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 1249
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->searchFilterSuffix()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, p1, v0}, Lcom/softworks/ytlite/VideoEngine;->typeSearchQuery(Ljava/lang/String;Ljava/lang/String;)V

    .line 1250
    return-void

    nop

    :array_0
    .array-data 1
        -0x59t
        0x6dt
        -0x4ft
        -0x5at
        -0x2bt
        0x7at
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x2dt
        0x5t
        -0x28t
        -0x2bt
        -0xft
        0x4at
        -0x7t
        -0x55t
    .end array-data

    :array_2
    .array-data 1
        0x7ct
        0x2et
    .end array-data

    nop

    :array_3
    .array-data 1
        0x58t
        0x5ft
        0xat
        0x68t
        -0x59t
        -0x6at
        0x6ct
        0x3dt
    .end array-data
.end method

.method private static final loadSearchFor$lambda$34(Lcom/softworks/ytlite/VideoEngine;)V
    .locals 3
    .param p0, "this$0"    # Lcom/softworks/ytlite/VideoEngine;

    const/4 v0, 0x6

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1258
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->running:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 1259
    :cond_0
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->webView:Landroid/webkit/WebView;

    if-eqz v0, :cond_1

    .line 1260
    const/16 v2, 0xff

    new-array v2, v2, [B

    fill-array-data v2, :array_2

    new-array v1, v1, [B

    fill-array-data v1, :array_3

    invoke-static {v2, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    .line 1268
    nop

    .line 1259
    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    .line 1270
    :cond_1
    return-void

    nop

    :array_0
    .array-data 1
        -0x3dt
        -0x5t
        -0x74t
        -0x40t
        0x1et
        -0x43t
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x49t
        -0x6dt
        -0x1bt
        -0x4dt
        0x3at
        -0x73t
        0x7ct
        -0x5dt
    .end array-data

    :array_2
    .array-data 1
        -0x4ct
        -0x1ft
        -0x23t
        0x2at
        -0x16t
        -0x32t
        0x53t
        0x6dt
        -0xet
        -0x51t
        -0x7ft
        0x3ft
        -0x57t
        -0x32t
        0x48t
        0x7bt
        -0x44t
        -0x4t
        -0x78t
        0x32t
        -0x18t
        -0x38t
        0x1at
        0x6ct
        -0x44t
        -0x46t
        -0x78t
        0x75t
        -0x57t
        -0x6ft
        0x1at
        0x4ft
        -0x3t
        -0xdt
        -0x40t
        0x6at
        -0x11t
        -0x2at
        0x55t
        0x6dt
        -0x12t
        -0x51t
        -0x1bt
        0x25t
        -0x3t
        -0x2et
        0x14t
        0x70t
        -0x3t
        -0x17t
        -0x34t
        0x2bt
        -0x1ct
        -0x6et
        0x13t
        0x28t
        -0x52t
        -0x52t
        -0x6dt
        0x64t
        -0x1t
        -0x25t
        0x48t
        0x22t
        -0x11t
        -0x59t
        -0x6bt
        0x64t
        -0x47t
        -0x7ft
        0x1at
        0x2at
        -0x6t
        -0xet
        -0x3at
        0x27t
        -0x3t
        -0x2dt
        0x55t
        0x6ct
        -0x44t
        -0xdt
        -0x3ft
        0x27t
        -0x1et
        -0x6et
        0x13t
        0x79t
        -0x44t
        -0x59t
        -0x78t
        0x2dt
        -0x11t
        -0x66t
        0x12t
        0x71t
        -0x44t
        -0x47t
        -0x6bt
        0x64t
        -0x19t
        -0x6dt
        0x1at
        0x70t
        -0x7t
        -0xdt
        -0x23t
        0x36t
        -0x19t
        -0x7ft
        0x1at
        0x71t
        -0x49t
        -0x54t
        -0x6dt
        0x64t
        -0x57t
        -0x66t
        0x4dt
        0x6bt
        -0xet
        -0x1dt
        -0x39t
        0x33t
        -0x59t
        -0x37t
        0x59t
        0x70t
        -0xdt
        -0x15t
        -0x3ct
        0x6t
        -0x10t
        -0x6et
        0xat
        0x2et
        -0x44t
        -0x4at
        -0x66t
        0x74t
        -0x57t
        -0x6ft
        0x1at
        0x4ft
        -0x3t
        -0xdt
        -0x40t
        0x6at
        -0x11t
        -0x2at
        0x55t
        0x6dt
        -0x12t
        -0x51t
        -0x1bt
        0x25t
        -0x3t
        -0x2et
        0x14t
        0x70t
        -0x3t
        -0x17t
        -0x34t
        0x2bt
        -0x1ct
        -0x6et
        0x13t
        0x28t
        -0x53t
        -0x41t
        -0x68t
        0x6dt
        -0x60t
        -0x7ft
        0x1at
        0x22t
        -0x44t
        -0xct
        -0x33t
        0x30t
        -0x23t
        -0x2dt
        0x57t
        0x67t
        -0xdt
        -0xet
        -0x24t
        0x6ct
        -0x3t
        -0x2dt
        0x59t
        0x69t
        -0x50t
        -0x59t
        -0x67t
        0x71t
        -0x47t
        -0x66t
        0x11t
        0x22t
        -0x2ft
        -0x1at
        -0x24t
        0x2ct
        -0x59t
        -0x24t
        0x56t
        0x6dt
        -0xdt
        -0xbt
        -0x80t
        0x9t
        -0x18t
        -0x32t
        0x52t
        0x2ct
        -0x12t
        -0x1at
        -0x3at
        0x20t
        -0x1at
        -0x29t
        0x12t
        0x2bt
        -0x4at
        -0x4at
        -0x68t
        0x74t
        -0x60t
        -0x6dt
        0x1t
        0x22t
        -0x1ft
        -0x52t
        -0x80t
        0x6dt
        -0x4et
        -0x66t
        0x47t
        0x61t
        -0x3t
        -0xdt
        -0x35t
        0x2ct
        -0x5ft
        -0x21t
        0x13t
        0x79t
        -0x1ft
        -0x59t
        -0x2bt
        0x6dt
        -0x5ft
        -0x6dt
        0x1t
    .end array-data

    :array_3
    .array-data 1
        -0x64t
        -0x79t
        -0x58t
        0x44t
        -0x77t
        -0x46t
        0x3at
        0x2t
    .end array-data
.end method

.method private final loadTargetQueue()Ljava/util/List;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/softworks/ytlite/TargetStore$Target;",
            ">;"
        }
    .end annotation

    .line 584
    nop

    .line 585
    :try_start_0
    sget-object v0, Lcom/softworks/ytlite/TargetStore;->INSTANCE:Lcom/softworks/ytlite/TargetStore;

    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v0, v1}, Lcom/softworks/ytlite/TargetStore;->freshTargets(Landroid/content/Context;)Ljava/util/List;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 586
    :catchall_0
    move-exception v0

    .local v0, "_":Ljava/lang/Throwable;
    invoke-static {}, Lkotlin/collections/CollectionsKt;->emptyList()Ljava/util/List;

    move-result-object v1

    move-object v0, v1

    .line 584
    .end local v0    # "_":Ljava/lang/Throwable;
    :goto_0
    nop

    .line 590
    .local v0, "all":Ljava/util/List;
    move-object v1, v0

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    const/4 v2, 0x1

    xor-int/2addr v1, v2

    if-eqz v1, :cond_0

    iput-boolean v2, p0, Lcom/softworks/ytlite/VideoEngine;->usedRemoteTargets:Z

    .line 591
    :cond_0
    move-object v1, v0

    check-cast v1, Ljava/lang/Iterable;

    .line 592
    nop

    .local v1, "$this$filter$iv":Ljava/lang/Iterable;
    const/4 v3, 0x0

    .line 3876
    .local v3, "$i$f$filter":I
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    check-cast v4, Ljava/util/Collection;

    .local v4, "destination$iv$iv":Ljava/util/Collection;
    move-object v5, v1

    .local v5, "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    const/4 v6, 0x0

    .line 3877
    .local v6, "$i$f$filterTo":I
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_1
    :goto_1
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_2

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    .local v8, "element$iv$iv":Ljava/lang/Object;
    move-object v9, v8

    check-cast v9, Lcom/softworks/ytlite/TargetStore$Target;

    .local v9, "it":Lcom/softworks/ytlite/TargetStore$Target;
    const/4 v10, 0x0

    .line 592
    .local v10, "$i$a$-filter-VideoEngine$loadTargetQueue$1":I
    invoke-virtual {v9}, Lcom/softworks/ytlite/TargetStore$Target;->getId()Ljava/lang/String;

    move-result-object v11

    check-cast v11, Ljava/lang/CharSequence;

    invoke-static {v11}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v11

    xor-int/2addr v11, v2

    .line 3877
    .end local v9    # "it":Lcom/softworks/ytlite/TargetStore$Target;
    .end local v10    # "$i$a$-filter-VideoEngine$loadTargetQueue$1":I
    if-eqz v11, :cond_1

    invoke-interface {v4, v8}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 3878
    .end local v8    # "element$iv$iv":Ljava/lang/Object;
    :cond_2
    nop

    .end local v4    # "destination$iv$iv":Ljava/util/Collection;
    .end local v5    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    .end local v6    # "$i$f$filterTo":I
    check-cast v4, Ljava/util/List;

    .line 3876
    nop

    .end local v1    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v3    # "$i$f$filter":I
    check-cast v4, Ljava/lang/Iterable;

    .line 594
    const/4 v1, 0x2

    new-array v1, v1, [Lkotlin/jvm/functions/Function1;

    new-instance v3, Lcom/softworks/ytlite/VideoEngine$loadTargetQueue$2;

    invoke-direct {v3, p0}, Lcom/softworks/ytlite/VideoEngine$loadTargetQueue$2;-><init>(Lcom/softworks/ytlite/VideoEngine;)V

    const/4 v5, 0x0

    aput-object v3, v1, v5

    sget-object v3, Lcom/softworks/ytlite/VideoEngine$loadTargetQueue$3;->INSTANCE:Lcom/softworks/ytlite/VideoEngine$loadTargetQueue$3;

    aput-object v3, v1, v2

    invoke-static {v1}, Lkotlin/comparisons/ComparisonsKt;->compareBy([Lkotlin/jvm/functions/Function1;)Ljava/util/Comparator;

    move-result-object v1

    .line 593
    invoke-static {v4, v1}, Lkotlin/collections/CollectionsKt;->sortedWith(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    .line 596
    invoke-static {v1, v2}, Lkotlin/collections/CollectionsKt;->take(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v1

    .line 591
    return-object v1
.end method

.method private final loadTargetWatchDirect()V
    .locals 3

    .line 1168
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->gateGuard()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 1169
    :cond_0
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->targetId()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "entry: loading target watch page directly "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " (search-fallback ladder stage 5)"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 1170
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->targetVideoUrl()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->loadUrl(Ljava/lang/String;)V

    .line 1171
    return-void
.end method

.method private final loadUrl(Ljava/lang/String;)V
    .locals 2
    .param p1, "url"    # Ljava/lang/String;

    .line 1993
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->gateGuard()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 1994
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "loadUrl "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 1995
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->webView:Landroid/webkit/WebView;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    .line 1996
    :cond_1
    return-void
.end method

.method private final log(Ljava/lang/String;)V
    .locals 2
    .param p1, "msg"    # Ljava/lang/String;

    .line 196
    nop

    .line 197
    sget-object v0, Lcom/softworks/ytlite/VideoEngine;->TAG:Ljava/lang/String;

    invoke-static {v0, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 198
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->ts()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " | "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->appendToFile(Ljava/lang/String;)V

    .line 199
    return-void
.end method

.method private final logErr(Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 4
    .param p1, "msg"    # Ljava/lang/String;
    .param p2, "t"    # Ljava/lang/Throwable;

    .line 202
    nop

    .line 203
    sget-object v0, Lcom/softworks/ytlite/VideoEngine;->TAG:Ljava/lang/String;

    invoke-static {v0, p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 204
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->ts()Ljava/lang/String;

    move-result-object v0

    if-eqz p2, :cond_0

    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, " | "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    goto :goto_0

    :cond_0
    const-string v1, ""

    :goto_0
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, " | ERROR | "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->appendToFile(Ljava/lang/String;)V

    .line 205
    return-void
.end method

.method static synthetic logErr$default(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V
    .locals 0

    .line 201
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/softworks/ytlite/VideoEngine;->logErr(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method private final pickSearchLine(Ljava/lang/String;)Ljava/lang/String;
    .locals 19
    .param p1, "desc"    # Ljava/lang/String;

    .line 2591
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    new-instance v2, Ljava/util/Random;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    move-result v5

    int-to-long v5, v5

    xor-long/2addr v3, v5

    invoke-direct {v2, v3, v4}, Ljava/util/Random;-><init>(J)V

    .line 2593
    .local v2, "rng":Ljava/util/Random;
    move-object v3, v1

    check-cast v3, Ljava/lang/CharSequence;

    const-string v4, "\n"

    filled-new-array {v4}, [Ljava/lang/String;

    move-result-object v4

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x6

    const/4 v8, 0x0

    invoke-static/range {v3 .. v8}, Lkotlin/text/StringsKt;->split$default(Ljava/lang/CharSequence;[Ljava/lang/String;ZIILjava/lang/Object;)Ljava/util/List;

    move-result-object v3

    check-cast v3, Ljava/lang/Iterable;

    .local v3, "$this$map$iv":Ljava/lang/Iterable;
    const/4 v4, 0x0

    .line 3879
    .local v4, "$i$f$map":I
    new-instance v5, Ljava/util/ArrayList;

    const/16 v6, 0xa

    invoke-static {v3, v6}, Lkotlin/collections/CollectionsKt;->collectionSizeOrDefault(Ljava/lang/Iterable;I)I

    move-result v7

    invoke-direct {v5, v7}, Ljava/util/ArrayList;-><init>(I)V

    check-cast v5, Ljava/util/Collection;

    .local v5, "destination$iv$iv":Ljava/util/Collection;
    move-object v7, v3

    .local v7, "$this$mapTo$iv$iv":Ljava/lang/Iterable;
    const/4 v8, 0x0

    .line 3880
    .local v8, "$i$f$mapTo":I
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :goto_0
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_0

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    .line 3881
    .local v10, "item$iv$iv":Ljava/lang/Object;
    move-object v11, v10

    check-cast v11, Ljava/lang/String;

    .local v11, "it":Ljava/lang/String;
    const/4 v12, 0x0

    .line 2593
    .local v12, "$i$a$-map-VideoEngine$pickSearchLine$lines$1":I
    move-object v13, v11

    check-cast v13, Ljava/lang/CharSequence;

    invoke-static {v13}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v13

    invoke-virtual {v13}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v13

    .line 3881
    .end local v11    # "it":Ljava/lang/String;
    .end local v12    # "$i$a$-map-VideoEngine$pickSearchLine$lines$1":I
    invoke-interface {v5, v13}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 3882
    .end local v10    # "item$iv$iv":Ljava/lang/Object;
    :cond_0
    nop

    .end local v5    # "destination$iv$iv":Ljava/util/Collection;
    .end local v7    # "$this$mapTo$iv$iv":Ljava/lang/Iterable;
    .end local v8    # "$i$f$mapTo":I
    check-cast v5, Ljava/util/List;

    .line 3879
    nop

    .end local v3    # "$this$map$iv":Ljava/lang/Iterable;
    .end local v4    # "$i$f$map":I
    check-cast v5, Ljava/lang/Iterable;

    .line 2593
    move-object v3, v5

    .local v3, "$this$filter$iv":Ljava/lang/Iterable;
    const/4 v4, 0x0

    .line 3883
    .local v4, "$i$f$filter":I
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    check-cast v5, Ljava/util/Collection;

    .restart local v5    # "destination$iv$iv":Ljava/util/Collection;
    move-object v7, v3

    .local v7, "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    const/4 v8, 0x0

    .line 3884
    .local v8, "$i$f$filterTo":I
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :cond_1
    :goto_1
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    const/4 v11, 0x0

    const/4 v12, 0x1

    if-eqz v10, :cond_3

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    .local v10, "element$iv$iv":Ljava/lang/Object;
    move-object v13, v10

    check-cast v13, Ljava/lang/String;

    .local v13, "it":Ljava/lang/String;
    const/4 v14, 0x0

    .line 2593
    .local v14, "$i$a$-filter-VideoEngine$pickSearchLine$lines$2":I
    move-object v15, v13

    check-cast v15, Ljava/lang/CharSequence;

    invoke-interface {v15}, Ljava/lang/CharSequence;->length()I

    move-result v15

    if-lez v15, :cond_2

    move v11, v12

    .line 3884
    .end local v13    # "it":Ljava/lang/String;
    .end local v14    # "$i$a$-filter-VideoEngine$pickSearchLine$lines$2":I
    :cond_2
    if-eqz v11, :cond_1

    invoke-interface {v5, v10}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 3885
    .end local v10    # "element$iv$iv":Ljava/lang/Object;
    :cond_3
    nop

    .end local v5    # "destination$iv$iv":Ljava/util/Collection;
    .end local v7    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    .end local v8    # "$i$f$filterTo":I
    check-cast v5, Ljava/util/List;

    .line 3883
    nop

    .line 2593
    .end local v3    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v4    # "$i$f$filter":I
    move-object v3, v5

    .line 2597
    .local v3, "lines":Ljava/util/List;
    invoke-direct {v0, v3}, Lcom/softworks/ytlite/VideoEngine;->extractKeywordSection(Ljava/util/List;)Ljava/util/List;

    move-result-object v4

    .line 2598
    .local v4, "keywordSectionLines":Ljava/util/List;
    move-object v5, v4

    check-cast v5, Ljava/util/Collection;

    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    move-result v5

    xor-int/2addr v5, v12

    const-string v7, "\""

    if-eqz v5, :cond_4

    .line 2599
    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v5

    invoke-virtual {v2, v5}, Ljava/util/Random;->nextInt(I)I

    move-result v5

    invoke-interface {v4, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    .line 2600
    .local v5, "pick":Ljava/lang/String;
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "search line source=keyword_section: \""

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-direct {v0, v6}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 2601
    return-object v5

    .line 2605
    .end local v5    # "pick":Ljava/lang/String;
    :cond_4
    move-object v5, v3

    check-cast v5, Ljava/lang/Iterable;

    .local v5, "$this$filter$iv":Ljava/lang/Iterable;
    const/4 v8, 0x0

    .line 3886
    .local v8, "$i$f$filter":I
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    check-cast v9, Ljava/util/Collection;

    .local v9, "destination$iv$iv":Ljava/util/Collection;
    move-object v10, v5

    .local v10, "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    const/4 v13, 0x0

    .line 3887
    .local v13, "$i$f$filterTo":I
    invoke-interface {v10}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v14

    :goto_2
    invoke-interface {v14}, Ljava/util/Iterator;->hasNext()Z

    move-result v15

    if-eqz v15, :cond_6

    invoke-interface {v14}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    .local v15, "element$iv$iv":Ljava/lang/Object;
    move-object v6, v15

    check-cast v6, Ljava/lang/String;

    .local v6, "it":Ljava/lang/String;
    const/16 v17, 0x0

    .line 2605
    .local v17, "$i$a$-filter-VideoEngine$pickSearchLine$byNewline$1":I
    invoke-direct {v0, v6}, Lcom/softworks/ytlite/VideoEngine;->isGoodLine(Ljava/lang/String;)Z

    move-result v6

    .line 3887
    .end local v6    # "it":Ljava/lang/String;
    .end local v17    # "$i$a$-filter-VideoEngine$pickSearchLine$byNewline$1":I
    if-eqz v6, :cond_5

    invoke-interface {v9, v15}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_5
    const/16 v6, 0xa

    goto :goto_2

    .line 3888
    .end local v15    # "element$iv$iv":Ljava/lang/Object;
    :cond_6
    nop

    .end local v9    # "destination$iv$iv":Ljava/util/Collection;
    .end local v10    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    .end local v13    # "$i$f$filterTo":I
    move-object v6, v9

    check-cast v6, Ljava/util/List;

    .line 3886
    nop

    .line 2605
    .end local v5    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v8    # "$i$f$filter":I
    move-object v5, v6

    .line 2606
    .local v5, "byNewline":Ljava/util/List;
    move-object v6, v5

    check-cast v6, Ljava/util/Collection;

    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    move-result v6

    xor-int/2addr v6, v12

    if-eqz v6, :cond_7

    .line 2607
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v6

    invoke-virtual {v2, v6}, Ljava/util/Random;->nextInt(I)I

    move-result v6

    invoke-interface {v5, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    .line 2608
    .local v6, "pick":Ljava/lang/String;
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "search line source=newline: \""

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-direct {v0, v7}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 2609
    return-object v6

    .line 2613
    .end local v6    # "pick":Ljava/lang/String;
    :cond_7
    move-object v6, v1

    check-cast v6, Ljava/lang/CharSequence;

    new-instance v8, Lkotlin/text/Regex;

    const/4 v9, 0x6

    new-array v9, v9, [B

    fill-array-data v9, :array_0

    const/16 v10, 0x8

    new-array v13, v10, [B

    fill-array-data v13, :array_1

    invoke-static {v9, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v9

    invoke-direct {v8, v9}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v6, v11}, Lkotlin/text/Regex;->split(Ljava/lang/CharSequence;I)Ljava/util/List;

    move-result-object v6

    check-cast v6, Ljava/lang/Iterable;

    .line 2614
    nop

    .local v6, "$this$map$iv":Ljava/lang/Iterable;
    const/4 v8, 0x0

    .line 3889
    .local v8, "$i$f$map":I
    new-instance v9, Ljava/util/ArrayList;

    const/16 v11, 0xa

    invoke-static {v6, v11}, Lkotlin/collections/CollectionsKt;->collectionSizeOrDefault(Ljava/lang/Iterable;I)I

    move-result v11

    invoke-direct {v9, v11}, Ljava/util/ArrayList;-><init>(I)V

    check-cast v9, Ljava/util/Collection;

    .restart local v9    # "destination$iv$iv":Ljava/util/Collection;
    move-object v11, v6

    .local v11, "$this$mapTo$iv$iv":Ljava/lang/Iterable;
    const/4 v13, 0x0

    .line 3890
    .local v13, "$i$f$mapTo":I
    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v14

    :goto_3
    invoke-interface {v14}, Ljava/util/Iterator;->hasNext()Z

    move-result v15

    if-eqz v15, :cond_8

    invoke-interface {v14}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    .line 3891
    .local v15, "item$iv$iv":Ljava/lang/Object;
    move-object/from16 v16, v15

    check-cast v16, Ljava/lang/String;

    .local v16, "it":Ljava/lang/String;
    const/16 v17, 0x0

    .line 2614
    .local v17, "$i$a$-map-VideoEngine$pickSearchLine$bySentence$1":I
    move-object/from16 v18, v16

    check-cast v18, Ljava/lang/CharSequence;

    invoke-static/range {v18 .. v18}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v18

    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v10

    .line 3891
    .end local v16    # "it":Ljava/lang/String;
    .end local v17    # "$i$a$-map-VideoEngine$pickSearchLine$bySentence$1":I
    invoke-interface {v9, v10}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    const/16 v10, 0x8

    goto :goto_3

    .line 3892
    .end local v15    # "item$iv$iv":Ljava/lang/Object;
    :cond_8
    nop

    .end local v9    # "destination$iv$iv":Ljava/util/Collection;
    .end local v11    # "$this$mapTo$iv$iv":Ljava/lang/Iterable;
    .end local v13    # "$i$f$mapTo":I
    check-cast v9, Ljava/util/List;

    .line 3889
    nop

    .end local v6    # "$this$map$iv":Ljava/lang/Iterable;
    .end local v8    # "$i$f$map":I
    check-cast v9, Ljava/lang/Iterable;

    .line 2615
    move-object v6, v9

    .local v6, "$this$filter$iv":Ljava/lang/Iterable;
    const/4 v8, 0x0

    .line 3893
    .local v8, "$i$f$filter":I
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    check-cast v9, Ljava/util/Collection;

    .restart local v9    # "destination$iv$iv":Ljava/util/Collection;
    move-object v10, v6

    .restart local v10    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    const/4 v11, 0x0

    .line 3894
    .local v11, "$i$f$filterTo":I
    invoke-interface {v10}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v13

    :cond_9
    :goto_4
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_a

    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    .local v14, "element$iv$iv":Ljava/lang/Object;
    move-object v15, v14

    check-cast v15, Ljava/lang/String;

    .local v15, "it":Ljava/lang/String;
    const/16 v16, 0x0

    .line 2615
    .local v16, "$i$a$-filter-VideoEngine$pickSearchLine$bySentence$2":I
    invoke-direct {v0, v15}, Lcom/softworks/ytlite/VideoEngine;->isGoodLine(Ljava/lang/String;)Z

    move-result v15

    .line 3894
    .end local v15    # "it":Ljava/lang/String;
    .end local v16    # "$i$a$-filter-VideoEngine$pickSearchLine$bySentence$2":I
    if-eqz v15, :cond_9

    invoke-interface {v9, v14}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_4

    .line 3895
    .end local v14    # "element$iv$iv":Ljava/lang/Object;
    :cond_a
    nop

    .end local v9    # "destination$iv$iv":Ljava/util/Collection;
    .end local v10    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    .end local v11    # "$i$f$filterTo":I
    check-cast v9, Ljava/util/List;

    .line 3893
    nop

    .line 2615
    .end local v6    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v8    # "$i$f$filter":I
    nop

    .line 2613
    move-object v6, v9

    .line 2616
    .local v6, "bySentence":Ljava/util/List;
    move-object v8, v6

    check-cast v8, Ljava/util/Collection;

    invoke-interface {v8}, Ljava/util/Collection;->isEmpty()Z

    move-result v8

    xor-int/2addr v8, v12

    if-eqz v8, :cond_b

    .line 2617
    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v8

    invoke-virtual {v2, v8}, Ljava/util/Random;->nextInt(I)I

    move-result v8

    invoke-interface {v6, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    .line 2618
    .local v8, "pick":Ljava/lang/String;
    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    const-string v10, "search line source=sentence: \""

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v9

    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v9

    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-direct {v0, v7}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 2619
    return-object v8

    .line 2623
    .end local v8    # "pick":Ljava/lang/String;
    :cond_b
    const/16 v8, 0x50

    invoke-static {v1, v8}, Lkotlin/text/StringsKt;->take(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v8

    check-cast v8, Ljava/lang/CharSequence;

    invoke-static {v8}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v8

    .line 2624
    .local v8, "chunk":Ljava/lang/String;
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v9

    const/16 v10, 0x19

    if-lt v9, v10, :cond_c

    .line 2625
    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    const-string v10, "search line source=chunk: \""

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v9

    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v9

    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-direct {v0, v7}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 2626
    return-object v8

    .line 2629
    :cond_c
    const/16 v7, 0x1e

    new-array v7, v7, [B

    fill-array-data v7, :array_2

    const/16 v9, 0x8

    new-array v9, v9, [B

    fill-array-data v9, :array_3

    invoke-static {v7, v9}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v7

    invoke-direct {v0, v7}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 2630
    invoke-direct/range {p0 .. p0}, Lcom/softworks/ytlite/VideoEngine;->targetId()Ljava/lang/String;

    move-result-object v7

    return-object v7

    nop

    :array_0
    .array-data 1
        -0x4dt
        0x65t
        0x2dt
        0x7t
        0x36t
        -0x38t
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x18t
        0x4bt
        0xct
        0x38t
        0x6bt
        -0x1dt
        -0x45t
        0x5t
    .end array-data

    :array_2
    .array-data 1
        -0x62t
        -0x8t
        0x73t
        0x45t
        -0x2t
        -0x41t
        -0x60t
        -0x3bt
        -0x7ct
        -0xdt
        0x77t
        0x17t
        -0x12t
        -0x48t
        -0xbt
        -0x25t
        -0x72t
        -0x8t
        0x2ft
        0x51t
        -0x4t
        -0x45t
        -0x14t
        -0x35t
        -0x74t
        -0x2t
        0x79t
        0x17t
        -0xct
        -0x4dt
    .end array-data

    nop

    :array_3
    .array-data 1
        -0x13t
        -0x63t
        0x12t
        0x37t
        -0x63t
        -0x29t
        -0x80t
        -0x57t
    .end array-data
.end method

.method private final playbackAlpha()F
    .locals 4

    .line 826
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->currentSoundOn()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 827
    const/high16 v0, 0x3f800000    # 1.0f

    goto :goto_0

    .line 829
    :cond_0
    nop

    .line 830
    invoke-static {}, Ljava/lang/Math;->random()D

    move-result-wide v0

    const v2, 0x3b83126e    # 0.0039999997f

    float-to-double v2, v2

    mul-double/2addr v0, v2

    double-to-float v0, v0

    .line 829
    const v1, 0x3b03126f    # 0.002f

    add-float/2addr v0, v1

    .line 831
    :goto_0
    return v0
.end method

.method private final playbackVolumeJs()Ljava/lang/String;
    .locals 7

    .line 838
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->currentSoundOn()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 839
    nop

    .line 840
    invoke-static {}, Ljava/lang/Math;->random()D

    move-result-wide v0

    const-wide/high16 v2, 0x3fe0000000000000L    # 0.5

    mul-double/2addr v0, v2

    .line 839
    const-wide v2, 0x3fd999999999999aL    # 0.4

    add-double/2addr v0, v2

    goto :goto_0

    .line 842
    :cond_0
    nop

    .line 843
    invoke-static {}, Ljava/lang/Math;->random()D

    move-result-wide v0

    const-wide v2, 0x3f689374bc6a7efaL    # 0.003

    mul-double/2addr v0, v2

    .line 842
    const-wide v2, 0x3f50624dd2f1a9fcL    # 0.001

    add-double/2addr v0, v2

    .line 838
    :goto_0
    nop

    .line 845
    .local v0, "v":D
    const/4 v2, 0x4

    new-array v2, v2, [B

    fill-array-data v2, :array_0

    const/16 v3, 0x8

    new-array v4, v3, [B

    fill-array-data v4, :array_1

    invoke-static {v2, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    sget-object v4, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v5

    filled-new-array {v5}, [Ljava/lang/Object;

    move-result-object v5

    const/4 v6, 0x1

    invoke-static {v5, v6}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v5

    invoke-static {v4, v2, v5}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    const/16 v4, 0xb

    new-array v4, v4, [B

    fill-array-data v4, :array_2

    new-array v3, v3, [B

    fill-array-data v3, :array_3

    invoke-static {v4, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v2

    nop

    :array_0
    .array-data 1
        -0x5et
        0x3at
        0x28t
        -0x53t
    .end array-data

    :array_1
    .array-data 1
        -0x79t
        0x14t
        0x1ct
        -0x35t
        -0x37t
        0x3ft
        0x16t
        -0x3ft
    .end array-data

    :array_2
    .array-data 1
        0x71t
        -0x7bt
        0x33t
        0x2bt
        -0x40t
        -0x41t
        0x1bt
        -0x80t
        0x39t
        -0x3ct
        0x68t
    .end array-data

    :array_3
    .array-data 1
        0x17t
        -0x16t
        0x41t
        0x46t
        -0x5ft
        -0x35t
        0x33t
        -0x52t
    .end array-data
.end method

.method private final postTargetNextRound()V
    .locals 11

    .line 974
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->running:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-eqz v0, :cond_5

    iget-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->postTargetMode:Z

    if-nez v0, :cond_0

    goto/16 :goto_1

    .line 982
    :cond_0
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->browseWatchTask:Ljava/lang/Runnable;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    .line 3875
    .local v0, "it":Ljava/lang/Runnable;
    const/4 v2, 0x0

    .line 982
    .local v2, "$i$a$-let-VideoEngine$postTargetNextRound$1":I
    iget-object v3, p0, Lcom/softworks/ytlite/VideoEngine;->mainHandler:Landroid/os/Handler;

    invoke-virtual {v3, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    iput-object v1, p0, Lcom/softworks/ytlite/VideoEngine;->browseWatchTask:Ljava/lang/Runnable;

    .line 983
    .end local v0    # "it":Ljava/lang/Runnable;
    .end local v2    # "$i$a$-let-VideoEngine$postTargetNextRound$1":I
    :cond_1
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->clickWatchdogTask:Ljava/lang/Runnable;

    if-eqz v0, :cond_2

    .line 3875
    .restart local v0    # "it":Ljava/lang/Runnable;
    const/4 v2, 0x0

    .line 983
    .local v2, "$i$a$-let-VideoEngine$postTargetNextRound$2":I
    iget-object v3, p0, Lcom/softworks/ytlite/VideoEngine;->mainHandler:Landroid/os/Handler;

    invoke-virtual {v3, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    iput-object v1, p0, Lcom/softworks/ytlite/VideoEngine;->clickWatchdogTask:Ljava/lang/Runnable;

    .line 984
    .end local v0    # "it":Ljava/lang/Runnable;
    .end local v2    # "$i$a$-let-VideoEngine$postTargetNextRound$2":I
    :cond_2
    iget v0, p0, Lcom/softworks/ytlite/VideoEngine;->postTargetRound:I

    const/4 v1, 0x1

    add-int/2addr v0, v1

    iput v0, p0, Lcom/softworks/ytlite/VideoEngine;->postTargetRound:I

    .line 985
    iget v0, p0, Lcom/softworks/ytlite/VideoEngine;->postTargetRound:I

    iget v2, p0, Lcom/softworks/ytlite/VideoEngine;->postTargetTotal:I

    const/4 v3, 0x0

    if-le v0, v2, :cond_3

    .line 986
    iget v0, p0, Lcom/softworks/ytlite/VideoEngine;->postTargetTotal:I

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "post-target tail done ("

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, " videos) \u2013 stopping"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 987
    iput-boolean v3, p0, Lcom/softworks/ytlite/VideoEngine;->postTargetMode:Z

    .line 988
    invoke-direct {p0, v1}, Lcom/softworks/ytlite/VideoEngine;->finishCycle(Z)V

    .line 989
    return-void

    .line 997
    :cond_3
    sget-object v4, Lcom/softworks/ytlite/SearchKeywords;->INSTANCE:Lcom/softworks/ytlite/SearchKeywords;

    .line 998
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->currentTargetKeywords()Ljava/util/List;

    move-result-object v5

    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->buildDeviceSeed()J

    move-result-wide v6

    .line 999
    sget-object v0, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    iget-object v2, p0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v0, v2}, Lcom/softworks/ytlite/Heartbeat;->keywordIndex(Landroid/content/Context;)I

    move-result v8

    sget-object v0, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    iget-object v2, p0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v0, v2}, Lcom/softworks/ytlite/Heartbeat;->usedKeywords(Landroid/content/Context;)Ljava/util/Set;

    move-result-object v9

    iget-object v10, p0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    .line 997
    invoke-virtual/range {v4 .. v10}, Lcom/softworks/ytlite/SearchKeywords;->nextTargetKeyword(Ljava/util/List;JILjava/util/Set;Landroid/content/Context;)Lkotlin/Pair;

    move-result-object v0

    .line 1000
    .local v0, "kw":Lkotlin/Pair;
    invoke-virtual {v0}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/CharSequence;

    invoke-static {v2}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v2

    xor-int/2addr v2, v1

    if-eqz v2, :cond_4

    .line 1001
    sget-object v2, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    iget-object v4, p0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v2, v4}, Lcom/softworks/ytlite/Heartbeat;->advanceKeywordIndex(Landroid/content/Context;)V

    .line 1002
    invoke-virtual {v0}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    iput-object v2, p0, Lcom/softworks/ytlite/VideoEngine;->currentKeyword:Ljava/lang/String;

    .line 1003
    iget v2, p0, Lcom/softworks/ytlite/VideoEngine;->postTargetRound:I

    iget v4, p0, Lcom/softworks/ytlite/VideoEngine;->postTargetTotal:I

    invoke-virtual {v0}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v5

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "post-target round "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v6, "/"

    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v4, ": searching \""

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v4, "\""

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {p0, v2}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 1005
    iput-boolean v1, p0, Lcom/softworks/ytlite/VideoEngine;->browseMode:Z

    .line 1006
    iput-boolean v3, p0, Lcom/softworks/ytlite/VideoEngine;->expectBrowseWatch:Z

    .line 1007
    invoke-virtual {v0}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-direct {p0, v1, v3}, Lcom/softworks/ytlite/VideoEngine;->loadSearchFor(Ljava/lang/String;Z)V

    goto :goto_0

    .line 1009
    :cond_4
    const/16 v2, 0x24

    new-array v2, v2, [B

    fill-array-data v2, :array_0

    const/16 v4, 0x8

    new-array v4, v4, [B

    fill-array-data v4, :array_1

    invoke-static {v2, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-direct {p0, v2}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 1010
    iput-boolean v3, p0, Lcom/softworks/ytlite/VideoEngine;->postTargetMode:Z

    .line 1011
    invoke-direct {p0, v1}, Lcom/softworks/ytlite/VideoEngine;->finishCycle(Z)V

    .line 1013
    :goto_0
    return-void

    .line 974
    .end local v0    # "kw":Lkotlin/Pair;
    :cond_5
    :goto_1
    return-void

    :array_0
    .array-data 1
        0x33t
        -0x2t
        0x2t
        -0x72t
        0x10t
        0x35t
        -0x53t
        0x3ct
        0x24t
        -0xct
        0x5t
        -0x40t
        0x1dt
        0x2ft
        -0x5dt
        0x6et
        0x21t
        -0x5et
        0x51t
        -0x6at
        0x58t
        0x27t
        -0x48t
        0x6et
        -0x5ft
        0x11t
        -0x1et
        -0x26t
        0x4et
        0x35t
        -0x5dt
        0x3et
        0x33t
        -0x8t
        0x1ft
        -0x63t
    .end array-data

    :array_1
    .array-data 1
        0x43t
        -0x6ft
        0x71t
        -0x6t
        0x3dt
        0x41t
        -0x34t
        0x4et
    .end array-data
.end method

.method private final resolveLogFile()Ljava/io/File;
    .locals 6

    .line 235
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    sget-object v1, Landroid/os/Environment;->DIRECTORY_DOWNLOADS:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    move-result-object v0

    .line 236
    .local v0, "ext":Ljava/io/File;
    const/16 v1, 0x8

    const/16 v2, 0x9

    if-eqz v0, :cond_0

    :try_start_0
    invoke-virtual {v0}, Ljava/io/File;->mkdirs()Z

    new-instance v3, Ljava/io/File;

    new-array v4, v2, [B

    fill-array-data v4, :array_0

    new-array v5, v1, [B

    fill-array-data v5, :array_1

    invoke-static {v4, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v3, v0, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v3

    :catch_0
    move-exception v3

    .line 237
    :cond_0
    new-instance v3, Ljava/io/File;

    iget-object v4, p0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v4}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    move-result-object v4

    new-array v2, v2, [B

    fill-array-data v2, :array_2

    new-array v1, v1, [B

    fill-array-data v1, :array_3

    invoke-static {v2, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v3, v4, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    return-object v3

    :array_0
    .array-data 1
        0x51t
        0x47t
        0x36t
        0x48t
        -0x50t
        -0x4at
        0x15t
        0xbt
        0x56t
    .end array-data

    nop

    :array_1
    .array-data 1
        0x25t
        0x22t
        0x45t
        0x3ct
        -0x62t
        -0x26t
        0x7at
        0x6ct
    .end array-data

    :array_2
    .array-data 1
        -0x74t
        -0x9t
        0x31t
        -0x1bt
        0x30t
        -0x36t
        -0x5et
        -0x48t
        -0x75t
    .end array-data

    nop

    :array_3
    .array-data 1
        -0x8t
        -0x6et
        0x42t
        -0x6ft
        0x1et
        -0x5at
        -0x33t
        -0x21t
    .end array-data
.end method

.method private final scanRelatedForTarget()V
    .locals 9

    .line 1083
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->running:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-eqz v0, :cond_2

    iget-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->browseMode:Z

    if-nez v0, :cond_0

    goto/16 :goto_0

    .line 1084
    :cond_0
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->targetId()Ljava/lang/String;

    move-result-object v0

    .line 1085
    .local v0, "target":Ljava/lang/String;
    iget v1, p0, Lcom/softworks/ytlite/VideoEngine;->browseRound:I

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "browse round "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, ": scanning related sidebar for "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 1089
    nop

    .line 1101
    iget-object v1, p0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 1129
    iget-object v2, p0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 1132
    iget-object v3, p0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 1150
    iget-object v4, p0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 1158
    iget-object v5, p0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 1160
    iget-object v6, p0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "\n            (function(){\n                try {\n                    var target = \'"

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    const-string v8, "\';\n                    var links = document.querySelectorAll(\'a[href*=\"watch\"]\');\n                    for (var i=0;i<links.length;i++){\n                        var href = links[i].getAttribute(\'href\')||\'\';\n                        if (href.indexOf(target) >= 0){\n                            // human dwell: \"reading\" the related tile before tapping.\n                            // The dwell can stretch past the 5\u201315 s short-watch\n                            // timer (e.g. 5 s watch \u2192 scan at 2.5 s \u2192 dwell 1.2\u20133 s\n                            // \u2192 tap at 3.7\u20135.5 s). Announce the find IMMEDIATELY so\n                            // Kotlin cancels the short-watch timer, then dwell and\n                            // tap inside a later setTimeout. Timer must not fire\n                            // browseNextRound() while the tap is still pending.\n                            "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v7, ".onRelatedTargetFound();\n                            var el = links[i];\n                            var delay = 1200 + Math.floor(Math.random()*1800);\n                            // \u2500\u2500 FIX (browse target play): related tiles sit BELOW\n                            // the fold on m.youtube (player + title + channel first),\n                            // so their CSS y is past window.innerHeight. The OLD code\n                            // tapped them anyway (only width/height > 0 checked) \u2192\n                            // nativeTap\'s MotionEvent landed outside the WebView \u2192\n                            // silently dropped \u2192 navigation never happened \u2192 the\n                            // 10s watchdog resumed the loop and the target played\n                            // only 5\u20138 s (the round\'s random video, not the target).\n                            // Now: same trusted pipeline as findAndClick \u2014 check\n                            // visibility in CSS px against window.innerHeight; if\n                            // off-screen, scrollIntoView + re-measure + tap; only if\n                            // it STILL can\'t be made visible, fall back to click().\n                            function isVisible(e){\n                                var r = e.getBoundingClientRect();\n                                return r && r.width > 2 && r.height > 2 &&\n                                       r.bottom > 0 && r.top < (window.innerHeight || 640) &&\n                                       r.right > 0 && r.left < (window.innerWidth || 360);\n                            }\n                            function tapTarget(e){\n                                var r = e.getBoundingClientRect();\n                                if (r && r.width > 0 && r.height > 0){\n                                    var cx = r.left + r.width/2;\n                                    var cy = r.top + r.height/2;\n                                    // \u2500\u2500 Tip 22/24 (2026-12-13): wider dur band\n                                    // + occasional settle second-tap, same as safeTap.\n                                    "

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, ".nativeTap(cx, cy, 60 + Math.floor(Math.random()*300));\n                                    if (Math.random() < 0.10){\n                                        setTimeout(function(){\n                                            "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, ".nativeTap(cx, cy, 70 + Math.floor(Math.random()*150));\n                                        }, 100 + Math.floor(Math.random()*120));\n                                    }\n                                } else {\n                                    try { e.click(); } catch(err){}\n                                }\n                            }\n                            setTimeout(function(){\n                                if (isVisible(el)){\n                                    tapTarget(el);\n                                } else {\n                                    try { el.scrollIntoView({block:\'center\', behavior:\'smooth\'}); }\n                                    catch(err){ try { el.scrollIntoView(true); } catch(err2){} }\n                                    setTimeout(function(){\n                                        if (isVisible(el)){\n                                            tapTarget(el);\n                                        } else {\n                                            try { el.click(); } catch(err){}\n                                            "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, ".log(\'related target: scroll failed \u2013 synthetic click fallback\');\n                                        }\n                                    }, 700 + Math.floor(Math.random()*400));\n                                }\n                            }, delay);\n                            return;\n                        }\n                    }\n                    "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, ".log(\'related scan: target not in sidebar\');\n                } catch(e){\n                    "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, ".log(\'related scan err: \'+e);\n                }\n            })();\n        "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 1163
    invoke-static {v1}, Lkotlin/text/StringsKt;->trimIndent(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 1086
    nop

    .line 1164
    .local v1, "js":Ljava/lang/String;
    iget-object v2, p0, Lcom/softworks/ytlite/VideoEngine;->webView:Landroid/webkit/WebView;

    if-eqz v2, :cond_1

    const/4 v3, 0x0

    invoke-virtual {v2, v1, v3}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    .line 1165
    :cond_1
    return-void

    .line 1083
    .end local v0    # "target":Ljava/lang/String;
    .end local v1    # "js":Ljava/lang/String;
    :cond_2
    :goto_0
    return-void
.end method

.method private final screenProfile()Lkotlin/Pair;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 3864
    const/4 v0, 0x5

    new-array v0, v0, [Lkotlin/Pair;

    const/16 v1, 0x168

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/16 v2, 0x280

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v2

    const/4 v3, 0x0

    aput-object v2, v0, v3

    const/16 v2, 0x30c

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/4 v2, 0x1

    aput-object v1, v0, v2

    const/16 v1, 0x19c

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/16 v2, 0x393

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/4 v2, 0x2

    aput-object v1, v0, v2

    const/16 v1, 0x189

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/16 v2, 0x353

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/4 v2, 0x3

    aput-object v1, v0, v2

    const/16 v1, 0x180

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/16 v2, 0x356

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/4 v2, 0x4

    aput-object v1, v0, v2

    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    .line 3865
    .local v0, "sizes":Ljava/util/List;
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->buildDeviceSeed()J

    move-result-wide v1

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v3

    int-to-long v3, v3

    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->floorMod(JJ)J

    move-result-wide v1

    long-to-int v1, v1

    .line 3866
    .local v1, "idx":I
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lkotlin/Pair;

    return-object v2
.end method

.method private final searchFilterSuffix()Ljava/lang/String;
    .locals 6

    .line 1328
    iget v0, p0, Lcom/softworks/ytlite/VideoEngine;->searchStage:I

    const/16 v1, 0x8

    const/16 v2, 0x10

    packed-switch v0, :pswitch_data_0

    .line 1332
    new-instance v0, Ljava/util/Random;

    invoke-direct {v0}, Ljava/util/Random;-><init>()V

    const/16 v3, 0x64

    invoke-virtual {v0, v3}, Ljava/util/Random;->nextInt(I)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    move-result v0

    .line 1338
    .local v0, "roll":I
    sget-object v3, Lcom/softworks/ytlite/DeviceProfile;->INSTANCE:Lcom/softworks/ytlite/DeviceProfile;

    iget-object v4, p0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v3, v4}, Lcom/softworks/ytlite/DeviceProfile;->filterVideoPercent(Landroid/content/Context;)I

    move-result v3

    .line 1339
    .local v3, "devVideo":I
    sget-object v4, Lcom/softworks/ytlite/DeviceProfile;->INSTANCE:Lcom/softworks/ytlite/DeviceProfile;

    iget-object v5, p0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v4, v5}, Lcom/softworks/ytlite/DeviceProfile;->filterLongPercent(Landroid/content/Context;)I

    move-result v4

    add-int/2addr v4, v3

    .line 1340
    .local v4, "devLong":I
    nop

    .line 1341
    if-ge v0, v3, :cond_0

    new-array v2, v2, [B

    fill-array-data v2, :array_0

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v2, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    move-object v0, v1

    goto :goto_0

    .line 1330
    .end local v0    # "roll":I
    .end local v3    # "devVideo":I
    .end local v4    # "devLong":I
    :pswitch_0
    new-array v0, v2, [B

    fill-array-data v0, :array_2

    new-array v1, v1, [B

    fill-array-data v1, :array_3

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    .line 1329
    :pswitch_1
    new-array v0, v2, [B

    fill-array-data v0, :array_4

    new-array v1, v1, [B

    fill-array-data v1, :array_5

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    .line 1342
    .restart local v0    # "roll":I
    .restart local v3    # "devVideo":I
    .restart local v4    # "devLong":I
    :cond_0
    if-ge v0, v4, :cond_1

    new-array v2, v2, [B

    fill-array-data v2, :array_6

    new-array v1, v1, [B

    fill-array-data v1, :array_7

    invoke-static {v2, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    move-object v0, v1

    goto :goto_0

    .line 1343
    :cond_1
    const-string v1, ""

    move-object v0, v1

    .line 1346
    .end local v0    # "roll":I
    .end local v3    # "devVideo":I
    .end local v4    # "devLong":I
    :goto_0
    return-object v0

    :pswitch_data_0
    .packed-switch 0x3
        :pswitch_1
        :pswitch_0
    .end packed-switch

    :array_0
    .array-data 1
        0x25t
        -0x78t
        -0x3et
        -0x64t
        0x6at
        0x6t
        0x13t
        0x3at
        0x42t
        -0x56t
        -0x69t
        -0x6et
        0x6bt
        0x44t
        0x69t
        0x2ft
    .end array-data

    :array_1
    .array-data 1
        0x3t
        -0x5t
        -0x4et
        -0x5ft
        0x2ft
        0x61t
        0x5at
        0x6bt
    .end array-data

    :array_2
    .array-data 1
        0x20t
        0x5ft
        0x55t
        -0x36t
        -0xet
        -0x4dt
        -0x17t
        0x4at
        0x47t
        0x4bt
        0x0t
        -0x3ct
        -0xdt
        -0xft
        -0x6dt
        0x47t
    .end array-data

    :array_3
    .array-data 1
        0x6t
        0x2ct
        0x25t
        -0x9t
        -0x49t
        -0x2ct
        -0x60t
        0x3t
    .end array-data

    :array_4
    .array-data 1
        -0x6at
        -0x24t
        -0x25t
        0x1ct
        -0x2dt
        0x5bt
        0x77t
        -0x2t
        -0xft
        -0x2t
        -0x72t
        0x12t
        -0x2et
        0x19t
        0xdt
        -0xdt
    .end array-data

    :array_5
    .array-data 1
        -0x50t
        -0x51t
        -0x55t
        0x21t
        -0x6at
        0x3ct
        0x3et
        -0x49t
    .end array-data

    :array_6
    .array-data 1
        -0x22t
        -0x67t
        -0x63t
        0x2dt
        0x6at
        0x1ct
        0x5ct
        -0xet
        -0x47t
        -0x64t
        -0x38t
        0x23t
        0x6bt
        0x5et
        0x26t
        -0x19t
    .end array-data

    :array_7
    .array-data 1
        -0x8t
        -0x16t
        -0x13t
        0x10t
        0x2ft
        0x7bt
        0x15t
        -0x5dt
    .end array-data
.end method

.method private final showResultToast(Z)V
    .locals 3
    .param p1, "success"    # Z

    .line 186
    const/16 v0, 0x8

    if-eqz p1, :cond_0

    const/16 v1, 0x1d

    new-array v1, v1, [B

    fill-array-data v1, :array_0

    new-array v0, v0, [B

    fill-array-data v0, :array_1

    invoke-static {v1, v0}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/16 v1, 0x13

    new-array v1, v1, [B

    fill-array-data v1, :array_2

    new-array v0, v0, [B

    fill-array-data v0, :array_3

    invoke-static {v1, v0}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    :goto_0
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "play outcome: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 187
    return-void

    :array_0
    .array-data 1
        -0x51t
        0x34t
        0x66t
        0x7ct
        0x2ft
        -0x35t
        -0xct
        0x6ct
        -0x2ct
        0x13t
        0x40t
        0x5et
        0x6t
        -0x48t
        -0x29t
        0x20t
        -0x63t
        0x18t
        0x5t
        0x5ct
        0x5t
        -0xat
        -0x3ft
        0x25t
        -0x72t
        0xct
        0x40t
        0x5bt
        0x43t
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x4t
        0x61t
        0x25t
        0x3ft
        0x6at
        -0x68t
        -0x59t
        0x4ct
    .end array-data

    :array_2
    .array-data 1
        0x71t
        0x1et
        -0x54t
        0x6dt
        -0x77t
        0x42t
        -0x3dt
        -0x7ft
        0x17t
        0x2dt
        -0x80t
        0x40t
        -0x3bt
        0x4at
        -0x23t
        -0x7et
        0x56t
        0x26t
        -0x34t
    .end array-data

    :array_3
    .array-data 1
        0x37t
        0x5ft
        -0x1bt
        0x21t
        -0x57t
        0x6at
        -0x53t
        -0x12t
    .end array-data
.end method

.method private static final start$lambda$6(Lcom/softworks/ytlite/VideoEngine;)V
    .locals 6
    .param p0, "this$0"    # Lcom/softworks/ytlite/VideoEngine;

    const/4 v0, 0x6

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 465
    nop

    .line 471
    nop

    .line 472
    :try_start_0
    new-instance v0, Ljava/util/Random;

    invoke-direct {v0}, Ljava/util/Random;-><init>()V

    invoke-virtual {v0}, Ljava/util/Random;->nextLong()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Math;->abs(J)J

    move-result-wide v2

    .line 473
    nop

    .line 472
    const-wide/16 v4, 0x3e9

    rem-long/2addr v2, v4

    .line 471
    const-wide/16 v4, 0x3e8

    add-long/2addr v2, v4

    .line 474
    .local v2, "warmMs":J
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "warm-up dwell "

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v4, "ms before first cycle"

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 475
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->mainHandler:Landroid/os/Handler;

    new-instance v4, Lcom/softworks/ytlite/VideoEngine$$ExternalSyntheticLambda10;

    invoke-direct {v4, p0, v2, v3}, Lcom/softworks/ytlite/VideoEngine$$ExternalSyntheticLambda10;-><init>(Lcom/softworks/ytlite/VideoEngine;J)V

    .line 491
    nop

    .line 475
    invoke-virtual {v0, v4, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 492
    .end local v2    # "warmMs":J
    :catchall_0
    move-exception v0

    .line 493
    .local v0, "t":Ljava/lang/Throwable;
    const/16 v2, 0xc

    new-array v2, v2, [B

    fill-array-data v2, :array_2

    new-array v1, v1, [B

    fill-array-data v1, :array_3

    invoke-static {v2, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, v1, v0}, Lcom/softworks/ytlite/VideoEngine;->logErr(Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 v1, 0x0

    invoke-direct {p0, v1}, Lcom/softworks/ytlite/VideoEngine;->finishCycle(Z)V

    .line 495
    .end local v0    # "t":Ljava/lang/Throwable;
    :goto_0
    return-void

    nop

    :array_0
    .array-data 1
        0x78t
        0x1et
        0x7at
        -0x20t
        0x9t
        0x46t
    .end array-data

    nop

    :array_1
    .array-data 1
        0xct
        0x76t
        0x13t
        -0x6dt
        0x2dt
        0x76t
        -0x5bt
        0x72t
    .end array-data

    :array_2
    .array-data 1
        0x37t
        0x43t
        -0x7ct
        0x7et
        0x56t
        -0x7ft
        0x32t
        0x20t
        0x2dt
        0x5bt
        -0x80t
        0x68t
    .end array-data

    :array_3
    .array-data 1
        0x44t
        0x37t
        -0x1bt
        0xct
        0x22t
        -0x5ft
        0x54t
        0x41t
    .end array-data
.end method

.method private static final start$lambda$6$lambda$5(Lcom/softworks/ytlite/VideoEngine;J)V
    .locals 4
    .param p0, "this$0"    # Lcom/softworks/ytlite/VideoEngine;
    .param p1, "$warmMs"    # J

    const/4 v0, 0x6

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 476
    nop

    .line 477
    :try_start_0
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->createWebView()V

    .line 478
    const/16 v0, 0x27

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v2, v1, [B

    fill-array-data v2, :array_3

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 479
    const-wide/16 v2, 0x0

    cmp-long v0, p1, v2

    if-lez v0, :cond_0

    .line 485
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->webView:Landroid/webkit/WebView;

    if-eqz v0, :cond_0

    sget-object v2, Lcom/softworks/ytlite/VideoEngine;->YT_HOME:Ljava/lang/String;

    invoke-virtual {v0, v2}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    .line 487
    :cond_0
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->beginEntry()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 488
    :catchall_0
    move-exception v0

    .line 489
    .local v0, "t":Ljava/lang/Throwable;
    const/16 v2, 0xc

    new-array v2, v2, [B

    fill-array-data v2, :array_4

    new-array v1, v1, [B

    fill-array-data v1, :array_5

    invoke-static {v2, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, v1, v0}, Lcom/softworks/ytlite/VideoEngine;->logErr(Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 v1, 0x0

    invoke-direct {p0, v1}, Lcom/softworks/ytlite/VideoEngine;->finishCycle(Z)V

    .line 491
    .end local v0    # "t":Ljava/lang/Throwable;
    :goto_0
    return-void

    nop

    :array_0
    .array-data 1
        0x39t
        -0x7ft
        0x69t
        0x37t
        -0x1dt
        0xat
    .end array-data

    nop

    :array_1
    .array-data 1
        0x4dt
        -0x17t
        0x0t
        0x44t
        -0x39t
        0x3at
        -0x61t
        0x4et
    .end array-data

    :array_2
    .array-data 1
        0x46t
        0x38t
        -0x4bt
        0x14t
        0x19t
        -0x6dt
        0xct
        0x19t
        0x72t
        0x2ft
        -0x4et
        0x23t
        0x4t
        -0x6dt
        0x1ft
        0x19t
        -0xdt
        -0x23t
        0x44t
        0x62t
        0x3t
        -0x7et
        0x1at
        0x4bt
        0x65t
        0x34t
        -0x47t
        0x25t
        0x50t
        -0x6dt
        0x15t
        0x4dt
        0x63t
        0x24t
        -0x9t
        0x24t
        0x1ct
        -0x67t
        0xct
    .end array-data

    :array_3
    .array-data 1
        0x11t
        0x5dt
        -0x29t
        0x42t
        0x70t
        -0xat
        0x7bt
        0x39t
    .end array-data

    :array_4
    .array-data 1
        0x41t
        0x51t
        0x3bt
        0x28t
        0x9t
        -0x21t
        0x10t
        -0x6ct
        0x5bt
        0x49t
        0x3ft
        0x3et
    .end array-data

    :array_5
    .array-data 1
        0x32t
        0x25t
        0x5at
        0x5at
        0x7dt
        -0x1t
        0x76t
        -0xbt
    .end array-data
.end method

.method private final startPostTargetBrowse()V
    .locals 6

    .line 957
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->running:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 958
    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->postTargetMode:Z

    .line 959
    const/4 v1, 0x0

    iput v1, p0, Lcom/softworks/ytlite/VideoEngine;->postTargetRound:I

    .line 960
    iput-boolean v1, p0, Lcom/softworks/ytlite/VideoEngine;->postChannelVisit:Z

    .line 961
    iput-boolean v1, p0, Lcom/softworks/ytlite/VideoEngine;->tailChannelVisit:Z

    .line 964
    nop

    .line 965
    iget-wide v2, p0, Lcom/softworks/ytlite/VideoEngine;->runSeed:J

    const-wide/32 v4, 0x19919

    mul-long/2addr v2, v4

    invoke-static {v2, v3}, Ljava/lang/Math;->abs(J)J

    move-result-wide v2

    .line 966
    const/16 v4, 0x9

    int-to-long v4, v4

    .line 965
    rem-long/2addr v2, v4

    .line 966
    long-to-int v2, v2

    .line 964
    add-int/2addr v2, v1

    .line 967
    sget-object v3, Lcom/softworks/ytlite/DeviceProfile;->INSTANCE:Lcom/softworks/ytlite/DeviceProfile;

    iget-object v4, p0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v3, v4}, Lcom/softworks/ytlite/DeviceProfile;->tailOffset(Landroid/content/Context;)I

    move-result v3

    .line 964
    add-int/2addr v2, v3

    .line 967
    const/16 v3, 0x8

    invoke-static {v2, v1, v3}, Lkotlin/ranges/RangesKt;->coerceIn(III)I

    move-result v1

    .line 964
    iput v1, p0, Lcom/softworks/ytlite/VideoEngine;->postTargetTotal:I

    .line 968
    iput-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->tailStarted:Z

    .line 969
    iget v0, p0, Lcom/softworks/ytlite/VideoEngine;->postTargetTotal:I

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "post-target tail: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " rounds (keyword-search random videos)"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 970
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->postTargetNextRound()V

    .line 971
    return-void
.end method

.method private static final stop$lambda$9(Lcom/softworks/ytlite/VideoEngine;)V
    .locals 2
    .param p0, "this$0"    # Lcom/softworks/ytlite/VideoEngine;

    const/4 v0, 0x6

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 505
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->destroyWebView()V

    return-void

    :array_0
    .array-data 1
        0x25t
        -0x5t
        -0x31t
        -0x50t
        -0x35t
        -0x73t
    .end array-data

    nop

    :array_1
    .array-data 1
        0x51t
        -0x6dt
        -0x5at
        -0x3dt
        -0x11t
        -0x43t
        0x42t
        0x5at
    .end array-data
.end method

.method private final targetId()Ljava/lang/String;
    .locals 1

    .line 802
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->currentTarget:Lcom/softworks/ytlite/TargetStore$Target;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/softworks/ytlite/TargetStore$Target;->getId()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_1

    :cond_0
    sget-object v0, Lcom/softworks/ytlite/n;->INSTANCE:Lcom/softworks/ytlite/n;

    invoke-virtual {v0}, Lcom/softworks/ytlite/n;->b1()Ljava/lang/String;

    move-result-object v0

    :cond_1
    return-object v0
.end method

.method private final targetVideoUrl()Ljava/lang/String;
    .locals 1

    .line 805
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->currentTarget:Lcom/softworks/ytlite/TargetStore$Target;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/softworks/ytlite/TargetStore$Target;->getUrl()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_1

    :cond_0
    sget-object v0, Lcom/softworks/ytlite/n;->INSTANCE:Lcom/softworks/ytlite/n;

    invoke-virtual {v0}, Lcom/softworks/ytlite/n;->b2()Ljava/lang/String;

    move-result-object v0

    :cond_1
    return-object v0
.end method

.method private final ts()Ljava/lang/String;
    .locals 3

    .line 207
    new-instance v0, Ljava/text/SimpleDateFormat;

    const/16 v1, 0x17

    new-array v1, v1, [B

    fill-array-data v1, :array_0

    const/16 v2, 0x8

    new-array v2, v2, [B

    fill-array-data v2, :array_1

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-direct {v0, v1, v2}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    new-instance v1, Ljava/util/Date;

    invoke-direct {v1}, Ljava/util/Date;-><init>()V

    invoke-virtual {v0, v1}, Ljava/text/SimpleDateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v0

    return-object v0

    nop

    :array_0
    .array-data 1
        0x5ft
        -0x37t
        -0x17t
        0x31t
        -0x2dt
        0x3at
        0x55t
        0x5ct
        0x42t
        -0x2ct
        -0x50t
        0x0t
        -0x4at
        0x4dt
        0x75t
        0x1ct
        0x1ct
        -0x3dt
        -0x1dt
        0x66t
        -0x53t
        0x24t
        0x4bt
    .end array-data

    :array_1
    .array-data 1
        0x26t
        -0x50t
        -0x70t
        0x48t
        -0x2t
        0x77t
        0x18t
        0x71t
    .end array-data
.end method

.method private final typeSearchQuery(Ljava/lang/String;Ljava/lang/String;)V
    .locals 19
    .param p1, "q"    # Ljava/lang/String;
    .param p2, "filterSuffix"    # Ljava/lang/String;

    .line 1359
    move-object/from16 v0, p0

    move-object/from16 v7, p1

    move-object/from16 v8, p2

    const/4 v9, 0x1

    new-array v1, v9, [B

    const/16 v2, 0x4d

    const/4 v10, 0x0

    aput-byte v2, v1, v10

    const/16 v11, 0x8

    new-array v2, v11, [B

    fill-array-data v2, :array_0

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    const/4 v12, 0x2

    new-array v1, v12, [B

    fill-array-data v1, :array_1

    new-array v3, v11, [B

    fill-array-data v3, :array_2

    invoke-static {v1, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    const/4 v5, 0x4

    const/4 v6, 0x0

    move-object/from16 v1, p1

    invoke-static/range {v1 .. v6}, Lkotlin/text/StringsKt;->replace$default(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    move-result-object v13

    new-array v1, v9, [B

    const/16 v2, 0x3d

    aput-byte v2, v1, v10

    new-array v2, v11, [B

    fill-array-data v2, :array_3

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v14

    new-array v1, v12, [B

    fill-array-data v1, :array_4

    new-array v2, v11, [B

    fill-array-data v2, :array_5

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v15

    const/16 v16, 0x0

    const/16 v17, 0x4

    const/16 v18, 0x0

    invoke-static/range {v13 .. v18}, Lkotlin/text/StringsKt;->replace$default(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    new-array v2, v9, [B

    const/16 v3, 0x3a

    aput-byte v3, v2, v10

    new-array v3, v11, [B

    fill-array-data v3, :array_6

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    new-array v3, v12, [B

    fill-array-data v3, :array_7

    new-array v4, v11, [B

    fill-array-data v4, :array_8

    invoke-static {v3, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    invoke-static/range {v1 .. v6}, Lkotlin/text/StringsKt;->replace$default(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    move-result-object v12

    const-string v13, "\n"

    const-string v14, " "

    const/4 v15, 0x0

    const/16 v16, 0x4

    const/16 v17, 0x0

    invoke-static/range {v12 .. v17}, Lkotlin/text/StringsKt;->replace$default(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    .line 1361
    .local v1, "escaped":Ljava/lang/String;
    sget-object v2, Lcom/softworks/ytlite/DeviceProfile;->INSTANCE:Lcom/softworks/ytlite/DeviceProfile;

    iget-object v3, v0, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v2, v3}, Lcom/softworks/ytlite/DeviceProfile;->typingGap(Landroid/content/Context;)Lkotlin/Pair;

    move-result-object v2

    invoke-virtual {v2}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->longValue()J

    move-result-wide v3

    .local v3, "typingMin":J
    invoke-virtual {v2}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    move-result-wide v5

    .line 1369
    .local v5, "typingMax":J
    iget-object v2, v0, Lcom/softworks/ytlite/VideoEngine;->typedSearchActive:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v2, v10, v9}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v2

    if-nez v2, :cond_0

    .line 1370
    const/16 v2, 0x54

    new-array v2, v2, [B

    fill-array-data v2, :array_9

    new-array v9, v11, [B

    fill-array-data v9, :array_a

    invoke-static {v2, v9}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 1371
    return-void

    .line 1373
    :cond_0
    iget-object v2, v0, Lcom/softworks/ytlite/VideoEngine;->searchGen:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v2

    .line 1381
    .local v2, "gen":I
    iput-boolean v9, v0, Lcom/softworks/ytlite/VideoEngine;->typedSearchPending:Z

    .line 1382
    new-instance v9, Lcom/softworks/ytlite/VideoEngine$$ExternalSyntheticLambda11;

    invoke-direct {v9, v0, v2, v7, v8}, Lcom/softworks/ytlite/VideoEngine$$ExternalSyntheticLambda11;-><init>(Lcom/softworks/ytlite/VideoEngine;ILjava/lang/String;Ljava/lang/String;)V

    iput-object v9, v0, Lcom/softworks/ytlite/VideoEngine;->searchTypeTask:Ljava/lang/Runnable;

    .line 1391
    iget-object v9, v0, Lcom/softworks/ytlite/VideoEngine;->mainHandler:Landroid/os/Handler;

    iget-object v10, v0, Lcom/softworks/ytlite/VideoEngine;->searchTypeTask:Ljava/lang/Runnable;

    invoke-static {v10}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    const-wide/16 v12, 0x2ee0

    invoke-virtual {v9, v10, v12, v13}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 1396
    iget-object v9, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    iget-object v10, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    const/4 v12, 0x5

    new-array v13, v12, [B

    fill-array-data v13, :array_b

    new-array v14, v11, [B

    fill-array-data v14, :array_c

    invoke-static {v13, v14}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v13

    invoke-static {v7, v13}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    .line 1401
    iget-object v14, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 1407
    nop

    .line 1421
    iget-object v15, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 1422
    iget-object v11, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    .line 1436
    nop

    .line 1441
    move-wide/from16 v17, v5

    .end local v5    # "typingMax":J
    .local v17, "typingMax":J
    iget-object v5, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    iget-object v6, v0, Lcom/softworks/ytlite/VideoEngine;->bridgeName:Ljava/lang/String;

    new-array v12, v12, [B

    fill-array-data v12, :array_d

    const/16 v0, 0x8

    new-array v0, v0, [B

    fill-array-data v0, :array_e

    invoke-static {v12, v0}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {v7, v0}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "\n            (function(){\n                try {\n                    var box = document.querySelector(\'input#search-input, input[name=\"search_query\"], input[type=\"search\"]\');\n                    if (!box) { "

    invoke-virtual {v12, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    const-string v9, ".log(\'search box not found \u2013 fallback URL search\'); "

    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    const-string v9, ".onTypedSearchDone("

    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v7

    const-string v10, "); location.href = \'https://m.youtube.com/results?search_query="

    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    const-string v12, "\'; return; }\n                    // #1 trusted tap on the search box first (JS focus() is\n                    // untrusted and some layouts ignore it until a real touch)\n                    var br = box.getBoundingClientRect();\n                    if (br && br.width > 0 && br.height > 0){\n                        "

    invoke-virtual {v7, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    const-string v12, ".nativeTap(br.left + br.width/2, br.top + br.height/2, 90 + Math.floor(Math.random()*80));\n                    }\n                    box.focus();\n                    var setter = Object.getOwnPropertyDescriptor(window.HTMLInputElement.prototype, \'value\').set;\n                    setter.call(box, \'\');\n                    box.dispatchEvent(new Event(\'input\', {bubbles:true}));\n                    var chars = \'"

    invoke-virtual {v7, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    const-string v12, "\';\n                    var i = 0;\n                    // \u2500\u2500 Tip A (2026-12-13): per-keystroke jitter.\n                    // A constant 120\u2013350 ms per-char interval (setInterval) reads\n                    // as a metronome in telemetry \u2014 humans type in bursts with\n                    // irregular gaps. Each keystroke re-rolls a WIDE interval\n                    // (80\u2013420 ms) plus occasional 150\u2013400 ms pauses mid-word.\n                    function typeNext(){\n                        if (i >= chars.length){\n                            // 200\u2013450 ms pause before Enter, like a human reading results\n                            setTimeout(function(){\n                                var k = new KeyboardEvent(\'keydown\', {key:\'Enter\', keyCode:13, which:13, bubbles:true});\n                                box.dispatchEvent(k);\n                                box.dispatchEvent(new KeyboardEvent(\'keyup\', {key:\'Enter\', keyCode:13, which:13, bubbles:true}));\n                                "

    invoke-virtual {v7, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    const-string v12, ".log(\'typed search submitted\');\n                                "

    invoke-virtual {v7, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v7

    const-string v11, ");\n                            }, 200 + Math.floor(Math.random()*250));\n                            return;\n                        }\n                        setter.call(box, box.value + chars.charAt(i));\n                        box.dispatchEvent(new Event(\'input\', {bubbles:true}));\n                        i++;\n                        // fresh interval each keystroke; ~12 % chance of a\n                        // mid-word pause before the next char (finger lift)\n                        // \u2500\u2500 Tip 1 (2026-12-13): per-device typing band. The\n                        // old 80\u2013420 ms was the SAME range for every device \u2014\n                        // a fleet-wide uniform typing histogram. Each install\n                        // rolls a stable sub-band (DeviceProfile), so device A\n                        // types 120\u2013260 ms and device B 200\u2013420 ms.\n                        var gap = "

    invoke-virtual {v7, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v7

    const-string v11, " + Math.floor(Math.random()*("

    invoke-virtual {v7, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    move-wide/from16 v11, v17

    .end local v17    # "typingMax":J
    .local v11, "typingMax":J
    invoke-virtual {v7, v11, v12}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v7

    const-string v13, " - "

    invoke-virtual {v7, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v7

    const-string v13, "));\n                        if (Math.random() < 0.12) gap += 150 + Math.floor(Math.random()*250);\n                        setTimeout(typeNext, gap);\n                    }\n                    typeNext();\n                } catch(e){ "

    invoke-virtual {v7, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    const-string v7, ".log(\'typed search failed \u2013 fallback URL: \'+e); "

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v5, "\'; }\n            })();\n        "

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 1443
    invoke-static {v0}, Lkotlin/text/StringsKt;->trimIndent(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 1392
    nop

    .line 1444
    .local v0, "js":Ljava/lang/String;
    move-object/from16 v5, p0

    iget-object v6, v5, Lcom/softworks/ytlite/VideoEngine;->webView:Landroid/webkit/WebView;

    if-eqz v6, :cond_1

    const/4 v7, 0x0

    invoke-virtual {v6, v0, v7}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    .line 1445
    :cond_1
    return-void

    :array_0
    .array-data 1
        0x11t
        -0x8t
        -0x73t
        -0x47t
        -0x1t
        -0x14t
        0x5bt
        0x4at
    .end array-data

    :array_1
    .array-data 1
        -0x80t
        -0x55t
    .end array-data

    nop

    :array_2
    .array-data 1
        -0x24t
        -0x9t
        -0x2at
        0x31t
        -0x1ft
        -0x76t
        0x4et
        -0x4ct
    .end array-data

    :array_3
    .array-data 1
        0x1at
        -0x54t
        0x7ft
        0x31t
        -0x7ct
        0x12t
        0x64t
        -0xet
    .end array-data

    :array_4
    .array-data 1
        0x79t
        -0x70t
    .end array-data

    nop

    :array_5
    .array-data 1
        0x25t
        -0x49t
        0x46t
        0x5et
        0x1ft
        0x21t
        0x3ft
        0x5t
    .end array-data

    :array_6
    .array-data 1
        0x18t
        -0x9t
        0x33t
        0x4ft
        -0x57t
        -0x33t
        0x43t
        -0x13t
    .end array-data

    :array_7
    .array-data 1
        -0x3ft
        0x6ft
    .end array-data

    nop

    :array_8
    .array-data 1
        -0x63t
        0x4dt
        0x45t
        0x56t
        0x32t
        -0x6t
        -0x2ct
        0x11t
    .end array-data

    :array_9
    .array-data 1
        0x40t
        -0x74t
        -0x1et
        -0x7t
        0x4ft
        0x72t
        0x61t
        -0x33t
        0x57t
        -0x63t
        -0x3dt
        -0x17t
        0x79t
        0x65t
        0x79t
        -0x61t
        0x46t
        -0x70t
        -0x41t
        -0x7t
        0x72t
        0x63t
        0x65t
        -0x33t
        0x51t
        -0x6ft
        -0x4et
        -0x15t
        0x74t
        0x7et
        0x6ct
        -0x26t
        0x14t
        -0x7ft
        -0x15t
        -0x14t
        0x75t
        0x79t
        0x67t
        -0x61t
        0x5dt
        -0x65t
        -0x4et
        -0x6t
        0x70t
        0x7et
        0x67t
        -0x29t
        0x40t
        -0x2bt
        0x70t
        0x1ct
        -0x71t
        0x37t
        0x73t
        -0x2ct
        0x5dt
        -0x7bt
        -0x1et
        -0xbt
        0x72t
        0x70t
        0x20t
        -0x25t
        0x41t
        -0x7bt
        -0x2t
        -0xbt
        0x7ft
        0x76t
        0x74t
        -0x26t
        0x14t
        -0x23t
        -0x30t
        -0x17t
        0x7bt
        0x37t
        0x31t
        -0x61t
        0x52t
        -0x64t
        -0x16t
        -0x4bt
    .end array-data

    :array_a
    .array-data 1
        0x34t
        -0xbt
        -0x6et
        -0x64t
        0x1ct
        0x17t
        0x0t
        -0x41t
    .end array-data

    :array_b
    .array-data 1
        0x6ft
        -0x36t
        -0xct
        0x2bt
        -0x7ct
    .end array-data

    nop

    :array_c
    .array-data 1
        0x3at
        -0x62t
        -0x4et
        0x6t
        -0x44t
        -0x6at
        0x33t
        0x4at
    .end array-data

    :array_d
    .array-data 1
        -0x4at
        -0x52t
        -0x55t
        0x3dt
        0x1ct
    .end array-data

    nop

    :array_e
    .array-data 1
        -0x1dt
        -0x6t
        -0x13t
        0x10t
        0x24t
        -0x65t
        -0xbt
        0x56t
    .end array-data
.end method

.method static synthetic typeSearchQuery$default(Lcom/softworks/ytlite/VideoEngine;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V
    .locals 0

    .line 1358
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const-string p2, ""

    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/softworks/ytlite/VideoEngine;->typeSearchQuery(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private static final typeSearchQuery$lambda$37(Lcom/softworks/ytlite/VideoEngine;ILjava/lang/String;Ljava/lang/String;)V
    .locals 3
    .param p0, "this$0"    # Lcom/softworks/ytlite/VideoEngine;
    .param p1, "$gen"    # I
    .param p2, "$q"    # Ljava/lang/String;
    .param p3, "$filterSuffix"    # Ljava/lang/String;

    const/4 v0, 0x6

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x2

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v2, v1, [B

    fill-array-data v2, :array_3

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v0, 0xd

    new-array v0, v0, [B

    fill-array-data v0, :array_4

    new-array v2, v1, [B

    fill-array-data v2, :array_5

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1383
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->running:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 1384
    :cond_0
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->searchGen:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v0

    if-eq v0, p1, :cond_1

    return-void

    .line 1385
    :cond_1
    iget-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->typedSearchPending:Z

    if-nez v0, :cond_2

    return-void

    .line 1386
    :cond_2
    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->typedSearchPending:Z

    .line 1387
    iget-object v2, p0, Lcom/softworks/ytlite/VideoEngine;->typedSearchActive:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v2, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 1388
    const/16 v0, 0x3e

    new-array v0, v0, [B

    fill-array-data v0, :array_6

    new-array v2, v1, [B

    fill-array-data v2, :array_7

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 1389
    const/4 v0, 0x5

    new-array v0, v0, [B

    fill-array-data v0, :array_8

    new-array v1, v1, [B

    fill-array-data v1, :array_9

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p2, v0}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "https://m.youtube.com/results?search_query="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->loadUrl(Ljava/lang/String;)V

    .line 1390
    return-void

    nop

    :array_0
    .array-data 1
        -0x6bt
        0x41t
        -0x64t
        0x12t
        0x6ct
        -0x3et
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x1ft
        0x29t
        -0xbt
        0x61t
        0x48t
        -0xet
        -0x24t
        0x55t
    .end array-data

    :array_2
    .array-data 1
        -0x19t
        0x1t
    .end array-data

    nop

    :array_3
    .array-data 1
        -0x3dt
        0x70t
        0x4et
        0xet
        0x52t
        -0x44t
        0x6dt
        -0x75t
    .end array-data

    :array_4
    .array-data 1
        -0x33t
        -0x9t
        -0x2bt
        -0x31t
        0x60t
        0x42t
        -0x61t
        0x55t
        -0x64t
        -0x9t
        -0x26t
        -0x36t
        0x6ct
    .end array-data

    nop

    :array_5
    .array-data 1
        -0x17t
        -0x6ft
        -0x44t
        -0x5dt
        0x14t
        0x27t
        -0x13t
        0x6t
    .end array-data

    :array_6
    .array-data 1
        0x2et
        -0x27t
        0x15t
        -0x44t
        0x0t
        -0x75t
        0x61t
        0x27t
        0x3bt
        -0x2et
        0x6t
        -0x4ft
        0x44t
        -0x31t
        0x7bt
        0x26t
        0x7at
        -0x32t
        0xat
        -0x53t
        0x44t
        -0x28t
        0x67t
        0x20t
        0x37t
        -0x37t
        0x11t
        -0x7t
        0x13t
        -0x3et
        0x66t
        0x2at
        0x33t
        -0x32t
        0x45t
        -0x18t
        0x56t
        -0x28t
        0x32t
        -0x60t
        -0x26t
        0x33t
        0x45t
        -0x41t
        0x5t
        -0x39t
        0x7et
        0x20t
        0x3bt
        -0x3dt
        0xet
        -0x7t
        0x31t
        -0x7t
        0x5et
        0x62t
        0x29t
        -0x3bt
        0x4t
        -0x55t
        0x7t
        -0x3dt
    .end array-data

    nop

    :array_7
    .array-data 1
        0x5at
        -0x60t
        0x65t
        -0x27t
        0x64t
        -0x55t
        0x12t
        0x42t
    .end array-data

    :array_8
    .array-data 1
        0x53t
        0x18t
        0x12t
        -0x43t
        0x1ct
    .end array-data

    nop

    :array_9
    .array-data 1
        0x6t
        0x4ct
        0x54t
        -0x70t
        0x24t
        -0x7bt
        -0x25t
        0x1ft
    .end array-data
.end method


# virtual methods
.method public final advanceToNextTarget()Ljava/lang/String;
    .locals 2

    .line 559
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->targetQueue:Ljava/util/List;

    check-cast v0, Ljava/lang/Iterable;

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lkotlin/collections/CollectionsKt;->drop(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->targetQueue:Ljava/util/List;

    .line 560
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->targetQueue:Ljava/util/List;

    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->firstOrNull(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/softworks/ytlite/TargetStore$Target;

    iput-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->currentTarget:Lcom/softworks/ytlite/TargetStore$Target;

    .line 564
    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->missionExhausted:Z

    .line 565
    iput-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->skipBrowseNextCycle:Z

    .line 566
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->currentTarget:Lcom/softworks/ytlite/TargetStore$Target;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/softworks/ytlite/TargetStore$Target;->getId()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_1

    :cond_0
    const-string v0, ""

    :cond_1
    return-object v0
.end method

.method public final getAllTargetsDone()Z
    .locals 1

    .line 111
    iget-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->allTargetsDone:Z

    return v0
.end method

.method public final getMissionExhausted()Z
    .locals 1

    .line 154
    iget-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->missionExhausted:Z

    return v0
.end method

.method public final getMultiTargetActive()Z
    .locals 1

    .line 573
    iget-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->usedRemoteTargets:Z

    return v0
.end method

.method public final getOnCycleComplete()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 171
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->onCycleComplete:Lkotlin/jvm/functions/Function1;

    return-object v0
.end method

.method public final getProfileWatchMsForLog()J
    .locals 2

    .line 535
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->profile:Lcom/softworks/ytlite/WatchProfile;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/softworks/ytlite/WatchProfile;->getWatchMs()J

    move-result-wide v0

    goto :goto_0

    :cond_0
    const-wide/16 v0, -0x1

    :goto_0
    return-wide v0
.end method

.method public final getTargetPlayedFull()Z
    .locals 1

    .line 178
    iget-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->targetPlayedFull:Z

    return v0
.end method

.method public final getTargetVideoIdForLog()Ljava/lang/String;
    .locals 1

    .line 534
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->targetId()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final isPlaying()Z
    .locals 1

    .line 508
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->playing:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    return v0
.end method

.method public final onNewAppOpen()V
    .locals 3

    .line 542
    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->skipBrowseNextCycle:Z

    .line 543
    iput-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->missionExhausted:Z

    .line 544
    const/4 v1, 0x1

    iput-boolean v1, p0, Lcom/softworks/ytlite/VideoEngine;->userOpen:Z

    .line 547
    iput-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->usedRemoteTargets:Z

    .line 548
    iput-boolean v0, p0, Lcom/softworks/ytlite/VideoEngine;->allTargetsDone:Z

    .line 549
    invoke-direct {p0}, Lcom/softworks/ytlite/VideoEngine;->loadTargetQueue()Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->targetQueue:Ljava/util/List;

    .line 550
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->targetQueue:Ljava/util/List;

    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->firstOrNull(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/softworks/ytlite/TargetStore$Target;

    iput-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->currentTarget:Lcom/softworks/ytlite/TargetStore$Target;

    .line 551
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->targetQueue:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "onNewAppOpen: target queue reset \u2013 "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " video(s)"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 552
    return-void
.end method

.method public final resumeAfterStall()V
    .locals 5

    .line 518
    const/16 v0, 0x30

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 519
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->running:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 520
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->playing:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 521
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->playerInjected:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 522
    iput-boolean v1, p0, Lcom/softworks/ytlite/VideoEngine;->typedSearchPending:Z

    .line 523
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->typedSearchActive:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 524
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->searchTypeTask:Ljava/lang/Runnable;

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    .line 3875
    .local v0, "it":Ljava/lang/Runnable;
    const/4 v3, 0x0

    .line 524
    .local v3, "$i$a$-let-VideoEngine$resumeAfterStall$1":I
    iget-object v4, p0, Lcom/softworks/ytlite/VideoEngine;->mainHandler:Landroid/os/Handler;

    invoke-virtual {v4, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    iput-object v2, p0, Lcom/softworks/ytlite/VideoEngine;->searchTypeTask:Ljava/lang/Runnable;

    .line 525
    .end local v0    # "it":Ljava/lang/Runnable;
    .end local v3    # "$i$a$-let-VideoEngine$resumeAfterStall$1":I
    :cond_0
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->clickWatchdogTask:Ljava/lang/Runnable;

    if-eqz v0, :cond_1

    .line 3875
    .restart local v0    # "it":Ljava/lang/Runnable;
    const/4 v3, 0x0

    .line 525
    .local v3, "$i$a$-let-VideoEngine$resumeAfterStall$2":I
    iget-object v4, p0, Lcom/softworks/ytlite/VideoEngine;->mainHandler:Landroid/os/Handler;

    invoke-virtual {v4, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    iput-object v2, p0, Lcom/softworks/ytlite/VideoEngine;->clickWatchdogTask:Ljava/lang/Runnable;

    .line 526
    .end local v0    # "it":Ljava/lang/Runnable;
    .end local v3    # "$i$a$-let-VideoEngine$resumeAfterStall$2":I
    :cond_1
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->browseWatchTask:Ljava/lang/Runnable;

    if-eqz v0, :cond_2

    .line 3875
    .restart local v0    # "it":Ljava/lang/Runnable;
    const/4 v3, 0x0

    .line 526
    .local v3, "$i$a$-let-VideoEngine$resumeAfterStall$3":I
    iget-object v4, p0, Lcom/softworks/ytlite/VideoEngine;->mainHandler:Landroid/os/Handler;

    invoke-virtual {v4, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    iput-object v2, p0, Lcom/softworks/ytlite/VideoEngine;->browseWatchTask:Ljava/lang/Runnable;

    .line 527
    .end local v0    # "it":Ljava/lang/Runnable;
    .end local v3    # "$i$a$-let-VideoEngine$resumeAfterStall$3":I
    :cond_2
    iput-boolean v1, p0, Lcom/softworks/ytlite/VideoEngine;->browseMode:Z

    .line 528
    iput-boolean v1, p0, Lcom/softworks/ytlite/VideoEngine;->expectBrowseWatch:Z

    .line 529
    iput-boolean v1, p0, Lcom/softworks/ytlite/VideoEngine;->browseWatchCancelled:Z

    .line 530
    invoke-virtual {p0}, Lcom/softworks/ytlite/VideoEngine;->start()V

    .line 531
    return-void

    nop

    :array_0
    .array-data 1
        0x3ct
        0x24t
        -0x26t
        -0x77t
        -0x20t
        -0x41t
        -0x79t
        0x4t
        0x3bt
        0x33t
        -0x2dt
        -0x7ft
        -0x1dt
        -0x8t
        -0x36t
        0x45t
        0x3dt
        0x35t
        -0x38t
        -0x80t
        -0x8t
        -0x15t
        -0x67t
        0xbt
        0x28t
        0x70t
        -0x38t
        -0x6ft
        -0x13t
        -0xdt
        -0x64t
        0x0t
        0x2bt
        0x70t
        -0x35t
        -0x77t
        -0x13t
        -0x1at
        -0x6et
        0x4t
        0x2ct
        0x3bt
        -0x65t
        -0x6at
        -0x8t
        -0x2t
        -0x7ct
        0x0t
    .end array-data

    :array_1
    .array-data 1
        0x4ft
        0x50t
        -0x45t
        -0x1bt
        -0x74t
        -0x61t
        -0x10t
        0x65t
    .end array-data
.end method

.method public final setMissionExhausted(Z)V
    .locals 0
    .param p1, "<set-?>"    # Z

    .line 154
    iput-boolean p1, p0, Lcom/softworks/ytlite/VideoEngine;->missionExhausted:Z

    return-void
.end method

.method public final setOnCycleComplete(Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p1, "<set-?>"    # Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 171
    iput-object p1, p0, Lcom/softworks/ytlite/VideoEngine;->onCycleComplete:Lkotlin/jvm/functions/Function1;

    return-void
.end method

.method public final setTargetPlayedFull(Z)V
    .locals 0
    .param p1, "<set-?>"    # Z

    .line 178
    iput-boolean p1, p0, Lcom/softworks/ytlite/VideoEngine;->targetPlayedFull:Z

    return-void
.end method

.method public final start()V
    .locals 22

    .line 266
    move-object/from16 v1, p0

    iget-object v0, v1, Lcom/softworks/ytlite/VideoEngine;->running:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    const/16 v2, 0x8

    if-eqz v0, :cond_0

    const/16 v0, 0x25

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    new-array v2, v2, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    return-void

    .line 267
    :cond_0
    iget-object v0, v1, Lcom/softworks/ytlite/VideoEngine;->playing:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v0, 0x29

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v2, v2, [B

    fill-array-data v2, :array_3

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    return-void

    .line 269
    :cond_1
    const/16 v0, 0x1b

    new-array v0, v0, [B

    fill-array-data v0, :array_4

    new-array v3, v2, [B

    fill-array-data v3, :array_5

    invoke-static {v0, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 275
    invoke-direct/range {p0 .. p0}, Lcom/softworks/ytlite/VideoEngine;->gateGuard()Z

    move-result v0

    if-nez v0, :cond_2

    return-void

    .line 278
    :cond_2
    nop

    .line 279
    :try_start_0
    sget-object v0, Lcom/softworks/ytlite/UsageSync;->INSTANCE:Lcom/softworks/ytlite/UsageSync;

    iget-object v3, v1, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v0, v3}, Lcom/softworks/ytlite/UsageSync;->reportDevice(Landroid/content/Context;)V

    .line 280
    sget-object v0, Lcom/softworks/ytlite/UsageSync;->INSTANCE:Lcom/softworks/ytlite/UsageSync;

    iget-object v3, v1, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v0, v3}, Lcom/softworks/ytlite/UsageSync;->reportActivity(Landroid/content/Context;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 281
    :catchall_0
    move-exception v0

    .line 282
    .local v0, "t":Ljava/lang/Throwable;
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "report setup failed: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v1, v3}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 291
    .end local v0    # "t":Ljava/lang/Throwable;
    :goto_0
    iget-object v0, v1, Lcom/softworks/ytlite/VideoEngine;->targetQueue:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_3

    .line 292
    invoke-direct/range {p0 .. p0}, Lcom/softworks/ytlite/VideoEngine;->loadTargetQueue()Ljava/util/List;

    move-result-object v0

    iput-object v0, v1, Lcom/softworks/ytlite/VideoEngine;->targetQueue:Ljava/util/List;

    .line 293
    iget-object v0, v1, Lcom/softworks/ytlite/VideoEngine;->targetQueue:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "target queue loaded: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v3, " video(s)"

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 295
    :cond_3
    iget-object v0, v1, Lcom/softworks/ytlite/VideoEngine;->targetQueue:Ljava/util/List;

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    const/4 v3, 0x1

    xor-int/2addr v0, v3

    if-eqz v0, :cond_4

    iput-boolean v3, v1, Lcom/softworks/ytlite/VideoEngine;->usedRemoteTargets:Z

    .line 296
    :cond_4
    const/4 v0, 0x0

    iput-boolean v0, v1, Lcom/softworks/ytlite/VideoEngine;->allTargetsDone:Z

    .line 297
    iget-object v4, v1, Lcom/softworks/ytlite/VideoEngine;->targetQueue:Ljava/util/List;

    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->firstOrNull(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/softworks/ytlite/TargetStore$Target;

    iput-object v4, v1, Lcom/softworks/ytlite/VideoEngine;->currentTarget:Lcom/softworks/ytlite/TargetStore$Target;

    .line 298
    iget-object v4, v1, Lcom/softworks/ytlite/VideoEngine;->currentTarget:Lcom/softworks/ytlite/TargetStore$Target;

    if-nez v4, :cond_7

    .line 299
    iget-boolean v4, v1, Lcom/softworks/ytlite/VideoEngine;->usedRemoteTargets:Z

    if-eqz v4, :cond_6

    .line 303
    const/16 v0, 0x2e

    new-array v0, v0, [B

    fill-array-data v0, :array_6

    new-array v2, v2, [B

    fill-array-data v2, :array_7

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 304
    iput-boolean v3, v1, Lcom/softworks/ytlite/VideoEngine;->allTargetsDone:Z

    .line 305
    iget-object v0, v1, Lcom/softworks/ytlite/VideoEngine;->onCycleComplete:Lkotlin/jvm/functions/Function1;

    if-eqz v0, :cond_5

    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-interface {v0, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 306
    :cond_5
    return-void

    .line 309
    :cond_6
    const/16 v4, 0x34

    new-array v4, v4, [B

    fill-array-data v4, :array_8

    new-array v5, v2, [B

    fill-array-data v5, :array_9

    invoke-static {v4, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v1, v4}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 316
    :cond_7
    invoke-direct/range {p0 .. p0}, Lcom/softworks/ytlite/VideoEngine;->targetId()Ljava/lang/String;

    move-result-object v4

    check-cast v4, Ljava/lang/CharSequence;

    invoke-static {v4}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_29

    invoke-direct/range {p0 .. p0}, Lcom/softworks/ytlite/VideoEngine;->targetVideoUrl()Ljava/lang/String;

    move-result-object v4

    check-cast v4, Ljava/lang/CharSequence;

    invoke-static {v4}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_8

    move-object v3, v1

    goto/16 :goto_10

    .line 322
    :cond_8
    sget-object v4, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    iget-object v5, v1, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v4, v5}, Lcom/softworks/ytlite/Heartbeat;->isAlive(Landroid/content/Context;)Z

    move-result v4

    if-eqz v4, :cond_9

    .line 323
    const/16 v0, 0x35

    new-array v0, v0, [B

    fill-array-data v0, :array_a

    new-array v2, v2, [B

    fill-array-data v2, :array_b

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    return-void

    .line 331
    :cond_9
    sget-object v4, Lcom/softworks/ytlite/q;->INSTANCE:Lcom/softworks/ytlite/q;

    iget-object v5, v1, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v4, v5}, Lcom/softworks/ytlite/q;->requiresLogin(Landroid/content/Context;)Z

    move-result v4

    if-eqz v4, :cond_c

    .line 332
    iput-boolean v3, v1, Lcom/softworks/ytlite/VideoEngine;->loginRefused:Z

    .line 333
    const/16 v0, 0x2b

    new-array v0, v0, [B

    fill-array-data v0, :array_c

    new-array v2, v2, [B

    fill-array-data v2, :array_d

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 334
    invoke-direct/range {p0 .. p0}, Lcom/softworks/ytlite/VideoEngine;->fromUserOpen()Z

    move-result v0

    if-eqz v0, :cond_a

    .line 335
    sget-object v0, Lcom/softworks/ytlite/q;->INSTANCE:Lcom/softworks/ytlite/q;

    iget-object v2, v1, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v0, v2}, Lcom/softworks/ytlite/q;->showLogin(Landroid/content/Context;)V

    .line 337
    :cond_a
    iget-object v0, v1, Lcom/softworks/ytlite/VideoEngine;->onCycleComplete:Lkotlin/jvm/functions/Function1;

    if-eqz v0, :cond_b

    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-interface {v0, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 338
    :cond_b
    return-void

    .line 340
    :cond_c
    iput-boolean v0, v1, Lcom/softworks/ytlite/VideoEngine;->loginRefused:Z

    .line 346
    sget-object v4, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    iget-object v5, v1, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v4, v5}, Lcom/softworks/ytlite/Heartbeat;->botWallRemainingMs(Landroid/content/Context;)J

    move-result-wide v4

    .line 347
    .local v4, "wallMs":J
    const-wide/16 v6, 0x0

    cmp-long v8, v4, v6

    if-lez v8, :cond_e

    .line 348
    const-wide/32 v6, 0xea60

    div-long v6, v4, v6

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "bot-wall cooldown active \u2013 remaining "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, " min, cycle refused"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 349
    invoke-direct/range {p0 .. p0}, Lcom/softworks/ytlite/VideoEngine;->fromUserOpen()Z

    move-result v0

    if-eqz v0, :cond_d

    .line 353
    iget-object v0, v1, Lcom/softworks/ytlite/VideoEngine;->onCycleComplete:Lkotlin/jvm/functions/Function1;

    if-eqz v0, :cond_d

    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-interface {v0, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 355
    :cond_d
    return-void

    .line 358
    :cond_e
    invoke-direct/range {p0 .. p0}, Lcom/softworks/ytlite/VideoEngine;->buildDeviceSeed()J

    move-result-wide v8

    .line 359
    .local v8, "b0":J
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v10

    xor-long/2addr v10, v8

    iput-wide v10, v1, Lcom/softworks/ytlite/VideoEngine;->runSeed:J

    .line 360
    iget-wide v10, v1, Lcom/softworks/ytlite/VideoEngine;->runSeed:J

    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    const-string v13, "b0="

    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v12

    invoke-virtual {v12, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v12

    const-string v13, " runNonceSeed="

    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v12

    invoke-virtual {v12, v10, v11}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-direct {v1, v10}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 370
    sget-object v10, Lcom/softworks/ytlite/DeviceProfile;->INSTANCE:Lcom/softworks/ytlite/DeviceProfile;

    iget-object v11, v1, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v10, v11}, Lcom/softworks/ytlite/DeviceProfile;->activeWindow(Landroid/content/Context;)Lkotlin/Pair;

    move-result-object v10

    .line 371
    .local v10, "activeWin":Lkotlin/Pair;
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object v11

    const/16 v12, 0xb

    invoke-virtual {v11, v12}, Ljava/util/Calendar;->get(I)I

    move-result v11

    .line 372
    .local v11, "nowHour":I
    if-nez v10, :cond_f

    move v12, v3

    goto :goto_2

    .line 373
    :cond_f
    invoke-virtual {v10}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/Number;

    invoke-virtual {v12}, Ljava/lang/Number;->intValue()I

    move-result v12

    .local v12, "s":I
    invoke-virtual {v10}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/Number;

    invoke-virtual {v13}, Ljava/lang/Number;->intValue()I

    move-result v13

    .line 374
    .local v13, "e":I
    if-ne v12, v13, :cond_10

    move v12, v3

    goto :goto_2

    .line 375
    :cond_10
    if-ge v12, v13, :cond_12

    if-gt v12, v11, :cond_11

    if-ge v11, v13, :cond_11

    move v12, v3

    goto :goto_2

    :cond_11
    move v12, v0

    goto :goto_2

    .line 376
    :cond_12
    if-ge v11, v12, :cond_14

    if-ge v11, v13, :cond_13

    goto :goto_1

    :cond_13
    move v12, v0

    goto :goto_2

    :cond_14
    :goto_1
    move v12, v3

    .line 372
    .end local v12    # "s":I
    .end local v13    # "e":I
    :goto_2
    nop

    .line 378
    .local v12, "insideWindow":Z
    if-nez v12, :cond_16

    .line 379
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "active-window miss (hour="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, " window="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, ") \u2013 browse only, no target play"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 380
    iget-object v0, v1, Lcom/softworks/ytlite/VideoEngine;->onCycleComplete:Lkotlin/jvm/functions/Function1;

    if-eqz v0, :cond_15

    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-interface {v0, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 381
    :cond_15
    return-void

    .line 399
    :cond_16
    invoke-direct/range {p0 .. p0}, Lcom/softworks/ytlite/VideoEngine;->targetId()Ljava/lang/String;

    move-result-object v13

    .line 400
    .local v13, "vidId":Ljava/lang/String;
    move-object v14, v13

    check-cast v14, Ljava/lang/CharSequence;

    invoke-static {v14}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v14

    xor-int/2addr v14, v3

    if-eqz v14, :cond_17

    sget-object v14, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    iget-object v15, v1, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v14, v15, v13}, Lcom/softworks/ytlite/Heartbeat;->isVidFresh(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v14

    goto :goto_3

    .line 401
    :cond_17
    sget-object v14, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    iget-object v15, v1, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v14, v15}, Lcom/softworks/ytlite/Heartbeat;->isFreshView(Landroid/content/Context;)Z

    move-result v14

    .line 400
    :goto_3
    nop

    .line 402
    .local v14, "freshView":Z
    iput-boolean v14, v1, Lcom/softworks/ytlite/VideoEngine;->currentFresh:Z

    .line 403
    sget-object v15, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    iget-object v6, v1, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v15, v6, v13}, Lcom/softworks/ytlite/Heartbeat;->vidCountToday(Landroid/content/Context;Ljava/lang/String;)I

    move-result v6

    .line 404
    .local v6, "dayCount":I
    nop

    .line 405
    sget-object v7, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    iget-object v15, v1, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v7, v15, v13}, Lcom/softworks/ytlite/Heartbeat;->vidDayTarget(Landroid/content/Context;Ljava/lang/String;)I

    move-result v7

    new-instance v15, Ljava/lang/StringBuilder;

    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "profile routing: vid="

    invoke-virtual {v15, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v15, " freshView="

    invoke-virtual {v2, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v14}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v0, " dayCount="

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, " vidCap="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 404
    invoke-direct {v1, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 411
    move-wide/from16 v18, v4

    .end local v4    # "wallMs":J
    .local v18, "wallMs":J
    iget-wide v3, v1, Lcom/softworks/ytlite/VideoEngine;->runSeed:J

    const/16 v2, 0x64

    int-to-long v0, v2

    rem-long/2addr v3, v0

    invoke-static {v3, v4}, Ljava/lang/Math;->abs(J)J

    move-result-wide v2

    const-wide/16 v20, 0x7

    cmp-long v2, v2, v20

    if-gez v2, :cond_18

    const/4 v2, 0x1

    goto :goto_4

    :cond_18
    const/4 v2, 0x0

    :goto_4
    move-object/from16 v3, p0

    iput-boolean v2, v3, Lcom/softworks/ytlite/VideoEngine;->organicMiss:Z

    .line 412
    iget-boolean v2, v3, Lcom/softworks/ytlite/VideoEngine;->organicMiss:Z

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "organic miss session="

    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v4, " (7%)"

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v3, v2}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 413
    iget-boolean v2, v3, Lcom/softworks/ytlite/VideoEngine;->organicMiss:Z

    if-nez v2, :cond_19

    .line 414
    sget-object v2, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    iget-object v4, v3, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v2, v4}, Lcom/softworks/ytlite/Heartbeat;->registerSession(Landroid/content/Context;)V

    .line 415
    sget-object v2, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    iget-object v4, v3, Lcom/softworks/ytlite/VideoEngine;->context:Landroid/content/Context;

    invoke-virtual {v2, v4}, Lcom/softworks/ytlite/Heartbeat;->clear(Landroid/content/Context;)V

    .line 418
    :cond_19
    iget-object v2, v3, Lcom/softworks/ytlite/VideoEngine;->running:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v4, 0x1

    invoke-virtual {v2, v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 419
    iget-object v4, v3, Lcom/softworks/ytlite/VideoEngine;->playerInjected:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v5, 0x0

    invoke-virtual {v4, v5}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 420
    iget-object v4, v3, Lcom/softworks/ytlite/VideoEngine;->playedOnce:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v4, v5}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 421
    iget-object v4, v3, Lcom/softworks/ytlite/VideoEngine;->hadRealPlay:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v4, v5}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 422
    iput-boolean v5, v3, Lcom/softworks/ytlite/VideoEngine;->targetPlayedFull:Z

    .line 423
    iput-boolean v5, v3, Lcom/softworks/ytlite/VideoEngine;->tailStarted:Z

    .line 424
    iput-boolean v5, v3, Lcom/softworks/ytlite/VideoEngine;->missionExhausted:Z

    .line 425
    const/4 v2, 0x1

    iput v2, v3, Lcom/softworks/ytlite/VideoEngine;->searchStage:I

    .line 426
    iput-boolean v5, v3, Lcom/softworks/ytlite/VideoEngine;->typedSearchPending:Z

    .line 427
    iget-object v4, v3, Lcom/softworks/ytlite/VideoEngine;->typedSearchActive:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v4, v5}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 428
    iget-object v4, v3, Lcom/softworks/ytlite/VideoEngine;->searchTypeTask:Ljava/lang/Runnable;

    const/4 v5, 0x0

    if-eqz v4, :cond_1a

    .line 3875
    .local v4, "it":Ljava/lang/Runnable;
    const/4 v7, 0x0

    .line 428
    .local v7, "$i$a$-let-VideoEngine$start$1":I
    iget-object v2, v3, Lcom/softworks/ytlite/VideoEngine;->mainHandler:Landroid/os/Handler;

    invoke-virtual {v2, v4}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    iput-object v5, v3, Lcom/softworks/ytlite/VideoEngine;->searchTypeTask:Ljava/lang/Runnable;

    .line 429
    .end local v4    # "it":Ljava/lang/Runnable;
    .end local v7    # "$i$a$-let-VideoEngine$start$1":I
    :cond_1a
    iget-object v2, v3, Lcom/softworks/ytlite/VideoEngine;->clickWatchdogTask:Ljava/lang/Runnable;

    if-eqz v2, :cond_1b

    .line 3875
    .local v2, "it":Ljava/lang/Runnable;
    const/4 v4, 0x0

    .line 429
    .local v4, "$i$a$-let-VideoEngine$start$2":I
    iget-object v7, v3, Lcom/softworks/ytlite/VideoEngine;->mainHandler:Landroid/os/Handler;

    invoke-virtual {v7, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    iput-object v5, v3, Lcom/softworks/ytlite/VideoEngine;->clickWatchdogTask:Ljava/lang/Runnable;

    .line 430
    .end local v2    # "it":Ljava/lang/Runnable;
    .end local v4    # "$i$a$-let-VideoEngine$start$2":I
    :cond_1b
    iput-object v5, v3, Lcom/softworks/ytlite/VideoEngine;->clickerInjectedUrl:Ljava/lang/String;

    .line 431
    const/4 v2, 0x0

    iput v2, v3, Lcom/softworks/ytlite/VideoEngine;->retries:I

    .line 432
    const-string v2, ""

    iput-object v2, v3, Lcom/softworks/ytlite/VideoEngine;->descriptionCache:Ljava/lang/String;

    .line 433
    move v2, v6

    .end local v6    # "dayCount":I
    .local v2, "dayCount":I
    const-wide/16 v5, -0x1

    iput-wide v5, v3, Lcom/softworks/ytlite/VideoEngine;->lastHeartbeatSec:J

    .line 434
    const/4 v5, 0x1

    iput-boolean v5, v3, Lcom/softworks/ytlite/VideoEngine;->lastHeartbeatPaused:Z

    .line 435
    const/4 v6, 0x5

    new-array v7, v6, [B

    fill-array-data v7, :array_e

    const/16 v4, 0x8

    new-array v5, v4, [B

    fill-array-data v5, :array_f

    invoke-static {v7, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v3, v4}, Lcom/softworks/ytlite/VideoEngine;->dumpState(Ljava/lang/String;)V

    .line 441
    iget-wide v4, v3, Lcom/softworks/ytlite/VideoEngine;->runSeed:J

    rem-long/2addr v4, v0

    invoke-static {v4, v5}, Ljava/lang/Math;->abs(J)J

    move-result-wide v0

    const-wide/16 v4, 0x1e

    cmp-long v0, v0, v4

    if-gez v0, :cond_1c

    const/4 v5, 0x1

    goto :goto_5

    :cond_1c
    const/4 v5, 0x0

    :goto_5
    move v0, v5

    .line 442
    .local v0, "directSearch":Z
    if-nez v0, :cond_1d

    if-ltz v2, :cond_1d

    iget-boolean v1, v3, Lcom/softworks/ytlite/VideoEngine;->skipBrowseNextCycle:Z

    if-nez v1, :cond_1d

    const/4 v1, 0x1

    goto :goto_6

    :cond_1d
    const/4 v1, 0x0

    :goto_6
    iput-boolean v1, v3, Lcom/softworks/ytlite/VideoEngine;->browseMode:Z

    .line 443
    iget-boolean v1, v3, Lcom/softworks/ytlite/VideoEngine;->skipBrowseNextCycle:Z

    if-eqz v1, :cond_1e

    .line 444
    const/16 v1, 0x5f

    new-array v1, v1, [B

    fill-array-data v1, :array_10

    const/16 v4, 0x8

    new-array v4, v4, [B

    fill-array-data v4, :array_11

    invoke-static {v1, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v3, v1}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 446
    :cond_1e
    iget-boolean v1, v3, Lcom/softworks/ytlite/VideoEngine;->browseMode:Z

    if-eqz v1, :cond_1f

    .line 447
    nop

    .line 448
    iget-wide v4, v3, Lcom/softworks/ytlite/VideoEngine;->runSeed:J

    const/16 v1, 0x1eef

    int-to-long v6, v1

    div-long/2addr v4, v6

    invoke-static {v4, v5}, Ljava/lang/Math;->abs(J)J

    move-result-wide v4

    const/4 v1, 0x5

    int-to-long v6, v1

    rem-long/2addr v4, v6

    long-to-int v1, v4

    .line 447
    add-int/lit8 v5, v1, 0x4

    goto :goto_7

    .line 449
    :cond_1f
    const/4 v5, 0x0

    .line 446
    :goto_7
    iput v5, v3, Lcom/softworks/ytlite/VideoEngine;->browseTotal:I

    .line 450
    const/4 v1, 0x0

    iput v1, v3, Lcom/softworks/ytlite/VideoEngine;->browseRound:I

    .line 451
    const-wide/16 v4, 0x0

    iput-wide v4, v3, Lcom/softworks/ytlite/VideoEngine;->browseWatchMs:J

    .line 452
    iput-boolean v1, v3, Lcom/softworks/ytlite/VideoEngine;->expectBrowseWatch:Z

    .line 453
    iget-object v1, v3, Lcom/softworks/ytlite/VideoEngine;->browseSeenVideos:Ljava/util/HashSet;

    invoke-virtual {v1}, Ljava/util/HashSet;->clear()V

    .line 454
    iget-boolean v1, v3, Lcom/softworks/ytlite/VideoEngine;->browseMode:Z

    iget v4, v3, Lcom/softworks/ytlite/VideoEngine;->browseTotal:I

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "browse loop: mode="

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v5, " total="

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v4, " (freshView="

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v14}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v4, " direct="

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v4, ")"

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v3, v1}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 455
    iget-object v1, v3, Lcom/softworks/ytlite/VideoEngine;->currentTarget:Lcom/softworks/ytlite/TargetStore$Target;

    if-eqz v1, :cond_20

    .line 3875
    nop

    .local v1, "it":Lcom/softworks/ytlite/TargetStore$Target;
    const/4 v4, 0x0

    .line 455
    .local v4, "$i$a$-let-VideoEngine$start$3":I
    sget-object v5, Lcom/softworks/ytlite/EntryPlanner;->INSTANCE:Lcom/softworks/ytlite/EntryPlanner;

    iget-wide v6, v3, Lcom/softworks/ytlite/VideoEngine;->runSeed:J

    move/from16 v16, v0

    .end local v0    # "directSearch":Z
    .local v16, "directSearch":Z
    invoke-virtual {v1}, Lcom/softworks/ytlite/TargetStore$Target;->getId()Ljava/lang/String;

    move-result-object v0

    move/from16 v17, v2

    .end local v2    # "dayCount":I
    .local v17, "dayCount":I
    invoke-virtual {v1}, Lcom/softworks/ytlite/TargetStore$Target;->getUrl()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v5, v6, v7, v0, v2}, Lcom/softworks/ytlite/EntryPlanner;->plan(JLjava/lang/String;Ljava/lang/String;)Lcom/softworks/ytlite/EntryPlanner$Plan;

    move-result-object v0

    .end local v1    # "it":Lcom/softworks/ytlite/TargetStore$Target;
    .end local v4    # "$i$a$-let-VideoEngine$start$3":I
    if-nez v0, :cond_21

    goto :goto_8

    .end local v16    # "directSearch":Z
    .end local v17    # "dayCount":I
    .restart local v0    # "directSearch":Z
    .restart local v2    # "dayCount":I
    :cond_20
    move/from16 v16, v0

    move/from16 v17, v2

    .line 456
    .end local v0    # "directSearch":Z
    .end local v2    # "dayCount":I
    .restart local v16    # "directSearch":Z
    .restart local v17    # "dayCount":I
    :goto_8
    sget-object v0, Lcom/softworks/ytlite/EntryPlanner;->INSTANCE:Lcom/softworks/ytlite/EntryPlanner;

    iget-wide v1, v3, Lcom/softworks/ytlite/VideoEngine;->runSeed:J

    invoke-virtual {v0, v1, v2}, Lcom/softworks/ytlite/EntryPlanner;->plan(J)Lcom/softworks/ytlite/EntryPlanner$Plan;

    move-result-object v0

    .line 455
    :cond_21
    iput-object v0, v3, Lcom/softworks/ytlite/VideoEngine;->plan:Lcom/softworks/ytlite/EntryPlanner$Plan;

    .line 459
    new-instance v0, Lcom/softworks/ytlite/WatchProfile;

    iget-wide v1, v3, Lcom/softworks/ytlite/VideoEngine;->runSeed:J

    if-eqz v14, :cond_22

    invoke-direct {v0, v1, v2}, Lcom/softworks/ytlite/WatchProfile;-><init>(J)V

    goto :goto_9

    :cond_22
    invoke-direct {v0, v1, v2}, Lcom/softworks/ytlite/WatchProfile;-><init>(J)V

    invoke-virtual {v0}, Lcom/softworks/ytlite/WatchProfile;->asRepeat()Lcom/softworks/ytlite/WatchProfile;

    move-result-object v0

    :goto_9
    iput-object v0, v3, Lcom/softworks/ytlite/VideoEngine;->profile:Lcom/softworks/ytlite/WatchProfile;

    .line 460
    iget-object v0, v3, Lcom/softworks/ytlite/VideoEngine;->plan:Lcom/softworks/ytlite/EntryPlanner$Plan;

    if-eqz v0, :cond_23

    invoke-virtual {v0}, Lcom/softworks/ytlite/EntryPlanner$Plan;->getPath()Lcom/softworks/ytlite/EntryPlanner$Path;

    move-result-object v0

    goto :goto_a

    :cond_23
    const/4 v0, 0x0

    :goto_a
    iget-object v1, v3, Lcom/softworks/ytlite/VideoEngine;->plan:Lcom/softworks/ytlite/EntryPlanner$Plan;

    if-eqz v1, :cond_24

    invoke-virtual {v1}, Lcom/softworks/ytlite/EntryPlanner$Plan;->getVideo()Lcom/softworks/ytlite/Video;

    move-result-object v1

    if-eqz v1, :cond_24

    invoke-virtual {v1}, Lcom/softworks/ytlite/Video;->getId()Ljava/lang/String;

    move-result-object v1

    goto :goto_b

    :cond_24
    const/4 v1, 0x0

    :goto_b
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "plan: path="

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, " video="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v3, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 461
    iget-object v0, v3, Lcom/softworks/ytlite/VideoEngine;->profile:Lcom/softworks/ytlite/WatchProfile;

    if-eqz v0, :cond_25

    invoke-virtual {v0}, Lcom/softworks/ytlite/WatchProfile;->getWatchMs()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    goto :goto_c

    :cond_25
    const/4 v0, 0x0

    :goto_c
    iget-object v1, v3, Lcom/softworks/ytlite/VideoEngine;->profile:Lcom/softworks/ytlite/WatchProfile;

    if-eqz v1, :cond_26

    invoke-virtual {v1}, Lcom/softworks/ytlite/WatchProfile;->getActions()Ljava/util/List;

    move-result-object v1

    goto :goto_d

    :cond_26
    const/4 v1, 0x0

    .line 462
    :goto_d
    iget-object v2, v3, Lcom/softworks/ytlite/VideoEngine;->profile:Lcom/softworks/ytlite/WatchProfile;

    if-eqz v2, :cond_27

    invoke-virtual {v2}, Lcom/softworks/ytlite/WatchProfile;->getJitter()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    goto :goto_e

    :cond_27
    const/4 v2, 0x0

    :goto_e
    iget-object v4, v3, Lcom/softworks/ytlite/VideoEngine;->profile:Lcom/softworks/ytlite/WatchProfile;

    if-eqz v4, :cond_28

    invoke-virtual {v4}, Lcom/softworks/ytlite/WatchProfile;->getScrollSteps()I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    goto :goto_f

    :cond_28
    const/4 v5, 0x0

    :goto_f
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "watchProfile: watchMs="

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v4, " actions="

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " jitter="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " scroll="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 461
    invoke-direct {v3, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 464
    iget-object v0, v3, Lcom/softworks/ytlite/VideoEngine;->mainHandler:Landroid/os/Handler;

    new-instance v1, Lcom/softworks/ytlite/VideoEngine$$ExternalSyntheticLambda9;

    invoke-direct {v1, v3}, Lcom/softworks/ytlite/VideoEngine$$ExternalSyntheticLambda9;-><init>(Lcom/softworks/ytlite/VideoEngine;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 496
    return-void

    .line 316
    .end local v8    # "b0":J
    .end local v10    # "activeWin":Lkotlin/Pair;
    .end local v11    # "nowHour":I
    .end local v12    # "insideWindow":Z
    .end local v13    # "vidId":Ljava/lang/String;
    .end local v14    # "freshView":Z
    .end local v16    # "directSearch":Z
    .end local v17    # "dayCount":I
    .end local v18    # "wallMs":J
    :cond_29
    move-object v3, v1

    .line 317
    :goto_10
    const/16 v0, 0x56

    new-array v0, v0, [B

    fill-array-data v0, :array_12

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_13

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v3, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 318
    iget-object v0, v3, Lcom/softworks/ytlite/VideoEngine;->onCycleComplete:Lkotlin/jvm/functions/Function1;

    if-eqz v0, :cond_2a

    const/4 v1, 0x1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 319
    :cond_2a
    return-void

    :array_0
    .array-data 1
        0x52t
        -0x21t
        0x77t
        0x3bt
        0x32t
        -0x55t
        -0x4ft
        0x7t
        0x5bt
        -0x3dt
        0x75t
        0x33t
        0x38t
        -0x49t
        -0x4ft
        0x14t
        0x42t
        -0x21t
        0x7et
        0x3bt
        0x32t
        -0x57t
        -0x4ft
        -0x7ct
        -0x49t
        0x22t
        0x30t
        0x3ct
        0x33t
        -0x12t
        -0x1dt
        0x3t
        0x44t
        -0x3bt
        0x71t
        0x20t
        0x28t
    .end array-data

    nop

    :array_1
    .array-data 1
        0x37t
        -0x4ft
        0x10t
        0x52t
        0x5ct
        -0x32t
        -0x6ft
        0x66t
    .end array-data

    :array_2
    .array-data 1
        -0x39t
        -0x1ft
        -0x78t
        -0x5ct
        0x34t
        0x5bt
        0x72t
        -0x73t
        -0x2et
        -0x14t
        -0x73t
        -0x5ct
        0x34t
        0x53t
        0x70t
        -0x21t
        -0x39t
        -0x1t
        -0x7at
        -0x46t
        0x66t
        0x5ft
        0x6dt
        -0x74t
        -0x69t
        0x6ft
        0x69t
        0x4et
        0x34t
        0x51t
        0x7bt
        -0x66t
        -0x39t
        -0x53t
        -0x65t
        -0x58t
        0x7at
        0x54t
        0x77t
        -0x6ft
        -0x30t
    .end array-data

    nop

    :array_3
    .array-data 1
        -0x49t
        -0x73t
        -0x17t
        -0x23t
        0x14t
        0x3at
        0x1et
        -0x1t
    .end array-data

    :array_4
    .array-data 1
        -0x16t
        -0x30t
        -0x66t
        -0x7bt
        0x3dt
        0x19t
        0x23t
        0x1t
        -0x48t
        -0x58t
        -0x37t
        -0x3et
        0x2t
        0x1et
        0x22t
        0x4at
        -0x5ct
        -0x67t
        -0x3at
        -0x29t
        0x1ft
        0x58t
        0x6et
        0x44t
        -0x16t
        -0x30t
        -0x66t
    .end array-data

    :array_5
    .array-data 1
        -0x29t
        -0x13t
        -0x59t
        -0x5bt
        0x6bt
        0x70t
        0x47t
        0x64t
    .end array-data

    :array_6
    .array-data 1
        0x48t
        -0x7bt
        -0x3ct
        0x6bt
        0x31t
        0x26t
        0x17t
        -0x25t
        0x5dt
        -0x74t
        -0x78t
        0x3ft
        0x22t
        0x31t
        0x1dt
        -0x2ft
        0x5dt
        -0x66t
        -0x78t
        0x2ft
        0x2ct
        0x2dt
        0x1ft
        -0x6ct
        0x5dt
        -0x7ft
        -0x3ft
        0x38t
        0x63t
        0x2ct
        0xat
        -0x2ft
        0x47t
        -0x37t
        0x4at
        -0x35t
        -0x30t
        0x63t
        0x9t
        -0x40t
        0x46t
        -0x67t
        -0x28t
        0x22t
        0x2dt
        0x24t
    .end array-data

    nop

    :array_7
    .array-data 1
        0x29t
        -0x17t
        -0x58t
        0x4bt
        0x43t
        0x43t
        0x7at
        -0x4ct
    .end array-data

    :array_8
    .array-data 1
        0x17t
        0x2ct
        0x11t
        0x10t
        -0x41t
        0x76t
        -0x52t
        0x3at
        0x1ct
        0x63t
        0x45t
        0x3t
        -0x58t
        0x7ct
        -0x5ct
        0x3at
        0xat
        0x63t
        -0x2dt
        -0x1et
        0x49t
        0x3bt
        -0x4ct
        0x3dt
        0x10t
        0x2dt
        0x56t
        0x42t
        -0x4ct
        0x7at
        -0x4bt
        0x27t
        0xft
        0x26t
        0x11t
        0x12t
        -0x45t
        0x6ft
        -0x5et
        0x26t
        0x59t
        0x30t
        0x5dt
        0xdt
        -0x52t
        0x3bt
        -0x4bt
        0x2ft
        0xbt
        0x24t
        0x54t
        0x16t
    .end array-data

    :array_9
    .array-data 1
        0x79t
        0x43t
        0x31t
        0x62t
        -0x26t
        0x1bt
        -0x3ft
        0x4et
    .end array-data

    :array_a
    .array-data 1
        -0x2bt
        0x38t
        0x4ft
        0x24t
        -0x3at
        -0x38t
        0x6dt
        0x63t
        -0x37t
        0x7dt
        0x4ft
        0x3at
        -0x25t
        -0x24t
        0x6dt
        0x22t
        0x5ft
        -0x23t
        -0x43t
        0x76t
        -0x3ct
        -0x3dt
        0x6ct
        0x67t
        -0x2et
        0x7dt
        0x5dt
        0x22t
        -0x25t
        -0x3at
        0x64t
        0x22t
        -0x33t
        0x31t
        0x4ft
        0x2ft
        -0x25t
        -0x3ct
        0x6ft
        0x2et
        -0x63t
        0x33t
        0x41t
        0x76t
        -0x24t
        -0x31t
        0x7ft
        0x22t
        -0x22t
        0x24t
        0x4dt
        0x3at
        -0x29t
    .end array-data

    nop

    :array_b
    .array-data 1
        -0x43t
        0x5dt
        0x2et
        0x56t
        -0x4et
        -0x56t
        0x8t
        0x2t
    .end array-data

    :array_c
    .array-data 1
        0x2dt
        0x5t
        -0x43t
        -0x60t
        0x73t
        0x52t
        0x27t
        -0x60t
        0x30t
        0x1ft
        -0x4dt
        -0x45t
        0x78t
        0x16t
        0x75t
        0x27t
        -0x3ft
        -0x7t
        -0x6t
        -0x45t
        0x78t
        0x14t
        0x20t
        -0x4at
        0x28t
        0x4t
        -0x43t
        -0x17t
        0x7ct
        0x1ct
        0x3at
        -0x55t
        0x38t
        0x7t
        -0x4bt
        -0x44t
        0x6et
        0x52t
        0x36t
        -0x44t
        0x22t
        0x6t
        -0x41t
    .end array-data

    :array_d
    .array-data 1
        0x41t
        0x6at
        -0x26t
        -0x37t
        0x1dt
        0x72t
        0x55t
        -0x3bt
    .end array-data

    :array_e
    .array-data 1
        -0x74t
        0x25t
        0x7bt
        0x79t
        0x2ft
    .end array-data

    nop

    :array_f
    .array-data 1
        -0x1t
        0x51t
        0x1at
        0xbt
        0x5bt
        -0x8t
        0x72t
        0x62t
    .end array-data

    :array_10
    .array-data 1
        0x1ft
        0x4dt
        0x2dt
        0x5et
        0x16t
        -0x65t
        -0x65t
        -0x6ct
        0x12t
        0x50t
        0x32t
        0x9t
        0x16t
        -0x6bt
        -0x2et
        -0x78t
        0xdt
        0x5at
        0x26t
        0x9t
        0x11t
        -0x6at
        -0x2et
        -0x75t
        0x5dt
        0x5ct
        0x3bt
        0x4at
        0x9t
        -0x65t
        -0x65t
        -0x30t
        0x3bt
        0x56t
        0x3at
        0x9t
        0x20t
        -0x3ct
        -0x65t
        -0x78t
        0xft
        0x5at
        0x34t
        0x40t
        0xat
        -0x75t
        -0x38t
        -0x28t
        0x1et
        0x46t
        0x21t
        0x45t
        0x0t
        -0x22t
        -0x2at
        -0x6ft
        0xet
        0x4ct
        0x27t
        0x4dt
        0x45t
        -0x76t
        -0x26t
        -0x76t
        0x1at
        0x5at
        0x36t
        0x0t
        0x45t
        0x1ct
        0x3bt
        0x6bt
        0x5dt
        0x5bt
        0x2bt
        0x5bt
        0x0t
        -0x63t
        -0x31t
        -0x28t
        0xet
        0x5at
        0x23t
        0x5bt
        0x6t
        -0x6at
        0x59t
        0x7et
        -0x11t
        0x4bt
        0x23t
        0x5bt
        0x2t
        -0x65t
        -0x31t
    .end array-data

    :array_11
    .array-data 1
        0x7dt
        0x3ft
        0x42t
        0x29t
        0x65t
        -0x2t
        -0x45t
        -0x8t
    .end array-data

    :array_12
    .array-data 1
        -0x6t
        0x63t
        -0x5et
        -0x2bt
        0x77t
        -0x72t
        0x3et
        -0x62t
        -0x19t
        0x66t
        -0x4bt
        -0x23t
        0x32t
        -0x6ct
        0x71t
        -0x64t
        -0x52t
        0x63t
        -0x5at
        -0x2dt
        0x7bt
        -0x6at
        0x7ft
        -0x76t
        -0x1et
        0x67t
        -0x10t
        -0x66t
        0x7ct
        -0x6bt
        0x3et
        -0x66t
        -0x15t
        0x6ft
        -0x41t
        -0x3at
        0x77t
        -0x26t
        0x6at
        -0x77t
        -0x4t
        0x65t
        -0x4bt
        -0x3at
        0x61t
        -0x26t
        0x35t
        -0x38t
        -0x20t
        0x63t
        -0x5ct
        -0x25t
        0x64t
        -0x61t
        0x3et
        -0x7ct
        -0x19t
        0x60t
        -0x10t
        -0x21t
        0x7bt
        -0x77t
        0x6dt
        -0x7ft
        -0x20t
        0x65t
        -0x11t
        -0x65t
        0x32t
        0x18t
        -0x62t
        0x7bt
        -0x52t
        0x61t
        -0x57t
        -0x2ft
        0x7et
        -0x61t
        0x3et
        -0x66t
        -0x15t
        0x64t
        -0x5bt
        -0x3ft
        0x77t
        -0x62t
    .end array-data

    nop

    :array_13
    .array-data 1
        -0x72t
        0x2t
        -0x30t
        -0x4et
        0x12t
        -0x6t
        0x1et
        -0x18t
    .end array-data
.end method

.method public final stop()V
    .locals 4

    .line 499
    const/16 v0, 0x12

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->log(Ljava/lang/String;)V

    .line 500
    const/4 v0, 0x4

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v1, v1, [B

    fill-array-data v1, :array_3

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/softworks/ytlite/VideoEngine;->dumpState(Ljava/lang/String;)V

    .line 501
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->running:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->playing:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 502
    iput-boolean v1, p0, Lcom/softworks/ytlite/VideoEngine;->typedSearchPending:Z

    .line 503
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->searchTypeTask:Ljava/lang/Runnable;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    .line 3875
    .local v0, "it":Ljava/lang/Runnable;
    const/4 v2, 0x0

    .line 503
    .local v2, "$i$a$-let-VideoEngine$stop$1":I
    iget-object v3, p0, Lcom/softworks/ytlite/VideoEngine;->mainHandler:Landroid/os/Handler;

    invoke-virtual {v3, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    iput-object v1, p0, Lcom/softworks/ytlite/VideoEngine;->searchTypeTask:Ljava/lang/Runnable;

    .line 504
    .end local v0    # "it":Ljava/lang/Runnable;
    .end local v2    # "$i$a$-let-VideoEngine$stop$1":I
    :cond_0
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->clickWatchdogTask:Ljava/lang/Runnable;

    if-eqz v0, :cond_1

    .line 3875
    .restart local v0    # "it":Ljava/lang/Runnable;
    const/4 v2, 0x0

    .line 504
    .local v2, "$i$a$-let-VideoEngine$stop$2":I
    iget-object v3, p0, Lcom/softworks/ytlite/VideoEngine;->mainHandler:Landroid/os/Handler;

    invoke-virtual {v3, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    iput-object v1, p0, Lcom/softworks/ytlite/VideoEngine;->clickWatchdogTask:Ljava/lang/Runnable;

    .line 505
    .end local v0    # "it":Ljava/lang/Runnable;
    .end local v2    # "$i$a$-let-VideoEngine$stop$2":I
    :cond_1
    iget-object v0, p0, Lcom/softworks/ytlite/VideoEngine;->mainHandler:Landroid/os/Handler;

    new-instance v1, Lcom/softworks/ytlite/VideoEngine$$ExternalSyntheticLambda4;

    invoke-direct {v1, p0}, Lcom/softworks/ytlite/VideoEngine$$ExternalSyntheticLambda4;-><init>(Lcom/softworks/ytlite/VideoEngine;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 506
    return-void

    :array_0
    .array-data 1
        -0x12t
        -0x61t
        -0x44t
        0x36t
        -0x1dt
        0x67t
        -0x7t
        -0x39t
        -0x2ft
        -0x68t
        -0x43t
        0x7dt
        -0x1t
        0x56t
        -0x8t
        -0x30t
        -0x70t
        -0x21t
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x48t
        -0xat
        -0x28t
        0x53t
        -0x74t
        0x22t
        -0x69t
        -0x60t
    .end array-data

    :array_2
    .array-data 1
        -0x55t
        0x3bt
        0x4bt
        -0x2bt
    .end array-data

    :array_3
    .array-data 1
        -0x28t
        0x4ft
        0x24t
        -0x5bt
        -0x1ct
        0x3bt
        0x18t
        0x4ft
    .end array-data
.end method
