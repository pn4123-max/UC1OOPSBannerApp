/**
 * OOPSBannerApp
 *
 * UC5: Array Initialization using String.join()
 *
 * @author Pradhanya
 * @version 5.0
 */
public class OOPSBanneraApp5 {

    public static void main(String[] args) {

        // Combined declaration + initialization
        String[] banner = {
            String.join(" ", "  ***  ", " ***** ", " ***** ", " ***** "),
            String.join(" ", " *   * ", " *   * ", " *   * ", " *     "),
            String.join(" ", " *   * ", " *   * ", " *   * ", " *     "),
            String.join(" ", " *   * ", " ***** ", " ***** ", " ***** "),
            String.join(" ", " *   * ", " *     ", " *     ", "     * "),
            String.join(" ", " *   * ", " *     ", " *     ", "     * "),
            String.join(" ", "  ***  ", " ***** ", " ***** ", " ***** ")
        };

        // Enhanced for loop
        for (String line : banner) {
            System.out.println(line);
        }
    }
}