pipeline {
    agent any

    environment {
        PATH = "/opt/homebrew/bin:/usr/local/bin:/usr/bin:/bin:/usr/sbin:/sbin"
    }

    stages {

        stage('Check Java') {
            steps {
                sh '''
                    echo "===== JAVA ====="
                    echo "JAVA_HOME=$JAVA_HOME"
                    echo "PATH=$PATH"
                    which java || true
                    java -version || true

                    echo "===== MAVEN ====="
                    which mvn
                    mvn -version
                '''
            }
        }

        stage('Build') {
            steps {
                sh 'mvn clean test'
            }
        }
    }
}
