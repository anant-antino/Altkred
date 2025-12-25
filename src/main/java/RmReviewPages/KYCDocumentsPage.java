package RmReviewPages;

import java.io.File;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

public class KYCDocumentsPage {

    WebDriver driver;
    WebDriverWait wait;

    public KYCDocumentsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // 🔹 All uploaded document cards
    private By allUploadedDocs() {
        return By.xpath("(//p[@class='text-sm font-medium leading-4.5 text-neutral-100 !text-neutral-900 mb-1 truncate overflow-hidden text-ellipsis whitespace-nowrap'])");
    }

    // 🔹 File name inside card
    private By fileNameInsideCard() {
        return By.xpath("//div[@class='flex-1 min-w-0']/div[1]");
    }

    // 🔹 Ellipsis inside card
    private By ellipsisInsideCard() {
        return By.xpath("(//button[@type='button'])");
    }

    // 🔹 Preview option
    private By previewOption() {
        return By.xpath("//button[normalize-space()='Preview']");
    }

    // 🔹 Download option
    private By downloadOption() {
        return By.xpath("//button[normalize-space()='Download']");
    }

    // =====================================================
    // ✅ VERIFY PREVIEW + DOWNLOAD FOR ALL DOCUMENTS
    // =====================================================
    public void verifyPreviewAndDownloadForAllDocuments() {

        List<WebElement> documents =
                wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(allUploadedDocs()));

        System.out.println("📄 Total documents found: " + documents.size());

        for (WebElement doc : documents) {

            try {
                String fileName = doc.findElement(fileNameInsideCard()).getText().trim();
                System.out.println("\n▶ Validating file: " + fileName);

                // Scroll
                ((JavascriptExecutor) driver)
                        .executeScript("arguments[0].scrollIntoView({block:'center'});", doc);

                // Open ellipsis
                doc.findElement(ellipsisInsideCard()).click();

                // -------- PREVIEW --------
                boolean previewStatus = validatePreview();
                System.out.println("Preview Status: " + previewStatus);

                // Open ellipsis again (menu closes after preview)
                doc.findElement(ellipsisInsideCard()).click();

//                // -------- DOWNLOAD --------
//                boolean downloadStatus = validateDownload();
//                System.out.println("Download Status: " + downloadStatus);

            } catch (Exception e) {
                System.out.println("❌ Failed for one document");
                e.printStackTrace();
            }
        }
    }

    // =====================================================
    // ✅ PREVIEW VALIDATION
    // =====================================================
    public boolean validatePreview() {

        String parentWindow = driver.getWindowHandle();

        try {
            wait.until(ExpectedConditions.elementToBeClickable(previewOption())).click();
            Thread.sleep(2000);

            if (driver.getWindowHandles().size() <= 1) {
                System.out.println("❌ Preview did not open");
                return false;
            }

            for (String win : driver.getWindowHandles()) {
                if (!win.equals(parentWindow)) {
                    driver.switchTo().window(win);
                    break;
                }
            }

            boolean isPdf = driver.getCurrentUrl().toLowerCase().contains("pdf");
            driver.close();
            driver.switchTo().window(parentWindow);

            return isPdf;

        } catch (Exception e) {
            return false;
        }
    }

    // =====================================================
    // ✅ DOWNLOAD VALIDATION
    // =====================================================
 public boolean validateDownloadForAllDocuments() {

    String downloadPath = System.getProperty("user.dir") + File.separator + "downloads";
    File dir = new File(downloadPath);

    if (!dir.exists()) {
        dir.mkdirs();
    }

    boolean finalStatus = true;

    List<WebElement> documents =
            wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(allUploadedDocs()));

    System.out.println("📄 Total documents found: " + documents.size());

    for (int i = 0; i < documents.size(); i++) {

        try {
            WebElement doc = documents.get(i);

            // 🔹 Clean folder before EACH download
            File[] oldFiles = dir.listFiles();
            if (oldFiles != null) {
                for (File f : oldFiles) f.delete();
            }

            // 🔹 Scroll
            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView({block:'center'});", doc);

            // 🔹 Open ellipsis
            WebElement ellipsis = doc.findElement(ellipsisInsideCard());
            wait.until(ExpectedConditions.elementToBeClickable(ellipsis)).click();

            // 🔹 Check if Download button exists
            List<WebElement> downloadBtns = driver.findElements(downloadOption());
            if (downloadBtns.isEmpty()) {
                System.out.println("⚠ Download option not available for document " + (i + 1));
                finalStatus = false;
                continue;
            }

            // 🔹 Click Download
            downloadBtns.get(0).click();
            Thread.sleep(5000);

            // 🔹 Verify file downloaded
            File[] downloadedFiles = dir.listFiles();
            if (downloadedFiles == null || downloadedFiles.length == 0) {
                System.out.println("❌ Download failed for document " + (i + 1));
                finalStatus = false;
            } else {
                for (File file : downloadedFiles) {
                    System.out.println("📥 Downloaded: " + file.getName());
                }
            }

        } catch (Exception e) {
            finalStatus = false;
            e.printStackTrace();
        }
    }

    return finalStatus;
}


}
