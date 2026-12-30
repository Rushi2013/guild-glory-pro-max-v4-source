.class public final Lq/i;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LP1/v;


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    const/16 v1, 0x10

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v3, 0x1

    .line 9
    invoke-static {v0, v1, v2, v3}, LP1/w;->a(IIII)LP1/v;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lq/i;->a:LP1/v;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(Lq/h;Lx1/c;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lq/i;->a:LP1/v;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LP1/v;->a(Ljava/lang/Object;Lv1/d;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    sget-object p2, Lw1/a;->d:Lw1/a;

    .line 8
    .line 9
    if-ne p1, p2, :cond_0

    .line 10
    .line 11
    return-object p1

    .line 12
    :cond_0
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 13
    .line 14
    return-object p1
.end method

.method public final b(Lq/h;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lq/i;->a:LP1/v;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LP1/v;->q(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method
