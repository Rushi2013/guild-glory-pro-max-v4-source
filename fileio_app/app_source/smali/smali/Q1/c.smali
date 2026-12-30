.class public abstract LQ1/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:[Lv1/d;

.field public static final b:LR1/u;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Lv1/d;

    .line 3
    .line 4
    sput-object v0, LQ1/c;->a:[Lv1/d;

    .line 5
    .line 6
    new-instance v0, LR1/u;

    .line 7
    .line 8
    const-string v1, "NULL"

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-direct {v0, v1, v2}, LR1/u;-><init>(Ljava/lang/String;I)V

    .line 12
    .line 13
    .line 14
    sput-object v0, LQ1/c;->b:LR1/u;

    .line 15
    .line 16
    return-void
.end method

.method public static final a(Lv1/i;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lv1/d;)Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-static {p0, p2}, LR1/a;->m(Lv1/i;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    :try_start_0
    new-instance v0, LQ1/x;

    .line 6
    .line 7
    invoke-direct {v0, p4, p0}, LQ1/x;-><init>(Lv1/d;Lv1/i;)V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    invoke-static {v1, p3}, LD1/w;->d(ILjava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {p3, p1, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    invoke-static {p0, p2}, LR1/a;->g(Lv1/i;Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    sget-object p0, Lw1/a;->d:Lw1/a;

    .line 22
    .line 23
    if-ne p1, p0, :cond_0

    .line 24
    .line 25
    const-string p0, "frame"

    .line 26
    .line 27
    invoke-static {p4, p0}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-object p1

    .line 31
    :catchall_0
    move-exception p1

    .line 32
    invoke-static {p0, p2}, LR1/a;->g(Lv1/i;Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    throw p1
.end method
