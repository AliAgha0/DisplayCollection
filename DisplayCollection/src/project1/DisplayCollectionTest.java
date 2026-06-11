package project1;

import bag.BagInterface;
import student.TestableRandom;

/**
 * // -------------------------------------------------------------------------
 * /** display collection test class
 * 
 * @author ali_a
 * @version Feb 8, 2026
 */
public class DisplayCollectionTest
    extends student.TestCase
{
    // ~ Fields ................................................................

    // ~ Constructors ..........................................................
    /**
     * set up method
     */
    public void setUp()
    {
        // method intentionally left empty because no fields
    }
    // ~Public Methods ........................................................


    /**
     * tests bag contents
     */
    public void testBagContents()
    {
        DisplayCollection dc = new DisplayCollection();
        BagInterface<String> bag = dc.getItemBag();
        while (!bag.isEmpty())
        {
            String item = bag.remove();
            assertTrue(
                item.equals(DisplayCollection.STRINGS[0])
                    || item.equals(DisplayCollection.STRINGS[1])
                    || item.equals(DisplayCollection.STRINGS[2])
                    || item.equals(DisplayCollection.STRINGS[3]));
        }
    }


    /**
     * tests bag size
     */
    public void testBagSize()
    {
        for (int i = 5; i <= 15; i++)
        {
            TestableRandom.setNextInts(i - 5);
            DisplayCollection dc = new DisplayCollection();
            assertEquals(i, dc.getItemBag().getCurrentSize());
        }

    }

}
