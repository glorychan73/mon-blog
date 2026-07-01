pipeline {
    agent any
    
    environment {
        IMAGE_NAME = "mon-blog"
        VERSION = "1.0.${BUILD_NUMBER}"
    }
    
    stages {
        stage('Checkout') {
            steps {
                git branch: 'develop', url: 'file:///home/glori/mon-blog/.git'
            }
        }
        
        stage('Tests') {
            steps {
                sh 'mvn clean test'
            }
        }
        
        stage('Build JAR') {
            steps {
                sh 'mvn clean package -DskipTests'
            }
        }
        
        stage('Build Docker') {
            steps {
                sh "docker build -t ${IMAGE_NAME}:${VERSION} ."
            }
        }
        
        stage('Run Container') {
            steps {
                sh '''
                    docker stop blog-prod || true
                    docker rm blog-prod || true
                    docker run -d -p 8081:8080 --name blog-prod ${IMAGE_NAME}:${VERSION}
                '''
            }
        }
    }
    
    post {
        always {
            echo 'Pipeline terminé !'
        }
        success {
            echo '✅ SUCCÈS ! Application déployée sur http://localhost:8081'
        }
        failure {
            echo '❌ ÉCHEC !'
        }
    }
}
