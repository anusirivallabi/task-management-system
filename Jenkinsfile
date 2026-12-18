
pipeline {
    agent any

    tools {
        jdk 'Java21'
        maven 'Maven3'
    }

    stages {
        stage('Checkout') {
            steps {
                git branch: 'main',
                    url: 'https://github.com/anusirivallabi/task-management-system.git'
            }
        }

        stage('Build and JUnit Tests') {
            steps {
                bat 'mvn clean verify'
            }
        }

        stage('Docker Build') {
            steps {
                bat 'docker build -t task-management-system:latest .'
            }
        }
    }

    post {
        always {
            junit allowEmptyResults: true,
                  testResults: '**/target/surefire-reports/*.xml'
        }
    }
}
