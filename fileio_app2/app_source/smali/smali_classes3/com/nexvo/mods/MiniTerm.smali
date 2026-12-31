.class public final Lcom/nexvo/mods/MiniTerm;
.super Ljava/lang/Object;
.source "MiniTerm.java"


# static fields
.field private static volatile collapsed:Z

.field private static countView:Landroid/widget/TextView;

.field private static handler:Landroid/os/Handler;

.field private static logView:Landroid/widget/TextView;

.field private static minBtnRef:Landroid/widget/Button;

.field private static panel:Landroid/view/View;

.field private static reader:Ljava/lang/Thread;

.field private static volatile running:Z

.field private static wlpRef:Landroid/view/WindowManager$LayoutParams;

.field private static wmRef:Landroid/view/WindowManager;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 29
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static synthetic access$000()Landroid/view/View;
    .locals 1

    .line 29
    sget-object v0, Lcom/nexvo/mods/MiniTerm;->panel:Landroid/view/View;

    return-object v0
.end method

.method static synthetic access$100()Z
    .locals 1

    .line 29
    sget-boolean v0, Lcom/nexvo/mods/MiniTerm;->running:Z

    return v0
.end method

.method static synthetic access$200()Ljava/lang/String;
    .locals 1

    .line 29
    invoke-static {}, Lcom/nexvo/mods/MiniTerm;->readLogs()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method static synthetic access$300(Ljava/lang/String;)I
    .locals 0

    .line 29
    invoke-static {p0}, Lcom/nexvo/mods/MiniTerm;->countMatches(Ljava/lang/String;)I

    move-result p0

    return p0
.end method

.method static synthetic access$400(Landroid/content/Context;)Ljava/lang/String;
    .locals 0

    .line 29
    invoke-static {p0}, Lcom/nexvo/mods/MiniTerm;->readStats(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method static synthetic access$500()Landroid/widget/TextView;
    .locals 1

    .line 29
    sget-object v0, Lcom/nexvo/mods/MiniTerm;->logView:Landroid/widget/TextView;

    return-object v0
.end method

.method static synthetic access$600()Landroid/widget/TextView;
    .locals 1

    .line 29
    sget-object v0, Lcom/nexvo/mods/MiniTerm;->countView:Landroid/widget/TextView;

    return-object v0
.end method

.method static synthetic access$700()Landroid/os/Handler;
    .locals 1

    .line 29
    sget-object v0, Lcom/nexvo/mods/MiniTerm;->handler:Landroid/os/Handler;

    return-object v0
.end method

.method private static applyCollapsed(Z)V
    .locals 4

    const/16 v0, 0x8

    const/4 v1, 0x0

    .line 193
    :try_start_0
    sget-object v2, Lcom/nexvo/mods/MiniTerm;->logView:Landroid/widget/TextView;

    if-eqz v2, :cond_1

    if-eqz p0, :cond_0

    move v3, v0

    goto :goto_0

    :cond_0
    move v3, v1

    :goto_0
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setVisibility(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 194
    :catchall_0
    :cond_1
    :try_start_1
    sget-object v2, Lcom/nexvo/mods/MiniTerm;->countView:Landroid/widget/TextView;

    if-eqz v2, :cond_3

    if-eqz p0, :cond_2

    goto :goto_1

    :cond_2
    move v0, v1

    :goto_1
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setVisibility(I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 195
    :catchall_1
    :cond_3
    :try_start_2
    sget-object v0, Lcom/nexvo/mods/MiniTerm;->minBtnRef:Landroid/widget/Button;

    if-eqz v0, :cond_5

    if-eqz p0, :cond_4

    const-string p0, "Expand"

    goto :goto_2

    :cond_4
    const-string p0, "Minimize"

    :goto_2
    invoke-virtual {v0, p0}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    :catchall_2
    :cond_5
    return-void
.end method

.method public static declared-synchronized closeFloating(Landroid/content/Context;)V
    .locals 4

    const-class v0, Lcom/nexvo/mods/MiniTerm;

    monitor-enter v0

    .line 227
    :try_start_0
    invoke-static {p0}, Lcom/nexvo/mods/MiniTerm;->hide(Landroid/content/Context;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 228
    :try_start_1
    invoke-static {p0}, Lcom/nexvo/mods/KeepAlive;->stop(Landroid/content/Context;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 230
    :catchall_0
    :try_start_2
    new-instance v1, Landroid/content/Intent;

    invoke-direct {v1}, Landroid/content/Intent;-><init>()V

    .line 231
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    const-string v3, "com.nexvo.mods.NexvoService"

    invoke-virtual {v1, v2, v3}, Landroid/content/Intent;->setClassName(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 232
    invoke-virtual {p0, v1}, Landroid/content/Context;->stopService(Landroid/content/Intent;)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 234
    :catchall_1
    monitor-exit v0

    return-void

    :catchall_2
    move-exception p0

    monitor-exit v0

    throw p0
.end method

.method private static countMatches(Ljava/lang/String;)I
    .locals 3

    const/4 v0, 0x0

    if-nez p0, :cond_0

    return v0

    :cond_0
    move v1, v0

    .line 265
    :goto_0
    const-string v2, "LOOP match #"

    invoke-virtual {p0, v2, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;I)I

    move-result v0

    if-gez v0, :cond_1

    return v1

    :cond_1
    add-int/lit8 v1, v1, 0x1

    add-int/lit8 v0, v0, 0xc

    goto :goto_0
.end method

.method private static dp(Landroid/content/Context;I)I
    .locals 0

    int-to-float p1, p1

    .line 298
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p0

    iget p0, p0, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr p1, p0

    const/high16 p0, 0x3f000000    # 0.5f

    add-float/2addr p1, p0

    float-to-int p0, p1

    return p0
.end method

.method public static declared-synchronized hide(Landroid/content/Context;)V
    .locals 4

    const-class v0, Lcom/nexvo/mods/MiniTerm;

    monitor-enter v0

    const/4 v1, 0x0

    .line 200
    :try_start_0
    sput-boolean v1, Lcom/nexvo/mods/MiniTerm;->running:Z

    .line 201
    sget-object v2, Lcom/nexvo/mods/MiniTerm;->panel:Landroid/view/View;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    if-eqz v2, :cond_0

    const/16 v3, 0x8

    .line 202
    :try_start_1
    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    :cond_0
    const/4 v3, 0x0

    .line 203
    :try_start_2
    sput-object v3, Lcom/nexvo/mods/MiniTerm;->panel:Landroid/view/View;

    .line 204
    sput-object v3, Lcom/nexvo/mods/MiniTerm;->logView:Landroid/widget/TextView;

    .line 205
    sput-object v3, Lcom/nexvo/mods/MiniTerm;->countView:Landroid/widget/TextView;

    .line 206
    sput-object v3, Lcom/nexvo/mods/MiniTerm;->minBtnRef:Landroid/widget/Button;

    .line 207
    sput-boolean v1, Lcom/nexvo/mods/MiniTerm;->collapsed:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_4

    .line 208
    :try_start_3
    sget-object v1, Lcom/nexvo/mods/MiniTerm;->handler:Landroid/os/Handler;

    if-eqz v1, :cond_1

    invoke-virtual {v1, v3}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 209
    :catchall_1
    :cond_1
    :try_start_4
    sput-object v3, Lcom/nexvo/mods/MiniTerm;->handler:Landroid/os/Handler;

    .line 210
    sget-object v1, Lcom/nexvo/mods/MiniTerm;->reader:Ljava/lang/Thread;

    .line 211
    sput-object v3, Lcom/nexvo/mods/MiniTerm;->reader:Ljava/lang/Thread;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    if-eqz v1, :cond_2

    .line 212
    :try_start_5
    invoke-virtual {v1}, Ljava/lang/Thread;->interrupt()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    :catchall_2
    :cond_2
    if-eqz v2, :cond_3

    .line 215
    :try_start_6
    const-string v1, "window"

    invoke-virtual {p0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/view/WindowManager;

    if-eqz p0, :cond_3

    .line 216
    invoke-interface {p0, v2}, Landroid/view/WindowManager;->removeViewImmediate(Landroid/view/View;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 219
    :catchall_3
    :cond_3
    monitor-exit v0

    return-void

    :catchall_4
    move-exception p0

    monitor-exit v0

    throw p0
.end method

.method private static readLogs()Ljava/lang/String;
    .locals 8

    .line 274
    const-string v0, "--pid="

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 276
    :try_start_0
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    move-result-object v2

    const-string v3, "logcat"

    const-string v4, "-d"

    const-string v5, "-t"

    const-string v6, "200"

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 277
    invoke-static {}, Landroid/os/Process;->myPid()I

    move-result v0

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    filled-new-array {v3, v4, v5, v6, v0}, [Ljava/lang/String;

    move-result-object v0

    .line 276
    invoke-virtual {v2, v0}, Ljava/lang/Runtime;->exec([Ljava/lang/String;)Ljava/lang/Process;

    move-result-object v0

    .line 279
    new-instance v2, Ljava/io/BufferedReader;

    new-instance v3, Ljava/io/InputStreamReader;

    invoke-virtual {v0}, Ljava/lang/Process;->getInputStream()Ljava/io/InputStream;

    move-result-object v0

    invoke-direct {v3, v0}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    invoke-direct {v2, v3}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    const/4 v0, 0x0

    move v3, v0

    .line 282
    :cond_0
    invoke-virtual {v2}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_2

    add-int/lit8 v3, v3, 0x1

    .line 284
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v5

    const/16 v6, 0x5a

    if-le v5, v6, :cond_1

    invoke-virtual {v4, v0, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v4

    .line 285
    :cond_1
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v4, 0xa

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const/16 v4, 0xc8

    if-le v3, v4, :cond_0

    .line 288
    :cond_2
    invoke-virtual {v2}, Ljava/io/BufferedReader;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 292
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 293
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    const/16 v2, 0xfa0

    if-le v1, v2, :cond_3

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    sub-int/2addr v1, v2

    invoke-virtual {v0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v0

    :cond_3
    return-object v0

    .line 290
    :catchall_0
    const-string v0, "log unavailable"

    return-object v0
.end method

.method private static readStats(Landroid/content/Context;)Ljava/lang/String;
    .locals 7

    const/4 v0, 0x0

    .line 238
    :try_start_0
    new-instance v1, Ljava/io/File;

    invoke-virtual {p0}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    move-result-object p0

    const-string v2, "engine/nexvo_stats.json"

    invoke-direct {v1, p0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 239
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    move-result p0

    if-nez p0, :cond_0

    return-object v0

    .line 240
    :cond_0
    new-instance p0, Ljava/io/BufferedReader;

    new-instance v2, Ljava/io/InputStreamReader;

    new-instance v3, Ljava/io/FileInputStream;

    invoke-direct {v3, v1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    const-string v1, "UTF-8"

    invoke-direct {v2, v3, v1}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/lang/String;)V

    invoke-direct {p0, v2}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    .line 242
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 244
    :goto_0
    invoke-virtual {p0}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_1

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_0

    .line 245
    :cond_1
    invoke-virtual {p0}, Ljava/io/BufferedReader;->close()V

    .line 246
    new-instance p0, Lorg/json/JSONObject;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, v1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 247
    const-string v1, "started"

    const/4 v2, 0x0

    invoke-virtual {p0, v1, v2}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v1

    .line 248
    const-string v3, "done"

    invoke-virtual {p0, v3, v2}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v2

    .line 249
    const-string v3, "seconds"

    const-wide/16 v4, 0x0

    invoke-virtual {p0, v3, v4, v5}, Lorg/json/JSONObject;->optDouble(Ljava/lang/String;D)D

    move-result-wide v3

    const-wide v5, 0x40ac200000000000L    # 3600.0

    div-double/2addr v3, v5

    .line 250
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "\u25b6 "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, "   \u2714 "

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, "   \u23f1 "

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "%.1fh"

    invoke-static {v3, v4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v2

    filled-new-array {v2}, [Ljava/lang/Object;

    move-result-object v2

    invoke-static {v1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 252
    :try_start_1
    const-string v1, "limit_done"

    const-string v2, ""

    invoke-virtual {p0, v1, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    .line 253
    new-instance v1, Ljava/text/SimpleDateFormat;

    const-string v2, "yyyy-MM-dd"

    invoke-direct {v1, v2}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    new-instance v2, Ljava/util/Date;

    invoke-direct {v2}, Ljava/util/Date;-><init>()V

    invoke-virtual {v1, v2}, Ljava/text/SimpleDateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v1

    if-eqz p0, :cond_2

    .line 254
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v2

    const/16 v3, 0xa

    if-ne v2, v3, :cond_2

    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_2

    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "   LIMIT"

    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    move-object v0, p0

    :catchall_0
    :cond_2
    return-object v0
.end method

.method public static declared-synchronized show(Landroid/content/Context;)V
    .locals 12

    const-class v0, Lcom/nexvo/mods/MiniTerm;

    monitor-enter v0

    .line 43
    :try_start_0
    sget-object v1, Lcom/nexvo/mods/MiniTerm;->panel:Landroid/view/View;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-eqz v1, :cond_0

    monitor-exit v0

    return-void

    .line 45
    :cond_0
    :try_start_1
    const-string v1, "window"

    invoke-virtual {p0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/WindowManager;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-nez v1, :cond_1

    .line 46
    monitor-exit v0

    return-void

    .line 48
    :cond_1
    :try_start_2
    new-instance v2, Landroid/widget/LinearLayout;

    invoke-direct {v2, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v3, 0x1

    .line 49
    invoke-virtual {v2, v3}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v4, 0xc

    .line 50
    invoke-static {p0, v4}, Lcom/nexvo/mods/MiniTerm;->dp(Landroid/content/Context;I)I

    move-result v5

    const/16 v6, 0x8

    invoke-static {p0, v6}, Lcom/nexvo/mods/MiniTerm;->dp(Landroid/content/Context;I)I

    move-result v7

    invoke-static {p0, v4}, Lcom/nexvo/mods/MiniTerm;->dp(Landroid/content/Context;I)I

    move-result v4

    const/16 v8, 0xa

    invoke-static {p0, v8}, Lcom/nexvo/mods/MiniTerm;->dp(Landroid/content/Context;I)I

    move-result v8

    invoke-virtual {v2, v5, v7, v4, v8}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 51
    new-instance v4, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v4}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    const v5, -0x11f5eee0

    .line 52
    invoke-virtual {v4, v5}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    const/16 v5, 0xe

    .line 53
    invoke-static {p0, v5}, Lcom/nexvo/mods/MiniTerm;->dp(Landroid/content/Context;I)I

    move-result v7

    int-to-float v7, v7

    invoke-virtual {v4, v7}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 54
    invoke-static {p0, v3}, Lcom/nexvo/mods/MiniTerm;->dp(Landroid/content/Context;I)I

    move-result v7

    const v8, 0x6622d3ee

    invoke-virtual {v4, v7, v8}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 55
    invoke-virtual {v2, v4}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 57
    new-instance v4, Landroid/widget/TextView;

    invoke-direct {v4, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 58
    const-string v7, "mini-termux  \u00b7  drag"

    invoke-virtual {v4, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const v7, -0xdd2c12

    .line 59
    invoke-virtual {v4, v7}, Landroid/widget/TextView;->setTextColor(I)V

    const/high16 v7, 0x41500000    # 13.0f

    .line 60
    invoke-virtual {v4, v7}, Landroid/widget/TextView;->setTextSize(F)V

    .line 61
    sget-object v7, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    invoke-virtual {v4, v7, v3}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    const/4 v7, 0x2

    .line 62
    invoke-static {p0, v7}, Lcom/nexvo/mods/MiniTerm;->dp(Landroid/content/Context;I)I

    move-result v8

    const/4 v9, 0x6

    invoke-static {p0, v9}, Lcom/nexvo/mods/MiniTerm;->dp(Landroid/content/Context;I)I

    move-result v10

    invoke-static {p0, v7}, Lcom/nexvo/mods/MiniTerm;->dp(Landroid/content/Context;I)I

    move-result v7

    invoke-static {p0, v6}, Lcom/nexvo/mods/MiniTerm;->dp(Landroid/content/Context;I)I

    move-result v6

    invoke-virtual {v4, v8, v10, v7, v6}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 63
    invoke-virtual {v2, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 65
    new-instance v6, Landroid/widget/TextView;

    invoke-direct {v6, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    sput-object v6, Lcom/nexvo/mods/MiniTerm;->countView:Landroid/widget/TextView;

    .line 66
    const-string v7, "Matches: 0"

    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 67
    sget-object v6, Lcom/nexvo/mods/MiniTerm;->countView:Landroid/widget/TextView;

    const v7, -0x820c59

    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setTextColor(I)V

    .line 68
    sget-object v6, Lcom/nexvo/mods/MiniTerm;->countView:Landroid/widget/TextView;

    const/high16 v7, 0x41300000    # 11.0f

    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setTextSize(F)V

    .line 69
    sget-object v6, Lcom/nexvo/mods/MiniTerm;->countView:Landroid/widget/TextView;

    sget-object v8, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    invoke-virtual {v6, v8, v3}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    .line 70
    sget-object v6, Lcom/nexvo/mods/MiniTerm;->countView:Landroid/widget/TextView;

    invoke-virtual {v2, v6}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 72
    new-instance v6, Landroid/widget/TextView;

    invoke-direct {v6, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    sput-object v6, Lcom/nexvo/mods/MiniTerm;->logView:Landroid/widget/TextView;

    const v8, -0x271701

    .line 73
    invoke-virtual {v6, v8}, Landroid/widget/TextView;->setTextColor(I)V

    .line 74
    sget-object v6, Lcom/nexvo/mods/MiniTerm;->logView:Landroid/widget/TextView;

    const/high16 v8, 0x41180000    # 9.5f

    invoke-virtual {v6, v8}, Landroid/widget/TextView;->setTextSize(F)V

    .line 75
    sget-object v6, Lcom/nexvo/mods/MiniTerm;->logView:Landroid/widget/TextView;

    sget-object v8, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    invoke-virtual {v6, v8}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 76
    sget-object v6, Lcom/nexvo/mods/MiniTerm;->logView:Landroid/widget/TextView;

    invoke-virtual {v6, v5}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 77
    new-instance v5, Landroid/widget/LinearLayout$LayoutParams;

    const/16 v6, 0xfa

    .line 78
    invoke-static {p0, v6}, Lcom/nexvo/mods/MiniTerm;->dp(Landroid/content/Context;I)I

    move-result v6

    const/16 v8, 0x96

    invoke-static {p0, v8}, Lcom/nexvo/mods/MiniTerm;->dp(Landroid/content/Context;I)I

    move-result v8

    invoke-direct {v5, v6, v8}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 79
    invoke-static {p0, v9}, Lcom/nexvo/mods/MiniTerm;->dp(Landroid/content/Context;I)I

    move-result v6

    iput v6, v5, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 80
    sget-object v6, Lcom/nexvo/mods/MiniTerm;->logView:Landroid/widget/TextView;

    invoke-virtual {v6, v5}, Landroid/widget/TextView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 81
    sget-object v5, Lcom/nexvo/mods/MiniTerm;->logView:Landroid/widget/TextView;

    const-string v6, "loading logs..."

    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 82
    sget-object v5, Lcom/nexvo/mods/MiniTerm;->logView:Landroid/widget/TextView;

    invoke-virtual {v2, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 84
    new-instance v5, Landroid/widget/LinearLayout;

    invoke-direct {v5, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v6, 0x0

    .line 85
    invoke-virtual {v5, v6}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const v8, 0x800005

    .line 86
    invoke-virtual {v5, v8}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 88
    new-instance v8, Landroid/widget/Button;

    invoke-direct {v8, p0}, Landroid/widget/Button;-><init>(Landroid/content/Context;)V

    .line 89
    const-string v9, "Minimize"

    invoke-virtual {v8, v9}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    .line 90
    invoke-virtual {v8, v7}, Landroid/widget/Button;->setTextSize(F)V

    .line 91
    invoke-virtual {v8, v6}, Landroid/widget/Button;->setAllCaps(Z)V

    .line 92
    new-instance v9, Lcom/nexvo/mods/MiniTerm$1;

    invoke-direct {v9, p0}, Lcom/nexvo/mods/MiniTerm$1;-><init>(Landroid/content/Context;)V

    invoke-virtual {v8, v9}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 97
    sput-object v8, Lcom/nexvo/mods/MiniTerm;->minBtnRef:Landroid/widget/Button;

    .line 99
    new-instance v9, Landroid/widget/Button;

    invoke-direct {v9, p0}, Landroid/widget/Button;-><init>(Landroid/content/Context;)V

    .line 100
    const-string v10, "Close"

    invoke-virtual {v9, v10}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    .line 101
    invoke-virtual {v9, v7}, Landroid/widget/Button;->setTextSize(F)V

    .line 102
    invoke-virtual {v9, v6}, Landroid/widget/Button;->setAllCaps(Z)V

    .line 103
    new-instance v6, Lcom/nexvo/mods/MiniTerm$2;

    invoke-direct {v6, p0}, Lcom/nexvo/mods/MiniTerm$2;-><init>(Landroid/content/Context;)V

    invoke-virtual {v9, v6}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 107
    invoke-virtual {v5, v8}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 108
    invoke-virtual {v5, v9}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 109
    invoke-virtual {v2, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 111
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v6, 0x1a

    if-lt v5, v6, :cond_2

    const/16 v5, 0x7f6

    goto :goto_0

    :cond_2
    const/16 v5, 0x7d2

    :goto_0
    move v9, v5

    .line 115
    new-instance v5, Landroid/view/WindowManager$LayoutParams;

    const/16 v10, 0x28

    const/4 v11, -0x3

    const/4 v7, -0x2

    const/4 v8, -0x2

    move-object v6, v5

    invoke-direct/range {v6 .. v11}, Landroid/view/WindowManager$LayoutParams;-><init>(IIIII)V

    const v6, 0x800033

    .line 122
    iput v6, v5, Landroid/view/WindowManager$LayoutParams;->gravity:I

    const/16 v6, 0x10

    .line 123
    invoke-static {p0, v6}, Lcom/nexvo/mods/MiniTerm;->dp(Landroid/content/Context;I)I

    move-result v6

    iput v6, v5, Landroid/view/WindowManager$LayoutParams;->x:I

    const/16 v6, 0x104

    .line 124
    invoke-static {p0, v6}, Lcom/nexvo/mods/MiniTerm;->dp(Landroid/content/Context;I)I

    move-result v6

    iput v6, v5, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 125
    sput-object v1, Lcom/nexvo/mods/MiniTerm;->wmRef:Landroid/view/WindowManager;

    .line 126
    sput-object v5, Lcom/nexvo/mods/MiniTerm;->wlpRef:Landroid/view/WindowManager$LayoutParams;

    .line 129
    new-instance v6, Lcom/nexvo/mods/MiniTerm$3;

    invoke-direct {v6, v5, v1}, Lcom/nexvo/mods/MiniTerm$3;-><init>(Landroid/view/WindowManager$LayoutParams;Landroid/view/WindowManager;)V

    invoke-virtual {v4, v6}, Landroid/widget/TextView;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 155
    invoke-interface {v1, v2, v5}, Landroid/view/WindowManager;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 156
    sput-object v2, Lcom/nexvo/mods/MiniTerm;->panel:Landroid/view/View;

    .line 158
    new-instance v1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    sput-object v1, Lcom/nexvo/mods/MiniTerm;->handler:Landroid/os/Handler;

    .line 159
    sput-boolean v3, Lcom/nexvo/mods/MiniTerm;->running:Z

    .line 160
    new-instance v1, Ljava/lang/Thread;

    new-instance v2, Lcom/nexvo/mods/MiniTerm$4;

    invoke-direct {v2, p0}, Lcom/nexvo/mods/MiniTerm$4;-><init>(Landroid/content/Context;)V

    const-string p0, "nexvo-miniterm"

    invoke-direct {v1, v2, p0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    sput-object v1, Lcom/nexvo/mods/MiniTerm;->reader:Ljava/lang/Thread;

    .line 180
    invoke-virtual {v1, v3}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 181
    sget-object p0, Lcom/nexvo/mods/MiniTerm;->reader:Ljava/lang/Thread;

    invoke-virtual {p0}, Ljava/lang/Thread;->start()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_1

    :catchall_0
    const/4 p0, 0x0

    .line 183
    :try_start_3
    sput-object p0, Lcom/nexvo/mods/MiniTerm;->panel:Landroid/view/View;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 185
    :goto_1
    monitor-exit v0

    return-void

    :catchall_1
    move-exception p0

    monitor-exit v0

    throw p0
.end method

.method public static declared-synchronized toggle(Landroid/content/Context;)V
    .locals 2

    const-class v0, Lcom/nexvo/mods/MiniTerm;

    monitor-enter v0

    .line 188
    :try_start_0
    sget-object v1, Lcom/nexvo/mods/MiniTerm;->panel:Landroid/view/View;

    if-eqz v1, :cond_0

    invoke-static {p0}, Lcom/nexvo/mods/MiniTerm;->hide(Landroid/content/Context;)V

    goto :goto_0

    .line 189
    :cond_0
    invoke-static {p0}, Lcom/nexvo/mods/MiniTerm;->show(Landroid/content/Context;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 190
    :goto_0
    monitor-exit v0

    return-void

    :catchall_0
    move-exception p0

    monitor-exit v0

    throw p0
.end method
