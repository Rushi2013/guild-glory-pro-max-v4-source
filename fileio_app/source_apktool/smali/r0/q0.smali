.class public final Lr0/q0;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Z

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lw/Q;LX/p;Z)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lr0/q0;->e:I

    .line 1
    iput-object p1, p0, Lr0/q0;->g:Ljava/lang/Object;

    iput-object p2, p0, Lr0/q0;->h:Ljava/lang/Object;

    iput-boolean p3, p0, Lr0/q0;->f:Z

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method

.method public constructor <init>(ZLk1/e;Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lr0/q0;->e:I

    .line 2
    iput-boolean p1, p0, Lr0/q0;->f:Z

    iput-object p2, p0, Lr0/q0;->g:Ljava/lang/Object;

    iput-object p3, p0, Lr0/q0;->h:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Lr0/q0;->e:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lr0/q0;->g:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lw/Q;

    .line 9
    .line 10
    invoke-virtual {v0}, Lw/Q;->b()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    sget-object v0, LX/i;->i:LX/i;

    .line 17
    .line 18
    iget-object v1, p0, Lr0/q0;->h:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v1, LX/p;

    .line 21
    .line 22
    invoke-virtual {v1, v0}, LX/p;->a(Lkotlin/jvm/functions/Function1;)Z

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-boolean v1, p0, Lr0/q0;->f:Z

    .line 27
    .line 28
    if-nez v1, :cond_1

    .line 29
    .line 30
    iget-object v0, v0, Lw/Q;->c:Lr0/S0;

    .line 31
    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    check-cast v0, Lr0/n0;

    .line 35
    .line 36
    invoke-virtual {v0}, Lr0/n0;->b()V

    .line 37
    .line 38
    .line 39
    :cond_1
    :goto_0
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 40
    .line 41
    return-object v0

    .line 42
    :pswitch_0
    iget-boolean v0, p0, Lr0/q0;->f:Z

    .line 43
    .line 44
    if-eqz v0, :cond_2

    .line 45
    .line 46
    iget-object v0, p0, Lr0/q0;->g:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v0, Lk1/e;

    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    .line 52
    .line 53
    iget-object v1, p0, Lr0/q0;->h:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v1, Ljava/lang/String;

    .line 56
    .line 57
    const-string v2, "key"

    .line 58
    .line 59
    invoke-static {v1, v2}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    iget-object v0, v0, Lk1/e;->a:Li/f;

    .line 63
    .line 64
    invoke-virtual {v0, v1}, Li/f;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    :cond_2
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 68
    .line 69
    return-object v0

    .line 70
    nop

    .line 71
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
