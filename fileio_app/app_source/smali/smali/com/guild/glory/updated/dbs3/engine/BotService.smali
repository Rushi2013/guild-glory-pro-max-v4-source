.class public final Lcom/guild/glory/updated/dbs3/engine/BotService;
.super Landroid/app/Service;
.source "SourceFile"


# static fields
.field public static final $stable:I = 0x8

.field public static final ACTION_REFRESH:Ljava/lang/String; = "com.devlopby.sureshv4.action.REFRESH"

.field public static final ACTION_START:Ljava/lang/String; = "com.devlopby.sureshv4.action.START"

.field public static final ACTION_STOP:Ljava/lang/String; = "com.devlopby.sureshv4.action.STOP"

.field private static final CHANNEL_ID:Ljava/lang/String; = "develop_by_suresh_engine"

.field public static final Companion:Lp1/g;

.field private static final EXTRA_GUILD:Ljava/lang/String; = "guild_id"

.field private static final EXTRA_REGION:Ljava/lang/String; = "region"

.field private static final NOTIF_ID:I = 0x3e9

.field private static volatile running:Z = false

.field private static volatile statsLine:Ljava/lang/String; = "Idle"


# instance fields
.field private final accessExecutor:Ljava/util/concurrent/ExecutorService;

.field private final accessHandler:Landroid/os/Handler;

.field private final accessTask:Ljava/lang/Runnable;

.field private activeGuildId:Ljava/lang/String;

.field private activeRegion:Ljava/lang/String;

.field private bubbleRoot:Landroid/view/View;

.field private final guardHandler:Landroid/os/Handler;

.field private final guardTask:Ljava/lang/Runnable;

.field private final overlayExecutor:Ljava/util/concurrent/ExecutorService;

.field private final overlayHandler:Landroid/os/Handler;

.field private overlayLog:Landroid/widget/TextView;

.field private overlayMatches:Landroid/widget/TextView;

.field private overlayOnline:Landroid/widget/TextView;

.field private overlayParams:Landroid/view/WindowManager$LayoutParams;

.field private final overlayPoll:Ljava/lang/Runnable;

.field private overlayRoot:Landroid/view/View;

.field private overlayStartedAt:J

.field private overlayStatus:Landroid/widget/TextView;

.field private overlayUptime:Landroid/widget/TextView;

.field private overlayWindow:Landroid/view/WindowManager;

.field private volatile stopRequested:Z

.field private final stopWatch:Ljava/lang/Runnable;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lp1/g;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/guild/glory/updated/dbs3/engine/BotService;->Companion:Lp1/g;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/os/Handler;

    .line 5
    .line 6
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->guardHandler:Landroid/os/Handler;

    .line 14
    .line 15
    new-instance v0, Landroid/os/Handler;

    .line 16
    .line 17
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->accessHandler:Landroid/os/Handler;

    .line 25
    .line 26
    new-instance v0, Landroid/os/Handler;

    .line 27
    .line 28
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 33
    .line 34
    .line 35
    iput-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayHandler:Landroid/os/Handler;

    .line 36
    .line 37
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    iput-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->accessExecutor:Ljava/util/concurrent/ExecutorService;

    .line 42
    .line 43
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayExecutor:Ljava/util/concurrent/ExecutorService;

    .line 48
    .line 49
    const-string v0, ""

    .line 50
    .line 51
    iput-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->activeGuildId:Ljava/lang/String;

    .line 52
    .line 53
    const-string v0, "IND"

    .line 54
    .line 55
    iput-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->activeRegion:Ljava/lang/String;

    .line 56
    .line 57
    new-instance v0, Lp1/i;

    .line 58
    .line 59
    const/4 v1, 0x1

    .line 60
    invoke-direct {v0, v1, p0}, Lp1/i;-><init>(ILjava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    iput-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->guardTask:Ljava/lang/Runnable;

    .line 64
    .line 65
    new-instance v0, Lp1/i;

    .line 66
    .line 67
    const/4 v1, 0x0

    .line 68
    invoke-direct {v0, v1, p0}, Lp1/i;-><init>(ILjava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    iput-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->accessTask:Ljava/lang/Runnable;

    .line 72
    .line 73
    new-instance v0, Lp1/i;

    .line 74
    .line 75
    const/4 v1, 0x3

    .line 76
    invoke-direct {v0, v1, p0}, Lp1/i;-><init>(ILjava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    iput-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->stopWatch:Ljava/lang/Runnable;

    .line 80
    .line 81
    new-instance v0, Lp1/i;

    .line 82
    .line 83
    const/4 v1, 0x2

    .line 84
    invoke-direct {v0, v1, p0}, Lp1/i;-><init>(ILjava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    iput-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayPoll:Ljava/lang/Runnable;

    .line 88
    .line 89
    return-void
.end method

.method public static synthetic a(Lcom/guild/glory/updated/dbs3/engine/BotService;Landroid/widget/LinearLayout;II)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/guild/glory/updated/dbs3/engine/BotService;->showExpandedOverlay$lambda$34(Lcom/guild/glory/updated/dbs3/engine/BotService;Landroid/widget/LinearLayout;II)V

    return-void
.end method

.method public static final synthetic access$getAccessExecutor$p(Lcom/guild/glory/updated/dbs3/engine/BotService;)Ljava/util/concurrent/ExecutorService;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->accessExecutor:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getBubbleRoot$p(Lcom/guild/glory/updated/dbs3/engine/BotService;)Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->bubbleRoot:Landroid/view/View;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getGuardHandler$p(Lcom/guild/glory/updated/dbs3/engine/BotService;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->guardHandler:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getOverlayExecutor$p(Lcom/guild/glory/updated/dbs3/engine/BotService;)Ljava/util/concurrent/ExecutorService;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayExecutor:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getOverlayHandler$p(Lcom/guild/glory/updated/dbs3/engine/BotService;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayHandler:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getOverlayLog$p(Lcom/guild/glory/updated/dbs3/engine/BotService;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayLog:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getOverlayMatches$p(Lcom/guild/glory/updated/dbs3/engine/BotService;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayMatches:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getOverlayOnline$p(Lcom/guild/glory/updated/dbs3/engine/BotService;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayOnline:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getOverlayPoll$p(Lcom/guild/glory/updated/dbs3/engine/BotService;)Ljava/lang/Runnable;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayPoll:Ljava/lang/Runnable;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getOverlayRoot$p(Lcom/guild/glory/updated/dbs3/engine/BotService;)Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayRoot:Landroid/view/View;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getOverlayStartedAt$p(Lcom/guild/glory/updated/dbs3/engine/BotService;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayStartedAt:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static final synthetic access$getOverlayStatus$p(Lcom/guild/glory/updated/dbs3/engine/BotService;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayStatus:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getOverlayUptime$p(Lcom/guild/glory/updated/dbs3/engine/BotService;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayUptime:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getRunning$cp()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/guild/glory/updated/dbs3/engine/BotService;->running:Z

    .line 2
    .line 3
    return v0
.end method

.method public static final synthetic access$getStatsLine$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/guild/glory/updated/dbs3/engine/BotService;->statsLine:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getStopRequested$p(Lcom/guild/glory/updated/dbs3/engine/BotService;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->stopRequested:Z

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic access$getStopWatch$p(Lcom/guild/glory/updated/dbs3/engine/BotService;)Ljava/lang/Runnable;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->stopWatch:Ljava/lang/Runnable;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$removeOverlay(Lcom/guild/glory/updated/dbs3/engine/BotService;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->removeOverlay()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$scheduleAccessCheck(Lcom/guild/glory/updated/dbs3/engine/BotService;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->scheduleAccessCheck()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$setStatsLine$cp(Ljava/lang/String;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->statsLine:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setStopRequested$p(Lcom/guild/glory/updated/dbs3/engine/BotService;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->stopRequested:Z

    .line 2
    .line 3
    return-void
.end method

.method private final actionButton(Ljava/lang/String;ILkotlin/jvm/functions/Function0;)Landroid/widget/TextView;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "I",
            "Lkotlin/jvm/functions/Function0<",
            "Lr1/m;",
            ">;)",
            "Landroid/widget/TextView;"
        }
    .end annotation

    .line 1
    const/high16 v0, 0x41100000    # 9.0f

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {p0, p1, v0, p2, v1}, Lcom/guild/glory/updated/dbs3/engine/BotService;->label(Ljava/lang/String;FIZ)Landroid/widget/TextView;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    const/16 p2, 0x8

    .line 9
    .line 10
    invoke-direct {p0, p2}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x6

    .line 15
    invoke-direct {p0, v1}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    invoke-direct {p0, p2}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    invoke-direct {p0, v1}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    invoke-virtual {p1, v0, v2, v3, v1}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 28
    .line 29
    .line 30
    const v0, -0x1d1710

    .line 31
    .line 32
    .line 33
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    const/4 v1, -0x1

    .line 38
    invoke-direct {p0, v1, p2, v0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->surface(IILjava/lang/Integer;)Landroid/graphics/drawable/GradientDrawable;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    invoke-virtual {p1, p2}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 43
    .line 44
    .line 45
    new-instance p2, Lp1/d;

    .line 46
    .line 47
    const/4 v0, 0x1

    .line 48
    invoke-direct {p2, p3, v0}, Lp1/d;-><init>(Lkotlin/jvm/functions/Function0;I)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 52
    .line 53
    .line 54
    return-object p1
.end method

.method private static final actionButton$lambda$6$lambda$5(Lkotlin/jvm/functions/Function0;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-interface {p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/guild/glory/updated/dbs3/engine/BotService;)Lr1/m;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->showExpandedOverlay$lambda$31(Lcom/guild/glory/updated/dbs3/engine/BotService;)Lr1/m;

    move-result-object p0

    return-object p0
.end method

.method private final buildNotification(Ljava/lang/String;)Landroid/app/Notification;
    .locals 4

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-class v1, Lcom/guild/glory/updated/dbs3/engine/BotService;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "com.devlopby.sureshv4.action.STOP"

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const/high16 v1, 0xc000000

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-static {p0, v2, v0, v1}, Landroid/app/PendingIntent;->getService(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    new-instance v1, LQ0/d;

    .line 22
    .line 23
    invoke-direct {v1, p0}, LQ0/d;-><init>(Landroid/content/ContextWrapper;)V

    .line 24
    .line 25
    .line 26
    const-string v2, "Guild Glory Pro Max"

    .line 27
    .line 28
    invoke-static {v2}, LQ0/d;->a(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    iput-object v2, v1, LQ0/d;->e:Ljava/lang/CharSequence;

    .line 33
    .line 34
    invoke-static {p1}, LQ0/d;->a(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iput-object p1, v1, LQ0/d;->f:Ljava/lang/CharSequence;

    .line 39
    .line 40
    sget p1, Lcom/guild/glory/updated/dbs3/R$drawable;->ic_launcher_legacy:I

    .line 41
    .line 42
    iget-object v2, v1, LQ0/d;->m:Landroid/app/Notification;

    .line 43
    .line 44
    iput p1, v2, Landroid/app/Notification;->icon:I

    .line 45
    .line 46
    iget v3, v2, Landroid/app/Notification;->flags:I

    .line 47
    .line 48
    or-int/lit8 v3, v3, 0x2

    .line 49
    .line 50
    iput v3, v2, Landroid/app/Notification;->flags:I

    .line 51
    .line 52
    const/4 v2, -0x1

    .line 53
    iput v2, v1, LQ0/d;->g:I

    .line 54
    .line 55
    const-string v2, "service"

    .line 56
    .line 57
    iput-object v2, v1, LQ0/d;->i:Ljava/lang/String;

    .line 58
    .line 59
    iget-object v2, v1, LQ0/d;->b:Ljava/util/ArrayList;

    .line 60
    .line 61
    new-instance v3, LQ0/c;

    .line 62
    .line 63
    invoke-direct {v3, p1, v0}, LQ0/c;-><init>(ILandroid/app/PendingIntent;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    new-instance p1, LF0/n;

    .line 70
    .line 71
    invoke-direct {p1, v1}, LF0/n;-><init>(LQ0/d;)V

    .line 72
    .line 73
    .line 74
    iget-object v0, p1, LF0/n;->a:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast v0, LQ0/d;

    .line 77
    .line 78
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 82
    .line 83
    iget-object p1, p1, LF0/n;->b:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast p1, Landroid/app/Notification$Builder;

    .line 86
    .line 87
    const/16 v1, 0x1a

    .line 88
    .line 89
    if-lt v0, v1, :cond_0

    .line 90
    .line 91
    invoke-virtual {p1}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    goto :goto_0

    .line 96
    :cond_0
    invoke-virtual {p1}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    :goto_0
    const-string v0, "build(...)"

    .line 101
    .line 102
    invoke-static {p1, v0}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    return-object p1
.end method

.method public static synthetic c(Lkotlin/jvm/functions/Function0;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/guild/glory/updated/dbs3/engine/BotService;->actionButton$lambda$6$lambda$5(Lkotlin/jvm/functions/Function0;Landroid/view/View;)V

    return-void
.end method

.method private final circleSurface(ILjava/lang/Integer;)Landroid/graphics/drawable/GradientDrawable;
    .locals 2

    .line 1
    new-instance v0, Landroid/graphics/drawable/GradientDrawable;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setShape(I)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 11
    .line 12
    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    invoke-direct {p0, v1}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    invoke-virtual {v0, p2, p1}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-object v0
.end method

.method public static synthetic circleSurface$default(Lcom/guild/glory/updated/dbs3/engine/BotService;ILjava/lang/Integer;ILjava/lang/Object;)Landroid/graphics/drawable/GradientDrawable;
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/guild/glory/updated/dbs3/engine/BotService;->circleSurface(ILjava/lang/Integer;)Landroid/graphics/drawable/GradientDrawable;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private final createChannel()V
    .locals 2

    .line 1
    const-class v0, Landroid/app/NotificationManager;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/app/NotificationManager;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, LZ/v;->q()V

    .line 12
    .line 13
    .line 14
    invoke-static {}, LZ/v;->a()Landroid/app/NotificationChannel;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-static {v1}, LZ/v;->g(Landroid/app/NotificationChannel;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0, v1}, LZ/v;->h(Landroid/app/NotificationManager;Landroid/app/NotificationChannel;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public static synthetic d(Lcom/guild/glory/updated/dbs3/engine/BotService;)Lr1/m;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->minimizeOverlay$lambda$40(Lcom/guild/glory/updated/dbs3/engine/BotService;)Lr1/m;

    move-result-object p0

    return-object p0
.end method

.method private final dp(I)I
    .locals 1

    .line 1
    int-to-float p1, p1

    .line 2
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    .line 11
    .line 12
    mul-float/2addr p1, v0

    .line 13
    float-to-int p1, p1

    .line 14
    return p1
.end method

.method public static synthetic e(Lcom/guild/glory/updated/dbs3/engine/BotService;)Lr1/m;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->showExpandedOverlay$lambda$32(Lcom/guild/glory/updated/dbs3/engine/BotService;)Lr1/m;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic f(Lcom/guild/glory/updated/dbs3/engine/BotService;LD1/q;LD1/q;LD1/r;LD1/r;LD1/p;Landroid/view/View;Landroid/view/View;Lkotlin/jvm/functions/Function0;Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 0

    .line 1
    invoke-static/range {p0 .. p10}, Lcom/guild/glory/updated/dbs3/engine/BotService;->makeDraggable$lambda$14(Lcom/guild/glory/updated/dbs3/engine/BotService;LD1/q;LD1/q;LD1/r;LD1/r;LD1/p;Landroid/view/View;Landroid/view/View;Lkotlin/jvm/functions/Function0;Landroid/view/View;Landroid/view/MotionEvent;)Z

    move-result p0

    return p0
.end method

.method public static synthetic g(Lkotlin/jvm/functions/Function0;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayActionButton$lambda$42$lambda$41(Lkotlin/jvm/functions/Function0;Landroid/view/View;)V

    return-void
.end method

.method private final label(Ljava/lang/String;FIZ)Landroid/widget/TextView;
    .locals 1

    .line 1
    new-instance v0, Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setTextSize(F)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 13
    .line 14
    .line 15
    if-eqz p4, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/widget/TextView;->getTypeface()Landroid/graphics/Typeface;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const/4 p2, 0x1

    .line 22
    invoke-virtual {v0, p1, p2}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-object v0
.end method

.method public static synthetic label$default(Lcom/guild/glory/updated/dbs3/engine/BotService;Ljava/lang/String;FIZILjava/lang/Object;)Landroid/widget/TextView;
    .locals 0

    .line 1
    and-int/lit8 p5, p5, 0x8

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const/4 p4, 0x0

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/guild/glory/updated/dbs3/engine/BotService;->label(Ljava/lang/String;FIZ)Landroid/widget/TextView;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private final makeDraggable(Landroid/view/View;Landroid/view/View;Lkotlin/jvm/functions/Function0;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "Landroid/view/View;",
            "Lkotlin/jvm/functions/Function0<",
            "Lr1/m;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v2, LD1/q;

    .line 2
    .line 3
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v3, LD1/q;

    .line 7
    .line 8
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v4, LD1/r;

    .line 12
    .line 13
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v5, LD1/r;

    .line 17
    .line 18
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 19
    .line 20
    .line 21
    new-instance v6, LD1/p;

    .line 22
    .line 23
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 24
    .line 25
    .line 26
    new-instance v10, Lp1/c;

    .line 27
    .line 28
    move-object v0, v10

    .line 29
    move-object v1, p0

    .line 30
    move-object v7, p2

    .line 31
    move-object v8, p1

    .line 32
    move-object v9, p3

    .line 33
    invoke-direct/range {v0 .. v9}, Lp1/c;-><init>(Lcom/guild/glory/updated/dbs3/engine/BotService;LD1/q;LD1/q;LD1/r;LD1/r;LD1/p;Landroid/view/View;Landroid/view/View;Lkotlin/jvm/functions/Function0;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, v10}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public static synthetic makeDraggable$default(Lcom/guild/glory/updated/dbs3/engine/BotService;Landroid/view/View;Landroid/view/View;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p5, p4, 0x2

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    move-object p2, p1

    .line 6
    :cond_0
    and-int/lit8 p4, p4, 0x4

    .line 7
    .line 8
    if-eqz p4, :cond_1

    .line 9
    .line 10
    const/4 p3, 0x0

    .line 11
    :cond_1
    invoke-direct {p0, p1, p2, p3}, Lcom/guild/glory/updated/dbs3/engine/BotService;->makeDraggable(Landroid/view/View;Landroid/view/View;Lkotlin/jvm/functions/Function0;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private static final makeDraggable$lambda$14(Lcom/guild/glory/updated/dbs3/engine/BotService;LD1/q;LD1/q;LD1/r;LD1/r;LD1/p;Landroid/view/View;Landroid/view/View;Lkotlin/jvm/functions/Function0;Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 3

    .line 1
    iget-object p9, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayParams:Landroid/view/WindowManager$LayoutParams;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-nez p9, :cond_0

    .line 5
    .line 6
    return v0

    .line 7
    :cond_0
    invoke-virtual {p10}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x1

    .line 12
    if-eqz v1, :cond_f

    .line 13
    .line 14
    if-eq v1, v2, :cond_e

    .line 15
    .line 16
    const/4 p8, 0x2

    .line 17
    if-eq v1, p8, :cond_1

    .line 18
    .line 19
    goto/16 :goto_6

    .line 20
    .line 21
    :cond_1
    invoke-virtual {p10}, Landroid/view/MotionEvent;->getRawX()F

    .line 22
    .line 23
    .line 24
    move-result p8

    .line 25
    iget p1, p1, LD1/q;->d:F

    .line 26
    .line 27
    sub-float/2addr p8, p1

    .line 28
    invoke-virtual {p10}, Landroid/view/MotionEvent;->getRawY()F

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    iget p2, p2, LD1/q;->d:F

    .line 33
    .line 34
    sub-float/2addr p1, p2

    .line 35
    invoke-static {p8}, Ljava/lang/Math;->abs(F)F

    .line 36
    .line 37
    .line 38
    move-result p2

    .line 39
    const/4 p10, 0x3

    .line 40
    invoke-direct {p0, p10}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    int-to-float v1, v1

    .line 45
    cmpl-float p2, p2, v1

    .line 46
    .line 47
    if-gtz p2, :cond_2

    .line 48
    .line 49
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 50
    .line 51
    .line 52
    move-result p2

    .line 53
    invoke-direct {p0, p10}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 54
    .line 55
    .line 56
    move-result p10

    .line 57
    int-to-float p10, p10

    .line 58
    cmpl-float p2, p2, p10

    .line 59
    .line 60
    if-lez p2, :cond_3

    .line 61
    .line 62
    :cond_2
    iput-boolean v2, p5, LD1/p;->d:Z

    .line 63
    .line 64
    :cond_3
    invoke-virtual {p6}, Landroid/view/View;->getWidth()I

    .line 65
    .line 66
    .line 67
    move-result p2

    .line 68
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 73
    .line 74
    .line 75
    move-result p5

    .line 76
    const/4 p10, 0x0

    .line 77
    if-lez p5, :cond_4

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_4
    move-object p2, p10

    .line 81
    :goto_0
    if-eqz p2, :cond_5

    .line 82
    .line 83
    :goto_1
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 84
    .line 85
    .line 86
    move-result p2

    .line 87
    goto :goto_3

    .line 88
    :cond_5
    iget p2, p9, Landroid/view/WindowManager$LayoutParams;->width:I

    .line 89
    .line 90
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 95
    .line 96
    .line 97
    move-result p5

    .line 98
    if-lez p5, :cond_6

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_6
    move-object p2, p10

    .line 102
    :goto_2
    if-eqz p2, :cond_7

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_7
    invoke-virtual {p7}, Landroid/view/View;->getWidth()I

    .line 106
    .line 107
    .line 108
    move-result p2

    .line 109
    :goto_3
    invoke-virtual {p6}, Landroid/view/View;->getHeight()I

    .line 110
    .line 111
    .line 112
    move-result p5

    .line 113
    invoke-static {p5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 114
    .line 115
    .line 116
    move-result-object p5

    .line 117
    invoke-virtual {p5}, Ljava/lang/Number;->intValue()I

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    if-lez v1, :cond_8

    .line 122
    .line 123
    goto :goto_4

    .line 124
    :cond_8
    move-object p5, p10

    .line 125
    :goto_4
    if-eqz p5, :cond_9

    .line 126
    .line 127
    invoke-virtual {p5}, Ljava/lang/Integer;->intValue()I

    .line 128
    .line 129
    .line 130
    move-result p5

    .line 131
    goto :goto_5

    .line 132
    :cond_9
    iget p5, p9, Landroid/view/WindowManager$LayoutParams;->height:I

    .line 133
    .line 134
    invoke-static {p5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 135
    .line 136
    .line 137
    move-result-object p5

    .line 138
    invoke-virtual {p5}, Ljava/lang/Number;->intValue()I

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    if-lez v1, :cond_a

    .line 143
    .line 144
    move-object p10, p5

    .line 145
    :cond_a
    if-eqz p10, :cond_b

    .line 146
    .line 147
    invoke-virtual {p10}, Ljava/lang/Integer;->intValue()I

    .line 148
    .line 149
    .line 150
    move-result p5

    .line 151
    goto :goto_5

    .line 152
    :cond_b
    invoke-virtual {p7}, Landroid/view/View;->getHeight()I

    .line 153
    .line 154
    .line 155
    move-result p5

    .line 156
    :goto_5
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 157
    .line 158
    .line 159
    move-result-object p7

    .line 160
    invoke-virtual {p7}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 161
    .line 162
    .line 163
    move-result-object p7

    .line 164
    iget p7, p7, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 165
    .line 166
    sub-int/2addr p7, p2

    .line 167
    if-gez p7, :cond_c

    .line 168
    .line 169
    move p7, v0

    .line 170
    :cond_c
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 171
    .line 172
    .line 173
    move-result-object p2

    .line 174
    invoke-virtual {p2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 175
    .line 176
    .line 177
    move-result-object p2

    .line 178
    iget p2, p2, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 179
    .line 180
    sub-int/2addr p2, p5

    .line 181
    if-gez p2, :cond_d

    .line 182
    .line 183
    move p2, v0

    .line 184
    :cond_d
    iget p3, p3, LD1/r;->d:I

    .line 185
    .line 186
    int-to-float p3, p3

    .line 187
    add-float/2addr p3, p8

    .line 188
    float-to-int p3, p3

    .line 189
    invoke-static {p3, v0, p7}, La/a;->u(III)I

    .line 190
    .line 191
    .line 192
    move-result p3

    .line 193
    iput p3, p9, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 194
    .line 195
    iget p3, p4, LD1/r;->d:I

    .line 196
    .line 197
    int-to-float p3, p3

    .line 198
    add-float/2addr p3, p1

    .line 199
    float-to-int p1, p3

    .line 200
    invoke-static {p1, v0, p2}, La/a;->u(III)I

    .line 201
    .line 202
    .line 203
    move-result p1

    .line 204
    iput p1, p9, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 205
    .line 206
    :try_start_0
    iget-object p0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayWindow:Landroid/view/WindowManager;

    .line 207
    .line 208
    if-eqz p0, :cond_10

    .line 209
    .line 210
    invoke-interface {p0, p6, p9}, Landroid/view/ViewManager;->updateViewLayout(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 211
    .line 212
    .line 213
    goto :goto_6

    .line 214
    :cond_e
    iget-boolean p0, p5, LD1/p;->d:Z

    .line 215
    .line 216
    if-nez p0, :cond_10

    .line 217
    .line 218
    if-eqz p8, :cond_10

    .line 219
    .line 220
    invoke-interface {p8}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    goto :goto_6

    .line 224
    :cond_f
    invoke-virtual {p10}, Landroid/view/MotionEvent;->getRawX()F

    .line 225
    .line 226
    .line 227
    move-result p0

    .line 228
    iput p0, p1, LD1/q;->d:F

    .line 229
    .line 230
    invoke-virtual {p10}, Landroid/view/MotionEvent;->getRawY()F

    .line 231
    .line 232
    .line 233
    move-result p0

    .line 234
    iput p0, p2, LD1/q;->d:F

    .line 235
    .line 236
    iget p0, p9, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 237
    .line 238
    iput p0, p3, LD1/r;->d:I

    .line 239
    .line 240
    iget p0, p9, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 241
    .line 242
    iput p0, p4, LD1/r;->d:I

    .line 243
    .line 244
    iput-boolean v0, p5, LD1/p;->d:Z

    .line 245
    .line 246
    :catchall_0
    :cond_10
    :goto_6
    return v2
.end method

.method private final minimizeOverlay()V
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayParams:Landroid/view/WindowManager$LayoutParams;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayRoot:Landroid/view/View;

    .line 4
    .line 5
    invoke-direct {p0, v1}, Lcom/guild/glory/updated/dbs3/engine/BotService;->removeOverlayView(Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    iput-object v1, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayRoot:Landroid/view/View;

    .line 10
    .line 11
    new-instance v3, Landroid/widget/FrameLayout;

    .line 12
    .line 13
    invoke-direct {v3, p0}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 14
    .line 15
    .line 16
    const v2, -0x9b8b75

    .line 17
    .line 18
    .line 19
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    const v4, -0xf5f3ec

    .line 24
    .line 25
    .line 26
    invoke-direct {p0, v4, v2}, Lcom/guild/glory/updated/dbs3/engine/BotService;->circleSurface(ILjava/lang/Integer;)Landroid/graphics/drawable/GradientDrawable;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v3, v2}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 31
    .line 32
    .line 33
    const/4 v2, 0x1

    .line 34
    invoke-virtual {v3, v2}, Landroid/view/View;->setClipToOutline(Z)V

    .line 35
    .line 36
    .line 37
    const/16 v4, 0xa

    .line 38
    .line 39
    invoke-direct {p0, v4}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 40
    .line 41
    .line 42
    move-result v5

    .line 43
    int-to-float v5, v5

    .line 44
    invoke-virtual {v3, v5}, Landroid/view/View;->setElevation(F)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v3, v2}, Landroid/view/View;->setClickable(Z)V

    .line 48
    .line 49
    .line 50
    new-instance v5, Landroid/widget/ImageView;

    .line 51
    .line 52
    invoke-direct {v5, p0}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 53
    .line 54
    .line 55
    sget v6, Lcom/guild/glory/updated/dbs3/R$drawable;->guild_glory_logo:I

    .line 56
    .line 57
    invoke-virtual {v5, v6}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 58
    .line 59
    .line 60
    sget-object v6, Landroid/widget/ImageView$ScaleType;->FIT_CENTER:Landroid/widget/ImageView$ScaleType;

    .line 61
    .line 62
    invoke-virtual {v5, v6}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 63
    .line 64
    .line 65
    const v6, -0xf6f4f0

    .line 66
    .line 67
    .line 68
    const/4 v7, 0x2

    .line 69
    invoke-static {p0, v6, v1, v7, v1}, Lcom/guild/glory/updated/dbs3/engine/BotService;->circleSurface$default(Lcom/guild/glory/updated/dbs3/engine/BotService;ILjava/lang/Integer;ILjava/lang/Object;)Landroid/graphics/drawable/GradientDrawable;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-virtual {v5, v1}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v5, v2}, Landroid/view/View;->setClipToOutline(Z)V

    .line 77
    .line 78
    .line 79
    const/4 v1, 0x3

    .line 80
    invoke-direct {p0, v1}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    invoke-direct {p0, v1}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 85
    .line 86
    .line 87
    move-result v6

    .line 88
    invoke-direct {p0, v1}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 89
    .line 90
    .line 91
    move-result v8

    .line 92
    invoke-direct {p0, v1}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 93
    .line 94
    .line 95
    move-result v9

    .line 96
    invoke-virtual {v5, v2, v6, v8, v9}, Landroid/view/View;->setPadding(IIII)V

    .line 97
    .line 98
    .line 99
    const-string v2, "Open Guild Glory floating panel"

    .line 100
    .line 101
    invoke-virtual {v5, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 102
    .line 103
    .line 104
    new-instance v2, Landroid/widget/FrameLayout$LayoutParams;

    .line 105
    .line 106
    const/4 v6, -0x1

    .line 107
    invoke-direct {v2, v6, v6}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 108
    .line 109
    .line 110
    invoke-direct {p0, v1}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 111
    .line 112
    .line 113
    move-result v8

    .line 114
    invoke-direct {p0, v1}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 115
    .line 116
    .line 117
    move-result v9

    .line 118
    invoke-direct {p0, v1}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 119
    .line 120
    .line 121
    move-result v10

    .line 122
    invoke-direct {p0, v1}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 123
    .line 124
    .line 125
    move-result v1

    .line 126
    invoke-virtual {v2, v8, v9, v10, v1}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v3, v5, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 130
    .line 131
    .line 132
    new-instance v1, Landroid/view/View;

    .line 133
    .line 134
    invoke-direct {v1, p0}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 135
    .line 136
    .line 137
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    const v5, -0xca2c66

    .line 142
    .line 143
    .line 144
    invoke-direct {p0, v5, v2}, Lcom/guild/glory/updated/dbs3/engine/BotService;->circleSurface(ILjava/lang/Integer;)Landroid/graphics/drawable/GradientDrawable;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    invoke-virtual {v1, v2}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 149
    .line 150
    .line 151
    invoke-direct {p0, v7}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 152
    .line 153
    .line 154
    move-result v2

    .line 155
    int-to-float v2, v2

    .line 156
    invoke-virtual {v1, v2}, Landroid/view/View;->setElevation(F)V

    .line 157
    .line 158
    .line 159
    new-instance v2, Landroid/widget/FrameLayout$LayoutParams;

    .line 160
    .line 161
    invoke-direct {p0, v4}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 162
    .line 163
    .line 164
    move-result v5

    .line 165
    invoke-direct {p0, v4}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 166
    .line 167
    .line 168
    move-result v4

    .line 169
    const v6, 0x800055

    .line 170
    .line 171
    .line 172
    invoke-direct {v2, v5, v4, v6}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    .line 173
    .line 174
    .line 175
    invoke-direct {p0, v7}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 176
    .line 177
    .line 178
    move-result v4

    .line 179
    invoke-direct {p0, v7}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 180
    .line 181
    .line 182
    move-result v5

    .line 183
    const/4 v6, 0x0

    .line 184
    invoke-virtual {v2, v6, v6, v4, v5}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v3, v1, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 188
    .line 189
    .line 190
    iput-object v3, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->bubbleRoot:Landroid/view/View;

    .line 191
    .line 192
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 197
    .line 198
    .line 199
    move-result-object v1

    .line 200
    iget v1, v1, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 201
    .line 202
    const/16 v2, 0x38

    .line 203
    .line 204
    invoke-direct {p0, v2}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 205
    .line 206
    .line 207
    move-result v4

    .line 208
    sub-int/2addr v1, v4

    .line 209
    if-gez v1, :cond_0

    .line 210
    .line 211
    move v1, v6

    .line 212
    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 213
    .line 214
    .line 215
    move-result-object v4

    .line 216
    invoke-virtual {v4}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 217
    .line 218
    .line 219
    move-result-object v4

    .line 220
    iget v4, v4, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 221
    .line 222
    invoke-direct {p0, v2}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 223
    .line 224
    .line 225
    move-result v5

    .line 226
    sub-int/2addr v4, v5

    .line 227
    const/16 v5, 0x30

    .line 228
    .line 229
    invoke-direct {p0, v5}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 230
    .line 231
    .line 232
    move-result v5

    .line 233
    sub-int/2addr v4, v5

    .line 234
    if-gez v4, :cond_1

    .line 235
    .line 236
    move v4, v6

    .line 237
    :cond_1
    invoke-direct {p0, v2}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 238
    .line 239
    .line 240
    move-result v5

    .line 241
    invoke-direct {p0, v2}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 242
    .line 243
    .line 244
    move-result v2

    .line 245
    if-eqz v0, :cond_2

    .line 246
    .line 247
    iget v7, v0, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 248
    .line 249
    goto :goto_0

    .line 250
    :cond_2
    move v7, v1

    .line 251
    :goto_0
    invoke-static {v7, v6, v1}, La/a;->u(III)I

    .line 252
    .line 253
    .line 254
    move-result v1

    .line 255
    if-eqz v0, :cond_3

    .line 256
    .line 257
    iget v0, v0, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 258
    .line 259
    goto :goto_1

    .line 260
    :cond_3
    move v0, v4

    .line 261
    :goto_1
    invoke-static {v0, v6, v4}, La/a;->u(III)I

    .line 262
    .line 263
    .line 264
    move-result v0

    .line 265
    invoke-direct {p0, v5, v2, v1, v0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->windowParams(IIII)Landroid/view/WindowManager$LayoutParams;

    .line 266
    .line 267
    .line 268
    move-result-object v0

    .line 269
    iput-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayParams:Landroid/view/WindowManager$LayoutParams;

    .line 270
    .line 271
    iget-object v1, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayWindow:Landroid/view/WindowManager;

    .line 272
    .line 273
    if-eqz v1, :cond_4

    .line 274
    .line 275
    invoke-interface {v1, v3, v0}, Landroid/view/ViewManager;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 276
    .line 277
    .line 278
    :cond_4
    new-instance v5, Lp1/e;

    .line 279
    .line 280
    const/4 v0, 0x2

    .line 281
    invoke-direct {v5, p0, v0}, Lp1/e;-><init>(Lcom/guild/glory/updated/dbs3/engine/BotService;I)V

    .line 282
    .line 283
    .line 284
    const/4 v7, 0x0

    .line 285
    const/4 v4, 0x0

    .line 286
    const/4 v6, 0x2

    .line 287
    move-object v2, p0

    .line 288
    invoke-static/range {v2 .. v7}, Lcom/guild/glory/updated/dbs3/engine/BotService;->makeDraggable$default(Lcom/guild/glory/updated/dbs3/engine/BotService;Landroid/view/View;Landroid/view/View;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)V

    .line 289
    .line 290
    .line 291
    return-void
.end method

.method private static final minimizeOverlay$lambda$40(Lcom/guild/glory/updated/dbs3/engine/BotService;)Lr1/m;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayParams:Landroid/view/WindowManager$LayoutParams;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->bubbleRoot:Landroid/view/View;

    .line 4
    .line 5
    invoke-direct {p0, v1}, Lcom/guild/glory/updated/dbs3/engine/BotService;->removeOverlayView(Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    iput-object v1, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->bubbleRoot:Landroid/view/View;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget v2, v0, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 14
    .line 15
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object v2, v1

    .line 21
    :goto_0
    if-eqz v0, :cond_1

    .line 22
    .line 23
    iget v0, v0, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 24
    .line 25
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    :cond_1
    invoke-direct {p0, v2, v1}, Lcom/guild/glory/updated/dbs3/engine/BotService;->showExpandedOverlay(Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 30
    .line 31
    .line 32
    sget-object p0, Lr1/m;->a:Lr1/m;

    .line 33
    .line 34
    return-object p0
.end method

.method private final overlayActionButton(Ljava/lang/String;IILkotlin/jvm/functions/Function0;)Landroid/widget/TextView;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "II",
            "Lkotlin/jvm/functions/Function0<",
            "Lr1/m;",
            ">;)",
            "Landroid/widget/TextView;"
        }
    .end annotation

    .line 1
    const/high16 v0, 0x41000000    # 8.0f

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {p0, p1, v0, p2, v1}, Lcom/guild/glory/updated/dbs3/engine/BotService;->label(Ljava/lang/String;FIZ)Landroid/widget/TextView;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    const/16 p2, 0x11

    .line 9
    .line 10
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setGravity(I)V

    .line 11
    .line 12
    .line 13
    const/16 p2, 0x9

    .line 14
    .line 15
    invoke-direct {p0, p2}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x7

    .line 20
    invoke-direct {p0, v1}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    invoke-direct {p0, p2}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 25
    .line 26
    .line 27
    move-result p2

    .line 28
    invoke-direct {p0, v1}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    invoke-virtual {p1, v0, v2, p2, v1}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 33
    .line 34
    .line 35
    const/16 v5, 0x8

    .line 36
    .line 37
    const/4 v6, 0x0

    .line 38
    const/4 v7, 0x4

    .line 39
    const/4 v8, 0x0

    .line 40
    move-object v3, p0

    .line 41
    move v4, p3

    .line 42
    invoke-static/range {v3 .. v8}, Lcom/guild/glory/updated/dbs3/engine/BotService;->surface$default(Lcom/guild/glory/updated/dbs3/engine/BotService;IILjava/lang/Integer;ILjava/lang/Object;)Landroid/graphics/drawable/GradientDrawable;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    invoke-virtual {p1, p2}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 47
    .line 48
    .line 49
    new-instance p2, Lp1/d;

    .line 50
    .line 51
    const/4 p3, 0x0

    .line 52
    invoke-direct {p2, p4, p3}, Lp1/d;-><init>(Lkotlin/jvm/functions/Function0;I)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 56
    .line 57
    .line 58
    return-object p1
.end method

.method private static final overlayActionButton$lambda$42$lambda$41(Lkotlin/jvm/functions/Function0;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-interface {p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final refreshOverlay()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayRoot:Landroid/view/View;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->bubbleRoot:Landroid/view/View;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    :cond_0
    iget-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayHandler:Landroid/os/Handler;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayPoll:Ljava/lang/Runnable;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayHandler:Landroid/os/Handler;

    .line 17
    .line 18
    iget-object v1, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayPoll:Ljava/lang/Runnable;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 21
    .line 22
    .line 23
    :cond_1
    return-void
.end method

.method private final removeOverlay()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayHandler:Landroid/os/Handler;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayPoll:Ljava/lang/Runnable;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayRoot:Landroid/view/View;

    .line 9
    .line 10
    invoke-direct {p0, v0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->removeOverlayView(Landroid/view/View;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->bubbleRoot:Landroid/view/View;

    .line 14
    .line 15
    invoke-direct {p0, v0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->removeOverlayView(Landroid/view/View;)V

    .line 16
    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    iput-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayRoot:Landroid/view/View;

    .line 20
    .line 21
    iput-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->bubbleRoot:Landroid/view/View;

    .line 22
    .line 23
    iput-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayParams:Landroid/view/WindowManager$LayoutParams;

    .line 24
    .line 25
    iput-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayMatches:Landroid/widget/TextView;

    .line 26
    .line 27
    iput-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayOnline:Landroid/widget/TextView;

    .line 28
    .line 29
    iput-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayUptime:Landroid/widget/TextView;

    .line 30
    .line 31
    iput-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayLog:Landroid/widget/TextView;

    .line 32
    .line 33
    iput-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayStatus:Landroid/widget/TextView;

    .line 34
    .line 35
    return-void
.end method

.method private final removeOverlayView(Landroid/view/View;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    :try_start_0
    iget-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayWindow:Landroid/view/WindowManager;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0, p1}, Landroid/view/ViewManager;->removeView(Landroid/view/View;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    .line 10
    :catchall_0
    :cond_0
    return-void
.end method

.method private final requestGracefulStop()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->stopRequested:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->stopRequested:Z

    .line 8
    .line 9
    sget-object v0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->Companion:Lp1/F;

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const-string v2, "getApplicationContext(...)"

    .line 16
    .line 17
    invoke-static {v1, v2}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lp1/F;->a(Landroid/content/Context;)Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->gracefulStop()V

    .line 25
    .line 26
    .line 27
    sget-object v0, Lp1/u;->f:Lp1/u;

    .line 28
    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-virtual {v0}, Lp1/u;->d()V

    .line 32
    .line 33
    .line 34
    :cond_1
    const-string v0, "Finishing live matches before stop\u2026"

    .line 35
    .line 36
    sput-object v0, Lcom/guild/glory/updated/dbs3/engine/BotService;->statsLine:Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->updateNotification()V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayHandler:Landroid/os/Handler;

    .line 42
    .line 43
    iget-object v1, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->stopWatch:Ljava/lang/Runnable;

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 46
    .line 47
    .line 48
    iget-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayHandler:Landroid/os/Handler;

    .line 49
    .line 50
    iget-object v1, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->stopWatch:Ljava/lang/Runnable;

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method private final restartFromOverlay()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->activeGuildId:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, LL1/g;->v0(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    sget-object v0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->Companion:Lp1/F;

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const-string v2, "getApplicationContext(...)"

    .line 17
    .line 18
    invoke-static {v1, v2}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Lp1/F;->a(Landroid/content/Context;)Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const/4 v1, 0x1

    .line 26
    const/4 v2, 0x0

    .line 27
    invoke-static {v0, v2, v1, v2}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->start$default(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;Ljava/lang/String;ILjava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 31
    .line 32
    .line 33
    move-result-wide v0

    .line 34
    iput-wide v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayStartedAt:J

    .line 35
    .line 36
    invoke-direct {p0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->refreshOverlay()V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method private final scheduleAccessCheck()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->accessHandler:Landroid/os/Handler;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->accessTask:Ljava/lang/Runnable;

    .line 4
    .line 5
    const-wide/32 v2, 0x493e0

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private final showExpandedOverlay(Ljava/lang/Integer;Ljava/lang/Integer;)V
    .locals 20

    .line 1
    move-object/from16 v7, p0

    .line 2
    .line 3
    invoke-static/range {p0 .. p0}, Landroid/provider/Settings;->canDrawOverlays(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_7

    .line 8
    .line 9
    iget-object v0, v7, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayRoot:Landroid/view/View;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto/16 :goto_2

    .line 14
    .line 15
    :cond_0
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget v8, v0, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 24
    .line 25
    const/16 v0, 0x148

    .line 26
    .line 27
    invoke-direct {v7, v0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    const/16 v9, 0x10

    .line 32
    .line 33
    invoke-direct {v7, v9}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    sub-int v1, v8, v1

    .line 38
    .line 39
    const/16 v10, 0xb4

    .line 40
    .line 41
    invoke-direct {v7, v10}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-ge v1, v2, :cond_1

    .line 46
    .line 47
    move v1, v2

    .line 48
    :cond_1
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 49
    .line 50
    .line 51
    move-result v11

    .line 52
    new-instance v12, Landroid/widget/LinearLayout;

    .line 53
    .line 54
    invoke-direct {v12, v7}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 55
    .line 56
    .line 57
    const/4 v13, 0x1

    .line 58
    invoke-virtual {v12, v13}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 59
    .line 60
    .line 61
    const/16 v0, 0xc

    .line 62
    .line 63
    invoke-direct {v7, v0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    const/16 v2, 0xa

    .line 68
    .line 69
    invoke-direct {v7, v2}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    invoke-direct {v7, v0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    invoke-direct {v7, v2}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    invoke-virtual {v12, v1, v3, v0, v2}, Landroid/view/View;->setPadding(IIII)V

    .line 82
    .line 83
    .line 84
    const v0, -0xd5cab8

    .line 85
    .line 86
    .line 87
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    const v1, -0xefeadf

    .line 92
    .line 93
    .line 94
    invoke-direct {v7, v1, v9, v0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->surface(IILjava/lang/Integer;)Landroid/graphics/drawable/GradientDrawable;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-virtual {v12, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 99
    .line 100
    .line 101
    const/16 v0, 0xe

    .line 102
    .line 103
    invoke-direct {v7, v0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    int-to-float v0, v0

    .line 108
    invoke-virtual {v12, v0}, Landroid/view/View;->setElevation(F)V

    .line 109
    .line 110
    .line 111
    new-instance v14, Landroid/widget/LinearLayout;

    .line 112
    .line 113
    invoke-direct {v14, v7}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 114
    .line 115
    .line 116
    const/4 v15, 0x0

    .line 117
    invoke-virtual {v14, v15}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v14, v9}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 121
    .line 122
    .line 123
    new-instance v0, Landroid/widget/ImageView;

    .line 124
    .line 125
    invoke-direct {v0, v7}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 126
    .line 127
    .line 128
    sget v1, Lcom/guild/glory/updated/dbs3/R$drawable;->guild_glory_logo:I

    .line 129
    .line 130
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 131
    .line 132
    .line 133
    sget-object v1, Landroid/widget/ImageView$ScaleType;->FIT_CENTER:Landroid/widget/ImageView$ScaleType;

    .line 134
    .line 135
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 136
    .line 137
    .line 138
    const v1, -0xc5b9a5

    .line 139
    .line 140
    .line 141
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    const v2, -0xf6f4f0

    .line 146
    .line 147
    .line 148
    invoke-direct {v7, v2, v1}, Lcom/guild/glory/updated/dbs3/engine/BotService;->circleSurface(ILjava/lang/Integer;)Landroid/graphics/drawable/GradientDrawable;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    invoke-virtual {v0, v1}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v0, v13}, Landroid/view/View;->setClipToOutline(Z)V

    .line 156
    .line 157
    .line 158
    const/4 v6, 0x2

    .line 159
    invoke-direct {v7, v6}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 160
    .line 161
    .line 162
    move-result v1

    .line 163
    invoke-direct {v7, v6}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 164
    .line 165
    .line 166
    move-result v2

    .line 167
    invoke-direct {v7, v6}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 168
    .line 169
    .line 170
    move-result v3

    .line 171
    invoke-direct {v7, v6}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 172
    .line 173
    .line 174
    move-result v4

    .line 175
    invoke-virtual {v0, v1, v2, v3, v4}, Landroid/view/View;->setPadding(IIII)V

    .line 176
    .line 177
    .line 178
    const-string v1, "Guild Glory logo"

    .line 179
    .line 180
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 181
    .line 182
    .line 183
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    .line 184
    .line 185
    const/16 v5, 0x22

    .line 186
    .line 187
    invoke-direct {v7, v5}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 188
    .line 189
    .line 190
    move-result v2

    .line 191
    invoke-direct {v7, v5}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 192
    .line 193
    .line 194
    move-result v3

    .line 195
    invoke-direct {v1, v2, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {v14, v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 199
    .line 200
    .line 201
    new-instance v4, Landroid/widget/LinearLayout;

    .line 202
    .line 203
    invoke-direct {v4, v7}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {v4, v13}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 207
    .line 208
    .line 209
    const/16 v0, 0x9

    .line 210
    .line 211
    invoke-direct {v7, v0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    invoke-virtual {v4, v0, v15, v15, v15}, Landroid/view/View;->setPadding(IIII)V

    .line 216
    .line 217
    .line 218
    const-string v0, "Guild Glory Pro Max"

    .line 219
    .line 220
    const/high16 v1, 0x41400000    # 12.0f

    .line 221
    .line 222
    const/4 v3, -0x1

    .line 223
    invoke-direct {v7, v0, v1, v3, v13}, Lcom/guild/glory/updated/dbs3/engine/BotService;->label(Ljava/lang/String;FIZ)Landroid/widget/TextView;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    invoke-virtual {v4, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 228
    .line 229
    .line 230
    const v16, -0xb72a69

    .line 231
    .line 232
    .line 233
    const/16 v17, 0x0

    .line 234
    .line 235
    const-string v1, "\u25cf Engine running"

    .line 236
    .line 237
    const/high16 v2, 0x41100000    # 9.0f

    .line 238
    .line 239
    const/16 v18, 0x8

    .line 240
    .line 241
    const/16 v19, 0x0

    .line 242
    .line 243
    move-object/from16 v0, p0

    .line 244
    .line 245
    move v10, v3

    .line 246
    move/from16 v3, v16

    .line 247
    .line 248
    move-object v9, v4

    .line 249
    move/from16 v4, v17

    .line 250
    .line 251
    move/from16 v5, v18

    .line 252
    .line 253
    move-object/from16 v6, v19

    .line 254
    .line 255
    invoke-static/range {v0 .. v6}, Lcom/guild/glory/updated/dbs3/engine/BotService;->label$default(Lcom/guild/glory/updated/dbs3/engine/BotService;Ljava/lang/String;FIZILjava/lang/Object;)Landroid/widget/TextView;

    .line 256
    .line 257
    .line 258
    move-result-object v0

    .line 259
    iput-object v0, v7, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayStatus:Landroid/widget/TextView;

    .line 260
    .line 261
    invoke-virtual {v9, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 262
    .line 263
    .line 264
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    .line 265
    .line 266
    const/4 v6, -0x2

    .line 267
    const/high16 v5, 0x3f800000    # 1.0f

    .line 268
    .line 269
    invoke-direct {v0, v15, v6, v5}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 270
    .line 271
    .line 272
    invoke-virtual {v14, v9, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 273
    .line 274
    .line 275
    const v0, -0x635540

    .line 276
    .line 277
    .line 278
    const-string v1, "\u283f"

    .line 279
    .line 280
    const/high16 v2, 0x41a00000    # 20.0f

    .line 281
    .line 282
    invoke-direct {v7, v1, v2, v0, v13}, Lcom/guild/glory/updated/dbs3/engine/BotService;->label(Ljava/lang/String;FIZ)Landroid/widget/TextView;

    .line 283
    .line 284
    .line 285
    move-result-object v0

    .line 286
    const/16 v9, 0x11

    .line 287
    .line 288
    invoke-virtual {v0, v9}, Landroid/widget/TextView;->setGravity(I)V

    .line 289
    .line 290
    .line 291
    const/16 v4, 0x8

    .line 292
    .line 293
    invoke-direct {v7, v4}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 294
    .line 295
    .line 296
    move-result v1

    .line 297
    invoke-virtual {v0, v1, v15, v15, v15}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 298
    .line 299
    .line 300
    invoke-virtual {v14, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 301
    .line 302
    .line 303
    invoke-virtual {v12, v14}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 304
    .line 305
    .line 306
    const/16 v17, 0x0

    .line 307
    .line 308
    const/4 v3, 0x0

    .line 309
    const/16 v18, 0x4

    .line 310
    .line 311
    move-object/from16 v0, p0

    .line 312
    .line 313
    move-object v1, v14

    .line 314
    move-object v2, v12

    .line 315
    move v14, v4

    .line 316
    move/from16 v4, v18

    .line 317
    .line 318
    move-object/from16 v5, v17

    .line 319
    .line 320
    invoke-static/range {v0 .. v5}, Lcom/guild/glory/updated/dbs3/engine/BotService;->makeDraggable$default(Lcom/guild/glory/updated/dbs3/engine/BotService;Landroid/view/View;Landroid/view/View;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)V

    .line 321
    .line 322
    .line 323
    const v3, -0x493f30

    .line 324
    .line 325
    .line 326
    const/4 v4, 0x0

    .line 327
    const-string v1, "\u25cf  Waiting for live logs\u2026"

    .line 328
    .line 329
    const/high16 v2, 0x41100000    # 9.0f

    .line 330
    .line 331
    const/16 v5, 0x8

    .line 332
    .line 333
    move-object/from16 v6, v17

    .line 334
    .line 335
    invoke-static/range {v0 .. v6}, Lcom/guild/glory/updated/dbs3/engine/BotService;->label$default(Lcom/guild/glory/updated/dbs3/engine/BotService;Ljava/lang/String;FIZILjava/lang/Object;)Landroid/widget/TextView;

    .line 336
    .line 337
    .line 338
    move-result-object v6

    .line 339
    invoke-virtual {v6, v13}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 340
    .line 341
    .line 342
    sget-object v0, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    .line 343
    .line 344
    invoke-virtual {v6, v0}, Landroid/widget/TextView;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    .line 345
    .line 346
    .line 347
    invoke-direct {v7, v14}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 348
    .line 349
    .line 350
    move-result v0

    .line 351
    const/4 v5, 0x7

    .line 352
    invoke-direct {v7, v5}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 353
    .line 354
    .line 355
    move-result v1

    .line 356
    invoke-direct {v7, v14}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 357
    .line 358
    .line 359
    move-result v2

    .line 360
    invoke-direct {v7, v5}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 361
    .line 362
    .line 363
    move-result v3

    .line 364
    invoke-virtual {v6, v0, v1, v2, v3}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 365
    .line 366
    .line 367
    const/16 v2, 0x8

    .line 368
    .line 369
    const/4 v3, 0x0

    .line 370
    const v1, -0xe8e1d5

    .line 371
    .line 372
    .line 373
    const/4 v4, 0x4

    .line 374
    move-object/from16 v0, p0

    .line 375
    .line 376
    move v13, v5

    .line 377
    move-object/from16 v5, v17

    .line 378
    .line 379
    invoke-static/range {v0 .. v5}, Lcom/guild/glory/updated/dbs3/engine/BotService;->surface$default(Lcom/guild/glory/updated/dbs3/engine/BotService;IILjava/lang/Integer;ILjava/lang/Object;)Landroid/graphics/drawable/GradientDrawable;

    .line 380
    .line 381
    .line 382
    move-result-object v0

    .line 383
    invoke-virtual {v6, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 384
    .line 385
    .line 386
    iput-object v6, v7, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayLog:Landroid/widget/TextView;

    .line 387
    .line 388
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    .line 389
    .line 390
    const/16 v1, 0x1c

    .line 391
    .line 392
    invoke-direct {v7, v1}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 393
    .line 394
    .line 395
    move-result v1

    .line 396
    invoke-direct {v0, v10, v1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 397
    .line 398
    .line 399
    invoke-direct {v7, v14}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 400
    .line 401
    .line 402
    move-result v1

    .line 403
    invoke-direct {v7, v13}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 404
    .line 405
    .line 406
    move-result v2

    .line 407
    invoke-virtual {v0, v15, v1, v15, v2}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    .line 408
    .line 409
    .line 410
    invoke-virtual {v12, v6, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 411
    .line 412
    .line 413
    new-instance v0, Landroid/widget/LinearLayout;

    .line 414
    .line 415
    invoke-direct {v0, v7}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 416
    .line 417
    .line 418
    invoke-virtual {v0, v15}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 419
    .line 420
    .line 421
    invoke-virtual {v0, v9}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 422
    .line 423
    .line 424
    const-string v1, "0\nMatches done"

    .line 425
    .line 426
    const/high16 v2, 0x41100000    # 9.0f

    .line 427
    .line 428
    const v3, -0x18130c

    .line 429
    .line 430
    .line 431
    const/4 v4, 0x1

    .line 432
    invoke-direct {v7, v1, v2, v3, v4}, Lcom/guild/glory/updated/dbs3/engine/BotService;->label(Ljava/lang/String;FIZ)Landroid/widget/TextView;

    .line 433
    .line 434
    .line 435
    move-result-object v5

    .line 436
    iput-object v5, v7, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayMatches:Landroid/widget/TextView;

    .line 437
    .line 438
    const-string v5, "0/0\nOnline"

    .line 439
    .line 440
    invoke-direct {v7, v5, v2, v3, v4}, Lcom/guild/glory/updated/dbs3/engine/BotService;->label(Ljava/lang/String;FIZ)Landroid/widget/TextView;

    .line 441
    .line 442
    .line 443
    move-result-object v6

    .line 444
    iput-object v6, v7, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayOnline:Landroid/widget/TextView;

    .line 445
    .line 446
    const-string v6, "00:00\nUptime"

    .line 447
    .line 448
    invoke-direct {v7, v6, v2, v3, v4}, Lcom/guild/glory/updated/dbs3/engine/BotService;->label(Ljava/lang/String;FIZ)Landroid/widget/TextView;

    .line 449
    .line 450
    .line 451
    move-result-object v2

    .line 452
    iput-object v2, v7, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayUptime:Landroid/widget/TextView;

    .line 453
    .line 454
    iget-object v2, v7, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayMatches:Landroid/widget/TextView;

    .line 455
    .line 456
    invoke-static {v2}, LD1/i;->b(Ljava/lang/Object;)V

    .line 457
    .line 458
    .line 459
    iget-object v3, v7, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayOnline:Landroid/widget/TextView;

    .line 460
    .line 461
    invoke-static {v3}, LD1/i;->b(Ljava/lang/Object;)V

    .line 462
    .line 463
    .line 464
    iget-object v4, v7, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayUptime:Landroid/widget/TextView;

    .line 465
    .line 466
    invoke-static {v4}, LD1/i;->b(Ljava/lang/Object;)V

    .line 467
    .line 468
    .line 469
    invoke-static {v7, v1}, Lcom/guild/glory/updated/dbs3/engine/BotService;->showExpandedOverlay$metric(Lcom/guild/glory/updated/dbs3/engine/BotService;Ljava/lang/String;)Landroid/widget/LinearLayout;

    .line 470
    .line 471
    .line 472
    move-result-object v1

    .line 473
    invoke-virtual {v1}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 474
    .line 475
    .line 476
    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 477
    .line 478
    .line 479
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    .line 480
    .line 481
    const/16 v9, 0x22

    .line 482
    .line 483
    invoke-direct {v7, v9}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 484
    .line 485
    .line 486
    move-result v13

    .line 487
    const/high16 v10, 0x3f800000    # 1.0f

    .line 488
    .line 489
    invoke-direct {v2, v15, v13, v10}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 490
    .line 491
    .line 492
    const/4 v13, 0x4

    .line 493
    invoke-direct {v7, v13}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 494
    .line 495
    .line 496
    move-result v14

    .line 497
    invoke-virtual {v2, v15, v15, v14, v15}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    .line 498
    .line 499
    .line 500
    invoke-virtual {v0, v1, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 501
    .line 502
    .line 503
    invoke-static {v7, v5}, Lcom/guild/glory/updated/dbs3/engine/BotService;->showExpandedOverlay$metric(Lcom/guild/glory/updated/dbs3/engine/BotService;Ljava/lang/String;)Landroid/widget/LinearLayout;

    .line 504
    .line 505
    .line 506
    move-result-object v1

    .line 507
    invoke-virtual {v1}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 508
    .line 509
    .line 510
    invoke-virtual {v1, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 511
    .line 512
    .line 513
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    .line 514
    .line 515
    invoke-direct {v7, v9}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 516
    .line 517
    .line 518
    move-result v3

    .line 519
    invoke-direct {v2, v15, v3, v10}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 520
    .line 521
    .line 522
    const/4 v3, 0x2

    .line 523
    invoke-direct {v7, v3}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 524
    .line 525
    .line 526
    move-result v5

    .line 527
    invoke-direct {v7, v3}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 528
    .line 529
    .line 530
    move-result v3

    .line 531
    invoke-virtual {v2, v5, v15, v3, v15}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    .line 532
    .line 533
    .line 534
    invoke-virtual {v0, v1, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 535
    .line 536
    .line 537
    invoke-static {v7, v6}, Lcom/guild/glory/updated/dbs3/engine/BotService;->showExpandedOverlay$metric(Lcom/guild/glory/updated/dbs3/engine/BotService;Ljava/lang/String;)Landroid/widget/LinearLayout;

    .line 538
    .line 539
    .line 540
    move-result-object v1

    .line 541
    invoke-virtual {v1}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 542
    .line 543
    .line 544
    invoke-virtual {v1, v4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 545
    .line 546
    .line 547
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    .line 548
    .line 549
    invoke-direct {v7, v9}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 550
    .line 551
    .line 552
    move-result v3

    .line 553
    invoke-direct {v2, v15, v3, v10}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 554
    .line 555
    .line 556
    invoke-direct {v7, v13}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 557
    .line 558
    .line 559
    move-result v3

    .line 560
    invoke-virtual {v2, v3, v15, v15, v15}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    .line 561
    .line 562
    .line 563
    invoke-virtual {v0, v1, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 564
    .line 565
    .line 566
    invoke-virtual {v12, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 567
    .line 568
    .line 569
    new-instance v0, Landroid/widget/LinearLayout;

    .line 570
    .line 571
    invoke-direct {v0, v7}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 572
    .line 573
    .line 574
    invoke-virtual {v0, v15}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 575
    .line 576
    .line 577
    const/16 v1, 0x10

    .line 578
    .line 579
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 580
    .line 581
    .line 582
    const/16 v1, 0x8

    .line 583
    .line 584
    invoke-direct {v7, v1}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 585
    .line 586
    .line 587
    move-result v1

    .line 588
    invoke-virtual {v0, v15, v1, v15, v15}, Landroid/view/View;->setPadding(IIII)V

    .line 589
    .line 590
    .line 591
    const v1, -0xb72a69

    .line 592
    .line 593
    .line 594
    const-string v2, "\u25cf LIVE"

    .line 595
    .line 596
    const/high16 v3, 0x41000000    # 8.0f

    .line 597
    .line 598
    const/4 v4, 0x1

    .line 599
    invoke-direct {v7, v2, v3, v1, v4}, Lcom/guild/glory/updated/dbs3/engine/BotService;->label(Ljava/lang/String;FIZ)Landroid/widget/TextView;

    .line 600
    .line 601
    .line 602
    move-result-object v1

    .line 603
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    .line 604
    .line 605
    const/4 v3, -0x2

    .line 606
    invoke-direct {v2, v15, v3, v10}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 607
    .line 608
    .line 609
    invoke-virtual {v0, v1, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 610
    .line 611
    .line 612
    new-instance v1, Lp1/e;

    .line 613
    .line 614
    const/4 v2, 0x0

    .line 615
    invoke-direct {v1, v7, v2}, Lp1/e;-><init>(Lcom/guild/glory/updated/dbs3/engine/BotService;I)V

    .line 616
    .line 617
    .line 618
    const v2, -0x1b150d

    .line 619
    .line 620
    .line 621
    const v4, -0xdfd5c6

    .line 622
    .line 623
    .line 624
    const-string v5, "MINIMIZE"

    .line 625
    .line 626
    invoke-direct {v7, v5, v2, v4, v1}, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayActionButton(Ljava/lang/String;IILkotlin/jvm/functions/Function0;)Landroid/widget/TextView;

    .line 627
    .line 628
    .line 629
    move-result-object v1

    .line 630
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 631
    .line 632
    .line 633
    new-instance v1, Lp1/e;

    .line 634
    .line 635
    const/4 v2, 0x1

    .line 636
    invoke-direct {v1, v7, v2}, Lp1/e;-><init>(Lcom/guild/glory/updated/dbs3/engine/BotService;I)V

    .line 637
    .line 638
    .line 639
    const-string v2, "STOP"

    .line 640
    .line 641
    const v4, -0x47bfb0

    .line 642
    .line 643
    .line 644
    const/4 v5, -0x1

    .line 645
    invoke-direct {v7, v2, v5, v4, v1}, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayActionButton(Ljava/lang/String;IILkotlin/jvm/functions/Function0;)Landroid/widget/TextView;

    .line 646
    .line 647
    .line 648
    move-result-object v1

    .line 649
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    .line 650
    .line 651
    invoke-direct {v2, v3, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 652
    .line 653
    .line 654
    const/4 v4, 0x6

    .line 655
    invoke-direct {v7, v4}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 656
    .line 657
    .line 658
    move-result v4

    .line 659
    invoke-virtual {v2, v4, v15, v15, v15}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    .line 660
    .line 661
    .line 662
    invoke-virtual {v0, v1, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 663
    .line 664
    .line 665
    invoke-virtual {v12, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 666
    .line 667
    .line 668
    const-string v0, "window"

    .line 669
    .line 670
    invoke-virtual {v7, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 671
    .line 672
    .line 673
    move-result-object v0

    .line 674
    const-string v1, "null cannot be cast to non-null type android.view.WindowManager"

    .line 675
    .line 676
    invoke-static {v0, v1}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 677
    .line 678
    .line 679
    check-cast v0, Landroid/view/WindowManager;

    .line 680
    .line 681
    iput-object v0, v7, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayWindow:Landroid/view/WindowManager;

    .line 682
    .line 683
    iput-object v12, v7, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayRoot:Landroid/view/View;

    .line 684
    .line 685
    sub-int v0, v8, v11

    .line 686
    .line 687
    if-gez v0, :cond_2

    .line 688
    .line 689
    move v0, v15

    .line 690
    :cond_2
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 691
    .line 692
    .line 693
    move-result-object v1

    .line 694
    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 695
    .line 696
    .line 697
    move-result-object v1

    .line 698
    iget v1, v1, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 699
    .line 700
    const/16 v2, 0xb4

    .line 701
    .line 702
    invoke-direct {v7, v2}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 703
    .line 704
    .line 705
    move-result v2

    .line 706
    sub-int v2, v1, v2

    .line 707
    .line 708
    if-gez v2, :cond_3

    .line 709
    .line 710
    move v2, v15

    .line 711
    :cond_3
    if-eqz p2, :cond_4

    .line 712
    .line 713
    invoke-virtual/range {p2 .. p2}, Ljava/lang/Integer;->intValue()I

    .line 714
    .line 715
    .line 716
    move-result v4

    .line 717
    goto :goto_0

    .line 718
    :cond_4
    int-to-float v4, v1

    .line 719
    const v5, 0x3ec28f5c    # 0.38f

    .line 720
    .line 721
    .line 722
    mul-float/2addr v4, v5

    .line 723
    float-to-int v4, v4

    .line 724
    :goto_0
    invoke-static {v4, v15, v2}, La/a;->u(III)I

    .line 725
    .line 726
    .line 727
    move-result v2

    .line 728
    if-eqz p1, :cond_5

    .line 729
    .line 730
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Integer;->intValue()I

    .line 731
    .line 732
    .line 733
    move-result v4

    .line 734
    goto :goto_1

    .line 735
    :cond_5
    div-int/lit8 v4, v0, 0x2

    .line 736
    .line 737
    :goto_1
    invoke-static {v4, v15, v0}, La/a;->u(III)I

    .line 738
    .line 739
    .line 740
    move-result v0

    .line 741
    invoke-direct {v7, v11, v3, v0, v2}, Lcom/guild/glory/updated/dbs3/engine/BotService;->windowParams(IIII)Landroid/view/WindowManager$LayoutParams;

    .line 742
    .line 743
    .line 744
    move-result-object v0

    .line 745
    iput-object v0, v7, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayParams:Landroid/view/WindowManager$LayoutParams;

    .line 746
    .line 747
    iget-object v2, v7, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayWindow:Landroid/view/WindowManager;

    .line 748
    .line 749
    if-eqz v2, :cond_6

    .line 750
    .line 751
    invoke-interface {v2, v12, v0}, Landroid/view/ViewManager;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 752
    .line 753
    .line 754
    :cond_6
    new-instance v0, Lp1/f;

    .line 755
    .line 756
    invoke-direct {v0, v7, v12, v8, v1}, Lp1/f;-><init>(Lcom/guild/glory/updated/dbs3/engine/BotService;Landroid/widget/LinearLayout;II)V

    .line 757
    .line 758
    .line 759
    invoke-virtual {v12, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 760
    .line 761
    .line 762
    invoke-direct/range {p0 .. p0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->refreshOverlay()V

    .line 763
    .line 764
    .line 765
    :cond_7
    :goto_2
    return-void
.end method

.method public static synthetic showExpandedOverlay$default(Lcom/guild/glory/updated/dbs3/engine/BotService;Ljava/lang/Integer;Ljava/lang/Integer;ILjava/lang/Object;)V
    .locals 1

    .line 1
    and-int/lit8 p4, p3, 0x1

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p4, :cond_0

    .line 5
    .line 6
    move-object p1, v0

    .line 7
    :cond_0
    and-int/lit8 p3, p3, 0x2

    .line 8
    .line 9
    if-eqz p3, :cond_1

    .line 10
    .line 11
    move-object p2, v0

    .line 12
    :cond_1
    invoke-direct {p0, p1, p2}, Lcom/guild/glory/updated/dbs3/engine/BotService;->showExpandedOverlay(Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private static final showExpandedOverlay$lambda$31(Lcom/guild/glory/updated/dbs3/engine/BotService;)Lr1/m;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->minimizeOverlay()V

    .line 2
    .line 3
    .line 4
    sget-object p0, Lr1/m;->a:Lr1/m;

    .line 5
    .line 6
    return-object p0
.end method

.method private static final showExpandedOverlay$lambda$32(Lcom/guild/glory/updated/dbs3/engine/BotService;)Lr1/m;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->stopFromOverlay()V

    .line 2
    .line 3
    .line 4
    sget-object p0, Lr1/m;->a:Lr1/m;

    .line 5
    .line 6
    return-object p0
.end method

.method private static final showExpandedOverlay$lambda$34(Lcom/guild/glory/updated/dbs3/engine/BotService;Landroid/widget/LinearLayout;II)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayParams:Landroid/view/WindowManager$LayoutParams;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    iget-object v1, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayRoot:Landroid/view/View;

    .line 6
    .line 7
    if-ne v1, p1, :cond_3

    .line 8
    .line 9
    iget v1, v0, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    sub-int/2addr p2, v2

    .line 16
    const/4 v2, 0x0

    .line 17
    if-gez p2, :cond_0

    .line 18
    .line 19
    move p2, v2

    .line 20
    :cond_0
    invoke-static {v1, v2, p2}, La/a;->u(III)I

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    iget v1, v0, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 25
    .line 26
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    sub-int/2addr p3, v3

    .line 31
    if-gez p3, :cond_1

    .line 32
    .line 33
    move p3, v2

    .line 34
    :cond_1
    invoke-static {v1, v2, p3}, La/a;->u(III)I

    .line 35
    .line 36
    .line 37
    move-result p3

    .line 38
    iget v1, v0, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 39
    .line 40
    if-ne p2, v1, :cond_2

    .line 41
    .line 42
    iget v1, v0, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 43
    .line 44
    if-eq p3, v1, :cond_3

    .line 45
    .line 46
    :cond_2
    iput p2, v0, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 47
    .line 48
    iput p3, v0, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 49
    .line 50
    :try_start_0
    iget-object p0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayWindow:Landroid/view/WindowManager;

    .line 51
    .line 52
    if-eqz p0, :cond_3

    .line 53
    .line 54
    invoke-interface {p0, p1, v0}, Landroid/view/ViewManager;->updateViewLayout(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 55
    .line 56
    .line 57
    :catchall_0
    :cond_3
    return-void
.end method

.method private static final showExpandedOverlay$metric(Lcom/guild/glory/updated/dbs3/engine/BotService;Ljava/lang/String;)Landroid/widget/LinearLayout;
    .locals 6

    .line 1
    new-instance v0, Landroid/widget/LinearLayout;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 8
    .line 9
    .line 10
    const/16 v2, 0x11

    .line 11
    .line 12
    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 13
    .line 14
    .line 15
    const v2, -0xd8cdb9

    .line 16
    .line 17
    .line 18
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    const v3, -0xe8e1d5

    .line 23
    .line 24
    .line 25
    const/16 v4, 0x9

    .line 26
    .line 27
    invoke-direct {p0, v3, v4, v2}, Lcom/guild/glory/updated/dbs3/engine/BotService;->surface(IILjava/lang/Integer;)Landroid/graphics/drawable/GradientDrawable;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v0, v2}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 32
    .line 33
    .line 34
    const/4 v2, 0x5

    .line 35
    invoke-direct {p0, v2}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    invoke-direct {p0, v2}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    invoke-direct {p0, v2}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    invoke-direct {p0, v2}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    invoke-virtual {v0, v3, v4, v5, v2}, Landroid/view/View;->setPadding(IIII)V

    .line 52
    .line 53
    .line 54
    const/high16 v2, 0x41100000    # 9.0f

    .line 55
    .line 56
    const v3, -0x18130c

    .line 57
    .line 58
    .line 59
    invoke-direct {p0, p1, v2, v3, v1}, Lcom/guild/glory/updated/dbs3/engine/BotService;->label(Ljava/lang/String;FIZ)Landroid/widget/TextView;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    .line 64
    .line 65
    const/16 v2, 0x22

    .line 66
    .line 67
    invoke-direct {p0, v2}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 68
    .line 69
    .line 70
    move-result p0

    .line 71
    const/4 v2, -0x1

    .line 72
    invoke-direct {v1, v2, p0}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0, p1, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 76
    .line 77
    .line 78
    return-object v0
.end method

.method private final stopFromOverlay()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->requestGracefulStop()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final surface(IILjava/lang/Integer;)Landroid/graphics/drawable/GradientDrawable;
    .locals 1

    .line 1
    new-instance v0, Landroid/graphics/drawable/GradientDrawable;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 7
    .line 8
    .line 9
    invoke-direct {p0, p2}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    int-to-float p1, p1

    .line 14
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 15
    .line 16
    .line 17
    if-eqz p3, :cond_0

    .line 18
    .line 19
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    const/4 p2, 0x1

    .line 24
    invoke-direct {p0, p2}, Lcom/guild/glory/updated/dbs3/engine/BotService;->dp(I)I

    .line 25
    .line 26
    .line 27
    move-result p2

    .line 28
    invoke-virtual {v0, p2, p1}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-object v0
.end method

.method public static synthetic surface$default(Lcom/guild/glory/updated/dbs3/engine/BotService;IILjava/lang/Integer;ILjava/lang/Object;)Landroid/graphics/drawable/GradientDrawable;
    .locals 0

    .line 1
    and-int/lit8 p4, p4, 0x4

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lcom/guild/glory/updated/dbs3/engine/BotService;->surface(IILjava/lang/Integer;)Landroid/graphics/drawable/GradientDrawable;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private final windowParams(IIII)Landroid/view/WindowManager$LayoutParams;
    .locals 7

    .line 1
    new-instance v6, Landroid/view/WindowManager$LayoutParams;

    .line 2
    .line 3
    const/16 v4, 0x8

    .line 4
    .line 5
    const/4 v5, -0x3

    .line 6
    const/16 v3, 0x7f6

    .line 7
    .line 8
    move-object v0, v6

    .line 9
    move v1, p1

    .line 10
    move v2, p2

    .line 11
    invoke-direct/range {v0 .. v5}, Landroid/view/WindowManager$LayoutParams;-><init>(IIIII)V

    .line 12
    .line 13
    .line 14
    const p1, 0x800033

    .line 15
    .line 16
    .line 17
    iput p1, v6, Landroid/view/WindowManager$LayoutParams;->gravity:I

    .line 18
    .line 19
    iput p3, v6, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 20
    .line 21
    iput p4, v6, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 22
    .line 23
    return-object v6
.end method


# virtual methods
.method public onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public onCreate()V
    .locals 4

    .line 1
    invoke-super {p0}, Landroid/app/Service;->onCreate()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    sput-boolean v0, Lcom/guild/glory/updated/dbs3/engine/BotService;->running:Z

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->createChannel()V

    .line 8
    .line 9
    .line 10
    const-string v0, "Initializing\u2026"

    .line 11
    .line 12
    invoke-direct {p0, v0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->buildNotification(Ljava/lang/String;)Landroid/app/Notification;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const/16 v1, 0x3e9

    .line 17
    .line 18
    invoke-virtual {p0, v1, v0}, Landroid/app/Service;->startForeground(ILandroid/app/Notification;)V

    .line 19
    .line 20
    .line 21
    invoke-static {}, Lp1/r;->g()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    invoke-static {}, Lp1/r;->j()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    iget-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->guardHandler:Landroid/os/Handler;

    .line 35
    .line 36
    iget-object v1, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->guardTask:Ljava/lang/Runnable;

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->accessHandler:Landroid/os/Handler;

    .line 42
    .line 43
    iget-object v1, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->accessTask:Ljava/lang/Runnable;

    .line 44
    .line 45
    const-wide/32 v2, 0x493e0

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_1
    :goto_0
    sget-object v0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->Companion:Lp1/F;

    .line 53
    .line 54
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    .line 56
    .line 57
    invoke-static {}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->access$getInstance$cp()Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    if-eqz v0, :cond_2

    .line 62
    .line 63
    invoke-virtual {v0}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->forceStop()V

    .line 64
    .line 65
    .line 66
    :cond_2
    sget-object v0, Lp1/u;->f:Lp1/u;

    .line 67
    .line 68
    if-eqz v0, :cond_3

    .line 69
    .line 70
    invoke-virtual {v0}, Lp1/u;->d()V

    .line 71
    .line 72
    .line 73
    :cond_3
    invoke-virtual {p0}, Landroid/app/Service;->stopSelf()V

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->guardHandler:Landroid/os/Handler;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->guardTask:Ljava/lang/Runnable;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->accessHandler:Landroid/os/Handler;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->accessTask:Ljava/lang/Runnable;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayHandler:Landroid/os/Handler;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayPoll:Ljava/lang/Runnable;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayHandler:Landroid/os/Handler;

    .line 23
    .line 24
    iget-object v1, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->stopWatch:Ljava/lang/Runnable;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 27
    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    iput-boolean v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->stopRequested:Z

    .line 31
    .line 32
    iget-object v1, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->accessExecutor:Ljava/util/concurrent/ExecutorService;

    .line 33
    .line 34
    invoke-interface {v1}, Ljava/util/concurrent/ExecutorService;->shutdownNow()Ljava/util/List;

    .line 35
    .line 36
    .line 37
    iget-object v1, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayExecutor:Ljava/util/concurrent/ExecutorService;

    .line 38
    .line 39
    invoke-interface {v1}, Ljava/util/concurrent/ExecutorService;->shutdownNow()Ljava/util/List;

    .line 40
    .line 41
    .line 42
    invoke-direct {p0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->removeOverlay()V

    .line 43
    .line 44
    .line 45
    sput-boolean v0, Lcom/guild/glory/updated/dbs3/engine/BotService;->running:Z

    .line 46
    .line 47
    sget-object v0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->Companion:Lp1/F;

    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    invoke-static {}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->access$getInstance$cp()Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    if-eqz v0, :cond_0

    .line 57
    .line 58
    invoke-virtual {v0}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->forceStop()V

    .line 59
    .line 60
    .line 61
    :cond_0
    sget-object v0, Lp1/u;->f:Lp1/u;

    .line 62
    .line 63
    if-eqz v0, :cond_1

    .line 64
    .line 65
    invoke-virtual {v0}, Lp1/u;->d()V

    .line 66
    .line 67
    .line 68
    :cond_1
    invoke-super {p0}, Landroid/app/Service;->onDestroy()V

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method public onStartCommand(Landroid/content/Intent;II)I
    .locals 2

    .line 1
    invoke-static {}, Lp1/r;->g()Z

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    if-eqz p2, :cond_b

    .line 6
    .line 7
    invoke-static {}, Lp1/r;->j()Z

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    goto/16 :goto_3

    .line 14
    .line 15
    :cond_0
    const/4 p2, 0x0

    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p3

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    move-object p3, p2

    .line 24
    :goto_0
    if-eqz p3, :cond_a

    .line 25
    .line 26
    invoke-virtual {p3}, Ljava/lang/String;->hashCode()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    const v1, -0x602a8029

    .line 31
    .line 32
    .line 33
    if-eq v0, v1, :cond_8

    .line 34
    .line 35
    const v1, -0x2d923ba2

    .line 36
    .line 37
    .line 38
    if-eq v0, v1, :cond_4

    .line 39
    .line 40
    const p1, 0x72249466

    .line 41
    .line 42
    .line 43
    if-eq v0, p1, :cond_2

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    const-string p1, "com.devlopby.sureshv4.action.STOP"

    .line 47
    .line 48
    invoke-virtual {p3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-nez p1, :cond_3

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_3
    invoke-direct {p0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->requestGracefulStop()V

    .line 56
    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_4
    const-string v0, "com.devlopby.sureshv4.action.START"

    .line 60
    .line 61
    invoke-virtual {p3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result p3

    .line 65
    if-eqz p3, :cond_a

    .line 66
    .line 67
    const-string p3, "guild_id"

    .line 68
    .line 69
    invoke-virtual {p1, p3}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p3

    .line 73
    const-string v0, ""

    .line 74
    .line 75
    if-nez p3, :cond_5

    .line 76
    .line 77
    move-object p3, v0

    .line 78
    :cond_5
    iput-object p3, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->activeGuildId:Ljava/lang/String;

    .line 79
    .line 80
    const-string p3, "region"

    .line 81
    .line 82
    invoke-virtual {p1, p3}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    if-nez p1, :cond_6

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_6
    move-object v0, p1

    .line 90
    :goto_1
    invoke-static {v0}, LL1/g;->v0(Ljava/lang/CharSequence;)Z

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    if-eqz p1, :cond_7

    .line 95
    .line 96
    const-string v0, "IND"

    .line 97
    .line 98
    :cond_7
    iput-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->activeRegion:Ljava/lang/String;

    .line 99
    .line 100
    const/4 p1, 0x0

    .line 101
    iput-boolean p1, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->stopRequested:Z

    .line 102
    .line 103
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 104
    .line 105
    .line 106
    move-result-wide v0

    .line 107
    iput-wide v0, p0, Lcom/guild/glory/updated/dbs3/engine/BotService;->overlayStartedAt:J

    .line 108
    .line 109
    const/4 p1, 0x3

    .line 110
    invoke-static {p0, p2, p2, p1, p2}, Lcom/guild/glory/updated/dbs3/engine/BotService;->showExpandedOverlay$default(Lcom/guild/glory/updated/dbs3/engine/BotService;Ljava/lang/Integer;Ljava/lang/Integer;ILjava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {p0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->updateNotification()V

    .line 114
    .line 115
    .line 116
    goto :goto_2

    .line 117
    :cond_8
    const-string p1, "com.devlopby.sureshv4.action.REFRESH"

    .line 118
    .line 119
    invoke-virtual {p3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result p1

    .line 123
    if-nez p1, :cond_9

    .line 124
    .line 125
    goto :goto_2

    .line 126
    :cond_9
    invoke-virtual {p0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->updateNotification()V

    .line 127
    .line 128
    .line 129
    invoke-direct {p0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->refreshOverlay()V

    .line 130
    .line 131
    .line 132
    :cond_a
    :goto_2
    const/4 p1, 0x1

    .line 133
    return p1

    .line 134
    :cond_b
    :goto_3
    sget-object p1, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->Companion:Lp1/F;

    .line 135
    .line 136
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 137
    .line 138
    .line 139
    invoke-static {}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->access$getInstance$cp()Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    if-eqz p1, :cond_c

    .line 144
    .line 145
    invoke-virtual {p1}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->forceStop()V

    .line 146
    .line 147
    .line 148
    :cond_c
    sget-object p1, Lp1/u;->f:Lp1/u;

    .line 149
    .line 150
    if-eqz p1, :cond_d

    .line 151
    .line 152
    invoke-virtual {p1}, Lp1/u;->d()V

    .line 153
    .line 154
    .line 155
    :cond_d
    invoke-direct {p0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->removeOverlay()V

    .line 156
    .line 157
    .line 158
    invoke-virtual {p0}, Landroid/app/Service;->stopSelf()V

    .line 159
    .line 160
    .line 161
    const/4 p1, 0x2

    .line 162
    return p1
.end method

.method public final updateNotification()V
    .locals 3

    .line 1
    const-class v0, Landroid/app/NotificationManager;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/app/NotificationManager;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    sget-object v1, Lcom/guild/glory/updated/dbs3/engine/BotService;->statsLine:Ljava/lang/String;

    .line 12
    .line 13
    invoke-direct {p0, v1}, Lcom/guild/glory/updated/dbs3/engine/BotService;->buildNotification(Ljava/lang/String;)Landroid/app/Notification;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const/16 v2, 0x3e9

    .line 18
    .line 19
    invoke-virtual {v0, v2, v1}, Landroid/app/NotificationManager;->notify(ILandroid/app/Notification;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method
