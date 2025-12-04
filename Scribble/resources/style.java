import // line of imports at top
import //
import //

/**
 * General overview of file
 * <p>
 *     Small paragraph to fully explain what it is that we have done here
 * </p>
 *
 * @author augward, hawkIDs, ..., ...
 */
public class style /*...*/ {
    // Variables ...
    private int i = 0;
    private int j = 1;

    private boolean temp = true;
    private boolean example = true;
// Just here to show space practices, don't put in real docs
//
    /**
     * Java doc comments for constructor/start... comments above
     *
     * @param ...
     * @return ...
     * @throws ...
     */
    public Style() {

    }
//
//
    /**
     * Bloock for getters and setters
     *
     * @return
     */
    public int getI() {
        return i;
    }
//
    /**
     *
     * @param i
     */
    public void setI(int i) {
        this.i = i;
    }
//
//
    /**
     * Helper methods for constructors etc, plus toString
     *
     * @return
     */
    public int helperMethod() {
        return i + j;
    }
//
//
    /**
     * Block section for the heavier hitting code
     *
     * @return
     */
    public int importantMethod() {
        return i * j;
    }
}