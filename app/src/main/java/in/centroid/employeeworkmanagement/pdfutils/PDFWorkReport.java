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
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;

/* loaded from: classes9.dex */
public class PDFWorkReport {
    ProgressFragment progressFragment = null;
    WorkReportForPDF workReportForPDF = new WorkReportForPDF();
    private static final String TAG = PDFUtility.class.getSimpleName();
    private static Font FONT_TITLE = new Font(Font.FontFamily.HELVETICA, 16.0f, 1);
    private static Font FONT_SUBTITLE = new Font(Font.FontFamily.HELVETICA, 10.0f, 0);
    private static Font FONT_CELL = new Font(Font.FontFamily.HELVETICA, 10.0f, 0);
    private static Font FONT_COLUMN = new Font(Font.FontFamily.HELVETICA, 14.0f, 0);

    public void createPdf(WorkReportForPDF w, Context mContext, PDFListener mCallback, List<String[]> items, String filePath, boolean isPortrait) throws Exception {
        this.workReportForPDF = w;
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
        addEmptyLine(document, 1);
        document.add(createDataTable(items, mContext));
        addEmptyLine(document, 1);
        document.add(createSignBox(mContext));
        document.add(createBottomBox(mContext));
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

    private PdfPTable createDataTable(List<String[]> dataTable, Context context) throws DocumentException, IOException {
        PdfPTable table1 = new PdfPTable(4);
        table1.setWidthPercentage(100.0f);
        table1.setWidths(new float[]{2.0f, 3.0f, 1.0f, 3.0f});
        table1.setHeaderRows(1);
        table1.getDefaultCell().setVerticalAlignment(0);
        table1.getDefaultCell().setHorizontalAlignment(0);
        PdfPCell cell1 = new PdfPCell(new Phrase("MAINTENANCE SERVICE REPORT", FONT_CELL));
        cell1.setHorizontalAlignment(0);
        cell1.setVerticalAlignment(0);
        cell1.setPadding(4.0f);
        cell1.setBorder(0);
        cell1.setColspan(4);
        table1.addCell(cell1);
        PdfPCell cell2 = new PdfPCell(new Phrase("NAME OF CLIENT", FONT_CELL));
        cell2.setHorizontalAlignment(1);
        cell2.setVerticalAlignment(5);
        cell2.setPadding(2.0f);
        table1.addCell(cell2);
        PdfPCell cell22 = new PdfPCell(new Phrase(this.workReportForPDF.getCustomer(), FONT_CELL));
        cell22.setHorizontalAlignment(1);
        cell22.setVerticalAlignment(5);
        cell22.setPadding(2.0f);
        table1.addCell(cell22);
        PdfPCell cell23 = new PdfPCell(new Phrase("JOB NO", FONT_CELL));
        cell23.setHorizontalAlignment(1);
        cell23.setVerticalAlignment(5);
        cell23.setPadding(2.0f);
        table1.addCell(cell23);
        PdfPCell cell24 = new PdfPCell(new Phrase(this.workReportForPDF.getWorkid(), FONT_CELL));
        cell24.setHorizontalAlignment(1);
        cell24.setVerticalAlignment(5);
        cell24.setPadding(2.0f);
        table1.addCell(cell24);
        PdfPCell cell3 = new PdfPCell(new Phrase("NAME OF BLDG", FONT_CELL));
        cell3.setHorizontalAlignment(1);
        cell3.setVerticalAlignment(5);
        cell3.setPadding(2.0f);
        table1.addCell(cell3);
        PdfPCell cell32 = new PdfPCell(new Phrase(this.workReportForPDF.getDescription(), FONT_CELL));
        cell32.setHorizontalAlignment(1);
        cell32.setVerticalAlignment(5);
        cell32.setPadding(2.0f);
        table1.addCell(cell32);
        PdfPCell cell33 = new PdfPCell(new Phrase("DATE", FONT_CELL));
        cell33.setHorizontalAlignment(1);
        cell33.setVerticalAlignment(5);
        cell33.setPadding(2.0f);
        table1.addCell(cell33);
        Calendar calendar = Calendar.getInstance();
        int y = calendar.get(1);
        int m = calendar.get(2) + 1;
        int d = calendar.get(5);
        PdfPCell cell34 = new PdfPCell(new Phrase(d + "-" + m + "-" + y, FONT_CELL));
        cell34.setHorizontalAlignment(1);
        cell34.setVerticalAlignment(5);
        cell34.setPadding(2.0f);
        table1.addCell(cell34);
        PdfPCell cell4 = new PdfPCell(new Phrase("LOCATION", FONT_CELL));
        cell4.setHorizontalAlignment(1);
        cell4.setVerticalAlignment(5);
        cell4.setPadding(2.0f);
        table1.addCell(cell4);
        PdfPCell cell42 = new PdfPCell(new Phrase(this.workReportForPDF.getLocation(), FONT_CELL));
        cell42.setHorizontalAlignment(1);
        cell42.setVerticalAlignment(5);
        cell42.setPadding(2.0f);
        table1.addCell(cell42);
        PdfPCell cell43 = new PdfPCell(new Phrase("TIME IN/TIME OUT", FONT_CELL));
        cell43.setHorizontalAlignment(1);
        cell43.setVerticalAlignment(5);
        cell43.setPadding(2.0f);
        table1.addCell(cell43);
        DateFormat df = new SimpleDateFormat("HH:mm");
        String date = df.format(Calendar.getInstance().getTime());
        PdfPCell cell = new PdfPCell(new Phrase(date, FONT_CELL));
        cell.setHorizontalAlignment(1);
        cell.setVerticalAlignment(5);
        cell.setPadding(2.0f);
        table1.addCell(cell);
        String systemdata2 = "";
        for (int j = 0; j < this.workReportForPDF.getData2().size(); j++) {
            systemdata2 = j == this.workReportForPDF.getData2().size() - 1 ? systemdata2 + this.workReportForPDF.getData2().get(j).getDescription() : systemdata2 + this.workReportForPDF.getData2().get(j).getDescription() + ",";
        }
        PdfPCell cell5 = new PdfPCell(new Phrase("TYPE OF JOB : " + systemdata2, FONT_CELL));
        cell5.setHorizontalAlignment(0);
        cell5.setVerticalAlignment(0);
        cell5.setPadding(2.0f);
        cell5.setColspan(2);
        table1.addCell(cell5);
        PdfPCell cell52 = new PdfPCell(new Phrase("Next PPM ", FONT_CELL));
        cell52.setHorizontalAlignment(1);
        cell52.setVerticalAlignment(5);
        cell52.setPadding(2.0f);
        table1.addCell(cell52);
        PdfPCell cell53 = new PdfPCell(new Phrase(this.workReportForPDF.getNextppm(), FONT_CELL));
        cell53.setHorizontalAlignment(1);
        cell53.setVerticalAlignment(5);
        cell53.setPadding(2.0f);
        table1.addCell(cell53);
        String systemdata1 = "";
        for (int j2 = 0; j2 < this.workReportForPDF.getData1().size(); j2++) {
            systemdata1 = j2 == this.workReportForPDF.getData1().size() - 1 ? systemdata1 + this.workReportForPDF.getData1().get(j2).getName() : systemdata1 + this.workReportForPDF.getData1().get(j2).getName() + ",";
        }
        PdfPCell cell54 = new PdfPCell(new Phrase("SYSTEM DETAILS : " + systemdata1, FONT_CELL));
        cell54.setHorizontalAlignment(0);
        cell54.setVerticalAlignment(0);
        cell54.setPadding(2.0f);
        cell54.setColspan(2);
        table1.addCell(cell54);
        PdfPCell cell6 = new PdfPCell(new Phrase("Report/Remarks", FONT_CELL));
        cell6.setHorizontalAlignment(0);
        cell6.setVerticalAlignment(5);
        cell6.setPadding(5.0f);
        cell6.setColspan(4);
        table1.addCell(cell6);
        if (this.workReportForPDF.getReportbmp() == null) {
            PdfPCell cell7 = new PdfPCell(new Phrase(this.workReportForPDF.getReportdata(), new Font(Font.FontFamily.HELVETICA, 8.0f)));
            cell7.setHorizontalAlignment(0);
            cell7.setVerticalAlignment(5);
            cell7.setPadding(5.0f);
            cell7.setColspan(4);
            cell7.setMinimumHeight(150.0f);
            cell7.setFixedHeight(150.0f);
            table1.addCell(cell7);
        } else {
            Bitmap bmp = this.workReportForPDF.getReportbmp();
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            if (this.workReportForPDF.getFileformat().equalsIgnoreCase("jpg") || this.workReportForPDF.getFileformat().equalsIgnoreCase("jpeg")) {
                int i = 100;
                bmp.compress(Bitmap.CompressFormat.JPEG, i, stream);
                Image logo = Image.getInstance(stream.toByteArray());
                logo.setWidthPercentage(50.0f);
                PdfPCell cell72 = new PdfPCell(logo);
                cell72.setVerticalAlignment(5);
                cell72.setPadding(5.0f);
                cell72.setColspan(4);
                cell72.setMinimumHeight(150.0f);
                cell72.setFixedHeight(150.0f);
                table1.addCell(cell72);
            } else {
                bmp.compress(Bitmap.CompressFormat.PNG, 100, stream);
                Image logo2 = Image.getInstance(stream.toByteArray());
                logo2.setWidthPercentage(50.0f);
                PdfPCell cell722 = new PdfPCell(logo2);
                cell722.setVerticalAlignment(5);
                cell722.setPadding(5.0f);
                cell722.setColspan(4);
                cell722.setMinimumHeight(150.0f);
                cell722.setFixedHeight(150.0f);
                table1.addCell(cell722);
            }
        }
        Bitmap bmp2 = this.workReportForPDF.getCbimage();
        ByteArrayOutputStream stream2 = new ByteArrayOutputStream();
        bmp2.compress(Bitmap.CompressFormat.PNG, 100, stream2);
        Image logo3 = Image.getInstance(stream2.toByteArray());
        logo3.setWidthPercentage(50.0f);
        PdfPCell cell8 = new PdfPCell(logo3);
        cell8.setVerticalAlignment(5);
        cell8.setPadding(5.0f);
        cell8.setColspan(4);
        logo3.scaleToFit(100.0f, 40.0f);
        table1.addCell(cell8);
        PdfPCell cell9 = new PdfPCell(new Phrase("Description", FONT_CELL));
        cell9.setHorizontalAlignment(1);
        cell9.setVerticalAlignment(5);
        cell9.setPadding(2.0f);
        table1.addCell(cell9);
        PdfPCell cell92 = new PdfPCell(new Phrase("Qty", FONT_CELL));
        cell92.setHorizontalAlignment(1);
        cell92.setVerticalAlignment(5);
        cell92.setPadding(2.0f);
        table1.addCell(cell92);
        PdfPCell cell93 = new PdfPCell(new Phrase("Description", FONT_CELL));
        cell93.setHorizontalAlignment(1);
        cell93.setVerticalAlignment(5);
        cell93.setPadding(2.0f);
        table1.addCell(cell93);
        PdfPCell cell94 = new PdfPCell(new Phrase("Qty", FONT_CELL));
        cell94.setHorizontalAlignment(1);
        cell94.setVerticalAlignment(5);
        cell94.setPadding(2.0f);
        table1.addCell(cell94);
        this.workReportForPDF.getWorkparts().size();
        int i2 = 0;
        while (true) {
            PdfPCell cell95 = cell94;
            if (i2 >= this.workReportForPDF.getWorkparts().size()) {
                PdfPCell cell18 = new PdfPCell(new Phrase("COMMENTS(CUSTOMER):    " + this.workReportForPDF.getComments(), FONT_CELL));
                cell18.setHorizontalAlignment(0);
                cell18.setVerticalAlignment(0);
                cell18.setPadding(5.0f);
                cell18.setColspan(4);
                table1.addCell(cell18);
                PdfPCell cell28 = new PdfPCell(new Phrase("", FONT_CELL));
                cell28.setHorizontalAlignment(0);
                cell28.setVerticalAlignment(5);
                cell28.setPadding(5.0f);
                cell28.setColspan(4);
                table1.addCell(cell28);
                return table1;
            }
            BaseColor cell_color = BaseColor.WHITE;
            PdfPCell cell44 = cell;
            PdfPCell cell12 = cell1;
            String systemdata22 = systemdata2;
            PdfPCell cell10 = new PdfPCell(new Phrase(this.workReportForPDF.getWorkparts().get(i2).getName(), FONT_CELL));
            cell10.setHorizontalAlignment(0);
            cell10.setVerticalAlignment(5);
            cell10.setPaddingLeft(4.0f);
            cell10.setPaddingRight(4.0f);
            cell10.setPaddingTop(8.0f);
            cell10.setPaddingBottom(8.0f);
            cell10.setBackgroundColor(cell_color);
            table1.addCell(cell10);
            PdfPCell cell11 = new PdfPCell(new Phrase(this.workReportForPDF.getWorkparts().get(i2).getQty(), FONT_CELL));
            cell11.setHorizontalAlignment(1);
            cell11.setVerticalAlignment(5);
            cell11.setPaddingLeft(4.0f);
            cell11.setPaddingRight(4.0f);
            cell11.setPaddingTop(8.0f);
            cell11.setPaddingBottom(8.0f);
            cell11.setBackgroundColor(cell_color);
            table1.addCell(cell11);
            PdfPCell cell13 = new PdfPCell(new Phrase("  ", FONT_CELL));
            cell13.setHorizontalAlignment(1);
            cell13.setVerticalAlignment(5);
            cell13.setPaddingLeft(4.0f);
            cell13.setPaddingRight(4.0f);
            cell13.setPaddingTop(8.0f);
            cell13.setPaddingBottom(8.0f);
            cell13.setBackgroundColor(cell_color);
            table1.addCell(cell13);
            PdfPCell cell14 = new PdfPCell(new Phrase("  ", FONT_CELL));
            cell14.setHorizontalAlignment(1);
            cell14.setVerticalAlignment(5);
            cell14.setPaddingLeft(4.0f);
            cell14.setPaddingRight(4.0f);
            cell14.setPaddingTop(8.0f);
            cell14.setPaddingBottom(8.0f);
            cell14.setBackgroundColor(cell_color);
            table1.addCell(cell14);
            i2++;
            cell94 = cell95;
            cell = cell44;
            cell1 = cell12;
            systemdata2 = systemdata22;
            cell24 = cell24;
        }
    }

    private PdfPTable createSignBox(Context context) throws DocumentException, IOException {
        PdfPTable outerTable = new PdfPTable(1);
        outerTable.setWidthPercentage(100.0f);
        outerTable.getDefaultCell().setBorder(0);
        PdfPTable innerTable = new PdfPTable(3);
        innerTable.setWidthPercentage(100.0f);
        innerTable.setWidths(new float[]{1.0f, 1.0f, 1.0f});
        innerTable.getDefaultCell().setBorder(0);
        new PdfPCell();
        PdfPCell cell = new PdfPCell();
        Paragraph temp3 = new Paragraph(new Phrase("UCD SAFETY SYSTEMS LLC\n", FONT_SUBTITLE));
        cell.addElement(temp3);
        cell.addElement(new Paragraph(new Phrase("Name : " + this.workReportForPDF.getUcdstaffname(), FONT_SUBTITLE)));
        Paragraph temp = new Paragraph(new Phrase("Mobile : " + this.workReportForPDF.getUcdmobile(), FONT_SUBTITLE));
        temp.setPaddingTop(4.0f);
        temp.setAlignment(0);
        cell.addElement(temp);
        cell.setHorizontalAlignment(0);
        cell.setBorder(0);
        cell.setPadding(4.0f);
        Bitmap bmp1 = this.workReportForPDF.getUcdsignature();
        ByteArrayOutputStream stream1 = new ByteArrayOutputStream();
        bmp1.compress(Bitmap.CompressFormat.PNG, 100, stream1);
        Image logo1 = Image.getInstance(stream1.toByteArray());
        logo1.setWidthPercentage(50.0f);
        logo1.scaleToFit(150.0f, 80.0f);
        cell.addElement(logo1);
        innerTable.addCell(cell);
        PdfPCell cell2 = new PdfPCell();
        cell2.setHorizontalAlignment(1);
        cell2.setVerticalAlignment(5);
        cell2.setUseAscender(true);
        cell2.setBorder(0);
        cell2.setPadding(2.0f);
        innerTable.addCell(cell2);
        PdfPCell cell3 = new PdfPCell();
        Paragraph temp4 = new Paragraph(new Phrase("CUSTOMER\n", FONT_SUBTITLE));
        cell3.addElement(temp4);
        Paragraph temp1 = new Paragraph(new Phrase("Customer Name : " + this.workReportForPDF.getCustomer() + "\n Customer Mobile : " + this.workReportForPDF.getCustomermobile() + "\n", FONT_SUBTITLE));
        cell3.addElement(temp1);
        cell3.setHorizontalAlignment(2);
        cell3.setBorder(0);
        cell3.setPadding(4.0f);
        Bitmap bmp2 = this.workReportForPDF.getCustomersignature();
        ByteArrayOutputStream stream2 = new ByteArrayOutputStream();
        bmp2.compress(Bitmap.CompressFormat.PNG, 100, stream2);
        Image logo2 = Image.getInstance(stream2.toByteArray());
        logo2.setWidthPercentage(50.0f);
        logo2.scaleToFit(150.0f, 80.0f);
        cell3.addElement(logo2);
        innerTable.addCell(cell3);
        PdfPCell signRow = new PdfPCell(innerTable);
        signRow.setHorizontalAlignment(0);
        signRow.setBorder(0);
        signRow.setPadding(4.0f);
        outerTable.addCell(signRow);
        return outerTable;
    }

    private PdfPTable createBottomBox(Context context) throws DocumentException, IOException {
        PdfPTable outerTable = new PdfPTable(1);
        outerTable.setWidthPercentage(100.0f);
        outerTable.getDefaultCell().setBorder(0);
        PdfPTable innerTable = new PdfPTable(1);
        innerTable.setWidthPercentage(100.0f);
        innerTable.setWidths(new float[]{4.0f});
        innerTable.getDefaultCell().setBorder(0);
        Drawable d = ContextCompat.getDrawable(context, R.drawable.bottom);
        Bitmap bmp = ((BitmapDrawable) d).getBitmap();
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        bmp.compress(Bitmap.CompressFormat.PNG, 100, stream);
        Image logo = Image.getInstance(stream.toByteArray());
        logo.setWidthPercentage(100.0f);
        logo.scaleToFit(400.0f, 60.0f);
        PdfPCell cell = new PdfPCell(logo);
        cell.setHorizontalAlignment(1);
        cell.setVerticalAlignment(5);
        cell.setUseAscender(true);
        cell.setBorder(0);
        cell.setPadding(2.0f);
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