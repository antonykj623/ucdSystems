package in.centroid.employeeworkmanagement.pdfutils;

import android.util.Log;
import com.itextpdf.text.Anchor;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.Font;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfPageEventHelper;
import com.itextpdf.text.pdf.PdfWriter;

/* loaded from: classes9.dex */
public class PageNumeration extends PdfPageEventHelper {
    private static String TAG = PageNumeration.class.getSimpleName();
    private static Font FONT_FOOTER = new Font(Font.FontFamily.TIMES_ROMAN, 8.0f, 0, BaseColor.DARK_GRAY);

    @Override // com.itextpdf.text.pdf.PdfPageEventHelper, com.itextpdf.text.pdf.PdfPageEvent
    public void onEndPage(PdfWriter writer, Document document) {
        try {
            PdfPTable table = new PdfPTable(2);
            table.setWidthPercentage(100.0f);
            table.setWidths(new float[]{3.0f, 1.0f});
            Anchor anchor = new Anchor(new Phrase("", FONT_FOOTER));
            anchor.setReference("");
            PdfPCell cell = new PdfPCell(anchor);
            cell.setHorizontalAlignment(0);
            cell.setBorder(0);
            cell.setPadding(2.0f);
            table.addCell(cell);
            table.setTotalWidth((document.getPageSize().getWidth() - document.leftMargin()) - document.rightMargin());
            table.writeSelectedRows(0, -1, document.leftMargin(), document.bottomMargin() - 5.0f, writer.getDirectContent());
            PdfPCell cell2 = new PdfPCell(new Phrase("Page - ".concat(String.valueOf(writer.getPageNumber())), FONT_FOOTER));
            cell2.setHorizontalAlignment(2);
            cell2.setBorder(0);
            cell2.setPadding(2.0f);
            table.addCell(cell2);
            table.setTotalWidth((document.getPageSize().getWidth() - document.leftMargin()) - document.rightMargin());
            table.writeSelectedRows(0, -1, document.leftMargin(), document.bottomMargin() - 5.0f, writer.getDirectContent());
        } catch (Exception ex) {
            ex.printStackTrace();
            Log.e(TAG, ex.toString());
        }
    }
}