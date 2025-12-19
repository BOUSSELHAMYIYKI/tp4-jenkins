pipeline {
  agent any
  
  options {
    timestamps()
    buildDiscarder(logRotator(numToKeepStr: '10'))
  }
  
  environment {
    JAVA_HOME = tool name: 'Java21', type: 'jdk'
    PATH = "${JAVA_HOME}/bin:${PATH}"
  }
  
  stages {
    stage('Checkout') {
      steps {
        checkout scm
      }
    }
    
    stage('Build & Test') {
      steps {
        script {
          sh '''
            echo "Java Version:"
            java -version
            echo "Maven Version:"
            mvn -version
            echo "Building and Testing..."
            mvn clean test -B
          '''
        }
      }
    }
    
    stage('Package') {
      steps {
        sh 'mvn package -DskipTests'
      }
    }
  }
  
  post {
    always {
      junit 'target/surefire-reports/**/*.xml'
      cleanWs()
    }
    success {
      echo 'Build succeeded!'
    }
    failure {
      echo 'Build failed!'
    }
  }
}
