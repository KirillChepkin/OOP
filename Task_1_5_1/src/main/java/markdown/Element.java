package markdown;

public abstract class Element {
    public abstract String serialize();

    public abstract boolean equals(Object obj);

    @Override
    public abstract int hashCode();
}