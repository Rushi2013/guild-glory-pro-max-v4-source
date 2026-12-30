.class public final Lo/b;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Z

.field public final synthetic g:LS/q;

.field public final synthetic h:I

.field public final synthetic i:Ljava/lang/Object;

.field public final synthetic j:Ljava/lang/Object;

.field public final synthetic k:Lr1/c;

.field public final synthetic l:Lr1/c;


# direct methods
.method public constructor <init>(Ljava/lang/String;ZLo/c;LS/q;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;I)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lo/b;->e:I

    .line 1
    iput-object p1, p0, Lo/b;->i:Ljava/lang/Object;

    iput-boolean p2, p0, Lo/b;->f:Z

    iput-object p3, p0, Lo/b;->j:Ljava/lang/Object;

    iput-object p4, p0, Lo/b;->g:LS/q;

    iput-object p5, p0, Lo/b;->k:Lr1/c;

    check-cast p6, LD1/j;

    iput-object p6, p0, Lo/b;->l:Lr1/c;

    iput p7, p0, Lo/b;->h:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Lo/o;Lkotlin/jvm/functions/Function0;LA/y;LS/q;ZLO/o;I)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lo/b;->e:I

    .line 2
    iput-object p1, p0, Lo/b;->i:Ljava/lang/Object;

    iput-object p2, p0, Lo/b;->j:Ljava/lang/Object;

    iput-object p3, p0, Lo/b;->k:Lr1/c;

    iput-object p4, p0, Lo/b;->g:LS/q;

    iput-boolean p5, p0, Lo/b;->f:Z

    iput-object p6, p0, Lo/b;->l:Lr1/c;

    iput p7, p0, Lo/b;->h:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    iget v0, p0, Lo/b;->e:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    move-object v7, p1

    .line 7
    check-cast v7, LG/p;

    .line 8
    .line 9
    check-cast p2, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    iget p1, p0, Lo/b;->h:I

    .line 15
    .line 16
    or-int/lit8 p1, p1, 0x1

    .line 17
    .line 18
    invoke-static {p1}, LG/d;->T(I)I

    .line 19
    .line 20
    .line 21
    move-result v8

    .line 22
    iget-object p1, p0, Lo/b;->l:Lr1/c;

    .line 23
    .line 24
    move-object v6, p1

    .line 25
    check-cast v6, LD1/j;

    .line 26
    .line 27
    iget-object p1, p0, Lo/b;->j:Ljava/lang/Object;

    .line 28
    .line 29
    move-object v3, p1

    .line 30
    check-cast v3, Lo/c;

    .line 31
    .line 32
    iget-object v4, p0, Lo/b;->g:LS/q;

    .line 33
    .line 34
    iget-object p1, p0, Lo/b;->i:Ljava/lang/Object;

    .line 35
    .line 36
    move-object v1, p1

    .line 37
    check-cast v1, Ljava/lang/String;

    .line 38
    .line 39
    iget-boolean v2, p0, Lo/b;->f:Z

    .line 40
    .line 41
    iget-object p1, p0, Lo/b;->k:Lr1/c;

    .line 42
    .line 43
    move-object v5, p1

    .line 44
    check-cast v5, Lkotlin/jvm/functions/Function3;

    .line 45
    .line 46
    invoke-static/range {v1 .. v8}, Lo/p;->b(Ljava/lang/String;ZLo/c;LS/q;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;LG/p;I)V

    .line 47
    .line 48
    .line 49
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 50
    .line 51
    return-object p1

    .line 52
    :pswitch_0
    move-object v6, p1

    .line 53
    check-cast v6, LG/p;

    .line 54
    .line 55
    check-cast p2, Ljava/lang/Number;

    .line 56
    .line 57
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 58
    .line 59
    .line 60
    iget p1, p0, Lo/b;->h:I

    .line 61
    .line 62
    or-int/lit8 p1, p1, 0x1

    .line 63
    .line 64
    invoke-static {p1}, LG/d;->T(I)I

    .line 65
    .line 66
    .line 67
    move-result v7

    .line 68
    iget-object p1, p0, Lo/b;->l:Lr1/c;

    .line 69
    .line 70
    move-object v5, p1

    .line 71
    check-cast v5, LO/o;

    .line 72
    .line 73
    iget-object p1, p0, Lo/b;->k:Lr1/c;

    .line 74
    .line 75
    move-object v2, p1

    .line 76
    check-cast v2, LA/y;

    .line 77
    .line 78
    iget-object v3, p0, Lo/b;->g:LS/q;

    .line 79
    .line 80
    iget-object p1, p0, Lo/b;->i:Ljava/lang/Object;

    .line 81
    .line 82
    move-object v0, p1

    .line 83
    check-cast v0, Lo/o;

    .line 84
    .line 85
    iget-object p1, p0, Lo/b;->j:Ljava/lang/Object;

    .line 86
    .line 87
    move-object v1, p1

    .line 88
    check-cast v1, Lkotlin/jvm/functions/Function0;

    .line 89
    .line 90
    iget-boolean v4, p0, Lo/b;->f:Z

    .line 91
    .line 92
    invoke-static/range {v0 .. v7}, LY/d;->m(Lo/o;Lkotlin/jvm/functions/Function0;LA/y;LS/q;ZLO/o;LG/p;I)V

    .line 93
    .line 94
    .line 95
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 96
    .line 97
    return-object p1

    .line 98
    nop

    .line 99
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
