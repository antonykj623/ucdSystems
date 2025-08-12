package in.centroid.employeeworkmanagement.pdfutils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.core.content.ContextCompat;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Font;
import com.itextpdf.text.Image;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.Barcode128;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

import in.centroid.employeeworkmanagement.R;
import in.centroid.employeeworkmanagement.domain.SurveyReport;
import in.centroid.employeeworkmanagement.domain.SurveyReportData;
import in.centroid.employeeworkmanagement.web.PDFListener;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

/* loaded from: classes9.dex */
public class PDFUtility {
    private static final String TAG = PDFUtility.class.getSimpleName();
    private static Font FONT_TITLE = new Font(Font.FontFamily.TIMES_ROMAN, 16.0f, 1);
    private static Font FONT_SUBTITLE = new Font(Font.FontFamily.TIMES_ROMAN, 10.0f, 0);
    private static Font FONT_CELL = new Font(Font.FontFamily.TIMES_ROMAN, 12.0f, 0);
    private static Font FONT_COLUMN = new Font(Font.FontFamily.TIMES_ROMAN, 14.0f, 0);

    public interface OnDocumentClose {
        void onPDFDocumentClose(File file);
    }

    public static void createPdf(Context mContext, PDFListener mCallback, List<String[]> items, String filePath, boolean isPortrait, SurveyReportData srd) throws Exception {
        if (filePath.equals("")) {
            throw new NullPointerException("PDF File Name can't be null or blank. PDF File can't be created");
        }
        File file = new File(filePath);
        if (file.exists()) {
            file.delete();
            Thread.sleep(50L);
        } else {
            file.createNewFile();
        }
        Document document = new Document();
        document.setMargins(24.0f, 24.0f, 32.0f, 32.0f);
        Rectangle rectangleRotate = PageSize.A4;
        if (!isPortrait) {
            rectangleRotate = rectangleRotate.rotate();
        }
        document.setPageSize(rectangleRotate);
        PdfWriter pdfWriter = PdfWriter.getInstance(document, new FileOutputStream(filePath));
        pdfWriter.setFullCompression();
        pdfWriter.setPageEvent(new PageNumeration());
        document.open();
        setMetaData(document);
        addHeader(mContext, document);
        addEmptyLine(document, 3);
        document.add(createDataTable(items, mContext, srd));
        addEmptyLine(document, 2);
        document.add(createSignBox(mContext));
        document.close();
        try {
            pdfWriter.close();
        } catch (Exception ex) {
            Log.e(TAG, "Error While Closing pdfWriter : " + ex.toString());
        }
        if (mCallback != null) {
            mCallback.onPDFDocumentClose(file);
        }
    }

    private static void addEmptyLine(Document document, int number) throws DocumentException {
        for (int i = 0; i < number; i++) {
            document.add(new Paragraph(" "));
        }
    }

    private static void setMetaData(Document document) {
        document.addCreationDate();
        document.addAuthor("UCD");
        document.addCreator("UCD");
        document.addHeader("UCD", "");
    }

    private static void addHeader(Context mContext, Document document) throws Exception {
        PdfPTable table = new PdfPTable(3);
        table.setWidthPercentage(100.0f);
        table.setWidths(new float[]{2.0f, 7.0f, 2.0f});
        table.getDefaultCell().setBorder(0);
        table.getDefaultCell().setVerticalAlignment(1);
        table.getDefaultCell().setHorizontalAlignment(1);
        Drawable d = ContextCompat.getDrawable(mContext, R.mipmap.ic_launcher);
        Bitmap bmp = ((BitmapDrawable) d).getBitmap();
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        bmp.compress(Bitmap.CompressFormat.PNG, 100, stream);
        Image logo = Image.getInstance(stream.toByteArray());
        logo.setWidthPercentage(0.0f);
        logo.scaleToFit(0.0f, 0.0f);
        PdfPCell cell = new PdfPCell(logo);
        cell.setHorizontalAlignment(1);
        cell.setVerticalAlignment(5);
        cell.setUseAscender(true);
        cell.setBorder(0);
        cell.setPadding(2.0f);
        table.addCell(cell);
        Drawable d2 = ContextCompat.getDrawable(mContext, R.drawable.ucdtitle);
        Bitmap bmp2 = ((BitmapDrawable) d2).getBitmap();
        ByteArrayOutputStream stream2 = new ByteArrayOutputStream();
        bmp2.compress(Bitmap.CompressFormat.PNG, 100, stream2);
        Image logo2 = Image.getInstance(stream2.toByteArray());
        logo2.setWidthPercentage(100.0f);
        logo2.scaleToFit(300.0f, 69.0f);
        PdfPCell cell2 = new PdfPCell(logo2);
        cell2.setHorizontalAlignment(1);
        cell2.setBorder(0);
        cell2.setPadding(8.0f);
        cell2.setUseAscender(true);
        table.addCell(cell2);
        PdfPTable logoTable = new PdfPTable(1);
        logoTable.setWidthPercentage(100.0f);
        logoTable.getDefaultCell().setBorder(0);
        logoTable.setHorizontalAlignment(1);
        logoTable.getDefaultCell().setVerticalAlignment(1);
        Drawable drawable = ContextCompat.getDrawable(mContext, R.mipmap.ic_launcher);
        Bitmap bmp3 = ((BitmapDrawable) drawable).getBitmap();
        ByteArrayOutputStream stream3 = new ByteArrayOutputStream();
        bmp3.compress(Bitmap.CompressFormat.PNG, 100, stream3);
        Image logo3 = Image.getInstance(stream3.toByteArray());
        logo3.setWidthPercentage(0.0f);
        logo3.scaleToFit(0.0f, 0.0f);
        PdfPCell logoCell = new PdfPCell(logo3);
        logoCell.setHorizontalAlignment(1);
        logoCell.setVerticalAlignment(5);
        logoCell.setBorder(0);
        logoTable.addCell(logoCell);
        PdfPCell logoCell2 = new PdfPCell(new Phrase("", FONT_CELL));
        logoCell2.setHorizontalAlignment(1);
        logoCell2.setVerticalAlignment(5);
        logoCell2.setBorder(0);
        logoCell2.setPadding(4.0f);
        logoTable.addCell(logoCell2);
        PdfPCell cell3 = new PdfPCell(logoTable);
        cell3.setHorizontalAlignment(1);
        cell3.setVerticalAlignment(5);
        cell3.setUseAscender(true);
        cell3.setBorder(0);
        cell3.setPadding(2.0f);
        table.addCell(cell3);
        document.add(table);
    }

    private static PdfPTable createDataTable(List<String[]> dataTable, Context context, SurveyReportData srd) throws DocumentException, IOException {
        PdfPTable table1 = new PdfPTable(3);
        table1.setWidthPercentage(100.0f);
        table1.setWidths(new float[]{1.0f, 3.0f, 3.0f});
        table1.setHeaderRows(1);
        table1.getDefaultCell().setVerticalAlignment(1);
        table1.getDefaultCell().setHorizontalAlignment(1);
        PdfPCell cell1 = new PdfPCell(new Phrase("Site Report", FONT_COLUMN));
        cell1.setHorizontalAlignment(1);
        cell1.setVerticalAlignment(5);
        cell1.setPadding(4.0f);
        cell1.setColspan(3);
        table1.addCell(cell1);
        PdfPCell cell2 = new PdfPCell(new Phrase("", FONT_COLUMN));
        cell2.setHorizontalAlignment(1);
        cell2.setVerticalAlignment(5);
        cell2.setPadding(4.0f);
        table1.addCell(cell2);
        PdfPCell cell22 = new PdfPCell(new Phrase("Site Name", FONT_COLUMN));
        cell22.setHorizontalAlignment(1);
        cell22.setVerticalAlignment(5);
        cell22.setPadding(4.0f);
        table1.addCell(cell22);
        PdfPCell cell23 = new PdfPCell(new Phrase(srd.getSitename(), FONT_COLUMN));
        cell23.setHorizontalAlignment(1);
        cell23.setVerticalAlignment(5);
        cell23.setPadding(4.0f);
        table1.addCell(cell23);
        PdfPCell cell3 = new PdfPCell(new Phrase("", FONT_COLUMN));
        cell3.setHorizontalAlignment(1);
        cell3.setVerticalAlignment(5);
        cell3.setPadding(4.0f);
        table1.addCell(cell3);
        PdfPCell cell32 = new PdfPCell(new Phrase("Location", FONT_COLUMN));
        cell32.setHorizontalAlignment(1);
        cell32.setVerticalAlignment(5);
        cell32.setPadding(4.0f);
        table1.addCell(cell32);
        PdfPCell cell33 = new PdfPCell(new Phrase(srd.getLocation(), FONT_COLUMN));
        cell33.setHorizontalAlignment(1);
        cell33.setVerticalAlignment(5);
        cell33.setPadding(4.0f);
        table1.addCell(cell33);
        PdfPCell cell = new PdfPCell(new Phrase("Sr No.", FONT_COLUMN));
        cell.setHorizontalAlignment(1);
        cell.setVerticalAlignment(5);
        cell.setPadding(4.0f);
        table1.addCell(cell);
        PdfPCell cell4 = new PdfPCell(new Phrase("Description", FONT_COLUMN));
        cell4.setHorizontalAlignment(1);
        cell4.setVerticalAlignment(5);
        cell4.setPadding(4.0f);
        table1.addCell(cell4);
        PdfPCell cell5 = new PdfPCell(new Phrase("Photo", FONT_COLUMN));
        cell5.setHorizontalAlignment(1);
        cell5.setVerticalAlignment(5);
        cell5.setPadding(4.0f);
        table1.addCell(cell5);
        boolean alternate = false;
        int s = srd.getMap().size();
        String[] UpperCaseAlphabet = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z"};
        int j = 0;
        while (j < s) {
            String firstKey = srd.getMap().keySet().toArray()[j].toString();
            List<SurveyReport> sre = srd.getMap().get(firstKey);
            BaseColor cell_color = BaseColor.WHITE;
            PdfPCell cell24 = cell23;
            PdfPCell cell12 = cell1;
            PdfPCell cell34 = cell33;
            PdfPCell cell6 = new PdfPCell(new Phrase(UpperCaseAlphabet[j], FONT_CELL));
            cell6.setHorizontalAlignment(0);
            cell6.setVerticalAlignment(5);
            cell6.setPaddingLeft(4.0f);
            cell6.setPaddingRight(4.0f);
            cell6.setPaddingTop(8.0f);
            cell6.setPaddingBottom(8.0f);
            cell6.setBackgroundColor(cell_color);
            table1.addCell(cell6);
            PdfPCell cell7 = new PdfPCell(new Phrase(firstKey, FONT_CELL));
            cell7.setHorizontalAlignment(1);
            cell7.setVerticalAlignment(5);
            cell7.setPaddingLeft(4.0f);
            cell7.setPaddingRight(4.0f);
            cell7.setPaddingTop(8.0f);
            cell7.setPaddingBottom(8.0f);
            cell7.setBackgroundColor(cell_color);
            table1.addCell(cell7);
            Drawable drawable = ContextCompat.getDrawable(context, R.mipmap.ic_launcher);
            Bitmap bmp = ((BitmapDrawable) drawable).getBitmap();
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            bmp.compress(Bitmap.CompressFormat.PNG, 100, stream);
            Image logo = Image.getInstance(stream.toByteArray());
            logo.setWidthPercentage(0.0f);
            logo.scaleToFit(0.0f, 0.0f);
            PdfPCell cell8 = new PdfPCell(logo);
            cell8.setHorizontalAlignment(1);
            cell8.setVerticalAlignment(5);
            cell8.setPaddingLeft(4.0f);
            cell8.setPaddingRight(4.0f);
            cell8.setPaddingTop(8.0f);
            cell8.setPaddingBottom(8.0f);
            cell8.setBackgroundColor(cell_color);
            table1.addCell(cell8);
            int k = 0;
            while (k < sre.size()) {
                String s1 = sre.get(k).getDescription();
                ByteArrayOutputStream stream2 = stream;
                Bitmap bmp2 = bmp;
                StringBuilder sb = new StringBuilder();
                boolean alternate2 = alternate;
                sb.append(k + 1);
                sb.append("");
                PdfPCell cell9 = new PdfPCell(new Phrase(sb.toString(), FONT_CELL));
                cell9.setHorizontalAlignment(0);
                cell9.setVerticalAlignment(5);
                cell9.setPaddingLeft(4.0f);
                cell9.setPaddingRight(4.0f);
                cell9.setPaddingTop(8.0f);
                cell9.setPaddingBottom(8.0f);
                cell9.setBackgroundColor(cell_color);
                table1.addCell(cell9);
                PdfPCell cell10 = new PdfPCell(new Phrase(s1, FONT_CELL));
                cell10.setHorizontalAlignment(1);
                cell10.setVerticalAlignment(5);
                cell10.setPaddingLeft(4.0f);
                cell10.setPaddingRight(4.0f);
                cell10.setPaddingTop(8.0f);
                cell10.setPaddingBottom(8.0f);
                cell10.setBackgroundColor(cell_color);
                table1.addCell(cell10);
                Bitmap bmp1 = sre.get(k).getF();
                ByteArrayOutputStream stream1 = new ByteArrayOutputStream();
                bmp1.compress(Bitmap.CompressFormat.PNG, 100, stream1);
                Image logo1 = Image.getInstance(stream1.toByteArray());
                logo1.setWidthPercentage(100.0f);
                logo1.scaleToFit(100.0f, 100.0f);
                cell8 = new PdfPCell(logo1);
                cell8.setHorizontalAlignment(1);
                cell8.setVerticalAlignment(5);
                cell8.setPaddingLeft(4.0f);
                cell8.setPaddingRight(4.0f);
                cell8.setPaddingTop(8.0f);
                cell8.setPaddingBottom(8.0f);
                cell8.setBackgroundColor(cell_color);
                table1.addCell(cell8);
                k++;
                stream = stream2;
                bmp = bmp2;
                alternate = alternate2;
            }
            j++;
            cell23 = cell24;
            cell1 = cell12;
            cell33 = cell34;
        }
        return table1;
    }

    private static PdfPTable createSignBox(Context context) throws DocumentException, IOException {
        PdfPTable outerTable = new PdfPTable(1);
        outerTable.setWidthPercentage(100.0f);
        outerTable.getDefaultCell().setBorder(0);
        PdfPTable innerTable = new PdfPTable(1);
        innerTable.setWidthPercentage(100.0f);
        innerTable.setWidths(new float[]{1.0f});
        innerTable.getDefaultCell().setBorder(0);
        new PdfPCell();
        new PdfPCell();
        Drawable d = ContextCompat.getDrawable(context, R.drawable.footer);
        Bitmap bmp = ((BitmapDrawable) d).getBitmap();
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        bmp.compress(Bitmap.CompressFormat.PNG, 100, stream);
        Image logo = Image.getInstance(stream.toByteArray());
        logo.setWidthPercentage(100.0f);
        logo.scaleToFit(500.0f, 69.0f);
        PdfPCell cell = new PdfPCell(logo);
        cell.setHorizontalAlignment(1);
        cell.setBorder(0);
        cell.setPadding(8.0f);
        cell.setUseAscender(true);
        innerTable.addCell(cell);
        PdfPCell signRow = new PdfPCell(innerTable);
        signRow.setHorizontalAlignment(0);
        signRow.setBorder(0);
        signRow.setPadding(4.0f);
        outerTable.addCell(signRow);
        return outerTable;
    }

    private static Image getImage(byte[] imageByte, boolean isTintingRequired) throws Exception {
        Paint paint = new Paint();
        if (isTintingRequired) {
            paint.setColorFilter(new PorterDuffColorFilter(-16776961, PorterDuff.Mode.SRC_IN));
        }
        Bitmap input = BitmapFactory.decodeByteArray(imageByte, 0, imageByte.length);
        Bitmap output = Bitmap.createBitmap(input.getWidth(), input.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(output);
        canvas.drawBitmap(input, 0.0f, 0.0f, paint);
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        output.compress(Bitmap.CompressFormat.PNG, 100, stream);
        Image image = Image.getInstance(stream.toByteArray());
        image.setWidthPercentage(80.0f);
        return image;
    }

    private static Image getBarcodeImage(PdfWriter pdfWriter, String barcodeText) throws NumberFormatException {
        Barcode128 barcode = new Barcode128();
        barcode.setFont(null);
        barcode.setCode(barcodeText);
        barcode.setCodeType(9);
        barcode.setTextAlignment(7);
        return barcode.createImageWithBarcode(pdfWriter.getDirectContent(), BaseColor.BLACK, null);
    }
}