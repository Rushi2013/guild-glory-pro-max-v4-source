.class public final LP1/a;
.super Lx1/c;
.source "SourceFile"


# instance fields
.field public g:LQ1/t;

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:LA/Z;

.field public j:I


# direct methods
.method public constructor <init>(LA/Z;Lv1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP1/a;->i:LA/Z;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lx1/c;-><init>(Lv1/d;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iput-object p1, p0, LP1/a;->h:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LP1/a;->j:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LP1/a;->j:I

    .line 9
    .line 10
    iget-object p1, p0, LP1/a;->i:LA/Z;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, LA/Z;->i(LP1/f;Lv1/d;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
