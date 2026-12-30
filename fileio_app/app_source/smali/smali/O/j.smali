.class public final LO/j;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:I

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;

.field public final synthetic i:Ljava/lang/Object;

.field public final synthetic j:Ljava/lang/Object;

.field public final synthetic k:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;II)V
    .locals 0

    .line 1
    iput p7, p0, LO/j;->e:I

    iput-object p1, p0, LO/j;->g:Ljava/lang/Object;

    iput-object p2, p0, LO/j;->h:Ljava/lang/Object;

    iput-object p3, p0, LO/j;->i:Ljava/lang/Object;

    iput-object p4, p0, LO/j;->j:Ljava/lang/Object;

    iput-object p5, p0, LO/j;->k:Ljava/lang/Object;

    iput p6, p0, LO/j;->f:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    iget v0, p0, LO/j;->e:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    move-object v6, p1

    .line 7
    check-cast v6, LG/p;

    .line 8
    .line 9
    check-cast p2, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    iget p1, p0, LO/j;->f:I

    .line 15
    .line 16
    or-int/lit8 p1, p1, 0x1

    .line 17
    .line 18
    invoke-static {p1}, LG/d;->T(I)I

    .line 19
    .line 20
    .line 21
    move-result v7

    .line 22
    iget-object p1, p0, LO/j;->k:Ljava/lang/Object;

    .line 23
    .line 24
    move-object v5, p1

    .line 25
    check-cast v5, LA/y;

    .line 26
    .line 27
    iget-object p1, p0, LO/j;->h:Ljava/lang/Object;

    .line 28
    .line 29
    move-object v2, p1

    .line 30
    check-cast v2, Lkotlin/jvm/functions/Function0;

    .line 31
    .line 32
    iget-object p1, p0, LO/j;->i:Ljava/lang/Object;

    .line 33
    .line 34
    move-object v3, p1

    .line 35
    check-cast v3, LS/q;

    .line 36
    .line 37
    iget-object p1, p0, LO/j;->g:Ljava/lang/Object;

    .line 38
    .line 39
    move-object v1, p1

    .line 40
    check-cast v1, Lo/h;

    .line 41
    .line 42
    iget-object p1, p0, LO/j;->j:Ljava/lang/Object;

    .line 43
    .line 44
    move-object v4, p1

    .line 45
    check-cast v4, Lo/c;

    .line 46
    .line 47
    invoke-static/range {v1 .. v7}, Lo/p;->d(Lo/h;Lkotlin/jvm/functions/Function0;LS/q;Lo/c;LA/y;LG/p;I)V

    .line 48
    .line 49
    .line 50
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 51
    .line 52
    return-object p1

    .line 53
    :pswitch_0
    move-object v5, p1

    .line 54
    check-cast v5, LG/p;

    .line 55
    .line 56
    check-cast p2, Ljava/lang/Number;

    .line 57
    .line 58
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 59
    .line 60
    .line 61
    iget p1, p0, LO/j;->f:I

    .line 62
    .line 63
    invoke-static {p1}, LG/d;->T(I)I

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    or-int/lit8 v6, p1, 0x1

    .line 68
    .line 69
    iget-object v3, p0, LO/j;->j:Ljava/lang/Object;

    .line 70
    .line 71
    iget-object v4, p0, LO/j;->k:Ljava/lang/Object;

    .line 72
    .line 73
    iget-object p1, p0, LO/j;->g:Ljava/lang/Object;

    .line 74
    .line 75
    move-object v0, p1

    .line 76
    check-cast v0, LO/o;

    .line 77
    .line 78
    iget-object v1, p0, LO/j;->h:Ljava/lang/Object;

    .line 79
    .line 80
    iget-object v2, p0, LO/j;->i:Ljava/lang/Object;

    .line 81
    .line 82
    invoke-virtual/range {v0 .. v6}, LO/o;->d(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;LG/p;I)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 86
    .line 87
    return-object p1

    .line 88
    nop

    .line 89
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
