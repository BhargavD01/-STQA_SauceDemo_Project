pipeline {
    agent any

    options {
        timestamps()
        disableConcurrentBuilds()
    }

    stages {

        stage('Environment Check') {
            steps {
                sh '''
                    echo "Checking Java..."
                    java -version
                    echo "Checking Maven..."
                    mvn -version
                    echo "Checking Node..."
                    node -version
                '''
            }
        }

        stage('Selenium TestNG Tests') {
            steps {
                sh 'mvn clean test'
            }
        }

        stage('Cypress Tests') {
            steps {
                sh 'npx cypress run'
            }
        }

    }

    post {
        always {
            junit allowEmptyResults: true,
                  testResults: '**/target/surefire-reports/*.xml'

            archiveArtifacts artifacts: 'screenshots/**/*,logs/**/*,reports/**/*,target/surefire-reports/**/*,target/**/*extent*.html',
                             allowEmptyArchive: true
        }

        success {
            echo 'STQA PIPELINE COMPLETED SUCCESSFULLY!'
        }

        failure {
            echo 'STQA PIPELINE FAILED. CHECK CONSOLE OUTPUT.'
        }
    }
}
