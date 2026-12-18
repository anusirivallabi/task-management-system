
pipeline {
    agent any

    tools {
        jdk 'JDK25'
        maven 'Maven-3.10'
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

        stage('Check Docker Access') {
            steps {
                bat '''
                    echo Checking Docker executable...
                    where docker
                    docker --version
                    docker info
                '''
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
