package project1;

import bag.Bag;
import bag.BagInterface;
import student.TestableRandom;

/**
 * // -------------------------------------------------------------------------
 * /** display collection class
 * 
 * @author ali_a
 * @version Feb 8, 2026
 */
public class DisplayCollection
{
    // ~ Fields ................................................................
    private BagInterface<String> itemBag;
    /**
     * psf method
     */
    public static final String[] STRINGS =
        { "red circle", "blue circle", "red square", "blue square" };

    // ~ Constructors ..........................................................
    /**
     * display collection method
     */
    public DisplayCollection()
    {
        this.itemBag = new Bag<>();
        TestableRandom random = new TestableRandom();
        int x = random.nextInt(11) + 5;

        for (int i = 0; i < x; i++)
        {
            int randomItem = random.nextInt(STRINGS.length);
            this.itemBag.add(STRINGS[randomItem]);
        }
    }


    // ~Public Methods ........................................................
    /**
     * interface
     * 
     * @return itemBag item bag
     */
    public BagInterface<String> getItemBag()
    {
        return itemBag;
    }
}
