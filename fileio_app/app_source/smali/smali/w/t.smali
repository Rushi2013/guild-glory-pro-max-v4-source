.class public final Lw/t;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic e:Lw/Q;

.field public final synthetic f:Z

.field public final synthetic g:Z

.field public final synthetic h:LF0/z;

.field public final synthetic i:LF0/y;

.field public final synthetic j:LF0/m;

.field public final synthetic k:LD/N;

.field public final synthetic l:LA/b0;

.field public final synthetic m:LM1/w;

.field public final synthetic n:Lu/c;


# direct methods
.method public constructor <init>(Lw/Q;ZZLF0/z;LF0/y;LF0/m;LD/N;LA/b0;LM1/w;Lu/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw/t;->e:Lw/Q;

    .line 2
    .line 3
    iput-boolean p2, p0, Lw/t;->f:Z

    .line 4
    .line 5
    iput-boolean p3, p0, Lw/t;->g:Z

    .line 6
    .line 7
    iput-object p4, p0, Lw/t;->h:LF0/z;

    .line 8
    .line 9
    iput-object p5, p0, Lw/t;->i:LF0/y;

    .line 10
    .line 11
    iput-object p6, p0, Lw/t;->j:LF0/m;

    .line 12
    .line 13
    iput-object p7, p0, Lw/t;->k:LD/N;

    .line 14
    .line 15
    iput-object p8, p0, Lw/t;->l:LA/b0;

    .line 16
    .line 17
    iput-object p9, p0, Lw/t;->m:LM1/w;

    .line 18
    .line 19
    iput-object p10, p0, Lw/t;->n:Lu/c;

    .line 20
    .line 21
    const/4 p1, 0x1

    .line 22
    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    .line 23
    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    check-cast p1, LX/s;

    .line 2
    .line 3
    iget-object v3, p0, Lw/t;->e:Lw/Q;

    .line 4
    .line 5
    invoke-virtual {v3}, Lw/Q;->b()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual {p1}, LX/s;->a()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    invoke-virtual {p1}, LX/s;->a()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iget-object v1, v3, Lw/Q;->f:LG/j0;

    .line 25
    .line 26
    invoke-virtual {v1, v0}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v3}, Lw/Q;->b()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    iget-object v5, p0, Lw/t;->k:LD/N;

    .line 34
    .line 35
    iget-object v2, p0, Lw/t;->i:LF0/y;

    .line 36
    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    iget-boolean v0, p0, Lw/t;->f:Z

    .line 40
    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    iget-boolean v0, p0, Lw/t;->g:Z

    .line 44
    .line 45
    if-nez v0, :cond_1

    .line 46
    .line 47
    iget-object v0, p0, Lw/t;->j:LF0/m;

    .line 48
    .line 49
    iget-object v1, p0, Lw/t;->h:LF0/z;

    .line 50
    .line 51
    invoke-static {v1, v3, v2, v0, v5}, Lw/N;->j(LF0/z;Lw/Q;LF0/y;LF0/m;LD/N;)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    invoke-static {v3}, Lw/N;->g(Lw/Q;)V

    .line 56
    .line 57
    .line 58
    :goto_0
    invoke-virtual {p1}, LX/s;->a()Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    const/4 v7, 0x0

    .line 63
    if-eqz v0, :cond_2

    .line 64
    .line 65
    invoke-virtual {v3}, Lw/Q;->d()Lw/p0;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    if-eqz v4, :cond_2

    .line 70
    .line 71
    new-instance v8, Lw/s;

    .line 72
    .line 73
    const/4 v6, 0x0

    .line 74
    iget-object v1, p0, Lw/t;->n:Lu/c;

    .line 75
    .line 76
    move-object v0, v8

    .line 77
    invoke-direct/range {v0 .. v6}, Lw/s;-><init>(Lu/c;LF0/y;Lw/Q;Lw/p0;LD/N;Lv1/d;)V

    .line 78
    .line 79
    .line 80
    const/4 v0, 0x3

    .line 81
    const/4 v1, 0x0

    .line 82
    iget-object v2, p0, Lw/t;->m:LM1/w;

    .line 83
    .line 84
    invoke-static {v2, v7, v1, v8, v0}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 85
    .line 86
    .line 87
    :cond_2
    invoke-virtual {p1}, LX/s;->a()Z

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    if-nez p1, :cond_3

    .line 92
    .line 93
    iget-object p1, p0, Lw/t;->l:LA/b0;

    .line 94
    .line 95
    invoke-virtual {p1, v7}, LA/b0;->e(LY/c;)V

    .line 96
    .line 97
    .line 98
    :cond_3
    :goto_1
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 99
    .line 100
    return-object p1
.end method
