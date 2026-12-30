.class public final Lcom/softworks/ytlite/EntryPlanner;
.super Ljava/lang/Object;
.source "EntryPlanner.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/softworks/ytlite/EntryPlanner$Path;,
        Lcom/softworks/ytlite/EntryPlanner$Plan;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0004\u0008\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\n\u000bB\u0007\u0008\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00082\u0006\u0010\t\u001a\u00020\u0008\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/softworks/ytlite/EntryPlanner;",
        "",
        "()V",
        "plan",
        "Lcom/softworks/ytlite/EntryPlanner$Plan;",
        "runSeed",
        "",
        "targetId",
        "",
        "targetUrl",
        "Path",
        "Plan",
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
.field public static final INSTANCE:Lcom/softworks/ytlite/EntryPlanner;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/softworks/ytlite/EntryPlanner;

    invoke-direct {v0}, Lcom/softworks/ytlite/EntryPlanner;-><init>()V

    sput-object v0, Lcom/softworks/ytlite/EntryPlanner;->INSTANCE:Lcom/softworks/ytlite/EntryPlanner;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final plan(J)Lcom/softworks/ytlite/EntryPlanner$Plan;
    .locals 5
    .param p1, "runSeed"    # J

    .line 24
    sget-object v0, Lcom/softworks/ytlite/n;->INSTANCE:Lcom/softworks/ytlite/n;

    invoke-virtual {v0}, Lcom/softworks/ytlite/n;->b1()Ljava/lang/String;

    move-result-object v0

    .line 25
    .local v0, "id":Ljava/lang/String;
    sget-object v1, Lcom/softworks/ytlite/n;->INSTANCE:Lcom/softworks/ytlite/n;

    invoke-virtual {v1}, Lcom/softworks/ytlite/n;->b2()Ljava/lang/String;

    move-result-object v1

    .line 28
    .local v1, "url":Ljava/lang/String;
    new-instance v2, Lcom/softworks/ytlite/EntryPlanner$Plan;

    sget-object v3, Lcom/softworks/ytlite/EntryPlanner$Path;->SEARCH:Lcom/softworks/ytlite/EntryPlanner$Path;

    new-instance v4, Lcom/softworks/ytlite/Video;

    invoke-direct {v4, v0, v1}, Lcom/softworks/ytlite/Video;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-direct {v2, v3, v4, p1, p2}, Lcom/softworks/ytlite/EntryPlanner$Plan;-><init>(Lcom/softworks/ytlite/EntryPlanner$Path;Lcom/softworks/ytlite/Video;J)V

    return-object v2
.end method

.method public final plan(JLjava/lang/String;Ljava/lang/String;)Lcom/softworks/ytlite/EntryPlanner$Plan;
    .locals 3
    .param p1, "runSeed"    # J
    .param p3, "targetId"    # Ljava/lang/String;
    .param p4, "targetUrl"    # Ljava/lang/String;

    const/16 v0, 0x8

    new-array v1, v0, [B

    fill-array-data v1, :array_0

    new-array v2, v0, [B

    fill-array-data v2, :array_1

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {p3, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v1, 0x9

    new-array v1, v1, [B

    fill-array-data v1, :array_2

    new-array v0, v0, [B

    fill-array-data v0, :array_3

    invoke-static {v1, v0}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    new-instance v0, Lcom/softworks/ytlite/EntryPlanner$Plan;

    sget-object v1, Lcom/softworks/ytlite/EntryPlanner$Path;->SEARCH:Lcom/softworks/ytlite/EntryPlanner$Path;

    new-instance v2, Lcom/softworks/ytlite/Video;

    invoke-direct {v2, p3, p4}, Lcom/softworks/ytlite/Video;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-direct {v0, v1, v2, p1, p2}, Lcom/softworks/ytlite/EntryPlanner$Plan;-><init>(Lcom/softworks/ytlite/EntryPlanner$Path;Lcom/softworks/ytlite/Video;J)V

    return-object v0

    nop

    :array_0
    .array-data 1
        0x12t
        -0x79t
        -0x1at
        -0x29t
        0x72t
        -0x1dt
        0x36t
        -0x23t
    .end array-data

    :array_1
    .array-data 1
        0x66t
        -0x1at
        -0x6ct
        -0x50t
        0x17t
        -0x69t
        0x7ft
        -0x47t
    .end array-data

    :array_2
    .array-data 1
        -0x57t
        0x0t
        0x18t
        -0x72t
        -0x55t
        -0x12t
        -0x1bt
        0x6t
        -0x4ft
    .end array-data

    nop

    :array_3
    .array-data 1
        -0x23t
        0x61t
        0x6at
        -0x17t
        -0x32t
        -0x66t
        -0x50t
        0x74t
    .end array-data
.end method
