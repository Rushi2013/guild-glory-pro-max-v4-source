.class public final LA/h;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic e:Lkotlin/jvm/functions/Function0;

.field public final synthetic f:Z

.field public final synthetic g:LA/Z;

.field public final synthetic h:LZ/l;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function0;ZLA/Z;LZ/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, LA/h;->e:Lkotlin/jvm/functions/Function0;

    .line 2
    .line 3
    iput-boolean p2, p0, LA/h;->f:Z

    .line 4
    .line 5
    iput-object p3, p0, LA/h;->g:LA/Z;

    .line 6
    .line 7
    iput-object p4, p0, LA/h;->h:LZ/l;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    check-cast p1, Lq0/F;

    .line 2
    .line 3
    invoke-virtual {p1}, Lq0/F;->a()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LA/h;->e:Lkotlin/jvm/functions/Function0;

    .line 7
    .line 8
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/lang/Boolean;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-boolean v0, p0, LA/h;->f:Z

    .line 22
    .line 23
    iget-object v1, p0, LA/h;->h:LZ/l;

    .line 24
    .line 25
    iget-object v2, p0, LA/h;->g:LA/Z;

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    iget-object v0, p1, Lq0/F;->d:Lb0/b;

    .line 30
    .line 31
    invoke-interface {v0}, Lb0/d;->v()J

    .line 32
    .line 33
    .line 34
    move-result-wide v3

    .line 35
    iget-object v0, v0, Lb0/b;->e:LF0/n;

    .line 36
    .line 37
    invoke-virtual {v0}, LF0/n;->p()J

    .line 38
    .line 39
    .line 40
    move-result-wide v5

    .line 41
    invoke-virtual {v0}, LF0/n;->h()LZ/p;

    .line 42
    .line 43
    .line 44
    move-result-object v7

    .line 45
    invoke-interface {v7}, LZ/p;->h()V

    .line 46
    .line 47
    .line 48
    :try_start_0
    iget-object v7, v0, LF0/n;->b:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v7, LA/Z;

    .line 51
    .line 52
    const/high16 v8, -0x40800000    # -1.0f

    .line 53
    .line 54
    const/high16 v9, 0x3f800000    # 1.0f

    .line 55
    .line 56
    invoke-virtual {v7, v8, v9, v3, v4}, LA/Z;->z(FFJ)V

    .line 57
    .line 58
    .line 59
    invoke-static {p1, v2, v1}, Lb0/d;->y(Lq0/F;LA/Z;LZ/l;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0}, LF0/n;->h()LZ/p;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-interface {p1}, LZ/p;->b()V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0, v5, v6}, LF0/n;->A(J)V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :catchall_0
    move-exception p1

    .line 74
    invoke-virtual {v0}, LF0/n;->h()LZ/p;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    invoke-interface {v1}, LZ/p;->b()V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0, v5, v6}, LF0/n;->A(J)V

    .line 82
    .line 83
    .line 84
    throw p1

    .line 85
    :cond_1
    invoke-static {p1, v2, v1}, Lb0/d;->y(Lq0/F;LA/Z;LZ/l;)V

    .line 86
    .line 87
    .line 88
    :goto_0
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 89
    .line 90
    return-object p1
.end method
