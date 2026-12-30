.class public final LD/k;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Lkotlin/jvm/functions/Function0;

.field public final synthetic g:LO/o;

.field public final synthetic h:LS/q;

.field public final synthetic i:Lkotlin/jvm/functions/Function2;

.field public final synthetic j:Lkotlin/jvm/functions/Function2;

.field public final synthetic k:Lkotlin/jvm/functions/Function2;

.field public final synthetic l:Lkotlin/jvm/functions/Function2;

.field public final synthetic m:LZ/O;

.field public final synthetic n:J

.field public final synthetic o:J

.field public final synthetic p:J

.field public final synthetic q:J

.field public final synthetic r:F

.field public final synthetic s:LO0/w;

.field public final synthetic t:I

.field public final synthetic u:I


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function0;LO/o;LS/q;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LZ/O;JJJJFLO0/w;III)V
    .locals 3

    .line 1
    move-object v0, p0

    move/from16 v1, p21

    iput v1, v0, LD/k;->e:I

    move-object v1, p1

    iput-object v1, v0, LD/k;->f:Lkotlin/jvm/functions/Function0;

    move-object v1, p2

    iput-object v1, v0, LD/k;->g:LO/o;

    move-object v1, p3

    iput-object v1, v0, LD/k;->h:LS/q;

    move-object v1, p4

    iput-object v1, v0, LD/k;->i:Lkotlin/jvm/functions/Function2;

    move-object v1, p5

    iput-object v1, v0, LD/k;->j:Lkotlin/jvm/functions/Function2;

    move-object v1, p6

    iput-object v1, v0, LD/k;->k:Lkotlin/jvm/functions/Function2;

    move-object v1, p7

    iput-object v1, v0, LD/k;->l:Lkotlin/jvm/functions/Function2;

    move-object v1, p8

    iput-object v1, v0, LD/k;->m:LZ/O;

    move-wide v1, p9

    iput-wide v1, v0, LD/k;->n:J

    move-wide v1, p11

    iput-wide v1, v0, LD/k;->o:J

    move-wide/from16 v1, p13

    iput-wide v1, v0, LD/k;->p:J

    move-wide/from16 v1, p15

    iput-wide v1, v0, LD/k;->q:J

    move/from16 v1, p17

    iput v1, v0, LD/k;->r:F

    move-object/from16 v1, p18

    iput-object v1, v0, LD/k;->s:LO0/w;

    move/from16 v1, p19

    iput v1, v0, LD/k;->t:I

    move/from16 v1, p20

    iput v1, v0, LD/k;->u:I

    const/4 v1, 0x2

    invoke-direct {p0, v1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, LD/k;->e:I

    .line 4
    .line 5
    move-object/from16 v20, p1

    .line 6
    .line 7
    check-cast v20, LG/p;

    .line 8
    .line 9
    packed-switch v1, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    move-object/from16 v1, p2

    .line 13
    .line 14
    check-cast v1, Ljava/lang/Number;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 17
    .line 18
    .line 19
    iget v1, v0, LD/k;->t:I

    .line 20
    .line 21
    or-int/lit8 v1, v1, 0x1

    .line 22
    .line 23
    invoke-static {v1}, LG/d;->T(I)I

    .line 24
    .line 25
    .line 26
    move-result v21

    .line 27
    iget v1, v0, LD/k;->u:I

    .line 28
    .line 29
    invoke-static {v1}, LG/d;->T(I)I

    .line 30
    .line 31
    .line 32
    move-result v22

    .line 33
    iget-object v3, v0, LD/k;->g:LO/o;

    .line 34
    .line 35
    iget-wide v14, v0, LD/k;->p:J

    .line 36
    .line 37
    iget-wide v1, v0, LD/k;->q:J

    .line 38
    .line 39
    move-wide/from16 v16, v1

    .line 40
    .line 41
    iget-object v2, v0, LD/k;->f:Lkotlin/jvm/functions/Function0;

    .line 42
    .line 43
    iget-object v4, v0, LD/k;->h:LS/q;

    .line 44
    .line 45
    iget-object v5, v0, LD/k;->i:Lkotlin/jvm/functions/Function2;

    .line 46
    .line 47
    iget-object v6, v0, LD/k;->j:Lkotlin/jvm/functions/Function2;

    .line 48
    .line 49
    iget-object v7, v0, LD/k;->k:Lkotlin/jvm/functions/Function2;

    .line 50
    .line 51
    iget-object v8, v0, LD/k;->l:Lkotlin/jvm/functions/Function2;

    .line 52
    .line 53
    iget-object v9, v0, LD/k;->m:LZ/O;

    .line 54
    .line 55
    iget-wide v10, v0, LD/k;->n:J

    .line 56
    .line 57
    iget-wide v12, v0, LD/k;->o:J

    .line 58
    .line 59
    iget v1, v0, LD/k;->r:F

    .line 60
    .line 61
    move/from16 v18, v1

    .line 62
    .line 63
    iget-object v1, v0, LD/k;->s:LO0/w;

    .line 64
    .line 65
    move-object/from16 v19, v1

    .line 66
    .line 67
    invoke-static/range {v2 .. v22}, LD/k0;->a(Lkotlin/jvm/functions/Function0;LO/o;LS/q;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LZ/O;JJJJFLO0/w;LG/p;II)V

    .line 68
    .line 69
    .line 70
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 71
    .line 72
    return-object v1

    .line 73
    :pswitch_0
    move-object/from16 v1, p2

    .line 74
    .line 75
    check-cast v1, Ljava/lang/Number;

    .line 76
    .line 77
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 78
    .line 79
    .line 80
    iget v1, v0, LD/k;->t:I

    .line 81
    .line 82
    or-int/lit8 v1, v1, 0x1

    .line 83
    .line 84
    invoke-static {v1}, LG/d;->T(I)I

    .line 85
    .line 86
    .line 87
    move-result v21

    .line 88
    iget v1, v0, LD/k;->u:I

    .line 89
    .line 90
    invoke-static {v1}, LG/d;->T(I)I

    .line 91
    .line 92
    .line 93
    move-result v22

    .line 94
    iget-object v3, v0, LD/k;->g:LO/o;

    .line 95
    .line 96
    iget-wide v14, v0, LD/k;->p:J

    .line 97
    .line 98
    iget-wide v1, v0, LD/k;->q:J

    .line 99
    .line 100
    move-wide/from16 v16, v1

    .line 101
    .line 102
    iget-object v2, v0, LD/k;->f:Lkotlin/jvm/functions/Function0;

    .line 103
    .line 104
    iget-object v4, v0, LD/k;->h:LS/q;

    .line 105
    .line 106
    iget-object v5, v0, LD/k;->i:Lkotlin/jvm/functions/Function2;

    .line 107
    .line 108
    iget-object v6, v0, LD/k;->j:Lkotlin/jvm/functions/Function2;

    .line 109
    .line 110
    iget-object v7, v0, LD/k;->k:Lkotlin/jvm/functions/Function2;

    .line 111
    .line 112
    iget-object v8, v0, LD/k;->l:Lkotlin/jvm/functions/Function2;

    .line 113
    .line 114
    iget-object v9, v0, LD/k;->m:LZ/O;

    .line 115
    .line 116
    iget-wide v10, v0, LD/k;->n:J

    .line 117
    .line 118
    iget-wide v12, v0, LD/k;->o:J

    .line 119
    .line 120
    iget v1, v0, LD/k;->r:F

    .line 121
    .line 122
    move/from16 v18, v1

    .line 123
    .line 124
    iget-object v1, v0, LD/k;->s:LO0/w;

    .line 125
    .line 126
    move-object/from16 v19, v1

    .line 127
    .line 128
    invoke-static/range {v2 .. v22}, LD/n;->c(Lkotlin/jvm/functions/Function0;LO/o;LS/q;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LZ/O;JJJJFLO0/w;LG/p;II)V

    .line 129
    .line 130
    .line 131
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 132
    .line 133
    return-object v1

    .line 134
    nop

    .line 135
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
