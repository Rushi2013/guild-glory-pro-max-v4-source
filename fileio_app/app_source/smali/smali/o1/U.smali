.class public final synthetic Lo1/U;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic d:Lq1/i;

.field public final synthetic e:Lq1/f;

.field public final synthetic f:LG/c0;

.field public final synthetic g:LG/c0;


# direct methods
.method public synthetic constructor <init>(Lq1/i;Lq1/f;LG/c0;LG/c0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lo1/U;->d:Lq1/i;

    iput-object p2, p0, Lo1/U;->e:Lq1/f;

    iput-object p3, p0, Lo1/U;->f:LG/c0;

    iput-object p4, p0, Lo1/U;->g:LG/c0;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-static {}, Lp1/r;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lp1/r;->i()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-static {}, Lp1/k;->v()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, Lo1/U;->d:Lq1/i;

    .line 20
    .line 21
    iget v0, v0, Lq1/i;->n:I

    .line 22
    .line 23
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget-object v1, p0, Lo1/U;->f:LG/c0;

    .line 28
    .line 29
    invoke-interface {v1, v0}, LG/c0;->setValue(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 33
    .line 34
    iget-object v1, p0, Lo1/U;->g:LG/c0;

    .line 35
    .line 36
    invoke-interface {v1, v0}, LG/c0;->setValue(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    iget-object v0, p0, Lo1/U;->e:Lq1/f;

    .line 41
    .line 42
    invoke-virtual {v0}, Lq1/f;->g()V

    .line 43
    .line 44
    .line 45
    :goto_0
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 46
    .line 47
    return-object v0
.end method
