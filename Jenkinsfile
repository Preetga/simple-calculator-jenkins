
pipeline {
    agent any

    options {
        skipDefaultCheckout(true)
    }

    stages {

        stage('SCM Synchronization') {
            steps {
                echo 'Pulling latest code from GitHub...'
                checkout scm
            }
        }

        stage('Static Verification') {
            steps {
                echo 'Checking Maven project...'
                sh '/opt/homebrew/bin/mvn -B validate'
            }
        }

        stage('Compilation & Automated Testing') {
            steps {
                echo 'Compiling project and running JUnit tests...'
                sh '/opt/homebrew/bin/mvn -B clean package'
            }
        }
    }

    post {
        always {
            junit allowEmptyResults: true,
                  testResults: '**/target/surefire-reports/*.xml'
        }

        success {
            echo 'CI Pipeline completed successfully!'
        }

        failure {
            echo 'CI Pipeline failed. Check console output.'
        }
    }
}
