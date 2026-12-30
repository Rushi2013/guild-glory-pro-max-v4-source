.class public final Lw/q;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic e:Lkotlin/jvm/functions/Function3;

.field public final synthetic f:Lw/Q;

.field public final synthetic g:Lz0/G;

.field public final synthetic h:I

.field public final synthetic i:I

.field public final synthetic j:Lw/n0;

.field public final synthetic k:LF0/y;

.field public final synthetic l:LA/s;

.field public final synthetic m:LS/q;

.field public final synthetic n:LS/q;

.field public final synthetic o:LS/q;

.field public final synthetic p:LS/q;

.field public final synthetic q:Lu/c;

.field public final synthetic r:LA/b0;

.field public final synthetic s:Z

.field public final synthetic t:Z

.field public final synthetic u:Lkotlin/jvm/functions/Function1;

.field public final synthetic v:LD/N;

.field public final synthetic w:LL0/b;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function3;Lw/Q;Lz0/G;IILw/n0;LF0/y;LA/s;LS/q;LS/q;LS/q;LS/q;Lu/c;LA/b0;ZZLkotlin/jvm/functions/Function1;LD/N;LL0/b;)V
    .locals 2

    move-object v0, p0

    move-object v1, p1

    .line 1
    iput-object v1, v0, Lw/q;->e:Lkotlin/jvm/functions/Function3;

    move-object v1, p2

    iput-object v1, v0, Lw/q;->f:Lw/Q;

    move-object v1, p3

    iput-object v1, v0, Lw/q;->g:Lz0/G;

    move v1, p4

    iput v1, v0, Lw/q;->h:I

    move v1, p5

    iput v1, v0, Lw/q;->i:I

    move-object v1, p6

    iput-object v1, v0, Lw/q;->j:Lw/n0;

    move-object v1, p7

    iput-object v1, v0, Lw/q;->k:LF0/y;

    move-object v1, p8

    iput-object v1, v0, Lw/q;->l:LA/s;

    move-object v1, p9

    iput-object v1, v0, Lw/q;->m:LS/q;

    move-object v1, p10

    iput-object v1, v0, Lw/q;->n:LS/q;

    move-object v1, p11

    iput-object v1, v0, Lw/q;->o:LS/q;

    move-object v1, p12

    iput-object v1, v0, Lw/q;->p:LS/q;

    move-object v1, p13

    iput-object v1, v0, Lw/q;->q:Lu/c;

    move-object/from16 v1, p14

    iput-object v1, v0, Lw/q;->r:LA/b0;

    move/from16 v1, p15

    iput-boolean v1, v0, Lw/q;->s:Z

    move/from16 v1, p16

    iput-boolean v1, v0, Lw/q;->t:Z

    move-object/from16 v1, p17

    iput-object v1, v0, Lw/q;->u:Lkotlin/jvm/functions/Function1;

    move-object/from16 v1, p18

    iput-object v1, v0, Lw/q;->v:LD/N;

    move-object/from16 v1, p19

    iput-object v1, v0, Lw/q;->w:LL0/b;

    const/4 v1, 0x2

    invoke-direct {p0, v1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LG/p;

    .line 6
    .line 7
    move-object/from16 v2, p2

    .line 8
    .line 9
    check-cast v2, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    and-int/lit8 v2, v2, 0x3

    .line 16
    .line 17
    const/4 v3, 0x2

    .line 18
    if-ne v2, v3, :cond_1

    .line 19
    .line 20
    invoke-virtual {v1}, LG/p;->B()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-nez v2, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {v1}, LG/p;->P()V

    .line 28
    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    :goto_0
    new-instance v2, Lw/p;

    .line 32
    .line 33
    move-object v3, v2

    .line 34
    iget-object v4, v0, Lw/q;->f:Lw/Q;

    .line 35
    .line 36
    iget-object v9, v0, Lw/q;->k:LF0/y;

    .line 37
    .line 38
    iget-object v5, v0, Lw/q;->r:LA/b0;

    .line 39
    .line 40
    move-object/from16 v16, v5

    .line 41
    .line 42
    iget-object v5, v0, Lw/q;->v:LD/N;

    .line 43
    .line 44
    move-object/from16 v20, v5

    .line 45
    .line 46
    iget-object v5, v0, Lw/q;->w:LL0/b;

    .line 47
    .line 48
    move-object/from16 v21, v5

    .line 49
    .line 50
    iget-object v5, v0, Lw/q;->g:Lz0/G;

    .line 51
    .line 52
    iget v6, v0, Lw/q;->h:I

    .line 53
    .line 54
    iget v7, v0, Lw/q;->i:I

    .line 55
    .line 56
    iget-object v8, v0, Lw/q;->j:Lw/n0;

    .line 57
    .line 58
    iget-object v10, v0, Lw/q;->l:LA/s;

    .line 59
    .line 60
    iget-object v11, v0, Lw/q;->m:LS/q;

    .line 61
    .line 62
    iget-object v12, v0, Lw/q;->n:LS/q;

    .line 63
    .line 64
    iget-object v13, v0, Lw/q;->o:LS/q;

    .line 65
    .line 66
    iget-object v14, v0, Lw/q;->p:LS/q;

    .line 67
    .line 68
    iget-object v15, v0, Lw/q;->q:Lu/c;

    .line 69
    .line 70
    move-object/from16 p1, v1

    .line 71
    .line 72
    iget-boolean v1, v0, Lw/q;->s:Z

    .line 73
    .line 74
    move/from16 v17, v1

    .line 75
    .line 76
    iget-boolean v1, v0, Lw/q;->t:Z

    .line 77
    .line 78
    move/from16 v18, v1

    .line 79
    .line 80
    iget-object v1, v0, Lw/q;->u:Lkotlin/jvm/functions/Function1;

    .line 81
    .line 82
    move-object/from16 v19, v1

    .line 83
    .line 84
    invoke-direct/range {v3 .. v21}, Lw/p;-><init>(Lw/Q;Lz0/G;IILw/n0;LF0/y;LA/s;LS/q;LS/q;LS/q;LS/q;Lu/c;LA/b0;ZZLkotlin/jvm/functions/Function1;LD/N;LL0/b;)V

    .line 85
    .line 86
    .line 87
    const v1, 0x7925855b

    .line 88
    .line 89
    .line 90
    move-object/from16 v3, p1

    .line 91
    .line 92
    invoke-static {v1, v2, v3}, LO/t;->b(ILr1/c;LG/p;)LO/o;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    const/4 v2, 0x6

    .line 97
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    iget-object v4, v0, Lw/q;->e:Lkotlin/jvm/functions/Function3;

    .line 102
    .line 103
    invoke-interface {v4, v1, v3, v2}, Lkotlin/jvm/functions/Function3;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    :goto_1
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 107
    .line 108
    return-object v1
.end method
