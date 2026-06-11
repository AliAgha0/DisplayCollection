package project1;

import bag.Bag;
import bag.BagInterface;
import cs2.TextShape;
import student.TestableRandom;
import cs2.Window;
import cs2.Button;
import cs2.WindowSide;
import java.awt.Color;

// -------------------------------------------------------------------------
/**
 * Shape Window class
 * 
 * @author ali_a
 * @version Feb 2, 2026
 */
public class ShapeWindow
{
    // ~ Fields ................................................................
    private Window window;
    private TextShape textShape;
    private Button quitButton;
    private BagInterface<String> itemBag;
    private Button chooseButton;
    // ~ Constructors ..........................................................

    /**
     * shape window constructor
     * 
     * @param itemBag
     *            item bag
     */
    public ShapeWindow(BagInterface<String> itemBag)
    {
        this.window = new Window();
        this.window.setTitle("Project1");
        this.itemBag = itemBag;
        this.quitButton = new Button("quit");
        this.quitButton.onClick(this, "clickedQuit");
        this.window.addButton(this.quitButton, WindowSide.NORTH);

        this.chooseButton = new Button("choose");
        this.chooseButton.onClick(this, "clickedChoose");
        this.window.addButton(this.chooseButton, WindowSide.SOUTH);

        this.textShape = new TextShape(0, 0, "");
        this.window.addShape(this.textShape);
    }

    // ~Public Methods ........................................................


    /**
     * clicked quit method
     * 
     * @param button
     *            button
     */
    public void clickedQuit(Button button)
    {
        System.exit(0);
    }


    /**
     * clicked choose method
     * 
     * @param button
     *            button
     */
    public void clickedChoose(Button button)
    {

        if (!itemBag.isEmpty())
        {
            String item = itemBag.remove();
            this.textShape.setText(item);
        }
        else
        {
            this.textShape.setText("No more items.");
        }
        window.repaint();
        colorText();
        centerText();
    }


    /**
     * color text method
     */
    private void colorText()
    {
        String text = textShape.getText();

        if (text.contains("red"))
        {
            textShape.setForegroundColor(Color.RED);
        }
        else if (text.contains("blue"))
        {
            textShape.setForegroundColor(Color.BLUE);
        }
        else
        {
            textShape.setForegroundColor(Color.BLACK);
        }
    }


    /**
     * center text method
     */
    private void centerText()
    {
        int x = (window.getGraphPanelWidth() - textShape.getWidth()) / 2;
        int y = (window.getGraphPanelHeight() - textShape.getHeight()) / 2;
        textShape.moveTo(x, y);
    }
}
