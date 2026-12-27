package markdown;

/**
 * Base class for all Markdown elements.
 */
public abstract class Element {

    /**
     * Serializes the element into Markdown.
     *
     * @return the serialized Markdown representation
     */
    public abstract String serialize();

    /**
     * Compares this element with another object.
     *
     * @param obj the object to compare with
     * @return {@code true} if the objects are equal
     */
    @Override
    public abstract boolean equals(Object obj);

    /**
     * Returns the hash code of this element.
     *
     * @return the hash code
     */
    @Override
    public abstract int hashCode();
}