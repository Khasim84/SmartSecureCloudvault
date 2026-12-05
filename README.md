# Smart Secure Cloud Vault

A secure cloud-based file storage application built using **Java, Spring Boot, and Amazon Web Services (AWS)**. The application provides encrypted file storage, secure retrieval, and cloud-based metadata management.

## Overview

Smart Secure Cloud Vault is designed to protect files before storing them in the cloud. It integrates AWS services with a Spring Boot backend to provide encryption, storage, and file management capabilities.

## Key Features

- Secure file upload and download
- AES-256-GCM file encryption
- AWS KMS for encryption key management
- AWS S3 for encrypted file storage
- AWS RDS (MySQL) for file metadata management
- SHA-256 hashing for duplicate file detection
- File decryption during retrieval

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Backend development |
| Spring Boot | Application framework |
| AWS S3 | Cloud file storage |
| AWS KMS | Encryption key management |
| AWS RDS | Database hosting |
| MySQL | Metadata storage |
| Maven | Build and dependency management |
| Git & GitHub | Version control |

## Architecture

1. User uploads a file through the application.
2. The application calculates the file's SHA-256 hash.
3. AWS KMS generates and protects the encryption key.
4. The file is encrypted using AES-256-GCM.
5. The encrypted file is uploaded to AWS S3.
6. File metadata is stored in AWS RDS.
7. During download, the encrypted file is retrieved from S3 and decrypted.

## Project Structure

```text
SmartSecureCloudVault/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/khasim/smartsecurecloudvault/
│       │       ├── config/
│       │       ├── controller/
│       │       ├── entity/
│       │       ├── repository/
│       │       └── service/
│       └── resources/
│           ├── static/
│           └── application.properties
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

## Prerequisites

- Java 21 or compatible Java version
- Maven
- AWS account
- Configured AWS IAM permissions
- AWS S3 bucket
- AWS KMS key
- AWS RDS MySQL database

## Configuration

Configure the following environment variables before running the application:

```properties
spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}

aws.region=eu-north-1
aws.bucketName=${AWS_BUCKET_NAME}
aws.kmsKeyId=${AWS_KMS_KEY_ID}
```

Configure AWS credentials securely using an IAM role or AWS credentials provider. Never commit passwords, access keys, or other secrets to GitHub.

## Run Locally

Clone the repository:

```bash
git clone https://github.com/Khasim84/SmartSecureCloudvault.git
```

Navigate into the project:

```bash
cd SmartSecureCloudVault
```

Build the application:

```bash
mvn clean install
```

Run the application:

```bash
mvn spring-boot:run
```

Open in your browser:

```text
http://localhost:8080
```

## Learning Outcomes

- Practical experience with AWS cloud services
- Implementing file encryption and decryption
- Integrating AWS KMS with Java applications
- Managing encrypted files using Amazon S3
- Connecting Spring Boot applications to AWS RDS
- Understanding secure cloud application architecture

## Author

**Shaik Khasim**

B.Tech – Computer Science and Engineering

## Project Status

Developed as a hands-on cloud computing and AWS integration project.
