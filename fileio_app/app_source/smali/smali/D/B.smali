.class public final LD/B;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Lkotlin/jvm/functions/Function0;

.field public final synthetic g:LS/q;

.field public final synthetic h:Z

.field public final synthetic i:LZ/O;

.field public final synthetic j:LD/t;

.field public final synthetic k:Lr/H;

.field public final synthetic l:Lq/i;

.field public final synthetic m:I


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function0;LS/q;ZLZ/O;LD/t;LD/k0;Lr/H;Lq/i;II)V
    .locals 0

    .line 1
    const/4 p6, 0x2

    .line 2
    iput p10, p0, LD/B;->e:I

    .line 3
    .line 4
    packed-switch p10, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    sget-object p10, Lo1/c;->a:LO/o;

    .line 8
    .line 9
    iput-object p1, p0, LD/B;->f:Lkotlin/jvm/functions/Function0;

    .line 10
    .line 11
    iput-object p2, p0, LD/B;->g:LS/q;

    .line 12
    .line 13
    iput-boolean p3, p0, LD/B;->h:Z

    .line 14
    .line 15
    iput-object p4, p0, LD/B;->i:LZ/O;

    .line 16
    .line 17
    iput-object p5, p0, LD/B;->j:LD/t;

    .line 18
    .line 19
    iput-object p7, p0, LD/B;->k:Lr/H;

    .line 20
    .line 21
    iput-object p8, p0, LD/B;->l:Lq/i;

    .line 22
    .line 23
    iput p9, p0, LD/B;->m:I

    .line 24
    .line 25
    invoke-direct {p0, p6}, LD1/j;-><init>(I)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :pswitch_0
    sget-object p10, Lo1/c;->a:LO/o;

    .line 30
    .line 31
    iput-object p1, p0, LD/B;->f:Lkotlin/jvm/functions/Function0;

    .line 32
    .line 33
    iput-object p2, p0, LD/B;->g:LS/q;

    .line 34
    .line 35
    iput-boolean p3, p0, LD/B;->h:Z

    .line 36
    .line 37
    iput-object p4, p0, LD/B;->i:LZ/O;

    .line 38
    .line 39
    iput-object p5, p0, LD/B;->j:LD/t;

    .line 40
    .line 41
    iput-object p7, p0, LD/B;->k:Lr/H;

    .line 42
    .line 43
    iput-object p8, p0, LD/B;->l:Lq/i;

    .line 44
    .line 45
    iput p9, p0, LD/B;->m:I

    .line 46
    .line 47
    invoke-direct {p0, p6}, LD1/j;-><init>(I)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 4
    .line 5
    iget v2, v0, LD/B;->m:I

    .line 6
    .line 7
    iget v3, v0, LD/B;->e:I

    .line 8
    .line 9
    packed-switch v3, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    move-object/from16 v12, p1

    .line 13
    .line 14
    check-cast v12, LG/p;

    .line 15
    .line 16
    move-object/from16 v3, p2

    .line 17
    .line 18
    check-cast v3, Ljava/lang/Number;

    .line 19
    .line 20
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 21
    .line 22
    .line 23
    or-int/lit8 v2, v2, 0x1

    .line 24
    .line 25
    invoke-static {v2}, LG/d;->T(I)I

    .line 26
    .line 27
    .line 28
    move-result v13

    .line 29
    sget-object v2, Lo1/c;->a:LO/o;

    .line 30
    .line 31
    const/4 v9, 0x0

    .line 32
    iget-object v10, v0, LD/B;->k:Lr/H;

    .line 33
    .line 34
    iget-object v4, v0, LD/B;->f:Lkotlin/jvm/functions/Function0;

    .line 35
    .line 36
    iget-object v5, v0, LD/B;->g:LS/q;

    .line 37
    .line 38
    iget-boolean v6, v0, LD/B;->h:Z

    .line 39
    .line 40
    iget-object v7, v0, LD/B;->i:LZ/O;

    .line 41
    .line 42
    iget-object v8, v0, LD/B;->j:LD/t;

    .line 43
    .line 44
    iget-object v11, v0, LD/B;->l:Lq/i;

    .line 45
    .line 46
    invoke-static/range {v4 .. v13}, LD/k0;->d(Lkotlin/jvm/functions/Function0;LS/q;ZLZ/O;LD/t;LD/k0;Lr/H;Lq/i;LG/p;I)V

    .line 47
    .line 48
    .line 49
    return-object v1

    .line 50
    :pswitch_0
    move-object/from16 v22, p1

    .line 51
    .line 52
    check-cast v22, LG/p;

    .line 53
    .line 54
    move-object/from16 v3, p2

    .line 55
    .line 56
    check-cast v3, Ljava/lang/Number;

    .line 57
    .line 58
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 59
    .line 60
    .line 61
    or-int/lit8 v2, v2, 0x1

    .line 62
    .line 63
    invoke-static {v2}, LG/d;->T(I)I

    .line 64
    .line 65
    .line 66
    move-result v23

    .line 67
    sget-object v2, Lo1/c;->a:LO/o;

    .line 68
    .line 69
    const/16 v19, 0x0

    .line 70
    .line 71
    iget-object v2, v0, LD/B;->k:Lr/H;

    .line 72
    .line 73
    iget-object v14, v0, LD/B;->f:Lkotlin/jvm/functions/Function0;

    .line 74
    .line 75
    iget-object v15, v0, LD/B;->g:LS/q;

    .line 76
    .line 77
    iget-boolean v3, v0, LD/B;->h:Z

    .line 78
    .line 79
    iget-object v4, v0, LD/B;->i:LZ/O;

    .line 80
    .line 81
    iget-object v5, v0, LD/B;->j:LD/t;

    .line 82
    .line 83
    iget-object v6, v0, LD/B;->l:Lq/i;

    .line 84
    .line 85
    move/from16 v16, v3

    .line 86
    .line 87
    move-object/from16 v17, v4

    .line 88
    .line 89
    move-object/from16 v18, v5

    .line 90
    .line 91
    move-object/from16 v20, v2

    .line 92
    .line 93
    move-object/from16 v21, v6

    .line 94
    .line 95
    invoke-static/range {v14 .. v23}, LD/k0;->b(Lkotlin/jvm/functions/Function0;LS/q;ZLZ/O;LD/t;LD/k0;Lr/H;Lq/i;LG/p;I)V

    .line 96
    .line 97
    .line 98
    return-object v1

    .line 99
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
