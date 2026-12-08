package crm.csv;

import com.opencsv.CSVReader;
import software.amazon.awssdk.core.ResponseInputStream;
import software.amazon.awssdk.core.exception.SdkException;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;

import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class CSVTest {

    public static void main(String[] args) {
        CSVReader reader;
        List<Object[]> data = new ArrayList<>();
        try {
            String bucketName = System.getenv("CSV_S3_BUCKET");
            String objectKey = System.getenv("CSV_S3_KEY");
            if (bucketName == null || bucketName.isEmpty()) {
                throw new IOException("CSV_S3_BUCKET is not set");
            }
            if (objectKey == null || objectKey.isEmpty()) {
                throw new IOException("CSV_S3_KEY is not set");
            }
            try (S3Client s3Client = S3Client.create();
                 ResponseInputStream<?> inputStream = s3Client.getObject(GetObjectRequest.builder()
                         .bucket(bucketName)
                         .key(objectKey)
                         .build())) {
                reader = new CSVReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                String[] line;
                while ((line = reader.readNext()) != null) {
//                System.out.println(line[1] + "\t" + line[2]);
                    data.add(line);
                    if(line[1].equals("QUICK SUB")){
                        System.out.println(line[0] + "\t" + line[1] + "\t" + line[2]);
                    }

                }
            }
        } catch (IOException | SdkException e) {
            e.printStackTrace();
        }
		/*System.out.println(data.get(0)[1] + "\t" + data.get(0)[2]);
		System.out.println(data.get(1)[1] + "\t" + data.get(1)[2]);*/
    }

}
