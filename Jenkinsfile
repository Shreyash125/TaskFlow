pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                echo 'Downloading TaskFlow source code from GitHub'
            }
        }

        stage('Build') {
            steps {
                bat 'mvnw.cmd clean package'
            }
        }

        stage('Build Podman Image') {
            steps {
                bat 'podman build -t taskflow-backend .'
            }
        }
    }
}