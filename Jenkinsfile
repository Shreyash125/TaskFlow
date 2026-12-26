pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                bat 'git rev-parse --short HEAD'
                echo 'Source code checkout completed'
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