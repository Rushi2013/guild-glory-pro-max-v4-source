.class public final LD/r;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:LO/o;

.field public final synthetic g:Lkotlin/jvm/functions/Function0;

.field public final synthetic h:LS/q;

.field public final synthetic i:Lkotlin/jvm/functions/Function2;

.field public final synthetic j:Lkotlin/jvm/functions/Function2;

.field public final synthetic k:Z

.field public final synthetic l:LD/U;

.field public final synthetic m:Lr/H;

.field public final synthetic n:Lq/i;

.field public final synthetic o:I


# direct methods
.method public synthetic constructor <init>(LO/o;Lkotlin/jvm/functions/Function0;LS/q;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLD/U;Lr/H;Lq/i;II)V
    .locals 0

    .line 1
    iput p11, p0, LD/r;->e:I

    iput-object p1, p0, LD/r;->f:LO/o;

    iput-object p2, p0, LD/r;->g:Lkotlin/jvm/functions/Function0;

    iput-object p3, p0, LD/r;->h:LS/q;

    iput-object p4, p0, LD/r;->i:Lkotlin/jvm/functions/Function2;

    iput-object p5, p0, LD/r;->j:Lkotlin/jvm/functions/Function2;

    iput-boolean p6, p0, LD/r;->k:Z

    iput-object p7, p0, LD/r;->l:LD/U;

    iput-object p8, p0, LD/r;->m:Lr/H;

    iput-object p9, p0, LD/r;->n:Lq/i;

    iput p10, p0, LD/r;->o:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    iget v0, p0, LD/r;->e:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    move-object v10, p1

    .line 7
    check-cast v10, LG/p;

    .line 8
    .line 9
    check-cast p2, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    iget p1, p0, LD/r;->o:I

    .line 15
    .line 16
    or-int/lit8 p1, p1, 0x1

    .line 17
    .line 18
    invoke-static {p1}, LG/d;->T(I)I

    .line 19
    .line 20
    .line 21
    move-result v11

    .line 22
    iget-object v1, p0, LD/r;->f:LO/o;

    .line 23
    .line 24
    iget-boolean v6, p0, LD/r;->k:Z

    .line 25
    .line 26
    iget-object v7, p0, LD/r;->l:LD/U;

    .line 27
    .line 28
    iget-object v2, p0, LD/r;->g:Lkotlin/jvm/functions/Function0;

    .line 29
    .line 30
    iget-object v3, p0, LD/r;->h:LS/q;

    .line 31
    .line 32
    iget-object v4, p0, LD/r;->i:Lkotlin/jvm/functions/Function2;

    .line 33
    .line 34
    iget-object v5, p0, LD/r;->j:Lkotlin/jvm/functions/Function2;

    .line 35
    .line 36
    iget-object v8, p0, LD/r;->m:Lr/H;

    .line 37
    .line 38
    iget-object v9, p0, LD/r;->n:Lq/i;

    .line 39
    .line 40
    invoke-static/range {v1 .. v11}, LD/Z;->b(LO/o;Lkotlin/jvm/functions/Function0;LS/q;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLD/U;Lr/H;Lq/i;LG/p;I)V

    .line 41
    .line 42
    .line 43
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 44
    .line 45
    return-object p1

    .line 46
    :pswitch_0
    move-object v9, p1

    .line 47
    check-cast v9, LG/p;

    .line 48
    .line 49
    check-cast p2, Ljava/lang/Number;

    .line 50
    .line 51
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 52
    .line 53
    .line 54
    iget p1, p0, LD/r;->o:I

    .line 55
    .line 56
    or-int/lit8 p1, p1, 0x1

    .line 57
    .line 58
    invoke-static {p1}, LG/d;->T(I)I

    .line 59
    .line 60
    .line 61
    move-result v10

    .line 62
    iget-object v0, p0, LD/r;->f:LO/o;

    .line 63
    .line 64
    iget-boolean v5, p0, LD/r;->k:Z

    .line 65
    .line 66
    iget-object v6, p0, LD/r;->l:LD/U;

    .line 67
    .line 68
    iget-object v1, p0, LD/r;->g:Lkotlin/jvm/functions/Function0;

    .line 69
    .line 70
    iget-object v2, p0, LD/r;->h:LS/q;

    .line 71
    .line 72
    iget-object v3, p0, LD/r;->i:Lkotlin/jvm/functions/Function2;

    .line 73
    .line 74
    iget-object v4, p0, LD/r;->j:Lkotlin/jvm/functions/Function2;

    .line 75
    .line 76
    iget-object v7, p0, LD/r;->m:Lr/H;

    .line 77
    .line 78
    iget-object v8, p0, LD/r;->n:Lq/i;

    .line 79
    .line 80
    invoke-static/range {v0 .. v10}, LD/s;->b(LO/o;Lkotlin/jvm/functions/Function0;LS/q;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLD/U;Lr/H;Lq/i;LG/p;I)V

    .line 81
    .line 82
    .line 83
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 84
    .line 85
    return-object p1

    .line 86
    nop

    .line 87
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
