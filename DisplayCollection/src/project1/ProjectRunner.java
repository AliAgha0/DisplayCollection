package project1;

import bag.Bag;
import bag.BagInterface;
import cs2.TextShape;
import student.TestableRandom;
import cs2.Window;
import cs2.Button;
import cs2.WindowSide;

/**
 * // -------------------------------------------------------------------------
 * /** project runner class
 * 
 * @author ali_a
 * @version Feb 8, 2026
 */
public class ProjectRunner
{
    // ~ Fields ................................................................

    // ~ Constructors ..........................................................

    // ~Public Methods ........................................................
    /**
     * empty method
     */
    public ProjectRunner()
    {

    }


    /**
     * psf
     * 
     * @param args
     *            argument
     */
    public static void main(String[] args)
    {
        DisplayCollection collection = new DisplayCollection();

        ShapeWindow window = new ShapeWindow(collection.getItemBag());
    }
}
