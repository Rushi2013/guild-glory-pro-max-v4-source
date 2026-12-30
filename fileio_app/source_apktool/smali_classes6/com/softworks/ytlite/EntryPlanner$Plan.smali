.class public final Lcom/softworks/ytlite/EntryPlanner$Plan;
.super Ljava/lang/Object;
.source "EntryPlanner.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/softworks/ytlite/EntryPlanner;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Plan"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u000c\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0000\u0008\u0086\u0008\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\u0008J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0007H\u00c6\u0003J\'\u0010\u0012\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000b\u0010\u000cR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\r\u0010\u000e\u00a8\u0006\u001a"
    }
    d2 = {
        "Lcom/softworks/ytlite/EntryPlanner$Plan;",
        "",
        "path",
        "Lcom/softworks/ytlite/EntryPlanner$Path;",
        "video",
        "Lcom/softworks/ytlite/Video;",
        "seed",
        "",
        "(Lcom/softworks/ytlite/EntryPlanner$Path;Lcom/softworks/ytlite/Video;J)V",
        "getPath",
        "()Lcom/softworks/ytlite/EntryPlanner$Path;",
        "getSeed",
        "()J",
        "getVideo",
        "()Lcom/softworks/ytlite/Video;",
        "component1",
        "component2",
        "component3",
        "copy",
        "equals",
        "",
        "other",
        "hashCode",
        "",
        "toString",
        "",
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


# instance fields
.field private final path:Lcom/softworks/ytlite/EntryPlanner$Path;

.field private final seed:J

.field private final video:Lcom/softworks/ytlite/Video;


# direct methods
.method public constructor <init>(Lcom/softworks/ytlite/EntryPlanner$Path;Lcom/softworks/ytlite/Video;J)V
    .locals 3
    .param p1, "path"    # Lcom/softworks/ytlite/EntryPlanner$Path;
    .param p2, "video"    # Lcom/softworks/ytlite/Video;
    .param p3, "seed"    # J

    const/4 v0, 0x4

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x5

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v1, v1, [B

    fill-array-data v1, :array_3

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    iput-object p1, p0, Lcom/softworks/ytlite/EntryPlanner$Plan;->path:Lcom/softworks/ytlite/EntryPlanner$Path;

    .line 17
    iput-object p2, p0, Lcom/softworks/ytlite/EntryPlanner$Plan;->video:Lcom/softworks/ytlite/Video;

    .line 18
    iput-wide p3, p0, Lcom/softworks/ytlite/EntryPlanner$Plan;->seed:J

    .line 15
    return-void

    :array_0
    .array-data 1
        0x33t
        0x4at
        0x25t
        0x3ft
    .end array-data

    :array_1
    .array-data 1
        0x43t
        0x2bt
        0x51t
        0x57t
        0x78t
        0x78t
        0x7bt
        -0x11t
    .end array-data

    :array_2
    .array-data 1
        -0x31t
        0x2et
        -0x21t
        0x31t
        -0x52t
    .end array-data

    nop

    :array_3
    .array-data 1
        -0x47t
        0x47t
        -0x45t
        0x54t
        -0x3ft
        0x7at
        -0x6dt
        -0x39t
    .end array-data
.end method

.method public static synthetic copy$default(Lcom/softworks/ytlite/EntryPlanner$Plan;Lcom/softworks/ytlite/EntryPlanner$Path;Lcom/softworks/ytlite/Video;JILjava/lang/Object;)Lcom/softworks/ytlite/EntryPlanner$Plan;
    .locals 0

    and-int/lit8 p6, p5, 0x1

    if-eqz p6, :cond_0

    iget-object p1, p0, Lcom/softworks/ytlite/EntryPlanner$Plan;->path:Lcom/softworks/ytlite/EntryPlanner$Path;

    :cond_0
    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_1

    iget-object p2, p0, Lcom/softworks/ytlite/EntryPlanner$Plan;->video:Lcom/softworks/ytlite/Video;

    :cond_1
    and-int/lit8 p5, p5, 0x4

    if-eqz p5, :cond_2

    iget-wide p3, p0, Lcom/softworks/ytlite/EntryPlanner$Plan;->seed:J

    :cond_2
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/softworks/ytlite/EntryPlanner$Plan;->copy(Lcom/softworks/ytlite/EntryPlanner$Path;Lcom/softworks/ytlite/Video;J)Lcom/softworks/ytlite/EntryPlanner$Plan;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()Lcom/softworks/ytlite/EntryPlanner$Path;
    .locals 1

    iget-object v0, p0, Lcom/softworks/ytlite/EntryPlanner$Plan;->path:Lcom/softworks/ytlite/EntryPlanner$Path;

    return-object v0
.end method

.method public final component2()Lcom/softworks/ytlite/Video;
    .locals 1

    iget-object v0, p0, Lcom/softworks/ytlite/EntryPlanner$Plan;->video:Lcom/softworks/ytlite/Video;

    return-object v0
.end method

.method public final component3()J
    .locals 2

    iget-wide v0, p0, Lcom/softworks/ytlite/EntryPlanner$Plan;->seed:J

    return-wide v0
.end method

.method public final copy(Lcom/softworks/ytlite/EntryPlanner$Path;Lcom/softworks/ytlite/Video;J)Lcom/softworks/ytlite/EntryPlanner$Plan;
    .locals 3

    const/4 v0, 0x4

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x5

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v1, v1, [B

    fill-array-data v1, :array_3

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/softworks/ytlite/EntryPlanner$Plan;

    invoke-direct {v0, p1, p2, p3, p4}, Lcom/softworks/ytlite/EntryPlanner$Plan;-><init>(Lcom/softworks/ytlite/EntryPlanner$Path;Lcom/softworks/ytlite/Video;J)V

    return-object v0

    :array_0
    .array-data 1
        0x31t
        0x34t
        -0xat
        -0xct
    .end array-data

    :array_1
    .array-data 1
        0x41t
        0x55t
        -0x7et
        -0x64t
        0x2bt
        0x5ct
        -0x65t
        -0x41t
    .end array-data

    :array_2
    .array-data 1
        0x64t
        0x25t
        0x12t
        -0xft
        -0xet
    .end array-data

    nop

    :array_3
    .array-data 1
        0x12t
        0x4ct
        0x76t
        -0x6ct
        -0x63t
        -0x11t
        0x5ft
        -0x30t
    .end array-data
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/softworks/ytlite/EntryPlanner$Plan;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    move-object v1, p1

    check-cast v1, Lcom/softworks/ytlite/EntryPlanner$Plan;

    iget-object v3, p0, Lcom/softworks/ytlite/EntryPlanner$Plan;->path:Lcom/softworks/ytlite/EntryPlanner$Path;

    iget-object v4, v1, Lcom/softworks/ytlite/EntryPlanner$Plan;->path:Lcom/softworks/ytlite/EntryPlanner$Path;

    if-eq v3, v4, :cond_2

    return v2

    :cond_2
    iget-object v3, p0, Lcom/softworks/ytlite/EntryPlanner$Plan;->video:Lcom/softworks/ytlite/Video;

    iget-object v4, v1, Lcom/softworks/ytlite/EntryPlanner$Plan;->video:Lcom/softworks/ytlite/Video;

    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3

    return v2

    :cond_3
    iget-wide v3, p0, Lcom/softworks/ytlite/EntryPlanner$Plan;->seed:J

    iget-wide v5, v1, Lcom/softworks/ytlite/EntryPlanner$Plan;->seed:J

    cmp-long v1, v3, v5

    if-eqz v1, :cond_4

    return v2

    :cond_4
    return v0
.end method

.method public final getPath()Lcom/softworks/ytlite/EntryPlanner$Path;
    .locals 1

    .line 16
    iget-object v0, p0, Lcom/softworks/ytlite/EntryPlanner$Plan;->path:Lcom/softworks/ytlite/EntryPlanner$Path;

    return-object v0
.end method

.method public final getSeed()J
    .locals 2

    .line 18
    iget-wide v0, p0, Lcom/softworks/ytlite/EntryPlanner$Plan;->seed:J

    return-wide v0
.end method

.method public final getVideo()Lcom/softworks/ytlite/Video;
    .locals 1

    .line 17
    iget-object v0, p0, Lcom/softworks/ytlite/EntryPlanner$Plan;->video:Lcom/softworks/ytlite/Video;

    return-object v0
.end method

.method public hashCode()I
    .locals 4

    iget-object v0, p0, Lcom/softworks/ytlite/EntryPlanner$Plan;->path:Lcom/softworks/ytlite/EntryPlanner$Path;

    invoke-virtual {v0}, Lcom/softworks/ytlite/EntryPlanner$Path;->hashCode()I

    move-result v0

    mul-int/lit8 v1, v0, 0x1f

    iget-object v2, p0, Lcom/softworks/ytlite/EntryPlanner$Plan;->video:Lcom/softworks/ytlite/Video;

    invoke-virtual {v2}, Lcom/softworks/ytlite/Video;->hashCode()I

    move-result v2

    add-int/2addr v1, v2

    mul-int/lit8 v0, v1, 0x1f

    iget-wide v2, p0, Lcom/softworks/ytlite/EntryPlanner$Plan;->seed:J

    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    move-result v2

    add-int/2addr v0, v2

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 6

    iget-object v0, p0, Lcom/softworks/ytlite/EntryPlanner$Plan;->path:Lcom/softworks/ytlite/EntryPlanner$Path;

    iget-object v1, p0, Lcom/softworks/ytlite/EntryPlanner$Plan;->video:Lcom/softworks/ytlite/Video;

    iget-wide v2, p0, Lcom/softworks/ytlite/EntryPlanner$Plan;->seed:J

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Plan(path="

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v4, ", video="

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", seed="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ")"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
