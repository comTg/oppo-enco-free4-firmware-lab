package ba;
public final synthetic class x$b implements androidx.lifecycle.v, kotlin.jvm.internal.g {
    public final synthetic Aa.y a;

    public x$b(Aa.y p1)
    {
        this.a = p1;
        return;
    }

    public final boolean equals(Object p3)
    {
        if ((!(p3 instanceof androidx.lifecycle.v)) || (!(p3 instanceof kotlin.jvm.internal.g))) {
            return 0;
        } else {
            return kotlin.jvm.internal.i.a(this.getFunctionDelegate(), ((kotlin.jvm.internal.g) p3).getFunctionDelegate());
        }
    }

    public final sd.a getFunctionDelegate()
    {
        return this.a;
    }

    public final int hashCode()
    {
        return this.getFunctionDelegate().hashCode();
    }

    public final synthetic void onChanged(Object p2)
    {
        this.a.invoke(p2);
        return;
    }
}
