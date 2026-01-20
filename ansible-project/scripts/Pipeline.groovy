pipeline {
    agent any
    stages {
        stage('checkout') {
            steps {
                git 'https://github.com/ReyazShaik/java-project-maven-new.git'
            }
        }
        stage('maven') {
            steps {
                sh '''
                mvn compile
                mvn test
                mvn clean package
                '''
            }
        }
        stage('test with sonarqube') {
            steps {
                withSonarQubeEnv('sonar') { sh "${tool 'sonar-scanner'}/bin/sonar-scanner -Dsonar.projectKey=myapp -Dsonar.sources=. -Dsonar.java.binaries=target/classes" }
            }
        }
        stage('upload to s3') {
            steps {
                s3Upload consoleLogLevel: 'INFO', dontSetBuildResultOnFailure: false, dontWaitForConcurrentBuildCompletion: false, entries: [[bucket: 'demo-ansible-project1', excludedFile: '', flatten: false, gzipFiles: false, keepForever: false, managedArtifacts: false, noUploadOnFailure: false, selectedRegion: 'ap-south-1', showDirectlyInBrowser: false, sourceFile: '**/*.war', storageClass: 'STANDARD', uploadFromSlave: false, useServerSideEncryption: false]], pluginFailureResultConstraint: 'FAILURE', profileName: 'rohit thorave', userMetadata: []
            }
        }
    }
}