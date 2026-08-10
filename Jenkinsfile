
pipeline {
    agent any

    environment {
        JAVA_HOME = "/opt/homebrew/Cellar/openjdk/26.0.2/libexec/openjdk.jdk/Contents/Home"
        PATH = "${JAVA_HOME}/bin:/opt/homebrew/bin:/usr/local/bin:/usr/bin:/bin:/usr/sbin:/sbin"
    }

    stages {

        stage('Check Java') {
            steps {
                sh '''
                    echo "===== JAVA ====="
                    echo "JAVA_HOME=$JAVA_HOME"
                    echo "PATH=$PATH"
                    which java
                    java -version

                    echo "===== MAVEN ====="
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

    post {
        always {
            allure results: [
                [path: 'target/allure-results']
            ]
        }
    }
}
