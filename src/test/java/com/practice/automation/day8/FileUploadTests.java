package com.practice.automation.day8;
import java.nio.file.Path; import org.testng.Assert; import org.testng.annotations.Test; import com.practice.automation.core.BaseTest; import com.practice.automation.pages.UploadPage;
public class FileUploadTests extends BaseTest { @Test public void uploadSampleTextFile(){UploadPage p=new UploadPage(driver); p.open(); Path file=Path.of("src/test/resources/test-data/sample-upload.txt"); p.chooseFile(file); p.submit(); Assert.assertEquals(p.uploadedName(),"sample-upload.txt");} }
