//package com.HotelBox.HotelBox.Security;
//
//
//import com.HotelBox.HotelBox.exception.OurException;
//import lombok.Value;
//import org.springframework.stereotype.Service;
//import org.springframework.web.multipart.MultipartFile;
//import software.amazon.awssdk.regions.Region;
//import software.amazon.awssdk.services.s3.model.PutObjectRequest;
//
//import java.io.InputStream;
//
//@Service
//public class AwsS3Service {
//
//    private final String bucketName = "hotel-box-bucket-images";
//
//    @Value("{aws.s3.access.key}")
//    private String awsS3AccessKey;
//
//    @Value("{aws.s3.secrete.key}")
//    private String awsS3SecreteKey;
//
//
//    public String saveImageToS3(MultipartFile photo){
//        String s3LocationImage = null;
//        try {
//            String s2FileName = photo.getOriginalFilename();
//            BasicAWSCredentials awsCredentials = new BasicAWSCredentials(awsS3AccessKey,awsS3SecreteKey);
//            AmazoneS3 Client = AmazoneS3ClientBuilder.standard()
//                    .withCredentials(new AWSStaticCredentialsProvider(awsCredentials))
//                    .withRegion(Region.EU_NORTH_1)
//                    .build();
//
//            InputStream inputStream  = photo.getInputStream();
//
//            ObjectMetadata metadata = new ObjectMetadata;
//            metadata.setContentType("image/jpeg");
//            PutObjectRequest putObjectRequest = new PutObjectRequest(bucketName,s2FileName,inputStream, metadata);
//            s3Client.putObject(putObjectRequest);
//            return "http://" +bucketName+".s3.amazonaws.com/" +  s2FileName;
//
//        }catch (Exception e){
//            e.printStackTrace();
//            throw new OurException("Unable to upload image to S3 buckets");
//        }
//    }
//}


package com.HotelBox.HotelBox.Security;

import com.HotelBox.HotelBox.exception.OurException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

@Service
public class AwsS3Service {

    @Value("${aws.s3.access.key}")
    private String awsS3AccessKey;

    @Value("${aws.s3.secret.key}")
    private String awsS3SecretKey;

    private final String bucketName = "hotel-box-bucket-images";

    public String saveImageToS3(MultipartFile photo) {
        try {
            AwsBasicCredentials credentials = AwsBasicCredentials.create(awsS3AccessKey, awsS3SecretKey);

            S3Client s3Client = S3Client.builder()
                    .region(Region.EU_NORTH_1)
                    .credentialsProvider(StaticCredentialsProvider.create(credentials))
                    .build();

            String fileName = photo.getOriginalFilename();

            PutObjectRequest putObjectRequest = PutObjectRequest.builder()
                    .bucket(bucketName)
                    .key(fileName)
                    .contentType(photo.getContentType())
                    .build();

            s3Client.putObject(putObjectRequest, RequestBody.fromInputStream(photo.getInputStream(), photo.getSize()));

            return "https://" + bucketName + ".s3." + Region.EU_NORTH_1.toString() + ".amazonaws.com/" + fileName;

        } catch (Exception e) {
            e.printStackTrace();
            throw new OurException("Unable to upload image to S3 bucket");
        }
    }
}
