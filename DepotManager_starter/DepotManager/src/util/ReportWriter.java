/*
 * complete every method and constructor marked TODO.
 * Do NOT change the package, the class name, or any method or constructor
 * name, parameter list or return type. You may add private fields and
 * private helper methods.
 */
package util;

import model.Parcel;
import model.ParcelMap;
import model.Worker;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * Writes the end-of-day report: collected parcels (and their fees, if
 * known), uncollected parcels, and summary counts/totals.
 *
 * Since the ParcelMap only tracks whether a parcel is collected (not the
 * fee it was collected for), the report recomputes each collected
 * parcel's fee afresh using {@link Worker#calculateFee}, via a
 * short-lived Worker instance, so the report and the live processing use
 * exactly the same, single formula.
 */
public final class ReportWriter {

    private ReportWriter() {
        // utility class: no instances
    }

    /**
     * Writes the end-of-day report to the given file, using UTF-8 encoding.
     * The report contains, in this order:
     *   - a heading line "=== END OF DAY REPORT ===";
     *   - a "COLLECTED PARCELS:" section listing each collected parcel's ID and
     *     fee (recalculated with Worker.calculateFee), or "(none)";
     *   - an "UNCOLLECTED PARCELS:" section listing each uncollected parcel's
     *     ID, weight, dimensions and days in depot, or "(none)";
     *   - a "SUMMARY:" section with the lines "Total parcels: [n]",
     *     "Collected: [n]", "Uncollected: [n]" and
     *     "Total fees collected: £[total]" (total rounded to 2 decimal places).
     *
     * @param filePath  path of the report file to write
     * @param parcelMap the parcels to report on
     * @throws IOException if the file cannot be written
     */
    public static void writeReport(String filePath, ParcelMap parcelMap) throws IOException {
        // TODO: implement this method as described in the Javadoc above.
    	 if (parcelMap == null) {
             throw new IllegalArgumentException("Parcel map must not be null");
         }

        
         Worker feeCalculator = new Worker("Report");

         List<Parcel> allParcels = parcelMap.getAllParcels();
         int collectedCount = 0;
         int uncollectedCount = 0;
         double totalFees = 0.0;

         try (PrintWriter out = new PrintWriter(
                 new OutputStreamWriter(new FileOutputStream(filePath), StandardCharsets.UTF_8))) {

            
             out.println("=== END OF DAY REPORT ===");
             out.println();

           
             out.println("COLLECTED PARCELS:");
             for (Parcel p : allParcels) {
                 if (p.isCollected()) {
                     double fee = feeCalculator.calculateFee(p);
                     totalFees = totalFees + fee;
                     collectedCount++;
                     out.println("  " + p.getId() + "  fee: £" + String.format("%.2f", fee));
                 }
             }
             if (collectedCount == 0) {
                 out.println("  (none)");
             }
             out.println();

           
             out.println("UNCOLLECTED PARCELS:");
             for (Parcel p : allParcels) {
                 if (!p.isCollected()) {
                     uncollectedCount++;
                     out.println("  " + p.getId()
                             + "  weight: " + p.getWeight()
                             + "  dimensions: " + p.getLength() + "x" + p.getWidth() + "x" + p.getHeight()
                             + "  days in depot: " + p.getDaysInDepot());
                 }
             }
             if (uncollectedCount == 0) {
                 out.println("  (none)");
             }
             out.println();

           
             totalFees = Math.round(totalFees * 100.0) / 100.0;

             out.println("SUMMARY:");
             out.println("Total parcels: " + allParcels.size());
             out.println("Collected: " + collectedCount);
             out.println("Uncollected: " + uncollectedCount);
             out.println("Total fees collected: £" + String.format("%.2f", totalFees));
         }
    }
}
