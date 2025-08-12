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
import in.centroid.employeeworkmanagement.domain.WorkReportForPDF;
import in.centroid.employeeworkmanagement.ui.progress.ProgressFragment;
import in.centroid.employeeworkmanagement.web.PDFListener;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* loaded from: classes9.dex */
public class PDFWithImageCreator {
    ProgressFragment progressFragment = null;
    WorkReportForPDF workReportForPDF = new WorkReportForPDF();
    private static final String TAG = PDFUtility.class.getSimpleName();
    private static Font FONT_TITLE = new Font(Font.FontFamily.HELVETICA, 16.0f, 1);
    private static Font FONT_SUBTITLE = new Font(Font.FontFamily.HELVETICA, 10.0f, 0);
    private static Font FONT_CELL = new Font(Font.FontFamily.HELVETICA, 12.0f, 0);
    private static Font FONT_COLUMN = new Font(Font.FontFamily.HELVETICA, 14.0f, 0);

    public void createPdf(Bitmap bmp, Context mContext, PDFListener mCallback, String filePath, boolean isPortrait) throws Exception {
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
        addEmptyLine(document, 3);
        document.add(createDataTable(bmp, mContext));
        addEmptyLine(document, 2);
        document.close();
        try {
            pdfWriter.close();
        } catch (Exception ex) {
            Log.e(TAG, "Error While Closing pdfWriter : " + ex.toString());
        }
        if (mCallback != null) {
            ProgressFragment progressFragment = this.progressFragment;
            if (progressFragment != null) {
                progressFragment.dismiss();
            }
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
        table.setWidths(new float[]{2.0f, 3.0f, 4.0f});
        table.getDefaultCell().setBorder(0);
        table.getDefaultCell().setVerticalAlignment(1);
        table.getDefaultCell().setHorizontalAlignment(1);
        Drawable d = ContextCompat.getDrawable(mContext, R.drawable.ucdtitle);
        Bitmap bmp = ((BitmapDrawable) d).getBitmap();
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        bmp.compress(Bitmap.CompressFormat.PNG, 100, stream);
        Image logo = Image.getInstance(stream.toByteArray());
        logo.setWidthPercentage(50.0f);
        logo.scaleToFit(253.0f, 80.0f);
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
        logo2.setWidthPercentage(0.0f);
        logo2.scaleToFit(0.0f, 0.0f);
        PdfPCell cell2 = new PdfPCell(logo2);
        cell2.setHorizontalAlignment(1);
        cell2.setBorder(0);
        cell2.setPadding(1.0f);
        cell2.setUseAscender(true);
        table.addCell(cell2);
        PdfPTable logoTable = new PdfPTable(1);
        logoTable.setWidthPercentage(100.0f);
        logoTable.getDefaultCell().setBorder(0);
        logoTable.setHorizontalAlignment(1);
        logoTable.getDefaultCell().setVerticalAlignment(1);
        new PdfPCell();
        PdfPCell logoCell = new PdfPCell(new Phrase("TEL:+971 4 333 5829\nE-Mail: Maintenance@ucd-ss.com\nWeb: www.ucdsafetysystems.com\nPO. Box : 239094", FONT_CELL));
        logoCell.setHorizontalAlignment(2);
        logoCell.setVerticalAlignment(5);
        logoCell.setBorder(0);
        logoCell.setPadding(1.0f);
        logoTable.addCell(logoCell);
        PdfPCell cell3 = new PdfPCell(logoTable);
        cell3.setHorizontalAlignment(1);
        cell3.setVerticalAlignment(5);
        cell3.setUseAscender(true);
        cell3.setBorder(0);
        cell3.setPadding(1.0f);
        table.addCell(cell3);
        document.add(table);
    }

    private PdfPTable createDataTable(Bitmap bmp, Context context) throws DocumentException, IOException {
        PdfPTable outerTable = new PdfPTable(1);
        outerTable.setWidthPercentage(100.0f);
        outerTable.getDefaultCell().setBorder(0);
        PdfPTable innerTable = new PdfPTable(1);
        innerTable.setWidthPercentage(100.0f);
        innerTable.setWidths(new float[]{1.0f});
        innerTable.getDefaultCell().setBorder(0);
        new PdfPCell();
        new PdfPCell();
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        bmp.compress(Bitmap.CompressFormat.PNG, 100, stream);
        Image logo = Image.getInstance(stream.toByteArray());
        logo.setWidthPercentage(100.0f);
        logo.scaleToFit(bmp.getWidth(), 350.0f);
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

    private PdfPTable createSignBox(Context context) throws DocumentException, IOException {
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