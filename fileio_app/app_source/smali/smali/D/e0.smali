.class public final LD/e0;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:LS/q;

.field public final synthetic g:J

.field public final synthetic h:J

.field public final synthetic i:I

.field public final synthetic j:F

.field public final synthetic k:I


# direct methods
.method public constructor <init>(LS/q;JFJII)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LD/e0;->e:I

    .line 1
    iput-object p1, p0, LD/e0;->f:LS/q;

    iput-wide p2, p0, LD/e0;->g:J

    iput p4, p0, LD/e0;->j:F

    iput-wide p5, p0, LD/e0;->h:J

    iput p7, p0, LD/e0;->i:I

    iput p8, p0, LD/e0;->k:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method

.method public constructor <init>(LS/q;JJIFI)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LD/e0;->e:I

    .line 2
    iput-object p1, p0, LD/e0;->f:LS/q;

    iput-wide p2, p0, LD/e0;->g:J

    iput-wide p4, p0, LD/e0;->h:J

    iput p6, p0, LD/e0;->i:I

    iput p7, p0, LD/e0;->j:F

    iput p8, p0, LD/e0;->k:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    iget v0, p0, LD/e0;->e:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    move-object v8, p1

    .line 7
    check-cast v8, LG/p;

    .line 8
    .line 9
    check-cast p2, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    iget p1, p0, LD/e0;->k:I

    .line 15
    .line 16
    or-int/lit8 p1, p1, 0x1

    .line 17
    .line 18
    invoke-static {p1}, LG/d;->T(I)I

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    iget-wide v4, p0, LD/e0;->g:J

    .line 23
    .line 24
    iget-wide v6, p0, LD/e0;->h:J

    .line 25
    .line 26
    iget-object v9, p0, LD/e0;->f:LS/q;

    .line 27
    .line 28
    iget v2, p0, LD/e0;->i:I

    .line 29
    .line 30
    iget v1, p0, LD/e0;->j:F

    .line 31
    .line 32
    invoke-static/range {v1 .. v9}, LD/i0;->b(FIIJJLG/p;LS/q;)V

    .line 33
    .line 34
    .line 35
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 36
    .line 37
    return-object p1

    .line 38
    :pswitch_0
    move-object v7, p1

    .line 39
    check-cast v7, LG/p;

    .line 40
    .line 41
    check-cast p2, Ljava/lang/Number;

    .line 42
    .line 43
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 44
    .line 45
    .line 46
    iget p1, p0, LD/e0;->k:I

    .line 47
    .line 48
    or-int/lit8 p1, p1, 0x1

    .line 49
    .line 50
    invoke-static {p1}, LG/d;->T(I)I

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    iget-wide v3, p0, LD/e0;->g:J

    .line 55
    .line 56
    iget v0, p0, LD/e0;->j:F

    .line 57
    .line 58
    iget-object v8, p0, LD/e0;->f:LS/q;

    .line 59
    .line 60
    iget-wide v5, p0, LD/e0;->h:J

    .line 61
    .line 62
    iget v1, p0, LD/e0;->i:I

    .line 63
    .line 64
    invoke-static/range {v0 .. v8}, LD/i0;->a(FIIJJLG/p;LS/q;)V

    .line 65
    .line 66
    .line 67
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 68
    .line 69
    return-object p1

    .line 70
    nop

    .line 71
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
